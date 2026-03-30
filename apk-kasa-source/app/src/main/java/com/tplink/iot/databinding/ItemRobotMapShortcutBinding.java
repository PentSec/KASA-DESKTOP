package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.e;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotMapShortcutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f36613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected e f36614b;

    protected ItemRobotMapShortcutBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout) {
        super(obj, view, i11);
        this.f36613a = constraintLayout;
    }

    public abstract void d(@Nullable e eVar);
}
