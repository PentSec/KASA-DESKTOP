package com.tplink.hellotp.features.feedback;

import android.os.Build;
import android.text.TextUtils;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplinkra.iot.App;
import com.tplinkra.iot.UserDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.userfeedback.model.UserFeedback;
import java.util.List;

/* JADX INFO: compiled from: UserFeedbackBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<DeviceContextImpl> f17751e;

    d() {
    }

    private void c(UserFeedback userFeedback) {
        if (TextUtils.isEmpty(this.f17748b) || TextUtils.isEmpty(this.f17749c)) {
            return;
        }
        App app = new App();
        app.setAppName(this.f17748b);
        app.setAppVersion(this.f17749c);
        app.setAppType(AppPlatform.ANDROID);
        userFeedback.setApp(app);
    }

    private void e(UserFeedback userFeedback) {
        if (TextUtils.isEmpty(this.f17747a)) {
            return;
        }
        userFeedback.setComments(this.f17747a);
    }

    private void g(UserFeedback userFeedback) {
        List<DeviceContextImpl> list = this.f17751e;
        if (list == null || list.isEmpty()) {
            return;
        }
        userFeedback.setDevices(this.f17751e);
    }

    private void i(UserFeedback userFeedback) {
        if (TextUtils.isEmpty(this.f17750d)) {
            return;
        }
        userFeedback.setTimezoneId(this.f17750d);
    }

    private void j(UserFeedback userFeedback) {
        UserDevice userDevice = new UserDevice();
        userDevice.setManufacturer(Build.MANUFACTURER);
        userDevice.setModel(Build.MODEL);
        userDevice.setOsVersion(Build.VERSION.RELEASE);
        userFeedback.setUserDevice(userDevice);
    }

    public UserFeedback a() {
        UserFeedback userFeedback = new UserFeedback();
        j(userFeedback);
        e(userFeedback);
        c(userFeedback);
        i(userFeedback);
        g(userFeedback);
        return userFeedback;
    }

    public d b(String str, String str2) {
        this.f17748b = str;
        this.f17749c = str2;
        return this;
    }

    public d d(String str) {
        this.f17747a = str;
        return this;
    }

    public d f(List<DeviceContextImpl> list) {
        this.f17751e = list;
        return this;
    }

    public d h(String str) {
        this.f17750d = str;
        return this;
    }
}
