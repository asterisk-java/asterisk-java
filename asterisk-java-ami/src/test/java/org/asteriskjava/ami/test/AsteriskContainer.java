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
package org.asteriskjava.ami.test;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

import java.time.Duration;
import java.util.List;

import static org.testcontainers.containers.wait.strategy.Wait.forLogMessage;

/**
 * Asterisk in Docker for integration tests.
 * <p>
 * {@link #shared()} returns one container for the whole test run: it starts on first use and Testcontainers removes
 * it when the JVM exits. Tests share it, so a test sets up the state it asserts on and does not rely on what other
 * tests left behind.
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AsteriskContainer extends GenericContainer<AsteriskContainer> {
    public static final int AMI_PORT = 5038;

    private static final List<String> CONFIGS = List.of("manager.conf", "queues.conf", "queuerules.conf",
            "extensions.conf", "features.conf", "pjsip.conf", "sorcery.conf", "voicemail.conf", "agents.conf", "iax.conf");

    private final AsteriskSeries series;

    private AsteriskContainer(AsteriskSeries series) {
        super(DockerImageName.parse(series.image()));
        this.series = series;
        for (String config : CONFIGS) {
            withCopyFileToContainer(MountableFile.forClasspathResource(config), "/etc/asterisk/" + config);
        }
        withExposedPorts(AMI_PORT);
        waitingFor(forLogMessage(".*Asterisk Ready.*", 1).withStartupTimeout(Duration.ofMinutes(2)));
    }

    public static AsteriskContainer shared() {
        return Shared.INSTANCE;
    }

    public AsteriskSeries series() {
        return series;
    }

    public int amiPort() {
        return getMappedPort(AMI_PORT);
    }

    private static final class Shared {
        private static final AsteriskContainer INSTANCE = start();

        private static AsteriskContainer start() {
            AsteriskContainer container = new AsteriskContainer(AsteriskSeries.current());
            container.start();
            return container;
        }
    }
}
