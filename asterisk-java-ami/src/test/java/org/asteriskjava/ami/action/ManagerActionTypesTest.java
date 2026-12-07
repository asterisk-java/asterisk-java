/*
 * Copyright 2004-2026 Asterisk Java contributors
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
package org.asteriskjava.ami.action;

import org.asteriskjava.ami.action.api.AbstractManagerAction;
import org.asteriskjava.ami.action.api.CommandAction;
import org.asteriskjava.ami.action.api.CoreShowChannelsAction;
import org.asteriskjava.ami.action.api.ManagerAction;
import org.asteriskjava.ami.action.api.response.CommandActionResponse;
import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.asteriskjava.ami.action.api.response.EventListActionResponse;
import org.asteriskjava.ami.action.api.response.ManagerActionResponse;
import org.asteriskjava.ami.action.api.response.PingActionResponse;
import org.asteriskjava.ami.utils.PackageClasses;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * @author Piotr Olaszewski
 */
class ManagerActionTypesTest {
    @Test
    void shouldResolveResponseTypeOfEveryAction() {
        //given
        List<Class<?>> actionClasses = PackageClasses.of(ManagerAction.class.getPackageName()).stream()
                .filter(ManagerAction.class::isAssignableFrom)
                .filter(type -> !type.isInterface() && !Modifier.isAbstract(type.getModifiers()))
                .toList();

        //when
        List<String> actual = new ArrayList<>();
        for (Class<?> actionClass : actionClasses) {
            try {
                ManagerActionTypes.responseType(actionClass);
            } catch (IllegalArgumentException e) {
                actual.add(e.getMessage());
            }
        }

        //then
        assertThat(actionClasses).isNotEmpty();
        assertThat(actual).isEmpty();
    }

    @Test
    void shouldResolveResponseTypeGivenToAbstractManagerAction() {
        //when
        Class<? extends ManagerActionResponse> command = ManagerActionTypes.responseType(CommandAction.class);
        Class<? extends ManagerActionResponse> coreShowChannels =
                ManagerActionTypes.responseType(CoreShowChannelsAction.class);

        //then
        assertThat(command).isEqualTo(CommandActionResponse.class);
        assertThat(coreShowChannels).isEqualTo(EventListActionResponse.class);
    }

    @Test
    void shouldResolveResponseTypeGivenThroughGenericSuperclass() {
        //when
        Class<? extends ManagerActionResponse> actual = ManagerActionTypes.responseType(PingThroughBaseAction.class);

        //then
        assertThat(actual).isEqualTo(PingActionResponse.class);
    }

    @Test
    void shouldResolveResponseTypeGivenToManagerAction() {
        //when
        Class<? extends ManagerActionResponse> actual = ManagerActionTypes.responseType(InterfaceOnlyAction.class);

        //then
        assertThat(actual).isEqualTo(DefaultActionResponse.class);
    }

    @Test
    void shouldRejectActionWithoutResponseType() {
        //when/then
        assertThatThrownBy(() -> ManagerActionTypes.responseType(RawAction.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(RawAction.class.getName());
        assertThatThrownBy(() -> ManagerActionTypes.responseType(GenericBaseAction.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(GenericBaseAction.class.getName());
    }

    @Test
    void shouldRejectClassThatIsNotAction() {
        //when/then
        assertThatThrownBy(() -> ManagerActionTypes.responseType(String.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("java.lang.String is not a ManagerAction");
    }

    abstract static class GenericBaseAction<R extends ManagerActionResponse> extends AbstractManagerAction<R> {
        @Override
        public String getAction() {
            return "Ping";
        }
    }

    static class PingThroughBaseAction extends GenericBaseAction<PingActionResponse> {
    }

    @SuppressWarnings("rawtypes")
    static class RawAction extends AbstractManagerAction {
        @Override
        public String getAction() {
            return "Ping";
        }
    }

    static class InterfaceOnlyAction implements ManagerAction<DefaultActionResponse> {
        private String actionId;

        @Override
        public String getAction() {
            return "Ping";
        }

        @Override
        public String getActionId() {
            return actionId;
        }

        @Override
        public InterfaceOnlyAction setActionId(String actionId) {
            this.actionId = actionId;
            return this;
        }
    }
}
