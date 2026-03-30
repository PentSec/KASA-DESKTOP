package com.tplink.hellotp.features.devicesettings.camera.advanced;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.SilentSwitch;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraAdvancedSettingsFragment extends TPFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f16245o = "CameraAdvancedSettingsFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zd0.a f16246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private gh.a f16247g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SilentSwitch f16248i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16249k = new a();

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            CameraAdvancedSettingsFragment.this.f16246f.A0(z11);
            CameraAdvancedSettingsFragment.this.f16246f.P0(!z11);
        }
    }

    public static CameraAdvancedSettingsFragment ud() {
        return new CameraAdvancedSettingsFragment();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_camera_advanced_settings, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f16246f = zd0.a.s(getActivity());
        gh.a aVar = new gh.a(view.findViewById(i.view_hardware_acceleration));
        this.f16247g = aVar;
        aVar.a(new b.C0502b().o(getString(p.kc_android_hardware_acceleration)).u(this.f16249k).n());
        SilentSwitch silentSwitch = (SilentSwitch) view.findViewById(i.switch_view);
        this.f16248i = silentSwitch;
        silentSwitch.setChecked(this.f16246f.G(), true);
    }
}
