package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.wdullaer.materialdatetimepicker.date.MonthView;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MonthAdapter extends RecyclerView.Adapter<b> implements MonthView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f73851a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f73853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f73854c;
    }

    static class b extends RecyclerView.ViewHolder {
        public b(MonthView monthView) {
            super(monthView);
        }

        private boolean l(a aVar, int i11, int i12) {
            return aVar.f73852a == i11 && aVar.f73853b == i12;
        }

        void k(int i11, com.wdullaer.materialdatetimepicker.date.a aVar, a aVar2) {
            int i12 = (aVar.c().get(2) + i11) % 12;
            int iB = ((i11 + aVar.c().get(2)) / 12) + aVar.b();
            ((MonthView) this.itemView).setMonthParams(l(aVar2, iB, i12) ? aVar2.f73854c : -1, iB, i12, aVar.a());
            this.itemView.invalidate();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    public abstract MonthView m(Context context);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i11) {
        bVar.k(i11, null, this.f73851a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i11) {
        MonthView monthViewM = m(viewGroup.getContext());
        monthViewM.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
        monthViewM.setClickable(true);
        monthViewM.setOnDayClickListener(this);
        return new b(monthViewM);
    }
}
