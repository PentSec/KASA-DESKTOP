package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraAlarmDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f26005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f26010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26011g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26012i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f26013k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26014o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final View f26015p;

    protected ActivityCameraAlarmDurationBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, NumberPickerView numberPickerView, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, View view2) {
        super(obj, view, i11);
        this.f26005a = imageView;
        this.f26006b = imageView2;
        this.f26007c = constraintLayout;
        this.f26008d = constraintLayout2;
        this.f26009e = linearLayout;
        this.f26010f = numberPickerView;
        this.f26011g = relativeLayout;
        this.f26012i = recyclerView;
        this.f26013k = textView;
        this.f26014o = textView2;
        this.f26015p = view2;
    }
}
