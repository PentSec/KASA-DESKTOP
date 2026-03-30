package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import mg0.b;
import mg0.d;
import pg0.c;

/* JADX INFO: loaded from: classes8.dex */
public class CommonNavigator extends FrameLayout implements ng0.a, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HorizontalScrollView f83349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f83350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f83351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f83352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private pg0.a f83353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f83354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f83355g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f83356i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f83357k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f83358o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f83359p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f83360q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f83361r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f83362s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f83363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f83364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<qg0.a> f83365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private DataSetObserver f83366y;

    public CommonNavigator(Context context) {
        super(context);
        this.f83357k = 0.5f;
        this.f83358o = true;
        this.f83359p = true;
        this.f83364w = true;
        this.f83365x = new ArrayList();
        this.f83366y = new a();
        b bVar = new b();
        this.f83354f = bVar;
        bVar.k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        removeAllViews();
        View viewInflate = this.f83355g ? LayoutInflater.from(getContext()).inflate(d.pager_navigator_layout_no_scroll, this) : LayoutInflater.from(getContext()).inflate(d.pager_navigator_layout, this);
        this.f83349a = (HorizontalScrollView) viewInflate.findViewById(mg0.c.scroll_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(mg0.c.title_container);
        this.f83350b = linearLayout;
        linearLayout.setPadding(this.f83361r, 0, this.f83360q, 0);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(mg0.c.indicator_container);
        this.f83351c = linearLayout2;
        if (this.f83362s) {
            linearLayout2.getParent().bringChildToFront(this.f83351c);
        }
        k();
    }

    private void k() {
        LinearLayout.LayoutParams layoutParams;
        int iG = this.f83354f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            Object objC = this.f83353e.c(getContext(), i11);
            if (objC instanceof View) {
                View view = (View) objC;
                if (this.f83355g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f83353e.d(getContext(), i11);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f83350b.addView(view, layoutParams);
            }
        }
        pg0.a aVar = this.f83353e;
        if (aVar != null) {
            c cVarB = aVar.b(getContext());
            this.f83352d = cVarB;
            if (cVarB instanceof View) {
                this.f83351c.addView((View) this.f83352d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l() {
        this.f83365x.clear();
        int iG = this.f83354f.g();
        for (int i11 = 0; i11 < iG; i11++) {
            qg0.a aVar = new qg0.a();
            View childAt = this.f83350b.getChildAt(i11);
            if (childAt != 0) {
                aVar.f87146a = childAt.getLeft();
                aVar.f87147b = childAt.getTop();
                aVar.f87148c = childAt.getRight();
                int bottom = childAt.getBottom();
                aVar.f87149d = bottom;
                if (childAt instanceof pg0.b) {
                    pg0.b bVar = (pg0.b) childAt;
                    aVar.f87150e = bVar.getContentLeft();
                    aVar.f87151f = bVar.getContentTop();
                    aVar.f87152g = bVar.getContentRight();
                    aVar.f87153h = bVar.getContentBottom();
                } else {
                    aVar.f87150e = aVar.f87146a;
                    aVar.f87151f = aVar.f87147b;
                    aVar.f87152g = aVar.f87148c;
                    aVar.f87153h = bottom;
                }
            }
            this.f83365x.add(aVar);
        }
    }

    @Override // mg0.b.a
    public void a(int i11, int i12, float f11, boolean z11) {
        LinearLayout linearLayout = this.f83350b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof pg0.d) {
            ((pg0.d) childAt).a(i11, i12, f11, z11);
        }
    }

    @Override // mg0.b.a
    public void b(int i11, int i12) {
        LinearLayout linearLayout = this.f83350b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof pg0.d) {
            ((pg0.d) childAt).b(i11, i12);
        }
    }

    @Override // mg0.b.a
    public void c(int i11, int i12) {
        LinearLayout linearLayout = this.f83350b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof pg0.d) {
            ((pg0.d) childAt).c(i11, i12);
        }
        if (this.f83355g || this.f83359p || this.f83349a == null || this.f83365x.size() <= 0) {
            return;
        }
        qg0.a aVar = this.f83365x.get(Math.min(this.f83365x.size() - 1, i11));
        if (this.f83356i) {
            float fA = aVar.a() - (this.f83349a.getWidth() * this.f83357k);
            if (this.f83358o) {
                this.f83349a.smoothScrollTo((int) fA, 0);
                return;
            } else {
                this.f83349a.scrollTo((int) fA, 0);
                return;
            }
        }
        int scrollX = this.f83349a.getScrollX();
        int i13 = aVar.f87146a;
        if (scrollX > i13) {
            if (this.f83358o) {
                this.f83349a.smoothScrollTo(i13, 0);
                return;
            } else {
                this.f83349a.scrollTo(i13, 0);
                return;
            }
        }
        int scrollX2 = this.f83349a.getScrollX() + getWidth();
        int i14 = aVar.f87148c;
        if (scrollX2 < i14) {
            if (this.f83358o) {
                this.f83349a.smoothScrollTo(i14 - getWidth(), 0);
            } else {
                this.f83349a.scrollTo(i14 - getWidth(), 0);
            }
        }
    }

    @Override // mg0.b.a
    public void d(int i11, int i12, float f11, boolean z11) {
        LinearLayout linearLayout = this.f83350b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof pg0.d) {
            ((pg0.d) childAt).d(i11, i12, f11, z11);
        }
    }

    @Override // ng0.a
    public void e() {
        j();
    }

    public pg0.a getAdapter() {
        return this.f83353e;
    }

    public int getLeftPadding() {
        return this.f83361r;
    }

    public c getPagerIndicator() {
        return this.f83352d;
    }

    public int getRightPadding() {
        return this.f83360q;
    }

    public float getScrollPivotX() {
        return this.f83357k;
    }

    public LinearLayout getTitleContainer() {
        return this.f83350b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f83353e != null) {
            l();
            c cVar = this.f83352d;
            if (cVar != null) {
                cVar.a(this.f83365x);
            }
            if (this.f83364w && this.f83354f.f() == 0) {
                onPageSelected(this.f83354f.e());
                onPageScrolled(this.f83354f.e(), 0.0f, 0);
            }
        }
    }

    @Override // ng0.a
    public void onPageScrollStateChanged(int i11) {
        if (this.f83353e != null) {
            this.f83354f.h(i11);
            c cVar = this.f83352d;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i11);
            }
        }
    }

    @Override // ng0.a
    public void onPageScrolled(int i11, float f11, int i12) {
        if (this.f83353e != null) {
            this.f83354f.i(i11, f11, i12);
            c cVar = this.f83352d;
            if (cVar != null) {
                cVar.onPageScrolled(i11, f11, i12);
            }
            if (this.f83349a == null || this.f83365x.size() <= 0 || i11 < 0 || i11 >= this.f83365x.size() || !this.f83359p) {
                return;
            }
            int iMin = Math.min(this.f83365x.size() - 1, i11);
            int iMin2 = Math.min(this.f83365x.size() - 1, i11 + 1);
            qg0.a aVar = this.f83365x.get(iMin);
            qg0.a aVar2 = this.f83365x.get(iMin2);
            float fA = aVar.a() - (this.f83349a.getWidth() * this.f83357k);
            this.f83349a.scrollTo((int) (fA + (((aVar2.a() - (this.f83349a.getWidth() * this.f83357k)) - fA) * f11)), 0);
        }
    }

    @Override // ng0.a
    public void onPageSelected(int i11) {
        if (this.f83353e != null) {
            this.f83354f.j(i11);
            c cVar = this.f83352d;
            if (cVar != null) {
                cVar.onPageSelected(i11);
            }
        }
    }

    public void setAdapter(pg0.a aVar) {
        pg0.a aVar2 = this.f83353e;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != null) {
            aVar2.g(this.f83366y);
        }
        this.f83353e = aVar;
        if (aVar == null) {
            this.f83354f.m(0);
            j();
            return;
        }
        aVar.f(this.f83366y);
        this.f83354f.m(this.f83353e.a());
        if (this.f83350b != null) {
            this.f83353e.e();
        }
    }

    public void setAdjustMode(boolean z11) {
        this.f83355g = z11;
    }

    public void setEnablePivotScroll(boolean z11) {
        this.f83356i = z11;
    }

    public void setFollowTouch(boolean z11) {
        this.f83359p = z11;
    }

    public void setIndicatorOnTop(boolean z11) {
        this.f83362s = z11;
    }

    public void setLeftPadding(int i11) {
        this.f83361r = i11;
    }

    public void setReselectWhenLayout(boolean z11) {
        this.f83364w = z11;
    }

    public void setRightPadding(int i11) {
        this.f83360q = i11;
    }

    public void setScrollPivotX(float f11) {
        this.f83357k = f11;
    }

    public void setSkimOver(boolean z11) {
        this.f83363v = z11;
        this.f83354f.l(z11);
    }

    public void setSmoothScroll(boolean z11) {
        this.f83358o = z11;
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f83354f.m(CommonNavigator.this.f83353e.a());
            CommonNavigator.this.j();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    @Override // ng0.a
    public void f() {
    }
}
