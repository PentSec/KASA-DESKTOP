package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import r00.b;
import r00.c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlayBackDateSelectorBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ScrollCalendar f38577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final WeekdayView f38578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected b f38579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected PlayBackControlViewModel f38580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected c f38581e;

    protected PlayBackDateSelectorBinding(Object obj, View view, int i11, ScrollCalendar scrollCalendar, WeekdayView weekdayView) {
        super(obj, view, i11);
        this.f38577a = scrollCalendar;
        this.f38578b = weekdayView;
    }

    public abstract void d(@Nullable b bVar);

    public abstract void e(@Nullable c cVar);

    public abstract void f(@Nullable PlayBackControlViewModel playBackControlViewModel);
}
