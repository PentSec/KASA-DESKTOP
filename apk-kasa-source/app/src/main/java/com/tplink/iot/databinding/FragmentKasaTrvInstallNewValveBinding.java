package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvInstallNewValveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f33313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f33315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f33316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f33317g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f33318i;

    protected FragmentKasaTrvInstallNewValveBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, ImageView imageView, PAGView pAGView, TextViewPlus textViewPlus2, TextView textView, TextView textView2, NestedScrollView nestedScrollView) {
        super(obj, view, i11);
        this.f33311a = textViewPlus;
        this.f33312b = imageView;
        this.f33313c = pAGView;
        this.f33314d = textViewPlus2;
        this.f33315e = textView;
        this.f33316f = textView2;
        this.f33317g = nestedScrollView;
    }
}
