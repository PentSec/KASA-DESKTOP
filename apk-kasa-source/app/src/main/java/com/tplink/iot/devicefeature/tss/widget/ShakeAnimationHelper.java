package com.tplink.iot.devicefeature.tss.widget;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.tplink.iot.devicefeature.tss.widget.ShakeAnimation;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: ShakeAnimationHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0002J0\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimationHelper;", "", "Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation$Direction;", "direction", "Landroid/view/View;", "view", "", "translationDistanceInDp", "Lkotlin/Function1;", "Landroid/animation/ObjectAnimator;", "Lpf0/j;", "animatorConfig", "Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation;", "a", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ShakeAnimationHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ShakeAnimationHelper f39603a = new ShakeAnimationHelper();

    private ShakeAnimationHelper() {
    }

    private final ShakeAnimation a(ShakeAnimation.Direction direction, View view, float f11, l<? super ObjectAnimator, j> lVar) {
        ShakeAnimation shakeAnimation = new ShakeAnimation(view);
        shakeAnimation.f(f11);
        shakeAnimation.d(direction);
        shakeAnimation.e(true);
        if (lVar == null) {
            lVar = new l<ObjectAnimator, j>() { // from class: com.tplink.iot.devicefeature.tss.widget.ShakeAnimationHelper$createShakeAnimation$1$configuration$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(ObjectAnimator objectAnimator) {
                    invoke2(objectAnimator);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ObjectAnimator objectAnimator) {
                    kotlin.jvm.internal.j.h(objectAnimator, "$this$null");
                    objectAnimator.setDuration(1000L);
                    objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                }
            };
        }
        shakeAnimation.a(lVar);
        return shakeAnimation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShakeAnimation c(ShakeAnimationHelper shakeAnimationHelper, View view, float f11, l lVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = 32.0f;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return shakeAnimationHelper.b(view, f11, lVar);
    }

    public final ShakeAnimation b(View view, float f11, l<? super ObjectAnimator, j> lVar) {
        kotlin.jvm.internal.j.h(view, "view");
        return a(ShakeAnimation.Direction.VERTICAL_TOP, view, f11, lVar);
    }
}
