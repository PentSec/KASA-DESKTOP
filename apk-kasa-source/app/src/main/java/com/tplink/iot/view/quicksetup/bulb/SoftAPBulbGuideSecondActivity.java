package com.tplink.iot.view.quicksetup.bulb;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.widget.OrderTextView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import df0.g;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import uo.s;
import wc0.i;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbGuideSecondActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f55903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f55904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRefreshableButton2 f55905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f55906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f55908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f55909g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ValueAnimator f55910i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ValueAnimator f55911k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Integer f55914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f55915r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f55918w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f55919x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TPMaterialDialogV2 f55920y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TPWifiScanReceiver f55921z;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f55912o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f55913p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private io.reactivex.disposables.b f55916s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private io.reactivex.disposables.b f55917v = null;

    class c implements g<DeviceLocationInfo> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                return;
            }
            SoftAPBulbGuideSecondActivity.this.f55915r = deviceLocationInfo.getLatitude();
            SoftAPBulbGuideSecondActivity.this.f55914q = deviceLocationInfo.getLongitude();
        }
    }

    class d implements g<Long> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if ((l11.longValue() > 5 || SoftAPBulbGuideSecondActivity.this.f55914q == null || SoftAPBulbGuideSecondActivity.this.f55915r == null || !SoftAPBulbGuideSecondActivity.this.Dh()) && ((l11.longValue() <= 5 || !SoftAPBulbGuideSecondActivity.this.Dh()) && l11.longValue() != 15)) {
                return;
            }
            qb0.a.e("handleCheckWifiScanResult aLong=" + l11);
            SoftAPBulbGuideSecondActivity.this.vh();
            if (SoftAPBulbGuideSecondActivity.this.f55916s != null) {
                SoftAPBulbGuideSecondActivity.this.f55916s.dispose();
            }
            if (SoftAPBulbGuideSecondActivity.this.f55917v != null) {
                SoftAPBulbGuideSecondActivity.this.f55917v.dispose();
            }
        }
    }

    private void Ah() {
        Fh();
        this.f55905c.g();
        this.f55906d.setEnabled(false);
        this.f55906d.setAlpha(0.5f);
        i.k().s();
        Ch();
    }

    private void Bh() {
        WifiLocationAllowActivity.ph(this, new QuickSetupInfoBundle(this.f55914q, this.f55915r, this.f55918w, this.f55919x));
    }

    private void Ch() {
        this.f55917v = q.f0(1L, 15L, 1L, 1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a()).M0(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Dh() {
        TPWifiScanReceiver tPWifiScanReceiver;
        return (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this) || (tPWifiScanReceiver = this.f55921z) == null || tPWifiScanReceiver.a() == null || this.f55921z.a().isEmpty() || j.D(this.f55921z.a(), this.f55918w).isEmpty()) ? false : true;
    }

    private void Eh() {
        this.f55912o = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        this.f55910i = duration;
        duration.addListener(new a());
        this.f55910i.setRepeatCount(-1);
        this.f55910i.setRepeatMode(1);
        this.f55910i.start();
    }

    private void Fh() {
        this.f55916s = m00.c.h().g(5000L).G(new c()).L0();
    }

    private void Gh() {
        this.f55913p = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        this.f55911k = duration;
        duration.addListener(new b());
        this.f55911k.setRepeatCount(-1);
        this.f55911k.setRepeatMode(1);
        this.f55911k.start();
    }

    private void Hh() {
        if (this.f55921z == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.f55921z = tPWifiScanReceiver;
            k10.a.a(this, tPWifiScanReceiver, TPWifiScanReceiver.b());
        }
    }

    private boolean Ih() {
        return r10.d.H0().c("has_refused_location_permission", false);
    }

    public static void Jh(Context context, String str, long j11) {
        Intent intent = new Intent(context, (Class<?>) SoftAPBulbGuideSecondActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        bundle.putLong("onboarding_start_time", j11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void Kh() {
        this.f55904b.setVisibility(0);
        this.f55903a.setVisibility(8);
        this.f55907e = true;
    }

    private void Lh() {
        this.f55904b.setVisibility(8);
        this.f55903a.setVisibility(0);
        this.f55907e = false;
    }

    private void Mh() {
        if (this.f55920y == null) {
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.j(getString(R.string.quicksetup_save_mode_off));
            builder.o(R.string.common_ok, R.color.common_iot_main_blue, null);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            this.f55920y = builder.create();
        }
        this.f55920y.show();
    }

    private void th() {
        ValueAnimator valueAnimator = this.f55910i;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55910i.cancel();
            this.f55910i = null;
        }
    }

    private void uh() {
        ValueAnimator valueAnimator = this.f55911k;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55911k.cancel();
            this.f55911k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("checkWifiScanResult is not AllWiFiPrepared");
            yh();
            return;
        }
        String strR = j.r();
        if (j.S(strR)) {
            qb0.a.e("checkWifiScanResult CurrentSSid isBulbSSID");
            zh(strR);
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.f55921z;
        if (tPWifiScanReceiver == null) {
            qb0.a.e("checkWifiScanResult tpWifiScanReceiver = null");
            yh();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver.a();
        if (listA == null || listA.isEmpty()) {
            qb0.a.e("checkWifiScanResult scanResultList == null || scanResultList.isEmpty()");
            yh();
            return;
        }
        List<ScanResult> listD = j.D(listA, this.f55918w);
        if (listD == null || listD.isEmpty()) {
            qb0.a.e("checkWifiScanResult split == null || split.isEmpty()");
            yh();
        } else if (listD.size() == 1) {
            qb0.a.e("checkWifiScanResult splitScanResultList.size() == 1");
            zh(listD.get(0).SSID);
        } else {
            qb0.a.e("checkWifiScanResult gotoBulbSSIDList");
            xh(listD);
        }
    }

    private void wh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55918w = extras.getString("device_model");
        this.f55919x = extras.getLong("onboarding_start_time");
    }

    private void xh(List<ScanResult> list) {
        Intent intent = new Intent(this, (Class<?>) SoftAPBulbSSIDListActivity.class);
        if (list != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bulb_ssid_list", (Serializable) list);
            bundle.putSerializable("quick_setup_bundle", new QuickSetupInfoBundle(this.f55914q, this.f55915r, this.f55918w, this.f55919x));
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    private void yh() {
        SoftAPBulbSSIDEmptyActivity.mh(this, new QuickSetupInfoBundle(this.f55914q, this.f55915r, this.f55918w, this.f55919x));
    }

    private void zh(String str) {
        SoftAPConnectBulbActivity.oi(this, str, new QuickSetupInfoBundle(this.f55914q, this.f55915r, this.f55918w, this.f55919x));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f55907e) {
            super.onBackPressed();
        } else {
            Kh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.img_back) {
            onBackPressed();
            return;
        }
        if (id2 != R.id.quicksetup_introduce_commmon_refresh_next) {
            if (id2 != R.id.tv_bottom_tip) {
                return;
            }
            Lh();
            return;
        }
        s.J(this.f55918w);
        this.f55905c.h();
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("isAllWiFiPrepared startScan");
            Ah();
        } else if (Ih()) {
            qb0.a.e("HasDenyLocationPermission gotoBulbSSIDListEmpty");
            yh();
        } else {
            qb0.a.e("gotoWifiLocationAllowActivity");
            Bh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_softap_bulb_guide_second);
        wh();
        this.f55904b = findViewById(R.id.layout_guide_second);
        this.f55903a = findViewById(R.id.layout_reset_bulb_tips);
        this.f55905c = (TPRefreshableButton2) findViewById(R.id.quicksetup_introduce_commmon_refresh_next);
        ((OrderTextView) findViewById(R.id.tv_order_bulb_reset_tips2)).setContent(getString(R.string.qs_bulb_pair_failed_tips2_v2, 4));
        ImageView imageView = (ImageView) findViewById(R.id.iv_bulb_blink);
        this.f55908f = imageView;
        imageView.setImageResource(com.tplink.iot.view.quicksetup.base.a.d(this.f55918w));
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_bulb_reset);
        this.f55909g = imageView2;
        imageView2.setImageResource(com.tplink.iot.view.quicksetup.base.a.b(this.f55918w));
        this.f55905c.setOnClickListener(this);
        findViewById(R.id.img_back).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tv_bottom_tip);
        this.f55906d = textView;
        textView.setOnClickListener(this);
        w0.o(this.f55906d, getString(R.string.qs_bulb_introduce_help_error_tips), ContextCompat.getColor(this, R.color.common_iot_purple), null);
        Hh();
        Kh();
        Eh();
        Gh();
        if (j.a0(this)) {
            Mh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        th();
        uh();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55920y;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55920y = null;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.f55921z;
        if (tPWifiScanReceiver != null) {
            unregisterReceiver(tPWifiScanReceiver);
        }
        io.reactivex.disposables.b bVar = this.f55916s;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f55917v;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        this.f55905c.h();
        this.f55906d.setEnabled(true);
        this.f55906d.setAlpha(1.0f);
        io.reactivex.disposables.b bVar = this.f55916s;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f55917v;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onStop();
    }

    class a implements Animator.AnimatorListener {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SoftAPBulbGuideSecondActivity.this.f55912o = !r2.f55912o;
            SoftAPBulbGuideSecondActivity.this.f55908f.setImageResource(SoftAPBulbGuideSecondActivity.this.f55912o ? com.tplink.iot.view.quicksetup.base.a.e(SoftAPBulbGuideSecondActivity.this.f55918w) : com.tplink.iot.view.quicksetup.base.a.d(SoftAPBulbGuideSecondActivity.this.f55918w));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SoftAPBulbGuideSecondActivity.this.f55913p = !r2.f55913p;
            SoftAPBulbGuideSecondActivity.this.f55909g.setImageResource(SoftAPBulbGuideSecondActivity.this.f55913p ? com.tplink.iot.view.quicksetup.base.a.b(SoftAPBulbGuideSecondActivity.this.f55918w) : com.tplink.iot.view.quicksetup.base.a.a(SoftAPBulbGuideSecondActivity.this.f55918w));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
