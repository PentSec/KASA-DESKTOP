package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.whitelight;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2;
import com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.WhiteLightComponentView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import u7.h;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightOnlyPreselectPickerFragment extends TPFragment implements LightPickerActivity.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f14194p = "WhiteLightOnlyPreselectPickerFragment";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f14195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14196r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WhiteLightComponentView f14197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CheckableImageView f14198g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BrightnessBarComponentViewV2 f14199i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f14200k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f14201o = new b();

    class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f14202a;

        a(View view) {
            this.f14202a = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f14202a.removeOnLayoutChangeListener(this);
            WhiteLightOnlyPreselectPickerFragment.this.Ed();
        }
    }

    class b implements i {
        b() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            WhiteLightOnlyPreselectPickerFragment.this.f14197f.S(z11);
        }
    }

    static {
        String simpleName = WhiteLightOnlyPreselectPickerFragment.class.getSimpleName();
        f14195q = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f14196r = simpleName + "_EXTRA_INITIAL_LIGHT_STATE";
    }

    @Nullable
    private LightState Ad(Bundle bundle) {
        if (bundle != null) {
            String str = f14196r;
            if (bundle.containsKey(str)) {
                String string = bundle.getString(str, null);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        LightState lightState = (LightState) Utils.C(string, LightState.class);
                        if (lightState != null) {
                            lightState.setRelayState(1);
                        }
                        return lightState;
                    } catch (JsonSyntaxException e11) {
                        r.b(f14194p, Log.getStackTraceString(e11));
                    }
                }
            }
        }
        return null;
    }

    public static WhiteLightOnlyPreselectPickerFragment Cd(String str, LightState lightState) {
        WhiteLightOnlyPreselectPickerFragment whiteLightOnlyPreselectPickerFragment = new WhiteLightOnlyPreselectPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f14195q, str);
        if (lightState != null) {
            bundle.putString(f14196r, Utils.A0(lightState));
        }
        whiteLightOnlyPreselectPickerFragment.setArguments(bundle);
        return whiteLightOnlyPreselectPickerFragment;
    }

    private void Dd(View view) {
        ViewStub viewStub = (ViewStub) view.findViewById(u7.i.view_stub);
        viewStub.setLayoutResource(nb.b.a(this.f14200k).a(this.f14200k, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY") ? j.view_white_light_efficient_component : j.view_white_light_component);
        viewStub.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        LightState lightStateAd = Ad(getArguments());
        if (lightStateAd != null) {
            this.f14197f.G(lightStateAd);
            this.f14197f.I(lightStateAd, true);
            this.f14199i.A(lightStateAd);
        } else {
            this.f14197f.O(this.f14200k);
            this.f14199i.y(this.f14200k);
        }
        this.f14198g.setChecked(this.f14197f.N());
    }

    private void Gd() {
        this.f14198g.setImageResource(nb.b.a(this.f14200k).a(this.f14200k, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY") ? h.white_efficient_spectrum_toggle_button : h.white_spectrum_toggle_button);
    }

    private void yd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f14195q;
            if (arguments.containsKey(str)) {
                this.f14200k = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity.b
    public LightState la() {
        LightState selectedValue = this.f14197f.getSelectedValue();
        int brightnessValue = this.f14199i.getBrightnessValue();
        selectedValue.setRelayState(1);
        selectedValue.setBrightness(Integer.valueOf(brightnessValue));
        selectedValue.setMode(LightMode.NORMAL);
        selectedValue.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        selectedValue.setHue(0);
        selectedValue.setSaturation(0);
        return selectedValue;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        yd();
        View viewInflate = layoutInflater.inflate(j.fragment_white_light_only_preselect_picker, viewGroup, false);
        Dd(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        CheckableImageView checkableImageView = (CheckableImageView) view.findViewById(u7.i.spectrum_picker_icon);
        this.f14198g = checkableImageView;
        checkableImageView.setOnCheckedChangeListener(this.f14201o);
        Gd();
        BrightnessBarComponentViewV2 brightnessBarComponentViewV2 = (BrightnessBarComponentViewV2) view.findViewById(u7.i.brightnessBarComponentView);
        this.f14199i = brightnessBarComponentViewV2;
        brightnessBarComponentViewV2.setActivated(true);
        WhiteLightComponentView whiteLightComponentView = (WhiteLightComponentView) view.findViewById(u7.i.whiteLightComponentView);
        this.f14197f = whiteLightComponentView;
        whiteLightComponentView.setSelectionLive(false);
        view.addOnLayoutChangeListener(new a(view));
        Ed();
    }
}
