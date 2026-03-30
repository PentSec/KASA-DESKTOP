package com.tplink.libbaseui.base.widget.colorbulb.light;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import df0.g;
import java.util.concurrent.TimeUnit;
import rz.f;
import rz.h;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class LightBulbView extends RelativeLayout {
    private io.reactivex.disposables.b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f65056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f65057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LightMaskView f65058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected TPCheckboxCompat f65059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f65060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f65061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ObjectAnimator f65062g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animator.AnimatorListener f65063i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f65064k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f65065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LightBgAnimView f65066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SimpleTextSwitcher f65067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private View f65068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f65069s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f65070v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float f65071w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f65072x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f65073y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f65074z;

    class a implements TPCheckboxCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f65075a;

        /* JADX INFO: renamed from: com.tplink.libbaseui.base.widget.colorbulb.light.LightBulbView$a$a, reason: collision with other inner class name */
        class RunnableC0402a implements Runnable {
            RunnableC0402a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LightBulbView.this.f65059d.setEnabled(true);
            }
        }

        a(Context context) {
            this.f65075a = context;
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (!z12 || LightBulbView.this.f65060e == null) {
                return;
            }
            LightBulbView.this.f65059d.setEnabled(false);
            LightBulbView.this.f65060e.R7(z11);
            h0.a(this.f65075a, 200L);
            LightBulbView.this.f65059d.postDelayed(new RunnableC0402a(), 800L);
        }
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            LightBulbView.this.f65064k = false;
            LightBulbView.this.f65058c.setRunning(false);
            LightBulbView.this.n();
            if (LightBulbView.this.f65066p != null) {
                LightBulbView.this.f65066p.setRunning(false);
            }
            if (LightBulbView.this.f65063i != null) {
                LightBulbView.this.f65063i.onAnimationCancel(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            LightBulbView.this.f65064k = false;
            LightBulbView.this.f65058c.setRunning(false);
            LightBulbView.this.n();
            if (LightBulbView.this.f65066p != null) {
                LightBulbView.this.f65066p.setRunning(false);
            }
            if (LightBulbView.this.f65063i != null) {
                LightBulbView.this.f65063i.onAnimationEnd(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (LightBulbView.this.f65063i != null) {
                LightBulbView.this.f65063i.onAnimationRepeat(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LightBulbView.this.f65064k = true;
            LightBulbView.this.f65058c.setRunning(true);
            LightBulbView.this.m();
            if (LightBulbView.this.f65066p != null) {
                LightBulbView.this.f65066p.setRunning(true);
            }
            if (LightBulbView.this.f65063i != null) {
                LightBulbView.this.f65063i.onAnimationStart(animator);
            }
        }
    }

    class c implements g<Long> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            int brightness = LightBulbView.this.f65058c.getBrightness();
            int iMin = brightness >= 1 ? Math.min(brightness, 100) : 1;
            if (iMin != LightBulbView.this.f65074z && LightBulbView.this.f65060e != null) {
                LightBulbView.this.f65060e.wc(iMin, LightBulbView.this.f65073y);
            }
            LightBulbView.this.f65074z = iMin;
            if (!LightBulbView.this.f65073y || LightBulbView.this.A == null) {
                return;
            }
            LightBulbView.this.A.dispose();
        }
    }

    public interface d {
        void R7(boolean z11);

        void b5(int i11);

        void wc(int i11, boolean z11);
    }

    public LightBulbView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        View view = this.f65068r;
        if (view != null) {
            view.setVisibility(0);
        }
        boolean zIsChecked = this.f65059d.isChecked();
        this.f65057b.setVisibility(0);
        this.f65056a.setImageResource(zIsChecked ? h.color_bulb_on_bottom : h.color_bulb_off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        boolean zIsChecked = this.f65059d.isChecked();
        View view = this.f65068r;
        if (view != null) {
            view.setAlpha(1.0f);
            this.f65068r.setVisibility(zIsChecked ? 0 : 4);
        }
        this.f65057b.setVisibility(zIsChecked ? 0 : 4);
        this.f65056a.setImageResource(zIsChecked ? h.color_bulb_on_bottom : h.color_bulb_off);
    }

    private void p(boolean z11, int i11, int i12) {
        this.f65061f = i11;
        this.f65059d.setChecked(z11);
        this.f65058c.setBrightness(z11, i11);
        this.f65057b.setVisibility(z11 ? 0 : 4);
    }

    private void r() {
        io.reactivex.disposables.b bVar = this.A;
        if (bVar != null) {
            bVar.dispose();
        }
        this.f65073y = false;
        this.f65074z = this.f65058c.getBrightness();
        this.A = q.c0(500L, 500L, TimeUnit.MILLISECONDS).R0(jf0.a.c()).M0(new c());
    }

    public int getBrightness() {
        return this.f65061f;
    }

    public boolean getOnStatus() {
        return this.f65059d.isChecked();
    }

    public void l(LightBgAnimView lightBgAnimView, @Nullable View view, SimpleTextSwitcher simpleTextSwitcher) {
        this.f65066p = lightBgAnimView;
        this.f65068r = view;
        this.f65067q = simpleTextSwitcher;
    }

    public void o() {
        ObjectAnimator objectAnimator = this.f65062g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f65062g = null;
        }
        this.f65066p = null;
        this.f65068r = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f65059d.isChecked()) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.f65070v = (int) motionEvent.getY();
            int measuredHeight = this.f65058c.getMeasuredHeight();
            this.f65072x = measuredHeight;
            this.f65071w = ((this.f65061f * 1.0f) * measuredHeight) / 100.0f;
            this.f65073y = false;
            r();
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.f65073y = true;
        } else if (action == 2) {
            int y11 = (int) ((((this.f65071w - ((int) (motionEvent.getY() - this.f65070v))) * 1.0f) * 100.0f) / this.f65072x);
            int iMin = y11 < 1 ? 1 : Math.min(y11, 100);
            this.f65058c.setBrightness(iMin);
            d dVar = this.f65060e;
            if (dVar != null) {
                dVar.b5(iMin);
                LightBgAnimView lightBgAnimView = this.f65066p;
                if (lightBgAnimView != null) {
                    lightBgAnimView.setBrightness(iMin);
                }
            }
        }
        return true;
    }

    public void q(boolean z11) {
        if (z11) {
            this.f65059d.setVisibility(0);
        } else {
            this.f65059d.setVisibility(8);
        }
    }

    @Keep
    public void setAnimValue(float f11) {
        this.f65058c.a(f11);
        LightBgAnimView lightBgAnimView = this.f65066p;
        if (lightBgAnimView != null) {
            lightBgAnimView.setAnimValueChange(f11);
        }
        View view = this.f65068r;
        if (view != null) {
            if (!this.f65059d.isChecked()) {
                f11 = 1.0f - f11;
            }
            view.setAlpha(f11);
        }
    }

    public void setOnBulbOperationListener(d dVar) {
        this.f65060e = dVar;
    }

    public void setStatusAndBrightness(boolean z11, int i11, int i12) {
        LightBgAnimView lightBgAnimView = this.f65066p;
        if (lightBgAnimView != null) {
            lightBgAnimView.setStatus(z11, i12, i11);
        }
        if (this.f65065o == z11 || this.f65069s) {
            this.f65069s = false;
            this.f65065o = z11;
            p(z11, i11, i12);
            SimpleTextSwitcher simpleTextSwitcher = this.f65067q;
            if (simpleTextSwitcher != null) {
                simpleTextSwitcher.a(z11, i11, false);
            }
            View view = this.f65068r;
            if (view != null) {
                view.setVisibility(z11 ? 0 : 4);
                return;
            }
            return;
        }
        this.f65069s = false;
        this.f65065o = z11;
        this.f65059d.setChecked(z11);
        if (this.f65064k) {
            qb0.a.e("bulb anim cancel");
            this.f65062g.cancel();
        }
        this.f65058c.setStatusAndBrightnessChange(z11, i11);
        SimpleTextSwitcher simpleTextSwitcher2 = this.f65067q;
        if (simpleTextSwitcher2 != null) {
            simpleTextSwitcher2.a(z11, i11, true);
        }
        this.f65062g.setDuration(800L);
        this.f65062g.start();
    }

    public LightBulbView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LightBulbView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65061f = 50;
        this.f65069s = true;
        this.f65073y = true;
        LayoutInflater.from(context).inflate(rz.g.view_light_bulb_layout, (ViewGroup) this, true);
        this.f65056a = (ImageView) findViewById(f.bottom_img);
        this.f65057b = (ImageView) findViewById(f.bulb_bottom_base_img);
        this.f65058c = (LightMaskView) findViewById(f.mask_view);
        TPCheckboxCompat tPCheckboxCompat = (TPCheckboxCompat) findViewById(f.bulb_switch);
        this.f65059d = tPCheckboxCompat;
        tPCheckboxCompat.setOnCheckedChangeListener(new a(context));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "animValue", 0.0f, 1.0f);
        this.f65062g = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f65062g.addListener(new b());
    }
}
