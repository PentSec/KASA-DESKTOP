package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotScheduleCustomEmptyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37983b;

    protected LayoutRobotScheduleCustomEmptyBinding(Object obj, View view, int i11, ImageView imageView, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f37982a = imageView;
        this.f37983b = appCompatTextView;
    }
}
