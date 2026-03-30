package com.tplink.iot.kasadevices.onboarding.subg.view.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bf0.a;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup.KasaSubGQsNicknameFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import df0.g;
import io.reactivex.disposables.b;
import java.util.List;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class KasaSubGBaseFragment<VDB extends ViewDataBinding, VM extends SubGBaseViewModel> extends Fragment implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected VDB f44594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected VM f44595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h2 f44596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SubGViewModel f44597d;

    private void Uc() {
        this.f44596c.Od("SubCameraEnablePairingModeFragment.TAG", null);
    }

    private void kd() {
        FragmentActivity activity;
        if (!isAdded() || (activity = getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    private void rd(PairingDeviceList pairingDeviceList) {
        List<PairingDeviceInfo> pairingDeviceList2 = pairingDeviceList.getPairingDeviceList();
        if ((pairingDeviceList2 == null || pairingDeviceList2.isEmpty()) ? false : true) {
            this.f44596c.Od("SubGPairingDeviceListFragment.TAG", null);
        } else {
            Uc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(b bVar) throws Exception {
        f0.w(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(PairingDeviceList pairingDeviceList) throws Exception {
        f0.j();
        rd(pairingDeviceList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(Throwable th2) throws Exception {
        f0.j();
        Uc();
    }

    protected void Rc(@NonNull SubGPairingDeviceListViewModel subGPairingDeviceListViewModel) {
        if (this.f44597d.c1()) {
            subGPairingDeviceListViewModel.v().o0(a.a()).H(new g() { // from class: js.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f80269a.td((io.reactivex.disposables.b) obj);
                }
            }).G(new g() { // from class: js.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f80270a.ud((PairingDeviceList) obj);
                }
            }).E(new g() { // from class: js.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f80271a.yd((Throwable) obj);
                }
            }).L0();
        } else {
            Uc();
        }
    }

    protected void Tc() {
        String strH0 = this.f44597d.H0();
        if (TextUtils.isEmpty(strH0)) {
            jd();
            return;
        }
        Intent intentWh = KasaHubAddChildDeviceActivity.wh(requireContext(), strH0, false, true);
        intentWh.addFlags(67108864);
        requireContext().startActivity(intentWh);
        Zc();
    }

    protected void Vc(Class<? extends Fragment> cls) {
        this.f44596c.Od(ts.a.a(cls), null);
    }

    protected void Wc(Class<? extends Fragment> cls, @Nullable Bundle bundle) {
        this.f44596c.Od(ts.a.a(cls), bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Yc() {
        Vc(KasaSubGQsNicknameFragment.class);
    }

    protected void Zc() {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    protected Bundle cd(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        return bundle;
    }

    public abstract VM gd();

    @LayoutRes
    public abstract int getLayoutId();

    protected void jd() {
        FragmentActivity activity = getActivity();
        if (activity instanceof KasaSubGOnBoardingActivity) {
            ((KasaSubGOnBoardingActivity) activity).yh();
        } else {
            kd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f44596c = (h2) getActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f44594a = (VDB) DataBindingUtil.inflate(layoutInflater, getLayoutId(), viewGroup, false);
        this.f44597d = (SubGViewModel) ViewModelProviders.of(requireActivity()).get(SubGViewModel.class);
        VM vm2 = this.f44595b;
        if (vm2 == null) {
            vm2 = (VM) gd();
        }
        this.f44595b = vm2;
        this.f44594a.setVariable(BR.viewModel, vm2);
        this.f44594a.setVariable(BR.subGViewModel, this.f44597d);
        this.f44594a.setVariable(BR.presenter, this);
        return this.f44594a.getRoot();
    }

    protected void pd() {
        jd();
    }

    protected void qd() {
        if (sd()) {
            pd();
        } else {
            jd();
        }
    }

    protected boolean sd() {
        return false;
    }
}
