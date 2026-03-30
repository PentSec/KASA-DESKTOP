package com.tplink.hellotp.model;

import android.text.TextUtils;
import com.tplinkra.iot.events.EventConstants;
import x7.j;

/* JADX INFO: loaded from: classes3.dex */
public class RouterLedStatus extends j {
    public RouterLedStatus() {
        this.f92558a = new String[]{"com.tplink.routercontrol.led_status"};
        this.f92559b = new String[1];
    }

    public String getLedStatus() {
        return TextUtils.isEmpty(this.f92559b[0]) ? EventConstants.Device.NAME_OFF : this.f92559b[0];
    }

    public void setLedStatus(String str) {
        this.f92559b[0] = str;
    }
}
