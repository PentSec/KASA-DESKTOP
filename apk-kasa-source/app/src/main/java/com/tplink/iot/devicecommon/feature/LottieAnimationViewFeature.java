package com.tplink.iot.devicecommon.feature;

import androidx.annotation.RawRes;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import kotlin.Metadata;

/* JADX INFO: compiled from: LottieAnimationViewFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0019\b\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0007J\b\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LottieAnimationViewFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lkotlin/Function1;", "Lcom/airbnb/lottie/LottieAnimationView;", "Lpf0/j;", "setup", "f", "d", "e", "", AbstractAuthentication.cancel, "g", "onCreate", "onResume", "onPause", "onDestroy", "a", "Lcom/airbnb/lottie/LottieAnimationView;", "mLottieAnimationView", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/airbnb/lottie/LottieAnimationView;)V", "b", "Companion", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LottieAnimationViewFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LottieAnimationView mLottieAnimationView;

    /* JADX INFO: compiled from: LottieAnimationViewFeature.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J,\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\"\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007J \u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LottieAnimationViewFeature$Companion;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lkotlin/Function1;", "Lpf0/j;", "setup", "Lcom/tplink/iot/devicecommon/feature/LottieAnimationViewFeature;", "c", "", "rawAnimRes", "a", "", "assetName", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LottieAnimationViewFeature a(LifecycleOwner owner, LottieAnimationView lottieAnimationView, @RawRes final int rawAnimRes) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(lottieAnimationView, "lottieAnimationView");
            return new LottieAnimationViewFeature(owner, lottieAnimationView, null).f(new yf0.l<LottieAnimationView, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature$Companion$inject$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(LottieAnimationView lottieAnimationView2) {
                    invoke2(lottieAnimationView2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LottieAnimationView it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    it.setAnimation(rawAnimRes);
                }
            });
        }

        public final LottieAnimationViewFeature b(LifecycleOwner owner, LottieAnimationView lottieAnimationView, final String assetName) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(lottieAnimationView, "lottieAnimationView");
            kotlin.jvm.internal.j.h(assetName, "assetName");
            return new LottieAnimationViewFeature(owner, lottieAnimationView, null).f(new yf0.l<LottieAnimationView, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature$Companion$inject$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(LottieAnimationView lottieAnimationView2) {
                    invoke2(lottieAnimationView2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LottieAnimationView it) {
                    kotlin.jvm.internal.j.h(it, "it");
                    it.setAnimation(assetName);
                }
            });
        }

        public final LottieAnimationViewFeature c(LifecycleOwner owner, LottieAnimationView lottieAnimationView, yf0.l<? super LottieAnimationView, pf0.j> setup) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(lottieAnimationView, "lottieAnimationView");
            kotlin.jvm.internal.j.h(setup, "setup");
            return new LottieAnimationViewFeature(owner, lottieAnimationView, null).f(setup);
        }

        private Companion() {
        }
    }

    public /* synthetic */ LottieAnimationViewFeature(LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, lottieAnimationView);
    }

    public static final LottieAnimationViewFeature b(LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView, @RawRes int i11) {
        return INSTANCE.a(lifecycleOwner, lottieAnimationView, i11);
    }

    public static final LottieAnimationViewFeature c(LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView, String str) {
        return INSTANCE.b(lifecycleOwner, lottieAnimationView, str);
    }

    private final void d() {
        try {
            LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.q();
            lottieAnimationView.setVisibility(0);
        } catch (Exception unused) {
            qb0.a.f("Lottie", "Load local json lottie anim error.");
        }
    }

    private final void e() {
        LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
        if (!(lottieAnimationView.getVisibility() == 0) || lottieAnimationView.n()) {
            return;
        }
        lottieAnimationView.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LottieAnimationViewFeature f(yf0.l<? super LottieAnimationView, pf0.j> lVar) {
        lVar.invoke(this.mLottieAnimationView);
        return this;
    }

    private final void g(boolean z11) {
        if (z11) {
            this.mLottieAnimationView.h();
        } else {
            this.mLottieAnimationView.p();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        d();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        g(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        g(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        e();
    }

    private LottieAnimationViewFeature(LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView) {
        this.mLottieAnimationView = lottieAnimationView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
