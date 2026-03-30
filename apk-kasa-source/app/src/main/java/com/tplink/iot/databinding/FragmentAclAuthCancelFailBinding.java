package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthCancelFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f31069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f31074g;

    protected FragmentAclAuthCancelFailBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f31068a = button;
        this.f31069b = button2;
        this.f31070c = imageView;
        this.f31071d = textView;
        this.f31072e = textView2;
    }

    public abstract void d(@Nullable LiveData<Boolean> liveData);
}
