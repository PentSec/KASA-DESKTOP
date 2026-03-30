package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotGeneralSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayoutNew f29177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ToolBar f29178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29179g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected Boolean f29180i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected Boolean f29181k;

    protected ActivityRobotGeneralSettingsBinding(Object obj, View view, int i11, ItemSettingLayoutNew itemSettingLayoutNew, ItemSettingLayoutNew itemSettingLayoutNew2, ItemSettingLayoutNew itemSettingLayoutNew3, ItemSettingLayoutNew itemSettingLayoutNew4, ItemSettingLayoutNew itemSettingLayoutNew5, ToolBar toolBar) {
        super(obj, view, i11);
        this.f29173a = itemSettingLayoutNew;
        this.f29174b = itemSettingLayoutNew2;
        this.f29175c = itemSettingLayoutNew3;
        this.f29176d = itemSettingLayoutNew4;
        this.f29177e = itemSettingLayoutNew5;
        this.f29178f = toolBar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable Boolean bool);

    public abstract void f(@Nullable Boolean bool);
}
