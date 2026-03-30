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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.MeowDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMeowDetectionBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f28291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f28292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f28295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28296g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28297i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28298k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CheckBox f28300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28303s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final Toolbar f28304v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28305w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f28306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f28307y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected MeowDetectionViewModel f28308z;

    protected ActivityMeowDetectionBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CheckBox checkBox, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, Toolbar toolbar, LinearLayout linearLayout2, TPSeekbar tPSeekbar, TextView textView6) {
        super(obj, view, i11);
        this.f28290a = view2;
        this.f28291b = view3;
        this.f28292c = view4;
        this.f28293d = frameLayout;
        this.f28294e = constraintLayout;
        this.f28295f = imageView;
        this.f28296g = linearLayout;
        this.f28297i = textView;
        this.f28298k = textView2;
        this.f28299o = textView3;
        this.f28300p = checkBox;
        this.f28301q = textView4;
        this.f28302r = constraintLayout2;
        this.f28303s = textView5;
        this.f28304v = toolbar;
        this.f28305w = linearLayout2;
        this.f28306x = tPSeekbar;
        this.f28307y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MeowDetectionViewModel meowDetectionViewModel);
}
