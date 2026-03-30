package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPrivacyMaskBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f28845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CheckBox f28848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f28849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28850g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28851i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected PrivacyMaskViewModel f28852k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f28853o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28854p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected String f28855q;

    protected ActivityPrivacyMaskBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, TextView textView, FrameLayout frameLayout, ImageView imageView, CheckBox checkBox, ImageView imageView2, RelativeLayout relativeLayout, TextView textView2) {
        super(obj, view, i11);
        this.f28844a = cameraLoadingView;
        this.f28845b = textView;
        this.f28846c = frameLayout;
        this.f28847d = imageView;
        this.f28848e = checkBox;
        this.f28849f = imageView2;
        this.f28850g = relativeLayout;
        this.f28851i = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PrivacyMaskViewModel privacyMaskViewModel);
}
