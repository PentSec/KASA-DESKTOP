package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotSettingBinding extends ViewDataBinding {

    @NonNull
    public final CameraLoadingView A;

    @NonNull
    public final AppCompatImageView B;

    @NonNull
    public final AppCompatTextView H;

    @NonNull
    public final AppCompatTextView I;

    @Bindable
    protected Boolean L;

    @Bindable
    protected View.OnClickListener M;

    @Bindable
    protected Boolean P;

    @Bindable
    protected Boolean Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29474g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29475i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29476k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29481s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f29482v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29483w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29484x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29485y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ToolBar f29486z;

    protected ActivityRobotSettingBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, ItemSettingLayoutNew itemSettingLayoutNew2, ItemSettingLayoutNew itemSettingLayoutNew3, ItemSettingLayoutNew itemSettingLayoutNew4, ItemSettingLayoutNew itemSettingLayoutNew5, ItemSettingLayoutNew itemSettingLayoutNew6, ItemSettingLayoutNew itemSettingLayoutNew7, ItemSettingLayoutNew itemSettingLayoutNew8, ItemSettingLayoutNew itemSettingLayoutNew9, ItemSettingLayoutNew itemSettingLayoutNew10, ItemSettingLayoutNew itemSettingLayoutNew11, ItemSettingLayoutNew itemSettingLayoutNew12, ConstraintLayout constraintLayout, ItemSettingLayoutNew itemSettingLayoutNew13, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, ToolBar toolBar, CameraLoadingView cameraLoadingView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f29468a = itemSettingLayoutNew;
        this.f29469b = itemSettingLayoutNew2;
        this.f29470c = itemSettingLayoutNew3;
        this.f29471d = itemSettingLayoutNew4;
        this.f29472e = itemSettingLayoutNew5;
        this.f29473f = itemSettingLayoutNew6;
        this.f29474g = itemSettingLayoutNew7;
        this.f29475i = itemSettingLayoutNew8;
        this.f29476k = itemSettingLayoutNew9;
        this.f29477o = itemSettingLayoutNew10;
        this.f29478p = itemSettingLayoutNew11;
        this.f29479q = itemSettingLayoutNew12;
        this.f29480r = constraintLayout;
        this.f29481s = itemSettingLayoutNew13;
        this.f29482v = imageView;
        this.f29483w = linearLayout;
        this.f29484x = linearLayout2;
        this.f29485y = frameLayout;
        this.f29486z = toolBar;
        this.A = cameraLoadingView;
        this.B = appCompatImageView;
        this.H = appCompatTextView;
        this.I = appCompatTextView2;
    }

    public abstract void d(@Nullable Boolean bool);

    public abstract void e(@Nullable Boolean bool);

    public abstract void f(@Nullable View.OnClickListener onClickListener);
}
