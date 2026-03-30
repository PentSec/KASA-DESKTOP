package com.tplink.hellotp.features.onboarding.successfulsetup;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.o;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SuccessfulSetupWithoutBindFragment extends TPFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19728q = "SuccessfulSetupWithoutBindFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AddDeviceViewType f19729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.successfulsetup.a f19730g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f19731i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f19732k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SuccessfulSetupUIResourceResolver f19733o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19734p = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SuccessfulSetupWithoutBindFragment.this.f19730g != null) {
                SuccessfulSetupWithoutBindFragment.this.f19730g.q8();
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19736a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f19736a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19736a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19736a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19736a[AddDeviceViewType.DEVICE_SPOT_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19736a[AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static SuccessfulSetupWithoutBindFragment Ad(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        SuccessfulSetupWithoutBindFragment successfulSetupWithoutBindFragment = new SuccessfulSetupWithoutBindFragment();
        successfulSetupWithoutBindFragment.setArguments(bundle);
        return successfulSetupWithoutBindFragment;
    }

    private void ud(String str) {
        TextView textView = this.f19732k;
        if (textView == null) {
            return;
        }
        String string = textView.getText().toString();
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf = string.indexOf(str);
        int length = str.length() + iIndexOf;
        spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 0);
        spannableString.setSpan(new CustomTypefaceSpan("", o.a(getContext(), "Roboto/Roboto-Bold.ttf")), iIndexOf, length, 33);
        this.f19732k.setText(spannableString);
    }

    private void yd() {
        if (getArguments() != null && getArguments().containsKey("EXTRA_ADD_DEVICE_TYPE")) {
            String string = getArguments().getString("EXTRA_ADD_DEVICE_TYPE");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f19729f = AddDeviceViewType.fromValue(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof com.tplink.hellotp.features.onboarding.successfulsetup.a) {
            this.f19730g = (com.tplink.hellotp.features.onboarding.successfulsetup.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        yd();
        this.f19733o = (SuccessfulSetupUIResourceResolver) this.f21517a.h().get(SuccessfulSetupUIResourceResolver.class);
        int i11 = j.fragment_common_page_with_center_image_template;
        AddDeviceViewType addDeviceViewType = this.f19729f;
        if (addDeviceViewType != null) {
            int i12 = b.f19736a[addDeviceViewType.ordinal()];
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                i11 = j.fragment_common_page_with_animation_template;
            } else if (i12 == 4 || i12 == 5) {
                i11 = j.fragment_common_page_multi_layer_full_bleed_button_template;
            }
        }
        return layoutInflater.inflate(i11, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19731i = new xk.a(view);
        this.f19732k = (TextView) view.findViewById(i.text_subtitle);
        String displayString = this.f19729f.getDisplayString(getContext());
        String string = getString(p.remote_control_label);
        int i11 = b.f19736a[this.f19729f.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            this.f19731i.d(new b.C0802b().f0(getString(p.almost_done_exclamation_title)).c0(getString(p.kc200_almost_done_msg)).V(getString(p.button_ok_uppercase)).T(this.f19734p).F(SuccessfulSetupAnimationResolver.a(this.f19729f)).E());
            return;
        }
        if (i11 == 4 || i11 == 5) {
            this.f19731i.d(new b.C0802b().f0(getString(p.almost_done_exclamation_title)).c0(getString(p.config_success_status_connecting_internet, displayString)).V(getString(p.button_ok_uppercase)).T(this.f19734p).W(this.f19733o.c(this.f19729f)).X(this.f19733o.d(this.f19729f)).E());
        } else {
            this.f19731i.d(new b.C0802b().f0(getString(p.almost_done_exclamation_title)).c0(getString(p.almost_done_message_2, displayString, string, displayString)).V(getString(p.button_ok_uppercase)).T(this.f19734p).H(h.graphic_turn_on_remote_control).E());
            ud(string);
        }
    }
}
