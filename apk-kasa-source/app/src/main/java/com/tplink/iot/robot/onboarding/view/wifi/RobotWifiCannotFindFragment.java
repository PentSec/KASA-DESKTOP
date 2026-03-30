package com.tplink.iot.robot.onboarding.view.wifi;

import android.view.View;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotWifiCannotFindBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiCannotFindFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotWifiCannotFindFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiCannotFindFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotWifiCannotFindBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "", "getLayoutId", "Vc", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiCannotFindFragment extends RobotSetupBaseFragment<FragmentRobotWifiCannotFindBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47768i = "RobotWifiCannotFindFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47769f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.wifi.RobotWifiCannotFindFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotWifiCannotFindFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiCannotFindFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotWifiCannotFindFragment.f47768i;
        }

        private Companion() {
        }
    }

    public RobotWifiCannotFindFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(RobotWifiCannotFindFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(RobotWifiCannotFindFragment this$0) {
        j.h(this$0, "this$0");
        h2 stepCallback = this$0.getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotWifiManualInputPwdFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        getMBinding().f34578c.setNavigationOnClickListener(new View.OnClickListener() { // from class: iu.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotWifiCannotFindFragment.gd(this.f79596a, view);
            }
        });
        w0.h(getActivity(), getMBinding().f34579d, R.string.quicksetup_ap_can_not_find_wifi_name, getString(R.string.quicksetup_ap_other), new w0.i() { // from class: iu.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotWifiCannotFindFragment.jd(this.f79597a);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47769f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_wifi_cannot_find;
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
