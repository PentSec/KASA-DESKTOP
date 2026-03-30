package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.RobotCustomCleanItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotCustomCleanSortableBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f36559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f36560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotCustomCleanItem f36561g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected boolean f36562i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected boolean f36563k;

    protected ItemRobotCustomCleanSortableBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2) {
        super(obj, view, i11);
        this.f36555a = imageView;
        this.f36556b = imageView2;
        this.f36557c = constraintLayout;
        this.f36558d = textView;
        this.f36559e = textView2;
        this.f36560f = view2;
    }

    public abstract void d(@Nullable RobotCustomCleanItem robotCustomCleanItem);

    public abstract void e(boolean z11);

    public abstract void f(boolean z11);
}
