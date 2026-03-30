package com.tplink.hellotp.ui.picker.list;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import un.b;
import un.c;
import un.d;
import wn.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPickerListAdapter<VM extends b<?>, VH extends RecyclerView.ViewHolder & d<VM>> extends ListAdapter<VM, VH> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f22661f = "AbstractPickerListAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f22662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected a f22663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<VM> f22664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f22665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected DiffUtil.ItemCallback<VM> f22666e;

    protected AbstractPickerListAdapter(Context context, boolean z11, DiffUtil.ItemCallback<VM> itemCallback) {
        super(itemCallback);
        this.f22666e = itemCallback;
        this.f22662a = context;
        if (z11) {
            this.f22663b = new wn.c();
        } else {
            this.f22663b = new a();
        }
        this.f22663b.h(true);
        this.f22664c = new ArrayList();
    }

    private boolean r() {
        return this.f22663b instanceof wn.c;
    }

    private void v(int i11, boolean z11) {
        this.f22663b.i(i11, 0L, z11);
    }

    private void w() {
        List<Integer> listD = this.f22663b.d();
        for (int i11 = 0; i11 < this.f22664c.size(); i11++) {
            VM vm2 = this.f22664c.get(i11);
            if (listD.contains(Integer.valueOf(i11))) {
                vm2.b(true);
            } else {
                vm2.b(false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22664c.size();
    }

    public void m() {
        this.f22663b.c();
        w();
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    @Nullable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public VM getItem(int i11) {
        try {
            return this.f22664c.get(i11);
        } catch (IndexOutOfBoundsException e11) {
            r.b(f22661f, r.d(e11));
            return null;
        }
    }

    @NonNull
    public List<VM> o() {
        List<VM> list = this.f22664c;
        return list == null ? new ArrayList() : list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh2, int i11) {
        VM vm2 = this.f22664c.get(i11);
        ((d) vh2).g(vm2);
        try {
            wn.b bVar = (wn.b) vh2;
            this.f22663b.a(bVar, i11);
            this.f22663b.j(bVar, vm2.getIsSelected());
        } catch (ClassCastException e11) {
            r.b(f22661f, r.d(e11));
        }
    }

    @NonNull
    public List<VM> p() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f22664c.size(); i11++) {
            VM vm2 = this.f22664c.get(i11);
            if (vm2.getIsSelected()) {
                arrayList.add(vm2);
            }
        }
        return arrayList;
    }

    public boolean q() {
        return !this.f22663b.d().isEmpty();
    }

    public void s(int i11, boolean z11) {
        VM vm2;
        List<VM> list = this.f22664c;
        if (list == null || i11 < 0 || i11 >= list.size() || (vm2 = this.f22664c.get(i11)) == null) {
            return;
        }
        if (r()) {
            m();
        }
        vm2.b(z11);
        v(i11, z11);
        if (r()) {
            notifyDataSetChanged();
        } else {
            notifyItemChanged(i11);
        }
        c cVar = this.f22665d;
        if (cVar != null) {
            cVar.y(this.f22663b.d().size());
        }
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(@Nullable List<VM> list) {
        super.submitList(list != null ? new ArrayList(list) : null);
    }

    public void t(List<VM> list) {
        this.f22664c = list;
    }

    public void u(c cVar) {
        this.f22665d = cVar;
    }

    protected AbstractPickerListAdapter(Context context, boolean z11) {
        this(context, z11, new DefaultPickerListDiffItemCallback());
    }
}
