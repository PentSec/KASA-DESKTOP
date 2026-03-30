package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraPairingDeviceListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PullToRefreshContainer f35085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35090g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35091i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35092k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f35093o;

    protected FragmentSubCameraPairingDeviceListBinding(Object obj, View view, int i11, ImageView imageView, PullToRefreshContainer pullToRefreshContainer, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f35084a = imageView;
        this.f35085b = pullToRefreshContainer;
        this.f35086c = recyclerView;
        this.f35087d = textView;
        this.f35088e = textView2;
        this.f35089f = textView3;
        this.f35090g = textView4;
        this.f35091i = textView5;
    }
}
