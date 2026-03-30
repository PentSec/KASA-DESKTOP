package com.tplink.hellotp.features.onboarding.installguide.common;

import android.animation.Animator;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.airbnb.lottie.e;
import com.airbnb.lottie.o;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import qi.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CustomAnimationViewPagerFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19023s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19024v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    KasaLottieAnimationView f19025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    b f19026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f19027q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f19028r;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomAnimationViewPagerFragment.this.f19025o.q();
            CustomAnimationViewPagerFragment.this.f19025o.setVisibility(0);
        }
    }

    private class b implements Animator.AnimatorListener {

        class a implements o {
            a() {
            }

            @Override // com.airbnb.lottie.o
            public void a(@Nullable e eVar) {
                if (eVar == null) {
                    return;
                }
                CustomAnimationViewPagerFragment.this.f19025o.setComposition(eVar);
                CustomAnimationViewPagerFragment.this.f19025o.o(true);
                CustomAnimationViewPagerFragment.this.f19025o.q();
            }
        }

        private b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (CustomAnimationViewPagerFragment.this.getActivity() == null) {
                return;
            }
            e.b.a(CustomAnimationViewPagerFragment.this.getActivity(), CustomAnimationViewPagerFragment.this.f19028r, new a());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (CustomAnimationViewPagerFragment.this.getUserVisibleHint()) {
                return;
            }
            CustomAnimationViewPagerFragment.this.f19025o.h();
            CustomAnimationViewPagerFragment.this.f19025o.clearAnimation();
            CustomAnimationViewPagerFragment customAnimationViewPagerFragment = CustomAnimationViewPagerFragment.this;
            customAnimationViewPagerFragment.f19025o.s(customAnimationViewPagerFragment.f19026p);
        }

        /* synthetic */ b(CustomAnimationViewPagerFragment customAnimationViewPagerFragment, a aVar) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    static {
        String simpleName = CustomAnimationViewPagerFragment.class.getSimpleName();
        f19023s = simpleName + ".EXTRA_FIRST_ANIMATION_FILE";
        f19024v = simpleName + ".EXTRA_SECOND_LOOP_ANIMATION_FILE";
    }

    private void Sd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f19023s;
            if (arguments.containsKey(str)) {
                this.f19027q = getArguments().getString(str);
            }
            Bundle arguments2 = getArguments();
            String str2 = f19024v;
            if (arguments2.containsKey(str2)) {
                this.f19028r = getArguments().getString(str2);
            }
        }
    }

    public static CustomAnimationViewPagerFragment Wd(ti.b bVar, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f19023s, str);
        bundle.putString(f19024v, str2);
        f.b(bundle, bVar);
        CustomAnimationViewPagerFragment customAnimationViewPagerFragment = new CustomAnimationViewPagerFragment();
        customAnimationViewPagerFragment.setArguments(bundle);
        return customAnimationViewPagerFragment;
    }

    private void ce(boolean z11) {
        if (this.f19025o == null || TextUtils.isEmpty(this.f19027q) || TextUtils.isEmpty(this.f19028r)) {
            return;
        }
        if (!z11) {
            this.f19025o.setVisibility(4);
            this.f19025o.s(this.f19026p);
        } else {
            this.f19025o.setAnimation(this.f19027q);
            this.f19025o.o(false);
            this.f19025o.d(this.f19026p);
            new Handler().postDelayed(new a(), 100L);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd();
        this.f19025o = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19026p = new b(this, null);
        ce(true);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        ce(z11);
    }
}
