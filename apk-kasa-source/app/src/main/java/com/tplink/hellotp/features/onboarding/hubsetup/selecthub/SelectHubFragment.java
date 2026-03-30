package com.tplink.hellotp.features.onboarding.hubsetup.selecthub;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import en.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SelectHubFragment extends TPFragment implements fj.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18966p = "SelectHubFragment";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18967q = SelectHubFragment.class.getSimpleName() + ".KEY_DEVICE_LIST";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private fj.a f18968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RecyclerView f18969g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SelectHubAdapter f18970i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeviceContext> f18971k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f18972o = new b();

    class a implements a.d {
        a() {
        }

        @Override // en.a.d
        public void W9(RecyclerView recyclerView, int i11, View view) {
            ij.a aVarN = SelectHubFragment.this.f18970i.n(i11);
            if (SelectHubFragment.this.f18968f != null) {
                SelectHubFragment.this.f18968f.e1(aVarN.a());
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectHubFragment.this.f18968f != null) {
                SelectHubFragment.this.f18968f.a0();
            }
        }
    }

    private void Ad() {
        if (this.f18970i == null) {
            if (w0().isEmpty()) {
                getActivity().finish();
            }
            this.f18970i = new SelectHubAdapter(getContext(), AddDeviceViewType.DEVICE_CAMERA_HUB, w0());
        }
        this.f18969g.setAdapter(this.f18970i);
        this.f18969g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18969g.addItemDecoration(new DividerItemDecoration(getContext(), 1));
        en.a.f(this.f18969g).g(new a());
    }

    public static SelectHubFragment Cd(ArrayList<DeviceContext> arrayList) {
        SelectHubFragment selectHubFragment = new SelectHubFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(f18967q, arrayList);
        selectHubFragment.setArguments(bundle);
        return selectHubFragment;
    }

    private List<ij.a> w0() {
        if (this.f18971k.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (DeviceContext deviceContext : this.f18971k) {
            if (DeviceRegistry.IOT_HUB.equals(deviceContext.getDeviceType())) {
                arrayList.add(new ij.a(deviceContext));
            }
        }
        return arrayList;
    }

    private List<DeviceContext> yd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f18967q;
            if (arguments.containsKey(str)) {
                return (List) getArguments().getSerializable(str);
            }
        }
        return Collections.emptyList();
    }

    @Override // fj.b
    public void Ic(fj.a aVar) {
        this.f18968f = aVar;
    }

    @Override // fj.b
    public String f() {
        return f18966p;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        fj.a aVar = this.f18968f;
        if (aVar == null) {
            return false;
        }
        aVar.a0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18971k = yd();
        return layoutInflater.inflate(j.fragment_select_hub, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.kh300_multi_hubs_title)).c0(getString(p.kh300_multi_hubs_msg)).G(h.ic_arrow_back).R(this.f18972o).E());
        this.f18969g = (RecyclerView) view.findViewById(i.list_devices);
        Ad();
    }
}
