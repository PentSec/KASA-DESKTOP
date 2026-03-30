package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.databinding.ActivityKasaSoftapConnectingProgressBinding;
import com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup.KasaSoftApInheritAfterSetQsInfoActivity;
import com.tplink.iot.kasadevices.onboarding.softap.view.quicksetup.KasaSoftApQsNicknameActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDevicePairingFailedActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import df0.g;
import g80.y;
import java.util.concurrent.TimeUnit;
import uo.s;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApPairDeviceActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityKasaSoftapConnectingProgressBinding f44440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f44441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickSetupInfoBundle f44442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessInfoParams f44443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BulbQuickSetupViewModel f44444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f44445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f44446g;

    class a implements Observer<n<QuickSetupInfoResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupInfoResult> nVar) {
            if (nVar != null) {
                m0.b("prepare to find device");
                if (KasaSoftApPairDeviceActivity.this.f44442c.inNeedDisplayInherit() && KasaSoftApPairDeviceActivity.this.f44442c.isSelectFollowInherit()) {
                    KasaSoftApPairDeviceActivity.this.f44442c.setInheritAndSuccess(true);
                }
                if (KasaSoftApPairDeviceActivity.this.f44442c.isFromQuickDiscovery()) {
                    KasaSoftApPairDeviceActivity.this.lh();
                } else {
                    KasaSoftApPairDeviceActivity.this.kh();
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
                KasaSoftApPairDeviceActivity.this.vh("find device fail");
            } else {
                KasaSoftApPairDeviceActivity.this.qh(num);
            }
        }
    }

    class c implements g<Boolean> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            y.a(AppContext.f64084c);
        }
    }

    class d implements g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            KasaSoftApPairDeviceActivity.this.mh();
        }
    }

    class e implements g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            KasaSoftApPairDeviceActivity.this.mh();
        }
    }

    private void initView() {
        this.f44440a.d(this);
        this.f44440a.f27579a.setVisibility(0);
        TextViewPlus textViewPlus = this.f44440a.f27582d;
        this.f44441b = textViewPlus;
        textViewPlus.setText(getString(R.string.quicksetup_plug_connect_ap));
        uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        Boolean bool = Boolean.TRUE;
        q qVarH0 = q.h0(bool);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qVarH0.q(10L, timeUnit).o0(bf0.a.a()).G(new c()).L0();
        q.h0(bool).q(20L, timeUnit).o0(bf0.a.a()).G(new d()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lh() {
        q.h0(Boolean.TRUE).o0(bf0.a.a()).G(new e()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.f44441b.setText(R.string.qs_pairing_device);
        this.f44444e.j0(this.f44442c.getDeviceIdMD5(), this.f44445f, false);
    }

    private void nh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44442c = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f44443d = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void oh() {
        KasaSoftApQsNicknameActivity.lh(this, this.f44442c);
        finish();
    }

    private void ph() {
        oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh(Integer num) {
        if (this.f44442c == null) {
            return;
        }
        qb0.a.q("QuickDiscovery", "handleFindDevice");
        sh();
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f44446g) / 1000);
        int iIntValue = num.intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            s.Z(this.f44442c.getDeviceType(), this.f44442c.getDeviceModel(), this.f44442c.getDeviceIdMD5(), iCurrentTimeMillis);
        } else if (iIntValue == 3) {
            s.K(this.f44442c.getDeviceType(), this.f44442c.getDeviceModel(), this.f44442c.getDeviceIdMD5(), iCurrentTimeMillis);
        }
        if (this.f44445f) {
            if (this.f44442c.isSetInheritAndSuccess()) {
                gs.b.a(this, this.f44442c);
                return;
            } else {
                ph();
                return;
            }
        }
        boolean z11 = num.intValue() == 1;
        this.f44442c.setNeedDisplayInherit(z11);
        if (z11) {
            KasaSoftApInheritAfterSetQsInfoActivity.lh(this, this.f44442c);
        } else {
            ph();
        }
    }

    public static void rh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApPairDeviceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void th() {
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f44444e;
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44442c;
        bulbQuickSetupViewModel.j1(quickSetupInfoBundle, bulbQuickSetupViewModel.Z(this, this.f44443d, quickSetupInfoBundle));
        this.f44446g = System.currentTimeMillis();
    }

    private void uh() {
        this.f44440a.f27580b.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        this.f44440a.f27584f.setAnimation("lottie/device/onboarding_loading.json");
        this.f44440a.f27584f.o(true);
        this.f44440a.f27584f.q();
        this.f44440a.f27581c.setImageAsset("svg/onboarding/devicegraphics/kh100_device_artwork.svg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh(String str) {
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44442c;
        String deviceModel = quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null;
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f44442c;
        if (quickSetupInfoBundle2 == null || !quickSetupInfoBundle2.isFromQuickDiscovery()) {
            KasaSoftApPairingFailedActivity.lh(this, this.f44443d, deviceModel, 101);
            m0.a(KasaSoftApPairDeviceActivity.class, KasaSoftApPairingFailedActivity.class, str);
        } else {
            DiscoveryDevicePairingFailedActivity.ih(this, deviceModel, 101);
            m0.a(KasaSoftApPairDeviceActivity.class, DiscoveryDevicePairingFailedActivity.class, str);
        }
        s.a0(this.f44442c.getDeviceType(), this.f44442c.getDeviceModel(), this.f44442c.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f44446g) / 1000));
    }

    private void wh() {
        ix.a.h(this, this.f44442c.getDeviceType(), this.f44442c.getDeviceModel(), "ConnectingWiFiPage");
    }

    private void xh() {
        this.f44444e.B0().observe(this, new a());
        this.f44444e.r0().observe(this, new b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 101 && i12 == -1) {
            mh();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        wh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.image_nav_back) {
            return;
        }
        wh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        this.f44440a = (ActivityKasaSoftapConnectingProgressBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_softap_connecting_progress);
        nh();
        this.f44445f = ix.a.e(this.f44442c);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44442c;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, quickSetupInfoBundle == null ? "" : quickSetupInfoBundle.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f44444e = bulbQuickSetupViewModel;
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f44442c;
        if (quickSetupInfoBundle2 != null) {
            bulbQuickSetupViewModel.i1(quickSetupInfoBundle2.getDeviceModel());
        }
        initView();
        xh();
        th();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        r rVar = this.mHandler;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
        }
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f44444e;
        if (bulbQuickSetupViewModel != null) {
            bulbQuickSetupViewModel.a0();
        }
        super.onDestroy();
    }

    public void sh() {
        qb0.a.q("QuickDiscovery", "onObdSuccess");
        this.f44444e.a1(this.f44442c.getDeviceIdMD5());
        this.f44444e.Y();
    }
}
