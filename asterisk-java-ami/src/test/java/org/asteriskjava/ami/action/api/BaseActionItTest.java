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

import org.asteriskjava.ami.test.AmiTestClient;
import org.asteriskjava.ami.test.AsteriskContainer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Base class for AMI integration tests: one Asterisk ({@link AsteriskContainer#shared()}) for all tests, AMI clients
 * closed after each test and their traffic written to
 * {@code build/ami-traffic/asterisk-<series>/<test class>/<test method>.txt}.
 */
public abstract class BaseActionItTest {
    protected static final AsteriskContainer asterisk = AsteriskContainer.shared();

    private final List<AmiTestClient> clients = new ArrayList<>();
    private TestInfo testInfo;

    @BeforeEach
    void rememberTest(TestInfo testInfo) {
        this.testInfo = testInfo;
    }

    @AfterEach
    void closeClientsAndWriteTraffic() {
        for (int i = 0; i < clients.size(); i++) {
            AmiTestClient client = clients.get(i);
            client.close();
            client.writeTraffic(trafficFile(i));
        }
        clients.clear();
    }

    protected AmiTestClient connect() {
        AmiTestClient client = AmiTestClient.connect(asterisk);
        clients.add(client);
        return client;
    }

    protected AmiTestClient connectAndLogin() {
        AmiTestClient client = connect();
        client.login();
        return client;
    }

    private Path trafficFile(int clientIndex) {
        String testClass = testInfo.getTestClass().map(Class::getSimpleName).orElse("unknown");
        String testMethod = testInfo.getTestMethod().map(Method::getName).orElse("unknown");
        String displayName = testInfo.getDisplayName();
        String name = displayName.equals(testMethod + "()")
                ? testMethod
                : testMethod + "-" + displayName.replaceAll("[^A-Za-z0-9._-]+", "_");
        if (clientIndex > 0) {
            name += "-" + (clientIndex + 1);
        }
        return Path.of(System.getProperty("ami.traffic.dir", "build/ami-traffic"),
                "asterisk-" + asterisk.series().series(), testClass, name + ".txt");
    }
}
