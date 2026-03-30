package com.tplink.libtpcontrols;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class TPHorizontalListView extends AdapterView<ListAdapter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ListAdapter f68415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f68417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f68418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f68419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f68420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68421g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Scroller f68422i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GestureDetector f68423k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Queue<View> f68424o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f68425p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AdapterView.OnItemClickListener f68426q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdapterView.OnItemLongClickListener f68427r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f68428s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DataSetObserver f68429v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private GestureDetector.OnGestureListener f68430w;

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            synchronized (TPHorizontalListView.this) {
                TPHorizontalListView.this.f68428s = true;
            }
            TPHorizontalListView.this.invalidate();
            TPHorizontalListView.this.requestLayout();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TPHorizontalListView.this.p();
            TPHorizontalListView.this.invalidate();
            TPHorizontalListView.this.requestLayout();
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        private boolean a(MotionEvent motionEvent, View view) {
            Rect rect = new Rect();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i11 = iArr[0];
            int width = view.getWidth() + i11;
            int i12 = iArr[1];
            rect.set(i11, i12, width, view.getHeight() + i12);
            return rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return TPHorizontalListView.this.l(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            return TPHorizontalListView.this.m(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            int childCount = TPHorizontalListView.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = TPHorizontalListView.this.getChildAt(i11);
                if (a(motionEvent, childAt)) {
                    if (TPHorizontalListView.this.f68427r != null) {
                        AdapterView.OnItemLongClickListener onItemLongClickListener = TPHorizontalListView.this.f68427r;
                        TPHorizontalListView tPHorizontalListView = TPHorizontalListView.this;
                        int i12 = tPHorizontalListView.f68416b + 1 + i11;
                        TPHorizontalListView tPHorizontalListView2 = TPHorizontalListView.this;
                        onItemLongClickListener.onItemLongClick(tPHorizontalListView, childAt, i12, tPHorizontalListView2.f68415a.getItemId(tPHorizontalListView2.f68416b + 1 + i11));
                        return;
                    }
                    return;
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            TPHorizontalListView tPHorizontalListView;
            synchronized (TPHorizontalListView.this) {
                tPHorizontalListView = TPHorizontalListView.this;
                tPHorizontalListView.f68419e += (int) f11;
            }
            tPHorizontalListView.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            int i11 = 0;
            while (true) {
                if (i11 >= TPHorizontalListView.this.getChildCount()) {
                    break;
                }
                View childAt = TPHorizontalListView.this.getChildAt(i11);
                if (a(motionEvent, childAt)) {
                    if (TPHorizontalListView.this.f68426q != null) {
                        AdapterView.OnItemClickListener onItemClickListener = TPHorizontalListView.this.f68426q;
                        TPHorizontalListView tPHorizontalListView = TPHorizontalListView.this;
                        int i12 = tPHorizontalListView.f68416b + 1 + i11;
                        TPHorizontalListView tPHorizontalListView2 = TPHorizontalListView.this;
                        onItemClickListener.onItemClick(tPHorizontalListView, childAt, i12, tPHorizontalListView2.f68415a.getItemId(tPHorizontalListView2.f68416b + 1 + i11));
                    }
                    if (TPHorizontalListView.this.f68425p != null) {
                        AdapterView.OnItemSelectedListener onItemSelectedListener = TPHorizontalListView.this.f68425p;
                        TPHorizontalListView tPHorizontalListView3 = TPHorizontalListView.this;
                        int i13 = tPHorizontalListView3.f68416b + 1 + i11;
                        TPHorizontalListView tPHorizontalListView4 = TPHorizontalListView.this;
                        onItemSelectedListener.onItemSelected(tPHorizontalListView3, childAt, i13, tPHorizontalListView4.f68415a.getItemId(tPHorizontalListView4.f68416b + 1 + i11));
                    }
                } else {
                    i11++;
                }
            }
            return true;
        }
    }

    public TPHorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68416b = -1;
        this.f68417c = 0;
        this.f68420f = Integer.MAX_VALUE;
        this.f68421g = 0;
        this.f68424o = new LinkedList();
        this.f68428s = false;
        this.f68429v = new a();
        this.f68430w = new b();
        k();
    }

    private void g(View view, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        addViewInLayout(view, i11, layoutParams, true);
        view.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getHeight(), Integer.MIN_VALUE));
    }

    private void h(int i11) {
        View childAt = getChildAt(getChildCount() - 1);
        j(childAt != null ? childAt.getRight() : 0, i11);
        View childAt2 = getChildAt(0);
        i(childAt2 != null ? childAt2.getLeft() : 0, i11);
    }

    private void i(int i11, int i12) {
        int i13;
        while (i11 + i12 > 0 && (i13 = this.f68416b) >= 0) {
            View view = this.f68415a.getView(i13, this.f68424o.poll(), this);
            g(view, 0);
            i11 -= view.getMeasuredWidth();
            this.f68416b--;
            this.f68421g -= view.getMeasuredWidth();
        }
    }

    private void j(int i11, int i12) {
        while (i11 + i12 < getWidth() && this.f68417c < this.f68415a.getCount()) {
            View view = this.f68415a.getView(this.f68417c, this.f68424o.poll(), this);
            g(view, -1);
            i11 += view.getMeasuredWidth();
            if (this.f68417c == this.f68415a.getCount() - 1) {
                this.f68420f = (this.f68418d + i11) - getWidth();
            }
            if (this.f68420f < 0) {
                this.f68420f = 0;
            }
            this.f68417c++;
        }
    }

    private synchronized void k() {
        this.f68416b = -1;
        this.f68417c = 0;
        this.f68421g = 0;
        this.f68418d = 0;
        this.f68419e = 0;
        this.f68420f = Integer.MAX_VALUE;
        this.f68422i = new Scroller(getContext());
        this.f68423k = new GestureDetector(getContext(), this.f68430w);
    }

    private void n(int i11) {
        if (getChildCount() > 0) {
            int paddingRight = this.f68421g + i11;
            this.f68421g = paddingRight;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                int measuredWidth = childAt.getMeasuredWidth();
                childAt.layout(paddingRight, 0, paddingRight + measuredWidth, childAt.getMeasuredHeight());
                paddingRight += measuredWidth + childAt.getPaddingRight();
            }
        }
    }

    private void o(int i11) {
        View childAt = getChildAt(0);
        while (childAt != null && childAt.getRight() + i11 <= 0) {
            this.f68421g += childAt.getMeasuredWidth();
            this.f68424o.offer(childAt);
            removeViewInLayout(childAt);
            this.f68416b++;
            childAt = getChildAt(0);
        }
        View childAt2 = getChildAt(getChildCount() - 1);
        while (childAt2 != null && childAt2.getLeft() + i11 >= getWidth()) {
            this.f68424o.offer(childAt2);
            removeViewInLayout(childAt2);
            this.f68417c--;
            childAt2 = getChildAt(getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p() {
        k();
        removeAllViewsInLayout();
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f68423k.onTouchEvent(motionEvent) | super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return null;
    }

    protected boolean l(MotionEvent motionEvent) {
        this.f68422i.forceFinished(true);
        return true;
    }

    protected boolean m(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        synchronized (this) {
            this.f68422i.fling(this.f68419e, 0, (int) (-f11), 0, 0, this.f68420f, 0, 0);
        }
        requestLayout();
        return true;
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected synchronized void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f68415a == null) {
            return;
        }
        if (this.f68428s) {
            int i15 = this.f68418d;
            k();
            removeAllViewsInLayout();
            this.f68419e = i15;
            this.f68428s = false;
        }
        if (this.f68422i.computeScrollOffset()) {
            this.f68419e = this.f68422i.getCurrX();
        }
        if (this.f68419e <= 0) {
            this.f68419e = 0;
            this.f68422i.forceFinished(true);
        }
        int i16 = this.f68419e;
        int i17 = this.f68420f;
        if (i16 >= i17) {
            this.f68419e = i17;
            this.f68422i.forceFinished(true);
        }
        int i18 = this.f68418d - this.f68419e;
        o(i18);
        h(i18);
        n(i18);
        this.f68418d = this.f68419e;
        if (!this.f68422i.isFinished()) {
            post(new Runnable() { // from class: com.tplink.libtpcontrols.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f69106a.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.f68426q = onItemClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f68427r = onItemLongClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f68425p = onItemSelectedListener;
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f68415a;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.f68415a;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(this.f68429v);
        }
        this.f68415a = listAdapter;
        listAdapter.registerDataSetObserver(this.f68429v);
        p();
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i11) {
    }
}
