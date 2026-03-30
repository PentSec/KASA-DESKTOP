package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotConnectWifiPairBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConnectWifiPairFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectWifiPairFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotConnectWifiPairBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "qd", "pd", "kd", "", "getLayoutId", "Vc", "Wc", "Landroid/view/View;", "v", "onClick", "onDestroyView", "Landroid/view/animation/Animation;", "f", "Landroid/view/animation/Animation;", "animation", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotConnectWifiPairFragment extends RobotSetupBaseFragment<FragmentRobotConnectWifiPairBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47667k = "RobotConnectWifiPairFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Animation animation;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47669g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotConnectWifiPairFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotConnectWifiPairFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectWifiPairFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotConnectWifiPairFragment.f47667k;
        }

        private Companion() {
        }
    }

    public RobotConnectWifiPairFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    private final void kd() {
        getMBinding().f34129b.setVisibility(0);
        ImageView imageView = getMBinding().f34129b;
        Animation animation = this.animation;
        if (animation == null) {
            kotlin.jvm.internal.j.y("animation");
            animation = null;
        }
        imageView.startAnimation(animation);
        getMBinding().f34131d.setText(getString(R.string.quicksetup_pairing_device));
        getMBinding().f34131d.setTextColor(getResources().getColor(R.color.common_gray_black_color_transparent_80));
        Jc().F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotPairingFailFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotCompleteFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotConnectWifiPairFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.kd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.anim_common_roate);
        kotlin.jvm.internal.j.g(animationLoadAnimation, "loadAnimation(activity, R.anim.anim_common_roate)");
        this.animation = animationLoadAnimation;
        String str = Jc().v1().get();
        if (str == null) {
            str = "";
        }
        String string = getString(R.string.quicksetup_settings_and_connect, str);
        kotlin.jvm.internal.j.g(string, "getString(R.string.quick…d_connect, currentPrefix)");
        w0.d(((FragmentRobotConnectWifiPairBinding) getMBinding()).f34132e, string, str, ContextCompat.getColor(AppContext.f64084c, R.color.common_iot_purple));
        w0.o(((FragmentRobotConnectWifiPairBinding) getMBinding()).f34131d, getString(R.string.quicksetup_already_connected), ContextCompat.getColor(AppContext.f64084c, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.robot.onboarding.view.n
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotConnectWifiPairFragment.rd(this.f47757a);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotConnectWifiPairFragment$subscribeToViewModel$1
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
                    RobotConnectWifiPairFragment robotConnectWifiPairFragment = this.this$0;
                    if (boolA.booleanValue()) {
                        robotConnectWifiPairFragment.qd();
                    } else {
                        robotConnectWifiPairFragment.pd();
                    }
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectWifiPairFragment.sd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47669g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_connect_wifi_pair;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            Jc().F0();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ImageView imageView = getMBinding().f34129b;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        Jc().k0();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
