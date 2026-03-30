package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutItemKasaTrvTroubleShootingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37306c;

    protected LayoutItemKasaTrvTroubleShootingBinding(Object obj, View view, int i11, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f37304a = imageView;
        this.f37305b = textViewPlus;
        this.f37306c = textViewPlus2;
    }
}
