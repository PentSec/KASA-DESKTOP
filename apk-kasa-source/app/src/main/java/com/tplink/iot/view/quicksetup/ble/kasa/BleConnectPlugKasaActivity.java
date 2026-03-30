package com.tplink.iot.view.quicksetup.ble.kasa;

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
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.base.RemodelOnboardingLoadingUIResourceResolver;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.ble.BleNoFindActivity;
import com.tplink.iot.view.quicksetup.common.PlugAPListActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.authentication.model.Location;
import df0.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import oe0.y;
import uo.s;
import x7.i;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BleConnectPlugKasaActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppSVGImageView f55804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSVGImageView f55805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaLottieAnimationView f55806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f55807d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickSetupViewModel f55809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.b f55810g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private QuickSetupInfoBean f55811i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f55812k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f55814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f55815q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f55816r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f55817s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f55818v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55808e = 48;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<WirelessScanInfoBean> f55813o = new ArrayList();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleConnectPlugKasaActivity.this.isDestroyed()) {
                return;
            }
            BleConnectPlugKasaActivity.this.Bh("ble disable");
        }
    }

    class b implements g<DeviceLocationInfo> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                return;
            }
            BleConnectPlugKasaActivity.this.f55816r = deviceLocationInfo.getLatitude();
            BleConnectPlugKasaActivity.this.f55815q = deviceLocationInfo.getLongitude();
        }
    }

    class c implements g<i80.a> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.b() == 0) {
                BleConnectPlugKasaActivity.this.f55811i = new QuickSetupInfoBean(aVar.a(), BleConnectPlugKasaActivity.this.f55818v);
                s.d();
                BleConnectPlugKasaActivity.this.Ah();
                return;
            }
            if (aVar.b() == -1500) {
                BleConnectPlugKasaActivity.this.Bh("ble scan, no find device");
            } else {
                BleConnectPlugKasaActivity.this.Th("ble connect device fail");
            }
        }
    }

    class d implements Observer<n<QuickSetupComponentResult>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                BleConnectPlugKasaActivity.this.Lh("get component fail");
            } else {
                BleConnectPlugKasaActivity.this.Jh(nVar.a());
            }
        }
    }

    class e implements Observer<n<List<WirelessScanInfoBean>>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<List<WirelessScanInfoBean>> nVar) {
            if (nVar != null && nVar.b() == 0) {
                BleConnectPlugKasaActivity.this.Kh(nVar.a());
            } else {
                BleConnectPlugKasaActivity.this.Lh("get wireless list fail");
                BleConnectPlugKasaActivity.this.Gh();
            }
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BleConnectPlugKasaActivity.this.f55814p = true;
            s.i(q.j(BleConnectPlugKasaActivity.this.f55812k).getDeviceType(), BleConnectPlugKasaActivity.this.f55812k, "SearchDevicePage");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah() {
        uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh(String str) {
        Th(str);
    }

    private void Ch() {
        this.f55807d = new Handler();
        ((TextView) findViewById(R.id.text_title)).setText(getString(R.string.quicksetup_looking_for_plug_new));
        ((TextView) findViewById(R.id.text_subtitle)).setText(getString(R.string.wifi_setup_connecting_to_device_text));
        this.f55804a = (AppSVGImageView) findViewById(R.id.image_svg_background);
        this.f55806c = (KasaLottieAnimationView) findViewById(R.id.view_animation);
        this.f55805b = (AppSVGImageView) findViewById(R.id.image_svg_foreground);
        Rh();
        Oh();
        Nh();
    }

    private void Dh() {
        this.f55817s = m00.c.h().g(5000L).G(new b()).L0();
    }

    private void Eh() {
        Location locationG = i.u().i().a().g();
        if (!vm.i.c(locationG)) {
            qb0.a.d("BleConnectPlugKasaActivity", " Use Tapo Location");
            Dh();
            return;
        }
        this.f55815q = Integer.valueOf((int) (locationG.getLongitude().doubleValue() * 10000.0d));
        this.f55816r = Integer.valueOf((int) (locationG.getLatitude().doubleValue() * 10000.0d));
        qb0.a.d("BleConnectPlugKasaActivity", " Use Kasa Location : Longitude = " + this.f55815q + "  Latitude = " + this.f55816r);
    }

    private void Fh() {
        String strVh = vh();
        String str = this.f55812k;
        QuickSetupInfoBean quickSetupInfoBean = this.f55811i;
        s.b(strVh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        String strVh = vh();
        String str = this.f55812k;
        QuickSetupInfoBean quickSetupInfoBean = this.f55811i;
        s.E(strVh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5());
    }

    private void Hh() {
        String strVh = vh();
        String str = this.f55812k;
        QuickSetupInfoBean quickSetupInfoBean = this.f55811i;
        s.F(strVh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5(), false);
    }

    public static void Ih(Context context, String str, long j11) {
        Intent intent = new Intent(context, (Class<?>) BleConnectPlugKasaActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        bundle.putLong("onboarding_start_time", j11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            Lh("parse component fail");
            return;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.f55811i;
        if (quickSetupInfoBean != null) {
            quickSetupInfoBean.setComponentResult(quickSetupComponentResult);
        }
        sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(List<WirelessScanInfoBean> list) {
        if (list == null) {
            Lh("parse wireless list fail");
            return;
        }
        if (!list.isEmpty()) {
            this.f55813o.addAll(list);
        }
        yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh(String str) {
        int i11 = this.f55808e;
        if (i11 == 49 || i11 == 51) {
            if (!y.b(this)) {
                Th(str);
            } else if (!this.f55809f.Q0()) {
                Th(str);
            } else {
                this.f55809f.close();
                Th(str);
            }
        }
    }

    private void Mh() {
        if (!com.tplink.iot.view.quicksetup.base.ble.d.b(this)) {
            this.f55807d.postDelayed(new a(), 5000L);
            return;
        }
        if (m.i()) {
            Eh();
        } else {
            Dh();
        }
        Vh();
    }

    private void Nh() {
        this.f55808e = 49;
        Mh();
    }

    private void Ph() {
        this.f55806c.setAnimation(RemodelOnboardingLoadingUIResourceResolver.a());
        this.f55806c.o(true);
        this.f55806c.q();
    }

    private void Qh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f55812k);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strB = RemodelOnboardingLoadingUIResourceResolver.b(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f55804a.setImageAsset(strB);
    }

    private void Rh() {
        Qh();
        Ph();
        Sh();
    }

    private void Sh() {
        AddDeviceViewType addDeviceViewTypeA = com.tplink.iot.view.quicksetup.base.e.a(this.f55812k);
        Objects.requireNonNull(addDeviceViewTypeA);
        String strC = RemodelOnboardingLoadingUIResourceResolver.c(addDeviceViewTypeA);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        this.f55805b.setImageAsset(strC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th(String str) {
        BleNoFindActivity.nh(this, this.f55812k, 100);
        s.c();
        m0.a(BleConnectPlugKasaActivity.class, BleNoFindActivity.class, str);
    }

    private void Uh() {
        j.q0(this, new f());
    }

    private void Vh() {
        this.f55810g = this.f55809f.m1().M0(new c());
    }

    private void rh() {
        this.f55806c.h();
    }

    private void sh() {
        zh();
    }

    private void th() {
        xh();
    }

    private void uh() {
        this.f55809f.w0();
    }

    private String vh() {
        String deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        QuickSetupInfoBean quickSetupInfoBean = this.f55811i;
        return (quickSetupInfoBean == null || quickSetupInfoBean.getComponentResult() == null || this.f55811i.getComponentResult().getExtraInfo() == null) ? deviceType : this.f55811i.getComponentResult().getExtraInfo().getDeviceType();
    }

    private void wh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55812k = extras.getString("device_model");
        this.f55818v = extras.getLong("onboarding_start_time", 0L);
    }

    private void xh() {
        this.f55809f.N0();
    }

    private void yh() {
        Integer num;
        if (this.f55811i != null && (num = this.f55816r) != null && this.f55815q != null) {
            int iIntValue = num.intValue();
            int iIntValue2 = this.f55815q.intValue();
            this.f55811i.setLatitude(Integer.valueOf(iIntValue));
            this.f55811i.setLongitude(Integer.valueOf(iIntValue2));
        }
        Intent intent = new Intent(this, (Class<?>) PlugAPListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", this.f55811i);
        if (!this.f55813o.isEmpty()) {
            bundle.putSerializable("ap_ssid_list", (Serializable) this.f55813o);
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 102);
        Hh();
    }

    private void zh() {
        int i11 = this.f55808e;
        if (i11 != 49) {
            if (i11 != 51) {
                return;
            }
            xh();
        } else {
            this.f55808e = 50;
            th();
            Fh();
        }
    }

    public void Oh() {
        this.f55809f.v0().observe(this, new d());
        this.f55809f.K0().observe(this, new e());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 100) {
            Mh();
        } else {
            if (i11 != 102) {
                return;
            }
            this.f55813o.clear();
            xh();
        }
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
        wh();
        this.f55809f = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        Ch();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        QuickSetupViewModel quickSetupViewModel;
        super.onDestroy();
        Handler handler = this.f55807d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        io.reactivex.disposables.b bVar = this.f55817s;
        if (bVar != null) {
            bVar.dispose();
            this.f55817s = null;
        }
        if (this.f55814p && (quickSetupViewModel = this.f55809f) != null) {
            j.j(quickSetupViewModel.G0(this.f55811i));
        }
        rh();
        io.reactivex.disposables.b bVar2 = this.f55810g;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }
}
