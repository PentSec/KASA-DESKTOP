package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import r00.b;
import r00.c;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPlayBackFullscreenCalendarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f37649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollCalendar f37653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final WeekdayView f37654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f37655g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected b f37656i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f37657k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected c f37658o;

    protected LayoutPlayBackFullscreenCalendarBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, ScrollCalendar scrollCalendar, WeekdayView weekdayView) {
        super(obj, view, i11);
        this.f37649a = textView;
        this.f37650b = imageView;
        this.f37651c = imageView2;
        this.f37652d = textView2;
        this.f37653e = scrollCalendar;
        this.f37654f = weekdayView;
    }

    public abstract void d(@Nullable b bVar);

    public abstract void e(@Nullable c cVar);

    public abstract void f(@Nullable f fVar);

    public abstract void h(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
