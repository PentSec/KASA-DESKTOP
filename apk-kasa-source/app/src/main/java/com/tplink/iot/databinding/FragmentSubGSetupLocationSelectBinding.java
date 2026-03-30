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
public abstract class FragmentSubGSetupLocationSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f35330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f35333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35335g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35336i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35337k;

    protected FragmentSubGSetupLocationSelectBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, RecyclerView recyclerView, ImageView imageView, LinearLayout linearLayout, View view2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35329a = tPRefreshableButton2;
        this.f35330b = recyclerView;
        this.f35331c = imageView;
        this.f35332d = linearLayout;
        this.f35333e = view2;
        this.f35334f = textView;
        this.f35335g = textView2;
    }
}
