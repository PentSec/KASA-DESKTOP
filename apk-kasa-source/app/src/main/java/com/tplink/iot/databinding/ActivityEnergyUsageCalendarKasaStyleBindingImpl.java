package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.SolidRoundView;
import com.tplink.iot.widget.plug.EnergyCalendarViewV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityEnergyUsageCalendarKasaStyleBindingImpl extends ActivityEnergyUsageCalendarKasaStyleBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26735z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26736x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f26737y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.ll_energy_calendar, 1);
        sparseIntArray.put(R.id.tv_blue, 2);
        sparseIntArray.put(R.id.tv_orange, 3);
        sparseIntArray.put(R.id.tv_red, 4);
        sparseIntArray.put(R.id.round_view_grey, 5);
        sparseIntArray.put(R.id.tv_grey, 6);
        sparseIntArray.put(R.id.ar_ll_energy_calendar, 7);
        sparseIntArray.put(R.id.ar_tv_blue, 8);
        sparseIntArray.put(R.id.ar_tv_orange, 9);
        sparseIntArray.put(R.id.ar_tv_red, 10);
        sparseIntArray.put(R.id.ar_tv_grey, 11);
        sparseIntArray.put(R.id.ll_grey, 12);
        sparseIntArray.put(R.id.calendar_1, 13);
        sparseIntArray.put(R.id.calendar_2, 14);
        sparseIntArray.put(R.id.calendar_3, 15);
        sparseIntArray.put(R.id.f64072tv, 16);
    }

    public ActivityEnergyUsageCalendarKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, f26735z, A));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26737y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26737y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26737y = 1L;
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

    private ActivityEnergyUsageCalendarKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[7], (TextView) objArr[8], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[10], (EnergyCalendarViewV2) objArr[13], (EnergyCalendarViewV2) objArr[14], (EnergyCalendarViewV2) objArr[15], (LinearLayout) objArr[1], (LinearLayout) objArr[12], (SolidRoundView) objArr[5], (TextView) objArr[16], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[4]);
        this.f26737y = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26736x = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
