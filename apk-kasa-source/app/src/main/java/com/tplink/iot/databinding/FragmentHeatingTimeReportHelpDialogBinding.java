package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentHeatingTimeReportHelpDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f32905c;

    protected FragmentHeatingTimeReportHelpDialogBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f32903a = imageView;
        this.f32904b = imageView2;
        this.f32905c = textViewPlus;
    }
}
