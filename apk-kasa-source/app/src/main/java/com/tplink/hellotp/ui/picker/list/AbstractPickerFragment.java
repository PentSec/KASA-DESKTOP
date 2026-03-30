package com.tplink.hellotp.ui.picker.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.hellotp.util.r;
import en.a;
import java.util.List;
import tn.a;
import u7.h;
import u7.i;
import u7.j;
import un.b;
import un.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPickerFragment<VM extends b, V extends c, P extends com.tplink.hellotp.ui.mvp.b<V>> extends AbstractMvpFragment<V, P> implements a, View.OnClickListener, a.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f22654s = "AbstractPickerFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f22655i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f22656k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ViewFlipper f22657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected AbstractPickerListAdapter f22658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected BaseDeviceSectionedAdapter f22659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private un.a f22660r;

    private boolean Gd() {
        return this.f22657o.getDisplayedChild() == 1;
    }

    @Nullable
    private VM Ld(int i11) {
        return (VM) this.f22658p.getItem(Od(i11));
    }

    private int Od(int i11) {
        return this.f22659q.q(i11);
    }

    private void ce() {
        this.f22655i.setOnClickListener(this);
        this.f22655i.setEnabled(this.f22658p.q() || Gd());
    }

    private void fe() {
        if (this.f22659q == null) {
            this.f22659q = new BaseDeviceSectionedAdapter(getActivity(), j.layout_common_picker_header_item, this.f22658p);
        }
        this.f22656k.setAdapter(this.f22659q);
    }

    protected abstract AbstractPickerListAdapter Cd();

    protected int Dd() {
        return j.fragment_common_page_picker_list;
    }

    protected void Ed() {
        if (this.f22660r != null) {
            List<VM> listP = this.f22658p.p();
            if (listP.size() != 1) {
                this.f22660r.Q6(listP);
            } else {
                this.f22660r.v8(listP.get(0));
            }
        }
    }

    @Override // tn.a
    public int K() {
        return i.button_primary;
    }

    public void Sd(List<VM> list, List<SimpleSectionedRecyclerViewAdapter.c> list2) {
        this.f22658p.t(list);
        this.f22659q.r((SimpleSectionedRecyclerViewAdapter.c[]) list2.toArray(new SimpleSectionedRecyclerViewAdapter.c[list2.size()]));
        this.f22659q.notifyDataSetChanged();
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i11);
        if (objFindViewHolderForAdapterPosition != null && (objFindViewHolderForAdapterPosition instanceof d)) {
            try {
                d dVar = (d) objFindViewHolderForAdapterPosition;
                un.b bVarLd = Ld(i11);
                if (bVarLd != null && bVarLd.getIsSelectable()) {
                    boolean z11 = !dVar.c();
                    dVar.b(z11);
                    int iOd = Od(i11);
                    if (iOd != -1) {
                        this.f22658p.s(iOd, z11);
                    }
                    this.f22655i.setEnabled(this.f22658p.q());
                }
            } catch (ClassCastException e11) {
                r.b(f22654s, r.d(e11));
            }
        }
    }

    public void Wd(un.a aVar) {
        this.f22660r = aVar;
    }

    protected void de(RecyclerView recyclerView) {
        recyclerView.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
        en.a.f(recyclerView).g(this);
        AbstractPickerListAdapter abstractPickerListAdapterCd = Cd();
        this.f22658p = abstractPickerListAdapterCd;
        recyclerView.setAdapter(abstractPickerListAdapterCd);
    }

    public void onClick(View view) {
        if (view.getId() == i.button_primary) {
            Ed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(Dd(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f22657o = (ViewFlipper) view.findViewById(i.view_flipper);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.view_list);
        this.f22656k = recyclerView;
        de(recyclerView);
        fe();
        this.f22655i = (TextView) view.findViewById(i.button_primary);
        ce();
    }
}
