package com.tplink.libtpnetwork.IoTNetwork.bean.group;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GroupPresetBean implements Serializable {
    private List<Integer> brightness = new ArrayList();
    private List<LightStateBean> states = new ArrayList();

    public List<Integer> getBrightness() {
        return this.brightness;
    }

    public List<LightStateBean> getStates() {
        return this.states;
    }

    public void setBrightness(List<Integer> list) {
        this.brightness = list;
    }

    public void setStates(List<LightStateBean> list) {
        this.states = list;
    }
}
