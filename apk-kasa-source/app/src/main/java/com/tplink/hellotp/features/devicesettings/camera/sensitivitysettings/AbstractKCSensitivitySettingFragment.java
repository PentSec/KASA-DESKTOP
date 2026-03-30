package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraPrivacyChoiceView;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSensitivityChoiceView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractKCSensitivitySettingFragment extends TPFragment {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f16604w = MultiLevelMotionSensitivitySettingFragment.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected CameraPrivacyChoiceView f16605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected CameraSensitivityChoiceView f16606g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f16607i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected View f16608k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected SilentSwitch f16609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PowerSaveModeEnabledOverlayView f16610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f16611q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected DeviceContext f16612r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a f16613s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CameraPrivacyChoiceView.b f16614v = new b();

    class a implements PowerSaveModeEnabledOverlayView.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.powersavemode.overlay.PowerSaveModeEnabledOverlayView.b
        public void D() {
            AbstractKCSensitivitySettingFragment.this.f16610p.setVisibility(8);
            AbstractKCSensitivitySettingFragment.this.f16611q.setVisibility(8);
        }
    }

    class b implements CameraPrivacyChoiceView.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraPrivacyChoiceView.b
        public void a(CameraPrivacyChoiceView.PrivacyMode privacyMode) {
            if (privacyMode == CameraPrivacyChoiceView.PrivacyMode.RECORD || privacyMode == CameraPrivacyChoiceView.PrivacyMode.RECORD_VIDEO_ONLY) {
                AbstractKCSensitivitySettingFragment.this.f16608k.setVisibility(0);
            } else {
                AbstractKCSensitivitySettingFragment.this.f16608k.setVisibility(8);
            }
        }
    }

    private void Ld(View view) {
        this.f16605f = (CameraPrivacyChoiceView) view.findViewById(i.camera_privacy_panel);
        Gd(view);
        this.f16608k = view.findViewById(i.control_settings);
        this.f16607i = view.findViewById(i.sensitivity_settings_panel);
        SilentSwitch silentSwitch = (SilentSwitch) view.findViewById(i.kc_sound_detection_switch);
        this.f16609o = silentSwitch;
        silentSwitch.setOnCheckedChangeListener(Ed());
        CameraPrivacyChoiceView cameraPrivacyChoiceView = this.f16605f;
        if (cameraPrivacyChoiceView != null) {
            cameraPrivacyChoiceView.setOnModeChangeListener(this.f16614v);
        }
        this.f16611q = view.findViewById(i.disable_overlay);
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView = (PowerSaveModeEnabledOverlayView) view.findViewById(i.disable_power_save_mode_control);
        this.f16610p = powerSaveModeEnabledOverlayView;
        if (this.f16611q == null || powerSaveModeEnabledOverlayView == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setDeviceContext(this.f16612r);
        this.f16610p.setDisablePowerSaveModeListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(CompoundButton compoundButton, boolean z11) {
        this.f16606g.setVisibility(z11 ? 0 : 8);
    }

    private void ce(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        this.f16609o.setChecked(aVar.l().booleanValue(), false);
    }

    private void fe() {
        PowerSaveModeEnabledOverlayView powerSaveModeEnabledOverlayView;
        if (!Zc() || this.f16611q == null || (powerSaveModeEnabledOverlayView = this.f16610p) == null) {
            return;
        }
        powerSaveModeEnabledOverlayView.setVisibility(0);
        this.f16611q.setVisibility(0);
    }

    public com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a Ad() {
        a.C0289a c0289a = new a.C0289a();
        CameraPrivacyChoiceView.PrivacyMode mode = this.f16605f.getMode();
        CameraPrivacyChoiceView.PrivacyMode privacyMode = CameraPrivacyChoiceView.PrivacyMode.RECORD;
        if (mode == privacyMode || this.f16605f.getMode() == CameraPrivacyChoiceView.PrivacyMode.RECORD_VIDEO_ONLY) {
            boolean z11 = this.f16605f.getMode() == privacyMode;
            c0289a.h(true);
            c0289a.c(z11);
            c0289a.n(this.f16609o.isChecked());
        } else {
            c0289a.c(false);
            c0289a.h(false);
            c0289a.n(false);
        }
        je(c0289a);
        le(c0289a);
        return c0289a.a();
    }

    protected void Cd() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f16612r = x7.i.u().c().z(string);
            }
            String string2 = getArguments().getString("EXTRA_KEY_SENSITIVITY_SETTINGS");
            if (TextUtils.isEmpty(string2)) {
                return;
            }
            this.f16613s = (com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a) Utils.C(string2, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a.class);
        }
    }

    protected abstract int Dd();

    protected CompoundButton.OnCheckedChangeListener Ed() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: ag.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                this.f419a.Od(compoundButton, z11);
            }
        };
    }

    protected void G3(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        this.f16607i.setVisibility(0);
        Sd(aVar);
        Wd(aVar);
        ce(aVar);
        de(aVar);
        if (Utils.O(aVar.e(), false)) {
            fe();
        }
    }

    protected void Gd(View view) {
        this.f16606g = (CameraSensitivityChoiceView) view.findViewById(i.sound_sensitivity_choice_box);
    }

    protected void Sd(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        if (!aVar.l().booleanValue() && !aVar.f().booleanValue()) {
            this.f16605f.setMode(CameraPrivacyChoiceView.PrivacyMode.NO_RECORD);
        } else if (aVar.d().booleanValue()) {
            this.f16605f.setMode(CameraPrivacyChoiceView.PrivacyMode.RECORD);
        } else {
            this.f16605f.setMode(CameraPrivacyChoiceView.PrivacyMode.RECORD_VIDEO_ONLY);
        }
    }

    protected abstract void Wd(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar);

    protected void de(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        this.f16606g.setSensitivityMode(aVar.m());
    }

    protected abstract void je(a.C0289a c0289a);

    protected void le(a.C0289a c0289a) {
        c0289a.o(this.f16606g.getSensitivityMode());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(Dd(), viewGroup, false);
        Cd();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar;
        super.onStart();
        if (td0.b.W(this.f16612r) || (aVar = this.f16613s) == null) {
            return;
        }
        G3(aVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
    }
}
