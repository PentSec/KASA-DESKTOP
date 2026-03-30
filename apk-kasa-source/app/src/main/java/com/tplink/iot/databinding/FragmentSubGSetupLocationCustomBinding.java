package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGSetupLocationCustomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f35312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f35313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f35314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f35317g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35318i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35319k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f35320o;

    protected FragmentSubGSetupLocationCustomBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, TextView textView) {
        super(obj, view, i11);
        this.f35311a = tPRefreshableButton2;
        this.f35312b = drawableEditText;
        this.f35313c = flowTagLayout;
        this.f35314d = imageView;
        this.f35315e = linearLayout;
        this.f35316f = linearLayout2;
        this.f35317g = view2;
        this.f35318i = textView;
    }
}
