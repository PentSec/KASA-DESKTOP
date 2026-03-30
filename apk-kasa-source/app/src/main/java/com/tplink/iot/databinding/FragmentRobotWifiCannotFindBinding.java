package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotWifiCannotFindBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Toolbar f34578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34579d;

    protected FragmentRobotWifiCannotFindBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f34576a = imageView;
        this.f34577b = linearLayout;
        this.f34578c = toolbar;
        this.f34579d = textView;
    }
}
