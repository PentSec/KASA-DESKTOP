package com.booking.rtlviewpager;

import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.text.TextUtilsCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RtlViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Map<ViewPager.OnPageChangeListener, d> f2644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private DataSetObserver f2645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2646c;

    private static class b extends DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final c f2647a;

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            this.f2647a.c();
        }

        private b(@NonNull c cVar) {
            this.f2647a = cVar;
        }
    }

    private class c extends com.booking.rtlviewpager.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2648b;

        public c(@NonNull PagerAdapter pagerAdapter) {
            super(pagerAdapter);
            this.f2648b = pagerAdapter.getCount();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            int count = getCount();
            int i11 = this.f2648b;
            if (count != i11) {
                RtlViewPager.this.setCurrentItemWithoutNotification(Math.max(0, i11 - 1));
                this.f2648b = count;
            }
        }

        private int d(int i11) {
            return (getCount() - i11) - 1;
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
            super.destroyItem(viewGroup, d(i11), obj);
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            int itemPosition = super.getItemPosition(obj);
            return itemPosition < 0 ? itemPosition : d(itemPosition);
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int i11) {
            return super.getPageTitle(d(i11));
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public float getPageWidth(int i11) {
            return super.getPageWidth(d(i11));
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            return super.instantiateItem(viewGroup, d(i11));
        }

        @Override // com.booking.rtlviewpager.a, androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup viewGroup, int i11, Object obj) {
            super.setPrimaryItem(viewGroup, (this.f2648b - i11) - 1, obj);
        }
    }

    private class d implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final ViewPager.OnPageChangeListener f2650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2651b;

        private int a(int i11) {
            return RtlViewPager.this.getAdapter() == null ? i11 : (r0.getCount() - i11) - 1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            if (RtlViewPager.this.f2646c) {
                return;
            }
            this.f2650a.onPageScrollStateChanged(i11);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
            if (RtlViewPager.this.f2646c) {
                return;
            }
            if (f11 == 0.0f && i12 == 0) {
                this.f2651b = a(i11);
            } else {
                this.f2651b = a(i11 + 1);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = this.f2650a;
            int i13 = this.f2651b;
            if (f11 > 0.0f) {
                f11 = 1.0f - f11;
            }
            onPageChangeListener.onPageScrolled(i13, f11, i12);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            if (RtlViewPager.this.f2646c) {
                return;
            }
            this.f2650a.onPageSelected(a(i11));
        }

        private d(@NonNull ViewPager.OnPageChangeListener onPageChangeListener) {
            this.f2650a = onPageChangeListener;
            this.f2651b = -1;
        }
    }

    public RtlViewPager(Context context) {
        super(context);
        this.f2644a = new ArrayMap(1);
    }

    private int c(int i11) {
        if (i11 < 0 || !d()) {
            return i11;
        }
        if (getAdapter() == null) {
            return 0;
        }
        return (getAdapter().getCount() - i11) - 1;
    }

    private void e(PagerAdapter pagerAdapter) {
        if ((pagerAdapter instanceof c) && this.f2645b == null) {
            b bVar = new b((c) pagerAdapter);
            this.f2645b = bVar;
            pagerAdapter.registerDataSetObserver(bVar);
            ((c) pagerAdapter).c();
        }
    }

    private void f() {
        DataSetObserver dataSetObserver;
        PagerAdapter adapter = super.getAdapter();
        if (!(adapter instanceof c) || (dataSetObserver = this.f2645b) == null) {
            return;
        }
        adapter.unregisterDataSetObserver(dataSetObserver);
        this.f2645b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentItemWithoutNotification(int i11) {
        this.f2646c = true;
        setCurrentItem(i11, false);
        this.f2646c = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void addOnPageChangeListener(@NonNull ViewPager.OnPageChangeListener onPageChangeListener) {
        if (d()) {
            d dVar = new d(onPageChangeListener);
            this.f2644a.put(onPageChangeListener, dVar);
            onPageChangeListener = dVar;
        }
        super.addOnPageChangeListener(onPageChangeListener);
    }

    protected boolean d() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(getContext().getResources().getConfiguration().locale) == 1;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void fakeDragBy(float f11) {
        if (!d()) {
            f11 = -f11;
        }
        super.fakeDragBy(f11);
    }

    @Override // androidx.viewpager.widget.ViewPager
    @Nullable
    public PagerAdapter getAdapter() {
        PagerAdapter adapter = super.getAdapter();
        return adapter instanceof c ? ((c) adapter).a() : adapter;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        return c(super.getCurrentItem());
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        e(super.getAdapter());
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void removeOnPageChangeListener(@NonNull ViewPager.OnPageChangeListener onPageChangeListener) {
        if (d()) {
            onPageChangeListener = this.f2644a.remove(onPageChangeListener);
        }
        super.removeOnPageChangeListener(onPageChangeListener);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(@Nullable PagerAdapter pagerAdapter) {
        f();
        boolean z11 = pagerAdapter != null && d();
        if (z11) {
            c cVar = new c(pagerAdapter);
            e(cVar);
            pagerAdapter = cVar;
        }
        super.setAdapter(pagerAdapter);
        if (z11) {
            setCurrentItemWithoutNotification(0);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11, boolean z11) {
        super.setCurrentItem(c(i11), z11);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i11) {
        super.setCurrentItem(c(i11));
    }

    public RtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2644a = new ArrayMap(1);
    }
}
