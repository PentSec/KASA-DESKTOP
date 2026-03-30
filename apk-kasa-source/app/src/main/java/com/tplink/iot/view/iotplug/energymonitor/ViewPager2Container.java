package com.tplink.iot.view.iotplug.energymonitor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewPager2Container.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J \u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/ViewPager2Container;", "Landroid/widget/RelativeLayout;", "", "endX", "disX", "disY", "Lpf0/j;", "a", "endY", "b", "onFinishInflate", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "Landroidx/viewpager2/widget/ViewPager2;", "Landroidx/viewpager2/widget/ViewPager2;", "mViewPager2", "Z", "disallowParentInterceptDownEvent", "c", "I", "startX", "d", "startY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ViewPager2Container extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ViewPager2 mViewPager2;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean disallowParentInterceptDownEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int startX;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int startY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f51245e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewPager2Container(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void a(int i11, int i12, int i13) {
        ViewPager2 viewPager2 = this.mViewPager2;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return;
        }
        if (i12 <= i13) {
            if (i13 > i12) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            }
            return;
        }
        ViewPager2 viewPager22 = this.mViewPager2;
        Integer numValueOf = viewPager22 != null ? Integer.valueOf(viewPager22.getCurrentItem()) : null;
        ViewPager2 viewPager23 = this.mViewPager2;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        kotlin.jvm.internal.j.e(adapter);
        int itemCount = adapter.getItemCount();
        if (n00.a.d(getContext())) {
            if (numValueOf != null && numValueOf.intValue() == 0 && i11 - this.startX < 0) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            } else {
                getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || i11 - this.startX <= 0);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 0 && i11 - this.startX > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || i11 - this.startX >= 0);
        }
    }

    private final void b(int i11, int i12, int i13) {
        ViewPager2 viewPager2 = this.mViewPager2;
        if ((viewPager2 != null ? viewPager2.getAdapter() : null) == null) {
            return;
        }
        ViewPager2 viewPager22 = this.mViewPager2;
        Integer numValueOf = viewPager22 != null ? Integer.valueOf(viewPager22.getCurrentItem()) : null;
        ViewPager2 viewPager23 = this.mViewPager2;
        RecyclerView.Adapter adapter = viewPager23 != null ? viewPager23.getAdapter() : null;
        kotlin.jvm.internal.j.e(adapter);
        int itemCount = adapter.getItemCount();
        if (i13 <= i12) {
            if (i12 > i13) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else if (numValueOf != null && numValueOf.intValue() == 0 && i11 - this.startY > 0) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || i11 - this.startY >= 0);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt instanceof ViewPager2) {
                this.mViewPager2 = (ViewPager2) childAt;
                break;
            }
            i11++;
        }
        if (this.mViewPager2 == null) {
            throw new IllegalStateException("The root child of ViewPager2Container must contains a ViewPager2");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.j.h(r7, r0)
            androidx.viewpager2.widget.ViewPager2 r0 = r6.mViewPager2
            kotlin.jvm.internal.j.e(r0)
            boolean r0 = r0.isUserInputEnabled()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L33
            androidx.viewpager2.widget.ViewPager2 r0 = r6.mViewPager2
            r3 = 0
            if (r0 == 0) goto L1c
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
            goto L1d
        L1c:
            r0 = r3
        L1d:
            if (r0 == 0) goto L31
            androidx.viewpager2.widget.ViewPager2 r0 = r6.mViewPager2
            if (r0 == 0) goto L27
            androidx.recyclerview.widget.RecyclerView$Adapter r3 = r0.getAdapter()
        L27:
            kotlin.jvm.internal.j.e(r3)
            int r0 = r3.getItemCount()
            if (r0 > r2) goto L31
            goto L33
        L31:
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            if (r0 == 0) goto L3b
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        L3b:
            int r0 = r7.getAction()
            if (r0 == 0) goto L8a
            if (r0 == r2) goto L82
            r3 = 2
            if (r0 == r3) goto L4a
            r2 = 3
            if (r0 == r2) goto L82
            goto La2
        L4a:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            int r3 = r6.startX
            int r3 = r0 - r3
            int r3 = java.lang.Math.abs(r3)
            int r4 = r6.startY
            int r4 = r1 - r4
            int r4 = java.lang.Math.abs(r4)
            androidx.viewpager2.widget.ViewPager2 r5 = r6.mViewPager2
            kotlin.jvm.internal.j.e(r5)
            int r5 = r5.getOrientation()
            if (r5 != r2) goto L73
            r6.b(r1, r3, r4)
            goto La2
        L73:
            androidx.viewpager2.widget.ViewPager2 r1 = r6.mViewPager2
            kotlin.jvm.internal.j.e(r1)
            int r1 = r1.getOrientation()
            if (r1 != 0) goto La2
            r6.a(r0, r3, r4)
            goto La2
        L82:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto La2
        L8a:
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.startX = r0
            float r0 = r7.getY()
            int r0 = (int) r0
            r6.startY = r0
            android.view.ViewParent r0 = r6.getParent()
            boolean r1 = r6.disallowParentInterceptDownEvent
            r1 = r1 ^ r2
            r0.requestDisallowInterceptTouchEvent(r1)
        La2:
            boolean r7 = super.onInterceptTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.ViewPager2Container.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewPager2Container(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2Container(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f51245e = new LinkedHashMap();
        this.disallowParentInterceptDownEvent = true;
    }

    public /* synthetic */ ViewPager2Container(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
