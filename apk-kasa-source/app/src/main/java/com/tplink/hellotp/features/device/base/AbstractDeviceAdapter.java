package com.tplink.hellotp.features.device.base;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import xa.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceAdapter<VM extends a, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12603c = "AbstractDeviceAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f12604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<VM> f12605b;

    public AbstractDeviceAdapter(List<VM> list, int i11) {
        if (list != null) {
            this.f12605b = list;
        } else {
            this.f12605b = new ArrayList();
        }
        this.f12604a = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f12605b.size();
    }

    public List<VM> m() {
        return this.f12605b;
    }

    protected View n(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh2, int i11) {
        try {
            ((AbstractDeviceItemView) vh2.itemView).f(this.f12605b.get(i11));
        } catch (IndexOutOfBoundsException e11) {
            r.b(f12603c, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VH onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new BaseDeviceItemViewHolder(n(viewGroup, this.f12604a));
    }
}
