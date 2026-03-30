package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSwitchQuicksetupGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f35639f;

    protected FragmentSwitchQuicksetupGuideBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35634a = button;
        this.f35635b = imageView;
        this.f35636c = imageView2;
        this.f35637d = textView;
        this.f35638e = textView2;
    }
}
