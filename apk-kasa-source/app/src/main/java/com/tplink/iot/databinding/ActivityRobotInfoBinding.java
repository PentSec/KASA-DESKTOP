package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotInfoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29192g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29193i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29194k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ToolBar f29196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected RobotBaseDeviceInfo f29198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected RobotSettingViewModel f29199s;

    protected ActivityRobotInfoBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, ItemSettingLayoutNew itemSettingLayoutNew2, ItemSettingLayoutNew itemSettingLayoutNew3, ItemSettingLayoutNew itemSettingLayoutNew4, ItemSettingLayoutNew itemSettingLayoutNew5, ItemSettingLayoutNew itemSettingLayoutNew6, ItemSettingLayoutNew itemSettingLayoutNew7, ItemSettingLayoutNew itemSettingLayoutNew8, ItemSettingLayoutNew itemSettingLayoutNew9, ItemSettingLayoutNew itemSettingLayoutNew10, ToolBar toolBar) {
        super(obj, view, i11);
        this.f29186a = itemSettingLayoutNew;
        this.f29187b = itemSettingLayoutNew2;
        this.f29188c = itemSettingLayoutNew3;
        this.f29189d = itemSettingLayoutNew4;
        this.f29190e = itemSettingLayoutNew5;
        this.f29191f = itemSettingLayoutNew6;
        this.f29192g = itemSettingLayoutNew7;
        this.f29193i = itemSettingLayoutNew8;
        this.f29194k = itemSettingLayoutNew9;
        this.f29195o = itemSettingLayoutNew10;
        this.f29196p = toolBar;
    }

    public abstract void d(@Nullable RobotBaseDeviceInfo robotBaseDeviceInfo);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable RobotSettingViewModel robotSettingViewModel);
}
