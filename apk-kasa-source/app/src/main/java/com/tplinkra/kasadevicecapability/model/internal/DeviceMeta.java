package com.tplinkra.kasadevicecapability.model.internal;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceMeta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Attributes f73233d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f73234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f73235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f73236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Attributes f73237d;

        private Builder() {
        }

        public static Builder a() {
            return new Builder();
        }

        public Builder b(Attributes attributes) {
            this.f73237d = attributes;
            return this;
        }

        public DeviceMeta c() {
            DeviceMeta deviceMeta = new DeviceMeta();
            deviceMeta.setDeviceType(this.f73234a);
            deviceMeta.setModel(this.f73235b);
            deviceMeta.setHardwareVersion(this.f73236c);
            deviceMeta.setAttributes(this.f73237d);
            return deviceMeta;
        }

        public Builder d(String str) {
            this.f73234a = str;
            return this;
        }

        public Builder e(String str) {
            this.f73236c = str;
            return this;
        }

        public Builder f(String str) {
            this.f73235b = str;
            return this;
        }
    }

    public static Builder a() {
        return Builder.a();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        DeviceMeta deviceMeta = (DeviceMeta) obj;
        return Utils.z(getDeviceType(), deviceMeta.getDeviceType()) && Utils.z(getModel(), deviceMeta.getModel()) && Utils.z(getHardwareVersion(), deviceMeta.getHardwareVersion());
    }

    public Attributes getAttributes() {
        return this.f73233d;
    }

    public String getDeviceType() {
        return this.f73230a;
    }

    public String getHardwareVersion() {
        return this.f73232c;
    }

    public String getModel() {
        return this.f73231b;
    }

    public void setAttributes(Attributes attributes) {
        this.f73233d = attributes;
    }

    public void setDeviceType(String str) {
        this.f73230a = str;
    }

    public void setHardwareVersion(String str) {
        this.f73232c = str;
    }

    public void setModel(String str) {
        this.f73231b = str;
    }
}
