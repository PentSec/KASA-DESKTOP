package cm;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplinkra.router.iotrouter.xml.DeviceProperties;
import com.tplinkra.router.iotrouter.xml.Rule;
import com.tplinkra.router.iotrouter.xml.RuleAction;
import u7.j;

/* JADX INFO: compiled from: RuleItemHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: cm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RuleItemHelper.java */
    static /* synthetic */ class C0054a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2074a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f2074a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2074a[RouterRuleType.TIMER_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2074a[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Nullable
    public static DeviceProperties a(Rule rule) {
        RuleAction action;
        if (rule == null || (action = rule.getAction()) == null || action.getDeviceProperties() == null || action.getDeviceProperties().isEmpty()) {
            return null;
        }
        return action.getDeviceProperties().get(0);
    }

    public static int b(RouterRuleType routerRuleType) {
        int i11 = C0054a.f2074a[routerRuleType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? j.view_rule_item_timer : j.view_rule_item_sensor : j.view_rule_item_timer : j.view_rule_item_scene;
    }
}
