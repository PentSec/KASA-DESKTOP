package com.tumblr.bookends;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.google.android.exoplayer2.PlaybackException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Bookends<T extends RecyclerView.Adapter> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f73730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<View> f73731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<View> f73732c;

    class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }
    }

    class b extends RecyclerView.ViewHolder {
        b(View view) {
            super(view);
        }
    }

    private boolean m(int i11) {
        return i11 >= -2000 && i11 < this.f73732c.size() + (-2000);
    }

    private boolean n(int i11) {
        return i11 >= -1000 && i11 < this.f73731b.size() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f73731b.size() + this.f73730a.getItemCount() + this.f73732c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return i11 < this.f73731b.size() ? i11 + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED : i11 < this.f73731b.size() + this.f73730a.getItemCount() ? this.f73730a.getItemViewType(i11 - this.f73731b.size()) : ((i11 - 2000) - this.f73731b.size()) - this.f73730a.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (i11 >= this.f73731b.size() && i11 < this.f73731b.size() + this.f73730a.getItemCount()) {
            this.f73730a.onBindViewHolder(viewHolder, i11 - this.f73731b.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        if (n(i11)) {
            return new a(this.f73731b.get(Math.abs(i11 + 1000)));
        }
        if (!m(i11)) {
            return this.f73730a.onCreateViewHolder(viewGroup, i11);
        }
        return new b(this.f73732c.get(Math.abs(i11 + PlaybackException.ERROR_CODE_IO_UNSPECIFIED)));
    }
}
