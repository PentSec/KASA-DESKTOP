package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotNetworkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected WirelessConnectedStatus f36624d;

    protected ItemRobotNetworkBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f36621a = appCompatImageView;
        this.f36622b = appCompatImageView2;
        this.f36623c = appCompatTextView;
    }
}
