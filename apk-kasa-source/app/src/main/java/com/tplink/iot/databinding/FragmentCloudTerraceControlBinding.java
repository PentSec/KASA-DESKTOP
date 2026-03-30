package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCloudTerraceControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f32420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f32424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CloudTerraceControlPanel f32425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f32426g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32427i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CloudTerraceControlViewModel f32428k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected Boolean f32429o;

    protected FragmentCloudTerraceControlBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, CameraLoadingView cameraLoadingView, ImageView imageView3, CloudTerraceControlPanel cloudTerraceControlPanel, ImageView imageView4, TextView textView) {
        super(obj, view, i11);
        this.f32420a = constraintLayout;
        this.f32421b = imageView;
        this.f32422c = imageView2;
        this.f32423d = cameraLoadingView;
        this.f32424e = imageView3;
        this.f32425f = cloudTerraceControlPanel;
        this.f32426g = imageView4;
        this.f32427i = textView;
    }

    public abstract void d(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel);

    public abstract void e(@Nullable Boolean bool);
}
