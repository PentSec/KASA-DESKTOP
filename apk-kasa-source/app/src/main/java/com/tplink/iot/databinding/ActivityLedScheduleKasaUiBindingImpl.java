package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLedScheduleKasaUiBindingImpl extends ActivityLedScheduleKasaUiBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28005x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28006y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28007v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f28008w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28006y = sparseIntArray;
        sparseIntArray.put(R.id.rg_led_rule, 1);
        sparseIntArray.put(R.id.always_rb, 2);
        sparseIntArray.put(R.id.sunset_sunrise_rb, 3);
        sparseIntArray.put(R.id.tv_offset, 4);
        sparseIntArray.put(R.id.custom_rb, 5);
        sparseIntArray.put(R.id.tv_time_period, 6);
        sparseIntArray.put(R.id.rl_item_custom, 7);
        sparseIntArray.put(R.id.ll_start_end, 8);
        sparseIntArray.put(R.id.tv_start_time, 9);
        sparseIntArray.put(R.id.tv_end_time, 10);
        sparseIntArray.put(R.id.ll_offset, 11);
        sparseIntArray.put(R.id.tv_sunset_offset, 12);
        sparseIntArray.put(R.id.tv_sunrise_offset, 13);
        sparseIntArray.put(R.id.ll_next_day, 14);
    }

    public ActivityLedScheduleKasaUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f28005x, f28006y));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28008w = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28008w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28008w = 1L;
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

    private ActivityLedScheduleKasaUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRadioButton) objArr[2], (TPRadioButton) objArr[5], (LinearLayout) objArr[14], (LinearLayout) objArr[11], (LinearLayout) objArr[8], (RadioGroup) objArr[1], (RelativeLayout) objArr[7], (TPRadioButton) objArr[3], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[9], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[6]);
        this.f28008w = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28007v = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
