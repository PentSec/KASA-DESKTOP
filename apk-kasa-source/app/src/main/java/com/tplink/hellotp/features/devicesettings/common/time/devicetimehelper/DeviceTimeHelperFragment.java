package com.tplink.hellotp.features.devicesettings.common.time.devicetimehelper;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeHelperFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f16952f = "DeviceTimeHelperFragment";

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_device_time_helper, viewGroup, false);
        this.f21518b = viewInflate;
        return viewInflate;
    }
}
