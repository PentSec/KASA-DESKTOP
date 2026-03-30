package wl;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment;
import com.tplink.hellotp.features.rules.builder.edit.type.RuleEditAutoOffTimerFragment;
import com.tplink.hellotp.features.rules.builder.edit.type.RuleEditSceneFragment;
import com.tplink.hellotp.features.rules.builder.edit.type.RuleEditSensorFragment;
import com.tplinkra.router.iotrouter.xml.Rule;

/* JADX INFO: compiled from: RuleEditFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: compiled from: RuleEditFragmentFactory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92219a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f92219a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92219a[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92219a[RouterRuleType.TIMER_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Nullable
    public static AbstractRuleEditFragment a(Rule rule) {
        if (rule == null) {
            return null;
        }
        int i11 = a.f92219a[RouterRuleType.getRuleTypeFrom(rule).ordinal()];
        if (i11 == 1) {
            return RuleEditSceneFragment.ud();
        }
        if (i11 == 2) {
            return RuleEditSensorFragment.ud();
        }
        if (i11 != 3) {
            return null;
        }
        return RuleEditAutoOffTimerFragment.ud();
    }
}
