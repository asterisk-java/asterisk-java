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
package org.asteriskjava.ami.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

/**
 * Finds the classes of a package in the class directories of the class path.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class PackageClasses {
    private PackageClasses() {
    }

    /**
     * Top-level classes of the package, without its subpackages.
     */
    public static List<Class<?>> of(String packageName) {
        List<Class<?>> classes = new ArrayList<>();
        try {
            for (URL directory : Collections.list(PackageClasses.class.getClassLoader()
                    .getResources(packageName.replace('.', '/')))) {
                try (Stream<Path> files = Files.list(Path.of(directory.toURI()))) {
                    files.map(file -> file.getFileName().toString())
                            .filter(name -> name.endsWith(".class") && !name.contains("$"))
                            .map(name -> load(packageName + "." + name.substring(0, name.length() - ".class".length())))
                            .forEach(classes::add);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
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
