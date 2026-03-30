package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgQsFirmwareRestartGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f35493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f35499g;

    protected FragmentSubgQsFirmwareRestartGuideBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f35493a = tPRefreshableButton2;
        this.f35494b = frameLayout;
        this.f35495c = imageView;
        this.f35496d = linearLayout;
        this.f35497e = textView;
    }

    public abstract void d(@Nullable f fVar);
}
