package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.SolidRoundView;
import com.tplink.iot.widget.plug.ElectricityPricesCircleView;
import com.tplink.iot.widget.plug.YearDatePicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBillSeasonConfigKasaStyleBindingImpl extends FragmentBillSeasonConfigKasaStyleBinding {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31356p1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31357v1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31358b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f31359i1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31357v1 = sparseIntArray;
        sparseIntArray.put(R.id.rl_date_start_end, 1);
        sparseIntArray.put(R.id.tv_date_picker_title, 2);
        sparseIntArray.put(R.id.rl_date_start, 3);
        sparseIntArray.put(R.id.tv_start_time, 4);
        sparseIntArray.put(R.id.start_date_picker, 5);
        sparseIntArray.put(R.id.divider_from, 6);
        sparseIntArray.put(R.id.rl_date_end, 7);
        sparseIntArray.put(R.id.tv_end_time, 8);
        sparseIntArray.put(R.id.end_date_picker, 9);
        sparseIntArray.put(R.id.rl_period, 10);
        sparseIntArray.put(R.id.tv_set_period_title, 11);
        sparseIntArray.put(R.id.tv_set_period_tip, 12);
        sparseIntArray.put(R.id.ll_period_circle, 13);
        sparseIntArray.put(R.id.weekday_circle_view, 14);
        sparseIntArray.put(R.id.weekend_circle_view, 15);
        sparseIntArray.put(R.id.rl_set_price, 16);
        sparseIntArray.put(R.id.tv_set_price_title, 17);
        sparseIntArray.put(R.id.cl_through, 18);
        sparseIntArray.put(R.id.srv_off_peak, 19);
        sparseIntArray.put(R.id.tv_through, 20);
        sparseIntArray.put(R.id.et_off_peak, 21);
        sparseIntArray.put(R.id.tv_bill_unit_1, 22);
        sparseIntArray.put(R.id.cl_flat, 23);
        sparseIntArray.put(R.id.srv_mid_peak, 24);
        sparseIntArray.put(R.id.tv_flat, 25);
        sparseIntArray.put(R.id.et_mid_peak, 26);
        sparseIntArray.put(R.id.tv_bill_unit_2, 27);
        sparseIntArray.put(R.id.cl_peak, 28);
        sparseIntArray.put(R.id.srv_on_peak, 29);
        sparseIntArray.put(R.id.tv_peak, 30);
        sparseIntArray.put(R.id.et_on_peak, 31);
        sparseIntArray.put(R.id.tv_bill_unit_3, 32);
    }

    public FragmentBillSeasonConfigKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 33, f31356p1, f31357v1));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31359i1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31359i1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31359i1 = 1L;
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

    private FragmentBillSeasonConfigKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[23], (ConstraintLayout) objArr[28], (ConstraintLayout) objArr[18], (View) objArr[6], (YearDatePicker) objArr[9], (AppCompatEditText) objArr[26], (AppCompatEditText) objArr[21], (AppCompatEditText) objArr[31], (LinearLayout) objArr[13], (RelativeLayout) objArr[7], (RelativeLayout) objArr[3], (LinearLayout) objArr[1], (RelativeLayout) objArr[10], (LinearLayout) objArr[16], (SolidRoundView) objArr[24], (SolidRoundView) objArr[19], (SolidRoundView) objArr[29], (YearDatePicker) objArr[5], (TextView) objArr[22], (TextView) objArr[27], (TextView) objArr[32], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[25], (TextView) objArr[30], (TextView) objArr[12], (TextView) objArr[11], (TextView) objArr[17], (TextView) objArr[4], (TextView) objArr[20], (ElectricityPricesCircleView) objArr[14], (ElectricityPricesCircleView) objArr[15]);
        this.f31359i1 = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31358b1 = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
