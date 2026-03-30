package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraCheckLedStatusBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f34879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f34883g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34884i;

    protected FragmentSubCameraCheckLedStatusBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f34877a = button;
        this.f34878b = imageView;
        this.f34879c = variousImageViewLayout;
        this.f34880d = linearLayout;
        this.f34881e = textView;
        this.f34882f = textView2;
    }
}
