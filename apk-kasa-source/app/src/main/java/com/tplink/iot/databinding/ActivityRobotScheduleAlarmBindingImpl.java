package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotScheduleAlarmBindingImpl extends ActivityRobotScheduleAlarmBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29390p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29391q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29392k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f29393o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29391q = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 1);
        sparseIntArray.put(R.id.layout_none, 2);
        sparseIntArray.put(R.id.tv_item_none, 3);
        sparseIntArray.put(R.id.iv_none_check, 4);
        sparseIntArray.put(R.id.rv_alarm_item, 5);
        sparseIntArray.put(R.id.layout_time_select, 6);
        sparseIntArray.put(R.id.view_pick_number, 7);
        sparseIntArray.put(R.id.tv_minutes_before, 8);
    }

    public ActivityRobotScheduleAlarmBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f29390p, f29391q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29393o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29393o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29393o = 1L;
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

    private ActivityRobotScheduleAlarmBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[4], (LinearLayout) objArr[2], (ConstraintLayout) objArr[6], (ToolBar) objArr[1], (RecyclerView) objArr[5], (TextView) objArr[3], (AppCompatTextView) objArr[8], (NumberPickerView) objArr[7]);
        this.f29393o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29392k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
