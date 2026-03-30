package vl;

import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: BuildingResourceResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: compiled from: BuildingResourceResolver.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91626a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f91626a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91626a[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91626a[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91626a[RouterRuleType.CONTROL_WITH_SWITCH_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91626a[RouterRuleType.TIMER_RULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91626a[RouterRuleType.NOTIFICATION_RULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static List<zl.b> a(RouterRuleType routerRuleType, boolean z11) {
        ArrayList arrayList = new ArrayList();
        switch (a.f91626a[routerRuleType.ordinal()]) {
            case 1:
                int i11 = h.icon_step_1;
                int i12 = p.scene_rule_step_1_title;
                int i13 = h.icon_add_blue;
                arrayList.add(new zl.b(i11, i12, null, null, null, i13, p.scene_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_SCENE));
                arrayList.add(new zl.b(h.icon_step_2, p.scene_rule_step_2_title, null, null, null, i13, p.scene_rule_step_2_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE));
                return arrayList;
            case 2:
                int i14 = h.icon_step_1;
                int i15 = p.sensor_rule_step_1_title;
                int i16 = h.icon_add_blue;
                arrayList.add(new zl.b(i14, i15, null, null, null, i16, p.sensor_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_SENSOR));
                arrayList.add(new zl.b(h.icon_step_2, p.sensor_rule_step_2_title, null, null, null, i16, p.sensor_rule_step_2_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_DEVICE));
                arrayList.add(new zl.b(h.icon_step_3, p.sensor_rule_step_3_title, null, null, null, i16, p.sensor_rule_step_3_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_TIMER));
                return arrayList;
            case 3:
                int i17 = h.icon_step_1;
                int i18 = p.camera_rule_step_1_title;
                int i19 = h.icon_add_blue;
                arrayList.add(new zl.b(i17, i18, null, null, null, i19, p.camera_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_CAMERA_DEVICE));
                arrayList.add(new zl.b(h.icon_step_2, p.camera_rule_step_2_title, null, null, null, i19, p.camera_rule_step_2_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_DEVICE));
                arrayList.add(new zl.b(h.icon_step_3, p.camera_rule_step_trigger_when, null, null, null, 0, p.notification_custom, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE));
                arrayList.add(new zl.b(h.icon_step_4, p.camera_rule_step_3_title, null, null, null, i19, p.camera_rule_step_3_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_TIMER));
                return arrayList;
            case 4:
                int i21 = h.icon_step_1;
                int i22 = p.control_with_switch_rule_step_1_title;
                int i23 = h.icon_add_blue;
                arrayList.add(new zl.b(i21, i22, null, null, null, i23, p.control_with_switch_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_SWITCH_DEVICE));
                arrayList.add(new zl.b(h.icon_step_2, p.smart_action_select_device_or_group_title, null, null, null, i23, p.smart_action_nothing_selected_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_DEVICE_OR_GROUP));
                return arrayList;
            case 5:
                int i24 = h.icon_step_1;
                int i25 = p.timer_rule_step_1_title;
                int i26 = h.icon_add_blue;
                arrayList.add(new zl.b(i24, i25, null, null, null, i26, p.timer_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_DEVICE));
                arrayList.add(new zl.b(h.icon_step_2, p.timer_rule_step_2_title, null, null, null, i26, p.timer_rule_step_2_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_TIMER));
                return arrayList;
            case 6:
                arrayList.add(new zl.b(h.icon_step_1, p.notification_add_step_title1_uppercase, null, null, null, h.icon_add_blue, p.timer_rule_step_1_empty_text, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_SENSOR));
                arrayList.add(new zl.b(h.icon_step_2, p.notification_add_step_title2_uppercase, null, null, null, 0, p.notification_custom, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_TIME_RANGE));
                arrayList.add(new zl.b(h.icon_step_3, p.notification_add_step_title3_uppercase, null, null, null, 0, p.notification_send_all, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_NOTIFICATION_THROTTLE));
                if (z11) {
                    arrayList.add(new zl.b(h.icon_step_4, p.notification_set_name_title_uppercase, null, null, null, 0, 0, routerRuleType, RuleBuildingType.RULE_BUILDING_STEP_NOTIFICATION_NAME));
                }
                return arrayList;
            default:
                return arrayList;
        }
    }

    public static int b(RouterRuleType routerRuleType) {
        switch (a.f91626a[routerRuleType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return p.smart_action_set_name_text1;
            case 6:
                return p.notification_set_name_message;
            default:
                return 0;
        }
    }

    public static int c(RouterRuleType routerRuleType) {
        switch (a.f91626a[routerRuleType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return p.smart_action_set_name_title;
            case 6:
                return p.notification_set_name_title;
            default:
                return 0;
        }
    }

    public static int d(RouterRuleType routerRuleType) {
        switch (a.f91626a[routerRuleType.ordinal()]) {
            case 1:
                return p.scene_rule_screen_title;
            case 2:
                return p.sensor_rule_screen_title;
            case 3:
                return p.camera_rule_screen_title;
            case 4:
                return p.smart_switch;
            case 5:
                return p.timer_rule_screen_title;
            case 6:
                return p.notification_add_notification_title;
            default:
                return 0;
        }
    }
}
