package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPowerStripFinishSetupBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f37726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f37728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37729d;

    protected LayoutPowerStripFinishSetupBinding(Object obj, View view, int i11, Button button, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f37726a = button;
        this.f37727b = imageView;
        this.f37728c = textView;
        this.f37729d = textView2;
    }
}
