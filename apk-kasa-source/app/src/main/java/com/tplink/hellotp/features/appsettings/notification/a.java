package com.tplink.hellotp.features.appsettings.notification;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.model.NotificationSetting;

/* JADX INFO: compiled from: NotificationSettingListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NotificationSetting f12246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f12247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceImageResolver f12248d;

    public DeviceContext a() {
        return this.f12247c;
    }

    public boolean b() {
        NotificationSetting notificationSetting = this.f12246b;
        if (notificationSetting == null) {
            return false;
        }
        return org.apache.commons.lang.b.d(notificationSetting.getEnabled());
    }

    public Drawable c() {
        DeviceImageResolver deviceImageResolver;
        DeviceContext deviceContext = this.f12247c;
        if (deviceContext == null || (deviceImageResolver = this.f12248d) == null) {
            return null;
        }
        return deviceImageResolver.a(deviceContext);
    }

    public String d() {
        return TextUtils.isEmpty(this.f12245a) ? "" : this.f12245a;
    }

    public NotificationSetting e() {
        return this.f12246b;
    }
}
