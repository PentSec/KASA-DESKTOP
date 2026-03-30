package com.tplink.libtapoiotnetwork.bean.bulb;

import androidx.annotation.Nullable;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.io.Serializable;
import java.util.List;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultStatesBean implements Serializable {
    public static final String KEY_BRIGHTNESS = "brightness";
    public static final String KEY_RE_POWER_TYPE = "re_power_type";
    public static final String KEY_RE_POWER_TYPE_CAPABILITY = "re_power_type_capability";
    public static final String KEY_SPEED = "re_power_fan_speed";
    public static final String KEY_STATE = "state";
    public static final String KEY_TYPE = "type";
    public static final String REPOWER_CAPABILITY_ALWAYS_OFF = "always_off";
    public static final String REPOWER_CAPABILITY_ALWAYS_ON = "always_on";
    public static final String REPOWER_CAPABILITY_LAST_STATES = "last_states";
    public static final String REPOWER_CAPABILITY_TOGGLE_STATES = "toggle_states";
    public static final String TYPE_CUSTOM = "custom";
    public static final String TYPE_LAST_STATES = "last_states";
    public static final String TYPE_REPOWER_ALWAYS_ON = "always_on";
    public static final String TYPE_TOGGLE_STATES = "toggle_states";
    private BrightnessBean brightness;

    @Nullable
    @c(KEY_RE_POWER_TYPE)
    private String rePowerType;

    @Nullable
    @c(KEY_RE_POWER_TYPE_CAPABILITY)
    private List<String> rePowerTypeCapability;

    @Nullable
    @c(KEY_SPEED)
    private Integer speed;

    @Nullable
    private DefaultStatesStateBean state;
    private String type;

    public static class BrightnessBean implements Serializable {
        private String type;
        private Integer value;

        public String getType() {
            return this.type;
        }

        public int getValue() {
            Integer num = this.value;
            if (num == null) {
                return 1;
            }
            return num.intValue();
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setValue(Integer num) {
            this.value = num;
        }
    }

    public DefaultStatesBean() {
    }

    public BrightnessBean getBrightness() {
        return this.brightness;
    }

    public LightStateBean getLightState() {
        return this.state;
    }

    @Nullable
    public Integer getRePowerSpeed() {
        return this.speed;
    }

    @Nullable
    public String getRePowerType() {
        return this.rePowerType;
    }

    @Nullable
    public List<String> getRePowerTypeCapability() {
        return this.rePowerTypeCapability;
    }

    @Nullable
    public DefaultStatesStateBean getState() {
        return this.state;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSupportRepowerAlwaysOff() {
        List<String> list = this.rePowerTypeCapability;
        if (list != null) {
            return list.contains(REPOWER_CAPABILITY_ALWAYS_OFF);
        }
        return false;
    }

    public boolean isSupportRepowerToggleStates() {
        List<String> list = this.rePowerTypeCapability;
        if (list != null) {
            return list.contains("toggle_states");
        }
        return false;
    }

    public boolean isSupportRepowerType() {
        return this.rePowerType != null;
    }

    public void setBrightness(BrightnessBean brightnessBean) {
        this.brightness = brightnessBean;
    }

    public void setLightState(LightStateBean lightStateBean) {
        this.state = new DefaultStatesStateBean(lightStateBean);
    }

    public void setRePowerSpeed(@Nullable Integer num) {
        this.speed = num;
    }

    public void setRePowerType(@Nullable String str) {
        this.rePowerType = str;
    }

    public void setRePowerTypeCapability(@Nullable List<String> list) {
        this.rePowerTypeCapability = list;
    }

    public void setState(@Nullable DefaultStatesStateBean defaultStatesStateBean) {
        this.state = defaultStatesStateBean;
    }

    public void setType(String str) {
        this.type = str;
    }

    public h toJsonTree() {
        if (this.brightness != null) {
            j jVar = new j();
            jVar.o(KEY_BRIGHTNESS, b.j(this.brightness));
            return jVar;
        }
        j jVar2 = new j();
        jVar2.r("type", this.type);
        DefaultStatesStateBean defaultStatesStateBean = this.state;
        if (defaultStatesStateBean != null) {
            jVar2.o(KEY_STATE, defaultStatesStateBean.toJsonTree());
        }
        String str = this.rePowerType;
        if (str != null) {
            jVar2.r(KEY_RE_POWER_TYPE, str);
        }
        List<String> list = this.rePowerTypeCapability;
        if (list != null) {
            jVar2.o(KEY_RE_POWER_TYPE_CAPABILITY, b.j(list));
        }
        Integer num = this.speed;
        if (num != null) {
            jVar2.q(KEY_SPEED, num);
        }
        return jVar2;
    }

    public DefaultStatesBean(String str, @Nullable DefaultStatesStateBean defaultStatesStateBean) {
        this.type = str;
        this.state = defaultStatesStateBean;
    }

    public DefaultStatesBean(String str, @Nullable DefaultStatesStateBean defaultStatesStateBean, @Nullable String str2) {
        this.type = str;
        this.state = defaultStatesStateBean;
        this.rePowerType = str2;
    }
}
