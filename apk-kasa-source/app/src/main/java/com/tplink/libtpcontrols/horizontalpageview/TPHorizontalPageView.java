package com.tplink.libtpcontrols.horizontalpageview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.tplink.libtpcontrols.horizontalpageview.TPHorizontalPagerAdapter;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.l;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TPHorizontalPageView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPHorizontalPagerAdapter f68751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager f68752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPCircleIndicator f68753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f68755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f68756f;

    public interface b {
    }

    public TPHorizontalPageView(Context context) {
        super(context);
        this.f68755e = 0;
        this.f68756f = true;
        c(context);
    }

    private void c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(j.location_view, this);
        this.f68752b = (ViewPager) viewInflate.findViewById(i.viewpager);
        this.f68753c = (TPCircleIndicator) viewInflate.findViewById(i.indicator);
        TPHorizontalPagerAdapter tPHorizontalPagerAdapter = new TPHorizontalPagerAdapter(context, getResources().getString(l.space_add_room), getResources().getString(l.space_add_room_mipmap_icon));
        this.f68751a = tPHorizontalPagerAdapter;
        this.f68752b.setAdapter(tPHorizontalPagerAdapter);
        this.f68753c.setViewPager(this.f68752b);
        this.f68751a.c(new TPHorizontalPagerAdapter.a() { // from class: r50.a
            @Override // com.tplink.libtpcontrols.horizontalpageview.TPHorizontalPagerAdapter.a
            public final void a(int i11) {
                this.f87656a.d(i11);
            }
        });
        this.f68752b.addOnPageChangeListener(new a());
    }

    public void setAdapterList(List<String> list) {
        if (this.f68755e != 0 && list.size() >= this.f68755e * 8) {
            this.f68756f = false;
            this.f68751a.e(list);
        } else {
            this.f68756f = true;
            this.f68751a.d(list);
        }
        this.f68752b.setAdapter(this.f68751a);
        this.f68752b.setCurrentItem(this.f68754d);
        this.f68753c.setViewPager(this.f68752b);
    }

    public void setMaxPage(int i11) {
        if (i11 >= 0) {
            this.f68755e = i11;
        } else {
            Log.d("TPHorizontalPageView", "Max Page Number should be Greater than or equal to zero.");
        }
    }

    public TPHorizontalPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68755e = 0;
        this.f68756f = true;
        c(context);
    }

    public TPHorizontalPageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68755e = 0;
        this.f68756f = true;
        c(context);
    }

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            TPHorizontalPageView.this.f68754d = i11;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i11) {
    }

    public void setOnAddClickListener(b bVar) {
    }

    public void setOnItemClickListener(b bVar) {
    }
}
