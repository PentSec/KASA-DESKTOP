package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ModeSettingFooterViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38564b;

    protected ModeSettingFooterViewBinding(Object obj, View view, int i11, View view2, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f38563a = view2;
        this.f38564b = linearLayout;
    }
}
