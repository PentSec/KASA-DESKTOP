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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.VehicleDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityVehicleDetectionBinding extends ViewDataBinding {

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f30446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f30447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f30448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f30451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30452g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30453i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30454k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f30455o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CheckBox f30456p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f30457q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30458r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f30459s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final Toolbar f30460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30461w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f30462x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected VehicleDetectionViewModel f30463y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30464z;

    protected ActivityVehicleDetectionBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CheckBox checkBox, TextView textView4, LinearLayout linearLayout2, TextView textView5, Toolbar toolbar, LinearLayout linearLayout3, TPSeekbar tPSeekbar) {
        super(obj, view, i11);
        this.f30446a = view2;
        this.f30447b = view3;
        this.f30448c = view4;
        this.f30449d = frameLayout;
        this.f30450e = constraintLayout;
        this.f30451f = imageView;
        this.f30452g = linearLayout;
        this.f30453i = textView;
        this.f30454k = textView2;
        this.f30455o = textView3;
        this.f30456p = checkBox;
        this.f30457q = textView4;
        this.f30458r = linearLayout2;
        this.f30459s = textView5;
        this.f30460v = toolbar;
        this.f30461w = linearLayout3;
        this.f30462x = tPSeekbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable VehicleDetectionViewModel vehicleDetectionViewModel);
}
