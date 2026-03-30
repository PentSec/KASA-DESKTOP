package com.tplink.libtpcontrols.recycleviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.n;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerViewPager extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerViewPagerAdapter<?> f69111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f69112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f69113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f69114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<c> f69115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69117g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f69118i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f69119k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f69120o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f69121p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    View f69122q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f69123r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f69124s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f69125v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f69126w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f69127x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f69128y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f69129z;

    class a extends LinearSmoothScroller {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i11) {
            if (getLayoutManager() == null) {
                return null;
            }
            return ((LinearLayoutManager) getLayoutManager()).computeScrollVectorForPosition(i11);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            if (getLayoutManager() == null) {
                return;
            }
            int iCalculateDxToMakeVisible = calculateDxToMakeVisible(view, getHorizontalSnapPreference());
            int iCalculateDyToMakeVisible = calculateDyToMakeVisible(view, getVerticalSnapPreference());
            int leftDecorationWidth = iCalculateDxToMakeVisible > 0 ? iCalculateDxToMakeVisible - getLayoutManager().getLeftDecorationWidth(view) : iCalculateDxToMakeVisible + getLayoutManager().getRightDecorationWidth(view);
            int topDecorationHeight = iCalculateDyToMakeVisible > 0 ? iCalculateDyToMakeVisible - getLayoutManager().getTopDecorationHeight(view) : iCalculateDyToMakeVisible + getLayoutManager().getBottomDecorationHeight(view);
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((leftDecorationWidth * leftDecorationWidth) + (topDecorationHeight * topDecorationHeight)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(-leftDecorationWidth, -topDecorationHeight, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerViewPager.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (RecyclerViewPager.this.f69116f < 0 || RecyclerViewPager.this.f69116f >= RecyclerViewPager.this.f69111a.getItemCount() || RecyclerViewPager.this.f69115e == null) {
                return;
            }
            for (c cVar : RecyclerViewPager.this.f69115e) {
                if (cVar != null) {
                    cVar.a(RecyclerViewPager.this.f69117g, RecyclerViewPager.this.getCurrentPosition());
                }
            }
        }
    }

    public interface c {
        void a(int i11, int i12);
    }

    public RecyclerViewPager(Context context) {
        this(context, null);
    }

    private int h(int i11, int i12) {
        if (i11 == 0) {
            return 0;
        }
        return (int) (((double) (i11 > 0 ? 1 : -1)) * Math.ceil((((i11 * r0) * this.f69113c) / i12) - this.f69112b));
    }

    private void i(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.RecyclerViewPager, i11, 0);
        this.f69113c = typedArrayObtainStyledAttributes.getFloat(n.RecyclerViewPager_rvp_flingFactor, 0.15f);
        this.f69112b = typedArrayObtainStyledAttributes.getFloat(n.RecyclerViewPager_rvp_triggerOffset, 0.25f);
        this.f69118i = typedArrayObtainStyledAttributes.getBoolean(n.RecyclerViewPager_rvp_singlePageFling, this.f69118i);
        typedArrayObtainStyledAttributes.recycle();
    }

    private int j(int i11, int i12) {
        if (i11 < 0) {
            return 0;
        }
        return i11 >= i12 ? i12 - 1 : i11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f69127x = getLayoutManager().canScrollHorizontally() ? d60.a.b(this) : d60.a.d(this);
            qb0.a.d("@", "mPositionOnTouchDown:" + this.f69127x);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void e(int r7) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.recycleviewpager.RecyclerViewPager.e(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void f(int r6) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.recycleviewpager.RecyclerViewPager.f(int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i11, int i12) {
        float f11 = this.f69113c;
        boolean zFling = super.fling((int) (i11 * f11), (int) (i12 * f11));
        if (zFling) {
            if (getLayoutManager().canScrollHorizontally()) {
                e(i11);
            } else {
                f(i12);
            }
        }
        qb0.a.d("@", "velocityX:" + i11);
        qb0.a.d("@", "velocityY:" + i12);
        return zFling;
    }

    @NonNull
    protected RecyclerViewPagerAdapter g(RecyclerView.Adapter adapter) {
        return adapter instanceof RecyclerViewPagerAdapter ? (RecyclerViewPagerAdapter) adapter : new RecyclerViewPagerAdapter(this, adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.Adapter getAdapter() {
        RecyclerViewPagerAdapter<?> recyclerViewPagerAdapter = this.f69111a;
        if (recyclerViewPagerAdapter != null) {
            return recyclerViewPagerAdapter.f69133b;
        }
        return null;
    }

    public int getCurrentPosition() {
        int iB = getLayoutManager().canScrollHorizontally() ? d60.a.b(this) : d60.a.d(this);
        return iB < 0 ? this.f69116f : iB;
    }

    public float getFlingFactor() {
        return this.f69113c;
    }

    public float getTriggerOffset() {
        return this.f69112b;
    }

    public RecyclerViewPagerAdapter getWrapperAdapter() {
        return this.f69111a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        try {
            Field declaredField = parcelable.getClass().getDeclaredField("mLayoutState");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(parcelable);
            Field declaredField2 = obj.getClass().getDeclaredField("mAnchorOffset");
            Field declaredField3 = obj.getClass().getDeclaredField("mAnchorPosition");
            declaredField3.setAccessible(true);
            declaredField2.setAccessible(true);
            if (declaredField2.getInt(obj) > 0) {
                declaredField3.set(obj, Integer.valueOf(declaredField3.getInt(obj) - 1));
            } else if (declaredField2.getInt(obj) < 0) {
                declaredField3.set(obj, Integer.valueOf(declaredField3.getInt(obj) + 1));
            }
            declaredField2.setInt(obj, 0);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(int r7) {
        /*
            Method dump skipped, instruction units count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.recycleviewpager.RecyclerViewPager.onScrollStateChanged(int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View view;
        if (motionEvent.getAction() == 2 && (view = this.f69122q) != null) {
            this.f69123r = Math.max(view.getLeft(), this.f69123r);
            this.f69125v = Math.max(this.f69122q.getTop(), this.f69125v);
            this.f69124s = Math.min(this.f69122q.getLeft(), this.f69124s);
            this.f69126w = Math.min(this.f69122q.getTop(), this.f69126w);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i11) {
        qb0.a.d("@", "scrollToPosition:" + i11);
        this.f69117g = getCurrentPosition();
        this.f69116f = i11;
        super.scrollToPosition(i11);
        getViewTreeObserver().addOnGlobalLayoutListener(new b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerViewPagerAdapter<?> recyclerViewPagerAdapterG = g(adapter);
        this.f69111a = recyclerViewPagerAdapterG;
        super.setAdapter(recyclerViewPagerAdapterG);
    }

    public void setFlingFactor(float f11) {
        this.f69113c = f11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        if (layoutManager instanceof LinearLayoutManager) {
            this.f69129z = ((LinearLayoutManager) layoutManager).getReverseLayout();
        }
    }

    public void setSinglePageFling(boolean z11) {
        this.f69118i = z11;
    }

    public void setTriggerOffset(float f11) {
        this.f69112b = f11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i11) {
        qb0.a.d("@", "smoothScrollToPosition:" + i11);
        this.f69116f = i11;
        if (getLayoutManager() == null || !(getLayoutManager() instanceof LinearLayoutManager)) {
            super.smoothScrollToPosition(i11);
            return;
        }
        a aVar = new a(getContext());
        aVar.setTargetPosition(i11);
        if (i11 == -1) {
            return;
        }
        getLayoutManager().startSmoothScroll(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void swapAdapter(RecyclerView.Adapter adapter, boolean z11) {
        RecyclerViewPagerAdapter<?> recyclerViewPagerAdapterG = g(adapter);
        this.f69111a = recyclerViewPagerAdapterG;
        super.swapAdapter(recyclerViewPagerAdapterG, z11);
    }

    public RecyclerViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerViewPager(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69112b = 0.25f;
        this.f69113c = 0.15f;
        this.f69116f = -1;
        this.f69117g = -1;
        this.f69123r = Integer.MIN_VALUE;
        this.f69124s = Integer.MAX_VALUE;
        this.f69125v = Integer.MIN_VALUE;
        this.f69126w = Integer.MAX_VALUE;
        this.f69127x = -1;
        this.f69128y = true;
        this.f69129z = false;
        i(context, attributeSet, i11);
        setNestedScrollingEnabled(false);
    }
}
