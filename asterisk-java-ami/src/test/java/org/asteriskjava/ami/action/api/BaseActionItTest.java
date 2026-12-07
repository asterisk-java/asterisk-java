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
package org.asteriskjava.ami.action.api;

import org.asteriskjava.ami.test.AmiTestClient;
import org.asteriskjava.ami.test.AsteriskContainer;
import org.asteriskjava.ami.utils.ActionsRunner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.testcontainers.images.builder.Transferable;

import java.lang.reflect.Method;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Base class for AMI integration tests: one Asterisk ({@link AsteriskContainer#shared()}) for all tests, and the
 * traffic of every {@link #actionRunner()} written to
 * {@code build/ami-traffic/asterisk-<series>/<test class>/<test method>.txt}.
 *
 * @author Piotr Olaszewski
 */
public abstract class BaseActionItTest {
    protected static final AsteriskContainer asteriskDocker = AsteriskContainer.shared();
    protected static final String CONTEXT = "asterisk-java-it";

    private TestInfo testInfo;
    private int runners;
    private boolean channelsCreated;

    @BeforeEach
    void rememberTest(TestInfo testInfo) {
        this.testInfo = testInfo;
        this.runners = 0;
        this.channelsCreated = false;
    }

    @AfterEach
    void hangupChannels() throws Exception {
        if (!channelsCreated) {
            return;
        }
        Instant deadline = Instant.now().plus(Duration.ofSeconds(10));
        while (!cli("core show channels count").contains("0 active channels")) {
            assertThat(Instant.now()).as("channels hung up").isBefore(deadline);
            cli("channel request hangup all");
            Thread.sleep(100);
        }
    }

    /**
     * Synchronous originate of {@code Local/<exten>@asterisk-java-it/n} that runs {@code Wait(30)}: the channel that
     * runs the application gets the unique id {@code channelId}, the other half {@code channelId-2}. All channels are
     * hung up after the test.
     */
    protected OriginateAction originate(String actionId, String channelId, String exten) {
        return originate(actionId, channelId, exten, "Wait", "30");
    }

    /**
     * Like {@link #originate(String, String, String)}, but the channel {@code channelId} runs the given application.
     */
    protected OriginateAction originate(String actionId, String channelId, String exten, String application,
            String data) {
        channelsCreated = true;
        return new OriginateAction()
                .setActionId(actionId)
                .setChannel("Local/%s@%s/n".formatted(exten, CONTEXT))
                .setApplication(application)
                .setData(data)
                .setChannelId(channelId)
                .setOtherChannelId(channelId + "-2");
    }

    /**
     * Originate of {@code Local/<localExten>@asterisk-java-it} (without {@code /n}, so Asterisk may optimize it away)
     * into the dialplan: the channel {@code channelId} runs {@code exten}, the other half {@code channelId-2} runs
     * {@code localExten}. All channels are hung up after the test.
     */
    protected OriginateAction originateToExtension(String actionId, String channelId, String localExten, String exten) {
        channelsCreated = true;
        return new OriginateAction()
                .setActionId(actionId)
                .setChannel("Local/%s@%s".formatted(localExten, CONTEXT))
                .setContext(CONTEXT)
                .setExtension(exten)
                .setPriority(1)
                .setChannelId(channelId)
                .setOtherChannelId(channelId + "-2");
    }

    /**
     * Puts a voicemail message ({@code msg0000}) with the given id into a folder of a mailbox of the
     * {@code asterisk-java-it} voicemail context.
     */
    protected static void createVoicemailMessage(String mailbox, String folder, String messageId) throws Exception {
        String directory = "/var/spool/asterisk/voicemail/%s/%s/%s".formatted(CONTEXT, mailbox, folder);
        String info = """
                [message]
                origmailbox=%s
                context=%s
                exten=%s
                priority=1
                callerchan=Local/test
                callerid="Asterisk Java" <100>
                origdate=Sat Dec  5 12:00:00 PM UTC 2026
                origtime=1796500000
                category=
                msg_id=%s
                flag=
                duration=5
                """.formatted(mailbox, CONTEXT, mailbox, messageId);
        asteriskDocker.copyFileToContainer(Transferable.of(info), directory + "/msg0000.txt");
        asteriskDocker.copyFileToContainer(Transferable.of(new byte[16000]), directory + "/msg0000.wav");
        asteriskDocker.execInContainer("chown", "-R", "asterisk:asterisk", "/var/spool/asterisk/voicemail");
    }

    /**
     * Sends the actions on a new connection, which is closed afterwards: for events about other sessions, e.g.
     * security events. The connection is logged in only when the actions log in.
     */
    protected static void onAnotherConnection(ManagerAction<?>... actions) {
        try (AmiTestClient client = AmiTestClient.connect(asteriskDocker)) {
            for (ManagerAction<?> action : actions) {
                client.send(action);
            }
        }
    }

    /**
     * Runs an Asterisk CLI command in the container and returns its output.
     */
    protected static String cli(String command) throws Exception {
        return asteriskDocker.execInContainer("asterisk", "-rx", command).getStdout();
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
