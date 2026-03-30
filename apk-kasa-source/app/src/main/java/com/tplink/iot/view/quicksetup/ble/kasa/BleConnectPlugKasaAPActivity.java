package com.tplink.iot.view.quicksetup.ble.kasa;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.ble.BleNoFindActivity;
import com.tplink.iot.view.quicksetup.ble.BlePlugConnectApFailedActivity;
import com.tplink.iot.view.quicksetup.ble.PlugInheritAfterSetQsInfoActivity;
import com.tplink.iot.view.quicksetup.common.PlugNickNameInputActivity;
import com.tplink.iot.view.quicksetup.plug.powerstrip.PowerStripQuickSetupBleActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.LoginAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import java.util.Objects;
import oe0.y;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BleConnectPlugKasaAPActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppSVGImageView f55782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSVGImageView f55783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaLottieAnimationView f55784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f55785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupInfoBean f55786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WirelessInfoParams f55787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55788g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickSetupViewModel f55789i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f55790k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f55791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Integer f55792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f55793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f55794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f55795s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f55796v = 0;

    class a implements Observer<n<QuickSetupComponentResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                BleConnectPlugKasaAPActivity.this.Kh("get component fail");
            } else {
                BleConnectPlugKasaAPActivity.this.Jh(nVar.a());
            }
        }
    }

    class b implements Observer<n<QuickSetupInfoResult>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupInfoResult> nVar) {
            if (nVar == null) {
                BleConnectPlugKasaAPActivity.this.Nh(1);
                return;
            }
            if (nVar.b() != 0 || nVar.a() == null) {
                int iB = nVar.b();
                switch (iB) {
                    case -1705:
                    case -1704:
                    case -1703:
                        BleConnectPlugKasaAPActivity.this.setResult(iB);
                        BleConnectPlugKasaAPActivity.this.finish();
                        break;
                    default:
                        BleConnectPlugKasaAPActivity.this.Nh(iB);
                        break;
                }
                return;
            }
            BleConnectPlugKasaAPActivity.this.f55794r = nVar.a().getDeviceId();
            if (j.d0(BleConnectPlugKasaAPActivity.this.f55786e)) {
                BleConnectPlugKasaAPActivity.this.f55789i.D0();
            } else {
                BleConnectPlugKasaAPActivity.this.Ch();
            }
            BleConnectPlugKasaAPActivity.this.Ih();
            BleConnectPlugKasaAPActivity.this.Hh();
        }
    }

    class c implements Observer<n<InheritInfoResult>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<InheritInfoResult> nVar) {
            InheritInfoResult inheritInfoResultA;
            boolean zIsInheritStatus = (nVar == null || nVar.b() != 0 || (inheritInfoResultA = nVar.a()) == null) ? false : inheritInfoResultA.isInheritStatus();
            qb0.a.f("PowerStripObd", "getInheritInfoResultLiveData inNeedDisplayInherit: " + zIsInheritStatus);
            if (zIsInheritStatus) {
                BleConnectPlugKasaAPActivity.this.zh();
            } else {
                BleConnectPlugKasaAPActivity.this.Ch();
            }
        }
    }

    class d implements Observer<n<Boolean>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<Boolean> nVar) {
            if (nVar == null) {
                BleConnectPlugKasaAPActivity.this.Nh(1);
            } else if (nVar.a().booleanValue()) {
                BleConnectPlugKasaAPActivity.this.Bh();
            } else {
                qb0.a.p("fail to get child device list");
                BleConnectPlugKasaAPActivity.this.Dh();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleConnectPlugKasaAPActivity.this.isDestroyed()) {
                return;
            }
            BleConnectPlugKasaAPActivity.this.Eh("ble disable");
        }
    }

    class f implements df0.g<i80.a> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.b() == 0) {
                BleConnectPlugKasaAPActivity.this.f55786e = new QuickSetupInfoBean(aVar.a(), BleConnectPlugKasaAPActivity.this.f55795s);
                BleConnectPlugKasaAPActivity.this.f55789i.w0();
            } else if (aVar.b() == -1500) {
                BleConnectPlugKasaAPActivity.this.Eh("ble scan, no find device");
            } else {
                BleConnectPlugKasaAPActivity.this.Th("ble connect device fail");
            }
        }
    }

    class g implements TPMaterialDialogV2.d {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BleConnectPlugKasaAPActivity.this.f55791o = true;
            j.j0(BleConnectPlugKasaAPActivity.this.f55786e, "ConnectingWiFiPage");
        }
    }

    private void Ah() {
        Fh();
        PlugNickNameInputActivity.oh(this, yh());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        this.f55789i.b0();
        Fh();
        PowerStripQuickSetupBleActivity.vh(this, yh());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ch() {
        QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
        String deviceModel = quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null;
        qb0.a.f("PowerStripObd", "gotoQuickSetupPage deviceModel: " + deviceModel);
        if (z.n(deviceModel)) {
            this.f55789i.F0();
        } else if (yc0.c.z(deviceModel)) {
            this.f55789i.M0();
        } else {
            Ah();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        new TPMaterialDialogV2.Builder(this).j("Get power strip child device list failed.").o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: fx.a
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f76192a.Gh(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(String str) {
        Th(str);
    }

    private void Fh() {
        QuickSetupViewModel quickSetupViewModel;
        if (j.R(this.f55786e)) {
            QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
            String deviceIdMD5 = quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5();
            if (TextUtils.isEmpty(deviceIdMD5) || (quickSetupViewModel = this.f55789i) == null) {
                return;
            }
            quickSetupViewModel.O0(deviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh(View view) {
        Nh(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f55796v;
        int i11 = (int) ((jCurrentTimeMillis - j11) / 1000);
        if (j11 == 0 || i11 < 0) {
            i11 = 0;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
        if (quickSetupInfoBean != null) {
            s.L(quickSetupInfoBean.getDeviceType(), this.f55786e.getDeviceModel(), this.f55786e.getDeviceIdMD5(), i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            Kh("parse component fail");
            return;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
        if (quickSetupInfoBean != null) {
            quickSetupInfoBean.setComponentResult(quickSetupComponentResult);
        }
        Mh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(String str) {
        this.f55789i.close();
        Th(str);
    }

    private void Lh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.b(this)) {
            Vh();
        } else {
            this.f55785d.postDelayed(new e(), 5000L);
        }
    }

    private void Mh() {
        String str;
        if (!(y.b(this) && this.f55789i.Q0())) {
            Th("ble break connect");
            return;
        }
        QuickSetupInfoParams quickSetupInfoParams = new QuickSetupInfoParams();
        quickSetupInfoParams.setTime(wh());
        LoginAccountParams loginAccountParams = new LoginAccountParams();
        String password = "";
        if (u10.a.g() == null || u10.a.g().e() == null) {
            str = "";
        } else {
            TCAccountBean tCAccountBeanE = u10.a.g().e();
            String cloudUserName = (tCAccountBeanE == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
            if (tCAccountBeanE != null && tCAccountBeanE.getPassword() != null) {
                password = tCAccountBeanE.getPassword();
            }
            str = password;
            password = cloudUserName;
        }
        loginAccountParams.setUsername(password);
        loginAccountParams.setPassword(str);
        quickSetupInfoParams.setAccount(loginAccountParams);
        quickSetupInfoParams.setWireless(this.f55787f);
        this.f55789i.u1(quickSetupInfoParams);
        this.f55796v = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(int i11) {
        Intent intent = new Intent(this, (Class<?>) BlePlugConnectApFailedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", this.f55786e);
        bundle.putInt("wifi_error_code", i11);
        intent.putExtras(bundle);
        startActivityForResult(intent, 111);
    }

    private void Oh() {
        this.f55789i.v0().observe(this, new a());
        this.f55789i.J0().observe(this, new b());
        this.f55789i.E0().observe(this, new c());
        this.f55789i.L0().observe(this, new d());
    }

    private void Ph() {
        this.f55784c.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        this.f55784c.o(true);
        this.f55784c.q();
    }

    private void Qh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f55788g);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strB = RemodelOnboardingLoadingUIResourceResolver.b(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f55782a.setImageAsset(strB);
    }

    private void Rh() {
        Qh();
        Ph();
        Sh();
    }

    private void Sh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f55788g);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strC = RemodelOnboardingLoadingUIResourceResolver.c(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f55783b.setImageAsset(strC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th(String str) {
        BleNoFindActivity.nh(this, this.f55788g, 100);
        m0.a(BleConnectPlugKasaAPActivity.class, BleNoFindActivity.class, str);
    }

    private void Uh() {
        j.q0(this, new g());
    }

    private void Vh() {
        this.f55790k = this.f55789i.m1().M0(new f());
    }

    private void initView() {
        this.f55788g = j.t(this.f55786e);
        this.f55785d = new Handler();
        ((TextView) findViewById(R.id.text_title)).setText(getString(R.string.quicksetup_plug_connect_ap));
        ((TextView) findViewById(R.id.text_subtitle)).setText(getString(R.string.wifi_setup_connecting_to_device_text));
        this.f55782a = (AppSVGImageView) findViewById(R.id.image_svg_background);
        this.f55784c = (KasaLottieAnimationView) findViewById(R.id.view_animation);
        this.f55783b = (AppSVGImageView) findViewById(R.id.image_svg_foreground);
        Rh();
        Oh();
        Mh();
    }

    private void vh() {
        this.f55784c.h();
    }

    private DeviceTimeParams wh() {
        DeviceTimeParams deviceTimeParamsA0 = m.i() ? this.f55789i.A0() : this.f55789i.z0();
        if (j.g0(this.f55786e) && j.V(this.f55792p, this.f55793q)) {
            deviceTimeParamsA0.setLatitude(this.f55793q);
            deviceTimeParamsA0.setLongitude(this.f55792p);
        }
        return deviceTimeParamsA0;
    }

    private void xh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55786e = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55787f = (WirelessInfoParams) extras.getSerializable("ap_ssid");
        QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
        if (quickSetupInfoBean != null) {
            this.f55792p = quickSetupInfoBean.getLongitude();
            this.f55793q = this.f55786e.getLatitude();
            this.f55795s = this.f55786e.getOnboardingStartTime();
        }
    }

    private QuickSetupInfoBean yh() {
        QuickSetupInfoBean quickSetupInfoBean;
        if (this.f55794r == null) {
            this.f55794r = "";
        }
        String strH = ac0.a.h(this.f55794r);
        if (j.R(this.f55786e)) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f55786e;
            quickSetupInfoBean = new QuickSetupInfoBean(quickSetupInfoBean2 != null ? quickSetupInfoBean2.getDeviceIdMD5() : "", this.f55787f.getSsid(), this.f55795s);
        } else {
            quickSetupInfoBean = new QuickSetupInfoBean(strH, this.f55787f.getSsid(), this.f55795s);
        }
        quickSetupInfoBean.setResultDeviceIdMD5(strH);
        quickSetupInfoBean.setResultDeviceId(this.f55794r);
        QuickSetupInfoBean quickSetupInfoBean3 = this.f55786e;
        if (quickSetupInfoBean3 != null) {
            quickSetupInfoBean.setComponentResult(quickSetupInfoBean3.getComponentResult());
        }
        qb0.a.f("PowerStripObd", "getQuickSetupInfoBean: " + xc0.b.k(quickSetupInfoBean));
        return quickSetupInfoBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        Fh();
        PlugInheritAfterSetQsInfoActivity.yh(this, yh());
        finish();
    }

    public void Ih() {
        this.f55789i.c0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 100) {
            if (i12 == -1) {
                Lh();
                return;
            }
        } else if (i11 == 111) {
            if (i12 == -1) {
                Mh();
                return;
            } else if (i12 == 123) {
                finish();
                return;
            }
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Uh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_close) {
            return;
        }
        Uh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.layout_connecting_progress);
        xh();
        QuickSetupInfoBean quickSetupInfoBean = this.f55786e;
        this.f55789i = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.f55785d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.f55791o) {
            j.j(this.f55786e);
        }
        vh();
        io.reactivex.disposables.b bVar = this.f55790k;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
