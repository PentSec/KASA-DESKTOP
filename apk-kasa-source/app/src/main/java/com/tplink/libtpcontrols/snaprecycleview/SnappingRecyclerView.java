package com.tplink.libtpcontrols.snaprecycleview;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.text.TextUtilsCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class SnappingRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f69219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f69222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f69223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f69224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Orientation f69225g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f69226i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f69227k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f69229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f69230q;

    public enum Orientation {
        HORIZONTAL(0),
        VERTICAL(1);

        int value;

        Orientation(int i11) {
            this.value = i11;
        }

        public int intValue() {
            return this.value;
        }
    }

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            SnappingRecyclerView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    class b extends RecyclerView.OnScrollListener {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 1) {
                if (!SnappingRecyclerView.this.f69220b) {
                    SnappingRecyclerView.this.f69219a = true;
                }
            } else if (i11 == 0) {
                if (SnappingRecyclerView.this.f69219a) {
                    SnappingRecyclerView snappingRecyclerView = SnappingRecyclerView.this;
                    snappingRecyclerView.r(snappingRecyclerView.getCenterView());
                }
                SnappingRecyclerView.this.f69219a = false;
                SnappingRecyclerView.this.f69220b = false;
                if (SnappingRecyclerView.this.getCenterView() != null) {
                    SnappingRecyclerView snappingRecyclerView2 = SnappingRecyclerView.this;
                    if (snappingRecyclerView2.m(snappingRecyclerView2.getCenterView()) > 0.0f) {
                        SnappingRecyclerView snappingRecyclerView3 = SnappingRecyclerView.this;
                        snappingRecyclerView3.r(snappingRecyclerView3.getCenterView());
                    }
                }
                SnappingRecyclerView.this.q();
            } else if (i11 == 2) {
                SnappingRecyclerView.this.f69220b = true;
            }
            SnappingRecyclerView.this.f69221c = i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            SnappingRecyclerView.this.t();
            super.onScrolled(recyclerView, i11, i12);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Orientation f69233a;

        public c(Orientation orientation) {
            this.f69233a = orientation;
        }

        public float a(View view) {
            return b(view) + (c(view) / 2);
        }

        public float b(View view) {
            return this.f69233a == Orientation.VERTICAL ? view.getY() : view.getX();
        }

        public int c(View view) {
            return this.f69233a == Orientation.VERTICAL ? view.getHeight() : view.getWidth();
        }
    }

    public interface d {
    }

    public SnappingRecyclerView(Context context) {
        this(context, null);
    }

    private int getCenterLocation() {
        return this.f69225g == Orientation.VERTICAL ? getMeasuredHeight() / 2 : getMeasuredWidth() / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getCenterView() {
        return l(getCenterLocation());
    }

    private void k() {
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
        addOnScrollListener(new b());
    }

    private View l(int i11) {
        View view = null;
        if (getChildCount() <= 0) {
            return null;
        }
        int i12 = 9999;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            int iA = ((int) this.f69226i.a(childAt)) - i11;
            if (Math.abs(iA) < Math.abs(i12)) {
                view = childAt;
                i12 = iA;
            }
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float m(View view) {
        float centerLocation = getCenterLocation();
        float fA = this.f69226i.a(view);
        return (Math.max(centerLocation, fA) - Math.min(centerLocation, fA)) / (centerLocation + this.f69226i.c(view));
    }

    private int n(View view) {
        return ((int) this.f69226i.a(view)) - getCenterLocation();
    }

    private void o() {
        setHasFixedSize(true);
        setOrientation(this.f69225g);
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.f69227k = getChildAdapterPosition(getCenterView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(View view) {
        if (view == null) {
            return;
        }
        stopScroll();
        int iN = n(view);
        if (iN != 0) {
            s(iN);
        }
    }

    private void setMarginsForChild(View view) {
        int centerLocation;
        int centerLocation2;
        int centerLocation3;
        int itemCount = getLayoutManager().getItemCount() - 1;
        int childAdapterPosition = getChildAdapterPosition(view);
        int i11 = 0;
        if (this.f69225g == Orientation.VERTICAL) {
            centerLocation3 = childAdapterPosition == 0 ? getCenterLocation() : 0;
            centerLocation2 = childAdapterPosition == itemCount ? getCenterLocation() : 0;
            centerLocation = 0;
        } else {
            int centerLocation4 = childAdapterPosition == 0 ? getCenterLocation() : 0;
            centerLocation = childAdapterPosition == itemCount ? getCenterLocation() : 0;
            centerLocation2 = 0;
            i11 = centerLocation4;
            centerLocation3 = 0;
        }
        if (this.f69225g == Orientation.HORIZONTAL) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginStart(i11);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginEnd(centerLocation);
        }
        if (ViewCompat.getLayoutDirection(view) == 1) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(centerLocation, centerLocation3, i11, centerLocation2);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMargins(i11, centerLocation3, centerLocation, centerLocation2);
        }
        if (view.isInLayout()) {
            return;
        }
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        SnapViewHolder snapViewHolder;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            setMarginsForChild(childAt);
            if (this.f69224f) {
                float fM = 1.0f - (m(childAt) * 0.6f);
                childAt.setScaleX(fM);
                childAt.setScaleY(fM);
            }
            if (this.f69228o) {
                float fM2 = m(childAt);
                if (this.f69229p) {
                    childAt.setAlpha(1.0f - fM2);
                    try {
                        snapViewHolder = (SnapViewHolder) getChildViewHolder(childAt);
                    } catch (ClassCastException unused) {
                        snapViewHolder = null;
                    }
                    if (fM2 < 0.3f) {
                        if (snapViewHolder != null) {
                            snapViewHolder.f69218a.setVisibility(0);
                        }
                    } else if (snapViewHolder != null) {
                        snapViewHolder.f69218a.setVisibility(4);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f69220b && this.f69221c == 1 && jCurrentTimeMillis - this.f69222d < 20) {
            this.f69219a = true;
        }
        this.f69222d = jCurrentTimeMillis;
        View viewL = l((int) (this.f69225g == Orientation.VERTICAL ? motionEvent.getY() : motionEvent.getX()));
        if (this.f69219a || motionEvent.getAction() != 1 || viewL == getCenterView()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        r(viewL);
        return true;
    }

    public int getScrollOffset() {
        return this.f69225g == Orientation.VERTICAL ? computeVerticalScrollOffset() : computeHorizontalScrollOffset();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onChildAttachedToWindow(@NonNull View view) {
        super.onChildAttachedToWindow(view);
        if (this.f69230q || this.f69221c != 0) {
            return;
        }
        this.f69230q = true;
        r(getCenterView());
        t();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69223e.removeCallbacksAndMessages(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (l((int) (this.f69225g == Orientation.VERTICAL ? motionEvent.getY() : motionEvent.getX())) != getCenterView()) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    protected boolean p() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
    }

    public void s(int i11) {
        if (this.f69225g == Orientation.VERTICAL) {
            super.smoothScrollBy(0, i11);
        } else {
            super.smoothScrollBy(i11, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i11) {
        if (p()) {
            i11 = -i11;
        }
        this.f69226i.c(getChildAt(0));
        s(this.f69226i.c(getChildAt(0)) * i11);
    }

    public void setOrientation(Orientation orientation) {
        this.f69225g = orientation;
        this.f69226i = new c(orientation);
        setLayoutManager(new LinearLayoutManager(getContext(), this.f69225g.intValue(), false));
    }

    public SnappingRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SnappingRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69219a = false;
        this.f69220b = false;
        this.f69221c = 0;
        this.f69222d = 0L;
        this.f69223e = new Handler();
        this.f69224f = false;
        this.f69225g = Orientation.HORIZONTAL;
        this.f69228o = false;
        this.f69229p = true;
        o();
    }

    public void setOnViewSelectedListener(d dVar) {
    }
}
