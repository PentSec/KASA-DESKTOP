package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaKe110InstallBaseLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f32986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32990g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32991i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32992k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f32993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32994p;

    protected FragmentKasaKe110InstallBaseLayoutBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, ImageView imageView2, LinearLayout linearLayout, TextViewPlus textViewPlus, TextView textView, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f32984a = button;
        this.f32985b = imageView;
        this.f32986c = variousImageViewLayout;
        this.f32987d = imageView2;
        this.f32988e = linearLayout;
        this.f32989f = textViewPlus;
        this.f32990g = textView;
        this.f32991i = textViewPlus2;
        this.f32992k = textViewPlus3;
    }
}
