package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.graphics.Color;
import rz.h;

/* JADX INFO: loaded from: classes5.dex */
public enum Prompt {
    ERROR(h.tsnackbar_bounced_icon_error, Color.parseColor("#ff0000")),
    WARNING(h.tsnackbar_bounced_icon_warning, Color.parseColor("#f0633d")),
    SUCCESS(h.tsnackbar_bounced_icon_successful, Color.parseColor("#31c27c"));

    private int backgroundColor;
    private int resIcon;

    Prompt(int i11, int i12) {
        this.resIcon = i11;
        this.backgroundColor = i12;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getResIcon() {
        return this.resIcon;
    }

    public void setBackgroundColor(int i11) {
        this.backgroundColor = i11;
    }

    public void setResIcon(int i11) {
        this.resIcon = i11;
    }
}
