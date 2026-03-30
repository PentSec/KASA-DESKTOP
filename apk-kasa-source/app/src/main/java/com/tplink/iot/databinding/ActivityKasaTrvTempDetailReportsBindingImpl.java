package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker2;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempReportChart;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvTempDetailReportsBindingImpl extends ActivityKasaTrvTempDetailReportsBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27906z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27907x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f27908y;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(16);
        f27906z = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_toolbar_trv_left_arrow_center_title_right_iv", "layout_temp_report_mark_view"}, new int[]{1, 2}, new int[]{R.layout.layout_toolbar_trv_left_arrow_center_title_right_iv, R.layout.layout_temp_report_mark_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.date_picker_view, 3);
        sparseIntArray.put(R.id.date_picker, 4);
        sparseIntArray.put(R.id.legend_fl, 5);
        sparseIntArray.put(R.id.open_window_detection_ll, 6);
        sparseIntArray.put(R.id.temp_line_chart, 7);
        sparseIntArray.put(R.id.tv_no_data, 8);
        sparseIntArray.put(R.id.cl_bottom, 9);
        sparseIntArray.put(R.id.previous_ll, 10);
        sparseIntArray.put(R.id.previous_iv, 11);
        sparseIntArray.put(R.id.previous_tv, 12);
        sparseIntArray.put(R.id.next_ll, 13);
        sparseIntArray.put(R.id.next_tv, 14);
        sparseIntArray.put(R.id.next_iv, 15);
    }

    public ActivityKasaTrvTempDetailReportsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f27906z, A));
    }

    private boolean d(LayoutTempReportMarkViewBinding layoutTempReportMarkViewBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27908y |= 2;
        }
        return true;
    }

    private boolean e(LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding layoutToolbarTrvLeftArrowCenterTitleRightIvBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27908y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27908y = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27903s);
        ViewDataBinding.executeBindingsOn(this.f27894e);
    }

    public void f(@Nullable TRVTempRecordViewModel tRVTempRecordViewModel) {
        this.f27905w = tRVTempRecordViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27908y != 0) {
                return true;
            }
            return this.f27903s.hasPendingBindings() || this.f27894e.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27908y = 8L;
        }
        this.f27903s.invalidateAll();
        this.f27894e.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return d((LayoutTempReportMarkViewBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27903s.setLifecycleOwner(lifecycleOwner);
        this.f27894e.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        f((TRVTempRecordViewModel) obj);
        return true;
    }

    private ActivityKasaTrvTempDetailReportsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ConstraintLayout) objArr[9], (RecyclerView) objArr[4], (HorizontalDatePicker2) objArr[3], (FlowTagLayout) objArr[5], (LayoutTempReportMarkViewBinding) objArr[2], (ImageView) objArr[15], (LinearLayout) objArr[13], (TextViewPlus) objArr[14], (LinearLayout) objArr[6], (ImageView) objArr[11], (LinearLayout) objArr[10], (TextViewPlus) objArr[12], (TempReportChart) objArr[7], (LayoutToolbarTrvLeftArrowCenterTitleRightIvBinding) objArr[1], (TextViewPlus) objArr[8]);
        this.f27908y = -1L;
        setContainedBinding(this.f27894e);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27907x = constraintLayout;
        constraintLayout.setTag(null);
        setContainedBinding(this.f27903s);
        setRootTag(view);
        invalidateAll();
    }
}
