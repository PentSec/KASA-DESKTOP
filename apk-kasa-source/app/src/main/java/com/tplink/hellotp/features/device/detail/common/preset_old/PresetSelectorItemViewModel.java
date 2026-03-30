package com.tplink.hellotp.features.device.detail.common.preset_old;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: loaded from: classes3.dex */
public class PresetSelectorItemViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f13514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f13517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f13518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f13519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LightState f13520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Type f13521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f13522i;

    public enum Type {
        OFF("off"),
        GENTLE_OFF("gentle_off"),
        AUTO_WHITE("auto_white"),
        PRESET(EnumAutoLightControlType.TYPE_PRESET),
        CUSTOM("custom"),
        EMPTY("empty");

        private String value;

        Type(String str) {
            this.value = str;
        }

        @Nullable
        public static Type fromValue(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (Type type : values()) {
                if (type.getValue().equalsIgnoreCase(str)) {
                    return type;
                }
            }
            return null;
        }

        public String getValue() {
            return this.value;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f13523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f13524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f13526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f13527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f13528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private LightState f13529g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Type f13530h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f13531i;

        public PresetSelectorItemViewModel a() {
            return new PresetSelectorItemViewModel(this.f13523a, this.f13524b, this.f13525c, this.f13526d, this.f13527e, this.f13528f, this.f13529g, this.f13530h, this.f13531i);
        }

        public a b(Integer num) {
            this.f13528f = num;
            return this;
        }

        public a c(Integer num) {
            this.f13523a = num;
            return this;
        }

        public a d(String str) {
            this.f13524b = str;
            return this;
        }

        public a e(Boolean bool) {
            this.f13527e = bool;
            return this;
        }

        public a f(LightState lightState) {
            this.f13529g = lightState;
            return this;
        }

        public a g(Boolean bool) {
            this.f13531i = bool;
            return this;
        }

        public a h(String str) {
            this.f13525c = str;
            return this;
        }

        public a i(Type type) {
            this.f13530h = type;
            return this;
        }
    }

    public PresetSelectorItemViewModel(Integer num, String str, String str2, Boolean bool, Boolean bool2, Integer num2, LightState lightState, Type type, Boolean bool3) {
        this.f13514a = num;
        this.f13515b = str;
        this.f13516c = str2;
        this.f13517d = bool;
        this.f13518e = bool2;
        this.f13519f = num2;
        this.f13520g = lightState;
        this.f13521h = type;
        this.f13522i = bool3;
    }

    public Integer a() {
        return this.f13519f;
    }

    public Integer b() {
        return this.f13514a;
    }

    public String c() {
        return this.f13515b;
    }

    public LightState d() {
        return this.f13520g;
    }

    public String e() {
        return this.f13516c;
    }

    public Type f() {
        return this.f13521h;
    }

    public Boolean g() {
        return this.f13518e;
    }

    public Boolean h() {
        return this.f13517d;
    }

    public Boolean i() {
        return this.f13522i;
    }

    public void j(Boolean bool) {
        this.f13517d = bool;
    }
}
