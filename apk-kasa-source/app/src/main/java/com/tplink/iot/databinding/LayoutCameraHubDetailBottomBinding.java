package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraHubDetailBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f36876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f36877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f36878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f36879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f36880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f36881g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f36882i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f36883k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f36884o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f36885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f36886q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ContentScrollView f36887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f36888s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final View f36889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected CameraHubDetailViewModel f36890w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36891x;

    protected LayoutCameraHubDetailBottomBinding(Object obj, View view, int i11, ImageView imageView, View view2, TPSwitchCompat tPSwitchCompat, ItemSettingLayout itemSettingLayout, ItemInfoLayout itemInfoLayout, RelativeLayout relativeLayout, ItemInfoLayout itemInfoLayout2, ItemInfoLayout itemInfoLayout3, ItemInfoLayout itemInfoLayout4, ImageView imageView2, MultiFeaturesGridView multiFeaturesGridView, RelativeLayout relativeLayout2, ContentScrollView contentScrollView, TextView textView, View view3) {
        super(obj, view, i11);
        this.f36875a = imageView;
        this.f36876b = view2;
        this.f36877c = tPSwitchCompat;
        this.f36878d = itemSettingLayout;
        this.f36879e = itemInfoLayout;
        this.f36880f = relativeLayout;
        this.f36881g = itemInfoLayout2;
        this.f36882i = itemInfoLayout3;
        this.f36883k = itemInfoLayout4;
        this.f36884o = imageView2;
        this.f36885p = multiFeaturesGridView;
        this.f36886q = relativeLayout2;
        this.f36887r = contentScrollView;
        this.f36888s = textView;
        this.f36889v = view3;
    }

    public abstract void d(@Nullable CameraHubDetailViewModel cameraHubDetailViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
