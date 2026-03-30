package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.RobotErrorStatusItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotErrorStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected RobotErrorStatusItem f36571e;

    protected ItemRobotErrorStatusBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36567a = imageView;
        this.f36568b = imageView2;
        this.f36569c = textView;
        this.f36570d = textView2;
    }

    public abstract void d(@Nullable RobotErrorStatusItem dVar);
}
