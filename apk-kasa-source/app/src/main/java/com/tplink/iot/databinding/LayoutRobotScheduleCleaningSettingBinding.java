package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotScheduleMapConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotScheduleCleaningSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RobotScheduleMapConfigView f37976g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f37977i;

    protected LayoutRobotScheduleCleaningSettingBinding(Object obj, View view, int i11, LinearLayout linearLayout, ConstraintLayout constraintLayout, RecyclerView recyclerView, RecyclerView recyclerView2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, RobotScheduleMapConfigView robotScheduleMapConfigView, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f37970a = linearLayout;
        this.f37971b = constraintLayout;
        this.f37972c = recyclerView;
        this.f37973d = recyclerView2;
        this.f37974e = appCompatTextView;
        this.f37975f = appCompatTextView2;
        this.f37976g = robotScheduleMapConfigView;
        this.f37977i = robotMapCleanConfigView;
    }
}
