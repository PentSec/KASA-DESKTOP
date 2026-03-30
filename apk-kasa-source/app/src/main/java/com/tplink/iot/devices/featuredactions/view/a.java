package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: ButtonFeaturedActionFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/a;", "", "Lyq/e;", "b", "Lyq/e;", "e", "()Lyq/e;", "TurnOnOffDevice", "c", "a", "AdjustBrightness", "d", "AdjustColorTemperature", "SetNightMood", "f", "BuildSmartDoorbell", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39973a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOnOffDevice = new FeaturedActionIntro("FA_TurnOnOffSmartDevices", R.string.scene_turn_on_off_device_title, R.string.scene_turn_on_off_device_smart_name, R.string.scene_turn_on_off_device_desc, R.drawable.scene_toggle_smart_device, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro AdjustBrightness = new FeaturedActionIntro("FA_AdjustBrightness", R.string.scene_control_light_brightness_title, R.string.scene_control_light_brightness_title, R.string.scene_control_light_brightness_desc, R.drawable.scene_control_light_brightness, null, 32, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro AdjustColorTemperature = new FeaturedActionIntro("FA_AdjustColorTemperature", R.string.scene_adjust_light_temperature_title, R.string.scene_adjust_light_temperature_title, R.string.scene_adjust_light_temperature_desc, R.drawable.scene_adjust_light_temperature, Integer.valueOf(R.string.scene_adjust_light_temperature_tip));

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro SetNightMood = new FeaturedActionIntro("FA_SetRightMood", R.string.scene_different_light_atmospheres_title, R.string.scene_different_light_atmospheres_title, R.string.scene_different_light_atmospheres_desc, R.drawable.scene_different_light_atmospheres, Integer.valueOf(R.string.scene_different_light_atmospheres_tip));

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro BuildSmartDoorbell = new FeaturedActionIntro("FA_BuildSmartDoorbell", R.string.scene_build_smart_doorbell_title, R.string.scene_build_smart_doorbell_title, R.string.scene_build_smart_doorbell_desc, R.drawable.scene_smart_door_bell, null, 32, null);

    private a() {
    }

    public final FeaturedActionIntro a() {
        return AdjustBrightness;
    }

    public final FeaturedActionIntro b() {
        return AdjustColorTemperature;
    }

    public final FeaturedActionIntro c() {
        return BuildSmartDoorbell;
    }

    public final FeaturedActionIntro d() {
        return SetNightMood;
    }

    public final FeaturedActionIntro e() {
        return TurnOnOffDevice;
    }
}
