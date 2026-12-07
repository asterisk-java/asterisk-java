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

import org.asteriskjava.ami.action.api.response.DefaultActionResponse;
import org.jspecify.annotations.Nullable;

/**
 * Tell Asterisk to poll mailboxes for a change.
 * <p>
 * Normally, MWI indicators are only sent when Asterisk itself changes a mailbox. With external programs that modify the
 * content of a mailbox from outside the application, an option exists called pollmailboxes that will cause voicemail to
 * continually scan all mailboxes on a system for changes. This can cause a large amount of load on a system. This
 * command allows external applications to signal when a particular mailbox has changed, thus permitting external
 * applications to modify mailboxes and MWI to work without introducing considerable CPU load.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/VoicemailRefresh/">VoicemailRefresh</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Actions/VoicemailRefresh/">VoicemailRefresh</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Actions/VoicemailRefresh/">VoicemailRefresh</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Actions/VoicemailRefresh/">VoicemailRefresh</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
public class VoicemailRefreshAction extends AbstractManagerAction<DefaultActionResponse> {
    private @Nullable String context;
    private @Nullable String mailbox;

    @Override
    public String getAction() {
        return "VoicemailRefresh";
    }

    @Override
    public VoicemailRefreshAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getContext() {
        return context;
    }

    public VoicemailRefreshAction setContext(@Nullable String context) {
        this.context = context;
        return this;
    }

    public @Nullable String getMailbox() {
        return mailbox;
    }

    public VoicemailRefreshAction setMailbox(@Nullable String mailbox) {
        this.mailbox = mailbox;
        return this;
    }
}
