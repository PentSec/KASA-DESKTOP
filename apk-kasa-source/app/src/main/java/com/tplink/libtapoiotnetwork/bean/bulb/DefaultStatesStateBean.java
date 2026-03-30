package com.tplink.libtapoiotnetwork.bean.bulb;

import androidx.annotation.Nullable;
import com.google.gson.h;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import xc0.b;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultStatesStateBean extends LightStateBean {
    public DefaultStatesStateBean() {
    }

    public h toJsonTree() {
        return b.j(this);
    }

    public DefaultStatesStateBean(@Nullable LightStateBean lightStateBean) {
        super(lightStateBean);
    }
}
