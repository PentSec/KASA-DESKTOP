package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: YearViewAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
final class l extends com.haibin.calendarview.a<Month> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f9449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9450g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9451i;

    /* JADX INFO: compiled from: YearViewAdapter.java */
    private static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        YearView f9452a;

        a(View view, c cVar) {
            super(view);
            YearView yearView = (YearView) view;
            this.f9452a = yearView;
            yearView.setup(cVar);
        }
    }

    l(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.a
    RecyclerView.ViewHolder q(ViewGroup viewGroup, int i11) {
        View defaultYearView;
        if (TextUtils.isEmpty(this.f9449f.Y())) {
            defaultYearView = new DefaultYearView(this.f9347e);
        } else {
            try {
                defaultYearView = (YearView) this.f9449f.X().getConstructor(Context.class).newInstance(this.f9347e);
            } catch (Exception e11) {
                e11.printStackTrace();
                defaultYearView = new DefaultYearView(this.f9347e);
            }
        }
        defaultYearView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new a(defaultYearView, this.f9449f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.haibin.calendarview.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void p(RecyclerView.ViewHolder viewHolder, Month month, int i11) {
        YearView yearView = ((a) viewHolder).f9452a;
        yearView.c(month.getYear(), month.getMonth());
        yearView.e(this.f9450g, this.f9451i);
    }

    final void t(int i11, int i12) {
        this.f9450g = i11;
        this.f9451i = i12;
    }

    final void u(c cVar) {
        this.f9449f = cVar;
    }
}
