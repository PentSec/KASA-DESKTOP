package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseRecyclerAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a<T> extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f9343a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9345c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Context f9347e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<T> f9344b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f9346d = new C0175a();

    /* JADX INFO: renamed from: com.haibin.calendarview.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseRecyclerAdapter.java */
    class C0175a extends b {
        C0175a() {
        }

        @Override // com.haibin.calendarview.a.b
        public void a(int i11, long j11) {
            if (a.this.f9345c != null) {
                a.this.f9345c.a(i11, j11);
            }
        }
    }

    /* JADX INFO: compiled from: BaseRecyclerAdapter.java */
    static abstract class b implements View.OnClickListener {
        b() {
        }

        public abstract void a(int i11, long j11);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) view.getTag();
            a(viewHolder.getAdapterPosition(), viewHolder.getItemId());
        }
    }

    /* JADX INFO: compiled from: BaseRecyclerAdapter.java */
    interface c {
        void a(int i11, long j11);
    }

    a(Context context) {
        this.f9347e = context;
        this.f9343a = LayoutInflater.from(context);
    }

    final T getItem(int i11) {
        if (i11 < 0 || i11 >= this.f9344b.size()) {
            return null;
        }
        return this.f9344b.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9344b.size();
    }

    final void n(T t11) {
        if (t11 != null) {
            this.f9344b.add(t11);
            notifyItemChanged(this.f9344b.size());
        }
    }

    final List<T> o() {
        return this.f9344b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        p(viewHolder, this.f9344b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        RecyclerView.ViewHolder viewHolderQ = q(viewGroup, i11);
        if (viewHolderQ != null) {
            viewHolderQ.itemView.setTag(viewHolderQ);
            viewHolderQ.itemView.setOnClickListener(this.f9346d);
        }
        return viewHolderQ;
    }

    abstract void p(RecyclerView.ViewHolder viewHolder, T t11, int i11);

    abstract RecyclerView.ViewHolder q(ViewGroup viewGroup, int i11);

    void r(c cVar) {
        this.f9345c = cVar;
    }
}
