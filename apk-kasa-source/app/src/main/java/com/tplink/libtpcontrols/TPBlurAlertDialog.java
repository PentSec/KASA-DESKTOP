package com.tplink.libtpcontrols;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.andexert.library.RippleView;
import com.commit451.nativestackblur.NativeStackBlur;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class TPBlurAlertDialog extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f68179a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f68180b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68183c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68184d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f68185e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68186f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68187g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68188i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f68190k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68191o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68192p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f68195q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68196r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68197s = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f68198v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f68200w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LayoutInflater f68201x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Activity f68203y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f68205z = null;
    private TextView A = null;
    private TextView B = null;
    private TextView H = null;
    private View I = null;
    private View L = null;
    private ImageView M = null;
    private int P = 0;
    private int Q = BR.onBoardingViewModel;
    private View W = null;
    private LinearLayout X = null;
    private boolean Y = true;
    private RippleView Z = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private RippleView f68193p0 = null;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f68181b1 = true;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private Bitmap f68189i1 = null;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f68194p1 = true;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private boolean f68199v1 = true;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private boolean f68202x1 = false;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f68204y1 = false;
    private boolean M1 = false;
    private boolean V1 = true;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f68182b2 = true;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            TPBlurAlertDialog.this.pd();
            TPBlurAlertDialog.this.gd();
            TPBlurAlertDialog.this.f68200w.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(int i11) {
        qd(-i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Cd(View view, int i11, KeyEvent keyEvent) {
        return this.V1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed() {
        int iE = wb0.a.e(this.f68203y);
        if (iE != this.P) {
            cd();
            this.P = iE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd() {
        this.f68200w.startAnimation(sd());
        ((ViewGroup) this.f68203y.getWindow().getDecorView()).removeView(this.f68200w);
    }

    private void cd() {
        final int i11;
        ObjectAnimator objectAnimatorOfFloat;
        int iE = wb0.a.e(this.f68203y);
        int iC = wb0.a.c(this.f68203y);
        int height = this.L.getHeight();
        if (iE > 0) {
            int iA = ((iC - iE) - height) - wb0.a.a(this.f68203y, 20.0f);
            int i12 = (iC - height) / 2;
            if (iA > i12) {
                iA = i12;
            }
            int[] iArr = new int[2];
            this.L.getLocationOnScreen(iArr);
            i11 = iA - iArr[1];
            if (this.f68182b2) {
                this.L.setTranslationY(i11);
                this.f68182b2 = false;
                this.L.post(new Runnable() { // from class: com.tplink.libtpcontrols.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f69399a.Ad(i11);
                    }
                });
                return;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.L, "translationY", 0.0f, i11);
        } else {
            int[] iArr2 = new int[2];
            this.L.getLocationOnScreen(iArr2);
            i11 = ((iC - height) / 2) - iArr2[1];
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.L, "translationY", -i11, 0.0f);
            objectAnimatorOfFloat.setStartDelay(50L);
        }
        objectAnimatorOfFloat.addListener(new b(i11));
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f68200w, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
    }

    private void jd() {
        if (this.f68205z.getVisibility() == 0 && 8 == this.A.getVisibility() && this.f68188i == -1) {
            this.f68205z.setPadding(wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 23.0f), wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 19.0f));
        }
        if (this.f68205z.getVisibility() == 0 && this.A.getVisibility() == 0 && this.f68188i == -1) {
            this.f68205z.setPadding(wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 14.0f));
            this.A.setPadding(wb0.a.a(this.f68203y, 15.0f), 0, wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 14.0f));
        }
        if (8 == this.f68205z.getVisibility() && this.A.getVisibility() == 0 && this.f68188i == -1) {
            this.A.setPadding(wb0.a.a(this.f68203y, 15.0f), wb0.a.a(this.f68203y, 29.0f), wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 29.0f));
        }
        if (this.f68205z.getVisibility() == 0 && 8 == this.A.getVisibility() && this.f68188i != -1) {
            this.f68205z.setPadding(wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 23.0f), wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 19.0f));
            this.X.setPadding(0, 0, 0, wb0.a.a(this.f68203y, 19.0f));
        }
        if (8 == this.f68205z.getVisibility() && this.A.getVisibility() == 0 && this.f68188i != -1) {
            this.A.setPadding(wb0.a.a(this.f68203y, 15.0f), wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 15.0f), wb0.a.a(this.f68203y, 19.0f));
            this.X.setPadding(0, 0, 0, wb0.a.a(this.f68203y, 19.0f));
        }
        if (this.f68205z.getVisibility() == 0 && this.A.getVisibility() == 0 && this.f68188i != -1) {
            this.f68205z.setPadding(wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 35.0f), wb0.a.a(this.f68203y, 14.0f));
            this.A.setPadding(wb0.a.a(this.f68203y, 15.0f), 0, wb0.a.a(this.f68203y, 18.0f), wb0.a.a(this.f68203y, 14.0f));
            this.X.setPadding(0, 0, 0, wb0.a.a(this.f68203y, 19.0f));
        }
        if (8 == this.f68205z.getVisibility() && 8 == this.A.getVisibility() && this.f68188i != -1) {
            this.X.setPadding(0, wb0.a.a(this.f68203y, 19.0f), 0, wb0.a.a(this.f68203y, 19.0f));
        }
    }

    private void kd() {
        if (TextUtils.isEmpty(this.f68180b)) {
            int i11 = this.f68183c;
            if (i11 != -1) {
                this.f68205z.setText(i11);
            } else {
                this.f68205z.setVisibility(8);
            }
        } else {
            this.f68205z.setText(this.f68180b);
        }
        if (TextUtils.isEmpty(this.f68185e)) {
            int i12 = this.f68186f;
            if (i12 != -1) {
                this.A.setText(i12);
            } else {
                this.A.setVisibility(8);
            }
        } else {
            this.A.setText(this.f68185e);
        }
        if (this.M1) {
            this.Z.setVisibility(0);
            if (TextUtils.isEmpty(this.f68195q)) {
                int i13 = this.f68191o;
                if (i13 != -1) {
                    this.H.setText(i13);
                }
            } else {
                this.H.setText(this.f68195q);
            }
            int i14 = this.f68192p;
            if (i14 != -1) {
                this.H.setTextColor(ContextCompat.getColorStateList(this.f68203y, i14));
            }
        } else {
            this.Z.setVisibility(8);
            this.W.setVisibility(8);
        }
        if (this.f68204y1) {
            this.f68193p0.setVisibility(0);
            if (TextUtils.isEmpty(this.f68198v)) {
                int i15 = this.f68196r;
                if (i15 != -1) {
                    this.B.setText(i15);
                }
            } else {
                this.B.setText(this.f68198v);
            }
            int i16 = this.f68197s;
            if (i16 != -1) {
                this.B.setTextColor(ContextCompat.getColorStateList(this.f68203y, i16));
            }
        } else {
            this.f68193p0.setVisibility(8);
            this.W.setVisibility(8);
        }
        int i17 = this.f68184d;
        if (i17 != -1) {
            this.f68205z.setTextColor(ContextCompat.getColorStateList(this.f68203y, i17));
        }
        int i18 = this.f68187g;
        if (i18 != -1) {
            this.A.setTextColor(ContextCompat.getColorStateList(this.f68203y, i18));
        }
        View view = this.f68190k;
        if (view != null) {
            this.X.addView(view);
        } else {
            int i19 = this.f68188i;
            if (i19 != -1) {
                this.f68201x.inflate(i19, (ViewGroup) this.X, true);
                this.f68190k = this.X.getChildAt(0);
            }
        }
        this.f68200w.setOnKeyListener(new View.OnKeyListener() { // from class: com.tplink.libtpcontrols.t
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i21, KeyEvent keyEvent) {
                return this.f69234a.Cd(view2, i21, keyEvent);
            }
        });
        jd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd() {
        qd(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qd(int i11) {
        rd(this.L, this.f68189i1, this.M, i11);
    }

    private void rd(View view, Bitmap bitmap, ImageView imageView, int i11) {
        if (bitmap == null) {
            return;
        }
        try {
            int iC = wb0.a.c(this.f68203y) - bitmap.getHeight();
            int[] iArr = {0, i};
            view.getLocationOnScreen(iArr);
            int i12 = iArr[1] - iC;
            int i13 = i12 - i11;
            iArr[1] = i13;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iArr[0], i13, view.getWidth(), view.getHeight());
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setFlags(2);
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            imageView.setImageDrawable(new BitmapDrawable(this.f68203y.getResources(), NativeStackBlur.process(bitmapCreateBitmap, this.Q)));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private Animation sd() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    private void ud() {
        View decorView = this.I;
        if (decorView == null) {
            decorView = this.f68203y.getWindow().getDecorView();
        }
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        this.f68189i1 = decorView.getDrawingCache();
    }

    private void yd() {
        Bitmap bitmap = this.f68189i1;
        if (bitmap == null || bitmap.isRecycled()) {
            ud();
        }
        this.f68205z = (TextView) this.f68200w.findViewById(i.dialog_title_tv);
        this.A = (TextView) this.f68200w.findViewById(i.dialog_message_tv);
        TextView textView = (TextView) this.f68200w.findViewById(i.dialog_left_button_tv);
        this.B = textView;
        textView.setOnClickListener(this);
        this.B.setEnabled(this.f68199v1);
        TextView textView2 = (TextView) this.f68200w.findViewById(i.dialog_right_button_tv);
        this.H = textView2;
        textView2.setOnClickListener(this);
        this.H.setEnabled(this.f68194p1);
        this.L = this.f68200w.findViewById(i.dialog_container_rl);
        this.W = this.f68200w.findViewById(i.dialog_button_divider);
        this.M = (ImageView) this.f68200w.findViewById(i.dialog_blur_bg_iv);
        this.X = (LinearLayout) this.f68200w.findViewById(i.dialog_customer_view_container_ll);
        RippleView rippleView = (RippleView) this.f68200w.findViewById(i.dialog_positive_button_container_rv);
        this.Z = rippleView;
        rippleView.setEnabled(this.f68194p1);
        RippleView rippleView2 = (RippleView) this.f68200w.findViewById(i.dialog_negative_button_container_rv);
        this.f68193p0 = rippleView2;
        rippleView2.setEnabled(this.f68199v1);
        this.f68200w.setOnClickListener(this);
        kd();
    }

    public void dismiss() {
        td(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.blur_alert_dialog_root_view && this.Y) {
            dismiss();
        }
        view.getId();
        view.getId();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f68203y = getActivity();
        if (bundle != null) {
            this.f68181b1 = bundle.getBoolean("EXTRA_DISMISSED");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.f68201x == null) {
            this.f68201x = layoutInflater;
        }
        this.f68200w = layoutInflater.inflate(j.tpblur_alert_dialog_main, viewGroup, true);
        yd();
        ((ViewGroup) getActivity().getWindow().getDecorView()).addView(this.f68200w);
        this.f68200w.getViewTreeObserver().addOnPreDrawListener(new a());
        this.f68200w.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tplink.libtpcontrols.q
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f69107a.Ed();
            }
        });
        return this.f68200w;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        wb0.a.g(this.f68203y);
        if (this.f68202x1) {
            this.f68200w.postDelayed(new Runnable() { // from class: com.tplink.libtpcontrols.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f69109a.Gd();
                }
            }, 200L);
        } else {
            ((ViewGroup) this.f68203y.getWindow().getDecorView()).removeView(this.f68200w);
        }
        this.f68181b1 = true;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("EXTRA_DISMISSED", this.f68181b1);
    }

    public void td(boolean z11) {
        this.f68202x1 = z11;
        if (this.f68181b1) {
            return;
        }
        this.f68181b1 = true;
        new Handler().post(new Runnable() { // from class: com.tplink.libtpcontrols.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f69134a.Dd();
            }
        });
    }

    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f68207a;

        b(int i11) {
            this.f68207a = i11;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            TPBlurAlertDialog.this.qd(-this.f68207a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPBlurAlertDialog.this.qd(-this.f68207a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(TPBlurAlertDialog.this.M, AppEnvironment.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
