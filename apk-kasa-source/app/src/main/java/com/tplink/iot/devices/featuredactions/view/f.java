package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: WaterLeakSensorFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/f;", "", "Lyq/e;", "b", "Lyq/e;", "()Lyq/e;", "WaterLeakAlarm", "c", "a", "TurnOffDeviceWhenWaterLeakDetected", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40016a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro WaterLeakAlarm = new FeaturedActionIntro("FA_WaterLeakAlarm", R.string.scene_water_leak_title, R.string.scene_water_leak_title, R.string.scene_water_leak_desc, R.drawable.scene_water_leak_alarm, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOffDeviceWhenWaterLeakDetected = new FeaturedActionIntro("FA_TurnOffDeviceWhenWaterLeakDetected", R.string.scene_turn_off_device_when_water_leak_title, R.string.scene_turn_off_device_when_water_leak_title, R.string.scene_turn_off_device_when_water_leak_desc, R.drawable.scene_turn_off_device_when_water_leak, null, 32, null);

    private f() {
    }

    public final FeaturedActionIntro a() {
        return TurnOffDeviceWhenWaterLeakDetected;
    }

    public final FeaturedActionIntro b() {
        return WaterLeakAlarm;
    }
}
