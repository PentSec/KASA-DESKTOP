package com.tplink.iot.Utils;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: PlugAnimationUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class o0 {
    public static void a(View view) {
        view.setVisibility(0);
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_in_from_bottom));
    }

    public static void b(View view) {
        view.setVisibility(0);
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_in_from_top));
    }

    public static void c(View view) {
        if (view == null || view.getContext() == null) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_out_to_top);
        view.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new a(view));
    }

    public static void d(View view) {
        if (view == null || view.getContext() == null) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), R.anim.slide_out_to_bottom);
        view.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new b(view));
    }

    /* JADX INFO: compiled from: PlugAnimationUtils.java */
    class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23548a;

        a(View view) {
            this.f23548a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f23548a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: PlugAnimationUtils.java */
    class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23549a;

        b(View view) {
            this.f23549a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f23549a.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
