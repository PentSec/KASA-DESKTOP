package com.tplink.iot.view.quicksetup.bulb.kasa;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup.KasaSoftApInheritAfterSetQsInfoActivity;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.bulb.BulbPairingFailedActivity;
import com.tplink.iot.view.quicksetup.bulb.quicksetup.BulbNickNameInputActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.discovery.MatterPairingFailedActivity;
import com.tplink.iot.view.quicksetup.plug.powerstrip.PowerStripQuickSetupActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import g80.y;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import uo.s;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbConnectAPKasaActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppSVGImageView f56016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSVGImageView f56017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaLottieAnimationView f56018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private QuickSetupInfoBundle f56019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WirelessInfoParams f56020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BulbQuickSetupViewModel f56021f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f56023i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f56024k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56022g = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f56025o = "";

    class a implements Observer<n<QuickSetupInfoResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupInfoResult> nVar) {
            if (nVar != null) {
                m0.b("prepare to find device");
                if (SoftAPBulbConnectAPKasaActivity.this.f56019d.inNeedDisplayInherit() && SoftAPBulbConnectAPKasaActivity.this.f56019d.isSelectFollowInherit()) {
                    SoftAPBulbConnectAPKasaActivity.this.f56019d.setInheritAndSuccess(true);
                }
                if (!SoftAPBulbConnectAPKasaActivity.this.f56019d.isFromQuickDiscovery()) {
                    SoftAPBulbConnectAPKasaActivity.this.oh();
                } else if (nVar.b() == 2) {
                    SoftAPBulbConnectAPKasaActivity.this.f56022g = false;
                    SoftAPBulbConnectAPKasaActivity.this.Eh("find device fail");
                } else {
                    SoftAPBulbConnectAPKasaActivity.this.f56022g = true;
                    SoftAPBulbConnectAPKasaActivity.this.ph();
                }
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num == null || num.intValue() == 0) {
                SoftAPBulbConnectAPKasaActivity.this.Eh("find device fail");
            } else {
                SoftAPBulbConnectAPKasaActivity.this.vh(num);
            }
        }
    }

    class c implements Observer<n<Boolean>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(n<Boolean> nVar) {
            if (nVar == null) {
                SoftAPBulbConnectAPKasaActivity.this.Eh("find device fail");
            } else if (nVar.a().booleanValue()) {
                SoftAPBulbConnectAPKasaActivity.this.th();
            } else {
                qb0.a.p("fail to get child device list");
                SoftAPBulbConnectAPKasaActivity.this.wh();
            }
        }
    }

    class d implements df0.g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            y.a(AppContext.f64084c);
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            SoftAPBulbConnectAPKasaActivity.this.qh();
        }
    }

    class f implements df0.g<Boolean> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            SoftAPBulbConnectAPKasaActivity.this.qh();
        }
    }

    private void Ah() {
        this.f56018c.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        this.f56018c.o(true);
        this.f56018c.q();
    }

    private void Bh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f56025o);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strB = RemodelOnboardingLoadingUIResourceResolver.b(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f56016a.setImageAsset(strB);
    }

    private void Ch() {
        Bh();
        Ah();
        Dh();
    }

    private void Dh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f56025o);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strC = RemodelOnboardingLoadingUIResourceResolver.c(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f56017b.setImageAsset(strC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(String str) {
        String deviceModel;
        String deviceType;
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56019d;
        if (quickSetupInfoBundle != null) {
            deviceModel = quickSetupInfoBundle.getDeviceModel();
            deviceType = this.f56019d.getDeviceType();
        } else {
            deviceModel = null;
            deviceType = null;
        }
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f56019d;
        if (quickSetupInfoBundle2 == null || !quickSetupInfoBundle2.isFromQuickDiscovery()) {
            BulbPairingFailedActivity.mh(this, this.f56020e, deviceType, deviceModel, 101);
            m0.a(SoftAPBulbConnectAPKasaActivity.class, BulbPairingFailedActivity.class, str);
        } else {
            MatterPairingFailedActivity.ih(this, deviceModel, 101);
            m0.a(SoftAPBulbConnectAPKasaActivity.class, MatterPairingFailedActivity.class, str);
        }
        s.a0(this.f56019d.getDeviceType(), this.f56019d.getDeviceModel(), this.f56019d.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f56024k) / 1000));
    }

    private void Fh() {
        ix.a.h(this, this.f56019d.getDeviceType(), this.f56019d.getDeviceModel(), "ConnectingWiFiPage");
    }

    private void Gh() {
        this.f56021f.B0().observe(this, new a());
        this.f56021f.r0().observe(this, new b());
        this.f56021f.w0().observe(this, new c());
    }

    private void initView() {
        TextView textView = (TextView) findViewById(R.id.text_title);
        if (this.f56019d.isFromQuickDiscovery()) {
            textView.setText(getString(R.string.qs_pairing_device));
        } else {
            textView.setText(getString(R.string.quicksetup_plug_connect_ap));
        }
        TextView textView2 = (TextView) findViewById(R.id.text_subtitle);
        textView2.setText(getString(R.string.wifi_setup_connecting_to_device_text));
        textView2.setVisibility(8);
        this.f56016a = (AppSVGImageView) findViewById(R.id.image_svg_background);
        this.f56018c = (KasaLottieAnimationView) findViewById(R.id.view_animation);
        this.f56017b = (AppSVGImageView) findViewById(R.id.image_svg_foreground);
        Ch();
        Gh();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f56021f;
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56019d;
        bulbQuickSetupViewModel.j1(quickSetupInfoBundle, bulbQuickSetupViewModel.Z(this, this.f56020e, quickSetupInfoBundle));
        this.f56024k = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        Boolean bool = Boolean.TRUE;
        q qVarH0 = q.h0(bool);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qVarH0.q(10L, timeUnit).o0(bf0.a.a()).G(new d()).L0();
        q.h0(bool).q(20L, timeUnit).o0(bf0.a.a()).G(new e()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        q.h0(Boolean.TRUE).o0(bf0.a.a()).G(new f()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.f56021f.j0(this.f56019d.getDeviceIdMD5(), this.f56023i, this.f56019d.isFromTSS());
    }

    private void rh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56019d = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f56020e = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void sh() {
        BulbNickNameInputActivity.lh(this, this.f56019d);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        this.f56021f.X();
        PowerStripQuickSetupActivity.lh(this, this.f56019d);
        finish();
    }

    private void uh() {
        if (z.n(this.f56019d.getDeviceModel())) {
            this.f56021f.v0();
        } else if (yc0.c.z(this.f56019d.getDeviceModel())) {
            this.f56021f.C0();
        } else {
            sh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(Integer num) {
        if (this.f56019d == null) {
            return;
        }
        qb0.a.q("QuickDiscovery", "handleFindDevice");
        zh();
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f56024k) / 1000);
        int iIntValue = num.intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            s.Z(this.f56019d.getDeviceType(), this.f56019d.getDeviceModel(), this.f56019d.getDeviceIdMD5(), iCurrentTimeMillis);
        } else if (iIntValue == 3) {
            s.K(this.f56019d.getDeviceType(), this.f56019d.getDeviceModel(), this.f56019d.getDeviceIdMD5(), iCurrentTimeMillis);
        }
        if (this.f56023i) {
            if (this.f56019d.isSetInheritAndSuccess()) {
                ix.a.c(this, this.f56019d);
                return;
            } else {
                uh();
                return;
            }
        }
        boolean z11 = num.intValue() == 1;
        this.f56019d.setNeedDisplayInherit(z11);
        if (z11) {
            KasaSoftApInheritAfterSetQsInfoActivity.lh(this, this.f56019d);
        } else {
            uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        new TPMaterialDialogV2.Builder(this).j("Get power strip child device list failed.").o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.quicksetup.bulb.kasa.i
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f56054a.xh(view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(View view) {
        Eh("find device fail");
    }

    public static void yh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) SoftAPBulbConnectAPKasaActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != 101 || i12 != -1) {
            super.onActivityResult(i11, i12, intent);
        } else {
            if (this.f56022g) {
                qh();
                return;
            }
            BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f56021f;
            QuickSetupInfoBundle quickSetupInfoBundle = this.f56019d;
            bulbQuickSetupViewModel.j1(quickSetupInfoBundle, bulbQuickSetupViewModel.Z(this, this.f56020e, quickSetupInfoBundle));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_close) {
            return;
        }
        Fh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.layout_connecting_progress);
        rh();
        this.f56023i = ix.a.e(this.f56019d);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56019d;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f56021f = bulbQuickSetupViewModel;
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f56019d;
        if (quickSetupInfoBundle2 != null) {
            bulbQuickSetupViewModel.i1(quickSetupInfoBundle2.getDeviceModel());
            this.f56025o = r.h(this.f56019d.getDeviceModel());
        }
        initView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        com.tplink.libbaseui.base.core.r rVar = this.mHandler;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
        }
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f56021f;
        if (bulbQuickSetupViewModel != null) {
            bulbQuickSetupViewModel.a0();
        }
        super.onDestroy();
    }

    public void zh() {
        qb0.a.q("QuickDiscovery", "onObdSuccess");
        this.f56021f.a1(this.f56019d.getDeviceIdMD5());
        boolean z11 = !z.n(this.f56019d.getDeviceModel());
        boolean z12 = !yc0.c.z(this.f56019d.getDeviceModel());
        if (z11 && z12) {
            this.f56021f.Y();
        }
    }
}
