package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraChargeBatteryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34864g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34866k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f34868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f34869q;

    protected FragmentSubCameraChargeBatteryBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f34858a = button;
        this.f34859b = imageView;
        this.f34860c = imageView2;
        this.f34861d = imageView3;
        this.f34862e = linearLayout;
        this.f34863f = linearLayout2;
        this.f34864g = textView;
        this.f34865i = textView2;
        this.f34866k = textView3;
        this.f34867o = textView4;
    }
}
