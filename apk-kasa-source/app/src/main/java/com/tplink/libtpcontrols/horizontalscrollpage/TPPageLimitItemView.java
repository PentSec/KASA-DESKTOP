package com.tplink.libtpcontrols.horizontalscrollpage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtpcontrols.h;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPPageLimitItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f68816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f68817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PageIndicatorView f68818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PagingScrollHelper f68819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView.Adapter f68820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HorizontalPageLayoutManager f68821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f68822g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<?> f68823i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f68824k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f68825o;

    public TPPageLimitItemView(Context context) {
        super(context);
        this.f68816a = null;
        this.f68817b = null;
        this.f68818c = null;
        this.f68819d = new PagingScrollHelper(5, 1);
        this.f68820e = null;
        this.f68821f = null;
        this.f68822g = null;
        this.f68823i = null;
        this.f68824k = -1;
        this.f68825o = -1;
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.f68816a = context;
        LayoutInflater.from(context).inflate(j.page_limit_main, (ViewGroup) this, true);
        this.f68817b = (RecyclerView) findViewById(i.recycleview);
        this.f68818c = (PageIndicatorView) findViewById(i.indicator);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPPageLimitItemView);
        this.f68824k = typedArrayObtainStyledAttributes.getResourceId(n.TPPageLimitItemView_page_limit_indicator_invisible, h.shape_circle_cyan_arc);
        this.f68825o = typedArrayObtainStyledAttributes.getResourceId(n.TPPageLimitItemView_page_limit_indicator_online, h.shape_circle_cyan);
        float dimension = typedArrayObtainStyledAttributes.getDimension(n.TPPageLimitItemView_page_limit_width, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(n.TPPageLimitItemView_page_limit_height, -1.0f);
        if (dimension2 > 0.0f) {
            ViewGroup.LayoutParams layoutParams = this.f68817b.getLayoutParams();
            layoutParams.height = (int) dimension2;
            this.f68817b.setLayoutParams(layoutParams);
        }
        if (dimension > 0.0f) {
            ViewGroup.LayoutParams layoutParams2 = this.f68817b.getLayoutParams();
            layoutParams2.width = (int) dimension;
            this.f68817b.setLayoutParams(layoutParams2);
        }
        HorizontalPageLayoutManager horizontalPageLayoutManager = new HorizontalPageLayoutManager(5, 1);
        this.f68821f = horizontalPageLayoutManager;
        horizontalPageLayoutManager.n(c(getContext()));
        typedArrayObtainStyledAttributes.recycle();
        b();
    }

    private void b() {
        if (this.f68822g == null) {
            this.f68822g = new ArrayList();
            for (int i11 = 1; i11 <= 16; i11++) {
                this.f68822g.add("" + i11);
            }
        }
        if (this.f68820e == null) {
            this.f68820e = new SimpleAdapter(this.f68816a, this.f68822g);
        }
        this.f68817b.setAdapter(this.f68820e);
        this.f68819d.x(c(this.f68816a));
        this.f68819d.z(this.f68817b);
        int i12 = this.f68824k;
        if (i12 > 0) {
            this.f68818c.setInvisibleResource(i12);
        }
        int i13 = this.f68825o;
        if (i13 > 0) {
            this.f68818c.setOnlineResource(i13);
        }
        this.f68819d.w(this.f68818c);
        this.f68817b.setLayoutManager(this.f68821f);
        this.f68819d.A();
    }

    @TargetApi(17)
    private boolean c(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public void setPageAdapter(RecyclerView.Adapter adapter) {
        this.f68820e = adapter;
    }

    public void setPageData(List<?> list) {
        this.f68823i = list;
    }

    public TPPageLimitItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68816a = null;
        this.f68817b = null;
        this.f68818c = null;
        this.f68819d = new PagingScrollHelper(5, 1);
        this.f68820e = null;
        this.f68821f = null;
        this.f68822g = null;
        this.f68823i = null;
        this.f68824k = -1;
        this.f68825o = -1;
        a(context, attributeSet);
    }
}
