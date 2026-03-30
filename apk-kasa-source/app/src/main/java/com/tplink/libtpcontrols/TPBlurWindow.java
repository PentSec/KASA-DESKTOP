package com.tplink.libtpcontrols;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.commit451.nativestackblur.NativeStackBlur;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class TPBlurWindow extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f68209a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f68210b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f68211c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RelativeLayout f68212d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LayoutInflater f68213e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f68214f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f68215g = 5.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68216i = 20.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FragmentManager f68217k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68218o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68219p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f68220q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f68221r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f68222s = 500;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            Bitmap drawingCache;
            if (TPBlurWindow.this.f68219p) {
                TPBlurWindow.this.kd();
            }
            if (TPBlurWindow.this.f68220q != null) {
                TPBlurWindow.this.f68221r.setPadding(0, (TPBlurWindow.this.f68209a.getHeight() - TPBlurWindow.this.f68220q.getHeight()) * 2, 0, 0);
                TPBlurWindow.this.f68220q.setDrawingCacheEnabled(true);
                TPBlurWindow.this.f68220q.buildDrawingCache();
                drawingCache = TPBlurWindow.this.f68220q.getDrawingCache();
            } else {
                View decorView = TPBlurWindow.this.f68214f.getWindow().getDecorView();
                decorView.setDrawingCacheEnabled(true);
                decorView.buildDrawingCache();
                drawingCache = decorView.getDrawingCache();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (TPBlurWindow.this.f68210b.getMeasuredWidth() / TPBlurWindow.this.f68215g), (int) (TPBlurWindow.this.f68210b.getMeasuredHeight() / TPBlurWindow.this.f68215g), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate((-TPBlurWindow.this.f68210b.getLeft()) / TPBlurWindow.this.f68215g, (-TPBlurWindow.this.f68210b.getTop()) / TPBlurWindow.this.f68215g);
            canvas.scale(1.0f / TPBlurWindow.this.f68215g, 1.0f / TPBlurWindow.this.f68215g);
            Paint paint = new Paint();
            paint.setFlags(2);
            canvas.drawBitmap(drawingCache, 0.0f, 0.0f, paint);
            TPBlurWindow.this.f68221r.setImageDrawable(new BitmapDrawable(TPBlurWindow.this.f68214f.getResources(), NativeStackBlur.process(bitmapCreateBitmap, (int) TPBlurWindow.this.f68216i)));
            TPBlurWindow.this.f68212d.getViewTreeObserver().removeOnPreDrawListener(this);
            if (TPBlurWindow.this.f68220q != null) {
                TPBlurWindow.this.f68220q.setDrawingCacheEnabled(false);
            } else {
                TPBlurWindow.this.f68214f.getWindow().getDecorView().setDrawingCacheEnabled(false);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kd() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f68211c, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
    }

    private Animation pd() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd() {
        this.f68217k.popBackStack();
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd() {
        ((ViewGroup) this.f68214f.getWindow().getDecorView()).removeView(this.f68211c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean sd(View view, int i11, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || i11 != 4) {
            return false;
        }
        dismiss();
        return false;
    }

    private void td() {
        if (this.f68209a == null) {
            return;
        }
        this.f68212d.getViewTreeObserver().addOnPreDrawListener(new a());
        this.f68211c.setFocusable(true);
        this.f68211c.setFocusableInTouchMode(true);
        this.f68211c.setOnKeyListener(new View.OnKeyListener() { // from class: com.tplink.libtpcontrols.v
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
                return this.f69402a.sd(view, i11, keyEvent);
            }
        });
    }

    public void dismiss() {
        if (this.f68218o) {
            return;
        }
        this.f68218o = true;
        new Handler().post(new Runnable() { // from class: com.tplink.libtpcontrols.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f69555a.qd();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f68214f = getActivity();
        if (bundle != null) {
            this.f68218o = bundle.getBoolean("EXTRA_DISMISSED");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.f68213e == null) {
            this.f68213e = layoutInflater;
        }
        td();
        if (this.f68211c != null) {
            ViewGroup viewGroup2 = (ViewGroup) getActivity().getWindow().getDecorView();
            viewGroup2.removeView(this.f68211c);
            viewGroup2.addView(this.f68211c);
        }
        return this.f68211c;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view;
        if (this.f68219p && (view = this.f68211c) != null) {
            view.startAnimation(pd());
        }
        View view2 = this.f68211c;
        if (view2 != null) {
            view2.postDelayed(new Runnable() { // from class: com.tplink.libtpcontrols.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f69404a.rd();
                }
            }, this.f68222s);
        }
        this.f68218o = true;
        super.onDestroyView();
    }
}
