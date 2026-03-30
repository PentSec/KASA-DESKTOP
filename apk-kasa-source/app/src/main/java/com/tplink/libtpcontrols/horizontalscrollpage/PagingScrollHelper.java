package com.tplink.libtpcontrols.horizontalscrollpage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class PagingScrollHelper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f68794f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f68800l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f68789a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PageIndicatorView f68790b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PageScrollListener f68791c = new PageScrollListener();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PageFlingListener f68792d = new PageFlingListener();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f68793e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f68795g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f68796h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68797i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f68798j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f68801m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f68802n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f68803o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68804p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f68805q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ORIENTATION f68806r = ORIENTATION.HORIZONTAL;

    enum ORIENTATION {
        HORIZONTAL,
        VERTICAL,
        NULL
    }

    public class PageFlingListener extends RecyclerView.OnFlingListener {

        class a extends AnimatorListenerAdapter {
            a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (PagingScrollHelper.this.f68794f != null) {
                    PagingScrollHelper.this.f68794f.a(PagingScrollHelper.this.u());
                }
                if (PagingScrollHelper.this.f68790b != null && !PagingScrollHelper.this.f68805q) {
                    PagingScrollHelper.this.f68790b.setSelectedPage(PagingScrollHelper.this.u());
                }
                PagingScrollHelper pagingScrollHelper = PagingScrollHelper.this;
                pagingScrollHelper.f68802n = pagingScrollHelper.u();
                PagingScrollHelper.this.f68789a.stopScroll();
                PagingScrollHelper pagingScrollHelper2 = PagingScrollHelper.this;
                pagingScrollHelper2.f68797i = pagingScrollHelper2.f68795g;
                PagingScrollHelper pagingScrollHelper3 = PagingScrollHelper.this;
                pagingScrollHelper3.f68798j = pagingScrollHelper3.f68796h;
            }
        }

        public PageFlingListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (PagingScrollHelper.this.f68806r == ORIENTATION.VERTICAL) {
                PagingScrollHelper.this.f68789a.scrollBy(0, iIntValue - PagingScrollHelper.this.f68795g);
            } else {
                PagingScrollHelper.this.f68789a.scrollBy(iIntValue - PagingScrollHelper.this.f68796h, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
        public boolean onFling(int i11, int i12) {
            int width;
            int i13;
            if (PagingScrollHelper.this.f68806r == ORIENTATION.NULL) {
                return false;
            }
            int iV = PagingScrollHelper.this.v();
            if (PagingScrollHelper.this.f68806r == ORIENTATION.VERTICAL) {
                i13 = PagingScrollHelper.this.f68795g;
                if (i12 < 0) {
                    iV--;
                } else if (i12 > 0) {
                    iV++;
                }
                width = iV * PagingScrollHelper.this.f68789a.getHeight();
            } else {
                int i14 = PagingScrollHelper.this.f68796h;
                if (i11 < 0) {
                    iV--;
                } else if (i11 > 0) {
                    iV++;
                }
                width = iV * PagingScrollHelper.this.f68789a.getWidth();
                i13 = i14;
            }
            if (!PagingScrollHelper.this.f68804p ? width < 0 : width > 0) {
                width = 0;
            }
            if (PagingScrollHelper.this.f68803o == null) {
                PagingScrollHelper.this.f68803o = ValueAnimator.ofInt(i13, width);
                PagingScrollHelper.this.f68803o.setDuration(300L);
                PagingScrollHelper.this.f68803o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s50.a
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f88742a.b(valueAnimator);
                    }
                });
                PagingScrollHelper.this.f68803o.addListener(new a());
            } else {
                PagingScrollHelper.this.f68803o.cancel();
                PagingScrollHelper.this.f68803o.setIntValues(i13, width);
            }
            PagingScrollHelper.this.f68803o.start();
            return true;
        }
    }

    public class PageScrollListener extends RecyclerView.OnScrollListener {
        public PageScrollListener() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onScrollStateChanged(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r7, int r8) {
            /*
                r6 = this;
                if (r8 != 0) goto L87
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper$ORIENTATION r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.a(r8)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper$ORIENTATION r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.ORIENTATION.NULL
                if (r8 == r0) goto L87
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper$ORIENTATION r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.a(r8)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper$ORIENTATION r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.ORIENTATION.VERTICAL
                r1 = -1000(0xfffffffffffffc18, float:NaN)
                r2 = 1000(0x3e8, float:1.401E-42)
                r3 = 1
                r4 = 0
                if (r8 != r0) goto L4b
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.j(r8)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.e(r0)
                int r8 = r8 - r0
                int r8 = java.lang.Math.abs(r8)
                int r7 = r7.getHeight()
                int r7 = r7 / 2
                if (r8 <= r7) goto L36
                goto L37
            L36:
                r3 = r4
            L37:
                if (r3 == 0) goto L7d
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.j(r7)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.e(r8)
                int r7 = r7 - r8
                if (r7 >= 0) goto L49
                goto L7e
            L49:
                r1 = r2
                goto L7e
            L4b:
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.m(r8)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r0 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.g(r0)
                int r8 = r8 - r0
                int r8 = java.lang.Math.abs(r8)
                int r7 = r7.getWidth()
                int r7 = r7 / 2
                if (r8 <= r7) goto L65
                goto L66
            L65:
                r3 = r4
            L66:
                if (r3 == 0) goto L7d
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.m(r7)
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                int r8 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.g(r8)
                int r7 = r7 - r8
                if (r7 >= 0) goto L78
                goto L79
            L78:
                r1 = r2
            L79:
                r5 = r4
                r4 = r1
                r1 = r5
                goto L7e
            L7d:
                r1 = r4
            L7e:
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.this
                com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper$PageFlingListener r7 = com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.i(r7)
                r7.onFling(r4, r1)
            L87:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.PageScrollListener.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            PagingScrollHelper.this.f68795g += i12;
            PagingScrollHelper.this.f68796h += i11;
        }
    }

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            PagingScrollHelper pagingScrollHelper = PagingScrollHelper.this;
            pagingScrollHelper.f68797i = pagingScrollHelper.f68795g;
            PagingScrollHelper pagingScrollHelper2 = PagingScrollHelper.this;
            pagingScrollHelper2.f68798j = pagingScrollHelper2.f68796h;
            return false;
        }
    }

    public interface b {
        void a(int i11);
    }

    public PagingScrollHelper(int i11, int i12) {
        this.f68799k = 2;
        this.f68800l = 3;
        this.f68799k = i11;
        this.f68800l = i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u() {
        return Math.abs(this.f68806r == ORIENTATION.VERTICAL ? this.f68795g / this.f68789a.getHeight() : this.f68796h / this.f68789a.getWidth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v() {
        return this.f68806r == ORIENTATION.VERTICAL ? this.f68797i / this.f68789a.getHeight() : this.f68798j / this.f68789a.getWidth();
    }

    public void A() {
        RecyclerView.LayoutManager layoutManager = this.f68789a.getLayoutManager();
        if (layoutManager != null) {
            if (layoutManager.canScrollVertically()) {
                this.f68806r = ORIENTATION.VERTICAL;
            } else if (layoutManager.canScrollHorizontally()) {
                this.f68806r = ORIENTATION.HORIZONTAL;
            } else {
                this.f68806r = ORIENTATION.NULL;
            }
            ValueAnimator valueAnimator = this.f68803o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f68798j = 0;
            this.f68797i = 0;
            this.f68796h = 0;
            this.f68795g = 0;
            this.f68802n = 0;
        }
    }

    public void w(PageIndicatorView pageIndicatorView) {
        this.f68790b = pageIndicatorView;
    }

    public void x(boolean z11) {
        this.f68804p = z11;
    }

    public void y(b bVar) {
        this.f68794f = bVar;
    }

    public void z(RecyclerView recyclerView) {
        if (recyclerView == null) {
            throw new IllegalArgumentException("recycleView must be not null");
        }
        this.f68789a = recyclerView;
        boolean z11 = recyclerView.getAdapter() == null || this.f68789a.getAdapter().getItemCount() == 0;
        this.f68805q = z11;
        if (!z11) {
            recyclerView.setOnFlingListener(this.f68792d);
            recyclerView.addOnScrollListener(this.f68791c);
            recyclerView.setOnTouchListener(this.f68793e);
        }
        A();
    }
}
