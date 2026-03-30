package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import fu.RobotPartitionIconBean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotPartitionIconBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected RobotPartitionIconBean f36631c;

    protected ItemRobotPartitionIconBinding(Object obj, View view, int i11, ImageView imageView, ConstraintLayout constraintLayout) {
        super(obj, view, i11);
        this.f36629a = imageView;
        this.f36630b = constraintLayout;
    }

    public abstract void d(@Nullable RobotPartitionIconBean robotPartitionIconBean);
}
