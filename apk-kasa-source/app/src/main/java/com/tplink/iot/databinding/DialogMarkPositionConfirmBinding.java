package com.tplink.iot.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.widget.multiOperationEditText.MultiOperationInputLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMarkPositionConfirmBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final EditText f30873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f30874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MultiOperationInputLayout f30875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f30876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30878g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f30879i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f30880k;

    protected DialogMarkPositionConfirmBinding(Object obj, View view, int i11, TextView textView, EditText editText, ImageView imageView, MultiOperationInputLayout multiOperationInputLayout, ImageView imageView2, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i11);
        this.f30872a = textView;
        this.f30873b = editText;
        this.f30874c = imageView;
        this.f30875d = multiOperationInputLayout;
        this.f30876e = imageView2;
        this.f30877f = textView2;
        this.f30878g = textView3;
        this.f30879i = view2;
    }

    public abstract void d(@Nullable MutableLiveData<String> mutableLiveData);
}
