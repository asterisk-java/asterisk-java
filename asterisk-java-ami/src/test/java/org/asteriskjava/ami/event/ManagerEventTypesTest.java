/*
 * Copyright 2004-2023 Asterisk Java contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.asteriskjava.ami.event;

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.asteriskjava.ami.event.api.DeviceStateChangeEvent;
import org.asteriskjava.ami.event.api.DtmfBeginEvent;
import org.asteriskjava.ami.event.api.ManagerEvent;
import org.asteriskjava.ami.event.api.NewChannelEvent;
import org.asteriskjava.ami.event.api.UnknownEvent;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class ManagerEventTypesTest {
    private static final List<String> EVENT_PACKAGES = List.of("org.asteriskjava.ami.event.api",
            "org.asteriskjava.ami.action.api.response.event");

    @Test
    void shouldRegisterEveryEventClassByItsName() throws Exception {
        //given
        Map<String, Class<?>> expected = new HashMap<>();
        for (Class<?> type : eventClasses()) {
            AsteriskName asteriskName = type.getAnnotation(AsteriskName.class);
            String name = asteriskName == null ? withoutEventSuffix(type) : asteriskName.value();
            assertThat(expected.put(name, type)).as(name).isNull();
        }

        //when
        Map<String, Class<?>> actual = new HashMap<>(ManagerEventTypes.all());

        //then
        assertThat(actual).containsExactlyInAnyOrderEntriesOf(expected);
    }

    @Test
    void shouldAnnotateOnlyClassesWhoseNameDiffers() throws Exception {
        //given
        List<Class<?>> annotated = eventClasses().stream()
                .filter(type -> type.getAnnotation(AsteriskName.class) != null)
                .toList();

        //when
        List<Class<?>> actual = annotated.stream()
                .filter(type -> type.getAnnotation(AsteriskName.class).value().equals(withoutEventSuffix(type)))
                .toList();

        //then
        assertThat(annotated).isNotEmpty();
        assertThat(actual).isEmpty();
    }

    @Test
    void shouldGiveNameOfClass() {
        //when
        String newChannel = ManagerEventTypes.nameOf(NewChannelEvent.class);
        String deviceStateChange = ManagerEventTypes.nameOf(DeviceStateChangeEvent.class);
        String unknown = ManagerEventTypes.nameOf(UnknownEvent.class);

        //then
        assertThat(newChannel).isEqualTo("Newchannel");
        assertThat(deviceStateChange).isEqualTo("DeviceStateChange");
        assertThat(unknown).isNull();
    }

    @Test
    void shouldFindClassByExactName() {
        //when
        Class<? extends ManagerEvent> actual = ManagerEventTypes.forName("Newchannel");

        //then
        assertThat(actual).isEqualTo(NewChannelEvent.class);
    }

    @Test
    void shouldFindClassIgnoringCase() {
        //when
        Class<? extends ManagerEvent> newChannel = ManagerEventTypes.forName("NewChannel");
        Class<? extends ManagerEvent> dtmfBegin = ManagerEventTypes.forName("dtmfbegin");

        //then
        assertThat(newChannel).isEqualTo(NewChannelEvent.class);
        assertThat(dtmfBegin).isEqualTo(DtmfBeginEvent.class);
    }

    @Test
    void shouldFindEventThatIsAlsoListItem() {
        //when
        Class<? extends ManagerEvent> actual = ManagerEventTypes.forName("DeviceStateChange");

        //then
        assertThat(actual).isEqualTo(DeviceStateChangeEvent.class);
    }

    @Test
    void shouldReturnUnknownEventForNameWithoutClass() {
        //when
        Class<? extends ManagerEvent> unknown = ManagerEventTypes.forName("AsteriskJavaItNoSuchEvent");
        Class<? extends ManagerEvent> missing = ManagerEventTypes.forName(null);

        //then
        assertThat(unknown).isEqualTo(UnknownEvent.class);
        assertThat(missing).isEqualTo(UnknownEvent.class);
    }

    private static List<Class<?>> eventClasses() throws IOException, URISyntaxException {
        List<Class<?>> classes = new ArrayList<>();
        for (String eventPackage : EVENT_PACKAGES) {
            classesOf(eventPackage).stream()
                    .filter(ManagerEvent.class::isAssignableFrom)
                    .filter(type -> !Modifier.isAbstract(type.getModifiers()))
                    .filter(type -> type != UnknownEvent.class)
                    .forEach(classes::add);
        }
        return classes;
    }

    private static String withoutEventSuffix(Class<?> type) {
        String name = type.getSimpleName();
        return name.endsWith("Event") ? name.substring(0, name.length() - "Event".length()) : name;
    }

    private static List<Class<?>> classesOf(String eventPackage) throws IOException, URISyntaxException {
        List<Class<?>> classes = new ArrayList<>();
        for (URL directory : Collections.list(ManagerEventTypesTest.class.getClassLoader()
                .getResources(eventPackage.replace('.', '/')))) {
            try (Stream<Path> files = Files.list(Path.of(directory.toURI()))) {
                files.map(file -> file.getFileName().toString())
                        .filter(name -> name.endsWith(".class") && !name.contains("$"))
                        .map(name -> load(eventPackage + "." + name.substring(0, name.length() - ".class".length())))
                        .forEach(classes::add);
            }
        }
        return classes;
    }

    private static Class<?> load(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }
}
