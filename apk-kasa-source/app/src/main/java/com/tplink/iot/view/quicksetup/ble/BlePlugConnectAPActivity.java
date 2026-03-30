package com.tplink.iot.view.quicksetup.ble;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.common.PlugNickNameInputActivity;
import com.tplink.iot.view.quicksetup.plug.powerstrip.PowerStripQuickSetupBleActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpcontrols.TPRippleBackground;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.LoginAccountParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import oe0.y;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BlePlugConnectAPActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPRippleBackground f55655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f55656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f55657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBean f55658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WirelessInfoParams f55659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f55660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f55661g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickSetupViewModel f55662i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.b f55663k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f55664o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f55665p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f55666q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f55667r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f55668s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f55669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f55670w = 0;

    class a implements Observer<n<QuickSetupComponentResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                BlePlugConnectAPActivity.this.Nh("get component fail");
            } else {
                BlePlugConnectAPActivity.this.Mh(nVar.a());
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
                BlePlugConnectAPActivity.this.Qh(1);
                return;
            }
            if (nVar.b() != 0 || nVar.a() == null) {
                int iB = nVar.b();
                switch (iB) {
                    case -1705:
                    case -1704:
                    case -1703:
                        BlePlugConnectAPActivity.this.setResult(iB);
                        BlePlugConnectAPActivity.this.finish();
                        break;
                    default:
                        BlePlugConnectAPActivity.this.Qh(iB);
                        break;
                }
                return;
            }
            BlePlugConnectAPActivity.this.f55668s = nVar.a().getDeviceId();
            if (j.d0(BlePlugConnectAPActivity.this.f55658d)) {
                BlePlugConnectAPActivity.this.f55662i.D0();
            } else {
                BlePlugConnectAPActivity.this.Eh();
            }
            BlePlugConnectAPActivity.this.Lh();
            BlePlugConnectAPActivity.this.Kh();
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
                BlePlugConnectAPActivity.this.Bh();
            } else {
                BlePlugConnectAPActivity.this.Eh();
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
                BlePlugConnectAPActivity.this.Qh(1);
            } else if (nVar.a().booleanValue()) {
                BlePlugConnectAPActivity.this.Dh();
            } else {
                qb0.a.p("fail to get child device list");
                BlePlugConnectAPActivity.this.Fh();
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlePlugConnectAPActivity.this.isDestroyed()) {
                return;
            }
            BlePlugConnectAPActivity.this.Gh("ble disable");
        }
    }

    class f implements df0.g<i80.a> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.b() == 0) {
                BlePlugConnectAPActivity.this.f55658d = new QuickSetupInfoBean(aVar.a(), BlePlugConnectAPActivity.this.f55669v);
                BlePlugConnectAPActivity.this.f55662i.w0();
            } else if (aVar.b() == -1500) {
                BlePlugConnectAPActivity.this.Gh("ble scan, no find device");
            } else {
                BlePlugConnectAPActivity.this.Sh("ble connect device fail");
            }
        }
    }

    class g implements TPMaterialDialogV2.d {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BlePlugConnectAPActivity.this.f55665p = true;
            j.j0(BlePlugConnectAPActivity.this.f55658d, "ConnectingWiFiPage");
        }
    }

    private QuickSetupInfoBean Ah() {
        QuickSetupInfoBean quickSetupInfoBean;
        if (this.f55668s == null) {
            this.f55668s = "";
        }
        String strH = ac0.a.h(this.f55668s);
        if (j.R(this.f55658d)) {
            QuickSetupInfoBean quickSetupInfoBean2 = this.f55658d;
            quickSetupInfoBean = new QuickSetupInfoBean(quickSetupInfoBean2 != null ? quickSetupInfoBean2.getDeviceIdMD5() : "", this.f55659e.getSsid(), this.f55669v);
        } else {
            quickSetupInfoBean = new QuickSetupInfoBean(strH, this.f55659e.getSsid(), this.f55669v);
        }
        quickSetupInfoBean.setResultDeviceIdMD5(strH);
        quickSetupInfoBean.setResultDeviceId(this.f55668s);
        QuickSetupInfoBean quickSetupInfoBean3 = this.f55658d;
        if (quickSetupInfoBean3 != null) {
            quickSetupInfoBean.setComponentResult(quickSetupInfoBean3.getComponentResult());
        }
        qb0.a.f("PowerStripObd", "getQuickSetupInfoBean: " + xc0.b.k(quickSetupInfoBean));
        return quickSetupInfoBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        Hh();
        PlugInheritAfterSetQsInfoActivity.yh(this, Ah());
        finish();
    }

    private void Ch() {
        Hh();
        PlugNickNameInputActivity.oh(this, Ah());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        this.f55662i.b0();
        Hh();
        PowerStripQuickSetupBleActivity.vh(this, Ah());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
        String deviceModel = quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null;
        qb0.a.f("PowerStripObd", "gotoQuickSetupPage deviceModel: " + deviceModel);
        if (z.n(deviceModel)) {
            this.f55662i.F0();
        } else {
            Ch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        new TPMaterialDialogV2.Builder(this).j("Get power strip child device list failed.").o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: dx.e
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f74862a.Ih(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh(String str) {
        Sh(str);
    }

    private void Hh() {
        QuickSetupViewModel quickSetupViewModel;
        if (j.R(this.f55658d)) {
            QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
            String deviceIdMD5 = quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5();
            if (TextUtils.isEmpty(deviceIdMD5) || (quickSetupViewModel = this.f55662i) == null) {
                return;
            }
            quickSetupViewModel.O0(deviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(View view) {
        Qh(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jh(ValueAnimator valueAnimator) {
        this.f55656b.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f55670w;
        int i11 = (int) ((jCurrentTimeMillis - j11) / 1000);
        if (j11 == 0 || i11 < 0) {
            i11 = 0;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
        if (quickSetupInfoBean != null) {
            s.L(quickSetupInfoBean.getDeviceType(), this.f55658d.getDeviceModel(), this.f55658d.getDeviceIdMD5(), i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            Nh("parse component fail");
            return;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
        if (quickSetupInfoBean != null) {
            quickSetupInfoBean.setComponentResult(quickSetupComponentResult);
        }
        Ph();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh(String str) {
        this.f55662i.close();
        Sh(str);
    }

    private void Oh() {
        if (com.tplink.iot.view.quicksetup.base.ble.d.b(this)) {
            Wh();
        } else {
            this.f55657c.postDelayed(new e(), 5000L);
        }
    }

    private void Ph() {
        String str;
        if (!(y.b(this) && this.f55662i.Q0())) {
            Sh("ble break connect");
            return;
        }
        QuickSetupInfoParams quickSetupInfoParams = new QuickSetupInfoParams();
        quickSetupInfoParams.setTime(yh());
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
        quickSetupInfoParams.setWireless(this.f55659e);
        this.f55662i.u1(quickSetupInfoParams);
        this.f55670w = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh(int i11) {
        Intent intent = new Intent(this, (Class<?>) BlePlugConnectApFailedActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", this.f55658d);
        bundle.putInt("wifi_error_code", i11);
        intent.putExtras(bundle);
        startActivityForResult(intent, 111);
    }

    private void Rh() {
        this.f55662i.v0().observe(this, new a());
        this.f55662i.J0().observe(this, new b());
        this.f55662i.E0().observe(this, new c());
        this.f55662i.L0().observe(this, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh(String str) {
        BleNoFindActivity.nh(this, this.f55660f, 100);
        m0.a(BlePlugConnectAPActivity.class, BleNoFindActivity.class, str);
    }

    private void Th() {
        j.q0(this, new g());
    }

    private void Uh(int[] iArr, int i11) {
        if (iArr == null || iArr.length == 0) {
            this.f55656b.setVisibility(8);
            return;
        }
        if (iArr.length == 1) {
            this.f55656b.setVisibility(0);
            this.f55656b.setImageResource(iArr[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i11);
            this.f55664o = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dx.f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f74863a.Jh(valueAnimator);
                }
            });
            this.f55664o.setRepeatCount(-1);
            this.f55664o.setRepeatMode(2);
            this.f55664o.start();
            return;
        }
        this.f55656b.setVisibility(0);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        for (int i12 : iArr) {
            try {
                animationDrawable.addFrame(ContextCompat.getDrawable(this, i12), i11);
            } catch (Exception e11) {
                qb0.a.g("BlePlugConnectApActivity", e11, "getDrawable fail. resId: " + i12, new Object[0]);
            }
        }
        this.f55656b.setImageDrawable(animationDrawable);
        animationDrawable.start();
    }

    private void Vh() {
        Uh(ix.b.q(this.f55661g, this.f55660f), 500);
    }

    private void Wh() {
        this.f55663k = this.f55662i.l1().M0(new f());
    }

    private void initView() {
        this.f55660f = j.t(this.f55658d);
        this.f55661g = j.x(this.f55658d);
        this.f55657c = new Handler();
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ((TextView) findViewById(R.id.qs_tv_status)).setText(getString(R.string.quicksetup_plug_connect_ap));
        ((ImageView) findViewById(R.id.qs_m5)).setImageResource(ix.b.k(this.f55661g, this.f55660f));
        this.f55656b = (ImageView) findViewById(R.id.qs_m5_led);
        TPRippleBackground tPRippleBackground = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg);
        this.f55655a = tPRippleBackground;
        tPRippleBackground.e();
        Vh();
        Rh();
        Ph();
    }

    private void wh() {
        TPRippleBackground tPRippleBackground = this.f55655a;
        if (tPRippleBackground != null) {
            tPRippleBackground.f();
        }
    }

    private void xh() {
        ValueAnimator valueAnimator = this.f55664o;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55664o.cancel();
            this.f55664o = null;
        }
        ImageView imageView = this.f55656b;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) this.f55656b.getDrawable()).stop();
    }

    private DeviceTimeParams yh() {
        DeviceTimeParams deviceTimeParamsZ0 = this.f55662i.z0();
        if (j.g0(this.f55658d) && j.V(this.f55666q, this.f55667r)) {
            deviceTimeParamsZ0.setLatitude(this.f55667r);
            deviceTimeParamsZ0.setLongitude(this.f55666q);
        }
        return deviceTimeParamsZ0;
    }

    private void zh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55658d = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
        this.f55659e = (WirelessInfoParams) extras.getSerializable("ap_ssid");
        QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
        if (quickSetupInfoBean != null) {
            this.f55666q = quickSetupInfoBean.getLongitude();
            this.f55667r = this.f55658d.getLatitude();
            this.f55669v = this.f55658d.getOnboardingStartTime();
        }
    }

    public void Lh() {
        this.f55662i.c0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 100) {
            if (i12 == -1) {
                Oh();
                return;
            }
        } else if (i11 == 111) {
            if (i12 == -1) {
                Ph();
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
        Th();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_close) {
            return;
        }
        Th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_plug_connect_ap);
        j.l0(this, R.color.quicksetup_bg_blue);
        zh();
        QuickSetupInfoBean quickSetupInfoBean = this.f55658d;
        this.f55662i = (QuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5())).get(QuickSetupViewModel.class);
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.f55657c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (this.f55665p) {
            j.j(this.f55658d);
        }
        wh();
        xh();
        io.reactivex.disposables.b bVar = this.f55663k;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
