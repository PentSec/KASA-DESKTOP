package com.tplink.iot.devices.featuredactions.view;

import com.tplink.kasa_android.R;
import kotlin.Metadata;
import yq.FeaturedActionIntro;

/* JADX INFO: compiled from: TempHmdtSensorFeaturedActionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/view/e;", "", "Lyq/e;", "b", "Lyq/e;", "a", "()Lyq/e;", "TurnOnFanWhenTooWarmT310", "c", "TurnOnHumidifierWhenTooDryT310", "d", "TurnOnFanWhenTooWarmT315", "e", "TurnOnHumidifierWhenTooDryT315", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f40011a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOnFanWhenTooWarmT310 = new FeaturedActionIntro("FA_TurnOnFanWhenTooWarm", R.string.scene_turn_on_fan_when_too_warm_title, R.string.scene_turn_on_fan_when_too_warm_title, R.string.scene_turn_on_fan_when_too_warm_desc, R.drawable.scene_turn_on_fan_when_too_warm_t310, null, 32, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOnHumidifierWhenTooDryT310 = new FeaturedActionIntro("FA_TurnOnHumidifierWhenTooDry", R.string.scene_turn_on_humidifier_when_too_dry_title, R.string.scene_turn_on_humidifier_when_too_dry_title, R.string.scene_turn_on_humidifier_when_too_dry_desc, R.drawable.scene_turn_on_humidifier_when_too_dry_t310, null, 32, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOnFanWhenTooWarmT315 = new FeaturedActionIntro("FA_TurnOnFanWhenTooWarm", R.string.scene_turn_on_fan_when_too_warm_title, R.string.scene_turn_on_fan_when_too_warm_title, R.string.scene_turn_on_fan_when_too_warm_desc, R.drawable.scene_turn_on_fan_when_too_warm_t315, null, 32, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final FeaturedActionIntro TurnOnHumidifierWhenTooDryT315 = new FeaturedActionIntro("FA_TurnOnHumidifierWhenTooDry", R.string.scene_turn_on_humidifier_when_too_dry_title, R.string.scene_turn_on_humidifier_when_too_dry_title, R.string.scene_turn_on_humidifier_when_too_dry_desc, R.drawable.scene_turn_on_humidifier_when_too_dry_t315, null, 32, null);

    private e() {
    }

    public final FeaturedActionIntro a() {
        return TurnOnFanWhenTooWarmT310;
    }

    public final FeaturedActionIntro b() {
        return TurnOnFanWhenTooWarmT315;
    }

    public final FeaturedActionIntro c() {
        return TurnOnHumidifierWhenTooDryT310;
    }

    public final FeaturedActionIntro d() {
        return TurnOnHumidifierWhenTooDryT315;
    }
}
