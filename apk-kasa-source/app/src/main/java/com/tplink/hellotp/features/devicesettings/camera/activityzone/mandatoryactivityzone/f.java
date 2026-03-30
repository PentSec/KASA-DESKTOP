package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupPersistence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;", "", "", "deviceId", "", "isRequired", "Lpf0/j;", "d", "a", "b", "c", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "activityZoneSetupPersistence", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences activityZoneSetupPersistence;

    public f(Context context) {
        j.h(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("SHARE_PREF_ACTIVITY_ZONE_SETUP", 0);
        j.g(sharedPreferences, "context.getSharedPrefere…UP, Context.MODE_PRIVATE)");
        this.activityZoneSetupPersistence = sharedPreferences;
    }

    public final boolean a(String deviceId) {
        j.h(deviceId, "deviceId");
        if (TextUtils.isEmpty(deviceId)) {
            return false;
        }
        return this.activityZoneSetupPersistence.contains(deviceId);
    }

    public final boolean b(String deviceId) {
        j.h(deviceId, "deviceId");
        if (TextUtils.isEmpty(deviceId)) {
            return false;
        }
        return this.activityZoneSetupPersistence.getBoolean(deviceId, false);
    }

    public final void c(String deviceId) {
        j.h(deviceId, "deviceId");
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        this.activityZoneSetupPersistence.edit().remove(deviceId).apply();
    }

    public final void d(String deviceId, boolean z11) {
        j.h(deviceId, "deviceId");
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        this.activityZoneSetupPersistence.edit().putBoolean(deviceId, z11).apply();
    }
}
