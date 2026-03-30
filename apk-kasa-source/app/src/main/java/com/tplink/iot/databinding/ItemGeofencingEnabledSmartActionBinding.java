package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemGeofencingEnabledSmartActionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f36323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected SmartInfo f36326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f36327e;

    protected ItemGeofencingEnabledSmartActionBinding(Object obj, View view, int i11, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36323a = recyclerView;
        this.f36324b = textView;
        this.f36325c = textView2;
    }

    @NonNull
    public static ItemGeofencingEnabledSmartActionBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGeofencingEnabledSmartActionBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemGeofencingEnabledSmartActionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_geofencing_enabled_smart_action, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable SmartInfo smartInfo);
}
