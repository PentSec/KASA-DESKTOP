package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.video.SmartHLVideoQualityViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySmartHlvideoQualityBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f29766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f29767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f29771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f29772g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f29773i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SmartHLVideoQualityViewModel f29774k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29775o;

    protected ActivitySmartHlvideoQualityBinding(Object obj, View view, int i11, ImageView imageView, CheckBox checkBox, ConstraintLayout constraintLayout, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, ImageView imageView2, ImageView imageView3, TextView textView) {
        super(obj, view, i11);
        this.f29766a = imageView;
        this.f29767b = checkBox;
        this.f29768c = constraintLayout;
        this.f29769d = cameraLoadingView;
        this.f29770e = recyclerView;
        this.f29771f = imageView2;
        this.f29772g = imageView3;
        this.f29773i = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SmartHLVideoQualityViewModel smartHLVideoQualityViewModel);
}
