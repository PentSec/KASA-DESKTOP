package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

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
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeCustomAnimationViewPagerFragment extends SmartModeGuideStaticFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f13761s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f13762v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    KasaLottieAnimationView f13763k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    b f13764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f13765p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f13766q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f13767r;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartModeCustomAnimationViewPagerFragment.this.f13767r = true;
            SmartModeCustomAnimationViewPagerFragment.this.f13763k.q();
            SmartModeCustomAnimationViewPagerFragment.this.f13763k.setVisibility(0);
        }
    }

    private class b implements Animator.AnimatorListener {

        class a implements o {

            /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeCustomAnimationViewPagerFragment$b$a$a, reason: collision with other inner class name */
            class RunnableC0255a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f13771a;

                RunnableC0255a(e eVar) {
                    this.f13771a = eVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.setComposition(this.f13771a);
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.o(false);
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.q();
                }
            }

            a() {
            }

            @Override // com.airbnb.lottie.o
            public void a(@Nullable e eVar) {
                if (eVar == null) {
                    return;
                }
                new Handler().postDelayed(new RunnableC0255a(eVar), 100L);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeCustomAnimationViewPagerFragment$b$b, reason: collision with other inner class name */
        class C0256b implements o {

            /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeCustomAnimationViewPagerFragment$b$b$a */
            class a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e f13774a;

                a(e eVar) {
                    this.f13774a = eVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.setComposition(this.f13774a);
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.o(false);
                    SmartModeCustomAnimationViewPagerFragment.this.f13763k.q();
                }
            }

            C0256b() {
            }

            @Override // com.airbnb.lottie.o
            public void a(@Nullable e eVar) {
                if (eVar == null) {
                    return;
                }
                new Handler().postDelayed(new a(eVar), 100L);
            }
        }

        private b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (SmartModeCustomAnimationViewPagerFragment.this.getActivity() == null) {
                return;
            }
            if (SmartModeCustomAnimationViewPagerFragment.this.f13767r) {
                SmartModeCustomAnimationViewPagerFragment.this.f13767r = false;
                e.b.a(SmartModeCustomAnimationViewPagerFragment.this.getActivity(), SmartModeCustomAnimationViewPagerFragment.this.f13766q, new a());
            } else {
                SmartModeCustomAnimationViewPagerFragment.this.f13767r = true;
                e.b.a(SmartModeCustomAnimationViewPagerFragment.this.getActivity(), SmartModeCustomAnimationViewPagerFragment.this.f13765p, new C0256b());
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (SmartModeCustomAnimationViewPagerFragment.this.getUserVisibleHint()) {
                return;
            }
            SmartModeCustomAnimationViewPagerFragment.this.f13763k.h();
            SmartModeCustomAnimationViewPagerFragment.this.f13763k.clearAnimation();
            SmartModeCustomAnimationViewPagerFragment smartModeCustomAnimationViewPagerFragment = SmartModeCustomAnimationViewPagerFragment.this;
            smartModeCustomAnimationViewPagerFragment.f13763k.s(smartModeCustomAnimationViewPagerFragment.f13764o);
        }

        /* synthetic */ b(SmartModeCustomAnimationViewPagerFragment smartModeCustomAnimationViewPagerFragment, a aVar) {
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
        String simpleName = SmartModeCustomAnimationViewPagerFragment.class.getSimpleName();
        f13761s = simpleName + ".EXTRA_FIRST_ANIMATION_FILE";
        f13762v = simpleName + ".EXTRA_SECOND_LOOP_ANIMATION_FILE";
    }

    public static SmartModeCustomAnimationViewPagerFragment Sd(SmartModeGuidePagerViewModel smartModeGuidePagerViewModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_PAGER_VIEW_MODEL", smartModeGuidePagerViewModel);
        SmartModeCustomAnimationViewPagerFragment smartModeCustomAnimationViewPagerFragment = new SmartModeCustomAnimationViewPagerFragment();
        smartModeCustomAnimationViewPagerFragment.setArguments(bundle);
        return smartModeCustomAnimationViewPagerFragment;
    }

    private void Wd(boolean z11) {
        if (this.f13763k == null || TextUtils.isEmpty(this.f13765p) || TextUtils.isEmpty(this.f13766q)) {
            return;
        }
        if (!z11) {
            this.f13763k.setVisibility(4);
            this.f13763k.s(this.f13764o);
        } else {
            this.f13763k.setAnimation(this.f13765p);
            this.f13763k.o(false);
            this.f13763k.d(this.f13764o);
            new Handler().postDelayed(new a(), 100L);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideStaticFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideStaticFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f13765p = this.f13802g.getFirstAnimationPath();
        this.f13766q = this.f13802g.getSecondAnimationPath();
        this.f13763k = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f13764o = new b(this, null);
        Wd(true);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        Wd(z11);
    }
}
