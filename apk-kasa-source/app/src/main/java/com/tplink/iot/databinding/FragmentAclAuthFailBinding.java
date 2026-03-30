package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAclAuthFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f31116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f31121g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f31122i;

    protected FragmentAclAuthFailBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f31115a = button;
        this.f31116b = button2;
        this.f31117c = imageView;
        this.f31118d = textView;
        this.f31119e = textView2;
    }

    public abstract void d(@Nullable LiveData<Boolean> liveData);
}
