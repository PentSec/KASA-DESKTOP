package com.tplink.iot.robot.onboarding.view;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentRobotConnectApBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiInputPwdFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConnectAPFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001)B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0012\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006*"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotConnectApBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "", "Lpf0/j;", "Gd", "sd", "ud", "Ed", "qd", "", "errorTag", "Ld", "", "errorCode", "rd", "Od", "Cd", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "onDestroyView", "Dd", "Landroid/animation/ValueAnimator;", "f", "Landroid/animation/ValueAnimator;", "ledAnim", "", "g", "J", "connectApStartTime", "Lio/reactivex/disposables/b;", "i", "Lio/reactivex/disposables/b;", "disposable", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotConnectAPFragment extends RobotSetupBaseFragment<FragmentRobotConnectApBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f47657p = "RobotConnectAPFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator ledAnim;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long connectApStartTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b disposable;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f47661k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotConnectAPFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "", "ERROR_CODE_TIMEOUT", "I", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotConnectAPFragment.f47657p;
        }

        private Companion() {
        }
    }

    public RobotConnectAPFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Cd() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.connectApStartTime;
        int i11 = (int) ((jCurrentTimeMillis - j11) / 1000);
        if (j11 == 0 || i11 < 0) {
            i11 = 0;
        }
        uo.s.L(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0(), i11);
    }

    private final void Ed() {
        if (oe0.y.b(getActivity()) && Jc().A1()) {
            Jc().d2();
        } else {
            Ld("ble break connect");
        }
    }

    private final void Gd() {
        getMBinding().f34093c.setImageResource(hu.a.b(Jc().getCurrentDeviceModel()));
    }

    private final void Ld(String str) {
        qb0.a.f("TAG", str);
    }

    private final void Od() {
        io.reactivex.disposables.b bVar = this.disposable;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q<Long> qVarO0 = ze0.q.f1(80L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment$startTimeoutTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                qb0.a.f("TAG", "timeout-----");
                this.this$0.rd(1700);
            }
        };
        this.disposable = qVarO0.M0(new df0.g() { // from class: com.tplink.iot.robot.onboarding.view.g
            @Override // df0.g
            public final void accept(Object obj) {
                RobotConnectAPFragment.Sd(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qd() {
        ValueAnimator valueAnimator = this.ledAnim;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.ledAnim;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.ledAnim = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rd(int i11) {
        Bundle bundle = new Bundle();
        bundle.putInt("errorCode", i11);
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectAPBleFailFragment.INSTANCE.a(), bundle);
        }
    }

    private final void sd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        this.ledAnim = duration;
        if (duration != null) {
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.robot.onboarding.view.f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RobotConnectAPFragment.td(this.f47728a, valueAnimator);
                }
            });
        }
        if (duration != null) {
            duration.setRepeatCount(-1);
        }
        if (duration != null) {
            duration.setRepeatMode(2);
        }
        if (duration != null) {
            duration.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(RobotConnectAPFragment this$0, ValueAnimator animation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.getMBinding().f34094d.setAlpha(((Float) animatedValue).floatValue());
    }

    private final void ud() {
        Jc().u1().observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectAPFragment.yd(this.f47724a, (p20.a) obj);
            }
        });
        MutableLiveData<zy.n<InheritInfoResult>> mutableLiveDataB1 = Jc().b1();
        final yf0.l<zy.n<InheritInfoResult>, pf0.j> lVar = new yf0.l<zy.n<InheritInfoResult>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment$initObservable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<InheritInfoResult> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<InheritInfoResult> nVar) {
                if (nVar.b() != 0 || nVar.a() == null) {
                    h2 stepCallback = this.this$0.getStepCallback();
                    if (stepCallback != null) {
                        stepCallback.Od(RobotSetNameFragment.INSTANCE.a(), null);
                        return;
                    }
                    return;
                }
                InheritInfoResult inheritInfoResultA = nVar.a();
                boolean zIsInheritStatus = inheritInfoResultA != null ? inheritInfoResultA.isInheritStatus() : false;
                qb0.a.f("RobotOb", "getInheritInfoResultLiveData inNeedDisplayInherit: " + zIsInheritStatus);
                if (zIsInheritStatus) {
                    h2 stepCallback2 = this.this$0.getStepCallback();
                    if (stepCallback2 != null) {
                        stepCallback2.Od(RobotInheritAfterSetQsInfoFragment.INSTANCE.a(), null);
                        return;
                    }
                    return;
                }
                h2 stepCallback3 = this.this$0.getStepCallback();
                if (stepCallback3 != null) {
                    stepCallback3.Od(RobotSetNameFragment.INSTANCE.a(), null);
                }
            }
        };
        mutableLiveDataB1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectAPFragment.Ad(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(RobotConnectAPFragment this$0, p20.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue != -1701) {
            if (iIntValue == 0) {
                this$0.Jc().c1();
                this$0.Dd();
                this$0.Cd();
                return;
            }
            switch (iIntValue) {
                case -1705:
                    RobotSetupViewModel robotSetupViewModelJc = this$0.Jc();
                    String string = this$0.getString(R.string.quicksetup_encryption_not_supported);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.quick…encryption_not_supported)");
                    robotSetupViewModelJc.W1(string);
                    h2 stepCallback = this$0.getStepCallback();
                    if (stepCallback != null) {
                        stepCallback.Od(RobotWifiInputPwdFragment.INSTANCE.a(), null);
                    }
                    break;
                case -1704:
                    RobotSetupViewModel robotSetupViewModelJc2 = this$0.Jc();
                    String string2 = this$0.getString(R.string.quicksetup_can_not_find);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.quicksetup_can_not_find)");
                    robotSetupViewModelJc2.W1(string2);
                    h2 stepCallback2 = this$0.getStepCallback();
                    if (stepCallback2 != null) {
                        stepCallback2.Od(RobotWifiInputPwdFragment.INSTANCE.a(), null);
                    }
                    break;
                case -1703:
                    break;
                default:
                    this$0.rd(iIntValue);
                    break;
            }
            return;
        }
        RobotSetupViewModel robotSetupViewModelJc3 = this$0.Jc();
        String string3 = this$0.getString(R.string.quicksetup_double_check);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.quicksetup_double_check)");
        robotSetupViewModelJc3.W1(string3);
        h2 stepCallback3 = this$0.getStepCallback();
        if (stepCallback3 != null) {
            stepCallback3.Od(RobotWifiInputPwdFragment.INSTANCE.a(), null);
        }
    }

    public void Dd() {
        Jc().h0();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        Gd();
        getMBinding().f34096f.setText(getString(R.string.quicksetup_plug_connect_ap));
        getMBinding().f34095e.e();
        sd();
        ud();
        Ed();
        this.connectApStartTime = System.currentTimeMillis();
        Od();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47661k.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_connect_ap;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.img_close) {
            z11 = true;
        }
        if (z11 && isAdded()) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getMBinding().f34095e.f();
        qd();
        io.reactivex.disposables.b bVar = this.disposable;
        if (bVar != null) {
            bVar.dispose();
        }
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
