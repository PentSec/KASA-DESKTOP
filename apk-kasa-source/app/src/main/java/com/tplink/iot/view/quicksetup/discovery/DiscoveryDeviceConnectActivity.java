package com.tplink.iot.view.quicksetup.discovery;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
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
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.m0;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.BulbInheritBeforeSetQsInfoActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbConnectAPActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpcontrols.TPRippleBackground;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import java.util.concurrent.TimeUnit;
import ze0.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class DiscoveryDeviceConnectActivity extends BaseActivity implements View.OnClickListener {
    private io.reactivex.disposables.b A;
    private io.reactivex.disposables.b B;
    private String I;
    private boolean L;
    private boolean M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f56314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f56315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f56316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f56317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f56318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f56319g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TPRippleBackground f56320i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TPRippleBackground f56321k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f56322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f56323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f56324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f56325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Bitmap f56326s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Handler f56327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile boolean f56328w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f56329x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private BulbQuickSetupViewModel f56331z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f56313a = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f56330y = 48;
    private QuickSetupInfoBundle H = new QuickSetupInfoBundle();

    class a implements df0.g<i80.a> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(i80.a aVar) throws Exception {
            if (!aVar.d()) {
                qb0.a.e("sendTDPBroadcast 4");
                DiscoveryDeviceConnectActivity.this.Oh("TDP scan fail");
            } else {
                qb0.a.e("sendTDPBroadcast 3");
                DiscoveryDeviceConnectActivity.this.I = aVar.a();
                DiscoveryDeviceConnectActivity.this.Eh();
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DiscoveryDeviceConnectActivity.this.isDestroyed()) {
                return;
            }
            DiscoveryDeviceConnectActivity.this.f56331z.x0();
        }
    }

    class c implements Observer<n<QuickSetupComponentResult>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<QuickSetupComponentResult> nVar) {
            if (nVar != null && nVar.b() == 0) {
                DiscoveryDeviceConnectActivity.this.Kh(nVar.a());
            } else {
                qb0.a.e("getQsComponentResultLiveData fail");
                DiscoveryDeviceConnectActivity.this.Oh("get component fail");
            }
        }
    }

    class d implements Observer<n<InheritInfoResult>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<InheritInfoResult> nVar) {
            boolean z11 = false;
            if (nVar == null || nVar.b() != 0) {
                DiscoveryDeviceConnectActivity.this.M = false;
            } else {
                InheritInfoResult inheritInfoResultA = nVar.a();
                DiscoveryDeviceConnectActivity discoveryDeviceConnectActivity = DiscoveryDeviceConnectActivity.this;
                if (inheritInfoResultA != null && inheritInfoResultA.isInheritStatus()) {
                    z11 = true;
                }
                discoveryDeviceConnectActivity.M = z11;
            }
            DiscoveryDeviceConnectActivity.this.xh();
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f56336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f56337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f56338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f56339d;

        e(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f56336a = rectF;
            this.f56337b = i11;
            this.f56338c = canvas;
            this.f56339d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f56336a;
            int i11 = this.f56337b;
            int i12 = DiscoveryDeviceConnectActivity.this.f56313a;
            int i13 = this.f56337b;
            rectF.top = ((i11 - (i11 / 12)) - ((i12 * i13) / 8)) - 3;
            this.f56336a.bottom = (i13 - ((DiscoveryDeviceConnectActivity.this.f56313a * this.f56337b) / 8)) - 3;
            this.f56338c.drawRoundRect(this.f56336a, 8.0f, 8.0f, this.f56339d);
            DiscoveryDeviceConnectActivity.this.f56315c.setImageBitmap(DiscoveryDeviceConnectActivity.this.f56326s);
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            DiscoveryDeviceConnectActivity.this.f56318f.setTranslationY(((fFloatValue / 200.0f) * DiscoveryDeviceConnectActivity.this.f56315c.getHeight()) + 8.0f);
            DiscoveryDeviceConnectActivity.this.f56319g.setTranslationY((((-fFloatValue) / 200.0f) * DiscoveryDeviceConnectActivity.this.f56315c.getHeight()) - 8.0f);
        }
    }

    class h implements df0.g<Long> {
        h() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            if (DiscoveryDeviceConnectActivity.this.f56328w) {
                return;
            }
            DiscoveryDeviceConnectActivity.this.Dh("total timeout, exceed 2min");
        }
    }

    private void Ah() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.H = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void Bh() {
        if (this.f56328w) {
            return;
        }
        this.f56328w = true;
        if (this.H == null) {
            this.H = new QuickSetupInfoBundle();
        }
        this.H.setDeviceIdMD5(this.I);
        QuickSetupInfoBundle quickSetupInfoBundle = this.H;
        quickSetupInfoBundle.setOnBoardingType(ix.b.w(quickSetupInfoBundle.getDeviceType(), this.H.getDeviceModel()));
        this.H.setNeedDisplayInherit(this.M);
        SoftAPBulbConnectAPActivity.Eh(this, this.H, null);
    }

    private void Ch() {
        if (this.f56328w) {
            return;
        }
        this.f56328w = true;
        if (this.H == null) {
            QuickSetupInfoBundle quickSetupInfoBundle = new QuickSetupInfoBundle();
            this.H = quickSetupInfoBundle;
            quickSetupInfoBundle.setDeviceIdMD5(this.I);
        }
        this.H.setNeedDisplayInherit(this.M);
        BulbInheritBeforeSetQsInfoActivity.ih(this, this.H, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh(String str) {
        if (this.f56328w) {
            return;
        }
        this.f56328w = true;
        io.reactivex.disposables.b bVar = this.B;
        if (bVar != null) {
            bVar.dispose();
        }
        Handler handler = this.f56327v;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        QuickSetupInfoBundle quickSetupInfoBundle = this.H;
        DiscoveryDevicePairingFailedActivity.ih(this, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, 103);
        m0.a(DiscoveryDeviceConnectActivity.class, DiscoveryDevicePairingFailedActivity.class, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        if (zh()) {
            this.f56327v.postDelayed(new b(), 2000L);
        } else {
            this.f56331z.x0();
        }
    }

    private void Fh() {
        this.f56327v = new Handler();
        this.f56315c = (ImageView) findViewById(R.id.arrow_line);
        this.f56314b = (ImageView) findViewById(R.id.qs_m5_move);
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        this.f56319g.setTranslationY(0.0f);
        this.f56318f.setTranslationY(0.0f);
        this.f56319g.setVisibility(0);
        this.f56318f.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f56324q = duration;
        duration.setStartDelay(200L);
        this.f56324q.addUpdateListener(new g());
        this.f56324q.setRepeatMode(1);
        this.f56324q.setRepeatCount(-1);
        this.f56324q.start();
    }

    private void Hh() {
        ImageView imageView = this.f56315c;
        if (imageView != null) {
            int height = imageView.getHeight();
            this.f56315c.setImageResource(R.color.transparent);
            this.f56315c.setVisibility(0);
            this.f56326s = Bitmap.createBitmap(this.f56315c.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f56326s);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(this, R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = this.f56315c.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f56323p = duration;
            duration.setStartDelay(200L);
            this.f56323p.addUpdateListener(new e(rectF, height, canvas, paint));
            this.f56323p.addListener(new f());
            this.f56323p.setRepeatMode(1);
            this.f56323p.setRepeatCount(8);
            this.f56323p.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(Long l11) throws Exception {
        if (this.f56328w) {
            return;
        }
        Rh();
    }

    public static void Jh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) DiscoveryDeviceConnectActivity.class);
        Bundle bundle = new Bundle();
        if (quickSetupInfoBundle != null) {
            bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        }
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(QuickSetupComponentResult quickSetupComponentResult) {
        if (j.B(quickSetupComponentResult) <= 0) {
            qb0.a.e("parseComponentResult fail");
            Oh("parse component fail");
            return;
        }
        if (this.H == null) {
            this.H = new QuickSetupInfoBundle();
        }
        this.H.setComponentResult(quickSetupComponentResult);
        String strH = r.h(j.v(quickSetupComponentResult));
        if (!TextUtils.isEmpty(strH)) {
            this.H.setDeviceModel(strH);
        }
        this.L = ix.a.e(this.H);
        yh();
    }

    private void Lh() {
        this.f56329x = false;
        this.f56318f.setVisibility(4);
        this.f56318f.setTranslationY(0.0f);
        this.f56319g.setVisibility(4);
        this.f56319g.setTranslationY(0.0f);
        this.f56315c.setImageResource(R.color.transparent);
        this.f56315c.setVisibility(0);
        this.f56315c.setTranslationY(0.0f);
        this.f56315c.setAlpha(1.0f);
        this.f56320i.setVisibility(0);
        this.f56320i.setTranslationY(0.0f);
        this.f56314b.setVisibility(0);
        this.f56314b.setAlpha(1.0f);
        this.f56316d.setVisibility(0);
        this.f56316d.setAlpha(1.0f);
        this.f56317e.setVisibility(0);
        this.f56317e.setAlpha(1.0f);
        this.f56322o.setText(getString(R.string.quicksetup_looking_for_plug_new));
    }

    private void Mh() {
        this.f56330y = 49;
        Qh();
    }

    private void Nh() {
        Bitmap bitmap = this.f56326s;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f56326s.recycle();
        this.f56326s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh(String str) {
        Dh(str);
    }

    private void Ph() {
        wh();
        Lh();
        this.f56330y = 48;
        this.f56320i.e();
        this.f56321k.e();
        Uh();
        qb0.a.e("searchDevice 2");
        Mh();
    }

    private void Qh() {
        q.f1(2L, TimeUnit.SECONDS).G(new df0.g() { // from class: mx.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83015a.Ih((Long) obj);
            }
        }).L0();
    }

    private void Rh() {
        qb0.a.e("sendTDPBroadcast 2 deviceIdMD5: " + this.H.getDeviceIdMD5());
        this.A = this.f56331z.f1(this.H.getDeviceIdMD5()).M0(new a());
    }

    private void Sh() {
        ix.a.h(this, this.H.getDeviceType(), this.H.getDeviceModel(), "SearchDevicePage");
    }

    private void Th() {
        wh();
        Lh();
        this.f56320i.e();
        this.f56321k.e();
        Uh();
        this.f56331z.x0();
    }

    private void Uh() {
        this.B = q.f1(120L, TimeUnit.SECONDS).o0(bf0.a.a()).M0(new h());
    }

    private void Vh() {
        this.f56331z.y0().observe(this, new c());
        this.f56331z.t0().observe(this, new d());
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        this.f56316d = (ImageView) findViewById(R.id.qs_phone);
        this.f56317e = (ImageView) findViewById(R.id.qs_phone_wifi);
        this.f56318f = (ImageView) findViewById(R.id.image_arrow_down);
        this.f56319g = (ImageView) findViewById(R.id.image_arrow_up);
        this.f56322o = (TextView) findViewById(R.id.qs_tv_status);
        this.f56321k = (TPRippleBackground) findViewById(R.id.qs_mobile_ripple_bg);
        this.f56320i = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg_move);
        this.f56314b.setImageResource(ix.b.k(this.H.getDeviceType(), this.H.getDeviceModel()));
        Vh();
        this.I = this.H.getDeviceIdMD5();
        this.f56331z.G0(this.H.getDeviceIdMD5());
        Th();
    }

    static /* synthetic */ int th(DiscoveryDeviceConnectActivity discoveryDeviceConnectActivity) {
        int i11 = discoveryDeviceConnectActivity.f56313a;
        discoveryDeviceConnectActivity.f56313a = i11 + 1;
        return i11;
    }

    private void wh() {
        ValueAnimator valueAnimator = this.f56323p;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f56323p.cancel();
            this.f56323p = null;
        }
        ValueAnimator valueAnimator2 = this.f56324q;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f56324q.cancel();
            this.f56324q = null;
        }
        ValueAnimator valueAnimator3 = this.f56325r;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
            this.f56325r.cancel();
            this.f56325r = null;
        }
        TPRippleBackground tPRippleBackground = this.f56321k;
        if (tPRippleBackground != null) {
            tPRippleBackground.f();
        }
        TPRippleBackground tPRippleBackground2 = this.f56320i;
        if (tPRippleBackground2 != null) {
            tPRippleBackground2.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        if (this.M) {
            Ch();
        } else {
            Bh();
        }
    }

    private void yh() {
        if (!this.L) {
            Bh();
        } else {
            this.L = false;
            this.f56331z.s0();
        }
    }

    private boolean zh() {
        if (this.f56330y != 49 || this.f56329x) {
            return false;
        }
        this.f56329x = true;
        Hh();
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        this.f56328w = true;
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
            Ph();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Sh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close) {
            Sh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_connect_bulb);
        j.l0(this, R.color.common_colorAccent);
        Ah();
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) ViewModelProviders.of(this).get(BulbQuickSetupViewModel.class);
        this.f56331z = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.H.getDeviceModel());
        Fh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f56328w = true;
        Handler handler = this.f56327v;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f56327v = null;
        }
        Nh();
        wh();
        io.reactivex.disposables.b bVar = this.A;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f56328w = false;
    }

    class f implements Animator.AnimatorListener {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DiscoveryDeviceConnectActivity.this.f56313a = 0;
            DiscoveryDeviceConnectActivity.this.Gh();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            DiscoveryDeviceConnectActivity.th(DiscoveryDeviceConnectActivity.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
