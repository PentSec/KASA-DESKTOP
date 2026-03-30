package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutFullScreenControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f37153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f37158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MultiLiveVideoViewModel f37159g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f37160i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f37161k;

    protected LayoutFullScreenControlBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
        super(obj, view, i11);
        this.f37153a = imageView;
        this.f37154b = imageView2;
        this.f37155c = imageView3;
        this.f37156d = imageView4;
        this.f37157e = imageView5;
    }

    public abstract void d(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel);

    public abstract void e(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void f(@Nullable f fVar);

    public abstract void h(@Nullable TalkViewModel talkViewModel);
}
