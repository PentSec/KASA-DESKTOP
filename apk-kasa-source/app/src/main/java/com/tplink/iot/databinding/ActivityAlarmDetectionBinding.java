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
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AlarmDetectionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmDetectionBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f25442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f25446g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckBox f25447i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f25448k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25449o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25450p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f25451q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25452r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TPSeekbar f25453s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f25454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f25455w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final View f25456x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25457y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected AlarmDetectionViewModel f25458z;

    protected ActivityAlarmDetectionBinding(Object obj, View view, int i11, FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CheckBox checkBox, TextView textView4, ConstraintLayout constraintLayout2, TextView textView5, Toolbar toolbar, LinearLayout linearLayout2, TPSeekbar tPSeekbar, View view2, View view3, View view4, TextView textView6) {
        super(obj, view, i11);
        this.f25440a = frameLayout;
        this.f25441b = constraintLayout;
        this.f25442c = imageView;
        this.f25443d = linearLayout;
        this.f25444e = textView;
        this.f25445f = textView2;
        this.f25446g = textView3;
        this.f25447i = checkBox;
        this.f25448k = textView4;
        this.f25449o = constraintLayout2;
        this.f25450p = textView5;
        this.f25451q = toolbar;
        this.f25452r = linearLayout2;
        this.f25453s = tPSeekbar;
        this.f25454v = view2;
        this.f25455w = view3;
        this.f25456x = view4;
        this.f25457y = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AlarmDetectionViewModel alarmDetectionViewModel);
}
