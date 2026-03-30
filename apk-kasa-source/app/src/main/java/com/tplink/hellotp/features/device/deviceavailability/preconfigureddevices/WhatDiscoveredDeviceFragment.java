package com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class WhatDiscoveredDeviceFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f14812g = "WhatDiscoveredDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f14813f = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.h
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f14836a.Ad(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        getActivity().finish();
    }

    private xk.b ud() {
        return new b.C0802b().f0(getString(p.what_discoveryed_device_title)).c0(yd()).V(getString(p.button_got_it)).T(this.f14813f).E();
    }

    private String yd() {
        return getString(p.what_discoveryed_device_message_1) + "\n" + getString(p.what_discoveryed_device_message_2) + "\n" + getString(p.what_discoveryed_device_message_3) + "\n";
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_background_image_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(ud());
    }
}
