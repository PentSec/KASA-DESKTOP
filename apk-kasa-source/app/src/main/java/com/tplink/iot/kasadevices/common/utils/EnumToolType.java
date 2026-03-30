package com.tplink.iot.kasadevices.common.utils;

import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumToolType {
    SCHEDULE(q.b(R.string.schedule_title)),
    AWAYMODE(q.b(R.string.plug_away_mode)),
    TIMER(q.b(R.string.timer_title));

    public String typeName;

    EnumToolType(String str) {
        this.typeName = str;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }
}
