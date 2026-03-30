package com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;

/* JADX INFO: loaded from: classes6.dex */
public class EditPresetRule {
    private int index;
    private LightStateBean state;

    public int getIndex() {
        return this.index;
    }

    public LightStateBean getState() {
        return this.state;
    }

    public void setIndex(int i11) {
        this.index = i11;
    }

    public void setState(LightStateBean lightStateBean) {
        this.state = lightStateBean;
    }
}
