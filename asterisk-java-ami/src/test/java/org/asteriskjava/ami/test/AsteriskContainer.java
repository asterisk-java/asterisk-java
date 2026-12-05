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

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;

import static org.testcontainers.containers.wait.strategy.Wait.forLogMessage;

/**
 * Asterisk in Docker for integration tests.
 * <p>
 * {@link #shared()} returns one container for the whole test run: it starts on first use and Testcontainers removes
 * it when the JVM exits. Tests sharing it must not depend on each other's state, so each test uses its own data
 * (database families, configuration file names, queue members).
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public final class AsteriskContainer extends GenericContainer<AsteriskContainer> {
    public static final int AMI_PORT = 5038;

    private final AsteriskSeries series;

    private AsteriskContainer(AsteriskSeries series) {
        super(DockerImageName.parse(series.image()));
        this.series = series;
        withCopyFileToContainer(MountableFile.forClasspathResource("manager.conf"), "/etc/asterisk/manager.conf");
        withCopyFileToContainer(MountableFile.forClasspathResource("queues.conf"), "/etc/asterisk/queues.conf");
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

    /**
     * Runs an Asterisk CLI command ({@code asterisk -rx}) and returns its output.
     */
    public String cli(String command) {
        return exec("asterisk", "-rx", command);
    }

    public String readFile(String path) {
        return exec("cat", path);
    }

    public String exec(String... command) {
        try {
            ExecResult execResult = execInContainer(command);
            if (execResult.getExitCode() != 0) {
                throw new IllegalStateException("'%s' failed with exit code %d: %s"
                        .formatted(String.join(" ", command), execResult.getExitCode(), execResult.getStderr()));
            }
            return execResult.getStdout();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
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
