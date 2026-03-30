package com.tplink.libtpcontrols.wheelpicker;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.commit451.nativestackblur.NativeStackBlur;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class TPBlurAlertDialogForTest extends Fragment {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Bitmap f69417p0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f69405a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CharSequence f69406b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69408c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f69409d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f69410e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69411f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69412g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69413i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f69414k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69415o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f69416p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f69418q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f69419r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f69420s = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f69421v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f69422w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f69423x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f69424y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private LayoutInflater f69425z = null;
    private Activity A = null;
    private ImageView B = null;
    private ImageView H = null;
    private ImageView I = null;
    private TextView L = null;
    private TextView M = null;
    private TextView P = null;
    private TextView Q = null;
    private View W = null;
    private View X = null;
    private ImageView Y = null;
    private int Z = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f69407b1 = false;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            TPBlurAlertDialogForTest.this.Yc();
            TPBlurAlertDialogForTest.this.Wc();
            TPBlurAlertDialogForTest.this.f69424y.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    private void Vc() {
        ObjectAnimator objectAnimatorOfFloat;
        int iE = wb0.a.e(this.A);
        int iC = wb0.a.c(this.A);
        int height = this.X.getHeight();
        if (iE > 0) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.X, "translationY", 0.0f, (((iC - iE) - height) - wb0.a.a(this.A, 20.0f)) - this.X.getTop());
        } else {
            this.X.getLocationOnScreen(new int[2]);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.X, "translationY", -(((iC - height) / 2) - r0[1]), 0.0f);
        }
        objectAnimatorOfFloat.addListener(new b());
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69424y, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View decorView = this.W;
        if (decorView == null) {
            decorView = this.A.getWindow().getDecorView();
        }
        decorView.setDrawingCacheEnabled(true);
        if (!this.f69407b1) {
            decorView.buildDrawingCache();
        }
        Bitmap drawingCache = decorView.getDrawingCache();
        this.f69417p0 = drawingCache;
        cd(this.X, drawingCache, this.Y);
        decorView.setDrawingCacheEnabled(false);
        qb0.a.f("TPBlurAlertDialog", "Blur time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc(Bitmap bitmap) {
        Bitmap bitmap2 = this.f69417p0;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            Yc();
        } else {
            cd(this.X, bitmap, this.Y);
        }
    }

    private void cd(View view, Bitmap bitmap, ImageView imageView) {
        int iC = wb0.a.c(this.A) - bitmap.getHeight();
        int[] iArr = {0, i};
        view.getLocationOnScreen(iArr);
        int i11 = iArr[1] - iC;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iArr[0], i11, view.getWidth(), view.getHeight());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        imageView.setImageDrawable(new BitmapDrawable(getResources(), NativeStackBlur.process(bitmapCreateBitmap, 100)));
    }

    private void gd() {
        View view = this.f69424y;
        int i11 = i.dialog_title_tv;
        this.L = (TextView) view.findViewById(i11);
        this.M = (TextView) this.f69424y.findViewById(i11);
        this.P = (TextView) this.f69424y.findViewById(i.dialog_left_button_tv);
        this.Q = (TextView) this.f69424y.findViewById(i.dialog_right_button_tv);
        this.X = this.f69424y.findViewById(i.dialog_container_rl);
        this.Y = (ImageView) this.f69424y.findViewById(i.dialog_blur_bg_iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd() {
        int iE = wb0.a.e(this.A);
        if (iE != this.Z) {
            Vc();
            this.Z = iE;
        }
        qb0.a.f("TPBlurAlertDialog", "Visible height = " + wb0.a.e(this.A));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.A = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.f69425z == null) {
            this.f69425z = layoutInflater;
        }
        this.f69424y = layoutInflater.inflate(j.tpblur_alert_dialog_main, viewGroup, true);
        gd();
        ((ViewGroup) getActivity().getWindow().getDecorView()).addView(this.f69424y);
        this.f69424y.getViewTreeObserver().addOnPreDrawListener(new a());
        this.f69424y.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: l60.a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f81731a.jd();
            }
        });
        return this.f69424y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ((ViewGroup) this.A.getWindow().getDecorView()).removeView(this.f69424y);
        super.onDestroyView();
    }

    class b implements Animator.AnimatorListener {
        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TPBlurAlertDialogForTest tPBlurAlertDialogForTest = TPBlurAlertDialogForTest.this;
            tPBlurAlertDialogForTest.Zc(tPBlurAlertDialogForTest.f69417p0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
