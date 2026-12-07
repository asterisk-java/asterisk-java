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
package org.asteriskjava.ami.event.api;

import org.asteriskjava.ami.databind.annotation.AsteriskName;
import org.jspecify.annotations.Nullable;

/**
 * Published when a malicious call ID request arrives.
 * <p>
 * Supported Asterisk versions:
 * <ul>
 *     <li>20 - <a href="https://docs.asterisk.org/Asterisk_20_Documentation/API_Documentation/AMI_Events/MCID/">MCID</a></li>
 *     <li>22 - <a href="https://docs.asterisk.org/Asterisk_22_Documentation/API_Documentation/AMI_Events/MCID/">MCID</a></li>
 *     <li>23 - <a href="https://docs.asterisk.org/Asterisk_23_Documentation/API_Documentation/AMI_Events/MCID/">MCID</a></li>
 *     <li>24 - <a href="https://docs.asterisk.org/Asterisk_24_Documentation/API_Documentation/AMI_Events/MCID/">MCID</a></li>
 * </ul>
 *
 * @author Piotr Olaszewski
 * @since 4.0.0
 */
@AsteriskName("MCID")
public class McidEvent extends AbstractChannelEvent {
    @AsteriskName("MCallerIDNumValid")
    private @Nullable String mCallerIdNumValid;
    @AsteriskName("MCallerIDNum")
    private @Nullable String mCallerIdNum;
    @AsteriskName("MCallerIDton")
    private @Nullable String mCallerIdTon;
    @AsteriskName("MCallerIDNumPlan")
    private @Nullable String mCallerIdNumPlan;
    @AsteriskName("MCallerIDNumPres")
    private @Nullable String mCallerIdNumPres;
    @AsteriskName("MCallerIDNameValid")
    private @Nullable String mCallerIdNameValid;
    @AsteriskName("MCallerIDName")
    private @Nullable String mCallerIdName;
    @AsteriskName("MCallerIDNameCharSet")
    private @Nullable String mCallerIdNameCharSet;
    @AsteriskName("MCallerIDNamePres")
    private @Nullable String mCallerIdNamePres;
    @AsteriskName("MCallerIDSubaddr")
    private @Nullable String mCallerIdSubaddr;
    @AsteriskName("MCallerIDSubaddrType")
    private @Nullable String mCallerIdSubaddrType;
    @AsteriskName("MCallerIDSubaddrOdd")
    private @Nullable String mCallerIdSubaddrOdd;
    @AsteriskName("MCallerIDPres")
    private @Nullable String mCallerIdPres;
    @AsteriskName("MConnectedIDNumValid")
    private @Nullable String mConnectedIdNumValid;
    @AsteriskName("MConnectedIDNum")
    private @Nullable String mConnectedIdNum;
    @AsteriskName("MConnectedIDton")
    private @Nullable String mConnectedIdTon;
    @AsteriskName("MConnectedIDNumPlan")
    private @Nullable String mConnectedIdNumPlan;
    @AsteriskName("MConnectedIDNumPres")
    private @Nullable String mConnectedIdNumPres;
    @AsteriskName("MConnectedIDNameValid")
    private @Nullable String mConnectedIdNameValid;
    @AsteriskName("MConnectedIDName")
    private @Nullable String mConnectedIdName;
    @AsteriskName("MConnectedIDNameCharSet")
    private @Nullable String mConnectedIdNameCharSet;
    @AsteriskName("MConnectedIDNamePres")
    private @Nullable String mConnectedIdNamePres;
    @AsteriskName("MConnectedIDSubaddr")
    private @Nullable String mConnectedIdSubaddr;
    @AsteriskName("MConnectedIDSubaddrType")
    private @Nullable String mConnectedIdSubaddrType;
    @AsteriskName("MConnectedIDSubaddrOdd")
    private @Nullable String mConnectedIdSubaddrOdd;
    @AsteriskName("MConnectedIDPres")
    private @Nullable String mConnectedIdPres;

    public @Nullable String getMCallerIdNumValid() {
        return mCallerIdNumValid;
    }

    public McidEvent setMCallerIdNumValid(@Nullable String mCallerIdNumValid) {
        this.mCallerIdNumValid = mCallerIdNumValid;
        return this;
    }

    public @Nullable String getMCallerIdNum() {
        return mCallerIdNum;
    }

    public McidEvent setMCallerIdNum(@Nullable String mCallerIdNum) {
        this.mCallerIdNum = mCallerIdNum;
        return this;
    }

    public @Nullable String getMCallerIdTon() {
        return mCallerIdTon;
    }

    public McidEvent setMCallerIdTon(@Nullable String mCallerIdTon) {
        this.mCallerIdTon = mCallerIdTon;
        return this;
    }

    public @Nullable String getMCallerIdNumPlan() {
        return mCallerIdNumPlan;
    }

    public McidEvent setMCallerIdNumPlan(@Nullable String mCallerIdNumPlan) {
        this.mCallerIdNumPlan = mCallerIdNumPlan;
        return this;
    }

    public @Nullable String getMCallerIdNumPres() {
        return mCallerIdNumPres;
    }

    public McidEvent setMCallerIdNumPres(@Nullable String mCallerIdNumPres) {
        this.mCallerIdNumPres = mCallerIdNumPres;
        return this;
    }

    public @Nullable String getMCallerIdNameValid() {
        return mCallerIdNameValid;
    }

    public McidEvent setMCallerIdNameValid(@Nullable String mCallerIdNameValid) {
        this.mCallerIdNameValid = mCallerIdNameValid;
        return this;
    }

    public @Nullable String getMCallerIdName() {
        return mCallerIdName;
    }

    public McidEvent setMCallerIdName(@Nullable String mCallerIdName) {
        this.mCallerIdName = mCallerIdName;
        return this;
    }

    public @Nullable String getMCallerIdNameCharSet() {
        return mCallerIdNameCharSet;
    }

    public McidEvent setMCallerIdNameCharSet(@Nullable String mCallerIdNameCharSet) {
        this.mCallerIdNameCharSet = mCallerIdNameCharSet;
        return this;
    }

    public @Nullable String getMCallerIdNamePres() {
        return mCallerIdNamePres;
    }

    public McidEvent setMCallerIdNamePres(@Nullable String mCallerIdNamePres) {
        this.mCallerIdNamePres = mCallerIdNamePres;
        return this;
    }

    public @Nullable String getMCallerIdSubaddr() {
        return mCallerIdSubaddr;
    }

    public McidEvent setMCallerIdSubaddr(@Nullable String mCallerIdSubaddr) {
        this.mCallerIdSubaddr = mCallerIdSubaddr;
        return this;
    }

    public @Nullable String getMCallerIdSubaddrType() {
        return mCallerIdSubaddrType;
    }

    public McidEvent setMCallerIdSubaddrType(@Nullable String mCallerIdSubaddrType) {
        this.mCallerIdSubaddrType = mCallerIdSubaddrType;
        return this;
    }

    public @Nullable String getMCallerIdSubaddrOdd() {
        return mCallerIdSubaddrOdd;
    }

    public McidEvent setMCallerIdSubaddrOdd(@Nullable String mCallerIdSubaddrOdd) {
        this.mCallerIdSubaddrOdd = mCallerIdSubaddrOdd;
        return this;
    }

    public @Nullable String getMCallerIdPres() {
        return mCallerIdPres;
    }

    public McidEvent setMCallerIdPres(@Nullable String mCallerIdPres) {
        this.mCallerIdPres = mCallerIdPres;
        return this;
    }

    public @Nullable String getMConnectedIdNumValid() {
        return mConnectedIdNumValid;
    }

    public McidEvent setMConnectedIdNumValid(@Nullable String mConnectedIdNumValid) {
        this.mConnectedIdNumValid = mConnectedIdNumValid;
        return this;
    }

    public @Nullable String getMConnectedIdNum() {
        return mConnectedIdNum;
    }

    public McidEvent setMConnectedIdNum(@Nullable String mConnectedIdNum) {
        this.mConnectedIdNum = mConnectedIdNum;
        return this;
    }

    public @Nullable String getMConnectedIdTon() {
        return mConnectedIdTon;
    }

    public McidEvent setMConnectedIdTon(@Nullable String mConnectedIdTon) {
        this.mConnectedIdTon = mConnectedIdTon;
        return this;
    }

    public @Nullable String getMConnectedIdNumPlan() {
        return mConnectedIdNumPlan;
    }

    public McidEvent setMConnectedIdNumPlan(@Nullable String mConnectedIdNumPlan) {
        this.mConnectedIdNumPlan = mConnectedIdNumPlan;
        return this;
    }

    public @Nullable String getMConnectedIdNumPres() {
        return mConnectedIdNumPres;
    }

    public McidEvent setMConnectedIdNumPres(@Nullable String mConnectedIdNumPres) {
        this.mConnectedIdNumPres = mConnectedIdNumPres;
        return this;
    }

    public @Nullable String getMConnectedIdNameValid() {
        return mConnectedIdNameValid;
    }

    public McidEvent setMConnectedIdNameValid(@Nullable String mConnectedIdNameValid) {
        this.mConnectedIdNameValid = mConnectedIdNameValid;
        return this;
    }

    public @Nullable String getMConnectedIdName() {
        return mConnectedIdName;
    }

    public McidEvent setMConnectedIdName(@Nullable String mConnectedIdName) {
        this.mConnectedIdName = mConnectedIdName;
        return this;
    }

    public @Nullable String getMConnectedIdNameCharSet() {
        return mConnectedIdNameCharSet;
    }

    public McidEvent setMConnectedIdNameCharSet(@Nullable String mConnectedIdNameCharSet) {
        this.mConnectedIdNameCharSet = mConnectedIdNameCharSet;
        return this;
    }

    public @Nullable String getMConnectedIdNamePres() {
        return mConnectedIdNamePres;
    }

    public McidEvent setMConnectedIdNamePres(@Nullable String mConnectedIdNamePres) {
        this.mConnectedIdNamePres = mConnectedIdNamePres;
        return this;
    }

    public @Nullable String getMConnectedIdSubaddr() {
        return mConnectedIdSubaddr;
    }

    public McidEvent setMConnectedIdSubaddr(@Nullable String mConnectedIdSubaddr) {
        this.mConnectedIdSubaddr = mConnectedIdSubaddr;
        return this;
    }

    public @Nullable String getMConnectedIdSubaddrType() {
        return mConnectedIdSubaddrType;
    }

    public McidEvent setMConnectedIdSubaddrType(@Nullable String mConnectedIdSubaddrType) {
        this.mConnectedIdSubaddrType = mConnectedIdSubaddrType;
        return this;
    }

    public @Nullable String getMConnectedIdSubaddrOdd() {
        return mConnectedIdSubaddrOdd;
    }

    public McidEvent setMConnectedIdSubaddrOdd(@Nullable String mConnectedIdSubaddrOdd) {
        this.mConnectedIdSubaddrOdd = mConnectedIdSubaddrOdd;
        return this;
    }

    public @Nullable String getMConnectedIdPres() {
        return mConnectedIdPres;
    }

    public McidEvent setMConnectedIdPres(@Nullable String mConnectedIdPres) {
        this.mConnectedIdPres = mConnectedIdPres;
        return this;
    }
}
