package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.work.WorkRequest;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.Utils.q0;
import com.tplink.iot.databinding.ActivityKasaSoftapConnectingProgressBinding;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpwifi.TPWifiConnectReceiver;
import com.tplink.libtpwifi.TPWifiStateReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import uo.s;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApConnectDeviceApActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f44376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f44377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f44378c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private QuickSetupInfoBundle f44380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPWifiConnectReceiver f44381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPWifiStateReceiver f44382g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BulbQuickSetupViewModel f44384k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private io.reactivex.disposables.b f44385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private io.reactivex.disposables.b f44386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private io.reactivex.disposables.b f44387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f44388r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f44389s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f44390v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f44391w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f44393y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ActivityKasaSoftapConnectingProgressBinding f44394z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44379d = 48;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f44383i = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<WirelessScanInfoBean> f44392x = new ArrayList();

    class a implements wc0.a {

        /* JADX INFO: renamed from: com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApConnectDeviceApActivity$a$a, reason: collision with other inner class name */
        class RunnableC0379a implements Runnable {
            RunnableC0379a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!KasaSoftApConnectDeviceApActivity.this.f44378c && KasaSoftApConnectDeviceApActivity.this.f44383i) {
                    KasaSoftApConnectDeviceApActivity.this.Zh();
                    s.d0(KasaSoftApConnectDeviceApActivity.this.f44389s);
                }
            }
        }

        a() {
        }

        @Override // wc0.a
        public void a(String str, String str2) {
            if (KasaSoftApConnectDeviceApActivity.this.f44383i || "<unknown ssid>".equals(str) || !j.b0(KasaSoftApConnectDeviceApActivity.this.f44389s, str)) {
                return;
            }
            qb0.a.e("initWifiConnectReceiver connected");
            KasaSoftApConnectDeviceApActivity.this.f44390v = str2;
            KasaSoftApConnectDeviceApActivity.this.f44383i = true;
            KasaSoftApConnectDeviceApActivity.this.f44379d = 49;
            KasaSoftApConnectDeviceApActivity.this.f44377b.postDelayed(new RunnableC0379a(), 5000L);
        }

        @Override // wc0.a
        public void b(String str) {
            qb0.a.e("initWifiConnectReceiver connected");
            KasaSoftApConnectDeviceApActivity.this.f44390v = null;
            KasaSoftApConnectDeviceApActivity.this.f44383i = false;
        }

        @Override // wc0.a
        public void c(String str) {
            qb0.a.e("initWifiConnectReceiver disConnected 1");
            if (TextUtils.isEmpty(str) || !str.equals(KasaSoftApConnectDeviceApActivity.this.f44390v)) {
                return;
            }
            qb0.a.e("initWifiConnectReceiver disConnected 2");
            KasaSoftApConnectDeviceApActivity.this.f44390v = null;
            KasaSoftApConnectDeviceApActivity.this.f44383i = false;
        }
    }

    class b implements df0.g<i80.a> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d()) {
                qb0.a.e("sendTDPBroadcast 3");
                KasaSoftApConnectDeviceApActivity.this.f44388r = aVar.a();
                KasaSoftApConnectDeviceApActivity.this.Lh();
                return;
            }
            qb0.a.e("sendTDPBroadcast 4");
            if (KasaSoftApConnectDeviceApActivity.this.f44383i) {
                qb0.a.e("sendTDPBroadcast 5");
                KasaSoftApConnectDeviceApActivity.this.Xh("TDP scan fail");
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KasaSoftApConnectDeviceApActivity.this.f44378c) {
                return;
            }
            KasaSoftApConnectDeviceApActivity.this.f44384k.D0();
        }
    }

    class d implements Observer<n<QuickSetupComponentResult>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar != null && nVar.b() == 0) {
                KasaSoftApConnectDeviceApActivity.this.Rh(nVar.a());
            } else {
                qb0.a.e("getQsComponentResultLiveData fail");
                KasaSoftApConnectDeviceApActivity.this.Xh("get component fail");
            }
        }
    }

    class e implements Observer<n<List<WirelessScanInfoBean>>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<List<WirelessScanInfoBean>> nVar) {
            if (nVar == null || nVar.b() != 0) {
                qb0.a.e("getWirelessScanInfoLiveData fail");
                KasaSoftApConnectDeviceApActivity.this.Xh("get wireless list fail");
                s.E(KasaSoftApConnectDeviceApActivity.this.f44380e.getDeviceType(), KasaSoftApConnectDeviceApActivity.this.f44380e.getDeviceModel(), KasaSoftApConnectDeviceApActivity.this.f44388r);
                return;
            }
            KasaSoftApConnectDeviceApActivity.this.f44392x.clear();
            if (nVar.a() != null) {
                KasaSoftApConnectDeviceApActivity.this.f44392x.addAll(nVar.a());
            }
            if (!KasaSoftApConnectDeviceApActivity.this.f44391w) {
                KasaSoftApConnectDeviceApActivity.this.Sh();
            } else {
                KasaSoftApConnectDeviceApActivity.this.f44391w = false;
                KasaSoftApConnectDeviceApActivity.this.f44384k.s0();
            }
        }
    }

    class f implements Observer<n<InheritInfoResult>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<InheritInfoResult> nVar) {
            boolean z11 = false;
            if (nVar == null || nVar.b() != 0) {
                KasaSoftApConnectDeviceApActivity.this.f44393y = false;
            } else {
                InheritInfoResult inheritInfoResultA = nVar.a();
                KasaSoftApConnectDeviceApActivity kasaSoftApConnectDeviceApActivity = KasaSoftApConnectDeviceApActivity.this;
                if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                    z11 = true;
                }
                kasaSoftApConnectDeviceApActivity.f44393y = z11;
            }
            KasaSoftApConnectDeviceApActivity.this.Sh();
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KasaSoftApConnectDeviceApActivity.this.f44378c || KasaSoftApConnectDeviceApActivity.this.f44383i) {
                return;
            }
            KasaSoftApConnectDeviceApActivity.this.Mh();
        }
    }

    class h implements df0.g<Long> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (KasaSoftApConnectDeviceApActivity.this.f44378c) {
                return;
            }
            KasaSoftApConnectDeviceApActivity.this.ci("total timeout, exceed 2min");
        }
    }

    class i implements df0.g<Long> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (KasaSoftApConnectDeviceApActivity.this.f44378c) {
                if (KasaSoftApConnectDeviceApActivity.this.f44386p != null) {
                    KasaSoftApConnectDeviceApActivity.this.f44386p.dispose();
                }
            } else {
                if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(KasaSoftApConnectDeviceApActivity.this) || TextUtils.isEmpty(KasaSoftApConnectDeviceApActivity.this.f44389s)) {
                    return;
                }
                if (j.b0(KasaSoftApConnectDeviceApActivity.this.f44389s, wc0.i.k().l())) {
                    return;
                }
                qb0.a.e("checkSwitchWifiStateDoRetry is not SSidEquals");
                KasaSoftApConnectDeviceApActivity.this.f44383i = false;
                KasaSoftApConnectDeviceApActivity.this.gi();
            }
        }
    }

    private void Eh() {
        qb0.a.e("checkSwitchWifiStateDoRetry");
        this.f44386p = q.d0(5L, 3L, TimeUnit.SECONDS, jf0.a.c()).M0(new i());
    }

    private void Fh() {
        Kh();
    }

    private void Gh() {
        this.f44379d = 51;
        Kh();
    }

    private void Hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44389s = extras.getString("bulb_ssid");
        this.f44380e = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void Ih() {
        this.f44376a.setAlpha(1.0f);
        this.f44376a.setText(getString(R.string.quicksetup_scan_ap));
        this.f44377b.postDelayed(new c(), 2000L);
    }

    private void Jh() {
        this.f44377b.postDelayed(new g(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    private void Kh() {
        int i11 = this.f44379d;
        if (i11 != 49) {
            if (i11 != 51) {
                return;
            }
            Ih();
        } else {
            this.f44379d = 50;
            this.f44376a.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
            Gh();
            s.b0(this.f44380e.getDeviceType(), this.f44380e.getDeviceModel(), this.f44388r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh() {
        this.f44384k.x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        KasaSoftApDeviceSsidEmptyActivity.lh(this, this.f44380e);
        s.c0();
        finish();
    }

    private void Nh() {
        this.f44377b = new Handler();
        initView();
        fi();
        Yh();
    }

    private void Oh() {
        if (this.f44381f == null) {
            TPWifiConnectReceiver tPWifiConnectReceiver = new TPWifiConnectReceiver();
            this.f44381f = tPWifiConnectReceiver;
            tPWifiConnectReceiver.b(new a());
            k10.a.a(this, this.f44381f, TPWifiConnectReceiver.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ph(Boolean bool) throws Exception {
        if (this.f44378c) {
            return;
        }
        ai();
    }

    public static void Qh(Context context, String str, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApConnectDeviceApActivity.class);
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("bulb_ssid", str);
        }
        if (quickSetupInfoBundle != null) {
            bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            qb0.a.e("parseComponentResult fail");
            Xh("parse component fail");
            return;
        }
        if (this.f44380e == null) {
            this.f44380e = new QuickSetupInfoBundle();
        }
        this.f44380e.setComponentResult(quickSetupComponentResult);
        this.f44391w = ix.a.e(this.f44380e);
        Fh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh() {
        if (this.f44378c) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaSoftApWiFiListActivity.class);
        Bundle bundle = new Bundle();
        if (this.f44380e == null) {
            this.f44380e = new QuickSetupInfoBundle();
        }
        this.f44380e.setBulbSSID(this.f44389s);
        this.f44380e.setDeviceIdMD5(this.f44388r);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44380e;
        quickSetupInfoBundle.setOnBoardingType(ix.b.w(quickSetupInfoBundle.getDeviceType(), this.f44380e.getDeviceModel()));
        this.f44380e.setNeedDisplayInherit(this.f44393y);
        bundle.putSerializable("quick_setup_bundle", this.f44380e);
        if (!this.f44392x.isEmpty()) {
            bundle.putSerializable("ap_ssid_list", (Serializable) this.f44392x);
        }
        intent.putExtras(bundle);
        this.f44378c = true;
        startActivityForResult(intent, 102);
    }

    private void Th() {
        Ih();
    }

    private void Uh() {
        this.f44376a.setText(getString(R.string.quicksetup_looking_for_plug_new));
    }

    private void Vh() {
        Oh();
        if (wc0.i.k().q(this.f44389s)) {
            qb0.a.e("realSearchDeviceAfterOpenWifiWithPermission 1");
            this.f44383i = true;
            this.f44390v = wc0.i.k().j();
            this.f44379d = 49;
            Zh();
            s.d0(this.f44389s);
            return;
        }
        qb0.a.e("realSearchDeviceAfterOpenWifiWithPermission 2");
        this.f44383i = false;
        this.f44390v = null;
        Jh();
        q0.a(this.f44389s, null, null);
        Eh();
    }

    private void Wh() {
        this.f44383i = true;
        this.f44390v = null;
        this.f44379d = 49;
        Zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xh(String str) {
        int i11 = this.f44379d;
        if (i11 == 49 || i11 == 51) {
            ci(str);
        }
    }

    private void Yh() {
        Uh();
        this.f44379d = 48;
        ei();
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this) || TextUtils.isEmpty(this.f44389s)) {
            qb0.a.e("searchDevice 2");
            Wh();
        } else {
            qb0.a.e("searchDevice 1");
            Vh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zh() {
        this.f44384k.b1().G(new df0.g() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f44511a.Ph((Boolean) obj);
            }
        }).L0();
    }

    private void ai() {
        q<i80.a> qVarD1;
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this) || TextUtils.isEmpty(this.f44389s)) {
            qb0.a.e("sendTDPBroadcast 2");
            qVarD1 = this.f44384k.d1(ix.b.l(this.f44380e.getDeviceModel()));
        } else {
            qb0.a.e("sendTDPBroadcast 1");
            qVarD1 = this.f44384k.e1(this.f44389s, ix.b.l(this.f44380e.getDeviceModel()));
        }
        this.f44385o = qVarD1.M0(new b());
    }

    private void bi() {
        this.f44394z.f27580b.setImageAsset("svg/onboarding/background/kh100_background_artwork.svg");
        this.f44394z.f27584f.setAnimation("lottie/device/onboarding_loading.json");
        this.f44394z.f27584f.o(true);
        this.f44394z.f27584f.q();
        this.f44394z.f27581c.setImageAsset("svg/onboarding/devicegraphics/kh100_device_artwork.svg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(String str) {
        if (this.f44378c) {
            return;
        }
        this.f44378c = true;
        io.reactivex.disposables.b bVar = this.f44386p;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f44387q;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        Handler handler = this.f44377b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        QuickSetupInfoBundle quickSetupInfoBundle = this.f44380e;
        KasaSoftApDeviceNoFindActivity.nh(this, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, 103);
        m0.a(KasaSoftApConnectDeviceApActivity.class, KasaSoftApDeviceNoFindActivity.class, str);
    }

    private void di() {
        ix.a.h(this, this.f44380e.getDeviceType(), this.f44380e.getDeviceModel(), "SearchDevicePage");
    }

    private void ei() {
        this.f44387q = q.f1(120L, TimeUnit.SECONDS).o0(bf0.a.a()).M0(new h());
    }

    private void fi() {
        this.f44384k.y0().observe(this, new d());
        this.f44384k.E0().observe(this, new e());
        this.f44384k.t0().observe(this, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi() {
        q0.b(this.f44389s, null, null);
    }

    private void hi() {
        TPWifiConnectReceiver tPWifiConnectReceiver = this.f44381f;
        if (tPWifiConnectReceiver != null) {
            unregisterReceiver(tPWifiConnectReceiver);
            this.f44381f = null;
        }
        TPWifiStateReceiver tPWifiStateReceiver = this.f44382g;
        if (tPWifiStateReceiver != null) {
            unregisterReceiver(tPWifiStateReceiver);
            this.f44382g = null;
        }
    }

    private void initView() {
        this.f44394z.d(this);
        this.f44394z.f27579a.setVisibility(0);
        this.f44376a = this.f44394z.f27582d;
        this.f44394z.f27583e.setText(getString(R.string.connecting_progress_new_title, getString(R.string.smart_hub)));
        bi();
    }

    @Override // android.app.Activity
    public void finish() {
        this.f44378c = true;
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 102) {
            Th();
            s.D(this.f44380e.getDeviceType(), this.f44380e.getDeviceModel(), this.f44388r);
        } else {
            if (i11 != 103) {
                return;
            }
            Yh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        di();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.image_nav_back) {
            di();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f44394z = (ActivityKasaSoftapConnectingProgressBinding) DataBindingUtil.setContentView(this, R.layout.activity_kasa_softap_connecting_progress);
        Hh();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f44384k = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f44380e.getDeviceModel());
        Nh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f44378c = true;
        Handler handler = this.f44377b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f44377b = null;
        }
        hi();
        io.reactivex.disposables.b bVar = this.f44385o;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f44387q;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f44378c = false;
    }
}
