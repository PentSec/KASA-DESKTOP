package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackVodViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPlaybackToolbarPopupBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected f f37687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected PlaybackVodViewModel f37688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected PlaybackMainViewModel f37689e;

    protected LayoutPlaybackToolbarPopupBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2) {
        super(obj, view, i11);
        this.f37685a = imageView;
        this.f37686b = imageView2;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable PlaybackMainViewModel playbackMainViewModel);

    public abstract void f(@Nullable PlaybackVodViewModel playbackVodViewModel);
}
