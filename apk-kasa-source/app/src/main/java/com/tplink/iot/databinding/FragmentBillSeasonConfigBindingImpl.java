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
public class FragmentBillSeasonConfigBindingImpl extends FragmentBillSeasonConfigBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Z = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31335p0;

    @NonNull
    private final NestedScrollView X;
    private long Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31335p0 = sparseIntArray;
        sparseIntArray.put(R.id.rl_date_start, 1);
        sparseIntArray.put(R.id.tv_start_time, 2);
        sparseIntArray.put(R.id.start_date_picker, 3);
        sparseIntArray.put(R.id.divider_from, 4);
        sparseIntArray.put(R.id.rl_date_end, 5);
        sparseIntArray.put(R.id.tv_end_time, 6);
        sparseIntArray.put(R.id.end_date_picker, 7);
        sparseIntArray.put(R.id.rl_period, 8);
        sparseIntArray.put(R.id.tv_set_period_title, 9);
        sparseIntArray.put(R.id.tv_set_period_tip, 10);
        sparseIntArray.put(R.id.ll_period_circle, 11);
        sparseIntArray.put(R.id.weekday_circle_view, 12);
        sparseIntArray.put(R.id.weekend_circle_view, 13);
        sparseIntArray.put(R.id.cl_through, 14);
        sparseIntArray.put(R.id.srv_off_peak, 15);
        sparseIntArray.put(R.id.tv_through, 16);
        sparseIntArray.put(R.id.et_off_peak, 17);
        sparseIntArray.put(R.id.tv_bill_unit_1, 18);
        sparseIntArray.put(R.id.cl_flat, 19);
        sparseIntArray.put(R.id.srv_mid_peak, 20);
        sparseIntArray.put(R.id.tv_flat, 21);
        sparseIntArray.put(R.id.et_mid_peak, 22);
        sparseIntArray.put(R.id.tv_bill_unit_2, 23);
        sparseIntArray.put(R.id.cl_peak, 24);
        sparseIntArray.put(R.id.srv_on_peak, 25);
        sparseIntArray.put(R.id.tv_peak, 26);
        sparseIntArray.put(R.id.et_on_peak, 27);
        sparseIntArray.put(R.id.tv_bill_unit_3, 28);
    }

    public FragmentBillSeasonConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 29, Z, f31335p0));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y = 1L;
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

    private FragmentBillSeasonConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[14], (View) objArr[4], (YearDatePicker) objArr[7], (AppCompatEditText) objArr[22], (AppCompatEditText) objArr[17], (AppCompatEditText) objArr[27], (LinearLayout) objArr[11], (RelativeLayout) objArr[5], (RelativeLayout) objArr[1], (RelativeLayout) objArr[8], (SolidRoundView) objArr[20], (SolidRoundView) objArr[15], (SolidRoundView) objArr[25], (YearDatePicker) objArr[3], (TextView) objArr[18], (TextView) objArr[23], (TextView) objArr[28], (TextView) objArr[6], (TextView) objArr[21], (TextView) objArr[26], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[2], (TextView) objArr[16], (ElectricityPricesCircleView) objArr[12], (ElectricityPricesCircleView) objArr[13]);
        this.Y = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.X = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
