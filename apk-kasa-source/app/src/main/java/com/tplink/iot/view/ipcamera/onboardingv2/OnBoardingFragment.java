package com.tplink.iot.view.ipcamera.onboardingv2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.iothub.HubAddChildDeviceActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.OnBoardingFragmentViewModel;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OnBoardingFragment<VDB extends ViewDataBinding, V extends OnBoardingFragmentViewModel> extends Fragment implements vv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected VDB f52014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected V f52015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h2 f52016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected CameraOnBoardingViewModel f52017d;

    protected void Jc() {
        String strV0 = this.f52017d.V0();
        if (TextUtils.isEmpty(strV0)) {
            Rc();
        } else {
            HubAddChildDeviceActivity.wh(requireContext(), strV0, false, true);
        }
    }

    protected void Lc() {
        if (this.f52017d.w1()) {
            Jc();
        } else {
            Rc();
        }
    }

    protected void Pc() {
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraWiredCompleteFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraCompleteFragment.TAG", null);
        }
    }

    protected void Rc() {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), (Class<?>) MainActivity.class));
        }
    }

    public abstract V Tc();

    protected void Uc(@Nullable p20.a<zy.n<LatestFirmwareInfo>> aVar) {
        if (aVar == null) {
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        zy.n<LatestFirmwareInfo> nVarA = aVar.a();
        if (nVarA == null) {
            return;
        }
        int iB = nVarA.b();
        if (iB != 0) {
            qb0.a.f("OnboardingFragment.TAG", "handleLatestFirmwareInfoCheckResult fail. Error code: " + iB);
            Pc();
            return;
        }
        LatestFirmwareInfo latestFirmwareInfoA = nVarA.a();
        if (latestFirmwareInfoA != null && latestFirmwareInfoA.needToUpgrade()) {
            qb0.a.f("OnboardingFragment.TAG", "handleLatestFirmwareInfoCheckResult needUpgrade.");
            this.f52016c.Od("CameraOnboardingFwUpdateFragment.TAG", null);
        } else {
            qb0.a.f("OnboardingFragment.TAG", "handleLatestFirmwareInfoCheckResult no new firmware.");
            Pc();
        }
    }

    protected void Vc() {
        View viewPeekDecorView;
        InputMethodManager inputMethodManager;
        FragmentActivity activity = getActivity();
        if (activity == null || (viewPeekDecorView = activity.getWindow().peekDecorView()) == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
    }

    @LayoutRes
    public abstract int getLayoutId();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f52016c = (h2) getActivity();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f52014a = (VDB) DataBindingUtil.inflate(layoutInflater, getLayoutId(), viewGroup, false);
        this.f52017d = (CameraOnBoardingViewModel) ViewModelProviders.of(requireActivity()).get(CameraOnBoardingViewModel.class);
        V v11 = this.f52015b;
        if (v11 == null) {
            v11 = (V) Tc();
        }
        this.f52015b = v11;
        this.f52014a.setVariable(BR.viewModel, v11);
        this.f52014a.setVariable(BR.onBoardingViewModel, this.f52017d);
        this.f52014a.setVariable(BR.presenter, this);
        return this.f52014a.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Vc();
    }
}
