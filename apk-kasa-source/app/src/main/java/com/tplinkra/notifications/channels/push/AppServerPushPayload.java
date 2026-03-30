package com.tplinkra.notifications.channels.push;

import com.tplinkra.notifications.channels.push.android.AndroidPayload;
import com.tplinkra.notifications.channels.push.ios.IOSPayload;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerPushPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AndroidPayload f73459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOSPayload f73460b;

    public AndroidPayload getAndroid() {
        return this.f73459a;
    }

    public IOSPayload getIos() {
        return this.f73460b;
    }

    public void setAndroid(AndroidPayload androidPayload) {
        this.f73459a = androidPayload;
    }

    public void setIos(IOSPayload iOSPayload) {
        this.f73460b = iOSPayload;
    }
}
