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
import com.tplink.iot.viewmodel.ipcamera.play.ModeDetectionSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityModeDetectSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28315g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28316i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Toolbar f28317k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CheckBox f28319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28321r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected ModeDetectionSettingsViewModel f28322s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch f28324w;

    protected ActivityModeDetectSettingBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, CameraLoadingView cameraLoadingView, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, Toolbar toolbar, LinearLayout linearLayout, CheckBox checkBox, ItemSettingLayout itemSettingLayout8, TextView textView) {
        super(obj, view, i11);
        this.f28309a = itemSettingLayout;
        this.f28310b = itemSettingLayout2;
        this.f28311c = itemSettingLayout3;
        this.f28312d = cameraLoadingView;
        this.f28313e = itemSettingLayout4;
        this.f28314f = itemSettingLayout5;
        this.f28315g = itemSettingLayout6;
        this.f28316i = itemSettingLayout7;
        this.f28317k = toolbar;
        this.f28318o = linearLayout;
        this.f28319p = checkBox;
        this.f28320q = itemSettingLayout8;
        this.f28321r = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable ModeDetectionSettingsViewModel modeDetectionSettingsViewModel);
}
