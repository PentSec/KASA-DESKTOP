package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGSetupAvatarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f35298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35300g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35301i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35302k;

    protected FragmentSubGSetupAvatarBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, RecyclerView recyclerView, ImageView imageView, LinearLayout linearLayout, View view2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35294a = tPRefreshableButton2;
        this.f35295b = recyclerView;
        this.f35296c = imageView;
        this.f35297d = linearLayout;
        this.f35298e = view2;
        this.f35299f = textView;
        this.f35300g = textView2;
    }
}
