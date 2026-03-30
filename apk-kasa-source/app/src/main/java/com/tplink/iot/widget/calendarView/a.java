package com.tplink.iot.widget.calendarView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseRecyclerAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
abstract class a<T> extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    LayoutInflater f63034a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f63036c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Context f63038e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<T> f63035b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f63037d = new C0401a();

    /* JADX INFO: renamed from: com.tplink.iot.widget.calendarView.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseRecyclerAdapter.java */
    class C0401a extends b {
        C0401a() {
        }

        @Override // com.tplink.iot.widget.calendarView.a.b
        public void a(int i11, long j11) {
            if (a.this.f63036c != null) {
                a.this.f63036c.a(i11, j11);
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
        this.f63038e = context;
        this.f63034a = LayoutInflater.from(context);
    }

    final T getItem(int i11) {
        if (i11 < 0 || i11 >= this.f63035b.size()) {
            return null;
        }
        return this.f63035b.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f63035b.size();
    }

    final void n(T t11) {
        if (t11 != null) {
            this.f63035b.add(t11);
            notifyItemChanged(this.f63035b.size());
        }
    }

    final List<T> o() {
        return this.f63035b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        p(viewHolder, this.f63035b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        RecyclerView.ViewHolder viewHolderQ = q(viewGroup, i11);
        if (viewHolderQ != null) {
            viewHolderQ.itemView.setTag(viewHolderQ);
            viewHolderQ.itemView.setOnClickListener(this.f63037d);
        }
        return viewHolderQ;
    }

    abstract void p(RecyclerView.ViewHolder viewHolder, T t11, int i11);

    abstract RecyclerView.ViewHolder q(ViewGroup viewGroup, int i11);

    void r(c cVar) {
        this.f63036c = cVar;
    }
}
