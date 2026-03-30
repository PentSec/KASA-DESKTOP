package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemNetworkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected WirelessConnectedStatus f36456f;

    protected ItemNetworkBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f36451a = appCompatImageView;
        this.f36452b = appCompatImageView2;
        this.f36453c = constraintLayout;
        this.f36454d = appCompatTextView;
        this.f36455e = appCompatTextView2;
    }

    public abstract void d(@Nullable WirelessConnectedStatus wirelessConnectedStatus);
}
