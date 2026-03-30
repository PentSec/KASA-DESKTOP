package com.tplink.hellotp.features.onboarding.softap.selectdevice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import en.a;
import sk.k;
import sk.l;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SelectDeviceFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19639q = "SelectDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f19640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SelectDeviceAdapter f19641g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f19642i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19643k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k f19644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19645p = new b();

    class a implements a.d {
        a() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            vk.a aVarP = SelectDeviceFragment.this.f19641g.p(i11);
            SelectDeviceFragment selectDeviceFragment = SelectDeviceFragment.this;
            selectDeviceFragment.f19643k = new c.b(selectDeviceFragment.f19643k).l(aVarP.b()).k();
            if (SelectDeviceFragment.this.f19644o != null) {
                SelectDeviceFragment.this.f19644o.h(SelectDeviceFragment.this.f19643k);
                SelectDeviceFragment.this.f19644o.b();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectDeviceFragment.this.f19644o != null) {
                SelectDeviceFragment.this.f19644o.c0();
            }
        }
    }

    private void Cd() {
        if (this.f19641g == null) {
            this.f19641g = new SelectDeviceAdapter(getContext(), this.f19643k.e0(), this.f19643k.getModel());
        }
        this.f19640f.setAdapter(this.f19641g);
        this.f19640f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f19640f.addItemDecoration(new DividerItemDecoration(getContext(), 1));
        en.a.f(this.f19640f).g(new a());
        if (this.f19641g.getItemCount() == 1) {
            c cVarK = new c.b(this.f19643k).l(this.f19641g.p(0).b()).k();
            this.f19643k = cVarK;
            k kVar = this.f19644o;
            if (kVar != null) {
                kVar.h(cVarK);
                this.f19644o.b();
            }
        }
    }

    public static SelectDeviceFragment Dd(com.tplink.hellotp.features.onboarding.b bVar) {
        SelectDeviceFragment selectDeviceFragment = new SelectDeviceFragment();
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        selectDeviceFragment.setArguments(bundle);
        return selectDeviceFragment;
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19639q;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19644o = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        k kVar = this.f19644o;
        if (kVar == null) {
            return false;
        }
        kVar.c0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19643k = d.b(getArguments());
        return layoutInflater.inflate(j.fragment_softap_select_device, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19642i = new xk.a(view);
        String displayString = this.f19643k.e0().getDisplayString(getContext());
        this.f19642i.d(new b.C0802b().f0(getString(p.wifi_setup_multiple_devices_title, displayString)).c0(getString(p.wifi_setup_multiple_devices_text, displayString)).R(this.f19645p).E());
        this.f19640f = (RecyclerView) view.findViewById(i.list_devices);
        Cd();
    }
}
