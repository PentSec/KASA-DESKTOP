package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgDisplaySettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f33102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f33103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f33107g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33108i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33109k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f33112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33113r;

    protected FragmentKasaSubgDisplaySettingBinding(Object obj, View view, int i11, Button button, Button button2, TextView textView, ImageView imageView, ImageView imageView2, TextViewPlus textViewPlus, ImageView imageView3, TextViewPlus textViewPlus2, LinearLayout linearLayout, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, ImageView imageView4) {
        super(obj, view, i11);
        this.f33101a = button;
        this.f33102b = button2;
        this.f33103c = textView;
        this.f33104d = imageView;
        this.f33105e = imageView2;
        this.f33106f = textViewPlus;
        this.f33107g = imageView3;
        this.f33108i = textViewPlus2;
        this.f33109k = linearLayout;
        this.f33110o = textViewPlus3;
        this.f33111p = textViewPlus4;
        this.f33112q = imageView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
