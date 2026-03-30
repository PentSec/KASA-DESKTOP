package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.haibin.calendarview.a;

/* JADX INFO: loaded from: classes2.dex */
public final class YearRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f9315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f9316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f9317c;

    class a implements a.c {
        a() {
        }

        @Override // com.haibin.calendarview.a.c
        public void a(int i11, long j11) {
            Month item;
            if (YearRecyclerView.this.f9317c == null || YearRecyclerView.this.f9315a == null || (item = YearRecyclerView.this.f9316b.getItem(i11)) == null || !com.haibin.calendarview.b.F(item.getYear(), item.getMonth(), YearRecyclerView.this.f9315a.x(), YearRecyclerView.this.f9315a.z(), YearRecyclerView.this.f9315a.s(), YearRecyclerView.this.f9315a.u())) {
                return;
            }
            YearRecyclerView.this.f9317c.a(item.getYear(), item.getMonth());
            YearRecyclerView.this.f9315a.getClass();
        }
    }

    interface b {
        void a(int i11, int i12);
    }

    public YearRecyclerView(Context context) {
        this(context, null);
    }

    final void d(int i11) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        for (int i12 = 1; i12 <= 12; i12++) {
            calendar.set(i11, i12 - 1, 1);
            int iG = com.haibin.calendarview.b.g(i11, i12);
            Month month = new Month();
            month.setDiff(com.haibin.calendarview.b.m(i11, i12, this.f9315a.S()));
            month.setCount(iG);
            month.setMonth(i12);
            month.setYear(i11);
            this.f9316b.n(month);
        }
    }

    void e() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    final void f() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            YearView yearView = (YearView) getChildAt(i11);
            yearView.o();
            yearView.invalidate();
        }
    }

    final void g() {
        for (Month month : this.f9316b.o()) {
            month.setDiff(com.haibin.calendarview.b.m(month.getYear(), month.getMonth(), this.f9315a.S()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i12);
        this.f9316b.t(View.MeasureSpec.getSize(i11) / 3, size / 4);
    }

    final void setOnMonthSelectedListener(b bVar) {
        this.f9317c = bVar;
    }

    final void setup(c cVar) {
        this.f9315a = cVar;
        this.f9316b.u(cVar);
    }

    public YearRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9316b = new l(context);
        setLayoutManager(new GridLayoutManager(context, 3));
        setAdapter(this.f9316b);
        this.f9316b.r(new a());
    }
}
