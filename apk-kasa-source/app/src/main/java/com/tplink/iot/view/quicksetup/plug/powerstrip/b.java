package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.iot.viewmodel.quicksetup.powerstrip.PowerStripQuickSetupViewModel;
import com.tplink.libbaseui.base.core.BaseFragment;

/* JADX INFO: compiled from: PowerStripQuickSetupBaseFragment.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class b<T extends ViewDataBinding> extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected PowerStripQuickSetupViewModel f56476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected T f56477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected h2 f56478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected BulbQuickSetupViewModel f56479f;

    b() {
    }

    abstract int getLayoutId();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        if (context instanceof h2) {
            this.f56478e = (h2) context;
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f56477d = (T) DataBindingUtil.inflate(layoutInflater, getLayoutId(), viewGroup, false);
        this.f56476c = (PowerStripQuickSetupViewModel) ViewModelProviders.of(requireActivity()).get(PowerStripQuickSetupViewModel.class);
        this.f56479f = (BulbQuickSetupViewModel) ViewModelProviders.of(requireActivity()).get(BulbQuickSetupViewModel.class);
        return this.f56477d.getRoot();
    }
}
