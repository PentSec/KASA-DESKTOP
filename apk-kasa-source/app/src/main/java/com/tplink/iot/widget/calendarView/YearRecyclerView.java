package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.calendarView.a;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public final class YearRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f63004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f63005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f63006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeZone f63007d;

    class a implements a.c {
        a() {
        }

        @Override // com.tplink.iot.widget.calendarView.a.c
        public void a(int i11, long j11) {
            Month item;
            if (YearRecyclerView.this.f63006c == null || YearRecyclerView.this.f63004a == null || (item = YearRecyclerView.this.f63005b.getItem(i11)) == null || !com.tplink.iot.widget.calendarView.b.C(item.getYear(), item.getMonth(), YearRecyclerView.this.f63004a.x(), YearRecyclerView.this.f63004a.z(), YearRecyclerView.this.f63004a.s(), YearRecyclerView.this.f63004a.u())) {
                return;
            }
            YearRecyclerView.this.f63006c.a(item.getYear(), item.getMonth());
            YearRecyclerView.this.f63004a.getClass();
        }
    }

    interface b {
        void a(int i11, int i12);
    }

    public YearRecyclerView(Context context) {
        this(context, null);
    }

    final void d(int i11) {
        java.util.Calendar calendar = java.util.Calendar.getInstance(this.f63007d);
        for (int i12 = 1; i12 <= 12; i12++) {
            calendar.set(i11, i12 - 1, 1);
            int iG = com.tplink.iot.widget.calendarView.b.g(i11, i12);
            Month month = new Month();
            month.setDiff(com.tplink.iot.widget.calendarView.b.m(i11, i12, this.f63004a.R(), this.f63007d));
            month.setCount(iG);
            month.setMonth(i12);
            month.setYear(i11);
            this.f63005b.n(month);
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
        for (Month month : this.f63005b.o()) {
            month.setDiff(com.tplink.iot.widget.calendarView.b.m(month.getYear(), month.getMonth(), this.f63004a.R(), this.f63007d));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i12);
        this.f63005b.t(View.MeasureSpec.getSize(i11) / 3, size / 4);
    }

    final void setOnMonthSelectedListener(b bVar) {
        this.f63006c = bVar;
    }

    public void setTimeZone(TimeZone timeZone) {
        this.f63007d = timeZone;
    }

    final void setup(c cVar) {
        this.f63004a = cVar;
        this.f63005b.u(cVar);
    }

    public YearRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63007d = TimeZone.getDefault();
        this.f63005b = new d(context);
        setLayoutManager(new GridLayoutManager(context, 3));
        setAdapter(this.f63005b);
        this.f63005b.r(new a());
    }
}
