package com.tplink.iot.devicefeature.tss.widget;

import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import wb0.a;
import yf0.l;

/* JADX INFO: compiled from: ShakeAnimation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \b2\u00020\u0001:\u0002\u0007#B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\u0007\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006$"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation;", "", "Lpf0/j;", "c", "Lkotlin/Function1;", "Landroid/animation/ObjectAnimator;", "config", "a", "g", "", "distanceInDp", "f", "Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation$Direction;", "direction", "d", "", "value", "e", "Landroid/view/View;", "Landroid/view/View;", "mView", "b", "F", "mTranslationDistance", "", "I", "mRepeatCount", "Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation$Direction;", "mDirection", "Z", "mIsSplitStep", "Landroid/animation/ObjectAnimator;", "mAnimator", "<init>", "(Landroid/view/View;)V", "Direction", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ShakeAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View mView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mTranslationDistance;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mRepeatCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Direction mDirection;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSplitStep;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mAnimator;

    /* JADX INFO: compiled from: ShakeAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/widget/ShakeAnimation$Direction;", "", "(Ljava/lang/String;I)V", "VERTICAL_TOP", "VERTICAL_BOTTOM", "HORIZONTAL_LEFT", "HORIZONTAL_RIGHT", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Direction {
        VERTICAL_TOP,
        VERTICAL_BOTTOM,
        HORIZONTAL_LEFT,
        HORIZONTAL_RIGHT
    }

    /* JADX INFO: compiled from: ShakeAnimation.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39602a;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.VERTICAL_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.HORIZONTAL_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.VERTICAL_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Direction.HORIZONTAL_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39602a = iArr;
        }
    }

    public ShakeAnimation(View mView) {
        j.h(mView, "mView");
        this.mView = mView;
        this.mTranslationDistance = a.a(mView.getContext(), 16.0f);
        this.mRepeatCount = -1;
        this.mDirection = Direction.VERTICAL_TOP;
        this.mIsSplitStep = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(ShakeAnimation shakeAnimation, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = new l<ObjectAnimator, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.widget.ShakeAnimation$createAnimator$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ObjectAnimator objectAnimator) {
                    j.h(objectAnimator, "$this$null");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(ObjectAnimator objectAnimator) {
                    invoke2(objectAnimator);
                    return pf0.j.f86523a;
                }
            };
        }
        shakeAnimation.a(lVar);
    }

    private final void c() {
        if (this.mAnimator == null) {
            b(this, null, 1, null);
        }
    }

    public final void a(l<? super ObjectAnimator, pf0.j> config) {
        float f11;
        String str;
        j.h(config, "config");
        Direction direction = this.mDirection;
        int[] iArr = b.f39602a;
        int i11 = iArr[direction.ordinal()];
        if (i11 == 1 || i11 == 2) {
            f11 = -this.mTranslationDistance;
        } else {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            f11 = this.mTranslationDistance;
        }
        int i12 = iArr[this.mDirection.ordinal()];
        if (i12 == 1) {
            str = "translationY";
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                str = "translationY";
            }
            str = "translationX";
        }
        if (this.mIsSplitStep) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mView, str, 0.0f, f11);
            objectAnimatorOfFloat.setRepeatCount(this.mRepeatCount);
            objectAnimatorOfFloat.setRepeatMode(2);
            j.g(objectAnimatorOfFloat, "this");
            config.invoke(objectAnimatorOfFloat);
            this.mAnimator = objectAnimatorOfFloat;
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mView, str, 0.0f, f11, 0.0f);
        objectAnimatorOfFloat2.setRepeatCount(this.mRepeatCount);
        objectAnimatorOfFloat2.setRepeatMode(1);
        j.g(objectAnimatorOfFloat2, "this");
        config.invoke(objectAnimatorOfFloat2);
        this.mAnimator = objectAnimatorOfFloat2;
    }

    public final void d(Direction direction) {
        j.h(direction, "direction");
        this.mDirection = direction;
    }

    public final void e(boolean z11) {
        this.mIsSplitStep = z11;
    }

    public final void f(float f11) {
        this.mTranslationDistance = a.a(this.mView.getContext(), f11);
    }

    public final void g() {
        c();
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }
}
