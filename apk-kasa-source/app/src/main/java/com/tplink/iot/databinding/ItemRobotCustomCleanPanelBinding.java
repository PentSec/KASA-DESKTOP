package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import cu.RobotCustomCleanItem;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotCustomCleanPanelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f36540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected RobotCustomCleanItem f36542c;

    protected ItemRobotCustomCleanPanelBinding(Object obj, View view, int i11, CardView cardView, TextView textView) {
        super(obj, view, i11);
        this.f36540a = cardView;
        this.f36541b = textView;
    }

    public abstract void d(@Nullable RobotCustomCleanItem robotCustomCleanItem);
}
