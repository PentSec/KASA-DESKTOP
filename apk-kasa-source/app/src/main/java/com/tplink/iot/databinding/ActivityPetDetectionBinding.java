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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.PetDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPetDetectionBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28690g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28691i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28692k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Toolbar f28694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final View f28695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final View f28696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f28697s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final CheckBox f28699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f28700x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f28701y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected PetDetectionViewModel f28702z;

    protected ActivityPetDetectionBinding(Object obj, View view, int i11, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, Toolbar toolbar, View view2, View view3, View view4, LinearLayout linearLayout2, CheckBox checkBox, TPSeekbar tPSeekbar, TextView textView6) {
        super(obj, view, i11);
        this.f28684a = frameLayout;
        this.f28685b = constraintLayout;
        this.f28686c = imageView;
        this.f28687d = linearLayout;
        this.f28688e = textView;
        this.f28689f = textView2;
        this.f28690g = textView3;
        this.f28691i = textView4;
        this.f28692k = constraintLayout2;
        this.f28693o = textView5;
        this.f28694p = toolbar;
        this.f28695q = view2;
        this.f28696r = view3;
        this.f28697s = view4;
        this.f28698v = linearLayout2;
        this.f28699w = checkBox;
        this.f28700x = tPSeekbar;
        this.f28701y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PetDetectionViewModel petDetectionViewModel);
}
