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
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.BarkDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBarkDetectionBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25716g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckBox f25717i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f25718k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f25721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f25723s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f25724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f25725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final View f25726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected BarkDetectionViewModel f25728z;

    protected ActivityBarkDetectionBinding(Object obj, View view, int i11, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CheckBox checkBox, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, Toolbar toolbar, LinearLayout linearLayout2, TPSeekbar tPSeekbar, View view2, View view3, View view4, TextView textView6) {
        super(obj, view, i11);
        this.f25710a = frameLayout;
        this.f25711b = constraintLayout;
        this.f25712c = imageView;
        this.f25713d = linearLayout;
        this.f25714e = textView;
        this.f25715f = textView2;
        this.f25716g = textView3;
        this.f25717i = checkBox;
        this.f25718k = textView4;
        this.f25719o = constraintLayout2;
        this.f25720p = textView5;
        this.f25721q = toolbar;
        this.f25722r = linearLayout2;
        this.f25723s = tPSeekbar;
        this.f25724v = view2;
        this.f25725w = view3;
        this.f25726x = view4;
        this.f25727y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BarkDetectionViewModel barkDetectionViewModel);
}
