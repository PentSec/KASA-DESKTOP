package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotScheduleCleanSettingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RobotScheduleCleanSettingView f34140b;

    protected FragmentRobotControlBinding(Object obj, View view, int i11, RecyclerView recyclerView, RobotScheduleCleanSettingView robotScheduleCleanSettingView) {
        super(obj, view, i11);
        this.f34139a = recyclerView;
        this.f34140b = robotScheduleCleanSettingView;
    }
}
