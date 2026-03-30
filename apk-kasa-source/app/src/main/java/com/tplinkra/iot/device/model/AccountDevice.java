package com.tplinkra.iot.device.model;

import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class AccountDevice {
    private Long accountId;
    private Date createdOn;
    private DeviceContextImpl device;
    private String role;
    private Date updatedOn;

    public static final class Builder {
        private Long accountId;
        private Date createdOn;
        private DeviceContextImpl device;
        private String role;
        private Date updatedOn;

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public AccountDevice build() {
            AccountDevice accountDevice = new AccountDevice();
            accountDevice.setAccountId(this.accountId);
            accountDevice.setDevice(this.device);
            accountDevice.setRole(this.role);
            accountDevice.setCreatedOn(this.createdOn);
            accountDevice.setUpdatedOn(this.updatedOn);
            return accountDevice;
        }

        public Builder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public Builder device(DeviceContextImpl deviceContextImpl) {
            this.device = deviceContextImpl;
            return this;
        }

        public Builder role(String str) {
            this.role = str;
            return this;
        }

        public Builder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public DeviceContextImpl getDevice() {
        return this.device;
    }

    public String getRole() {
        return this.role;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setDevice(DeviceContextImpl deviceContextImpl) {
        this.device = deviceContextImpl;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
