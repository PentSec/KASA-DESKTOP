package com.tplinkra.kasadevicecapability.model;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.traits.Trait;
import com.tplinkra.devicecapability.triggers.Trigger;
import com.tplinkra.kasadevicecapability.model.internal.DeviceMeta;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceMeta f73195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Trait> f73196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Trigger> f73197d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f73198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceMeta f73199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<Trait> f73200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<Trigger> f73201d;

        private Builder() {
        }

        public static Builder a() {
            return new Builder();
        }

        public KasaDevice b() {
            KasaDevice kasaDevice = new KasaDevice();
            kasaDevice.setType(this.f73198a);
            kasaDevice.setMeta(this.f73199b);
            kasaDevice.setTraits(this.f73200c);
            kasaDevice.setTriggers(this.f73201d);
            return kasaDevice;
        }

        public Builder c(DeviceMeta deviceMeta) {
            this.f73199b = deviceMeta;
            return this;
        }

        public Builder d(List<Trait> list) {
            this.f73200c = list;
            return this;
        }

        public Builder e(List<Trigger> list) {
            this.f73201d = list;
            return this;
        }

        public Builder f(String str) {
            this.f73198a = str;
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
        KasaDevice kasaDevice = (KasaDevice) obj;
        return Utils.z(this.f73194a, kasaDevice.f73194a) && Utils.y(this.f73195b, kasaDevice.f73195b);
    }

    public DeviceMeta getMeta() {
        return this.f73195b;
    }

    public List<Trait> getTraits() {
        return this.f73196c;
    }

    public List<Trigger> getTriggers() {
        return this.f73197d;
    }

    public String getType() {
        return this.f73194a;
    }

    public void setMeta(DeviceMeta deviceMeta) {
        this.f73195b = deviceMeta;
    }

    public void setTraits(List<Trait> list) {
        this.f73196c = list;
    }

    public void setTriggers(List<Trigger> list) {
        this.f73197d = list;
    }

    public void setType(String str) {
        this.f73194a = str;
    }
}
