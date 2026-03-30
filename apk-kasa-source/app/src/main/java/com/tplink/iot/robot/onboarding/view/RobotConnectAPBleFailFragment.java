package com.tplink.iot.robot.onboarding.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotConnectApBleFailBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiInputPwdFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConnectAPBleFailFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\"\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPBleFailFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotConnectApBleFailBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "gd", "", "getLayoutId", "Uc", "Vc", "Landroid/view/View;", "v", "onClick", "f", "I", "getErrorCode", "()I", "setErrorCode", "(I)V", "errorCode", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotConnectAPBleFailFragment extends RobotSetupBaseFragment<FragmentRobotConnectApBleFailBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47652k = "RobotConnectAPBleFailFragment";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47653o = "error_code";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int errorCode;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47655g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotConnectAPBleFailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotConnectAPBleFailFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectAPBleFailFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotConnectAPBleFailFragment.f47652k;
        }

        private Companion() {
        }
    }

    public RobotConnectAPBleFailFragment() {
        super(RobotSetupEmptyViewModel.class);
        this.errorCode = -1;
    }

    private final void gd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotWifiInputPwdFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(RobotConnectAPBleFailFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotConnectAPBleFailFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        RobotUtils.n(fragmentActivityRequireActivity, this$0.Jc().getCurrentDeviceModel().getValue());
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        Bundle arguments = getArguments();
        this.errorCode = arguments != null ? arguments.getInt(f47653o, -1) : -1;
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        w0.h(getActivity(), getMBinding().f34105b, R.string.quicksetup_failed_to_connect_wifi_step_follow, getString(R.string.quicksetup_failed_to_connect_wifi_step_password), new w0.i() { // from class: com.tplink.iot.robot.onboarding.view.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotConnectAPBleFailFragment.jd(this.f47720a);
            }
        });
        if (this.errorCode == -1) {
            getMBinding().f34110g.setVisibility(8);
        } else {
            getMBinding().f34110g.setVisibility(0);
            getMBinding().f34110g.setText(getString(R.string.cloud_connect_error_code, String.valueOf(this.errorCode)));
        }
        getMBinding().f34109f.setVisibility(0);
        com.tplink.iot.view.quicksetup.base.j.o0(getActivity(), getMBinding().f34109f, Jc().getCurrentDeviceModel().getValue(), new w0.i() { // from class: com.tplink.iot.robot.onboarding.view.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotConnectAPBleFailFragment.kd(this.f47722a);
            }
        }, null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47655g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_connect_ap_ble_fail;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_try_again) {
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotConnectAPFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
