package com.tplink.iot.robot.onboarding.view.wifi;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.tplink.iot.databinding.FragmentRobotWifiManualInputPwdBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.RobotConnectAPFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiManualInputPwdFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiManualInputPwdViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotWifiManualInputPwdFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiManualInputPwdFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotWifiManualInputPwdBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotWifiManualInputPwdViewModel;", "Lpf0/j;", "kd", "qd", "", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWifiManualInputPwdFragment extends RobotSetupBaseFragment<FragmentRobotWifiManualInputPwdBinding, RobotWifiManualInputPwdViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47779i = "RobotWifiManualInputPwdFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47780f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.wifi.RobotWifiManualInputPwdFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotWifiManualInputPwdFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/wifi/RobotWifiManualInputPwdFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotWifiManualInputPwdFragment.f47779i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotWifiManualInputPwdFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/onboarding/view/wifi/RobotWifiManualInputPwdFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
            RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).getIsNextEnable().set((RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).r(s11.toString()) || RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).q(RobotWifiManualInputPwdFragment.this.Jc().i1().get())) ? false : true);
        }
    }

    /* JADX INFO: compiled from: RobotWifiManualInputPwdFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/onboarding/view/wifi/RobotWifiManualInputPwdFragment$c", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TextWatcher {
        c() {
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
            RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).getIsNextEnable().set((RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).r(RobotWifiManualInputPwdFragment.this.Jc().v1().get()) || RobotWifiManualInputPwdFragment.jd(RobotWifiManualInputPwdFragment.this).q(s11.toString())) ? false : true);
        }
    }

    public RobotWifiManualInputPwdFragment() {
        super(RobotWifiManualInputPwdViewModel.class);
    }

    public static final /* synthetic */ RobotWifiManualInputPwdViewModel jd(RobotWifiManualInputPwdFragment robotWifiManualInputPwdFragment) {
        return robotWifiManualInputPwdFragment.Pc();
    }

    private final void kd() {
        getMBinding().f34625b.f(new b());
        getMBinding().f34626c.f(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotWifiManualInputPwdFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.c());
    }

    private final void qd() {
        if (isAdded()) {
            new UniversalDialog.a().r(getString(R.string.quicksetup_ap_password_key_none)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: iu.k
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    RobotWifiManualInputPwdFragment.rd(this.f79607a);
                }
            }).m().show(getChildFragmentManager(), "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotWifiManualInputPwdFragment this$0) {
        j.h(this$0, "this$0");
        h2 stepCallback = this$0.getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectAPFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        Jc().v1().set("");
        Jc().i1().set("");
        Pc().s(Jc());
        getMBinding().f34628e.setNavigationOnClickListener(new View.OnClickListener() { // from class: iu.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotWifiManualInputPwdFragment.pd(this.f79606a, view);
            }
        });
        kd();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47780f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_wifi_manual_input_pwd;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = true;
        if (view != null && view.getId() == R.id.btn_bottom) {
            Pc().o();
            String str = Jc().i1().get();
            if (str != null && str.length() != 0) {
                z11 = false;
            }
            if (z11) {
                qd();
                return;
            }
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotConnectAPFragment.INSTANCE.a(), null);
            }
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
