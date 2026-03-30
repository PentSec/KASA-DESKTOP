package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentNewFunctionMoreUpdatesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f33625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33626b;

    protected FragmentNewFunctionMoreUpdatesBinding(Object obj, View view, int i11, TextView textView) {
        super(obj, view, i11);
        this.f33625a = textView;
    }
}
