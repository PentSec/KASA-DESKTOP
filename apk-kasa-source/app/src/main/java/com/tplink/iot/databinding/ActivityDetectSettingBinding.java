package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDetectSettingBinding extends ViewDataBinding {

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26322g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26323i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26324k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final Toolbar f26327q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26328r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final CheckBox f26329s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f26331w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f26332x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected DetectionSettingsViewModel f26333y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26334z;

    protected ActivityDetectSettingBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, CameraLoadingView cameraLoadingView, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, ItemSettingLayout itemSettingLayout8, ItemSettingLayout itemSettingLayout9, ItemSettingLayout itemSettingLayout10, Toolbar toolbar, LinearLayout linearLayout, CheckBox checkBox, ItemSettingLayout itemSettingLayout11, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f26316a = itemSettingLayout;
        this.f26317b = itemSettingLayout2;
        this.f26318c = itemSettingLayout3;
        this.f26319d = itemSettingLayout4;
        this.f26320e = itemSettingLayout5;
        this.f26321f = cameraLoadingView;
        this.f26322g = itemSettingLayout6;
        this.f26323i = itemSettingLayout7;
        this.f26324k = itemSettingLayout8;
        this.f26325o = itemSettingLayout9;
        this.f26326p = itemSettingLayout10;
        this.f26327q = toolbar;
        this.f26328r = linearLayout;
        this.f26329s = checkBox;
        this.f26330v = itemSettingLayout11;
        this.f26331w = textView;
        this.f26332x = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DetectionSettingsViewModel detectionSettingsViewModel);
}
