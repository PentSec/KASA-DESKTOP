package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewEnergyMonitoringV2KasaStyleBindingImpl extends ViewEnergyMonitoringV2KasaStyleBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38669q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38670r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38671o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f38672p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38670r = sparseIntArray;
        sparseIntArray.put(R.id.tv_today, 1);
        sparseIntArray.put(R.id.tv_today_energy, 2);
        sparseIntArray.put(R.id.tv_today_runtime, 3);
        sparseIntArray.put(R.id.tv_30day, 4);
        sparseIntArray.put(R.id.tv_month_energy, 5);
        sparseIntArray.put(R.id.tv_month_runtime, 6);
        sparseIntArray.put(R.id.tv_power_or_charge_title, 7);
        sparseIntArray.put(R.id.tv_power_or_charge, 8);
        sparseIntArray.put(R.id.iv_edit, 9);
    }

    public ViewEnergyMonitoringV2KasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f38669q, f38670r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38672p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38672p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38672p = 1L;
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

    private ViewEnergyMonitoringV2KasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[9], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f38672p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38671o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
