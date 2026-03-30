package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityQsBulbNameInputBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f28909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28913e;

    protected ActivityQsBulbNameInputBinding(Object obj, View view, int i11, DrawableEditText drawableEditText, ImageView imageView, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28909a = drawableEditText;
        this.f28910b = imageView;
        this.f28911c = relativeLayout;
        this.f28912d = textView;
        this.f28913e = textView2;
    }
}
