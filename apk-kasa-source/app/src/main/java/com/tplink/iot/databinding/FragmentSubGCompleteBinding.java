package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGCompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35158g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f35159i;

    protected FragmentSubGCompleteBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, TPRefreshableButton2 tPRefreshableButton2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f35152a = imageView;
        this.f35153b = linearLayout;
        this.f35154c = tPRefreshableButton2;
        this.f35155d = textView;
        this.f35156e = textView2;
        this.f35157f = textView3;
    }
}
