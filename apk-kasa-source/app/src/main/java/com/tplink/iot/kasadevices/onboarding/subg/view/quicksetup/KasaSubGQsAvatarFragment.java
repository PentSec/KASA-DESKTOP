package com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.databinding.LayoutKasaOnboardingQsAvatarBinding;
import com.tplink.iot.kasadevices.onboarding.subg.adapter.KasaIoTIconAdapter;
import com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGCompleteFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGSetupAvatarViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qp.d;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSubGQsAvatarFragment extends KasaSubGBaseFragment<LayoutKasaOnboardingQsAvatarBinding, SubGSetupAvatarViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private KasaIoTIconAdapter f44692e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<d> f44693f = new ArrayList();

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            ((LayoutKasaOnboardingQsAvatarBinding) ((KasaSubGBaseFragment) KasaSubGQsAvatarFragment.this).f44594a).f37362c.c(false);
            KasaSubGQsAvatarFragment.this.ce();
            if (aVar != null) {
                Boolean boolA = aVar.a();
                if (boolA != null && boolA.booleanValue()) {
                    if (KasaSubGQsAvatarFragment.this.isAdded()) {
                        KasaSubGQsAvatarFragment.this.de();
                        y.E(((KasaSubGBaseFragment) KasaSubGQsAvatarFragment.this).f44597d);
                        return;
                    }
                    return;
                }
                ((KasaSubGBaseFragment) KasaSubGQsAvatarFragment.this).f44597d.L.set(((KasaSubGBaseFragment) KasaSubGQsAvatarFragment.this).f44597d.L.get() + 1);
                KasaSubGQsAvatarFragment.this.me();
                f0.E(KasaSubGQsAvatarFragment.this.getActivity(), KasaSubGQsAvatarFragment.this.getString(R.string.onboarding_new_ipc_network_unstable), 3000L);
                y.C(((KasaSubGBaseFragment) KasaSubGQsAvatarFragment.this).f44597d);
            }
        }
    }

    private void Wd() {
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37361b.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37361b.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        this.f44597d.C2();
        Vc(KasaSubGCompleteFragment.class);
    }

    private void initView() {
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).d(this);
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37371q.setText(getString(R.string.quicksetup_device_select_icon));
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37370p.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37370p.setItemAnimator(new DefaultItemAnimator());
        this.f44692e = new KasaIoTIconAdapter(this.f44693f, this.f44597d.K0(), this.f44597d.J0().value());
        int i11 = 0;
        this.f44692e.s(this.f44597d.K0() == EnumDeviceType.TAPO_CAMERA);
        ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37370p.setAdapter(this.f44692e);
        String str = this.f44597d.H.get();
        if (str != null) {
            int i12 = 0;
            while (true) {
                if (i12 >= this.f44693f.size()) {
                    break;
                }
                if (this.f44693f.get(i12).a().equals(str)) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        this.f44692e.t(i11);
    }

    private void je() {
        Iterator<String> it = this.f44597d.Y0().t().iterator();
        while (it.hasNext()) {
            this.f44693f.add(new d(it.next(), false));
        }
        this.f44693f.get(0).d(true);
    }

    private void le() {
        this.f44597d.Z.observe(getViewLifecycleOwner(), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        if (this.f44597d.L.get() > 0) {
            ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37361b.setVisibility(0);
        } else {
            ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37361b.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public SubGSetupAvatarViewModel gd() {
        return (SubGSetupAvatarViewModel) ViewModelProviders.of(this).get(SubGSetupAvatarViewModel.class);
    }

    @Override // com.tplink.iot.kasadevices.onboarding.subg.view.base.KasaSubGBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_onboarding_qs_avatar;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.button_skip) {
            de();
            return;
        }
        if (id2 != R.id.button_with_progress) {
            if (id2 != R.id.image_nav_back) {
                return;
            }
            this.f44597d.z2(TDPDefine.TDP_SERVER_PORT);
        } else {
            ((LayoutKasaOnboardingQsAvatarBinding) this.f44594a).f37362c.c(true);
            Wd();
            this.f44597d.H.set(this.f44692e.p());
            this.f44597d.s0();
            y.g(this.f44597d);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f44597d.n0();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        je();
        initView();
        le();
        y.k(this.f44597d);
    }
}
