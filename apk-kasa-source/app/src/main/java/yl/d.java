package yl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.activitycenterold.setting.builder.SettingBuildingStepFragment;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RuleChooseCreateTypeFragment;
import com.tplink.hellotp.features.rules.builder.SetNameFragment;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingFragment;
import com.tplink.hellotp.features.smartactions.manage.create.SmartActionsChooseCreateTypeFragment;
import com.tplink.hellotp.features.smartactions.manage.create.steps.SmartActionsCreateFragment;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BuilderPageNavigator.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f93404h = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f93405a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, String> f93406b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vl.a f93407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f93408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FragmentManager f93409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f93410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93411g;

    /* JADX INFO: compiled from: BuilderPageNavigator.java */
    public interface a {
        void T1();

        void j();
    }

    public d(vl.a aVar, a aVar2, int i11, FragmentManager fragmentManager, boolean z11) {
        this.f93407c = aVar;
        this.f93408d = aVar2;
        this.f93410f = i11;
        this.f93409e = fragmentManager;
        this.f93411g = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Pair<Fragment, String> a(Fragment fragment) {
        yl.a aVar = (yl.a) fragment;
        aVar.w3(new c(this.f93407c, this.f93408d, this.f93411g));
        return new Pair<>(fragment, aVar.f());
    }

    private boolean d() {
        return this.f93409e.getBackStackEntryCount() > 0;
    }

    private boolean e(String str) {
        return RouterRuleType.valueOf(str) == RouterRuleType.NOTIFICATION_RULE;
    }

    private boolean f(String str) {
        RouterRuleType routerRuleTypeValueOf = RouterRuleType.valueOf(str);
        return routerRuleTypeValueOf == RouterRuleType.CONTROL_LIGHTING_RULE || routerRuleTypeValueOf == RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE || routerRuleTypeValueOf == RouterRuleType.CONTROL_WITH_SWITCH_RULE || routerRuleTypeValueOf == RouterRuleType.SCENE_RULE || routerRuleTypeValueOf == RouterRuleType.TIMER_RULE;
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            if (this.f93407c instanceof om.a) {
                this.f93405a.add(SmartActionsChooseCreateTypeFragment.f21124p);
                this.f93405a.add(SmartActionsCreateFragment.X);
            } else {
                this.f93405a.add(RuleChooseCreateTypeFragment.f20250o);
                this.f93405a.add(RuleBuildingFragment.L);
            }
            this.f93405a.add(SetNameFragment.f20264g);
        } else if (f(str)) {
            this.f93407c.b(RouterRuleType.valueOf(str));
            if (this.f93407c instanceof om.a) {
                this.f93405a.add(SmartActionsCreateFragment.X);
            } else {
                this.f93405a.add(RuleBuildingFragment.L);
            }
            this.f93405a.add(SetNameFragment.f20264g);
        } else if (e(str) && this.f93411g) {
            this.f93405a.add(SettingBuildingStepFragment.W);
        } else {
            this.f93405a.add(SettingBuildingStepFragment.W);
            this.f93405a.add(SetNameFragment.f20264g);
        }
        for (int i11 = 0; i11 < this.f93405a.size(); i11++) {
            this.f93406b.put(Integer.valueOf(i11), this.f93405a.get(i11));
        }
    }

    public void c(List<String> list) {
        this.f93405a = list;
        for (int i11 = 0; i11 < this.f93405a.size(); i11++) {
            this.f93406b.put(Integer.valueOf(i11), this.f93405a.get(i11));
        }
    }

    public boolean g() {
        if (!d()) {
            return true;
        }
        this.f93409e.popBackStackImmediate();
        return this.f93409e.getBackStackEntryCount() < 1;
    }

    public boolean h() {
        LifecycleOwner lifecycleOwnerFindFragmentById = this.f93409e.findFragmentById(this.f93410f);
        if (lifecycleOwnerFindFragmentById != null) {
            yl.a aVar = (yl.a) lifecycleOwnerFindFragmentById;
            int iIndexOf = this.f93405a.indexOf(aVar.f());
            if (iIndexOf < 0) {
                r.b(f93404h, "Invalid page");
                return false;
            }
            int i11 = iIndexOf + 1;
            if (i11 >= this.f93405a.size()) {
                return true;
            }
            Pair<Fragment, String> pairI = i(i11);
            if (pairI != null && !aVar.f().equals(pairI.second)) {
                Fragment fragment = pairI.first;
                String str = pairI.second;
                if (fragment.isAdded()) {
                    this.f93409e.beginTransaction().show(fragment).commit();
                } else {
                    this.f93409e.beginTransaction().add(this.f93410f, fragment, str).addToBackStack(str).commit();
                }
            }
        }
        return false;
    }

    @Nullable
    public Pair<Fragment, String> i(int i11) {
        Fragment fragmentFindFragmentById = this.f93409e.findFragmentById(this.f93410f);
        if (fragmentFindFragmentById != null && this.f93405a.indexOf(fragmentFindFragmentById.getTag()) == i11) {
            a(fragmentFindFragmentById);
        }
        String str = this.f93406b.get(Integer.valueOf(i11));
        if (RuleChooseCreateTypeFragment.f20250o.equals(str)) {
            this.f93407c.reset();
            fragmentFindFragmentById = RuleChooseCreateTypeFragment.yd();
        } else if (SmartActionsChooseCreateTypeFragment.f21124p.equals(str)) {
            this.f93407c.reset();
            fragmentFindFragmentById = SmartActionsChooseCreateTypeFragment.Cd();
        } else if (SmartActionsCreateFragment.X.equals(str)) {
            fragmentFindFragmentById = SmartActionsCreateFragment.Le(this.f93407c.a());
        } else if (RuleBuildingFragment.L.equals(str)) {
            fragmentFindFragmentById = RuleBuildingFragment.Gd(this.f93407c.a());
        } else if (SetNameFragment.f20264g.equals(str)) {
            fragmentFindFragmentById = SetNameFragment.Zc();
        } else if (SettingBuildingStepFragment.W.equals(str)) {
            fragmentFindFragmentById = SettingBuildingStepFragment.re(this.f93411g);
        }
        if (fragmentFindFragmentById != null) {
            return a(fragmentFindFragmentById);
        }
        return null;
    }
}
