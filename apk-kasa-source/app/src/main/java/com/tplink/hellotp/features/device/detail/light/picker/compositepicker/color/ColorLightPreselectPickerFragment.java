package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.color;

import ae.f;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.gson.JsonSyntaxException;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2;
import com.tplink.hellotp.features.device.detail.light.picker.components.rgblight.RgbLightComponentView;
import com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.WhiteLightComponentView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ColorLightPreselectPickerFragment extends TPFragment implements LightPickerActivity.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f14156x = "ColorLightPreselectPickerFragment";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f14157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f14158z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f14159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewFlipper f14160g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WhiteLightComponentView f14161i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RgbLightComponentView f14162k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CheckableImageView f14163o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BrightnessBarComponentViewV2 f14164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SlidingSelectorTabLayout f14165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f14166r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LightState f14167s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LightState f14168v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private i f14169w = new c();

    class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f14170a;

        a(View view) {
            this.f14170a = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f14170a.removeOnLayoutChangeListener(this);
            ColorLightPreselectPickerFragment.this.me();
            ColorLightPreselectPickerFragment colorLightPreselectPickerFragment = ColorLightPreselectPickerFragment.this;
            colorLightPreselectPickerFragment.f14167s = colorLightPreselectPickerFragment.f14162k.getSelectedValue();
            ColorLightPreselectPickerFragment.this.f14167s.setRelayState(1);
            LightState lightState = ColorLightPreselectPickerFragment.this.f14167s;
            LightMode lightMode = LightMode.NORMAL;
            lightState.setMode(lightMode);
            LightState lightState2 = ColorLightPreselectPickerFragment.this.f14167s;
            Integer numValueOf = Integer.valueOf(BR.onBoardingViewModel);
            lightState2.setTransitionPeriod(numValueOf);
            ColorLightPreselectPickerFragment colorLightPreselectPickerFragment2 = ColorLightPreselectPickerFragment.this;
            colorLightPreselectPickerFragment2.f14168v = colorLightPreselectPickerFragment2.f14161i.getSelectedValue();
            ColorLightPreselectPickerFragment.this.f14168v.setRelayState(1);
            ColorLightPreselectPickerFragment.this.f14168v.setMode(lightMode);
            ColorLightPreselectPickerFragment.this.f14168v.setTransitionPeriod(numValueOf);
        }
    }

    class c implements i {
        c() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            ColorLightPreselectPickerFragment.this.f14162k.P(z11);
            ColorLightPreselectPickerFragment.this.f14161i.S(z11);
        }
    }

    static {
        String simpleName = ColorLightPreselectPickerFragment.class.getSimpleName();
        f14157y = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f14158z = simpleName + "_EXTRA_INITIAL_LIGHT_STATE";
    }

    private void Sd(LightState lightState) {
        if (ne(lightState)) {
            this.f14165q.R(1);
            this.f14165q.L(1);
            this.f14160g.setDisplayedChild(1);
        } else {
            this.f14165q.R(0);
            this.f14165q.L(0);
            this.f14160g.setDisplayedChild(0);
        }
        boolean zIsChecked = this.f14163o.isChecked();
        this.f14161i.S(zIsChecked);
        this.f14162k.P(zIsChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        if (this.f14160g.getDisplayedChild() == 1) {
            this.f14163o.setImageResource(h.rgb_spectrum_toggle_button);
            this.f14163o.b(this.f14162k.K());
        } else {
            this.f14163o.setImageResource(h.white_spectrum_toggle_button);
            this.f14163o.b(this.f14161i.N());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        if (this.f14160g.getDisplayedChild() == 1) {
            this.f14159f.setText(p.picker_color_title);
        } else {
            this.f14159f.setText(p.picker_white_title);
        }
    }

    private void de() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f14157y;
            if (arguments.containsKey(str)) {
                this.f14166r = this.f21517a.c().z(arguments.getString(str));
            }
        }
    }

    @Nullable
    private LightState fe(Bundle bundle) {
        if (bundle != null) {
            String str = f14158z;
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
                        r.b(f14156x, Log.getStackTraceString(e11));
                    }
                }
            }
        }
        return null;
    }

    public static ColorLightPreselectPickerFragment je(String str, LightState lightState) {
        ColorLightPreselectPickerFragment colorLightPreselectPickerFragment = new ColorLightPreselectPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f14157y, str);
        if (lightState != null) {
            bundle.putString(f14158z, Utils.A0(lightState));
        }
        colorLightPreselectPickerFragment.setArguments(bundle);
        return colorLightPreselectPickerFragment;
    }

    private void le(View view) {
        SlidingSelectorTabLayout slidingSelectorTabLayout = (SlidingSelectorTabLayout) view.findViewById(u7.i.layout_sliding_selector_tab);
        this.f14165q = slidingSelectorTabLayout;
        CustomizableTabLayout.e eVarW = slidingSelectorTabLayout.w();
        eVarW.n(getString(p.bulb_white_uppercase));
        this.f14165q.b(eVarW);
        CustomizableTabLayout.e eVarW2 = this.f14165q.w();
        eVarW2.n(getString(p.bulb_color_uppercase));
        this.f14165q.b(eVarW2);
        this.f14165q.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        LightState lightStateFe = fe(getArguments());
        if (lightStateFe == null) {
            this.f14161i.O(this.f14166r);
            this.f14162k.M(this.f14166r);
            this.f14164p.y(this.f14166r);
            Sd(pe(this.f14166r));
            return;
        }
        this.f14161i.G(lightStateFe);
        this.f14161i.I(lightStateFe, true);
        this.f14162k.G(lightStateFe);
        this.f14162k.I(lightStateFe, true);
        this.f14164p.A(lightStateFe);
        Sd(lightStateFe);
    }

    private boolean ne(LightState lightState) {
        return lightState != null && (Utils.J(lightState.getSaturation(), -1) > 0 || Utils.J(lightState.getHue(), -1) > 0);
    }

    @Nullable
    private LightState pe(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        if (deviceContext == null || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null) {
            return null;
        }
        return lightDeviceState.getLightState();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity.b
    public LightState la() {
        LightState selectedValue = this.f14162k.getSelectedValue();
        selectedValue.setRelayState(1);
        LightMode lightMode = LightMode.NORMAL;
        selectedValue.setMode(lightMode);
        Integer numValueOf = Integer.valueOf(BR.onBoardingViewModel);
        selectedValue.setTransitionPeriod(numValueOf);
        LightState selectedValue2 = this.f14161i.getSelectedValue();
        selectedValue2.setRelayState(1);
        selectedValue2.setMode(lightMode);
        selectedValue2.setTransitionPeriod(numValueOf);
        boolean zI = f.i(this.f14167s, selectedValue);
        boolean zI2 = f.i(this.f14168v, selectedValue2);
        if (this.f14160g.getDisplayedChild() == 1 && zI) {
            selectedValue.setColorTemperature(0);
        } else if (zI2) {
            selectedValue2.setHue(0);
            selectedValue2.setSaturation(0);
            selectedValue = selectedValue2;
        } else {
            selectedValue = fe(getArguments());
        }
        int brightnessValue = this.f14164p.getBrightnessValue();
        if (selectedValue != null) {
            selectedValue.setBrightness(Integer.valueOf(brightnessValue));
        }
        return selectedValue;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        de();
        return layoutInflater.inflate(j.fragment_color_light_preselect_picker, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f14159f = (TextView) view.findViewById(u7.i.text_title);
        this.f14160g = (ViewFlipper) view.findViewById(u7.i.mode_switcher);
        CheckableImageView checkableImageView = (CheckableImageView) view.findViewById(u7.i.spectrum_picker_icon);
        this.f14163o = checkableImageView;
        checkableImageView.setOnCheckedChangeListener(this.f14169w);
        BrightnessBarComponentViewV2 brightnessBarComponentViewV2 = (BrightnessBarComponentViewV2) view.findViewById(u7.i.brightnessBarComponentView);
        this.f14164p = brightnessBarComponentViewV2;
        brightnessBarComponentViewV2.setActivated(true);
        WhiteLightComponentView whiteLightComponentView = (WhiteLightComponentView) view.findViewById(u7.i.whiteLightComponentView);
        this.f14161i = whiteLightComponentView;
        whiteLightComponentView.setSelectionLive(false);
        RgbLightComponentView rgbLightComponentView = (RgbLightComponentView) view.findViewById(u7.i.rgbLightComponentView);
        this.f14162k = rgbLightComponentView;
        rgbLightComponentView.setSelectionLive(false);
        view.addOnLayoutChangeListener(new a(view));
        le(view);
        me();
    }

    class b implements CustomizableTabLayout.c {
        b() {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void G6(CustomizableTabLayout.e eVar) {
            ColorLightPreselectPickerFragment.this.ce();
            if (eVar.d() != 0 && eVar.d() == 1) {
                ColorLightPreselectPickerFragment.this.f14160g.setDisplayedChild(1);
            } else {
                ColorLightPreselectPickerFragment.this.f14160g.setDisplayedChild(0);
            }
            ColorLightPreselectPickerFragment.this.Wd();
            ColorLightPreselectPickerFragment.this.ce();
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void U9(CustomizableTabLayout.e eVar) {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
        public void n7(CustomizableTabLayout.e eVar) {
        }
    }
}
