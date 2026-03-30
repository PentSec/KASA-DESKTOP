package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutItemTrvLeftTextRightCheckmarkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37312b;

    protected LayoutItemTrvLeftTextRightCheckmarkBinding(Object obj, View view, int i11, ImageView imageView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f37311a = imageView;
        this.f37312b = textViewPlus;
    }
}
