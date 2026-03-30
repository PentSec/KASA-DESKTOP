package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotScheduleMapConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotScheduleCleaningSettingBindingImpl extends LayoutRobotScheduleCleaningSettingBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37978p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37979q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37980k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f37981o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37979q = sparseIntArray;
        sparseIntArray.put(R.id.layout_cleaning_mode, 1);
        sparseIntArray.put(R.id.rv_cleaning_mode, 2);
        sparseIntArray.put(R.id.view_map_config, 3);
        sparseIntArray.put(R.id.layout_custom_task, 4);
        sparseIntArray.put(R.id.tv_pre_task, 5);
        sparseIntArray.put(R.id.tv_edit, 6);
        sparseIntArray.put(R.id.rv_pre_task, 7);
        sparseIntArray.put(R.id.view_robot_map_clean_setting, 8);
    }

    public LayoutRobotScheduleCleaningSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f37978p, f37979q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37981o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37981o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37981o = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private LayoutRobotScheduleCleaningSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[1], (ConstraintLayout) objArr[4], (RecyclerView) objArr[2], (RecyclerView) objArr[7], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[5], (RobotScheduleMapConfigView) objArr[3], (RobotMapCleanConfigView) objArr[8]);
        this.f37981o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37980k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
