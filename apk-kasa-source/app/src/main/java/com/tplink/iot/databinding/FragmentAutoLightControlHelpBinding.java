package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAutoLightControlHelpBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f31204c;

    protected FragmentAutoLightControlHelpBinding(Object obj, View view, int i11, Button button, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f31202a = button;
        this.f31203b = imageView;
        this.f31204c = textView;
    }
}
