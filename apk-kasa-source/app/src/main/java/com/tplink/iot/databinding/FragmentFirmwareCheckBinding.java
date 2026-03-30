package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareCheckViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentFirmwareCheckBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f32848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f32849g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32850i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected FirmwareCheckViewModel f32851k;

    protected FragmentFirmwareCheckBinding(Object obj, View view, int i11, TextView textView, TextView textView2, Button button, ImageView imageView, RelativeLayout relativeLayout, ImageView imageView2, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32843a = textView;
        this.f32844b = textView2;
        this.f32845c = button;
        this.f32846d = imageView;
        this.f32847e = relativeLayout;
        this.f32848f = imageView2;
        this.f32849g = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable FirmwareCheckViewModel firmwareCheckViewModel);
}
