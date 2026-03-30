package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutItemKasaTrvReplaceBatteriesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37299c;

    protected LayoutItemKasaTrvReplaceBatteriesBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f37297a = imageView;
        this.f37298b = imageView2;
        this.f37299c = textViewPlus;
    }
}
