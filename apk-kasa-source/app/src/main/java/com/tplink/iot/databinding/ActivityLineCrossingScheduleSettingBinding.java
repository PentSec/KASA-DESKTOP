package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView;
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingScheduleViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLineCrossingScheduleSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f28164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f28166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecordCustomSettingView f28170g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28171i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28172k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f28174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f28175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final AppBarLayout f28176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected LineCrossingScheduleViewModel f28177s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28178v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected RadioGroup.OnCheckedChangeListener f28179w;

    protected ActivityLineCrossingScheduleSettingBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, RecordCustomSettingView recordCustomSettingView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, AppCompatImageView appCompatImageView, Toolbar toolbar, AppBarLayout appBarLayout) {
        super(obj, view, i11);
        this.f28164a = textView;
        this.f28165b = cameraLoadingView;
        this.f28166c = textView2;
        this.f28167d = textView3;
        this.f28168e = textView4;
        this.f28169f = textView5;
        this.f28170g = recordCustomSettingView;
        this.f28171i = linearLayout;
        this.f28172k = linearLayout2;
        this.f28173o = linearLayout3;
        this.f28174p = appCompatImageView;
        this.f28175q = toolbar;
        this.f28176r = appBarLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable LineCrossingScheduleViewModel lineCrossingScheduleViewModel);
}
