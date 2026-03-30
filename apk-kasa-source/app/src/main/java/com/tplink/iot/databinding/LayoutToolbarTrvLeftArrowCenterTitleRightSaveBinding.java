package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Toolbar f38327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f38328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f38329c;

    protected LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding(Object obj, View view, int i11, Toolbar toolbar, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f38327a = toolbar;
        this.f38328b = textViewPlus;
        this.f38329c = textViewPlus2;
    }
}
