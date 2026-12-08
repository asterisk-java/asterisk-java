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
    private String mCallerIdNumValid;
    @AsteriskName("MCallerIDNum")
    private String mCallerIdNum;
    @AsteriskName("MCallerIDton")
    private String mCallerIdTon;
    @AsteriskName("MCallerIDNumPlan")
    private String mCallerIdNumPlan;
    @AsteriskName("MCallerIDNumPres")
    private String mCallerIdNumPres;
    @AsteriskName("MCallerIDNameValid")
    private String mCallerIdNameValid;
    @AsteriskName("MCallerIDName")
    private String mCallerIdName;
    @AsteriskName("MCallerIDNameCharSet")
    private String mCallerIdNameCharSet;
    @AsteriskName("MCallerIDNamePres")
    private String mCallerIdNamePres;
    @AsteriskName("MCallerIDSubaddr")
    private String mCallerIdSubaddr;
    @AsteriskName("MCallerIDSubaddrType")
    private String mCallerIdSubaddrType;
    @AsteriskName("MCallerIDSubaddrOdd")
    private String mCallerIdSubaddrOdd;
    @AsteriskName("MCallerIDPres")
    private String mCallerIdPres;
    @AsteriskName("MConnectedIDNumValid")
    private String mConnectedIdNumValid;
    @AsteriskName("MConnectedIDNum")
    private String mConnectedIdNum;
    @AsteriskName("MConnectedIDton")
    private String mConnectedIdTon;
    @AsteriskName("MConnectedIDNumPlan")
    private String mConnectedIdNumPlan;
    @AsteriskName("MConnectedIDNumPres")
    private String mConnectedIdNumPres;
    @AsteriskName("MConnectedIDNameValid")
    private String mConnectedIdNameValid;
    @AsteriskName("MConnectedIDName")
    private String mConnectedIdName;
    @AsteriskName("MConnectedIDNameCharSet")
    private String mConnectedIdNameCharSet;
    @AsteriskName("MConnectedIDNamePres")
    private String mConnectedIdNamePres;
    @AsteriskName("MConnectedIDSubaddr")
    private String mConnectedIdSubaddr;
    @AsteriskName("MConnectedIDSubaddrType")
    private String mConnectedIdSubaddrType;
    @AsteriskName("MConnectedIDSubaddrOdd")
    private String mConnectedIdSubaddrOdd;
    @AsteriskName("MConnectedIDPres")
    private String mConnectedIdPres;

    public String getMCallerIdNumValid() {
        return mCallerIdNumValid;
    }

    public McidEvent setMCallerIdNumValid(String mCallerIdNumValid) {
        this.mCallerIdNumValid = mCallerIdNumValid;
        return this;
    }

    public String getMCallerIdNum() {
        return mCallerIdNum;
    }

    public McidEvent setMCallerIdNum(String mCallerIdNum) {
        this.mCallerIdNum = mCallerIdNum;
        return this;
    }

    public String getMCallerIdTon() {
        return mCallerIdTon;
    }

    public McidEvent setMCallerIdTon(String mCallerIdTon) {
        this.mCallerIdTon = mCallerIdTon;
        return this;
    }

    public String getMCallerIdNumPlan() {
        return mCallerIdNumPlan;
    }

    public McidEvent setMCallerIdNumPlan(String mCallerIdNumPlan) {
        this.mCallerIdNumPlan = mCallerIdNumPlan;
        return this;
    }

    public String getMCallerIdNumPres() {
        return mCallerIdNumPres;
    }

    public McidEvent setMCallerIdNumPres(String mCallerIdNumPres) {
        this.mCallerIdNumPres = mCallerIdNumPres;
        return this;
    }

    public String getMCallerIdNameValid() {
        return mCallerIdNameValid;
    }

    public McidEvent setMCallerIdNameValid(String mCallerIdNameValid) {
        this.mCallerIdNameValid = mCallerIdNameValid;
        return this;
    }

    public String getMCallerIdName() {
        return mCallerIdName;
    }

    public McidEvent setMCallerIdName(String mCallerIdName) {
        this.mCallerIdName = mCallerIdName;
        return this;
    }

    public String getMCallerIdNameCharSet() {
        return mCallerIdNameCharSet;
    }

    public McidEvent setMCallerIdNameCharSet(String mCallerIdNameCharSet) {
        this.mCallerIdNameCharSet = mCallerIdNameCharSet;
        return this;
    }

    public String getMCallerIdNamePres() {
        return mCallerIdNamePres;
    }

    public McidEvent setMCallerIdNamePres(String mCallerIdNamePres) {
        this.mCallerIdNamePres = mCallerIdNamePres;
        return this;
    }

    public String getMCallerIdSubaddr() {
        return mCallerIdSubaddr;
    }

    public McidEvent setMCallerIdSubaddr(String mCallerIdSubaddr) {
        this.mCallerIdSubaddr = mCallerIdSubaddr;
        return this;
    }

    public String getMCallerIdSubaddrType() {
        return mCallerIdSubaddrType;
    }

    public McidEvent setMCallerIdSubaddrType(String mCallerIdSubaddrType) {
        this.mCallerIdSubaddrType = mCallerIdSubaddrType;
        return this;
    }

    public String getMCallerIdSubaddrOdd() {
        return mCallerIdSubaddrOdd;
    }

    public McidEvent setMCallerIdSubaddrOdd(String mCallerIdSubaddrOdd) {
        this.mCallerIdSubaddrOdd = mCallerIdSubaddrOdd;
        return this;
    }

    public String getMCallerIdPres() {
        return mCallerIdPres;
    }

    public McidEvent setMCallerIdPres(String mCallerIdPres) {
        this.mCallerIdPres = mCallerIdPres;
        return this;
    }

    public String getMConnectedIdNumValid() {
        return mConnectedIdNumValid;
    }

    public McidEvent setMConnectedIdNumValid(String mConnectedIdNumValid) {
        this.mConnectedIdNumValid = mConnectedIdNumValid;
        return this;
    }

    public String getMConnectedIdNum() {
        return mConnectedIdNum;
    }

    public McidEvent setMConnectedIdNum(String mConnectedIdNum) {
        this.mConnectedIdNum = mConnectedIdNum;
        return this;
    }

    public String getMConnectedIdTon() {
        return mConnectedIdTon;
    }

    public McidEvent setMConnectedIdTon(String mConnectedIdTon) {
        this.mConnectedIdTon = mConnectedIdTon;
        return this;
    }

    public String getMConnectedIdNumPlan() {
        return mConnectedIdNumPlan;
    }

    public McidEvent setMConnectedIdNumPlan(String mConnectedIdNumPlan) {
        this.mConnectedIdNumPlan = mConnectedIdNumPlan;
        return this;
    }

    public String getMConnectedIdNumPres() {
        return mConnectedIdNumPres;
    }

    public McidEvent setMConnectedIdNumPres(String mConnectedIdNumPres) {
        this.mConnectedIdNumPres = mConnectedIdNumPres;
        return this;
    }

    public String getMConnectedIdNameValid() {
        return mConnectedIdNameValid;
    }

    public McidEvent setMConnectedIdNameValid(String mConnectedIdNameValid) {
        this.mConnectedIdNameValid = mConnectedIdNameValid;
        return this;
    }

    public String getMConnectedIdName() {
        return mConnectedIdName;
    }

    public McidEvent setMConnectedIdName(String mConnectedIdName) {
        this.mConnectedIdName = mConnectedIdName;
        return this;
    }

    public String getMConnectedIdNameCharSet() {
        return mConnectedIdNameCharSet;
    }

    public McidEvent setMConnectedIdNameCharSet(String mConnectedIdNameCharSet) {
        this.mConnectedIdNameCharSet = mConnectedIdNameCharSet;
        return this;
    }

    public String getMConnectedIdNamePres() {
        return mConnectedIdNamePres;
    }

    public McidEvent setMConnectedIdNamePres(String mConnectedIdNamePres) {
        this.mConnectedIdNamePres = mConnectedIdNamePres;
        return this;
    }

    public String getMConnectedIdSubaddr() {
        return mConnectedIdSubaddr;
    }

    public McidEvent setMConnectedIdSubaddr(String mConnectedIdSubaddr) {
        this.mConnectedIdSubaddr = mConnectedIdSubaddr;
        return this;
    }

    public String getMConnectedIdSubaddrType() {
        return mConnectedIdSubaddrType;
    }

    public McidEvent setMConnectedIdSubaddrType(String mConnectedIdSubaddrType) {
        this.mConnectedIdSubaddrType = mConnectedIdSubaddrType;
        return this;
    }

    public String getMConnectedIdSubaddrOdd() {
        return mConnectedIdSubaddrOdd;
    }

    public McidEvent setMConnectedIdSubaddrOdd(String mConnectedIdSubaddrOdd) {
        this.mConnectedIdSubaddrOdd = mConnectedIdSubaddrOdd;
        return this;
    }

    public String getMConnectedIdPres() {
        return mConnectedIdPres;
    }

    public McidEvent setMConnectedIdPres(String mConnectedIdPres) {
        this.mConnectedIdPres = mConnectedIdPres;
        return this;
    }
}
