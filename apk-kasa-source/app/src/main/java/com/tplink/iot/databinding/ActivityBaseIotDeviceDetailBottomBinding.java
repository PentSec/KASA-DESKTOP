package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseIotDeviceDetailBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f25748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f25749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f25750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25754g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f25755i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25756k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ContentScrollView f25757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final View f25759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25760r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected IoTDetailBaseViewModel f25761s;

    protected ActivityBaseIotDeviceDetailBottomBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, View view2, TPSwitchCompat tPSwitchCompat, FrameLayout frameLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView3, RelativeLayout relativeLayout3, ContentScrollView contentScrollView, TextView textView, View view3) {
        super(obj, view, i11);
        this.f25748a = imageView;
        this.f25749b = imageView2;
        this.f25750c = view2;
        this.f25751d = tPSwitchCompat;
        this.f25752e = frameLayout;
        this.f25753f = relativeLayout;
        this.f25754g = relativeLayout2;
        this.f25755i = imageView3;
        this.f25756k = relativeLayout3;
        this.f25757o = contentScrollView;
        this.f25758p = textView;
        this.f25759q = view3;
    }

    public abstract void d(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
