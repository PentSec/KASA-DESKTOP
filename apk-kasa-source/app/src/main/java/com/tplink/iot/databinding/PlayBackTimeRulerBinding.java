package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlayBackTimeRulerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f38595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TimeAxisLayout f38596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f38597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f38598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected TimeAxisLayout.b f38599f;

    protected PlayBackTimeRulerBinding(Object obj, View view, int i11, ImageView imageView, TextView textView, TimeAxisLayout timeAxisLayout) {
        super(obj, view, i11);
        this.f38594a = imageView;
        this.f38595b = textView;
        this.f38596c = timeAxisLayout;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable TimeAxisLayout.b bVar);

    public abstract void f(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
