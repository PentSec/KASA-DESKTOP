package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotCleanSettingCardBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f36531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f36532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f36535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected b f36536f;

    protected ItemRobotCleanSettingCardBinding(Object obj, View view, int i11, CardView cardView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, View view2) {
        super(obj, view, i11);
        this.f36531a = cardView;
        this.f36532b = imageView;
        this.f36533c = constraintLayout;
        this.f36534d = textView;
        this.f36535e = view2;
    }

    public abstract void d(@Nullable b bVar);
}
