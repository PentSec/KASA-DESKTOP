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
import com.tplink.iot.viewmodel.ipcamera.setting.DetectionRectViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDetectionRectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f26343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CheckBox f26344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26345g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26346i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CheckBox f26347k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26349p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f26350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final Toolbar f26351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f26352s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f26353v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f26354w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26355x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected DetectionRectViewModel f26356y;

    protected ActivityDetectionRectBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, ImageView imageView2, CheckBox checkBox, TextView textView2, LinearLayout linearLayout2, CheckBox checkBox2, TextView textView3, LinearLayout linearLayout3, TextView textView4, Toolbar toolbar, View view2, View view3, View view4) {
        super(obj, view, i11);
        this.f26339a = constraintLayout;
        this.f26340b = imageView;
        this.f26341c = linearLayout;
        this.f26342d = textView;
        this.f26343e = imageView2;
        this.f26344f = checkBox;
        this.f26345g = textView2;
        this.f26346i = linearLayout2;
        this.f26347k = checkBox2;
        this.f26348o = textView3;
        this.f26349p = linearLayout3;
        this.f26350q = textView4;
        this.f26351r = toolbar;
        this.f26352s = view2;
        this.f26353v = view3;
        this.f26354w = view4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DetectionRectViewModel detectionRectViewModel);
}
