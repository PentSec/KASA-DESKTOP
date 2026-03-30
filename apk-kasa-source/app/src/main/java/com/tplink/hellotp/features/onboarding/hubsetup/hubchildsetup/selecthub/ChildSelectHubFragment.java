package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.selecthub;

import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import en.a;
import gj.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ChildSelectHubFragment extends TPFragment implements c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f18943p = "ChildSelectHubFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gj.b f18944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f18945g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ChildSelectHubAdapter f18946i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BaseDeviceSectionedAdapter f18947k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f18948o = new b();

    class a implements a.d {
        a() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            hj.a aVarGd = ChildSelectHubFragment.this.Gd(i11);
            if (aVarGd == null || ChildSelectHubFragment.this.f18944f == null) {
                return;
            }
            ChildSelectHubFragment.this.f18944f.e1(aVarGd.b());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChildSelectHubFragment.this.getActivity().onBackPressed();
        }
    }

    @NonNull
    private List<hj.a> Ad(List<DeviceContext> list) {
        return (list == null || list.isEmpty()) ? Collections.emptyList() : hj.a.a(list);
    }

    private void Cd(List<DeviceContext> list) {
        if (this.f18946i == null) {
            List<hj.a> listAd = Ad(list);
            if (listAd.isEmpty()) {
                getActivity().finish();
            }
            this.f18946i = new ChildSelectHubAdapter(listAd, new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()));
        }
        this.f18945g.setAdapter(this.f18946i);
        this.f18945g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18945g.addItemDecoration(new DividerItemDecoration(getContext(), 1));
    }

    public static ChildSelectHubFragment Dd() {
        Bundle bundle = new Bundle();
        ChildSelectHubFragment childSelectHubFragment = new ChildSelectHubFragment();
        childSelectHubFragment.setArguments(bundle);
        return childSelectHubFragment;
    }

    private int Ed(int i11) {
        BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = this.f18947k;
        if (baseDeviceSectionedAdapter != null) {
            return baseDeviceSectionedAdapter.q(i11);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public hj.a Gd(int i11) {
        int iEd = Ed(i11);
        if (iEd < 0) {
            return null;
        }
        return this.f18946i.m(iEd);
    }

    private void Ld() {
        en.a.f(this.f18945g).g(new a());
    }

    private void Od(Pair<List<DeviceContext>, Integer> pair) {
        ArrayList arrayList = new ArrayList();
        int size = ((List) pair.first).size();
        int iIntValue = ((Integer) pair.second).intValue();
        if (iIntValue < size) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(iIntValue, getString(p.kc300_select_a_hub_unavailable_hub_section)));
        }
        if (this.f18947k == null) {
            this.f18947k = new BaseDeviceSectionedAdapter(getContext(), j.view_select_hub_header, this.f18946i);
        }
        this.f18947k.r((SimpleSectionedRecyclerViewAdapter.c[]) arrayList.toArray(new SimpleSectionedRecyclerViewAdapter.c[arrayList.size()]));
        this.f18947k.notifyDataSetChanged();
        this.f18945g.setAdapter(this.f18947k);
    }

    private Pair<List<DeviceContext>, Integer> yd() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (DeviceContext deviceContext : t7.a.e(DeviceRegistry.IOT_HUB)) {
            if (gj.a.a(deviceContext)) {
                arrayList2.add(deviceContext);
            } else {
                arrayList.add(deviceContext);
            }
        }
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return new Pair<>(arrayList3, Integer.valueOf(arrayList3.size() - arrayList2.size()));
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
        this.f18944f = bVar;
    }

    @Override // gj.c
    public String f() {
        return f18943p;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_child_select_hub, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.kc300_select_a_hub_title)).c0(getString(p.kc300_select_a_hub_msg)).G(h.ic_arrow_back).R(this.f18948o).E());
        this.f18945g = (RecyclerView) view.findViewById(i.list_devices);
        Pair<List<DeviceContext>, Integer> pairYd = yd();
        Cd((List) pairYd.first);
        Od(pairYd);
        Ld();
    }
}
