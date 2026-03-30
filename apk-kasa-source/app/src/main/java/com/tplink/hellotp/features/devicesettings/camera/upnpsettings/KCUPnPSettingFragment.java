package com.tplink.hellotp.features.devicesettings.camera.upnpsettings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import fg.a;
import fg.b;
import fg.g;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCUPnPSettingFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f16794i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f16795k;

    private DeviceContext Ed() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("EXTRA_DEVICE_ID"));
    }

    private Boolean Gd() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_UPNP_STATUS")) {
            return null;
        }
        return Boolean.valueOf(getArguments().getBoolean("EXTRA_UPNP_STATUS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ld(CompoundButton compoundButton, boolean z11) {
        this.f16795k.A(true);
        getPresenter().C3(this.f16794i, z11);
    }

    public static KCUPnPSettingFragment Od(DeviceContext deviceContext, Boolean bool) {
        KCUPnPSettingFragment kCUPnPSettingFragment = new KCUPnPSettingFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DEVICE_ID", deviceContext.getDeviceId());
        if (bool != null) {
            bundle.putBoolean("EXTRA_UPNP_STATUS", bool.booleanValue());
        }
        kCUPnPSettingFragment.setArguments(bundle);
        return kCUPnPSettingFragment;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new g();
    }

    @Override // fg.b
    public void Nc(boolean z11) {
        this.f16795k.A(false);
        this.f16795k.t(z11, true);
    }

    @Override // fg.b
    public void X2() {
        if (getView() != null) {
            Snackbar.make(getView(), getString(p.error_try_again_later), 0).show();
        }
    }

    @Override // fg.b
    public void Xg() {
        this.f16795k.A(false);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_upnp_setting, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f16794i = Ed();
        gh.a aVar = new gh.a(view.findViewById(i.layout_upnp));
        this.f16795k = aVar;
        aVar.a(new b.C0502b().o(getString(p.text_upnp)).u(new CompoundButton.OnCheckedChangeListener() { // from class: eg.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f75173a.Ld(compoundButton, z11);
            }
        }).n());
        Boolean boolGd = Gd();
        if (boolGd != null) {
            this.f16795k.t(boolGd.booleanValue(), true);
        } else {
            this.f16795k.A(true);
            getPresenter().j6(this.f16794i);
        }
    }
}
