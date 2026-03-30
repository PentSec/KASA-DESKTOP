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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPatrolModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28652g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CheckBox f28653i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f28654k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Toolbar f28655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28657q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28658r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28659s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected PatrolModeViewModel f28660v;

    protected ActivityPatrolModeBinding(Object obj, View view, int i11, View view2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, CameraLoadingView cameraLoadingView, LinearLayout linearLayout3, CheckBox checkBox, ToastTipBarView toastTipBarView, Toolbar toolbar, TextView textView, RecyclerView recyclerView, TextView textView2) {
        super(obj, view, i11);
        this.f28646a = view2;
        this.f28647b = imageView;
        this.f28648c = imageView2;
        this.f28649d = linearLayout;
        this.f28650e = linearLayout2;
        this.f28651f = cameraLoadingView;
        this.f28652g = linearLayout3;
        this.f28653i = checkBox;
        this.f28654k = toastTipBarView;
        this.f28655o = toolbar;
        this.f28656p = textView;
        this.f28657q = recyclerView;
        this.f28658r = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PatrolModeViewModel patrolModeViewModel);
}
