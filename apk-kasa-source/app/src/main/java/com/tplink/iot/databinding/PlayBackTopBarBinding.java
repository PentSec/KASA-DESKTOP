package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlayBackTopBarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f38605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f38608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f38609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f38610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f38611g;

    protected PlayBackTopBarBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView2) {
        super(obj, view, i11);
        this.f38605a = textView;
        this.f38606b = imageView;
        this.f38607c = imageView2;
        this.f38608d = imageView3;
        this.f38609e = textView2;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
