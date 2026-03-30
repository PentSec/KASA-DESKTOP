package com.tplink.iot.view.quicksetup.bulb;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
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
import androidx.work.WorkRequest;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.Utils.q0;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.iot.widget.plug.InfiniteTransitionDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpcontrols.TPHookView;
import com.tplink.libtpcontrols.TPRippleBackground;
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

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPConnectBulbActivity extends BaseActivity implements View.OnClickListener {
    private InfiniteTransitionDrawable A;
    private Bitmap B;
    private Bitmap H;
    private Bitmap I;
    private Handler L;
    private volatile boolean M;
    private boolean M1;
    private boolean P;
    private TPWifiConnectReceiver X;
    private TPWifiStateReceiver Y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f55946b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private io.reactivex.disposables.b f55947b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f55948b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f55949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f55950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f55951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f55952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f55953g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f55954i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private io.reactivex.disposables.b f55955i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f55956k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPRippleBackground f55957o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPRippleBackground f55958p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private BulbQuickSetupViewModel f55959p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private io.reactivex.disposables.b f55960p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f55961q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f55962r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f55963s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f55964v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private String f55965v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f55966w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ValueAnimator f55967x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private String f55968x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator f55969y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private String f55970y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ValueAnimator f55971z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55945a = 0;
    private int Q = 48;
    private QuickSetupInfoBundle W = new QuickSetupInfoBundle();
    private boolean Z = false;
    private List<WirelessScanInfoBean> V1 = new ArrayList();

    class a implements wc0.a {

        /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.bulb.SoftAPConnectBulbActivity$a$a, reason: collision with other inner class name */
        class RunnableC0396a implements Runnable {
            RunnableC0396a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!SoftAPConnectBulbActivity.this.M && SoftAPConnectBulbActivity.this.Z) {
                    SoftAPConnectBulbActivity.this.yi();
                    s.d0(SoftAPConnectBulbActivity.this.f55968x1);
                }
            }
        }

        a() {
        }

        @Override // wc0.a
        public void a(String str, String str2) {
            if (SoftAPConnectBulbActivity.this.Z || "<unknown ssid>".equals(str) || !com.tplink.iot.view.quicksetup.base.j.b0(SoftAPConnectBulbActivity.this.f55968x1, str)) {
                return;
            }
            qb0.a.e("initWifiConnectReceiver connected");
            SoftAPConnectBulbActivity.this.f55970y1 = str2;
            SoftAPConnectBulbActivity.this.Z = true;
            SoftAPConnectBulbActivity.this.Q = 49;
            SoftAPConnectBulbActivity.this.L.postDelayed(new RunnableC0396a(), 5000L);
        }

        @Override // wc0.a
        public void b(String str) {
            qb0.a.e("initWifiConnectReceiver connected");
            SoftAPConnectBulbActivity.this.f55970y1 = null;
            SoftAPConnectBulbActivity.this.Z = false;
        }

        @Override // wc0.a
        public void c(String str) {
            qb0.a.e("initWifiConnectReceiver disConnected 1");
            if (TextUtils.isEmpty(str) || !str.equals(SoftAPConnectBulbActivity.this.f55970y1)) {
                return;
            }
            qb0.a.e("initWifiConnectReceiver disConnected 2");
            SoftAPConnectBulbActivity.this.f55970y1 = null;
            SoftAPConnectBulbActivity.this.Z = false;
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SoftAPConnectBulbActivity.this.f55954i.setTranslationY(((fFloatValue / 200.0f) * SoftAPConnectBulbActivity.this.f55951e.getHeight()) + 8.0f);
            SoftAPConnectBulbActivity.this.f55956k.setTranslationY((((-fFloatValue) / 200.0f) * SoftAPConnectBulbActivity.this.f55951e.getHeight()) - 8.0f);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f55975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPHookView f55976b;

        c(ImageView imageView, TPHookView tPHookView) {
            this.f55975a = imageView;
            this.f55976b = tPHookView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (this.f55975a == null || this.f55976b == null) {
                return;
            }
            if (fFloatValue < 60.0f) {
                SoftAPConnectBulbActivity.this.f55957o.setTranslationY((fFloatValue / 60.0f) * (SoftAPConnectBulbActivity.this.f55951e.getHeight() + SoftAPConnectBulbActivity.this.f55949c.getHeight()));
            }
            if (fFloatValue > 45.0f && fFloatValue <= 100.0f) {
                SoftAPConnectBulbActivity.this.f55953g.setVisibility(4);
                SoftAPConnectBulbActivity.this.f55952f.setVisibility(4);
                this.f55975a.setVisibility(0);
            }
            if (fFloatValue > 40.0f && fFloatValue <= 100.0f) {
                this.f55975a.setTranslationY(((40.0f - fFloatValue) / 100.0f) * SoftAPConnectBulbActivity.this.f55951e.getHeight());
                float f11 = ((fFloatValue - 40.0f) / 100.0f) + 1.0f;
                this.f55975a.setScaleX(f11);
                this.f55975a.setScaleY(f11);
            }
            if (fFloatValue >= 100.0f && fFloatValue <= 200.0f) {
                float f12 = (fFloatValue - 100.0f) / 100.0f;
                this.f55976b.setScaleX(f12);
                this.f55976b.setScaleY(f12);
                this.f55976b.setVisibility(0);
            }
            if (fFloatValue >= 200.0f && fFloatValue <= 300.0f && !SoftAPConnectBulbActivity.this.f55946b) {
                this.f55976b.h();
                SoftAPConnectBulbActivity.this.f55961q.setText("");
                SoftAPConnectBulbActivity.this.f55946b = true;
            }
            if (fFloatValue > 300.0f) {
                float f13 = 400.0f - fFloatValue;
                float f14 = f13 / 110.0f;
                this.f55976b.setScaleX(f14);
                this.f55976b.setScaleY(f14);
                SoftAPConnectBulbActivity.this.f55961q.setAlpha((f13 * 1.0f) / 100.0f);
                float f15 = (((fFloatValue - 300.0f) * 8.0f) / 100.0f) + 1.6f;
                this.f55975a.setScaleX(f15);
                this.f55975a.setScaleY(f15);
            }
            if (fFloatValue >= 400.0f) {
                this.f55976b.setVisibility(4);
                this.f55975a.setVisibility(4);
                SoftAPConnectBulbActivity.this.f55966w.cancel();
                SoftAPConnectBulbActivity.this.f55946b = false;
                SoftAPConnectBulbActivity.this.f55957o.e();
                SoftAPConnectBulbActivity.this.Q = 51;
                SoftAPConnectBulbActivity.this.fi();
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPConnectBulbActivity.this.M || SoftAPConnectBulbActivity.this.Z) {
                return;
            }
            SoftAPConnectBulbActivity.this.hi();
        }
    }

    class e implements df0.g<Long> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (SoftAPConnectBulbActivity.this.M) {
                return;
            }
            SoftAPConnectBulbActivity.this.Ai("total timeout, exceed 2min");
        }
    }

    class f implements df0.g<Long> {
        f() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (SoftAPConnectBulbActivity.this.M) {
                if (SoftAPConnectBulbActivity.this.f55955i1 != null) {
                    SoftAPConnectBulbActivity.this.f55955i1.dispose();
                }
            } else {
                if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(SoftAPConnectBulbActivity.this) || TextUtils.isEmpty(SoftAPConnectBulbActivity.this.f55968x1)) {
                    return;
                }
                if (com.tplink.iot.view.quicksetup.base.j.b0(SoftAPConnectBulbActivity.this.f55968x1, wc0.i.k().l())) {
                    return;
                }
                qb0.a.e("checkSwitchWifiStateDoRetry is not SSidEquals");
                SoftAPConnectBulbActivity.this.Z = false;
                SoftAPConnectBulbActivity.this.Hi();
            }
        }
    }

    class g implements df0.g<i80.a> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (aVar.d()) {
                qb0.a.e("sendTDPBroadcast 3");
                SoftAPConnectBulbActivity.this.f55965v1 = aVar.a();
                SoftAPConnectBulbActivity.this.gi();
                return;
            }
            qb0.a.e("sendTDPBroadcast 4");
            if (SoftAPConnectBulbActivity.this.Z) {
                qb0.a.e("sendTDPBroadcast 5");
                SoftAPConnectBulbActivity.this.wi("TDP scan fail");
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPConnectBulbActivity.this.isDestroyed()) {
                return;
            }
            SoftAPConnectBulbActivity.this.f55959p0.x0();
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPConnectBulbActivity.this.M) {
                return;
            }
            SoftAPConnectBulbActivity.this.f55959p0.D0();
        }
    }

    class j implements Observer<zy.n<QuickSetupComponentResult>> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<QuickSetupComponentResult> nVar) {
            if (nVar != null && nVar.b() == 0) {
                SoftAPConnectBulbActivity.this.pi(nVar.a());
            } else {
                qb0.a.e("getQsComponentResultLiveData fail");
                SoftAPConnectBulbActivity.this.wi("get component fail");
            }
        }
    }

    class k implements Observer<zy.n<List<WirelessScanInfoBean>>> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<List<WirelessScanInfoBean>> nVar) {
            if (nVar == null || nVar.b() != 0) {
                qb0.a.e("getWirelessScanInfoLiveData fail");
                SoftAPConnectBulbActivity.this.wi("get wireless list fail");
                s.E(SoftAPConnectBulbActivity.this.W.getDeviceType(), SoftAPConnectBulbActivity.this.W.getDeviceModel(), SoftAPConnectBulbActivity.this.f55965v1);
                return;
            }
            SoftAPConnectBulbActivity.this.V1.clear();
            if (nVar.a() != null) {
                SoftAPConnectBulbActivity.this.V1.addAll(nVar.a());
            }
            if (!SoftAPConnectBulbActivity.this.M1) {
                SoftAPConnectBulbActivity.this.qi();
            } else {
                SoftAPConnectBulbActivity.this.M1 = false;
                SoftAPConnectBulbActivity.this.f55959p0.s0();
            }
        }
    }

    class l implements Observer<zy.n<InheritInfoResult>> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<InheritInfoResult> nVar) {
            boolean z11 = false;
            if (nVar == null || nVar.b() != 0) {
                SoftAPConnectBulbActivity.this.f55948b2 = false;
            } else {
                InheritInfoResult inheritInfoResultA = nVar.a();
                SoftAPConnectBulbActivity softAPConnectBulbActivity = SoftAPConnectBulbActivity.this;
                if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                    z11 = true;
                }
                softAPConnectBulbActivity.f55948b2 = z11;
            }
            SoftAPConnectBulbActivity.this.qi();
        }
    }

    class m implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f55987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f55988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f55989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f55990d;

        m(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f55987a = rectF;
            this.f55988b = i11;
            this.f55989c = canvas;
            this.f55990d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f55987a;
            int i11 = this.f55988b;
            int i12 = SoftAPConnectBulbActivity.this.f55945a;
            int i13 = this.f55988b;
            rectF.top = ((i11 - (i11 / 12)) - ((i12 * i13) / 8)) - 3;
            this.f55987a.bottom = (i13 - ((SoftAPConnectBulbActivity.this.f55945a * this.f55988b) / 8)) - 3;
            this.f55989c.drawRoundRect(this.f55987a, 8.0f, 8.0f, this.f55990d);
            SoftAPConnectBulbActivity.this.f55951e.setImageBitmap(SoftAPConnectBulbActivity.this.I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ai(String str) {
        if (this.M) {
            return;
        }
        this.M = true;
        io.reactivex.disposables.b bVar = this.f55955i1;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f55960p1;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        QuickSetupInfoBundle quickSetupInfoBundle = this.W;
        BulbNoFindActivity.oh(this, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, 103);
        m0.a(SoftAPConnectBulbActivity.class, BulbNoFindActivity.class, str);
    }

    private void Bi() {
        ix.a.h(this, this.W.getDeviceType(), this.W.getDeviceModel(), "SearchDevicePage");
    }

    private void Ci(int[] iArr, int i11) {
        if (iArr == null || iArr.length == 0) {
            this.f55950d.setVisibility(8);
            return;
        }
        if (iArr.length == 1) {
            this.f55950d.setVisibility(0);
            this.f55950d.setImageResource(iArr[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i11);
            this.f55971z = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hx.e
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f77638a.ni(valueAnimator);
                }
            });
            this.f55971z.setRepeatCount(-1);
            this.f55971z.setRepeatMode(2);
            this.f55971z.start();
            return;
        }
        this.f55950d.setVisibility(0);
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            drawableArr[i12] = getResources().getDrawable(iArr[i12]);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(drawableArr);
        this.f55950d.setImageDrawable(transitionDrawable);
        InfiniteTransitionDrawable infiniteTransitionDrawable = new InfiniteTransitionDrawable(transitionDrawable, 1000L);
        this.A = infiniteTransitionDrawable;
        infiniteTransitionDrawable.e();
    }

    private void Di() {
        Xh();
        Ci(ix.b.r(this.W.getDeviceModel()), ix.b.p(this.W.getDeviceModel()));
    }

    private void Ei() {
        Xh();
        Ci(ix.b.s(null, this.W.getDeviceModel()), 1000);
    }

    private void Fi() {
        this.f55960p1 = q.f1(120L, TimeUnit.SECONDS).o0(bf0.a.a()).M0(new e());
    }

    private void Gi() {
        this.f55959p0.y0().observe(this, new j());
        this.f55959p0.E0().observe(this, new k());
        this.f55959p0.t0().observe(this, new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hi() {
        q0.b(this.f55968x1, null, null);
    }

    private void Ii() {
        TPWifiConnectReceiver tPWifiConnectReceiver = this.X;
        if (tPWifiConnectReceiver != null) {
            unregisterReceiver(tPWifiConnectReceiver);
            this.X = null;
        }
        TPWifiStateReceiver tPWifiStateReceiver = this.Y;
        if (tPWifiStateReceiver != null) {
            unregisterReceiver(tPWifiStateReceiver);
            this.Y = null;
        }
    }

    private void Wh() {
        ValueAnimator valueAnimator = this.f55962r;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55962r.cancel();
            this.f55962r = null;
        }
        ValueAnimator valueAnimator2 = this.f55963s;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f55963s.cancel();
            this.f55963s = null;
        }
        ValueAnimator valueAnimator3 = this.f55964v;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f55964v.cancel();
            this.f55964v = null;
        }
        ValueAnimator valueAnimator4 = this.f55966w;
        if (valueAnimator4 != null) {
            valueAnimator4.removeAllUpdateListeners();
            this.f55966w.cancel();
            this.f55966w = null;
        }
        ValueAnimator valueAnimator5 = this.f55967x;
        if (valueAnimator5 != null) {
            valueAnimator5.removeAllUpdateListeners();
            this.f55967x.cancel();
            this.f55967x = null;
        }
        ValueAnimator valueAnimator6 = this.f55969y;
        if (valueAnimator6 != null) {
            valueAnimator6.removeAllUpdateListeners();
            this.f55969y.cancel();
            this.f55969y = null;
        }
        TPRippleBackground tPRippleBackground = this.f55958p;
        if (tPRippleBackground != null) {
            tPRippleBackground.f();
        }
        TPRippleBackground tPRippleBackground2 = this.f55957o;
        if (tPRippleBackground2 != null) {
            tPRippleBackground2.f();
        }
        Xh();
    }

    private void Xh() {
        ValueAnimator valueAnimator = this.f55971z;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55971z.cancel();
            this.f55971z = null;
        }
        InfiniteTransitionDrawable infiniteTransitionDrawable = this.A;
        if (infiniteTransitionDrawable != null) {
            infiniteTransitionDrawable.c();
            this.A = null;
        }
    }

    private void Yh() {
        qb0.a.e("checkSwitchWifiStateDoRetry");
        this.f55955i1 = q.d0(5L, 3L, TimeUnit.SECONDS, jf0.a.c()).M0(new f());
    }

    private void Zh() {
        fi();
    }

    private void ai() {
        ImageView imageView = (ImageView) findViewById(R.id.qs_phone_move);
        TPHookView tPHookView = (TPHookView) findViewById(R.id.hook_view_phone);
        this.f55949c.setVisibility(4);
        this.f55949c.setVisibility(0);
        this.f55951e.setVisibility(4);
        this.f55957o.setTranslationY(0.0f);
        ValueAnimator valueAnimator = this.f55967x;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f55967x.cancel();
            this.f55967x = null;
        }
        this.f55954i.setVisibility(4);
        this.f55956k.setVisibility(4);
        this.f55957o.f();
        this.f55958p.f();
        Xh();
        this.f55946b = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 400.0f).setDuration(4000L);
        this.f55966w = duration;
        duration.setStartDelay(200L);
        this.f55966w.addUpdateListener(new c(imageView, tPHookView));
        this.f55966w.start();
    }

    private boolean bi() {
        if (this.Q != 49 || this.P) {
            return false;
        }
        this.P = true;
        ki();
        return true;
    }

    private void ci() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55968x1 = extras.getString("bulb_ssid");
        this.W = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void di() {
        this.f55961q.setAlpha(1.0f);
        this.f55961q.setText(getString(R.string.quicksetup_scan_ap));
        Di();
        this.L.postDelayed(new i(), 2000L);
    }

    private void ei() {
        this.L.postDelayed(new d(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi() {
        int i11 = this.Q;
        if (i11 != 49) {
            if (i11 != 51) {
                return;
            }
            di();
        } else {
            this.Q = 50;
            this.f55961q.setText(getString(R.string.quicksetup_no_bluetooth_found_m5));
            ai();
            s.b0(this.W.getDeviceType(), this.W.getDeviceModel(), this.f55965v1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gi() {
        if (bi()) {
            this.L.postDelayed(new h(), 2000L);
        } else {
            this.f55959p0.x0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hi() {
        SoftAPBulbSSIDEmptyActivity.mh(this, this.W);
        s.c0();
        finish();
    }

    private void ii() {
        this.L = new Handler();
        this.f55951e = (ImageView) findViewById(R.id.arrow_line);
        this.f55949c = (ImageView) findViewById(R.id.qs_m5_move);
        initView();
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        this.f55950d = (ImageView) findViewById(R.id.qs_m5_led);
        this.f55952f = (ImageView) findViewById(R.id.qs_phone);
        this.f55953g = (ImageView) findViewById(R.id.qs_phone_wifi);
        this.f55954i = (ImageView) findViewById(R.id.image_arrow_down);
        this.f55956k = (ImageView) findViewById(R.id.image_arrow_up);
        this.f55961q = (TextView) findViewById(R.id.qs_tv_status);
        this.f55958p = (TPRippleBackground) findViewById(R.id.qs_mobile_ripple_bg);
        this.f55957o = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg_move);
        this.f55949c.setImageResource(ix.b.k(null, this.W.getDeviceModel()));
        Gi();
        xi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ji() {
        this.f55956k.setTranslationY(0.0f);
        this.f55954i.setTranslationY(0.0f);
        this.f55956k.setVisibility(0);
        this.f55954i.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f55967x = duration;
        duration.setStartDelay(200L);
        this.f55967x.addUpdateListener(new b());
        this.f55967x.setRepeatMode(1);
        this.f55967x.setRepeatCount(-1);
        this.f55967x.start();
    }

    private void ki() {
        ImageView imageView = this.f55951e;
        if (imageView != null) {
            int height = imageView.getHeight();
            this.f55951e.setImageResource(R.color.transparent);
            this.f55951e.setVisibility(0);
            this.I = Bitmap.createBitmap(this.f55951e.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.I);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(this, R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = this.f55951e.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f55964v = duration;
            duration.setStartDelay(200L);
            this.f55964v.addUpdateListener(new m(rectF, height, canvas, paint));
            this.f55964v.addListener(new n());
            this.f55964v.setRepeatMode(1);
            this.f55964v.setRepeatCount(8);
            this.f55964v.start();
        }
    }

    private void li() {
        if (this.X == null) {
            TPWifiConnectReceiver tPWifiConnectReceiver = new TPWifiConnectReceiver();
            this.X = tPWifiConnectReceiver;
            tPWifiConnectReceiver.b(new a());
            k10.a.a(this, this.X, TPWifiConnectReceiver.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mi(Boolean bool) throws Exception {
        if (this.M) {
            return;
        }
        zi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ni(ValueAnimator valueAnimator) {
        this.f55950d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void oi(Context context, String str, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) SoftAPConnectBulbActivity.class);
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
    public void pi(QuickSetupComponentResult quickSetupComponentResult) {
        if (com.tplink.iot.view.quicksetup.base.j.B(quickSetupComponentResult) <= 0) {
            qb0.a.e("parseComponentResult fail");
            wi("parse component fail");
            return;
        }
        if (this.W == null) {
            this.W = new QuickSetupInfoBundle();
        }
        this.W.setComponentResult(quickSetupComponentResult);
        String strH = r.h(com.tplink.iot.view.quicksetup.base.j.v(quickSetupComponentResult));
        if (!TextUtils.isEmpty(strH)) {
            this.W.setDeviceModel(strH);
        }
        this.M1 = ix.a.e(this.W);
        Zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qi() {
        if (this.M) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) BulbAPListActivity.class);
        Bundle bundle = new Bundle();
        if (this.W == null) {
            this.W = new QuickSetupInfoBundle();
        }
        this.W.setBulbSSID(this.f55968x1);
        this.W.setDeviceIdMD5(this.f55965v1);
        QuickSetupInfoBundle quickSetupInfoBundle = this.W;
        quickSetupInfoBundle.setOnBoardingType(ix.b.w(quickSetupInfoBundle.getDeviceType(), this.W.getDeviceModel()));
        this.W.setNeedDisplayInherit(this.f55948b2);
        bundle.putSerializable("quick_setup_bundle", this.W);
        if (!this.V1.isEmpty()) {
            bundle.putSerializable("ap_ssid_list", (Serializable) this.V1);
        }
        intent.putExtras(bundle);
        this.M = true;
        startActivityForResult(intent, 102);
    }

    private void ri() {
        di();
    }

    private void si() {
        this.P = false;
        this.f55954i.setVisibility(4);
        this.f55954i.setTranslationY(0.0f);
        this.f55956k.setVisibility(4);
        this.f55956k.setTranslationY(0.0f);
        this.f55951e.setImageResource(R.color.transparent);
        this.f55951e.setVisibility(0);
        this.f55951e.setTranslationY(0.0f);
        this.f55951e.setAlpha(1.0f);
        this.f55957o.setVisibility(0);
        this.f55957o.setTranslationY(0.0f);
        this.f55949c.setVisibility(0);
        this.f55949c.setAlpha(1.0f);
        this.f55952f.setVisibility(0);
        this.f55952f.setAlpha(1.0f);
        this.f55953g.setVisibility(0);
        this.f55953g.setAlpha(1.0f);
        this.f55961q.setText(getString(R.string.quicksetup_looking_for_plug_new));
    }

    static /* synthetic */ int th(SoftAPConnectBulbActivity softAPConnectBulbActivity) {
        int i11 = softAPConnectBulbActivity.f55945a;
        softAPConnectBulbActivity.f55945a = i11 + 1;
        return i11;
    }

    private void ti() {
        li();
        if (wc0.i.k().q(this.f55968x1)) {
            qb0.a.e("realSearchDeviceAfterOpenWifiWithPermission 1");
            this.Z = true;
            this.f55970y1 = wc0.i.k().j();
            this.Q = 49;
            yi();
            s.d0(this.f55968x1);
            return;
        }
        qb0.a.e("realSearchDeviceAfterOpenWifiWithPermission 2");
        this.Z = false;
        this.f55970y1 = null;
        ei();
        q0.a(this.f55968x1, null, null);
        Yh();
    }

    private void ui() {
        this.Z = true;
        this.f55970y1 = null;
        this.Q = 49;
        yi();
    }

    private void vi() {
        Bitmap bitmap = this.B;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.B.recycle();
            this.B = null;
        }
        Bitmap bitmap2 = this.H;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.H.recycle();
            this.H = null;
        }
        Bitmap bitmap3 = this.I;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.I.recycle();
        this.I = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wi(String str) {
        int i11 = this.Q;
        if (i11 == 49 || i11 == 51) {
            Ai(str);
        }
    }

    private void xi() {
        Wh();
        si();
        this.Q = 48;
        this.f55957o.e();
        this.f55958p.e();
        Ei();
        Fi();
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this) || TextUtils.isEmpty(this.f55968x1)) {
            qb0.a.e("searchDevice 2");
            ui();
        } else {
            qb0.a.e("searchDevice 1");
            ti();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yi() {
        this.f55959p0.b1().G(new df0.g() { // from class: hx.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77637a.mi((Boolean) obj);
            }
        }).L0();
    }

    private void zi() {
        q<i80.a> qVarD1;
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this) || TextUtils.isEmpty(this.f55968x1)) {
            qb0.a.e("sendTDPBroadcast 2");
            qVarD1 = this.f55959p0.d1(ix.b.l(this.W.getDeviceModel()));
        } else {
            qb0.a.e("sendTDPBroadcast 1");
            qVarD1 = this.f55959p0.e1(this.f55968x1, ix.b.l(this.W.getDeviceModel()));
        }
        this.f55947b1 = qVarD1.M0(new g());
    }

    @Override // android.app.Activity
    public void finish() {
        this.M = true;
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 == 102) {
            ri();
            s.D(this.W.getDeviceType(), this.W.getDeviceModel(), this.f55965v1);
        } else {
            if (i11 != 103) {
                return;
            }
            xi();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Bi();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close) {
            Bi();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_connect_bulb);
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.common_colorAccent);
        ci();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f55959p0 = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.W.getDeviceModel());
        ii();
        s.P(this.W.getDeviceModel());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.M = true;
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.L = null;
        }
        vi();
        Wh();
        Ii();
        io.reactivex.disposables.b bVar = this.f55947b1;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.f55960p1;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.M = false;
    }

    class n implements Animator.AnimatorListener {
        n() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SoftAPConnectBulbActivity.this.f55945a = 0;
            SoftAPConnectBulbActivity.this.ji();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SoftAPConnectBulbActivity.th(SoftAPConnectBulbActivity.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
