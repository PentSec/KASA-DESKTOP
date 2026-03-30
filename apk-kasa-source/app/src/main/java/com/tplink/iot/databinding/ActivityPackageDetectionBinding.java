package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.PackageDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPackageDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f28631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f28635g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f28636i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f28637k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CheckBox f28638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected PackageDetectionViewModel f28639p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28640q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch f28641r;

    protected ActivityPackageDetectionBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, Toolbar toolbar, View view2, View view3, CheckBox checkBox) {
        super(obj, view, i11);
        this.f28629a = constraintLayout;
        this.f28630b = imageView;
        this.f28631c = textView;
        this.f28632d = textView2;
        this.f28633e = linearLayout;
        this.f28634f = textView3;
        this.f28635g = toolbar;
        this.f28636i = view2;
        this.f28637k = view3;
        this.f28638o = checkBox;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PackageDetectionViewModel packageDetectionViewModel);
}
