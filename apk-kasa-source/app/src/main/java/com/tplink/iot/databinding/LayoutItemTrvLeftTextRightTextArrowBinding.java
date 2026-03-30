package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutItemTrvLeftTextRightTextArrowBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f37317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37320d;

    protected LayoutItemTrvLeftTextRightTextArrowBinding(Object obj, View view, int i11, View view2, TextViewPlus textViewPlus, ImageView imageView, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f37317a = view2;
        this.f37318b = textViewPlus;
        this.f37319c = imageView;
        this.f37320d = textViewPlus2;
    }
}
