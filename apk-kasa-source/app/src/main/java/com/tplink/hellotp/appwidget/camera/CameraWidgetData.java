package com.tplink.hellotp.appwidget.camera;

/* JADX INFO: loaded from: classes3.dex */
public class CameraWidgetData {
    private String deviceId;
    private int widgetId;

    public CameraWidgetData(int i11, String str) {
        this.widgetId = i11;
        this.deviceId = str;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getWidgetId() {
        return this.widgetId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setWidgetId(int i11) {
        this.widgetId = i11;
    }
}
