package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.RobotCustomCleanItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotCustomCleanShortcutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f36548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected RobotCustomCleanItem f36549b;

    protected ItemRobotCustomCleanShortcutBinding(Object obj, View view, int i11, CardView cardView) {
        super(obj, view, i11);
        this.f36548a = cardView;
    }

    public abstract void d(@Nullable RobotCustomCleanItem robotCustomCleanItem);
}
