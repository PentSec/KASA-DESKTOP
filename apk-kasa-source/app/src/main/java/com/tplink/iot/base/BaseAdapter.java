package com.tplink.iot.base;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseAdapter<T> extends RecyclerView.Adapter<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f24817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24818b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24820d;

    public static class VH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SparseArray<View> f24821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f24822b;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(b bVar, View view) {
            bVar.r8(getLayoutPosition(), view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(b bVar, View view) {
            bVar.r8(getLayoutPosition(), view);
        }

        /* JADX WARN: Incorrect return type in method signature: <T:Landroid/view/View;>(ILcom/tplink/iot/base/BaseAdapter$b;)TT; */
        public View m(int i11, final b bVar) {
            View viewFindViewById = this.f24821a.get(i11);
            if (viewFindViewById == null) {
                viewFindViewById = this.f24822b.findViewById(i11);
                if (bVar != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: wp.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f92246a.n(bVar, view);
                        }
                    });
                }
                this.f24821a.put(i11, viewFindViewById);
            }
            return viewFindViewById;
        }

        public void p(final b bVar) {
            this.f24822b.setOnClickListener(new View.OnClickListener() { // from class: wp.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f92248a.o(bVar, view);
                }
            });
        }

        private VH(View view) {
            super(view);
            this.f24822b = view;
            this.f24821a = new SparseArray<>();
        }
    }

    public interface b {
        <T> void r8(int i11, View view);
    }

    public BaseAdapter(List<T> list) {
        this.f24817a = list;
    }

    public T getItem(int i11) {
        if (this.f24817a == null) {
            this.f24817a = new ArrayList();
        }
        return this.f24817a.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24817a.size();
    }

    public abstract void m(VH vh2, T t11, int i11);

    public VH n(ViewGroup viewGroup, int i11, boolean z11, int i12) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
        if (z11) {
            if (this.f24820d == 0) {
                this.f24820d = viewGroup.getWidth() / i12;
            }
            viewInflate.getLayoutParams().width = this.f24820d;
        }
        return new VH(viewInflate);
    }

    public abstract int o(int i11);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(VH vh2, int i11) {
        m(vh2, this.f24817a.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public VH onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return n(viewGroup, o(i11), this.f24818b, this.f24819c);
    }

    public void r(int i11) {
        this.f24819c = i11;
    }

    public void s(boolean z11) {
        this.f24818b = z11;
    }

    public void t(List<T> list) {
        this.f24817a = list;
        notifyDataSetChanged();
    }
}
