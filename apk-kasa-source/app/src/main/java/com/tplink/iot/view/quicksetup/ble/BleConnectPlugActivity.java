package com.tplink.iot.view.quicksetup.ble;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.common.PlugAPListActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtpcontrols.TPHookView;
import com.tplink.libtpcontrols.TPRippleBackground;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import oe0.y;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BleConnectPlugActivity extends BaseActivity implements View.OnClickListener {
    private QuickSetupViewModel B;
    private io.reactivex.disposables.b H;
    private QuickSetupInfoBean I;
    private String L;
    private boolean P;
    private Integer Q;
    private Integer W;
    private io.reactivex.disposables.b X;
    private long Y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f55616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f55617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f55618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f55619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f55620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f55621i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f55622k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPRippleBackground f55623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPRippleBackground f55624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f55625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f55626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f55627s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f55628v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f55629w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Bitmap f55630x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f55631y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f55632z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55614a = 0;
    private int A = 48;
    private List<WirelessScanInfoBean> M = new ArrayList();

    class a implements Observer<n<List<WirelessScanInfoBean>>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<List<WirelessScanInfoBean>> nVar) {
            if (nVar != null && nVar.b() == 0) {
                BleConnectPlugActivity.this.ji(nVar.a());
            } else {
                BleConnectPlugActivity.this.mi("get wireless list fail");
                BleConnectPlugActivity.this.fi();
            }
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            BleConnectPlugActivity.this.P = true;
            s.i(q.j(BleConnectPlugActivity.this.L).getDeviceType(), BleConnectPlugActivity.this.L, "SearchDevicePage");
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f55635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f55636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f55637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f55638d;

        c(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f55635a = rectF;
            this.f55636b = i11;
            this.f55637c = canvas;
            this.f55638d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f55635a;
            int i11 = this.f55636b;
            int i12 = BleConnectPlugActivity.this.f55614a;
            int i13 = this.f55636b;
            rectF.top = ((i11 - (i11 / 12)) - ((i12 * i13) / 8)) - 3;
            this.f55635a.bottom = (i13 - ((BleConnectPlugActivity.this.f55614a * this.f55636b) / 8)) - 3;
            this.f55637c.drawRoundRect(this.f55635a, 8.0f, 8.0f, this.f55638d);
            BleConnectPlugActivity.this.f55618e.setImageBitmap(BleConnectPlugActivity.this.f55630x);
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f55641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPHookView f55642b;

        e(ImageView imageView, TPHookView tPHookView) {
            this.f55641a = imageView;
            this.f55642b = tPHookView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (this.f55641a == null || this.f55642b == null) {
                return;
            }
            if (fFloatValue < 60.0f) {
                BleConnectPlugActivity.this.f55623o.setTranslationY((fFloatValue / 60.0f) * (BleConnectPlugActivity.this.f55618e.getHeight() + BleConnectPlugActivity.this.f55616c.getHeight()));
            }
            if (fFloatValue > 45.0f && fFloatValue <= 100.0f) {
                BleConnectPlugActivity.this.f55620g.setVisibility(4);
                BleConnectPlugActivity.this.f55619f.setVisibility(4);
                this.f55641a.setVisibility(0);
            }
            if (fFloatValue > 40.0f && fFloatValue <= 100.0f) {
                this.f55641a.setTranslationY(((40.0f - fFloatValue) / 100.0f) * BleConnectPlugActivity.this.f55618e.getHeight());
                float f11 = ((fFloatValue - 40.0f) / 100.0f) + 1.0f;
                this.f55641a.setScaleX(f11);
                this.f55641a.setScaleY(f11);
            }
            if (fFloatValue >= 100.0f && fFloatValue <= 200.0f) {
                float f12 = (fFloatValue - 100.0f) / 100.0f;
                this.f55642b.setScaleX(f12);
                this.f55642b.setScaleY(f12);
                this.f55642b.setVisibility(0);
            }
            if (fFloatValue >= 200.0f && fFloatValue <= 300.0f && !BleConnectPlugActivity.this.f55615b) {
                this.f55642b.h();
                BleConnectPlugActivity.this.f55615b = true;
            }
            if (fFloatValue > 300.0f) {
                float f13 = 400.0f - fFloatValue;
                float f14 = f13 / 110.0f;
                this.f55642b.setScaleX(f14);
                this.f55642b.setScaleY(f14);
                BleConnectPlugActivity.this.f55625q.setAlpha((f13 * 1.0f) / 100.0f);
                float f15 = (((fFloatValue - 300.0f) * 8.0f) / 100.0f) + 1.6f;
                this.f55641a.setScaleX(f15);
                this.f55641a.setScaleY(f15);
            }
            if (fFloatValue >= 400.0f) {
                this.f55642b.setVisibility(4);
                this.f55641a.setVisibility(4);
                BleConnectPlugActivity.this.f55627s.cancel();
                BleConnectPlugActivity.this.f55615b = false;
                BleConnectPlugActivity.this.f55623o.e();
                BleConnectPlugActivity.this.A = 51;
                BleConnectPlugActivity.this.f55625q.setAlpha(1.0f);
                BleConnectPlugActivity.this.f55625q.setText(BleConnectPlugActivity.this.getString(R.string.quicksetup_scan_ap));
                BleConnectPlugActivity.this.Th();
            }
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BleConnectPlugActivity.this.f55621i.setTranslationY(((fFloatValue / 200.0f) * BleConnectPlugActivity.this.f55618e.getHeight()) + 8.0f);
            BleConnectPlugActivity.this.f55622k.setTranslationY((((-fFloatValue) / 200.0f) * BleConnectPlugActivity.this.f55618e.getHeight()) - 8.0f);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleConnectPlugActivity.this.isDestroyed()) {
                return;
            }
            BleConnectPlugActivity.this.Yh("ble disable");
        }
    }

    class h implements df0.g<DeviceLocationInfo> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                return;
            }
            BleConnectPlugActivity.this.W = deviceLocationInfo.getLatitude();
            BleConnectPlugActivity.this.Q = deviceLocationInfo.getLongitude();
        }
    }

    class i implements df0.g<i80.a> {
        i() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.b() == 0) {
                BleConnectPlugActivity.this.I = new QuickSetupInfoBean(aVar.a(), BleConnectPlugActivity.this.Y);
                s.d();
                BleConnectPlugActivity.this.Xh();
                return;
            }
            if (aVar.b() == -1500) {
                BleConnectPlugActivity.this.Yh("ble scan, no find device");
            } else {
                BleConnectPlugActivity.this.qi("ble connect device fail");
            }
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BleConnectPlugActivity.this.isDestroyed()) {
                return;
            }
            BleConnectPlugActivity.this.Qh();
        }
    }

    class k implements Observer<n<QuickSetupComponentResult>> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar == null || nVar.b() != 0) {
                BleConnectPlugActivity.this.mi("get component fail");
            } else {
                BleConnectPlugActivity.this.ii(nVar.a());
            }
        }
    }

    private void Lh() {
        ValueAnimator valueAnimator = this.f55626r;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55626r.cancel();
            this.f55626r = null;
        }
        ValueAnimator valueAnimator2 = this.f55627s;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f55627s.cancel();
            this.f55627s = null;
        }
        ValueAnimator valueAnimator3 = this.f55628v;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f55628v.cancel();
            this.f55628v = null;
        }
        TPRippleBackground tPRippleBackground = this.f55624p;
        if (tPRippleBackground != null) {
            tPRippleBackground.f();
        }
        TPRippleBackground tPRippleBackground2 = this.f55623o;
        if (tPRippleBackground2 != null) {
            tPRippleBackground2.f();
        }
    }

    private void Mh() {
        ValueAnimator valueAnimator = this.f55629w;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55629w.cancel();
            this.f55629w = null;
        }
        ImageView imageView = this.f55617d;
        if (imageView == null || !(imageView.getDrawable() instanceof AnimationDrawable)) {
            return;
        }
        ((AnimationDrawable) this.f55617d.getDrawable()).stop();
    }

    private void Nh() {
        Wh();
    }

    private void Oh() {
        ImageView imageView = (ImageView) findViewById(R.id.qs_phone_move);
        TPHookView tPHookView = (TPHookView) findViewById(R.id.hook_view_phone);
        this.f55616c.setVisibility(4);
        this.f55616c.setVisibility(0);
        this.f55618e.setVisibility(4);
        this.f55623o.setTranslationY(0.0f);
        ValueAnimator valueAnimator = this.f55628v;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f55623o.f();
        this.f55624p.f();
        this.f55621i.setVisibility(4);
        this.f55622k.setVisibility(4);
        this.f55615b = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 400.0f).setDuration(4000L);
        this.f55627s = duration;
        duration.setStartDelay(200L);
        this.f55627s.addUpdateListener(new e(imageView, tPHookView));
        this.f55627s.start();
    }

    private boolean Ph() {
        if (this.A != 49 || this.f55632z) {
            return false;
        }
        this.f55632z = true;
        bi();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh() {
        Mh();
        ti();
        this.B.w0();
    }

    private String Rh() {
        String deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        QuickSetupInfoBean quickSetupInfoBean = this.I;
        return (quickSetupInfoBean == null || quickSetupInfoBean.getComponentResult() == null || this.I.getComponentResult().getExtraInfo() == null) ? deviceType : this.I.getComponentResult().getExtraInfo().getDeviceType();
    }

    private void Sh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.L = extras.getString("device_model");
        this.Y = extras.getLong("onboarding_start_time", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th() {
        this.B.N0();
    }

    private int Uh() {
        return ix.b.k(null, this.L);
    }

    private void Vh() {
        Integer num;
        if (this.I != null && (num = this.W) != null && this.Q != null) {
            int iIntValue = num.intValue();
            int iIntValue2 = this.Q.intValue();
            this.I.setLatitude(Integer.valueOf(iIntValue));
            this.I.setLongitude(Integer.valueOf(iIntValue2));
        }
        Intent intent = new Intent(this, (Class<?>) PlugAPListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("device_info_bean", this.I);
        if (!this.M.isEmpty()) {
            bundle.putSerializable("ap_ssid_list", (Serializable) this.M);
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 102);
        gi();
    }

    private void Wh() {
        int i11 = this.A;
        if (i11 != 49) {
            if (i11 != 51) {
                return;
            }
            this.f55625q.setText(getString(R.string.quicksetup_scan_ap));
            Th();
            return;
        }
        this.A = 50;
        this.f55625q.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
        Oh();
        ei();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xh() {
        if (Ph()) {
            this.f55631y.postDelayed(new j(), 2000L);
        } else {
            Qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yh(String str) {
        qi(str);
    }

    private void Zh() {
        this.f55631y = new Handler();
        this.f55618e = (ImageView) findViewById(R.id.arrow_line);
        this.f55616c = (ImageView) findViewById(R.id.qs_m5_move);
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        this.f55619f = (ImageView) findViewById(R.id.qs_phone);
        this.f55620g = (ImageView) findViewById(R.id.qs_phone_bluetooth);
        this.f55621i = (ImageView) findViewById(R.id.image_arrow_down);
        this.f55622k = (ImageView) findViewById(R.id.image_arrow_up);
        this.f55625q = (TextView) findViewById(R.id.qs_tv_status);
        this.f55617d = (ImageView) findViewById(R.id.qs_m5_led);
        this.f55624p = (TPRippleBackground) findViewById(R.id.qs_mobile_ripple_bg);
        this.f55623o = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg_move);
        ki();
        pi();
        oi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai() {
        this.f55622k.setTranslationY(0.0f);
        this.f55621i.setTranslationY(0.0f);
        this.f55622k.setVisibility(0);
        this.f55621i.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f55628v = duration;
        duration.setStartDelay(200L);
        this.f55628v.addUpdateListener(new f());
        this.f55628v.setRepeatMode(1);
        this.f55628v.setRepeatCount(-1);
        this.f55628v.start();
    }

    private void bi() {
        ImageView imageView = this.f55618e;
        if (imageView != null) {
            int height = imageView.getHeight();
            this.f55618e.setImageResource(R.color.transparent);
            this.f55618e.setVisibility(0);
            this.f55630x = Bitmap.createBitmap(this.f55618e.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f55630x);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(this, R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = this.f55618e.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f55626r = duration;
            duration.setStartDelay(200L);
            this.f55626r.addUpdateListener(new c(rectF, height, canvas, paint));
            this.f55626r.addListener(new d());
            this.f55626r.setRepeatMode(1);
            this.f55626r.setRepeatCount(8);
            this.f55626r.start();
        }
    }

    private void ci() {
        this.X = m00.c.h().g(5000L).G(new h()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void di(ValueAnimator valueAnimator) {
        this.f55617d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void ei() {
        String strRh = Rh();
        String str = this.L;
        QuickSetupInfoBean quickSetupInfoBean = this.I;
        s.b(strRh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi() {
        String strRh = Rh();
        String str = this.L;
        QuickSetupInfoBean quickSetupInfoBean = this.I;
        s.E(strRh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5());
    }

    private void gi() {
        String strRh = Rh();
        String str = this.L;
        QuickSetupInfoBean quickSetupInfoBean = this.I;
        s.F(strRh, str, quickSetupInfoBean == null ? "" : quickSetupInfoBean.getDeviceIdMD5(), false);
    }

    static /* synthetic */ int hh(BleConnectPlugActivity bleConnectPlugActivity) {
        int i11 = bleConnectPlugActivity.f55614a;
        bleConnectPlugActivity.f55614a = i11 + 1;
        return i11;
    }

    public static void hi(Context context, String str, long j11) {
        Intent intent = new Intent(context, (Class<?>) BleConnectPlugActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        bundle.putLong("onboarding_start_time", j11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ii(QuickSetupComponentResult quickSetupComponentResult) {
        if (com.tplink.iot.view.quicksetup.base.j.B(quickSetupComponentResult) <= 0) {
            mi("parse component fail");
            return;
        }
        QuickSetupInfoBean quickSetupInfoBean = this.I;
        if (quickSetupInfoBean != null) {
            quickSetupInfoBean.setComponentResult(quickSetupComponentResult);
        }
        Nh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ji(List<WirelessScanInfoBean> list) {
        if (list == null) {
            mi("parse wireless list fail");
            return;
        }
        if (!list.isEmpty()) {
            this.M.addAll(list);
        }
        Vh();
    }

    private void ki() {
        this.f55632z = false;
        this.f55621i.setVisibility(4);
        this.f55621i.setTranslationY(0.0f);
        this.f55622k.setVisibility(4);
        this.f55622k.setTranslationY(0.0f);
        this.f55618e.setImageResource(R.color.transparent);
        this.f55618e.setVisibility(0);
        this.f55618e.setTranslationY(0.0f);
        this.f55618e.setAlpha(1.0f);
        this.f55623o.setVisibility(0);
        this.f55623o.setTranslationY(0.0f);
        this.f55616c.setImageResource(Uh());
    }

    private void li() {
        Bitmap bitmap = this.f55630x;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f55630x.recycle();
        this.f55630x = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi(String str) {
        int i11 = this.A;
        if (i11 == 49 || i11 == 51) {
            if (!y.b(this)) {
                qi(str);
            } else if (!this.B.Q0()) {
                qi(str);
            } else {
                this.B.close();
                qi(str);
            }
        }
    }

    private void ni() {
        if (!com.tplink.iot.view.quicksetup.base.ble.d.b(this)) {
            this.f55631y.postDelayed(new g(), 5000L);
        } else {
            ci();
            vi();
        }
    }

    private void oi() {
        this.A = 49;
        this.f55623o.e();
        this.f55624p.e();
        ui();
        ni();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qi(String str) {
        BleNoFindActivity.nh(this, this.L, 100);
        s.c();
        m0.a(BleConnectPlugActivity.class, BleNoFindActivity.class, str);
    }

    private void ri() {
        com.tplink.iot.view.quicksetup.base.j.q0(this, new b());
    }

    private void si(int[] iArr, int i11) {
        if (iArr == null || iArr.length == 0) {
            this.f55617d.setVisibility(8);
            return;
        }
        if (iArr.length == 1) {
            this.f55617d.setVisibility(0);
            this.f55617d.setImageResource(iArr[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i11);
            this.f55629w = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dx.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f74860a.di(valueAnimator);
                }
            });
            this.f55629w.setRepeatCount(-1);
            this.f55629w.setRepeatMode(2);
            this.f55629w.start();
            return;
        }
        this.f55617d.setVisibility(0);
        this.f55617d.setAlpha(1.0f);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        for (int i12 : iArr) {
            try {
                animationDrawable.addFrame(ContextCompat.getDrawable(this, i12), i11);
            } catch (Exception e11) {
                qb0.a.g("BleConnectPlugActivity", e11, "getDrawable fail. resId: " + i12, new Object[0]);
            }
        }
        this.f55617d.setImageDrawable(animationDrawable);
        animationDrawable.start();
    }

    private void ti() {
        Mh();
        si(gx.a.b(this.L), gx.a.a(this.L));
    }

    private void ui() {
        Mh();
        si(ix.b.s(null, this.L), 1000);
    }

    private void vi() {
        this.H = this.B.l1().M0(new i());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 100) {
            ni();
        } else {
            if (i11 != 102) {
                return;
            }
            this.M.clear();
            Th();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ri();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_close) {
            return;
        }
        ri();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_qs_connect_plug_ble);
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.quicksetup_bg_blue);
        Sh();
        this.B = (QuickSetupViewModel) ViewModelProviders.of(this).get(QuickSetupViewModel.class);
        Zh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        QuickSetupViewModel quickSetupViewModel;
        super.onDestroy();
        Handler handler = this.f55631y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        io.reactivex.disposables.b bVar = this.X;
        if (bVar != null) {
            bVar.dispose();
            this.X = null;
        }
        if (this.P && (quickSetupViewModel = this.B) != null) {
            com.tplink.iot.view.quicksetup.base.j.j(quickSetupViewModel.G0(this.I));
        }
        li();
        Lh();
        Mh();
        io.reactivex.disposables.b bVar2 = this.H;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    public void pi() {
        this.B.v0().observe(this, new k());
        this.B.K0().observe(this, new a());
    }

    class d implements Animator.AnimatorListener {
        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BleConnectPlugActivity.this.f55614a = 0;
            BleConnectPlugActivity.this.ai();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            BleConnectPlugActivity.hh(BleConnectPlugActivity.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
