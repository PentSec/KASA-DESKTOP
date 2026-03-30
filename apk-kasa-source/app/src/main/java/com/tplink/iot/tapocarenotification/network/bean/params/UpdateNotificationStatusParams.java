package com.tplink.iot.tapocarenotification.network.bean.params;

/* JADX INFO: loaded from: classes5.dex */
public class UpdateNotificationStatusParams {
    private Boolean enable;
    private int type;

    public Boolean getEnable() {
        return this.enable;
    }

    public int getType() {
        return this.type;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public String toString() {
        return "NotificationEnableParams{type=" + this.type + ", enable=" + this.enable + '}';
    }
}
