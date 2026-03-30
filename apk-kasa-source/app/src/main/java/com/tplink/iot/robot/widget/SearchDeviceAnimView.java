package com.tplink.iot.robot.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.widget.plug.InfiniteTransitionDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.TPHookView;
import com.tplink.libtpcontrols.TPRippleBackground;

/* JADX INFO: loaded from: classes5.dex */
public class SearchDeviceAnimView extends RelativeLayout {
    private boolean A;
    private int B;
    private boolean H;
    private int I;
    private int[] L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f49109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f49110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f49111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f49112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f49113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f49114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f49115g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f49116i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f49117k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPRippleBackground f49118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPRippleBackground f49119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f49120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f49121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f49122s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ValueAnimator f49123v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f49124w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ValueAnimator f49125x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InfiniteTransitionDrawable f49126y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Bitmap f49127z;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f49128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPHookView f49129b;

        a(ImageView imageView, TPHookView tPHookView) {
            this.f49128a = imageView;
            this.f49129b = tPHookView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (this.f49128a == null || this.f49129b == null) {
                return;
            }
            if (fFloatValue < 60.0f) {
                SearchDeviceAnimView.this.f49118o.setTranslationY((fFloatValue / 60.0f) * (SearchDeviceAnimView.this.f49113e.getHeight() + SearchDeviceAnimView.this.f49111c.getHeight()));
            }
            if (fFloatValue > 45.0f && fFloatValue <= 100.0f) {
                SearchDeviceAnimView.this.f49115g.setVisibility(4);
                SearchDeviceAnimView.this.f49114f.setVisibility(4);
                this.f49128a.setVisibility(0);
            }
            if (fFloatValue > 40.0f && fFloatValue <= 100.0f) {
                this.f49128a.setTranslationY(((40.0f - fFloatValue) / 100.0f) * SearchDeviceAnimView.this.f49113e.getHeight());
                float f11 = ((fFloatValue - 40.0f) / 100.0f) + 1.0f;
                this.f49128a.setScaleX(f11);
                this.f49128a.setScaleY(f11);
            }
            if (fFloatValue >= 100.0f && fFloatValue <= 200.0f) {
                float f12 = (fFloatValue - 100.0f) / 100.0f;
                this.f49129b.setScaleX(f12);
                this.f49129b.setScaleY(f12);
                this.f49129b.setVisibility(0);
            }
            if (fFloatValue >= 200.0f && fFloatValue <= 300.0f && !SearchDeviceAnimView.this.H) {
                this.f49129b.h();
                SearchDeviceAnimView.this.f49120q.setText("");
                SearchDeviceAnimView.this.H = true;
            }
            if (fFloatValue > 300.0f) {
                float f13 = 400.0f - fFloatValue;
                float f14 = f13 / 110.0f;
                this.f49129b.setScaleX(f14);
                this.f49129b.setScaleY(f14);
                SearchDeviceAnimView.this.f49120q.setAlpha((f13 * 1.0f) / 100.0f);
                float f15 = (((fFloatValue - 300.0f) * 8.0f) / 100.0f) + 1.6f;
                this.f49128a.setScaleX(f15);
                this.f49128a.setScaleY(f15);
            }
            if (fFloatValue >= 400.0f) {
                this.f49129b.setVisibility(4);
                this.f49128a.setVisibility(4);
                SearchDeviceAnimView.this.f49122s.cancel();
                SearchDeviceAnimView.this.H = false;
                SearchDeviceAnimView.this.f49118o.e();
                qb0.a.f("SearchDeviceAnimView", "view_status=VIEW_STATE_SCAN_WIFI");
                SearchDeviceAnimView.this.f49109a = 3;
                SearchDeviceAnimView.this.f49120q.setAlpha(1.0f);
                SearchDeviceAnimView.this.f49120q.setText(R.string.quicksetup_scan_ap);
                if (SearchDeviceAnimView.this.f49110b != null) {
                    SearchDeviceAnimView.this.f49110b.a(SearchDeviceAnimView.this.f49109a);
                }
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f49131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f49132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Canvas f49133c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Paint f49134d;

        b(RectF rectF, int i11, Canvas canvas, Paint paint) {
            this.f49131a = rectF;
            this.f49132b = i11;
            this.f49133c = canvas;
            this.f49134d = paint;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RectF rectF = this.f49131a;
            int i11 = this.f49132b;
            int i12 = SearchDeviceAnimView.this.B;
            int i13 = this.f49132b;
            rectF.top = ((i11 - (i11 / 12)) - ((i12 * i13) / 8)) - 3;
            this.f49131a.bottom = (i13 - ((SearchDeviceAnimView.this.B * this.f49132b) / 8)) - 3;
            this.f49133c.drawRoundRect(this.f49131a, 8.0f, 8.0f, this.f49134d);
            SearchDeviceAnimView.this.f49113e.setImageBitmap(SearchDeviceAnimView.this.f49127z);
        }
    }

    public interface d {
        void a(int i11);
    }

    public SearchDeviceAnimView(Context context) {
        this(context, null);
    }

    private void A() {
        ImageView imageView = this.f49113e;
        if (imageView != null) {
            int height = imageView.getHeight();
            this.f49113e.setImageResource(R.color.transparent);
            this.f49113e.setVisibility(0);
            this.f49127z = Bitmap.createBitmap(this.f49113e.getWidth(), height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f49127z);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setColor(ContextCompat.getColor(getContext(), R.color.common_white));
            RectF rectF = new RectF();
            rectF.left = 0.0f;
            rectF.right = this.f49113e.getWidth();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(80L);
            this.f49121r = duration;
            duration.setStartDelay(200L);
            this.f49121r.addUpdateListener(new b(rectF, height, canvas, paint));
            this.f49121r.addListener(new c());
            this.f49121r.setRepeatMode(1);
            this.f49121r.setRepeatCount(8);
            this.f49121r.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f49116i.setTranslationY(((fFloatValue / 200.0f) * this.f49113e.getHeight()) + 8.0f);
        this.f49117k.setTranslationY((((-fFloatValue) / 200.0f) * this.f49113e.getHeight()) - 8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(ValueAnimator valueAnimator) {
        this.f49112d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void H(int[] iArr, int i11) {
        if (iArr == null || iArr.length == 0) {
            this.f49112d.setVisibility(8);
            return;
        }
        if (iArr.length == 1) {
            this.f49112d.setVisibility(0);
            this.f49112d.setImageResource(iArr[0]);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(i11);
            this.f49125x = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.robot.widget.c0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f49143a.D(valueAnimator);
                }
            });
            this.f49125x.setRepeatCount(-1);
            this.f49125x.setRepeatMode(2);
            this.f49125x.start();
            return;
        }
        this.f49112d.setVisibility(0);
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            drawableArr[i12] = getResources().getDrawable(iArr[i12]);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(drawableArr);
        this.f49112d.setImageDrawable(transitionDrawable);
        InfiniteTransitionDrawable infiniteTransitionDrawable = new InfiniteTransitionDrawable(transitionDrawable, 1000L);
        this.f49126y = infiniteTransitionDrawable;
        infiniteTransitionDrawable.e();
    }

    private void I() {
        u();
        H(this.L, 1000);
    }

    static /* synthetic */ int g(SearchDeviceAnimView searchDeviceAnimView) {
        int i11 = searchDeviceAnimView.B;
        searchDeviceAnimView.B = i11 + 1;
        return i11;
    }

    private void u() {
        v(this.f49125x);
        InfiniteTransitionDrawable infiniteTransitionDrawable = this.f49126y;
        if (infiniteTransitionDrawable != null) {
            infiniteTransitionDrawable.c();
            this.f49126y = null;
        }
    }

    private void v(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.cancel();
        }
    }

    private void w(int i11) {
        this.f49109a = i11;
        d dVar = this.f49110b;
        if (dVar != null) {
            dVar.a(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        this.f49117k.setTranslationY(0.0f);
        this.f49116i.setTranslationY(0.0f);
        this.f49117k.setVisibility(0);
        this.f49116i.setVisibility(0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 100.0f).setDuration(1000L);
        this.f49123v = duration;
        duration.setStartDelay(200L);
        this.f49123v.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.robot.widget.d0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f49146a.C(valueAnimator);
            }
        });
        this.f49123v.setRepeatMode(1);
        this.f49123v.setRepeatCount(-1);
        this.f49123v.start();
    }

    public void B(int i11, int[] iArr, int i12) {
        if (i11 != 0) {
            this.I = i11;
            this.f49111c.setImageResource(i11);
        }
        if (i12 != 0) {
            this.f49115g.setImageResource(i12);
        }
    }

    public void E() {
        Bitmap bitmap = this.f49127z;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f49127z.recycle();
        this.f49127z = null;
    }

    public void F() {
        this.A = false;
        this.f49116i.setVisibility(4);
        this.f49116i.setTranslationY(0.0f);
        this.f49117k.setVisibility(4);
        this.f49117k.setTranslationY(0.0f);
        this.f49113e.setImageResource(R.color.transparent);
        this.f49113e.setVisibility(0);
        this.f49113e.setTranslationY(0.0f);
        this.f49113e.setAlpha(1.0f);
        this.f49118o.setVisibility(0);
        this.f49118o.setTranslationY(0.0f);
        this.f49111c.setVisibility(0);
        this.f49111c.setTranslationY(0.0f);
        this.f49111c.setAlpha(1.0f);
        this.f49114f.setVisibility(0);
        this.f49114f.setAlpha(1.0f);
    }

    public void G() {
        w(0);
        d dVar = this.f49110b;
        if (dVar != null) {
            dVar.a(this.f49109a);
        }
        t();
        F();
        this.f49118o.e();
        this.f49119p.e();
        I();
    }

    public void setOnSearchDeviceCallback(d dVar) {
        this.f49110b = dVar;
    }

    public void t() {
        v(this.f49121r);
        v(this.f49122s);
        v(this.f49123v);
        v(this.f49124w);
        v(this.f49125x);
    }

    public void x() {
        ImageView imageView = (ImageView) findViewById(R.id.qs_phone_move);
        TPHookView tPHookView = (TPHookView) findViewById(R.id.hook_view_phone);
        this.f49120q.setText(R.string.quicksetup_no_bluetooth_found_m5);
        this.f49111c.setVisibility(0);
        this.f49113e.setVisibility(4);
        this.f49118o.setTranslationY(0.0f);
        v(this.f49123v);
        this.f49116i.setVisibility(4);
        this.f49117k.setVisibility(4);
        this.f49118o.f();
        this.f49119p.f();
        t();
        this.H = false;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 400.0f).setDuration(4000L);
        this.f49122s = duration;
        duration.setStartDelay(200L);
        this.f49122s.addUpdateListener(new a(imageView, tPHookView));
        this.f49122s.start();
    }

    public boolean y() {
        if (this.A) {
            return false;
        }
        this.A = true;
        A();
        return true;
    }

    public SearchDeviceAnimView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchDeviceAnimView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f49109a = 0;
        this.B = 0;
        LayoutInflater.from(context).inflate(R.layout.view_search_device_anim_layout, (ViewGroup) this, true);
        this.f49111c = (ImageView) findViewById(R.id.qs_device);
        this.f49112d = (ImageView) findViewById(R.id.qs_device_led);
        this.f49114f = (ImageView) findViewById(R.id.qs_phone);
        this.f49115g = (ImageView) findViewById(R.id.qs_phone_setup_type);
        this.f49118o = (TPRippleBackground) findViewById(R.id.qs_m5_ripple_bg_move);
        this.f49119p = (TPRippleBackground) findViewById(R.id.qs_mobile_ripple_bg);
        this.f49113e = (ImageView) findViewById(R.id.arrow_line);
        this.f49116i = (ImageView) findViewById(R.id.image_arrow_down);
        this.f49117k = (ImageView) findViewById(R.id.image_arrow_up);
        this.f49120q = (TextView) findViewById(R.id.qs_tv_status);
    }

    class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SearchDeviceAnimView.this.B = 0;
            SearchDeviceAnimView.this.z();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            SearchDeviceAnimView.g(SearchDeviceAnimView.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
