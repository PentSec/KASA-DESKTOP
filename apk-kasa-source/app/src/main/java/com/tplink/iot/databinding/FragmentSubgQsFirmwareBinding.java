package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgQsFirmwareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ProgressBarButton f35464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35467g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f35468i;

    protected FragmentSubgQsFirmwareBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, ImageView imageView, LinearLayout linearLayout, ProgressBarButton progressBarButton, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35461a = tPRefreshableButton2;
        this.f35462b = imageView;
        this.f35463c = linearLayout;
        this.f35464d = progressBarButton;
        this.f35465e = textView;
        this.f35466f = textView2;
    }
}
