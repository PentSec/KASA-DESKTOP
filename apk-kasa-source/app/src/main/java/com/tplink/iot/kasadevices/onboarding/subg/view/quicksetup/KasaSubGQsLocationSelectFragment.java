package com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsLocationSelectBinding;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupLocationCustomViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGQsLocationSelectFragment extends KasaSubGBaseFragment<LayoutKasaOnboardingQsLocationSelectBinding, SubGSetupLocationCustomViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f44697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<RoomInfo> f44698f;

    private void Dd() {
        Vc(KasaSubGQsLocationCustomFragment.class);
    }

    private void Ed(String str) {
        this.f44597d.B.set(str);
        Vc(KasaSubGQsAvatarFragment.class);
    }

    private void Gd() {
        List<RoomInfo> listG0 = this.f44597d.G0();
        this.f44698f = listG0;
        if (listG0 == null || listG0.isEmpty()) {
            return;
        }
        this.f44697e = this.f44698f.get(0).getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(View view, int i11) {
        List<RoomInfo> list = this.f44698f;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (i11 < this.f44698f.size()) {
            this.f44697e = this.f44698f.get(i11).getName();
        } else if (i11 == this.f44698f.size()) {
            Dd();
        }
    }

    private void initView() {
        ((LayoutKasaOnboardingQsLocationSelectBinding) this.f44594a).d(this);
        ((LayoutKasaOnboardingQsLocationSelectBinding) this.f44594a).f37394e.setLayoutManager(new LinearLayoutManager(getActivity()));
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), this.f44698f, 0);
        ((LayoutKasaOnboardingQsLocationSelectBinding) this.f44594a).f37394e.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new e() { // from class: ms.a
            @Override // qp.e
            public final void c(View view, int i11) {
                this.f83002a.Ld(view, i11);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public SubGSetupLocationCustomViewModel gd() {
        return (SubGSetupLocationCustomViewModel) ViewModelProviders.of(this).get(SubGSetupLocationCustomViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_onboarding_qs_location_select;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_with_progress) {
            Ed(this.f44697e);
        } else {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Gd();
        initView();
    }
}
