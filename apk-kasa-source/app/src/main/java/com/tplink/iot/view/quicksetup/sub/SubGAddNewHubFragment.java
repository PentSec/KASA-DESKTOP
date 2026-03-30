package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iothub.HubAddChildSelectAdapter;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.iot.databinding.FragmentSubGHubEmptyBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubEmptyViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class SubGAddNewHubFragment extends SubGBaseFragment<FragmentSubGHubEmptyBinding, SubGHubEmptyViewModel> {
    private void Ed(View view) {
        ((FragmentSubGHubEmptyBinding) this.f56515a).f35170f.setText(R.string.onboarding_add_a_hub);
        ((FragmentSubGHubEmptyBinding) this.f56515a).f35168d.setVisibility(8);
        ((FragmentSubGHubEmptyBinding) this.f56515a).f35165a.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = ((SubGHubEmptyViewModel) this.f56516b).q(this.f56518d.J0()).iterator();
        while (it.hasNext()) {
            arrayList.add(new DeviceCategoryBean(it.next()));
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        HubAddChildSelectAdapter hubAddChildSelectAdapter = new HubAddChildSelectAdapter(getActivity(), arrayList);
        hubAddChildSelectAdapter.q(new SelectCategoryNewAdapter.c() { // from class: com.tplink.iot.view.quicksetup.sub.a
            @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter.c
            public final void a(DeviceCategoryBean deviceCategoryBean) {
                this.f56602a.Gd(deviceCategoryBean);
            }
        });
        recyclerView.setAdapter(hubAddChildSelectAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(DeviceCategoryBean deviceCategoryBean) {
        uo.g.q();
        com.tplink.iot.view.quicksetup.base.d.r(requireActivity(), deviceCategoryBean.getDevice());
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGHubEmptyViewModel cd() {
        return (SubGHubEmptyViewModel) ViewModelProviders.of(this).get(SubGHubEmptyViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_hub_empty;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_back) {
            return;
        }
        this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ed(view);
    }
}
