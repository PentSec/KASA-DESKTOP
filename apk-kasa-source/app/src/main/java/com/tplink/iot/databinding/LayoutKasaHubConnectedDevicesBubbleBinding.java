package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaHubConnectedDevicesBubbleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f37354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37355c;

    protected LayoutKasaHubConnectedDevicesBubbleBinding(Object obj, View view, int i11, LinearLayout linearLayout, View view2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f37353a = linearLayout;
        this.f37354b = view2;
        this.f37355c = textViewPlus;
    }

    @NonNull
    public static LayoutKasaHubConnectedDevicesBubbleBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutKasaHubConnectedDevicesBubbleBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutKasaHubConnectedDevicesBubbleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_kasa_hub_connected_devices_bubble, viewGroup, z11, obj);
    }
}
