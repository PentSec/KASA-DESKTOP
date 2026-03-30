package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorbellCallViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoorbellCallBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f26563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f26564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CheckBox f26565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f26566g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26567i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected DoorbellCallViewModel f26568k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26569o;

    protected ActivityDoorbellCallBinding(Object obj, View view, int i11, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, Toolbar toolbar, ImageView imageView, CheckBox checkBox, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f26560a = linearLayout;
        this.f26561b = linearLayout2;
        this.f26562c = textView;
        this.f26563d = toolbar;
        this.f26564e = imageView;
        this.f26565f = checkBox;
        this.f26566g = textView2;
        this.f26567i = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DoorbellCallViewModel doorbellCallViewModel);
}
