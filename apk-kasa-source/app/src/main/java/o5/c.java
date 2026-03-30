package o5;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import com.lzf.easyfloat.enums.SidePattern;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DefaultAnimator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J:\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J*\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J*\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u0016"}, d2 = {"Lo5/c;", "Lq5/c;", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "windowManager", "Lcom/lzf/easyfloat/enums/SidePattern;", "sidePattern", "", "isExit", "Landroid/animation/Animator;", "b", "Lkotlin/Triple;", "", "g", "e", "f", "d", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public class c implements q5.c {

    /* JADX INFO: compiled from: DefaultAnimator.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83934a;

        static {
            int[] iArr = new int[SidePattern.values().length];
            iArr[SidePattern.LEFT.ordinal()] = 1;
            iArr[SidePattern.RESULT_LEFT.ordinal()] = 2;
            iArr[SidePattern.RIGHT.ordinal()] = 3;
            iArr[SidePattern.RESULT_RIGHT.ordinal()] = 4;
            iArr[SidePattern.TOP.ordinal()] = 5;
            iArr[SidePattern.RESULT_TOP.ordinal()] = 6;
            iArr[SidePattern.BOTTOM.ordinal()] = 7;
            iArr[SidePattern.RESULT_BOTTOM.ordinal()] = 8;
            iArr[SidePattern.DEFAULT.ordinal()] = 9;
            iArr[SidePattern.AUTO_HORIZONTAL.ordinal()] = 10;
            iArr[SidePattern.RESULT_HORIZONTAL.ordinal()] = 11;
            iArr[SidePattern.AUTO_VERTICAL.ordinal()] = 12;
            iArr[SidePattern.RESULT_VERTICAL.ordinal()] = 13;
            f83934a = iArr;
        }
    }

    private final Animator b(final View view, final WindowManager.LayoutParams params, final WindowManager windowManager, SidePattern sidePattern, boolean isExit) {
        final Triple<Integer, Integer, Boolean> tripleG = g(view, params, windowManager, sidePattern);
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((isExit ? tripleG.getSecond() : tripleG.getFirst()).intValue(), (isExit ? tripleG.getFirst() : tripleG.getSecond()).intValue());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o5.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                c.c(tripleG, params, windowManager, view, valueAnimatorOfInt, valueAnimator);
            }
        });
        j.g(valueAnimatorOfInt, "ofInt(start, end).apply …}\n            }\n        }");
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(Triple triple, WindowManager.LayoutParams params, WindowManager windowManager, View view, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        j.h(triple, "$triple");
        j.h(params, "$params");
        j.h(windowManager, "$windowManager");
        j.h(view, "$view");
        try {
            Object animatedValue = valueAnimator2.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) animatedValue).intValue();
            if (((Boolean) triple.getThird()).booleanValue()) {
                params.x = iIntValue;
            } else {
                params.y = iIntValue;
            }
            windowManager.updateViewLayout(view, params);
        } catch (Exception unused) {
            valueAnimator.cancel();
        }
    }

    private final int e(View view, WindowManager.LayoutParams params) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (iArr[1] == params.y) {
            return t5.b.f89912a.n(view);
        }
        return 0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0032. Please report as an issue. */
    private final Triple<Integer, Integer, Boolean> g(View view, WindowManager.LayoutParams params, WindowManager windowManager, SidePattern sidePattern) {
        int i11;
        int i12;
        int bottom;
        int i13;
        int iE;
        int i14;
        int right;
        Rect rect = new Rect();
        windowManager.getDefaultDisplay().getRectSize(rect);
        int i15 = params.x;
        int right2 = rect.right - (view.getRight() + i15);
        int i16 = params.y;
        int bottom2 = rect.bottom - (view.getBottom() + i16);
        int iMin = Math.min(i15, right2);
        int iMin2 = Math.min(i16, bottom2);
        boolean z11 = false;
        switch (a.f83934a[sidePattern.ordinal()]) {
            case 1:
            case 2:
                i11 = params.x;
                i12 = -view.getRight();
                z11 = true;
                break;
            case 3:
            case 4:
                i11 = params.x;
                i12 = rect.right;
                z11 = true;
                break;
            case 5:
            case 6:
                i11 = params.y;
                bottom = view.getBottom();
                i12 = -bottom;
                break;
            case 7:
            case 8:
                i11 = params.y;
                i13 = rect.bottom;
                iE = e(view, params);
                i12 = iE + i13;
                break;
            case 9:
            case 10:
            case 11:
                i14 = params.x;
                if (i15 >= right2) {
                    i12 = rect.right;
                    i11 = i14;
                    z11 = true;
                } else {
                    right = view.getRight();
                    i12 = -right;
                    i11 = i14;
                    z11 = true;
                }
                break;
            case 12:
            case 13:
                i11 = params.y;
                if (i16 >= bottom2) {
                    i13 = rect.bottom;
                    iE = e(view, params);
                    i12 = iE + i13;
                } else {
                    bottom = view.getBottom();
                    i12 = -bottom;
                }
                break;
            default:
                if (iMin > iMin2) {
                    i11 = params.y;
                    if (i16 >= bottom2) {
                        i13 = rect.bottom;
                        iE = e(view, params);
                        i12 = iE + i13;
                    } else {
                        bottom = view.getBottom();
                        i12 = -bottom;
                    }
                } else {
                    i14 = params.x;
                    if (i15 >= right2) {
                        i12 = rect.right;
                        i11 = i14;
                        z11 = true;
                    } else {
                        right = view.getRight();
                        i12 = -right;
                        i11 = i14;
                        z11 = true;
                    }
                }
                break;
        }
        return new Triple<>(Integer.valueOf(i12), Integer.valueOf(i11), Boolean.valueOf(z11));
    }

    @Override // q5.c
    public Animator d(View view, WindowManager.LayoutParams params, WindowManager windowManager, SidePattern sidePattern) {
        j.h(view, "view");
        j.h(params, "params");
        j.h(windowManager, "windowManager");
        j.h(sidePattern, "sidePattern");
        return b(view, params, windowManager, sidePattern, true);
    }

    @Override // q5.c
    public Animator f(View view, WindowManager.LayoutParams params, WindowManager windowManager, SidePattern sidePattern) {
        j.h(view, "view");
        j.h(params, "params");
        j.h(windowManager, "windowManager");
        j.h(sidePattern, "sidePattern");
        return b(view, params, windowManager, sidePattern, false);
    }
}
