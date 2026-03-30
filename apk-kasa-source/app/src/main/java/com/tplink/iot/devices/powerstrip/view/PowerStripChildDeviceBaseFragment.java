package com.tplink.iot.devices.powerstrip.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripChildDetailViewModel;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PowerStripChildDeviceBaseFragment<T extends ViewDataBinding> extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PowerStripDetailViewModel f40710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected PowerStripChildDetailViewModel f40711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f40712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f40713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    protected BaseALIoTDevice f40714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected T f40715f;

    protected abstract void Jc();

    protected abstract int getLayoutId();

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f40713d = getArguments().getString("device_id_md5", "");
            this.f40712c = getArguments().getString("parent_device_id_md5", "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f40715f = (T) DataBindingUtil.inflate(layoutInflater, getLayoutId(), viewGroup, false);
        this.f40710a = (PowerStripDetailViewModel) ViewModelProviders.of(requireActivity(), new IoTViewModelFactory(requireActivity(), this.f40712c)).get(PowerStripDetailViewModel.class);
        this.f40711b = (PowerStripChildDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f40713d)).get(PowerStripChildDetailViewModel.class);
        return this.f40715f.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        qb0.a.f("PowerStrip", "onHiddenChanged: " + z11 + SSLClient.WHITE_SPACE + this.f40713d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        qb0.a.f("PowerStrip", "onPause: " + this.f40713d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        qb0.a.f("PowerStrip", "onResume: " + this.f40713d);
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Jc();
    }
}
