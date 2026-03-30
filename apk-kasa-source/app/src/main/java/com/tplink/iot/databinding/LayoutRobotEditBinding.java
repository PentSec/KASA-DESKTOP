package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotEditBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37922b;

    protected LayoutRobotEditBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView) {
        super(obj, view, i11);
        this.f37921a = appCompatImageView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
