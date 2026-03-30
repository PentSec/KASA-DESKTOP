package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvBindKe110GuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f33261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33265f;

    protected FragmentKasaTrvBindKe110GuideBinding(Object obj, View view, int i11, Button button, TextView textView, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f33260a = button;
        this.f33261b = textView;
        this.f33262c = imageView;
        this.f33263d = textViewPlus;
        this.f33264e = textViewPlus2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
