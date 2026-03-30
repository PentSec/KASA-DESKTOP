package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.video.VideoQualityViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityVideoQualityBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f30556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f30559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f30560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30561g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected VideoQualityViewModel f30562i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30563k;

    protected ActivityVideoQualityBinding(Object obj, View view, int i11, ImageView imageView, CheckBox checkBox, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, ImageView imageView2, ImageView imageView3, TextView textView) {
        super(obj, view, i11);
        this.f30555a = imageView;
        this.f30556b = checkBox;
        this.f30557c = cameraLoadingView;
        this.f30558d = recyclerView;
        this.f30559e = imageView2;
        this.f30560f = imageView3;
        this.f30561g = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable VideoQualityViewModel videoQualityViewModel);
}
