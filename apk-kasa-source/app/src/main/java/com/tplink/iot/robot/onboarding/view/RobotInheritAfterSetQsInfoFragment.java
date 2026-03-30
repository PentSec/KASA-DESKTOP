package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentRobotGuideResetBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotInheritAfterSetQsInfoFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotInheritAfterSetQsInfoFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotGuideResetBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "", "isInherit", "Lpf0/j;", "td", "rd", "sd", "qd", "", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "Wc", "onDestroyView", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotInheritAfterSetQsInfoFragment extends RobotSetupBaseFragment<FragmentRobotGuideResetBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47680i = "RobotInheritAfterSetQsInfoFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47681f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotInheritAfterSetQsInfoFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotInheritAfterSetQsInfoFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotInheritAfterSetQsInfoFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotInheritAfterSetQsInfoFragment.f47680i;
        }

        private Companion() {
        }
    }

    public RobotInheritAfterSetQsInfoFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectWifiPairFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotSetNameFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotCompleteFragment.INSTANCE.a(), null);
        }
    }

    private final void td(boolean z11) {
        f0.w(getActivity());
        Jc().getIsKeepInherit().set(z11);
        Jc().g2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataS1 = Jc().s1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotInheritAfterSetQsInfoFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA = aVar.a();
                if (boolA != null) {
                    RobotInheritAfterSetQsInfoFragment robotInheritAfterSetQsInfoFragment = this.this$0;
                    boolA.booleanValue();
                    if (robotInheritAfterSetQsInfoFragment.Jc().getIsKeepInherit().get()) {
                        qb0.a.p("set inherit true findDeviceByTDPAndCloud");
                        robotInheritAfterSetQsInfoFragment.Jc().S1(robotInheritAfterSetQsInfoFragment.Jc().getCurrentBleMac());
                        robotInheritAfterSetQsInfoFragment.Jc().F0();
                    } else {
                        qb0.a.p("set inherit false gotoQuickSetupPage");
                        f0.j();
                        robotInheritAfterSetQsInfoFragment.rd();
                    }
                }
            }
        };
        mutableLiveDataS1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotInheritAfterSetQsInfoFragment.ud(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotInheritAfterSetQsInfoFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                f0.j();
                Boolean boolA = aVar.a();
                if (boolA != null) {
                    RobotInheritAfterSetQsInfoFragment robotInheritAfterSetQsInfoFragment = this.this$0;
                    if (boolA.booleanValue()) {
                        robotInheritAfterSetQsInfoFragment.sd();
                    } else {
                        robotInheritAfterSetQsInfoFragment.qd();
                    }
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotInheritAfterSetQsInfoFragment.yd(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47681f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_inherit_after_set_qs_info;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_follow) {
            td(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_skip) {
            td(false);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.view.quicksetup.base.j.O(activity);
        }
        if (Jc().getIsKeepInherit().get()) {
            Jc().S1(Jc().getCurrentBleMac());
        }
        Jc().k0();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
