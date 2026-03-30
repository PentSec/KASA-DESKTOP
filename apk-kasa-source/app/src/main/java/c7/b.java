package c7;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: SmartUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Interpolator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f1705b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f1706c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static float f1707d = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f1708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f1709f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1710a;

    static {
        float fK = 1.0f / k(1.0f);
        f1708e = fK;
        f1709f = 1.0f - (fK * k(1.0f));
    }

    public b(int i11) {
        this.f1710a = i11;
    }

    public static boolean a(@NonNull View view, PointF pointF, boolean z11) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !f(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    Object tag = childAt.getTag(z6.a.srl_tag);
                    if ("fixed".equals(tag) || "fixed-top".equals(tag)) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zA = a(childAt, pointF, z11);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zA;
                }
            }
        }
        return z11 || view.canScrollVertically(-1);
    }

    public static boolean b(@NonNull View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        PointF pointF2 = new PointF();
        for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                Object tag = childAt.getTag(z6.a.srl_tag);
                if ("fixed".equals(tag) || "fixed-bottom".equals(tag)) {
                    return false;
                }
                pointF.offset(pointF2.x, pointF2.y);
                boolean zB = b(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return zB;
            }
        }
        return true;
    }

    public static int c(float f11) {
        return (int) ((f11 * f1707d) + 0.5f);
    }

    public static void d(View view, int i11) {
        if (view instanceof ScrollView) {
            ((ScrollView) view).fling(i11);
            return;
        }
        if (view instanceof AbsListView) {
            ((AbsListView) view).fling(i11);
            return;
        }
        if (view instanceof WebView) {
            ((WebView) view).flingScroll(0, i11);
        } else if (view instanceof NestedScrollView) {
            ((NestedScrollView) view).fling(i11);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).fling(0, i11);
        }
    }

    public static boolean e(View view) {
        return f(view) || (view instanceof ViewPager) || (view instanceof NestedScrollingParent);
    }

    public static boolean f(View view) {
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof ScrollingView) || (view instanceof WebView) || (view instanceof NestedScrollingChild);
    }

    public static boolean g(@NonNull View view, @NonNull View view2, float f11, float f12, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f11, f12};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f11;
        float scrollY = fArr[1] + (view.getScrollY() - view2.getTop());
        fArr[1] = scrollY;
        float f13 = fArr[0];
        boolean z11 = f13 >= 0.0f && scrollY >= 0.0f && f13 < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z11 && pointF != null) {
            pointF.set(fArr[0] - f11, fArr[1] - f12);
        }
        return z11;
    }

    public static int h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        view.measure(childMeasureSpec, i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public static float i(int i11) {
        return i11 / f1707d;
    }

    public static void j(@NonNull AbsListView absListView, int i11) {
        absListView.scrollListBy(i11);
    }

    private static float k(float f11) {
        float f12 = f11 * 8.0f;
        return f12 < 1.0f ? f12 - (1.0f - ((float) Math.exp(-f12))) : 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f12))) * 0.63212055f);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        if (this.f1710a == f1706c) {
            float f12 = 1.0f - f11;
            return 1.0f - (f12 * f12);
        }
        float fK = f1708e * k(f11);
        return fK > 0.0f ? fK + f1709f : fK;
    }
}
