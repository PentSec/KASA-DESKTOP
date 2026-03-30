package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: ContactSensorFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/b;", "", "Lyq/e;", "b", "Lyq/e;", "a", "()Lyq/e;", "BuildSmartAlarm", "c", "LightWayWhenArrivingHome", "d", "SecureDoorOrWindow", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f39979a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro BuildSmartAlarm = new FeaturedActionIntro("FA_BuildSmartAlarm", R.string.scene_build_smart_alarm_when_sleep_title, R.string.scene_build_smart_alarm_contact_sensor_smart_name, R.string.scene_build_smart_alarm_contact_sensor_selected_hubs_desc, R.drawable.scene_build_smart_alarm_t110, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro LightWayWhenArrivingHome = new FeaturedActionIntro("FA_LightWayWhenArrivingHome", R.string.scene_light_way_when_arriving_home_title, R.string.scene_light_way_when_arriving_home_smart_name, R.string.scene_light_way_when_arriving_home_desc, R.drawable.scene_light_way_when_arriving_home, null, 32, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SecureDoorOrWindow = new FeaturedActionIntro("FA_SecureDoorOrWindow", R.string.scene_secure_door_or_window_title, R.string.scene_secure_door_or_window_smart_name, R.string.scene_secure_door_or_window_desc, R.drawable.scene_secure_door_or_window, null, 32, null);

    private b() {
    }

    public final FeaturedActionIntro a() {
        return BuildSmartAlarm;
    }

    public final FeaturedActionIntro b() {
        return LightWayWhenArrivingHome;
    }

    public final FeaturedActionIntro c() {
        return SecureDoorOrWindow;
    }
}
