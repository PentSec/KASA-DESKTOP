package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityHubAlarmSoundBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f27110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f27112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CheckBox f27113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f27115g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f27116i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27117k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f27119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f27120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f27121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f27122s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27123v;

    protected ActivityHubAlarmSoundBinding(Object obj, View view, int i11, View view2, View view3, LinearLayout linearLayout, TextView textView, CheckBox checkBox, TextView textView2, TextView textView3, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, CameraLoadingView cameraLoadingView, Toolbar toolbar, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f27109a = view2;
        this.f27110b = view3;
        this.f27111c = linearLayout;
        this.f27112d = textView;
        this.f27113e = checkBox;
        this.f27114f = textView2;
        this.f27115g = textView3;
        this.f27116i = imageView;
        this.f27117k = linearLayout2;
        this.f27118o = linearLayout3;
        this.f27119p = cameraLoadingView;
        this.f27120q = toolbar;
        this.f27121r = textView4;
        this.f27122s = textView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
