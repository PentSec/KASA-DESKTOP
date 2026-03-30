package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: HubFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/c;", "", "Lyq/e;", "b", "Lyq/e;", "c", "()Lyq/e;", "LeaveHomeWithConfidence", "f", "SleepWithPeaceOfMind", "d", "e", "SecureDoorOrWindow", "BuildSmartDoorbell", "a", "BuildNeedHelpButton", "g", "PersonDetectionAlarm", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f40000a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro LeaveHomeWithConfidence = new FeaturedActionIntro("FA_LeaveHomeWithConfidence", R.string.scene_build_smart_alarm_when_away_home_title, R.string.scene_build_smart_alarm_motion_sensor_smart_name, R.string.scene_build_smart_alarm_motion_sensor_the_hub_desc, R.drawable.scene_build_smart_alarm_t100, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SleepWithPeaceOfMind = new FeaturedActionIntro("FA_SleepWithPeaceOfMind", R.string.scene_build_smart_alarm_when_sleep_title, R.string.scene_build_smart_alarm_contact_sensor_smart_name, R.string.scene_build_smart_alarm_contact_sensor_desc, R.drawable.scene_build_smart_alarm_t110, null, 32, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SecureDoorOrWindow = new FeaturedActionIntro("FA_SecureDoorOrWindow", R.string.scene_secure_door_or_window_title, R.string.scene_secure_door_or_window_smart_name, R.string.scene_secure_door_or_window_hub_desc, R.drawable.scene_secure_door_or_window, null, 32, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro BuildSmartDoorbell = new FeaturedActionIntro("FA_BuildSmartDoorbell", R.string.scene_build_smart_doorbell_hub_title, R.string.scene_build_smart_doorbell_hub_title, R.string.scene_build_smart_doorbell_hub_desc, R.drawable.scene_smart_door_bell, null, 32, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro BuildNeedHelpButton = new FeaturedActionIntro("FA_BuildNeedHelpButton", R.string.scene_build_need_help_button_title, R.string.scene_build_need_help_button_title, R.string.scene_build_need_help_button_desc, R.drawable.scene_build_need_help_button, Integer.valueOf(R.string.scene_build_need_help_button_tip));

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro PersonDetectionAlarm = new FeaturedActionIntro("FA_PersonDetectionAlarm", R.string.scene_person_detection_alarm_title, R.string.scene_person_detection_alarm_title, R.string.scene_person_detection_alarm_desc, R.drawable.scene_person_detection_alarm, null, 32, null);

    private c() {
    }

    public final FeaturedActionIntro a() {
        return BuildNeedHelpButton;
    }

    public final FeaturedActionIntro b() {
        return BuildSmartDoorbell;
    }

    public final FeaturedActionIntro c() {
        return LeaveHomeWithConfidence;
    }

    public final FeaturedActionIntro d() {
        return PersonDetectionAlarm;
    }

    public final FeaturedActionIntro e() {
        return SecureDoorOrWindow;
    }

    public final FeaturedActionIntro f() {
        return SleepWithPeaceOfMind;
    }
}
