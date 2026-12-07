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

import org.asteriskjava.ami.action.api.response.SipShowPeerActionResponse;
import org.asteriskjava.core.annotation.Since;
import org.jspecify.annotations.Nullable;

/**
 * show SIP peer (text format).
 * <p>
 * Show one SIP peer with details on current status.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Actions/SIPshowpeer/">SIPshowpeer</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @author Stefan Reuter
 * @since 4.0.0
 */
@Since({"20.0.0"})
public class SipShowPeerAction extends AbstractManagerAction<SipShowPeerActionResponse> {
    private @Nullable String peer;

    @Override
    public String getAction() {
        return "SIPshowpeer";
    }

    @Override
    public SipShowPeerAction setActionId(@Nullable String actionId) {
        super.setActionId(actionId);
        return this;
    }

    public @Nullable String getPeer() {
        return peer;
    }

    /**
     * The peer name you want to check.
     */
    public SipShowPeerAction setPeer(@Nullable String peer) {
        this.peer = peer;
        return this;
    }
}
