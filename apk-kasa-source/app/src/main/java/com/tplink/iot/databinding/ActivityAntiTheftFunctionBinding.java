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
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAntiTheftFunctionBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @Bindable
    protected View.OnClickListener B;

    @Bindable
    protected ObservableBoolean H;

    @Bindable
    protected ObservableBoolean I;

    @Bindable
    protected ObservableBoolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CheckBox f25566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f25568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f25571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25572g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f25573i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f25574k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f25575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f25576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25579s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25580v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final Toolbar f25581w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25582x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25583y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25584z;

    protected ActivityAntiTheftFunctionBinding(Object obj, View view, int i11, CheckBox checkBox, ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, View view2, TextView textView3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, CameraLoadingView cameraLoadingView, Toolbar toolbar, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView4) {
        super(obj, view, i11);
        this.f25566a = checkBox;
        this.f25567b = constraintLayout;
        this.f25568c = textView;
        this.f25569d = linearLayout;
        this.f25570e = textView2;
        this.f25571f = view2;
        this.f25572g = textView3;
        this.f25573i = imageView;
        this.f25574k = imageView2;
        this.f25575o = imageView3;
        this.f25576p = imageView4;
        this.f25577q = linearLayout2;
        this.f25578r = linearLayout3;
        this.f25579s = linearLayout4;
        this.f25580v = cameraLoadingView;
        this.f25581w = toolbar;
        this.f25582x = constraintLayout2;
        this.f25583y = constraintLayout3;
        this.f25584z = constraintLayout4;
        this.A = textView4;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable ObservableBoolean observableBoolean);

    public abstract void f(@Nullable ObservableBoolean observableBoolean);

    public abstract void h(@Nullable View.OnClickListener onClickListener);
}
