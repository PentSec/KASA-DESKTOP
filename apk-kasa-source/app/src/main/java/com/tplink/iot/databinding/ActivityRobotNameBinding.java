package com.tplink.iot.databinding;

import android.text.TextWatcher;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotNameBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatEditText f29301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ToolBar f29303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected TextWatcher f29304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f29305e;

    protected ActivityRobotNameBinding(Object obj, View view, int i11, AppCompatEditText appCompatEditText, FrameLayout frameLayout, ToolBar toolBar) {
        super(obj, view, i11);
        this.f29301a = appCompatEditText;
        this.f29302b = frameLayout;
        this.f29303c = toolBar;
    }

    public abstract void d(@Nullable ObservableField<String> observableField);

    public abstract void e(@Nullable TextWatcher textWatcher);
}
