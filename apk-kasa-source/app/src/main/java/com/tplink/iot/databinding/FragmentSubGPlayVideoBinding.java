package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.google.android.exoplayer2.ui.PlayerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGPlayVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PlayerView f35256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35258e;

    protected FragmentSubGPlayVideoBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, PlayerView playerView, RelativeLayout relativeLayout) {
        super(obj, view, i11);
        this.f35254a = imageView;
        this.f35255b = imageView2;
        this.f35256c = playerView;
        this.f35257d = relativeLayout;
    }
}
