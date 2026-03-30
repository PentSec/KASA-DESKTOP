package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.adapter.quicksetup.IoTIconAdapter;
import com.tplink.iot.databinding.FragmentSubGSetupAvatarBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupAvatarViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SubGSetupAvatarFragment extends SubGBaseFragment<FragmentSubGSetupAvatarBinding, SubGSetupAvatarViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IoTIconAdapter f56593e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<qp.d> f56594f = new ArrayList();

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            ((FragmentSubGSetupAvatarBinding) SubGSetupAvatarFragment.this.f56515a).f35294a.h();
            SubGSetupAvatarFragment.this.Gd();
            if (aVar != null) {
                Boolean boolA = aVar.a();
                if (boolA != null && boolA.booleanValue()) {
                    if (SubGSetupAvatarFragment.this.isAdded()) {
                        SubGSetupAvatarFragment.this.Ld();
                    }
                } else {
                    SubGSetupAvatarFragment.this.f56518d.L.set(SubGSetupAvatarFragment.this.f56518d.L.get() + 1);
                    com.tplink.libbaseui.base.utils.f0.E(SubGSetupAvatarFragment.this.getActivity(), SubGSetupAvatarFragment.this.getString(R.string.onboarding_new_ipc_network_unstable), 3000L);
                    uo.y.C(SubGSetupAvatarFragment.this.f56518d);
                }
            }
        }
    }

    private void Ed() {
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35298e.setVisibility(0);
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35299f.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd() {
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35298e.setVisibility(8);
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35299f.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        this.f56518d.C2();
        this.f56517c.Od("SubGCompleteFragment.TAG", null);
    }

    private void Sd() {
        Iterator<String> it = this.f56518d.Y0().t().iterator();
        while (it.hasNext()) {
            this.f56594f.add(new qp.d(it.next(), false));
        }
        this.f56594f.get(0).d(true);
    }

    private void Wd() {
        this.f56518d.Z.observe(getViewLifecycleOwner(), new a());
    }

    private void initView() {
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35295b.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35295b.setItemAnimator(new DefaultItemAnimator());
        this.f56593e = new IoTIconAdapter(this.f56594f, this.f56518d.K0(), this.f56518d.J0().value());
        this.f56593e.s(sd());
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35295b.setAdapter(this.f56593e);
        ((FragmentSubGSetupAvatarBinding) this.f56515a).f35300g.setText(getString(R.string.quicksetup_device_select_icon).replace("Kasa", "Tapo"));
        String str = this.f56518d.H.get();
        int i11 = 0;
        if (str != null) {
            int i12 = 0;
            while (true) {
                if (i12 >= this.f56594f.size()) {
                    break;
                }
                if (this.f56594f.get(i12).a().equals(str)) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        this.f56593e.t(i11);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public SubGSetupAvatarViewModel cd() {
        return (SubGSetupAvatarViewModel) ViewModelProviders.of(this).get(SubGSetupAvatarViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_setup_avatar;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            Ed();
            this.f56518d.H.set(this.f56593e.p());
            this.f56518d.s0();
            uo.y.g(this.f56518d);
            return;
        }
        if (id2 == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else {
            if (id2 != R.id.tv_continue) {
                return;
            }
            Ld();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f56518d.n0();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd();
        initView();
        Wd();
        uo.y.k(this.f56518d);
    }
}
