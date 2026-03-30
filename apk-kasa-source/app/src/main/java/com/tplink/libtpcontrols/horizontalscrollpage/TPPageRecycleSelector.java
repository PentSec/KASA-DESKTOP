package com.tplink.libtpcontrols.horizontalscrollpage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.h;
import com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPPageRecycleSelector extends FrameLayout implements PagingScrollHelper.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f68827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f68828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PageIndicatorView f68829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PagingScrollHelper f68830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.Adapter f68831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HorizontalPageLayoutManager f68832g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f68833i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f68834k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f68835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f68836p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f68837q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68838r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f68839s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f68840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<String> f68841w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<?> f68842x;

    public interface a {
    }

    public TPPageRecycleSelector(Context context) {
        super(context);
        this.f68826a = null;
        this.f68827b = null;
        this.f68828c = null;
        this.f68829d = null;
        this.f68830e = new PagingScrollHelper(2, 3);
        this.f68831f = null;
        this.f68832g = null;
        this.f68833i = -1.0f;
        this.f68834k = -1.0f;
        this.f68835o = true;
        this.f68836p = 0;
        this.f68837q = -1;
        this.f68838r = -1;
        this.f68839s = 0.0f;
        this.f68840v = 0.0f;
        this.f68841w = null;
        this.f68842x = null;
    }

    private void b(Context context, AttributeSet attributeSet) {
        this.f68826a = context;
        this.f68827b = LayoutInflater.from(context).inflate(j.page_recycle_select_main, (ViewGroup) this, true);
        this.f68828c = (RecyclerView) findViewById(i.recycleview);
        this.f68829d = (PageIndicatorView) findViewById(i.indicator);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPPageRecycleSelector);
        this.f68833i = typedArrayObtainStyledAttributes.getDimension(n.TPPageRecycleSelector_page_selector_width, -1.0f);
        this.f68834k = typedArrayObtainStyledAttributes.getDimension(n.TPPageRecycleSelector_page_selector_height, -1.0f);
        this.f68835o = typedArrayObtainStyledAttributes.getBoolean(n.TPPageRecycleSelector_page_indicator_enable, true);
        int i11 = typedArrayObtainStyledAttributes.getInt(n.TPPageRecycleSelector_page_indicator_index, -1);
        this.f68836p = i11;
        if (i11 < 0) {
            this.f68836p = 0;
        }
        this.f68837q = typedArrayObtainStyledAttributes.getResourceId(n.TPPageRecycleSelector_page_indicator_invisible, h.shape_circle_cyan_arc);
        this.f68838r = typedArrayObtainStyledAttributes.getResourceId(n.TPPageRecycleSelector_page_indicator_online, h.shape_circle_cyan);
        this.f68839s = typedArrayObtainStyledAttributes.getDimension(n.TPPageRecycleSelector_page_indicator_size, -1.0f);
        this.f68840v = typedArrayObtainStyledAttributes.getDimension(n.TPPageRecycleSelector_page_indicator_margin, -1.0f);
        if (this.f68834k > 0.0f) {
            ViewGroup.LayoutParams layoutParams = this.f68828c.getLayoutParams();
            layoutParams.height = (int) this.f68834k;
            this.f68828c.setLayoutParams(layoutParams);
        }
        if (this.f68833i > 0.0f) {
            ViewGroup.LayoutParams layoutParams2 = this.f68828c.getLayoutParams();
            layoutParams2.width = (int) this.f68833i;
            this.f68828c.setLayoutParams(layoutParams2);
        }
        HorizontalPageLayoutManager horizontalPageLayoutManager = new HorizontalPageLayoutManager(2, 3);
        this.f68832g = horizontalPageLayoutManager;
        horizontalPageLayoutManager.n(d(getContext()));
        c();
        typedArrayObtainStyledAttributes.recycle();
    }

    private void c() {
        if (this.f68841w == null) {
            this.f68841w = new ArrayList();
            for (int i11 = 1; i11 <= 16; i11++) {
                this.f68841w.add("" + i11);
            }
        }
        if (this.f68831f == null) {
            this.f68831f = new SimpleAdapter(this.f68826a, this.f68841w);
        }
        this.f68828c.setAdapter(this.f68831f);
        this.f68830e.x(d(this.f68826a));
        this.f68830e.z(this.f68828c);
        this.f68830e.y(this);
        if (this.f68835o) {
            this.f68829d.setVisibility(0);
        } else {
            this.f68829d.setVisibility(8);
        }
        float f11 = this.f68839s;
        if (f11 > 0.0f) {
            this.f68829d.setIndicatorSize((int) f11);
        }
        float f12 = this.f68840v;
        if (f12 > 0.0f) {
            this.f68829d.setIndicatorMargin((int) f12);
        }
        int i12 = this.f68837q;
        if (i12 > 0) {
            this.f68829d.setInvisibleResource(i12);
        }
        int i13 = this.f68838r;
        if (i13 > 0) {
            this.f68829d.setOnlineResource(i13);
        }
        int i14 = this.f68836p;
        if (i14 >= 0) {
            this.f68829d.setIndexOfIndicator(i14);
        }
        this.f68830e.w(this.f68829d);
        this.f68828c.setLayoutManager(this.f68832g);
        this.f68830e.A();
    }

    @TargetApi(17)
    private boolean d(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public void setCustomHeight(float f11) {
        this.f68834k = f11;
    }

    public void setCustomWidth(float f11) {
        this.f68833i = f11;
    }

    public void setPageAdapter(RecyclerView.Adapter adapter) {
        this.f68831f = adapter;
    }

    public void setPageData(List<?> list) {
        this.f68842x = list;
    }

    @Override // com.tplink.libtpcontrols.horizontalscrollpage.PagingScrollHelper.b
    public void a(int i11) {
    }

    public void setOnPageChangeListener(a aVar) {
    }

    public TPPageRecycleSelector(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68826a = null;
        this.f68827b = null;
        this.f68828c = null;
        this.f68829d = null;
        this.f68830e = new PagingScrollHelper(2, 3);
        this.f68831f = null;
        this.f68832g = null;
        this.f68833i = -1.0f;
        this.f68834k = -1.0f;
        this.f68835o = true;
        this.f68836p = 0;
        this.f68837q = -1;
        this.f68838r = -1;
        this.f68839s = 0.0f;
        this.f68840v = 0.0f;
        this.f68841w = null;
        this.f68842x = null;
        b(context, attributeSet);
    }
}
