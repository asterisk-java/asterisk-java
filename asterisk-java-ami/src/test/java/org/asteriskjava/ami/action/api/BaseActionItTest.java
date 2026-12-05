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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.test.AsteriskContainer;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;

import java.lang.reflect.Method;
import java.nio.file.Path;

/**
 * Base class for AMI integration tests: one Asterisk ({@link AsteriskContainer#shared()}) for all tests, and the
 * traffic of every {@link #actionRunner()} written to
 * {@code build/ami-traffic/asterisk-<series>/<test class>/<test method>.txt}.
 */
public abstract class BaseActionItTest {
    protected static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();

    private TestInfo testInfo;
    private int runners;

    @BeforeEach
    void rememberTest(TestInfo testInfo) {
        this.testInfo = testInfo;
        this.runners = 0;
    }

    protected ActionsRunner actionRunner() {
        return new ActionsRunner(asteriskDocker).recordTrafficTo(trafficFile(++runners));
    }

    private Path trafficFile(int runner) {
        String testClass = testInfo.getTestClass().map(Class::getSimpleName).orElse("unknown");
        String testMethod = testInfo.getTestMethod().map(Method::getName).orElse("unknown");
        String displayName = testInfo.getDisplayName();
        String name = displayName.equals(testMethod + "()")
                ? testMethod
                : testMethod + "-" + displayName.replaceAll("[^A-Za-z0-9._-]+", "_");
        if (runner > 1) {
            name += "-" + runner;
        }
        return Path.of(System.getProperty("ami.traffic.dir", "build/ami-traffic"),
                "asterisk-" + asteriskDocker.series().series(), testClass, name + ".txt");
    }
}
