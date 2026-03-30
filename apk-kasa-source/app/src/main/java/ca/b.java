package ca;

import aa.e;
import android.graphics.drawable.Drawable;
import com.tplinkra.notifications.model.NotificationSetting;

/* JADX INFO: compiled from: SettingItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NotificationSetting f1863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f1864b;

    public b(NotificationSetting notificationSetting, e eVar) {
        this.f1863a = notificationSetting;
        this.f1864b = eVar;
    }

    public String a() {
        NotificationSetting notificationSetting;
        e eVar = this.f1864b;
        return (eVar == null || (notificationSetting = this.f1863a) == null) ? "" : eVar.h(notificationSetting);
    }

    public boolean b() {
        return org.apache.commons.lang.b.d(this.f1863a.getEnabled());
    }

    public Drawable c() {
        NotificationSetting notificationSetting;
        e eVar = this.f1864b;
        if (eVar == null || (notificationSetting = this.f1863a) == null) {
            return null;
        }
        return eVar.g(notificationSetting);
    }

    public String d() {
        NotificationSetting notificationSetting;
        e eVar = this.f1864b;
        return (eVar == null || (notificationSetting = this.f1863a) == null) ? "" : eVar.i(notificationSetting);
    }

    public NotificationSetting e() {
        return this.f1863a;
    }
}
