package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.LocateSettingViewModel;
import com.tplink.iot.widget.ErrorBar;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySetLocationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f29746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Toolbar f29747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ErrorBar f29748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f29750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f29752g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected LocateSettingViewModel f29753i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29754k;

    protected ActivitySetLocationBinding(Object obj, View view, int i11, ImageView imageView, Toolbar toolbar, ErrorBar errorBar, RecyclerView recyclerView, TextView textView, TextView textView2, TPRefreshableButton2 tPRefreshableButton2) {
        super(obj, view, i11);
        this.f29746a = imageView;
        this.f29747b = toolbar;
        this.f29748c = errorBar;
        this.f29749d = recyclerView;
        this.f29750e = textView;
        this.f29751f = textView2;
        this.f29752g = tPRefreshableButton2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
