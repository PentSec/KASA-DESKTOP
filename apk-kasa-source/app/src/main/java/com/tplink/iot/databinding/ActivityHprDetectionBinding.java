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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.HprDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityHprDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f27071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f27074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f27076g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckBox f27077i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27078k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27079o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f27080p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f27081q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected HprDetectionViewModel f27082r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27083s;

    protected ActivityHprDetectionBinding(Object obj, View view, int i11, View view2, View view3, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, CheckBox checkBox, TextView textView2, LinearLayout linearLayout2, TextView textView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f27070a = view2;
        this.f27071b = view3;
        this.f27072c = frameLayout;
        this.f27073d = constraintLayout;
        this.f27074e = imageView;
        this.f27075f = linearLayout;
        this.f27076g = textView;
        this.f27077i = checkBox;
        this.f27078k = textView2;
        this.f27079o = linearLayout2;
        this.f27080p = textView3;
        this.f27081q = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable HprDetectionViewModel hprDetectionViewModel);
}
