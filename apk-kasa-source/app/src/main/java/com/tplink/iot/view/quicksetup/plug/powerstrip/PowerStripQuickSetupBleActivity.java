package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.ble.ConnectWiFiPairActivity;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.iot.viewmodel.quicksetup.powerstrip.PowerStripQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import uo.s;
import uo.u;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripQuickSetupBleActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupViewModel f56452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerStripQuickSetupViewModel f56453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private QuickSetupInfoBean f56454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f56457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56458g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56459i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f56460k = 0;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            qb0.a.f("PowerStripObd", "getFindDeviceLiveData isFindDevice: " + bool);
            if (bool == null || !bool.booleanValue()) {
                f0.j();
                PowerStripQuickSetupBleActivity.this.oh();
            } else if (PowerStripQuickSetupBleActivity.this.f56455d) {
                f0.j();
                PowerStripQuickSetupBleActivity.this.ph();
            } else {
                PowerStripQuickSetupBleActivity.this.f56453b.J();
                PowerStripQuickSetupBleActivity.this.xh();
            }
        }
    }

    private void kh() {
        this.f56460k = System.currentTimeMillis();
        QuickSetupInfoBean quickSetupInfoBean = this.f56454c;
        String resultDeviceIdMD5 = quickSetupInfoBean != null ? quickSetupInfoBean.getResultDeviceIdMD5() : null;
        qb0.a.f("PowerStripObd", "findDeviceByTDPAndCloud resultDeviceIdMD5: " + resultDeviceIdMD5);
        this.f56452a.o0(resultDeviceIdMD5, this.f56455d, this.f56456e);
    }

    @NonNull
    private String lh() {
        QuickSetupInfoBean quickSetupInfoBean = this.f56454c;
        return quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceIdMD5() : "";
    }

    @NonNull
    private Fragment mh(String str) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            qb0.a.d("enterFragmentFound", str);
            return fragmentFindFragmentByTag;
        }
        str.hashCode();
        switch (str) {
            case "PowerStripCustomizeFragment":
                return new PowerStripCustomizeFragment();
            case "PowerStripSetupNameFragment":
                return new PowerStripSetupNameFragment();
            case "PowerStripSetupLocationFragment":
                return new PowerStripSetupLocationFragment();
            case "PowerStripCustomLocationFragment":
                return new PowerStripCustomLocationFragment();
            case "PowerStripSetupAvatarFragment":
                return new PowerStripSetupAvatarFragment();
            case "PowerStripFinishSetupFragment":
                return new PowerStripFinishSetupFragment();
            default:
                return new Fragment();
        }
    }

    private void nh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56454c = (QuickSetupInfoBean) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        ConnectWiFiPairActivity.qh(this, this.f56454c, null);
        sh();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        if (this.f56455d) {
            this.f56458g = true;
        }
        wh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(n nVar) {
        uh(nVar == null || nVar.b() != 0);
        if (!this.f56455d) {
            f0.j();
            ph();
            rh(nVar);
        } else {
            if (this.f56456e) {
                qb0.a.f("PowerStripObd", "sendCloseDeviceBLEAndDelayCloseAppBLE");
                this.f56452a.o1(this.f56457f);
            }
            kh();
        }
    }

    private void rh(n<Boolean> nVar) {
        if (nVar == null || nVar.b() == 0) {
            return;
        }
        u.g(nVar.b());
    }

    private void sh() {
        if (this.f56454c != null) {
            s.a0(this.f56454c.getDeviceType(), this.f56454c.getDeviceModel(), this.f56454c.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f56460k) / 1000));
        }
    }

    private void subscribeToViewModel() {
        this.f56453b.y().observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.plug.powerstrip.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56480a.qh((n) obj);
            }
        });
        this.f56452a.C0().observe(this, new a());
    }

    private void th() {
        if (this.f56454c != null) {
            s.Z(this.f56454c.getDeviceType(), this.f56454c.getDeviceModel(), this.f56454c.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f56460k) / 1000));
        }
    }

    private void uh(boolean z11) {
        QuickSetupInfoBean quickSetupInfoBean = this.f56454c;
        if (quickSetupInfoBean == null) {
            return;
        }
        if (z11) {
            s.z(quickSetupInfoBean.getDeviceType(), this.f56454c.getDeviceModel(), this.f56454c.getDeviceIdMD5());
        } else {
            s.A(quickSetupInfoBean.getDeviceType(), this.f56454c.getDeviceModel(), this.f56454c.getDeviceIdMD5());
        }
    }

    public static void vh(Context context, QuickSetupInfoBean quickSetupInfoBean) {
        Intent intent = new Intent(context, (Class<?>) PowerStripQuickSetupBleActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBean);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void wh() {
        CommonQuickSetupBean commonQuickSetupBean;
        QuickSetupInfoBean quickSetupInfoBean = this.f56454c;
        if (quickSetupInfoBean != null) {
            if (this.f56455d) {
                quickSetupInfoBean.setDeviceIdMD5(quickSetupInfoBean.getResultDeviceIdMD5());
            }
            commonQuickSetupBean = new CommonQuickSetupBean(this.f56454c.getDeviceIdMD5(), this.f56454c.getComponentResult());
        } else {
            commonQuickSetupBean = null;
        }
        QuickSetupInfoBean quickSetupInfoBean2 = this.f56454c;
        SetupSuccessActivity.oh(this, commonQuickSetupBean, null, quickSetupInfoBean2 != null ? quickSetupInfoBean2.getOnboardingStartTime() : 0L);
        th();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        this.f56453b.E(this.f56456e);
        if (this.f56456e) {
            this.f56453b.F();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f56459i = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        this.f56459i = true;
        Fragment fragmentMh = mh(str);
        fragmentMh.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fragment_container, fragmentMh, str).addToBackStack(null).commit();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f56459i) {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_power_strip_quick_setup);
        nh();
        QuickSetupInfoBean quickSetupInfoBean = this.f56454c;
        if (quickSetupInfoBean != null) {
            this.f56457f = quickSetupInfoBean.getDeviceIdMD5();
            qb0.a.f("PowerStripObd", "deviceMac: " + this.f56457f);
        }
        this.f56455d = j.R(this.f56454c);
        this.f56456e = j.d0(this.f56454c);
        qb0.a.f("PowerStripObd", "isBleWholeSetup: " + this.f56455d + " getDeviceIdMD5: " + lh());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isSupportIoTCloud: ");
        sb2.append(this.f56456e);
        qb0.a.f("PowerStripObd", sb2.toString());
        if (this.f56455d) {
            this.f56452a = (QuickSetupViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, lh())).get(QuickSetupViewModel.class);
            this.f56453b = (PowerStripQuickSetupViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, lh())).get(PowerStripQuickSetupViewModel.class);
        } else {
            this.f56452a = (QuickSetupViewModel) new ViewModelProvider(this).get(QuickSetupViewModel.class);
        }
        this.f56453b.K(j.t(this.f56454c));
        subscribeToViewModel();
        Od("PowerStripCustomizeFragment", null);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        QuickSetupViewModel quickSetupViewModel = this.f56452a;
        if (quickSetupViewModel != null) {
            quickSetupViewModel.e0();
            if (this.f56458g) {
                this.f56452a.o1(this.f56457f);
            }
        }
        super.onDestroy();
    }

    public void yh() {
        f0.w(this);
        if (this.f56455d) {
            xh();
        } else {
            kh();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }
}
