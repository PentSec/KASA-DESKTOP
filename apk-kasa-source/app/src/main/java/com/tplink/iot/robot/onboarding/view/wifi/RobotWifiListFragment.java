package com.tplink.iot.robot.onboarding.view.wifi;

import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotWifiListBinding;
import com.tplink.iot.robot.onboarding.adapter.RobotScanAPListAdapter;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiListFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotWifiListFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiListFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotWifiListBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "kd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", ResetParams.WIFI, "sd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Vc", "Lcom/tplink/iot/robot/onboarding/adapter/RobotScanAPListAdapter;", "f", "Lcom/tplink/iot/robot/onboarding/adapter/RobotScanAPListAdapter;", "adapter", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiListFragment extends RobotSetupBaseFragment<FragmentRobotWifiListBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47775k = "RobotWifiListFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RobotScanAPListAdapter adapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47777g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.wifi.RobotWifiListFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotWifiListFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiListFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotWifiListFragment.f47775k;
        }

        private Companion() {
        }
    }

    public RobotWifiListFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    private final void kd() {
        this.adapter = new RobotScanAPListAdapter(Jc().x1(), Jc().getIsWepSupported().get(), new RobotScanAPListAdapter.a() { // from class: iu.h
            @Override // com.tplink.iot.robot.onboarding.adapter.RobotScanAPListAdapter.a
            public final void a(WirelessScanInfoBean wirelessScanInfoBean) {
                RobotWifiListFragment.pd(this.f79603a, wirelessScanInfoBean);
            }
        });
        getMBinding().f34608d.setLayoutManager(new LinearLayoutManager(requireActivity()));
        RecyclerView recyclerView = getMBinding().f34608d;
        RobotScanAPListAdapter robotScanAPListAdapter = this.adapter;
        if (robotScanAPListAdapter == null) {
            j.y("adapter");
            robotScanAPListAdapter = null;
        }
        recyclerView.setAdapter(robotScanAPListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotWifiListFragment this$0, WirelessScanInfoBean wirelessScanInfoBean) {
        j.h(this$0, "this$0");
        if (wirelessScanInfoBean == null) {
            h2 stepCallback = this$0.getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotWifiManualInputPwdFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        if (j.c(wirelessScanInfoBean.getKeyType(), "none")) {
            this$0.sd(wirelessScanInfoBean);
            return;
        }
        this$0.Jc().V1(wirelessScanInfoBean);
        this$0.Jc().r0(wirelessScanInfoBean);
        h2 stepCallback2 = this$0.getStepCallback();
        if (stepCallback2 != null) {
            stepCallback2.Od(RobotWifiInputPwdFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(RobotWifiListFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotWifiListFragment this$0) {
        j.h(this$0, "this$0");
        h2 stepCallback = this$0.getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotWifiCannotFindFragment.INSTANCE.a(), null);
        }
    }

    private final void sd(final WirelessScanInfoBean wirelessScanInfoBean) {
        if (isAdded()) {
            new UniversalDialog.a().r(getString(R.string.quicksetup_ap_password_key_none)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: iu.i
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    RobotWifiListFragment.td(this.f79604a, wirelessScanInfoBean);
                }
            }).m().show(getChildFragmentManager(), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(RobotWifiListFragment this$0, WirelessScanInfoBean wifi) {
        j.h(this$0, "this$0");
        j.h(wifi, "$wifi");
        this$0.Jc().V1(wifi);
        this$0.Jc().r0(wifi);
        h2 stepCallback = this$0.getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectAPFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        getMBinding().f34609e.setNavigationOnClickListener(new View.OnClickListener() { // from class: iu.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotWifiListFragment.qd(this.f79601a, view);
            }
        });
        w0.o(getMBinding().f34611g, getString(R.string.quicksetup_ap_can_not_find_wifi), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: iu.g
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotWifiListFragment.rd(this.f79602a);
            }
        });
        kd();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47777g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_wifi_list;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        h2 stepCallback;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != R.id.btn_bottom) && (numValueOf == null || numValueOf.intValue() != R.id.tv_rescan_wifi)) {
            z11 = false;
        }
        if (z11) {
            h2 stepCallback2 = getStepCallback();
            if (stepCallback2 != null) {
                stepCallback2.Od(RobotWifiRescanFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_other || (stepCallback = getStepCallback()) == null) {
            return;
        }
        stepCallback.Od(RobotWifiManualInputPwdFragment.INSTANCE.a(), null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
