package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: YearViewAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
final class d extends com.tplink.iot.widget.calendarView.a<Month> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f63092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63093g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f63094i;

    /* JADX INFO: compiled from: YearViewAdapter.java */
    private static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        YearView f63095a;

        a(View view, c cVar) {
            super(view);
            YearView yearView = (YearView) view;
            this.f63095a = yearView;
            yearView.setup(cVar);
        }
    }

    d(Context context) {
        super(context);
    }

    @Override // com.tplink.iot.widget.calendarView.a
    RecyclerView.ViewHolder q(ViewGroup viewGroup, int i11) {
        View defaultYearView;
        if (TextUtils.isEmpty(this.f63092f.X())) {
            defaultYearView = new DefaultYearView(this.f63038e);
        } else {
            try {
                defaultYearView = (YearView) this.f63092f.W().getConstructor(Context.class).newInstance(this.f63038e);
            } catch (Exception e11) {
                e11.printStackTrace();
                defaultYearView = new DefaultYearView(this.f63038e);
            }
        }
        defaultYearView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new a(defaultYearView, this.f63092f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.tplink.iot.widget.calendarView.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void p(RecyclerView.ViewHolder viewHolder, Month month, int i11) {
        YearView yearView = ((a) viewHolder).f63095a;
        yearView.c(month.getYear(), month.getMonth());
        yearView.e(this.f63093g, this.f63094i);
    }

    final void t(int i11, int i12) {
        this.f63093g = i11;
        this.f63094i = i12;
    }

    final void u(c cVar) {
        this.f63092f = cVar;
    }
}
