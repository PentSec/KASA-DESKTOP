package com.tplink.hellotp.features.rules.rulelist.ruletype;

import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import java.util.HashMap;
import java.util.Map;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleTypeItemViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f20494e = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeItemViewModel.1
        {
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, Integer.valueOf(p.scene_rule_screen_title));
            put("text", Integer.valueOf(p.smart_action_schedule_scene_text));
            put(ClientType.IMAGE, Integer.valueOf(h.smart_action_scene));
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, Integer> f20495f = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeItemViewModel.2
        {
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, Integer.valueOf(p.sensor_rule_screen_title));
            put("text", Integer.valueOf(p.smart_action_control_with_sensor));
            put(ClientType.IMAGE, Integer.valueOf(h.smart_action_sensor));
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f20496g = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeItemViewModel.3
        {
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, Integer.valueOf(p.camera_rule_screen_title));
            put("text", Integer.valueOf(p.smart_action_control_with_camera));
            put(ClientType.IMAGE, Integer.valueOf(h.icon_smart_action_kc_on));
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<String, Integer> f20497h = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.rules.rulelist.ruletype.RuleTypeItemViewModel.4
        {
            put(AppMeasurementSdk.ConditionalUserProperty.NAME, Integer.valueOf(p.timer_rule_screen_title));
            put("text", Integer.valueOf(p.smart_action_auto_off));
            put(ClientType.IMAGE, Integer.valueOf(h.smart_action_auto_off));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RouterRuleType f20501d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20502a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f20502a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20502a[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20502a[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20502a[RouterRuleType.TIMER_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private RuleTypeItemViewModel(Map<String, Integer> map, RouterRuleType routerRuleType) {
        this.f20498a = map.get(AppMeasurementSdk.ConditionalUserProperty.NAME).intValue();
        this.f20499b = map.get("text").intValue();
        this.f20500c = map.get(ClientType.IMAGE).intValue();
        this.f20501d = routerRuleType;
    }

    @Nullable
    public static RuleTypeItemViewModel a(RouterRuleType routerRuleType) {
        int i11 = a.f20502a[routerRuleType.ordinal()];
        if (i11 == 1) {
            return new RuleTypeItemViewModel(f20494e, routerRuleType);
        }
        if (i11 == 2) {
            return new RuleTypeItemViewModel(f20495f, routerRuleType);
        }
        if (i11 == 3) {
            return new RuleTypeItemViewModel(f20496g, routerRuleType);
        }
        if (i11 != 4) {
            return null;
        }
        return new RuleTypeItemViewModel(f20497h, routerRuleType);
    }

    public RouterRuleType b() {
        return this.f20501d;
    }

    public int c() {
        return this.f20500c;
    }

    public int d() {
        return this.f20498a;
    }

    public int e() {
        return this.f20499b;
    }
}
