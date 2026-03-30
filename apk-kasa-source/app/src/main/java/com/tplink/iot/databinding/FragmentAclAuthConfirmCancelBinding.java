package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthConfirmCancelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f31107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31110f;

    protected FragmentAclAuthConfirmCancelBinding(Object obj, View view, int i11, Button button, ImageView imageView, CameraLoadingView cameraLoadingView, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i11);
        this.f31105a = button;
        this.f31106b = imageView;
        this.f31107c = cameraLoadingView;
        this.f31108d = recyclerView;
        this.f31109e = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
