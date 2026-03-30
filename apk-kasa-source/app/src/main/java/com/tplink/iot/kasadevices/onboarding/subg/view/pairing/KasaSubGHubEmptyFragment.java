package com.tplink.iot.kasadevices.onboarding.subg.view.pairing;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.iot.databinding.FragmentKasaSubgHubEmptyBinding;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaDeviceModelAdapter;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubEmptyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGHubEmptyFragment extends KasaSubGBaseFragment<FragmentKasaSubgHubEmptyBinding, SubGHubEmptyViewModel> implements rp.a<od.k> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f44654e;

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd(List<BaseALIoTDevice> list) {
        boolean z11 = true;
        if (list == null || list.isEmpty()) {
            Ld(true);
            return;
        }
        Iterator<BaseALIoTDevice> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            } else if (it.next().isUserRoleTypeDevice()) {
                break;
            }
        }
        Ld(z11);
    }

    private void Ed(View view) {
        ArrayList arrayList = new ArrayList();
        for (String str : ((SubGHubEmptyViewModel) this.f44595b).r(this.f44597d.J0())) {
            AddDeviceViewType addDeviceViewTypeE = yr.d.e(str);
            if (addDeviceViewTypeE != null) {
                arrayList.add(new od.k(str, addDeviceViewTypeE));
            }
        }
        this.f44654e = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f44654e.setLayoutManager(new GridLayoutManager(getActivity(), (arrayList.size() <= 0 || arrayList.size() > 2) ? 3 : arrayList.size()));
        KasaDeviceModelAdapter kasaDeviceModelAdapter = new KasaDeviceModelAdapter(requireContext(), arrayList);
        kasaDeviceModelAdapter.D(this);
        this.f44654e.setAdapter(kasaDeviceModelAdapter);
    }

    private void Od() {
        ((SubGHubEmptyViewModel) this.f44595b).p().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.kasadevices.onboarding.subg.view.pairing.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f44671a.Dd((List) obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public SubGHubEmptyViewModel gd() {
        return (SubGHubEmptyViewModel) ViewModelProviders.of(this).get(SubGHubEmptyViewModel.class);
    }

    @Override // rp.a
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public void T4(od.k kVar) {
        ns.a.a(getActivity(), kVar.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_subg_hub_empty;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.image_nav_back) {
            return;
        }
        Zc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f44596c.Le();
        Ed(view);
        Od();
    }

    private void Ld(boolean z11) {
    }
}
