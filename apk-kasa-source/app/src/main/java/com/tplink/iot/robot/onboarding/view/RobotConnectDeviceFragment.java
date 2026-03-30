package com.tplink.iot.robot.onboarding.view;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.databinding.FragmentRobotConnectDeviceBinding;
import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.wifi.RobotWifiListFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.widget.SearchDeviceAnimView;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotConnectDeviceFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectDeviceFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotConnectDeviceBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "td", "", "errorMsg", "qd", "sd", "", "getLayoutId", "Vc", "Uc", "Wc", "Landroid/view/View;", "v", "onClick", "onDestroyView", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "mHandler", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotConnectDeviceFragment extends RobotSetupBaseFragment<FragmentRobotConnectDeviceBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47663k = "RobotConnectDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler mHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47665g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotConnectDeviceFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotConnectDeviceFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotConnectDeviceFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotConnectDeviceFragment.f47663k;
        }

        private Companion() {
        }
    }

    public RobotConnectDeviceFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(RobotConnectDeviceFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Jc().j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(RobotConnectDeviceFragment this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        if (bool.booleanValue()) {
            this$0.getMBinding().f34121b.x();
        } else {
            this$0.qd("get component fail");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(RobotConnectDeviceFragment this$0, p20.a aVar) {
        Boolean bool;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (bool = (Boolean) aVar.a()) == null) {
            return;
        }
        if (!bool.booleanValue()) {
            this$0.qd("get wireless list fail");
            return;
        }
        h2 stepCallback = this$0.getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotWifiListFragment.INSTANCE.a(), null);
        }
    }

    private final void qd(String str) {
        Jc().j0();
        Bundle bundle = new Bundle();
        bundle.putString("errorMsg", str);
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotNotFoundFragment.INSTANCE.a(), bundle);
        }
        uo.s.c();
        m0.a(RobotConnectDeviceFragment.class, RobotNotFoundFragment.class, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotConnectDeviceFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 == 1) {
            this$0.sd();
        } else {
            if (i11 != 3) {
                return;
            }
            this$0.Jc().o1();
        }
    }

    private final void sd() {
        String strZ0 = Jc().Z0();
        String value = Jc().getCurrentDeviceModel().getValue();
        String strX0 = Jc().X0();
        if (strX0 == null) {
            strX0 = "";
        }
        uo.s.b(strZ0, value, strX0);
    }

    private final void td() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.b(getActivity())) {
            Jc().M1();
            return;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.onboarding.view.l
                @Override // java.lang.Runnable
                public final void run() {
                    RobotConnectDeviceFragment.ud(this.f47755a);
                }
            }, 5L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(RobotConnectDeviceFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.isDetached()) {
            return;
        }
        this$0.qd("ble disable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(final RobotConnectDeviceFragment this$0, p20.a aVar) {
        Integer num;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (num = (Integer) aVar.a()) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == -1500) {
            this$0.qd("ble scan, no find device");
            return;
        }
        if (iIntValue != 0) {
            this$0.qd("ble connect device fail");
            return;
        }
        uo.s.d();
        if (this$0.getMBinding().f34121b.y()) {
            this$0.getMBinding().f34121b.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.onboarding.view.m
                @Override // java.lang.Runnable
                public final void run() {
                    RobotConnectDeviceFragment.Ad(this.f47756a);
                }
            }, 2000L);
        } else {
            this$0.Jc().j1();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        super.Uc();
        this.mHandler = new Handler();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        String value = Jc().getCurrentDeviceModel().getValue();
        qb0.a.d(f47663k, "scan device Model=" + value);
        getMBinding().f34121b.B(hu.a.b(RobotDeviceModel.INSTANCE.a(value)), null, R.mipmap.bluetooth);
        getMBinding().f34121b.setOnSearchDeviceCallback(new SearchDeviceAnimView.d() { // from class: com.tplink.iot.robot.onboarding.view.h
            @Override // com.tplink.iot.robot.widget.SearchDeviceAnimView.d
            public final void a(int i11) {
                RobotConnectDeviceFragment.rd(this.f47751a, i11);
            }
        });
        getMBinding().f34121b.G();
        td();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        super.Wc();
        Jc().I0().observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectDeviceFragment.yd(this.f47752a, (p20.a) obj);
            }
        });
        Jc().m1().observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectDeviceFragment.Cd(this.f47753a, (p20.a) obj);
            }
        });
        Jc().r1().observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotConnectDeviceFragment.Dd(this.f47754a, (p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47665g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_connect_device;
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
        getMBinding().f34121b.t();
        getMBinding().f34121b.E();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
