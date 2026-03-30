package com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness;

import ae.f;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import cn.n;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class BrightnessPickerFragment extends TPFragment implements LightPickerActivity.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f14104v = "BrightnessPickerFragment";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f14105w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f14107y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BrightnessView f14108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BrightnessBarComponentViewV2 f14109g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LightState f14111k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f14112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private n f14113p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14110i = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f14114q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BrightnessBarComponentViewV2.b f14115r = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private BrightnessView.b f14116s = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrightnessPickerFragment.this.getActivity().onBackPressed();
        }
    }

    class b extends BrightnessBarComponentViewV2.c {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentViewV2.b
        public void p(int i11, boolean z11) {
            if (!BrightnessPickerFragment.this.Wd() || BrightnessPickerFragment.this.f14113p.c() || BrightnessPickerFragment.this.f14112o == null || BrightnessPickerFragment.this.f14111k == null) {
                return;
            }
            BrightnessPickerFragment.this.Od(i11);
            BrightnessPickerFragment.this.ce(i11);
        }
    }

    class c implements BrightnessView.b {
        c() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessView.b
        public void a(int i11) {
            BrightnessPickerFragment.this.f14109g.setBrightnessBar(i11);
            BrightnessPickerFragment.this.ce(i11);
        }
    }

    static {
        String simpleName = BrightnessPickerFragment.class.getSimpleName();
        f14105w = simpleName + "_EXTRA_LIGHT_STATE";
        f14106x = simpleName + "_EXTRA_KEY_DEVICE_ID";
        f14107y = simpleName + "_EXTRA_KEY_PERFORM_API_CALL";
    }

    private void Gd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f14105w;
            if (arguments.containsKey(str)) {
                LightState lightState = (LightState) arguments.getSerializable(str);
                this.f14111k = lightState;
                if (lightState != null) {
                    this.f14110i = Utils.J(lightState.getBrightness(), 1);
                }
            }
        }
        if (arguments != null) {
            String str2 = f14106x;
            if (arguments.containsKey(str2)) {
                this.f14112o = this.f21517a.c().z(arguments.getString(str2));
            }
        }
        if (arguments != null) {
            String str3 = f14107y;
            if (arguments.containsKey(str3)) {
                this.f14114q = arguments.getBoolean(str3, false);
            }
        }
    }

    public static BrightnessPickerFragment Ld(String str, LightState lightState, boolean z11) {
        BrightnessPickerFragment brightnessPickerFragment = new BrightnessPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(f14105w, lightState);
        bundle.putString(f14106x, str);
        bundle.putBoolean(f14107y, z11);
        brightnessPickerFragment.setArguments(bundle);
        return brightnessPickerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od(int i11) {
        this.f14108f.setBrightness(i11);
        this.f14111k.setBrightness(Integer.valueOf(i11));
        if (this.f14114q) {
            de(i11);
            this.f14109g.E(this.f14112o, i11);
        }
    }

    private void Sd() {
        Gd();
        if (!this.f14114q) {
            this.f14111k.setTransitionPeriod(1000);
            this.f14111k.setMode(LightMode.NORMAL);
            this.f14111k.setRelayState(1);
            this.f14108f.setEnabled(true);
            this.f14109g.setEnabled(true);
        }
        this.f14109g.A(this.f14111k);
        this.f14108f.setBrightness(this.f14110i);
        this.f14113p = new n(1.0d, 30.0d);
        ce(this.f14110i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Wd() {
        LightState lightState = this.f14111k;
        return lightState != null && Utils.J(lightState.getRelayState(), 0) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(int i11) {
        int i12 = p.talkback_time_picker_brightness_only;
        Object[] objArr = {i11 + "%, ", getString(i12)};
        int i13 = p.talkback_double_tap_brightness_change_tip;
        String str = String.format("%s %s", String.format("%s %s", objArr), getString(i13));
        this.f14109g.setBrightnessDesc(String.format("%s %s", getString(i12), getString(i13)));
        this.f14108f.setContentDescription(str);
    }

    private void de(int i11) {
        f.u(this.f14112o, i11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity.b
    public LightState la() {
        BrightnessBarComponentViewV2 brightnessBarComponentViewV2 = this.f14109g;
        if (brightnessBarComponentViewV2 != null && this.f14111k != null) {
            this.f14111k.setBrightness(Integer.valueOf(brightnessBarComponentViewV2.getBrightnessValue()));
        }
        return this.f14111k;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_brightness_picker, viewGroup, false);
        this.f21518b = viewInflate;
        BrightnessView brightnessView = (BrightnessView) viewInflate.findViewById(i.brightness_view);
        this.f14108f = brightnessView;
        brightnessView.setOnBrightnessChanged(this.f14116s);
        BrightnessBarComponentViewV2 brightnessBarComponentViewV2 = (BrightnessBarComponentViewV2) this.f21518b.findViewById(i.brightnessBarComponentView);
        this.f14109g = brightnessBarComponentViewV2;
        brightnessBarComponentViewV2.setBrightnessChangeListener(this.f14115r);
        ((ImageView) this.f21518b.findViewById(i.image_nav_icon)).setOnClickListener(new a());
        Sd();
        return this.f21518b;
    }
}
