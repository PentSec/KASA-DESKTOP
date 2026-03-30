package com.tplink.iot.robot.onboarding.view.wifi;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.FragmentRobotWifiInputPwdBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiInputPwdFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiInputPwdViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import p20.a;

/* JADX INFO: compiled from: RobotWifiInputPwdFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiInputPwdFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotWifiInputPwdBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotWifiInputPwdViewModel;", "Lpf0/j;", "pd", "sd", "kd", "ud", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onResume", "Vc", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiInputPwdFragment extends RobotSetupBaseFragment<FragmentRobotWifiInputPwdBinding, RobotWifiInputPwdViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47771i = "RobotWifiInputPwdFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47772f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.wifi.RobotWifiInputPwdFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotWifiInputPwdFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiInputPwdFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotWifiInputPwdFragment.f47771i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotWifiInputPwdFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/onboarding/view/wifi/RobotWifiInputPwdFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            j.h(s11, "s");
            RobotWifiInputPwdFragment.jd(RobotWifiInputPwdFragment.this).getIsNextEnable().set(!RobotWifiInputPwdFragment.jd(RobotWifiInputPwdFragment.this).q(s11.toString()));
        }
    }

    public RobotWifiInputPwdFragment() {
        super(RobotWifiInputPwdViewModel.class);
    }

    public static final /* synthetic */ RobotWifiInputPwdViewModel jd(RobotWifiInputPwdFragment robotWifiInputPwdFragment) {
        return robotWifiInputPwdFragment.Pc();
    }

    private final void kd() {
        if (TextUtils.isEmpty(Jc().i1().get())) {
            Jc().f1().set("none");
        } else {
            Jc().f1().set("wpa2_psk");
        }
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectAPFragment.INSTANCE.a(), null);
        }
    }

    private final void pd() {
        getMBinding().f34586c.f(new b());
        if (Pc().o()) {
            Pc().getIsNextEnable().set(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(RobotWifiInputPwdFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotWifiInputPwdFragment this$0, a aVar) {
        j.h(this$0, "this$0");
        String str = (String) aVar.a();
        if (str == null || str.length() == 0) {
            return;
        }
        if (TextUtils.equals(str, this$0.getString(R.string.camera_onboarding_network_unstable))) {
            this$0.ud();
        } else {
            f0.E(this$0.getActivity(), str, 5000L);
        }
    }

    private final void sd() {
        String str = Jc().v1().get();
        String str2 = Jc().i1().get();
        View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(str);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(str2);
        new TPMaterialDialogV2.Builder(requireActivity()).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: iu.e
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                RobotWifiInputPwdFragment.td(this.f79600a, view);
            }
        }).g(8, 8).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(RobotWifiInputPwdFragment this$0, View view) {
        j.h(this$0, "this$0");
        com.tplink.iot.view.quicksetup.base.j.O(this$0.getActivity());
        this$0.Pc().r();
        this$0.kd();
    }

    private final void ud() {
        new TPMaterialDialogV2.Builder(getContext()).setTitle(R.string.camera_onboarding_network_unstable_title).setView(LayoutInflater.from(getContext()).inflate(R.layout.dialog_camera_onboarding_network_unstable, (ViewGroup) null)).g(8, 8).o(R.string.common_ok, R.color.common_iot_main_blue, null).show();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        Pc().s(Jc());
        getMBinding().f34589f.setNavigationOnClickListener(new View.OnClickListener() { // from class: iu.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotWifiInputPwdFragment.qd(this.f79599a, view);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47772f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_wifi_input_pwd;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_select) {
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotWifiListFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            sd();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        pd();
        Jc().Q0().observe(this, new Observer() { // from class: iu.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotWifiInputPwdFragment.rd(this.f79598a, (p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        z.n(getActivity(), getMBinding().f34588e);
    }
}
