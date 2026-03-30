package com.tplink.hellotp.features.devicesettings.base.old;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceComponentView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceSettingFragment extends TPFragment implements we.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Toolbar f15836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DeleteDeviceComponentView f15837g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected DeviceContext f15838i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ve.a f15839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeleteDeviceComponentView.b f15840o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f15841p = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceSettingFragment.this.getActivity().finish();
        }
    }

    class b implements DeleteDeviceComponentView.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceComponentView.b
        public void a() {
            ((TPActivity) AbstractDeviceSettingFragment.this.getActivity()).hh();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractDeviceSettingFragment abstractDeviceSettingFragment = AbstractDeviceSettingFragment.this;
            abstractDeviceSettingFragment.f15837g.y((AppCompatActivity) abstractDeviceSettingFragment.getActivity(), AbstractDeviceSettingFragment.this.f15838i);
        }
    }

    private void td() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f15838i = i.u().c().z(string);
            }
        }
        if (this.f15838i == null) {
            this.f15838i = new DeviceContextImpl();
        }
    }

    private void yd() {
        Toolbar toolbar = this.f15836f;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ve.a) {
            this.f15839k = (ve.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(ud(), viewGroup, false);
        td();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15836f = (Toolbar) view.findViewById(u7.i.toolbar);
        DeleteDeviceComponentView deleteDeviceComponentView = (DeleteDeviceComponentView) view.findViewById(u7.i.delete_device_component);
        this.f15837g = deleteDeviceComponentView;
        if (deleteDeviceComponentView != null) {
            deleteDeviceComponentView.setDeleteDeviceListener(this.f15840o);
            this.f15837g.setOnClickListener(this.f15841p);
        }
        yd();
    }

    protected abstract int ud();
}
