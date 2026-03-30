package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugBindingAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aX\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002\u001a\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u001a\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "context", "", "animRes", "", "animDuration", "Lkotlin/Function1;", "Landroid/view/animation/Animation;", "Lpf0/j;", "doOnStart", "doOnEnd", "a", "Landroid/view/View;", "view", "", "visible", "c", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class DebugBindingAdaptersKt {
    private static final Animation a(Context context, @AnimRes int i11, long j11, yf0.l<? super Animation, pf0.j> lVar, yf0.l<? super Animation, pf0.j> lVar2) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i11);
        animationLoadAnimation.setDuration(j11);
        animationLoadAnimation.setAnimationListener(new a(lVar, lVar2));
        kotlin.jvm.internal.j.g(animationLoadAnimation, "loadAnimation(context, a…       }\n        })\n    }");
        return animationLoadAnimation;
    }

    static /* synthetic */ Animation b(Context context, int i11, long j11, yf0.l lVar, yf0.l lVar2, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            j11 = 300;
        }
        return a(context, i11, j11, (i12 & 8) != 0 ? null : lVar, (i12 & 16) != 0 ? null : lVar2);
    }

    @BindingAdapter({"translateVisibility"})
    public static final void c(final View view, boolean z11) {
        Animation animation;
        kotlin.jvm.internal.j.h(view, "view");
        Animation animation2 = view.getAnimation();
        if (!((animation2 == null || animation2.hasEnded()) ? false : true)) {
            if (z11 == (view.getVisibility() == 0)) {
                return;
            }
        }
        if (!z11 && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        if (z11) {
            Context context = view.getContext();
            kotlin.jvm.internal.j.g(context, "view.context");
            view.startAnimation(b(context, R.anim.slide_in_from_top, 0L, new yf0.l<Animation, pf0.j>() { // from class: com.tplink.iot.debug.floatingwindow.DebugBindingAdaptersKt$translateViewVisibility$animation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Animation animation3) {
                    invoke2(animation3);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animation animation3) {
                    view.setVisibility(0);
                }
            }, null, 20, null));
        } else {
            Context context2 = view.getContext();
            kotlin.jvm.internal.j.g(context2, "view.context");
            view.startAnimation(b(context2, R.anim.slide_out_to_bottom, 0L, null, new yf0.l<Animation, pf0.j>() { // from class: com.tplink.iot.debug.floatingwindow.DebugBindingAdaptersKt$translateViewVisibility$animation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Animation animation3) {
                    invoke2(animation3);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animation animation3) {
                    view.setVisibility(8);
                }
            }, 12, null));
        }
    }

    @BindingAdapter({"zoomVisibility"})
    public static final void d(final View view, boolean z11) {
        Animation animation;
        kotlin.jvm.internal.j.h(view, "view");
        Animation animation2 = view.getAnimation();
        if (!((animation2 == null || animation2.hasEnded()) ? false : true)) {
            if (z11 == (view.getVisibility() == 0)) {
                return;
            }
        }
        if (!z11 && (animation = view.getAnimation()) != null) {
            animation.cancel();
        }
        if (z11) {
            Context context = view.getContext();
            kotlin.jvm.internal.j.g(context, "view.context");
            view.startAnimation(b(context, R.anim.zoom_in, 0L, new yf0.l<Animation, pf0.j>() { // from class: com.tplink.iot.debug.floatingwindow.DebugBindingAdaptersKt$zoomViewVisibility$animation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Animation animation3) {
                    invoke2(animation3);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animation animation3) {
                    view.setVisibility(0);
                }
            }, null, 20, null));
        } else {
            Context context2 = view.getContext();
            kotlin.jvm.internal.j.g(context2, "view.context");
            view.startAnimation(b(context2, R.anim.zoom_out, 0L, null, new yf0.l<Animation, pf0.j>() { // from class: com.tplink.iot.debug.floatingwindow.DebugBindingAdaptersKt$zoomViewVisibility$animation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Animation animation3) {
                    invoke2(animation3);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animation animation3) {
                    view.setVisibility(8);
                }
            }, 12, null));
        }
    }

    /* JADX INFO: compiled from: DebugBindingAdapters.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/debug/floatingwindow/DebugBindingAdaptersKt$a", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "onAnimationRepeat", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ yf0.l<Animation, pf0.j> f38915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ yf0.l<Animation, pf0.j> f38916b;

        /* JADX WARN: Multi-variable type inference failed */
        a(yf0.l<? super Animation, pf0.j> lVar, yf0.l<? super Animation, pf0.j> lVar2) {
            this.f38915a = lVar;
            this.f38916b = lVar2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            yf0.l<Animation, pf0.j> lVar = this.f38916b;
            if (lVar != null) {
                lVar.invoke(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            yf0.l<Animation, pf0.j> lVar = this.f38915a;
            if (lVar != null) {
                lVar.invoke(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
