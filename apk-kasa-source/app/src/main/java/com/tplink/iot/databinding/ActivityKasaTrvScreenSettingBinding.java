package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvScreenSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f27737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f27740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f27743g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27744i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f27745k;

    protected ActivityKasaTrvScreenSettingBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextViewPlus textViewPlus, ImageView imageView3, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, ImageView imageView4) {
        super(obj, view, i11);
        this.f27737a = imageView;
        this.f27738b = imageView2;
        this.f27739c = textViewPlus;
        this.f27740d = imageView3;
        this.f27741e = textViewPlus2;
        this.f27742f = textViewPlus3;
        this.f27743g = imageView4;
    }
}
