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
public abstract class ItemGeofencingTerminalTriggerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f36343c;

    protected ItemGeofencingTerminalTriggerBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, SwitchCompat switchCompat) {
        super(obj, view, i11);
        this.f36341a = imageView;
        this.f36342b = textView;
        this.f36343c = switchCompat;
    }

    @NonNull
    public static ItemGeofencingTerminalTriggerBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGeofencingTerminalTriggerBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemGeofencingTerminalTriggerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_geofencing_terminal_trigger, viewGroup, z11, obj);
    }
}
