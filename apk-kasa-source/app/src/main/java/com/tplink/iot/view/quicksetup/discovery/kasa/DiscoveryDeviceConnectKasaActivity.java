package com.tplink.iot.view.quicksetup.discovery.kasa;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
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
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.base.e;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.BulbInheritBeforeSetQsInfoActivity;
import com.tplink.iot.view.quicksetup.bulb.kasa.SoftAPBulbConnectAPKasaActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDevicePairingFailedActivity;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import df0.g;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class DiscoveryDeviceConnectKasaActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppSVGImageView f56365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSVGImageView f56366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaLottieAnimationView f56367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f56368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f56369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BulbQuickSetupViewModel f56370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.b f56371g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.b f56372i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f56374o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f56376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f56377r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private QuickSetupInfoBundle f56373k = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f56375p = "";

    class a implements g<i80.a> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d()) {
                qb0.a.e("sendTDPBroadcast 4");
                DiscoveryDeviceConnectKasaActivity.this.zh("TDP scan fail");
            } else {
                qb0.a.e("sendTDPBroadcast 3");
                DiscoveryDeviceConnectKasaActivity.this.f56374o = aVar.a();
                DiscoveryDeviceConnectKasaActivity.this.th();
            }
        }
    }

    class b implements Observer<n<QuickSetupComponentResult>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar != null && nVar.b() == 0) {
                DiscoveryDeviceConnectKasaActivity.this.xh(nVar.a());
            } else {
                qb0.a.e("getQsComponentResultLiveData fail");
                DiscoveryDeviceConnectKasaActivity.this.zh("get component fail");
            }
        }
    }

    class c implements Observer<n<InheritInfoResult>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<InheritInfoResult> nVar) {
            boolean z11 = false;
            if (nVar == null || nVar.b() != 0) {
                DiscoveryDeviceConnectKasaActivity.this.f56377r = false;
            } else {
                InheritInfoResult inheritInfoResultA = nVar.a();
                DiscoveryDeviceConnectKasaActivity discoveryDeviceConnectKasaActivity = DiscoveryDeviceConnectKasaActivity.this;
                if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                    z11 = true;
                }
                discoveryDeviceConnectKasaActivity.f56377r = z11;
            }
            DiscoveryDeviceConnectKasaActivity.this.nh();
        }
    }

    class d implements g<Long> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (DiscoveryDeviceConnectKasaActivity.this.f56369e) {
                return;
            }
            DiscoveryDeviceConnectKasaActivity.this.sh("total timeout, exceed 2min");
        }
    }

    private void Ah() {
        Jh();
        qb0.a.e("searchDevice 2");
        yh();
    }

    private void Bh() {
        q.f1(2L, TimeUnit.SECONDS).G(new g() { // from class: nx.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83697a.vh((Long) obj);
            }
        }).L0();
    }

    private void Ch() {
        qb0.a.e("sendTDPBroadcast 2 deviceIdMD5: " + this.f56373k.getDeviceIdMD5());
        this.f56371g = this.f56370f.f1(this.f56373k.getDeviceIdMD5()).M0(new a());
    }

    private void Dh() {
        this.f56367c.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        this.f56367c.o(true);
        this.f56367c.q();
    }

    private void Eh() {
        AddDeviceViewType addDeviceViewTypeA = e.a(this.f56375p);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strB = RemodelOnboardingLoadingUIResourceResolver.b(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f56365a.setImageAsset(strB);
    }

    private void Fh() {
        Eh();
        Dh();
        Gh();
    }

    private void Gh() {
        AddDeviceViewType addDeviceViewTypeA = e.a(this.f56375p);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strC = RemodelOnboardingLoadingUIResourceResolver.c(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f56366b.setImageAsset(strC);
    }

    private void Hh() {
        ix.a.h(this, this.f56373k.getDeviceType(), this.f56373k.getDeviceModel(), "SearchDevicePage");
    }

    private void Ih() {
        Jh();
        this.f56370f.x0();
    }

    private void Jh() {
        this.f56372i = q.f1(120L, TimeUnit.SECONDS).o0(bf0.a.a()).M0(new d());
    }

    private void Kh() {
        this.f56370f.y0().observe(this, new b());
        this.f56370f.t0().observe(this, new c());
    }

    private void initView() {
        ((TextView) findViewById(R.id.text_title)).setText(getString(R.string.quicksetup_looking_for_plug_new));
        TextView textView = (TextView) findViewById(R.id.text_subtitle);
        textView.setText(getString(R.string.wifi_setup_connecting_to_device_text));
        textView.setVisibility(8);
        this.f56365a = (AppSVGImageView) findViewById(R.id.image_svg_background);
        this.f56367c = (KasaLottieAnimationView) findViewById(R.id.view_animation);
        this.f56366b = (AppSVGImageView) findViewById(R.id.image_svg_foreground);
        Fh();
        Kh();
        this.f56374o = this.f56373k.getDeviceIdMD5();
        this.f56370f.G0(this.f56373k.getDeviceIdMD5());
        Ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nh() {
        if (this.f56377r) {
            rh();
        } else {
            qh();
        }
    }

    private void oh() {
        if (!this.f56376q) {
            qh();
        } else {
            this.f56376q = false;
            this.f56370f.s0();
        }
    }

    private void ph() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        QuickSetupInfoBundle quickSetupInfoBundle = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f56373k = quickSetupInfoBundle;
        if (quickSetupInfoBundle != null) {
            this.f56375p = r.h(quickSetupInfoBundle.getDeviceModel());
        }
    }

    private void qh() {
        if (this.f56369e) {
            return;
        }
        this.f56369e = true;
        if (this.f56373k == null) {
            this.f56373k = new QuickSetupInfoBundle();
        }
        this.f56373k.setDeviceIdMD5(this.f56374o);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56373k;
        quickSetupInfoBundle.setOnBoardingType(ix.b.w(quickSetupInfoBundle.getDeviceType(), this.f56373k.getDeviceModel()));
        this.f56373k.setNeedDisplayInherit(this.f56377r);
        SoftAPBulbConnectAPKasaActivity.yh(this, this.f56373k, null);
    }

    private void rh() {
        if (this.f56369e) {
            return;
        }
        this.f56369e = true;
        if (this.f56373k == null) {
            QuickSetupInfoBundle quickSetupInfoBundle = new QuickSetupInfoBundle();
            this.f56373k = quickSetupInfoBundle;
            quickSetupInfoBundle.setDeviceIdMD5(this.f56374o);
        }
        this.f56373k.setNeedDisplayInherit(this.f56377r);
        BulbInheritBeforeSetQsInfoActivity.ih(this, this.f56373k, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(String str) {
        if (this.f56369e) {
            return;
        }
        this.f56369e = true;
        io.reactivex.disposables.b bVar = this.f56372i;
        if (bVar != null) {
            bVar.dispose();
        }
        Handler handler = this.f56368d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        QuickSetupInfoBundle quickSetupInfoBundle = this.f56373k;
        DiscoveryDevicePairingFailedActivity.ih(this, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, 103);
        m0.a(DiscoveryDeviceConnectKasaActivity.class, DiscoveryDevicePairingFailedActivity.class, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        this.f56370f.x0();
    }

    private void uh() {
        this.f56368d = new Handler();
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(Long l11) throws Exception {
        if (this.f56369e) {
            return;
        }
        Ch();
    }

    public static void wh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) DiscoveryDeviceConnectKasaActivity.class);
        Bundle bundle = new Bundle();
        if (quickSetupInfoBundle != null) {
            bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            qb0.a.e("parseComponentResult fail");
            zh("parse component fail");
            return;
        }
        if (this.f56373k == null) {
            this.f56373k = new QuickSetupInfoBundle();
        }
        this.f56373k.setComponentResult(quickSetupComponentResult);
        String strH = r.h(j.v(quickSetupComponentResult));
        if (!TextUtils.isEmpty(strH)) {
            this.f56373k.setDeviceModel(strH);
        }
        this.f56376q = ix.a.e(this.f56373k);
        oh();
    }

    private void yh() {
        Bh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(String str) {
        sh(str);
    }

    @Override // android.app.Activity
    public void finish() {
        this.f56369e = true;
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
        } else {
            if (i11 != 103) {
                return;
            }
            Ah();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Hh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close) {
            Hh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.layout_connecting_progress);
        ph();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f56370f = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f56373k.getDeviceModel());
        uh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f56369e = true;
        Handler handler = this.f56368d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f56368d = null;
        }
        io.reactivex.disposables.b bVar = this.f56371g;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f56372i;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f56369e = false;
    }
}
