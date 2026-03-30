package com.tplink.libtpcontrols.bottomsheet;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;

/* JADX INFO: loaded from: classes6.dex */
public class TPBottomSheet extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f68629d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewGroup f68633i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f68626a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f68627b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f68628c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68630e = 2171169;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f68631f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f68632g = null;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            TPBottomSheet.this.Vc();
            TPBottomSheet.this.f68629d.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vc() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.3f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o50.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f83937a.Yc(valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    private void Wc() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.3f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o50.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f83938a.Zc(valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(ValueAnimator valueAnimator) {
        this.f68629d.setBackgroundColor(ColorUtils.setAlphaComponent(this.f68630e, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
        this.f68633i.setTranslationY((this.f68633i.getHeight() + wb0.a.e(this.f68627b)) * (1.0f - valueAnimator.getAnimatedFraction()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(ValueAnimator valueAnimator) {
        this.f68629d.setBackgroundColor(ColorUtils.setAlphaComponent(this.f68630e, (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f)));
        this.f68633i.setTranslationY((this.f68633i.getHeight() + wb0.a.e(this.f68627b)) * valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd() {
        getFragmentManager().popBackStack();
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd() {
        ((ViewGroup) this.f68627b.getWindow().getDecorView()).removeView(this.f68629d);
        this.f68633i.removeAllViews();
    }

    private void jd() {
        View view = this.f68632g;
        if (view == null) {
            throw new IllegalStateException("Custom View Not Set!!!");
        }
        this.f68633i.addView(view, -1, -2);
        this.f68629d.getViewTreeObserver().addOnPreDrawListener(new a());
    }

    public void dismiss() {
        if (this.f68626a) {
            return;
        }
        this.f68626a = true;
        new Handler().post(new Runnable() { // from class: o50.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f83935a.cd();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View getView() {
        return this.f68632g;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.bottom_sheet_rootview && this.f68631f) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f68627b = getActivity();
        if (bundle != null) {
            this.f68626a = bundle.getBoolean("EXTRA_DISMISSED");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f68628c = layoutInflater;
        View viewInflate = layoutInflater.inflate(j.bottom_sheet_container, viewGroup, true);
        this.f68629d = viewInflate;
        this.f68633i = (ViewGroup) viewInflate.findViewById(i.bottom_sheet_container);
        if (wb0.a.b(this.f68627b)) {
            ((RelativeLayout.LayoutParams) this.f68633i.getLayoutParams()).bottomMargin = wb0.a.e(this.f68627b);
        }
        this.f68629d.setOnClickListener(this);
        jd();
        ViewGroup viewGroup2 = (ViewGroup) getActivity().getWindow().getDecorView();
        viewGroup2.removeView(this.f68629d);
        viewGroup2.addView(this.f68629d);
        return this.f68629d;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Wc();
        this.f68629d.postDelayed(new Runnable() { // from class: o50.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f83936a.gd();
            }
        }, 300L);
        this.f68626a = true;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("EXTRA_DISMISSED", this.f68626a);
    }
}
