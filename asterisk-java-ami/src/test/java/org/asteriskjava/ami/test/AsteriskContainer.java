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

import com.github.dockerjava.api.command.InspectContainerResponse;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.Network;
import org.testcontainers.images.builder.Transferable;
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
    /**
     * Host name of the container in {@link Network#SHARED}, for other containers such as a proxy in front of AMI.
     */
    public static final String NETWORK_ALIAS = "asterisk";
    public static final String TONE = "asterisk-java-it-tone";

    private static final List<String> CONFIGS = List.of("manager.conf", "queues.conf", "queuerules.conf",
            "extensions.conf", "features.conf", "pjsip.conf", "sorcery.conf", "voicemail.conf", "agents.conf", "iax.conf",
            "musiconhold.conf", "confbridge.conf", "cdr_manager.conf", "cel.conf");

    private final AsteriskSeries series;

    private AsteriskContainer(AsteriskSeries series) {
        super(DockerImageName.parse(series.image()));
        this.series = series;
        for (String config : CONFIGS) {
            withCopyFileToContainer(MountableFile.forClasspathResource(config), "/etc/asterisk/" + config);
        }
        withCopyToContainer(Transferable.of(tone()), "/var/lib/asterisk/moh-asterisk-java-it/%s.sln".formatted(TONE));
        withExposedPorts(AMI_PORT);
        withNetwork(Network.SHARED);
        withNetworkAliases(NETWORK_ALIAS);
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

    @Override
    protected void containerIsStarted(InspectContainerResponse containerInfo) {
        copyFileToContainer(Transferable.of(tone()), "/var/lib/asterisk/sounds/%s.sln".formatted(TONE));
    }

    /**
     * Three seconds of a 440 Hz tone and three seconds of silence as signed linear 16-bit 8 kHz audio ({@code .sln}):
     * a sound for talk detection, music on hold and queue announcements, which the images do not ship.
     */
    private static byte[] tone() {
        int samples = 8000 * 6;
        byte[] audio = new byte[samples * 2];
        for (int i = 0; i < samples / 2; i++) {
            short sample = (short) (8000 * Math.sin(2 * Math.PI * 440 * i / 8000));
            audio[2 * i] = (byte) sample;
            audio[2 * i + 1] = (byte) (sample >> 8);
        }
        return audio;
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
