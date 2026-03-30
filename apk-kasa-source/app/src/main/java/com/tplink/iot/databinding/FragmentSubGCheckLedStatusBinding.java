package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGCheckLedStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f35146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35147d;

    protected FragmentSubGCheckLedStatusBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout) {
        super(obj, view, i11);
        this.f35144a = button;
        this.f35145b = imageView;
        this.f35146c = variousImageViewLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
