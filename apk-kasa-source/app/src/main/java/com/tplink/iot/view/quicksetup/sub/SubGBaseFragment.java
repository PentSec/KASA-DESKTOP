package com.tplink.iot.view.quicksetup.sub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchButton;
import com.tplink.iot.view.quicksetup.switches.quicksetup.base.SwitchQuickSetupBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SubGBaseFragment<VDB extends ViewDataBinding, VM extends SubGBaseViewModel> extends Fragment implements vv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected VDB f56515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected VM f56516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h2 f56517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SubGViewModel f56518d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(Throwable th2) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        Uc();
    }

    private void Uc() {
        this.f56517c.Od("SubCameraEnablePairingModeFragment.TAG", null);
    }

    private void Vc() {
        this.f56517c.Od("SubGPairingDeviceListFragment.TAG", null);
    }

    private void jd() {
        FragmentActivity activity;
        if (!isAdded() || (activity = getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    private void qd(@NonNull PairingDeviceList pairingDeviceList) {
        List<PairingDeviceInfo> pairingDeviceList2 = pairingDeviceList.getPairingDeviceList();
        if ((pairingDeviceList2 == null || pairingDeviceList2.isEmpty()) ? false : true) {
            Vc();
        } else {
            Uc();
        }
    }

    private boolean td(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isTapoRemodelKasaHub();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(io.reactivex.disposables.b bVar) throws Exception {
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(PairingDeviceList pairingDeviceList) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        qd(pairingDeviceList);
    }

    protected void Rc(@NonNull SubGPairingDeviceListViewModel subGPairingDeviceListViewModel) {
        if (this.f56518d.c1()) {
            subGPairingDeviceListViewModel.v().o0(bf0.a.a()).H(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.b
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f56604a.ud((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f56606a.yd((PairingDeviceList) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.view.quicksetup.sub.d
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f56707a.Ad((Throwable) obj);
                }
            }).L0();
        } else {
            Uc();
        }
    }

    protected void Tc() {
        String strH0 = this.f56518d.H0();
        SubGOnboardingEntry subGOnboardingEntryN0 = this.f56518d.N0();
        if (TextUtils.isEmpty(strH0)) {
            gd();
            return;
        }
        uo.y.c(this.f56518d);
        Intent intentXh = td(strH0) ? subGOnboardingEntryN0 == SubGOnboardingEntry.TEMPERATURE_CORRECTION ? KasaHubAddChildDeviceActivity.xh(requireContext(), strH0, true, false, true, this.f56518d.a1()) : subGOnboardingEntryN0 == SubGOnboardingEntry.WINDOW_OPEN_DETECTION ? KasaHubAddChildDeviceActivity.yh(requireContext(), strH0, true, false, true, this.f56518d.a1()) : KasaHubAddChildDeviceActivity.wh(requireContext(), strH0, false, true) : HubAddChildDeviceActivity.yh(requireContext(), strH0, false, true, this.f56518d.F0());
        intentXh.addFlags(67108864);
        requireContext().startActivity(intentXh);
        Yc();
    }

    protected void Wc() {
        if (this.f56518d.J0() == SubDeviceModel.SWITCH_S220) {
            this.f56517c.Od("SwitchQuickSetupGuideFragment", SwitchQuickSetupBaseFragment.Vc(SwitchButton.FIRST));
        } else {
            this.f56517c.Od("SubGSetupNameFragment.TAG", null);
        }
    }

    protected void Yc() {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    protected Bundle Zc(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        return bundle;
    }

    public abstract VM cd();

    protected void gd() {
        FragmentActivity activity = getActivity();
        if (activity instanceof SubGOnBoardingActivity) {
            ((SubGOnBoardingActivity) activity).ki();
        } else {
            jd();
        }
    }

    @LayoutRes
    public abstract int getLayoutId();

    protected void kd() {
        String strValue = this.f56518d.J0().value();
        if (pr.a.h(strValue)) {
            this.f56517c.Od("SubGSwitchInstallGuideFragment", null);
            return;
        }
        if (com.tplink.iot.Utils.iot.a0.r(strValue)) {
            this.f56517c.Od("SubGSensorInstallGuideFragment", null);
            return;
        }
        if (!sd()) {
            gd();
        } else if (((SubCameraTapoCareIntroduceViewModel) new ViewModelProvider(requireActivity()).get(SubCameraTapoCareIntroduceViewModel.class)).v()) {
            this.f56517c.Od("SubCameraSdCardHintFragment.TAG", null);
        } else {
            this.f56517c.Od("SubCameraTapoCareIntroduceFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f56517c = (h2) getActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f56515a = (VDB) DataBindingUtil.inflate(layoutInflater, getLayoutId(), viewGroup, false);
        this.f56518d = (SubGViewModel) ViewModelProviders.of(requireActivity()).get(SubGViewModel.class);
        VM vm2 = this.f56516b;
        if (vm2 == null) {
            vm2 = (VM) cd();
        }
        this.f56516b = vm2;
        this.f56515a.setVariable(BR.viewModel, vm2);
        this.f56515a.setVariable(BR.subGViewModel, this.f56518d);
        this.f56515a.setVariable(BR.presenter, this);
        return this.f56515a.getRoot();
    }

    protected void pd() {
        if (rd()) {
            uo.y.A(this.f56518d);
            kd();
        } else {
            uo.y.i(this.f56518d);
            gd();
        }
    }

    protected boolean rd() {
        String strValue = this.f56518d.J0().value();
        return pr.a.h(strValue) || com.tplink.iot.Utils.iot.a0.r(strValue) || sd();
    }

    protected boolean sd() {
        return this.f56518d.d1();
    }
}
