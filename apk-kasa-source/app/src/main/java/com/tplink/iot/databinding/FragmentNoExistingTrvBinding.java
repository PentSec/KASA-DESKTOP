package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentNoExistingTrvBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PointTextView f33631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TitleBarView f33632b;

    protected FragmentNoExistingTrvBinding(Object obj, View view, int i11, PointTextView pointTextView, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f33631a = pointTextView;
        this.f33632b = titleBarView;
    }
}
