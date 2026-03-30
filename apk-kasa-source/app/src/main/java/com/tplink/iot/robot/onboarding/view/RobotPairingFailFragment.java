package com.tplink.iot.robot.onboarding.view;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotPairingFailedBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: RobotPairingFailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotPairingFailFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotPairingFailedBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "jd", "", "getLayoutId", "Vc", "Wc", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotPairingFailFragment extends RobotSetupBaseFragment<FragmentRobotPairingFailedBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47689i = "RobotPairingFailFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47690f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotPairingFailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotPairingFailFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotPairingFailFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotPairingFailFragment.f47689i;
        }

        private Companion() {
        }
    }

    public RobotPairingFailFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jd() {
        getMBinding().f34433a.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        String str = Jc().v1().get();
        if (str == null) {
            str = "";
        }
        String string = getString(R.string.quicksetup_connected_network, str);
        kotlin.jvm.internal.j.g(string, "getString(R.string.quick…d_network, currentPrefix)");
        w0.d(((FragmentRobotPairingFailedBinding) getMBinding()).f34435c, string, str, ContextCompat.getColor(AppContext.f64084c, R.color.common_iot_purple));
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        RobotUtils.p(contextRequireContext, ((FragmentRobotPairingFailedBinding) getMBinding()).f34440i, R.string.robot_vac_reset_hint);
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = ((FragmentRobotPairingFailedBinding) getMBinding()).f34439g;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRobotReset");
        PAGViewFeature.Companion.d(companion, this, pAGView, hu.a.j(Jc().getCurrentDeviceModel()), null, 8, null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotPairingFailFragment$subscribeToViewModel$1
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
                h2 stepCallback;
                Boolean boolA = aVar.a();
                if (boolA == null) {
                    return;
                }
                boolean zBooleanValue = boolA.booleanValue();
                this.this$0.jd();
                if (!zBooleanValue || (stepCallback = this.this$0.getStepCallback()) == null) {
                    return;
                }
                stepCallback.Od(RobotCompleteFragment.INSTANCE.a(), null);
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotPairingFailFragment.kd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47690f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_pairing_failed;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            Jc().F0();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
