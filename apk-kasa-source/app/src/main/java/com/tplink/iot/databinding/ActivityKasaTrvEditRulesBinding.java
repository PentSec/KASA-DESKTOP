package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.trv.CircleScheduleEditView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvEditRulesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircleScheduleEditView f27659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ViewKasaTrvCurrentSelectRuleCardBinding f27660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding f27664g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected TRVSmartControlScheduleViewModel f27665i;

    protected ActivityKasaTrvEditRulesBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, CircleScheduleEditView circleScheduleEditView, ViewKasaTrvCurrentSelectRuleCardBinding viewKasaTrvCurrentSelectRuleCardBinding, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4, LayoutToolbarTrvLeftArrowCenterTitleRightSaveBinding layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding) {
        super(obj, view, i11);
        this.f27658a = textViewPlus;
        this.f27659b = circleScheduleEditView;
        this.f27660c = viewKasaTrvCurrentSelectRuleCardBinding;
        this.f27661d = textViewPlus2;
        this.f27662e = textViewPlus3;
        this.f27663f = textViewPlus4;
        this.f27664g = layoutToolbarTrvLeftArrowCenterTitleRightSaveBinding;
    }
}
