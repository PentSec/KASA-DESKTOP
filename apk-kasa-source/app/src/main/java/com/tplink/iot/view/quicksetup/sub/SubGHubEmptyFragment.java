package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iothub.HubAddChildSelectAdapter;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.iot.databinding.FragmentSubGHubEmptyBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubEmptyViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGHubEmptyFragment extends SubGBaseFragment<FragmentSubGHubEmptyBinding, SubGHubEmptyViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f56523e;

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd(List<BaseALIoTDevice> list) {
        boolean z11 = true;
        if (list == null || list.isEmpty()) {
            Sd(true);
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
        Sd(z11);
    }

    private void Ld(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = ((SubGHubEmptyViewModel) this.f56516b).q(this.f56518d.J0()).iterator();
        while (it.hasNext()) {
            arrayList.add(new DeviceCategoryBean(it.next()));
        }
        this.f56523e = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f56523e.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        HubAddChildSelectAdapter hubAddChildSelectAdapter = new HubAddChildSelectAdapter(getActivity(), arrayList);
        hubAddChildSelectAdapter.q(new SelectCategoryNewAdapter.c() { // from class: com.tplink.iot.view.quicksetup.sub.h
            @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter.c
            public final void a(DeviceCategoryBean deviceCategoryBean) {
                this.f56715a.Od(deviceCategoryBean);
            }
        });
        this.f56523e.setAdapter(hubAddChildSelectAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(DeviceCategoryBean deviceCategoryBean) {
        uo.g.q();
        com.tplink.iot.view.quicksetup.base.d.r(requireActivity(), deviceCategoryBean.getDevice());
    }

    private void Sd(boolean z11) {
        ((FragmentSubGHubEmptyBinding) this.f56515a).f35169e.setVisibility(z11 ? 0 : 8);
    }

    private void Wd() {
        ((SubGHubEmptyViewModel) this.f56516b).p().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56717a.Gd((List) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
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
        Yc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f56517c.Le();
        Ld(view);
        Wd();
    }
}
