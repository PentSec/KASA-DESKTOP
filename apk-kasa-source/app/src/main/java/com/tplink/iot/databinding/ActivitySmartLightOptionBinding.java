package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.smartlight.SmartNightLightViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySmartLightOptionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f29785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f29786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f29787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CheckBox f29789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected SmartNightLightViewModel f29790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29791g;

    protected ActivitySmartLightOptionBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TextView textView2, FrameLayout frameLayout, CheckBox checkBox) {
        super(obj, view, i11);
        this.f29785a = imageView;
        this.f29786b = textView;
        this.f29787c = textView2;
        this.f29788d = frameLayout;
        this.f29789e = checkBox;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SmartNightLightViewModel smartNightLightViewModel);
}
