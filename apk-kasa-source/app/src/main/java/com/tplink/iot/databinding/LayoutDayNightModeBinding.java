package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.MultiLiveVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutDayNightModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f37033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f37034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected VideoPlayViewModel f37036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f37037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MultiLiveVideoViewModel f37038g;

    protected LayoutDayNightModeBinding(Object obj, View view, int i11, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f37032a = linearLayout;
        this.f37033b = textView;
        this.f37034c = textView2;
        this.f37035d = textView3;
    }

    public abstract void d(@Nullable f fVar);

    public abstract void e(@Nullable VideoPlayViewModel videoPlayViewModel);

    public abstract void f(@Nullable MultiLiveVideoViewModel multiLiveVideoViewModel);
}
