package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: MotionSensorFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/d;", "", "Lyq/e;", "b", "Lyq/e;", "c", "()Lyq/e;", "SetNightLight", "a", "BuildSmartAlarm", "d", "SetAutomaticLighting", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40007a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SetNightLight = new FeaturedActionIntro("FA_SetNightLight", R.string.scene_set_night_light_title, R.string.scene_set_night_light_smart_name, R.string.scene_set_night_light_desc, R.drawable.scene_set_night_light_t100, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro BuildSmartAlarm = new FeaturedActionIntro("FA_BuildSmartAlarm", R.string.scene_build_smart_alarm_when_away_home_title, R.string.scene_build_smart_alarm_motion_sensor_smart_name, R.string.scene_build_smart_alarm_motion_sensor_selected_hubs_desc, R.drawable.scene_build_smart_alarm_t100, null, 32, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SetAutomaticLighting = new FeaturedActionIntro("FA_SetAutomaticLighting", R.string.scene_set_automatic_lighting_title, R.string.scene_set_automatic_lighting_smart_name, R.string.scene_set_automatic_lighting_desc, R.drawable.scene_set_automatic_lighting_t100, null, 32, null);

    private d() {
    }

    public final FeaturedActionIntro a() {
        return BuildSmartAlarm;
    }

    public final FeaturedActionIntro b() {
        return SetAutomaticLighting;
    }

    public final FeaturedActionIntro c() {
        return SetNightLight;
    }
}
