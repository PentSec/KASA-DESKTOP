package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.RobotCleanRoomItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotRoomCleanOrderBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotCleanRoomItem f36662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected Integer f36663e;

    protected ItemRobotRoomCleanOrderBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36659a = imageView;
        this.f36660b = textView;
        this.f36661c = textView2;
    }

    public abstract void d(@Nullable RobotCleanRoomItem robotCleanRoomItem);

    public abstract void e(@Nullable Integer num);
}
