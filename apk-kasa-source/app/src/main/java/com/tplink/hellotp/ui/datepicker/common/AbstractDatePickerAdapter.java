package com.tplink.hellotp.ui.datepicker.common;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import jn.a;
import jn.c;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDatePickerAdapter<VM extends c, VH extends RecyclerView.ViewHolder & a<VM>> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<VM> f22468a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22468a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh2, int i11) {
        ((a) vh2).i(this.f22468a.get(i11));
    }
}
