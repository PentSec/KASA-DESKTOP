package com.tplink.hellotp.features.onboarding.presetupvalidation;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import u7.h;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchToWifiFragment extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f19315d = "SwitchToWifiFragment";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f19316e = "AddDeviceViewType";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f19317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f19318b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f19319c = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnalyticsUtil.b(null, false);
            SwitchToWifiFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SwitchToWifiFragment.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    public interface c {
        void E4(Context context, AddDeviceViewType addDeviceViewType);
    }

    public static SwitchToWifiFragment Jc(Bundle bundle) {
        SwitchToWifiFragment switchToWifiFragment = new SwitchToWifiFragment();
        switchToWifiFragment.setArguments(bundle);
        return switchToWifiFragment;
    }

    public void Lc(c cVar) {
        this.f19317a = cVar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
        new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.tws_connect_to_wifi)).c0(getString(p.kc200_presetup_connect_to_Wi_Fi_msg, getString(p.text_android_device))).W("svg/onboardingpresetup/connect_to_wifi.svg").V(getString(p.qig_go_to_settings)).T(this.f19319c).S(h.close).R(this.f19318b).E());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        c cVar;
        super.onResume();
        AddDeviceViewType addDeviceViewType = getArguments() != null ? (AddDeviceViewType) getArguments().getSerializable(f19316e) : null;
        if (!d.b(getContext()) || (cVar = this.f19317a) == null || addDeviceViewType == null) {
            return;
        }
        cVar.E4(getContext(), addDeviceViewType);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }
}
