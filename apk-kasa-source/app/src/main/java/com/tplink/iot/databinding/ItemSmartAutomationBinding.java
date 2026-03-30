package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemSmartAutomationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f36707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Guideline f36708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f36709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f36710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f36712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f36713g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f36714i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f36715k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected SmartInfo f36716o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected SmartActionViewModel f36717p;

    protected ItemSmartAutomationBinding(Object obj, View view, int i11, View view2, Guideline guideline, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, SwitchCompat switchCompat, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36707a = view2;
        this.f36708b = guideline;
        this.f36709c = imageView;
        this.f36710d = imageView2;
        this.f36711e = constraintLayout;
        this.f36712f = switchCompat;
        this.f36713g = textView;
        this.f36714i = textView2;
        this.f36715k = textView3;
    }

    public abstract void d(@Nullable SmartActionViewModel smartActionViewModel);

    public abstract void e(@Nullable SmartInfo smartInfo);
}
