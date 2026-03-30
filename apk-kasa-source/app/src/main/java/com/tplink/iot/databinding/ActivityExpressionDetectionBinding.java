package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.ExpressionDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityExpressionDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f26762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f26765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26767g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckBox f26768i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26769k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26770o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f26771p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f26772q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected ExpressionDetectionViewModel f26773r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26774s;

    protected ActivityExpressionDetectionBinding(Object obj, View view, int i11, View view2, View view3, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, CheckBox checkBox, TextView textView2, LinearLayout linearLayout2, TextView textView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f26761a = view2;
        this.f26762b = view3;
        this.f26763c = frameLayout;
        this.f26764d = constraintLayout;
        this.f26765e = imageView;
        this.f26766f = linearLayout;
        this.f26767g = textView;
        this.f26768i = checkBox;
        this.f26769k = textView2;
        this.f26770o = linearLayout2;
        this.f26771p = textView3;
        this.f26772q = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable ExpressionDetectionViewModel expressionDetectionViewModel);
}
