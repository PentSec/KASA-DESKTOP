package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.DeviceTokenType;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class LoginRequest extends Request {
    private String appType;
    private String clientId;
    private String deviceAddress;
    private String deviceId;
    private String email;
    private String hardwareId;
    private String parentDeviceId;
    private String password;
    private Boolean refreshTokenNeeded;
    private String terminalId;
    private DeviceTokenType tokenType;
    private Boolean useAppServerAuthProvider;
    private Boolean validateDevice;

    public static final class Builder {
        private String appType;
        private String clientId;
        private String deviceAddress;
        private String deviceId;
        private String email;
        private String hardwareId;
        private String parentDeviceId;
        private String password;
        private Boolean refreshTokenNeeded;
        private String terminalId;
        private DeviceTokenType tokenType;
        private Boolean useAppServerAuthProvider;
        private Boolean validateDevice;

        public Builder appType(String str) {
            this.appType = str;
            return this;
        }

        public LoginRequest build() {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setClientId(this.clientId);
            loginRequest.setEmail(this.email);
            loginRequest.setPassword(this.password);
            loginRequest.setDeviceId(this.deviceId);
            loginRequest.setParentDeviceId(this.parentDeviceId);
            loginRequest.setDeviceAddress(this.deviceAddress);
            loginRequest.setHardwareId(this.hardwareId);
            loginRequest.setValidateDevice(this.validateDevice);
            loginRequest.setTokenType(this.tokenType);
            loginRequest.setRefreshTokenNeeded(this.refreshTokenNeeded);
            loginRequest.setAppType(this.appType);
            loginRequest.setTerminalId(this.terminalId);
            loginRequest.setUseAppServerAuthProvider(this.useAppServerAuthProvider);
            return loginRequest;
        }

        public Builder clientId(String str) {
            this.clientId = str;
            return this;
        }

        public Builder deviceAddress(String str) {
            this.deviceAddress = str;
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder email(String str) {
            this.email = str;
            return this;
        }

        public Builder hardwareId(String str) {
            this.hardwareId = str;
            return this;
        }

        public Builder parentDeviceId(String str) {
            this.parentDeviceId = str;
            return this;
        }

        public Builder password(String str) {
            this.password = str;
            return this;
        }

        public Builder refreshTokenNeeded(Boolean bool) {
            this.refreshTokenNeeded = bool;
            return this;
        }

        public Builder terminalId(String str) {
            this.terminalId = str;
            return this;
        }

        public Builder tokenType(DeviceTokenType deviceTokenType) {
            this.tokenType = deviceTokenType;
            return this;
        }

        public Builder useAppServerAuthProvider(Boolean bool) {
            this.useAppServerAuthProvider = bool;
            return this;
        }

        public Builder validateDevice(Boolean bool) {
            this.validateDevice = bool;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAppType() {
        return this.appType;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEmail() {
        return this.email;
    }

    public String getHardwareId() {
        return this.hardwareId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "login";
    }

    public String getParentDeviceId() {
        return this.parentDeviceId;
    }

    public String getPassword() {
        return this.password;
    }

    public Boolean getRefreshTokenNeeded() {
        return this.refreshTokenNeeded;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public DeviceTokenType getTokenType() {
        return this.tokenType;
    }

    public Boolean getUseAppServerAuthProvider() {
        return this.useAppServerAuthProvider;
    }

    public Boolean getValidateDevice() {
        return this.validateDevice;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setDeviceAddress(String str) {
        this.deviceAddress = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setHardwareId(String str) {
        this.hardwareId = str;
    }

    public void setParentDeviceId(String str) {
        this.parentDeviceId = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setRefreshTokenNeeded(Boolean bool) {
        this.refreshTokenNeeded = bool;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public void setTokenType(DeviceTokenType deviceTokenType) {
        this.tokenType = deviceTokenType;
    }

    public void setUseAppServerAuthProvider(Boolean bool) {
        this.useAppServerAuthProvider = bool;
    }

    public void setValidateDevice(Boolean bool) {
        this.validateDevice = bool;
    }
}
