package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvSettingTitleItemBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f38394b;

    protected LayoutTrvSettingTitleItemBinding(Object obj, View view, int i11, View view2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f38393a = view2;
        this.f38394b = textViewPlus;
    }
}
