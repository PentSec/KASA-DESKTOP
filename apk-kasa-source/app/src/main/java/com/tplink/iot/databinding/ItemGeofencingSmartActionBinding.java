package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemGeofencingSmartActionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f36332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f36336e;

    protected ItemGeofencingSmartActionBinding(Object obj, View view, int i11, SwitchCompat switchCompat, TextView textView, ImageView imageView, TextView textView2, View view2) {
        super(obj, view, i11);
        this.f36332a = switchCompat;
        this.f36333b = textView;
        this.f36334c = imageView;
        this.f36335d = textView2;
        this.f36336e = view2;
    }

    @NonNull
    public static ItemGeofencingSmartActionBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGeofencingSmartActionBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemGeofencingSmartActionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_geofencing_smart_action, viewGroup, z11, obj);
    }
}
