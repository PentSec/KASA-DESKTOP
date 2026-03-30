package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotReportListBindingImpl extends ActivityRobotReportListBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29379y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29380z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f29381x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29380z = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 1);
        sparseIntArray.put(R.id.layout_refresh, 2);
        sparseIntArray.put(R.id.iv_device, 3);
        sparseIntArray.put(R.id.tv_complete_task, 4);
        sparseIntArray.put(R.id.tv_total_area_label, 5);
        sparseIntArray.put(R.id.tv_total_area, 6);
        sparseIntArray.put(R.id.tv_total_area_unit, 7);
        sparseIntArray.put(R.id.tv_total_time_label, 8);
        sparseIntArray.put(R.id.tv_total_time_hour, 9);
        sparseIntArray.put(R.id.tv_total_time_hour_unit, 10);
        sparseIntArray.put(R.id.tv_total_time_minute, 11);
        sparseIntArray.put(R.id.tv_total_time_minute_unit, 12);
        sparseIntArray.put(R.id.rv_cleaning_reports, 13);
        sparseIntArray.put(R.id.layout_empty, 14);
        sparseIntArray.put(R.id.live_loading_view, 15);
    }

    public ActivityRobotReportListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f29379y, f29380z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29381x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29381x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29381x = 1L;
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

    private ActivityRobotReportListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[3], (LinearLayout) objArr[14], (PullToRefreshContainer) objArr[2], (ConstraintLayout) objArr[0], (ToolBar) objArr[1], (CameraLoadingView) objArr[15], (RecyclerView) objArr[13], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[9], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[12]);
        this.f29381x = -1L;
        this.f29366d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
