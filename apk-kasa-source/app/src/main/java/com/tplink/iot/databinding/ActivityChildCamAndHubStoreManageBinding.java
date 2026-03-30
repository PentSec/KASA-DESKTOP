package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.iot.widget.progress.MultistageProgress;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityChildCamAndHubStoreManageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LayoutCameraSdCardHintBinding f26184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26187g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26188i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CheckBox f26189k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26190o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f26191p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final MultistageProgress f26192q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final Toolbar f26193r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f26194s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected StoreManageViewModel f26195v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26196w;

    protected ActivityChildCamAndHubStoreManageBinding(Object obj, View view, int i11, TextView textView, TextView textView2, RelativeLayout relativeLayout, LayoutCameraSdCardHintBinding layoutCameraSdCardHintBinding, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, CheckBox checkBox, RecyclerView recyclerView, TextView textView3, MultistageProgress multistageProgress, Toolbar toolbar, TextView textView4) {
        super(obj, view, i11);
        this.f26181a = textView;
        this.f26182b = textView2;
        this.f26183c = relativeLayout;
        this.f26184d = layoutCameraSdCardHintBinding;
        this.f26185e = cameraLoadingView;
        this.f26186f = linearLayout;
        this.f26187g = linearLayout2;
        this.f26188i = linearLayout3;
        this.f26189k = checkBox;
        this.f26190o = recyclerView;
        this.f26191p = textView3;
        this.f26192q = multistageProgress;
        this.f26193r = toolbar;
        this.f26194s = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable StoreManageViewModel storeManageViewModel);
}
