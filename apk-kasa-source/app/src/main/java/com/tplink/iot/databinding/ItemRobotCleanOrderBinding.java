package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotCleanOrderBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected RobotCleanItemParams f36526c;

    protected ItemRobotCleanOrderBinding(Object obj, View view, int i11, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f36524a = imageView;
        this.f36525b = textView;
    }

    public abstract void d(@Nullable RobotCleanItemParams robotCleanItemParams);
}
