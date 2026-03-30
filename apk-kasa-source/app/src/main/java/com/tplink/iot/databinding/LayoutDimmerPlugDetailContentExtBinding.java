package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.libbaseui.base.widget.BulbPresetsView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDimmerPlugDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessControllerLayout f37095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final BulbPresetsView f37096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f37097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37101g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37102i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f37103k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f37104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected DimmerPlugDetailViewModel f37106q;

    protected LayoutDimmerPlugDetailContentExtBinding(Object obj, View view, int i11, BrightnessControllerLayout brightnessControllerLayout, BulbPresetsView bulbPresetsView, DiffuseViewV2 diffuseViewV2, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f37095a = brightnessControllerLayout;
        this.f37096b = bulbPresetsView;
        this.f37097c = diffuseViewV2;
        this.f37098d = imageView;
        this.f37099e = linearLayout;
        this.f37100f = constraintLayout;
        this.f37101g = linearLayout2;
        this.f37102i = linearLayout3;
        this.f37103k = textView;
        this.f37104o = textView2;
    }
}
