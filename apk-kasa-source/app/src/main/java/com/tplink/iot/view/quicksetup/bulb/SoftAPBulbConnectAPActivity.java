package com.tplink.iot.view.quicksetup.bulb;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.quicksetup.BulbInheritAfterSetQsInfoActivity;
import com.tplink.iot.view.quicksetup.bulb.quicksetup.BulbNickNameInputActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.discovery.MatterPairingFailedActivity;
import com.tplink.iot.view.quicksetup.plug.powerstrip.PowerStripQuickSetupActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.iot.widget.plug.InfiniteTransitionDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpcontrols.TPRippleBackground;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupInfoResult;
import com.tplinkra.iot.devices.DeviceRegistry;
import df0.g;
import g80.y;
import java.util.concurrent.TimeUnit;
import uo.s;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbConnectAPActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f55880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f55881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPRippleBackground f55882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f55883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f55884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InfiniteTransitionDrawable f55885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private QuickSetupInfoBundle f55886g = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WirelessInfoParams f55887i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BulbQuickSetupViewModel f55888k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f55889o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55890p;

    class a implements Observer<n<QuickSetupInfoResult>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupInfoResult> nVar) {
            if (nVar != null) {
                m0.b("prepare to find device");
                if (SoftAPBulbConnectAPActivity.this.f55886g.inNeedDisplayInherit() && SoftAPBulbConnectAPActivity.this.f55886g.isSelectFollowInherit()) {
                    SoftAPBulbConnectAPActivity.this.f55886g.setInheritAndSuccess(true);
                }
                if (SoftAPBulbConnectAPActivity.this.f55886g.isFromQuickDiscovery()) {
                    SoftAPBulbConnectAPActivity.this.ph();
                } else {
                    SoftAPBulbConnectAPActivity.this.oh();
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
                SoftAPBulbConnectAPActivity.this.Hh("find device fail");
            } else {
                SoftAPBulbConnectAPActivity.this.sh(num);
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
                SoftAPBulbConnectAPActivity.this.Hh("find device fail");
            } else if (nVar.a().booleanValue()) {
                SoftAPBulbConnectAPActivity.this.xh();
            } else {
                qb0.a.p("fail to get child device list");
                SoftAPBulbConnectAPActivity.this.Ah();
            }
        }
    }

    class d implements g<Boolean> {
        d() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            y.a(AppContext.f64084c);
        }
    }

    class e implements g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            SoftAPBulbConnectAPActivity.this.th();
        }
    }

    class f implements g<Boolean> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            SoftAPBulbConnectAPActivity.this.th();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah() {
        new TPMaterialDialogV2.Builder(this).j("Get power strip child device list failed.").o(R.string.common_ok, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: hx.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f77635a.Ch(view);
            }
        }).show();
    }

    private void Bh() {
        this.f55880a = (ImageView) findViewById(R.id.qs_m5);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(View view) {
        Hh("find device fail");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh(ValueAnimator valueAnimator) {
        this.f55881b.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void Eh(Context context, QuickSetupInfoBundle quickSetupInfoBundle, WirelessInfoParams wirelessInfoParams) {
        Intent intent = new Intent(context, (Class<?>) SoftAPBulbConnectAPActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (wirelessInfoParams != null) {
            bundle.putSerializable("ap_ssid", wirelessInfoParams);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void Gh() {
        if ("H100".equals(this.f55886g.getDeviceModel()) || DeviceRegistry.Hub.KH100.equals(this.f55886g.getDeviceModel())) {
            rh();
            ImageView imageView = this.f55881b;
            if (imageView != null) {
                imageView.setVisibility(0);
                this.f55881b.setAlpha(1.0f);
                this.f55881b.setImageResource(R.mipmap.h100_animate_led_blue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(String str) {
        String deviceModel;
        String deviceType;
        QuickSetupInfoBundle quickSetupInfoBundle = this.f55886g;
        if (quickSetupInfoBundle != null) {
            deviceModel = quickSetupInfoBundle.getDeviceModel();
            deviceType = this.f55886g.getDeviceType();
        } else {
            deviceModel = null;
            deviceType = null;
        }
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f55886g;
        if (quickSetupInfoBundle2 == null || !quickSetupInfoBundle2.isFromQuickDiscovery()) {
            BulbPairingFailedActivity.mh(this, this.f55887i, deviceType, deviceModel, 101);
            m0.a(SoftAPBulbConnectAPActivity.class, BulbPairingFailedActivity.class, str);
        } else {
            MatterPairingFailedActivity.ih(this, deviceModel, 101);
            m0.a(SoftAPBulbConnectAPActivity.class, MatterPairingFailedActivity.class, str);
        }
        s.a0(this.f55886g.getDeviceType(), this.f55886g.getDeviceModel(), this.f55886g.getDeviceIdMD5(), (int) ((System.currentTimeMillis() - this.f55890p) / 1000));
    }

    private void Ih() {
        ix.a.h(this, this.f55886g.getDeviceType(), this.f55886g.getDeviceModel(), "ConnectingWiFiPage");
    }

    private void Jh() {
        int[] iArrQ = ix.b.q(this.f55886g.getDeviceType(), this.f55886g.getDeviceModel());
        if (iArrQ == null || iArrQ.length == 0) {
            this.f55881b.setVisibility(8);
            return;
        }
        if (iArrQ.length == 1) {
            this.f55881b.setVisibility(0);
            this.f55881b.setImageResource(iArrQ[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
            this.f55884e = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hx.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f77636a.Dh(valueAnimator);
                }
            });
            this.f55884e.setRepeatCount(-1);
            this.f55884e.setRepeatMode(2);
            this.f55884e.start();
            return;
        }
        this.f55881b.setVisibility(0);
        Drawable[] drawableArr = new Drawable[iArrQ.length];
        for (int i11 = 0; i11 < iArrQ.length; i11++) {
            drawableArr[i11] = getResources().getDrawable(iArrQ[i11]);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(drawableArr);
        this.f55881b.setImageDrawable(transitionDrawable);
        InfiniteTransitionDrawable infiniteTransitionDrawable = new InfiniteTransitionDrawable(transitionDrawable, 1000L);
        this.f55885f = infiniteTransitionDrawable;
        infiniteTransitionDrawable.e();
    }

    private void Kh() {
        QuickSetupInfoBundle quickSetupInfoBundle = this.f55886g;
        if (quickSetupInfoBundle != null && quickSetupInfoBundle.isFromTSS()) {
            uh(10);
            return;
        }
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f55888k;
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f55886g;
        bulbQuickSetupViewModel.j1(quickSetupInfoBundle2, bulbQuickSetupViewModel.Z(this, this.f55887i, quickSetupInfoBundle2));
    }

    private void Lh() {
        this.f55888k.B0().observe(this, new a());
        this.f55888k.r0().observe(this, new b());
        this.f55888k.w0().observe(this, new c());
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        this.f55881b = (ImageView) findViewById(R.id.qs_m5_led);
        this.f55883d = (TextView) findViewById(R.id.qs_tv_status);
        if (this.f55886g.isFromQuickDiscovery()) {
            this.f55883d.setText(R.string.qs_pairing_device);
        } else {
            this.f55883d.setText(getString(R.string.quicksetup_plug_connect_ap));
        }
        TPRippleBackground tPRippleBackground = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg);
        this.f55882c = tPRippleBackground;
        tPRippleBackground.e();
        this.f55880a.setImageResource(ix.b.k(this.f55886g.getDeviceType(), this.f55886g.getDeviceModel()));
        QuickSetupInfoBundle quickSetupInfoBundle = this.f55886g;
        if (quickSetupInfoBundle == null || !quickSetupInfoBundle.isFromQuickDiscovery()) {
            Jh();
        }
        Lh();
        this.f55890p = System.currentTimeMillis();
        Kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        q.h0(Boolean.TRUE).q(5L, TimeUnit.SECONDS).o0(bf0.a.a()).G(new d()).L0();
        uh(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        q.h0(Boolean.TRUE).o0(bf0.a.a()).G(new f()).L0();
    }

    private void qh() {
        TPRippleBackground tPRippleBackground = this.f55882c;
        if (tPRippleBackground != null) {
            tPRippleBackground.f();
        }
        rh();
    }

    private void rh() {
        ValueAnimator valueAnimator = this.f55884e;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55884e.cancel();
            this.f55884e = null;
        }
        InfiniteTransitionDrawable infiniteTransitionDrawable = this.f55885f;
        if (infiniteTransitionDrawable != null) {
            infiniteTransitionDrawable.c();
            this.f55885f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(Integer num) {
        zh(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        this.f55883d.setText(R.string.qs_pairing_device);
        Gh();
        this.f55888k.j0(this.f55886g.getDeviceIdMD5(), this.f55889o, this.f55886g.isFromTSS());
        s.X(this.f55886g);
    }

    private void uh(int i11) {
        q.h0(Boolean.TRUE).q(i11, TimeUnit.SECONDS).o0(bf0.a.a()).G(new e()).L0();
    }

    private void vh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55886g = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
        this.f55887i = (WirelessInfoParams) extras.getSerializable("ap_ssid");
    }

    private void wh() {
        BulbNickNameInputActivity.lh(this, this.f55886g);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        this.f55888k.X();
        PowerStripQuickSetupActivity.lh(this, this.f55886g);
        finish();
    }

    private void yh() {
        if (z.n(this.f55886g.getDeviceModel())) {
            this.f55888k.v0();
        } else {
            wh();
        }
    }

    private void zh(Integer num) {
        if (this.f55886g == null) {
            return;
        }
        qb0.a.q("QuickDiscovery", "handleFindDevice");
        Fh();
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f55890p) / 1000);
        int iIntValue = num.intValue();
        if (iIntValue == 1 || iIntValue == 2) {
            s.Z(this.f55886g.getDeviceType(), this.f55886g.getDeviceModel(), this.f55886g.getDeviceIdMD5(), iCurrentTimeMillis);
        } else if (iIntValue == 3) {
            s.K(this.f55886g.getDeviceType(), this.f55886g.getDeviceModel(), this.f55886g.getDeviceIdMD5(), iCurrentTimeMillis);
        }
        if (this.f55889o) {
            if (this.f55886g.isSetInheritAndSuccess()) {
                ix.a.c(this, this.f55886g);
                return;
            } else {
                yh();
                return;
            }
        }
        boolean z11 = num.intValue() == 1;
        this.f55886g.setNeedDisplayInherit(z11);
        if (z11) {
            BulbInheritAfterSetQsInfoActivity.lh(this, this.f55886g);
        } else {
            yh();
        }
    }

    public void Fh() {
        qb0.a.q("QuickDiscovery", "onObdSuccess");
        this.f55888k.a1(this.f55886g.getDeviceIdMD5());
        if (this.f55886g.isFromTSS()) {
            this.f55888k.Z0(this.f55886g.getDeviceIdMD5());
        }
        if (!z.n(this.f55886g.getDeviceModel())) {
            this.f55888k.Y();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 101 && i12 == -1) {
            th();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Ih();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_close) {
            return;
        }
        Ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_bulb_connect_ap);
        j.l0(this, R.color.common_colorAccent);
        vh();
        this.f55889o = ix.a.e(this.f55886g);
        QuickSetupInfoBundle quickSetupInfoBundle = this.f55886g;
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, (quickSetupInfoBundle == null || quickSetupInfoBundle.getDeviceIdMD5() == null) ? "" : this.f55886g.getDeviceIdMD5())).get(BulbQuickSetupViewModel.class);
        this.f55888k = bulbQuickSetupViewModel;
        QuickSetupInfoBundle quickSetupInfoBundle2 = this.f55886g;
        if (quickSetupInfoBundle2 != null) {
            bulbQuickSetupViewModel.i1(quickSetupInfoBundle2.getDeviceModel());
        }
        Bh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        r rVar = this.mHandler;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
        }
        BulbQuickSetupViewModel bulbQuickSetupViewModel = this.f55888k;
        if (bulbQuickSetupViewModel != null) {
            bulbQuickSetupViewModel.a0();
        }
        qh();
        super.onDestroy();
    }
}
