package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.TimezoneViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTimeZoneNewIpcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f30281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f30283g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected TimezoneViewModel f30284i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30285k;

    protected ActivityTimeZoneNewIpcBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, TextView textView, TextView textView2, TextView textView3, Button button, RecyclerView recyclerView, Toolbar toolbar) {
        super(obj, view, i11);
        this.f30277a = cameraLoadingView;
        this.f30278b = textView;
        this.f30279c = textView2;
        this.f30280d = textView3;
        this.f30281e = button;
        this.f30282f = recyclerView;
        this.f30283g = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable TimezoneViewModel timezoneViewModel);
}
