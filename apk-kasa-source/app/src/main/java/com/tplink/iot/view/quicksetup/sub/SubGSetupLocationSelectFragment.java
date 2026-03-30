package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentSubGSetupLocationSelectBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupLocationCustomViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSetupLocationSelectFragment extends SubGBaseFragment<FragmentSubGSetupLocationSelectBinding, SubGSetupLocationCustomViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f56598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<RoomInfo> f56599f;

    private void Ed() {
        List<RoomInfo> list = this.f56599f;
        if (list == null || !ky.b.a(list.size())) {
            this.f56517c.Od("SubGSetupLocationCustomFragment.TAG", null);
        } else {
            ky.b.b(getContext());
        }
    }

    private void Gd(String str) {
        ((FragmentSubGSetupLocationSelectBinding) this.f56515a).f35329a.h();
        this.f56518d.B.set(str);
        this.f56517c.Od("SubGSetupAvatarFragment.TAG", null);
    }

    private void Ld() {
        List<RoomInfo> listG0 = this.f56518d.G0();
        this.f56599f = listG0;
        if (listG0 == null || listG0.isEmpty()) {
            return;
        }
        this.f56598e = this.f56599f.get(0).getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(View view, int i11) {
        List<RoomInfo> list = this.f56599f;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i11 < this.f56599f.size()) {
            this.f56598e = this.f56599f.get(i11).getName();
        } else if (i11 == this.f56599f.size()) {
            Ed();
        }
    }

    private void initView() {
        ((FragmentSubGSetupLocationSelectBinding) this.f56515a).f35330b.setLayoutManager(new LinearLayoutManager(getActivity()));
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), this.f56599f, 0);
        ((FragmentSubGSetupLocationSelectBinding) this.f56515a).f35330b.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new qp.e() { // from class: com.tplink.iot.view.quicksetup.sub.k0
            @Override // qp.e
            public final void c(View view, int i11) {
                this.f56722a.Od(view, i11);
            }
        });
        ((FragmentSubGSetupLocationSelectBinding) this.f56515a).f35335g.setText(getString(R.string.quicksetup_plug_name_device_place).replace("Kasa", "Tapo"));
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubGSetupLocationCustomViewModel cd() {
        return (SubGSetupLocationCustomViewModel) ViewModelProviders.of(this).get(SubGSetupLocationCustomViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_location_select;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            Gd(this.f56598e);
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld();
        initView();
    }
}
