package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.view.iotplug.energymonitor.chart.ElectricityBarChart;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPlugElectricityStatisticBindingImpl extends ActivityPlugElectricityStatisticBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28744k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28745o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28746g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f28747i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28745o = sparseIntArray;
        sparseIntArray.put(R.id.pem_tab_layout, 1);
        sparseIntArray.put(R.id.pem_chart_container, 2);
        sparseIntArray.put(R.id.pem_marker_view, 3);
        sparseIntArray.put(R.id.tv_power, 4);
        sparseIntArray.put(R.id.tv_time, 5);
        sparseIntArray.put(R.id.pem_bar_chart, 6);
    }

    public ActivityPlugElectricityStatisticBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f28744k, f28745o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28747i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28747i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28747i = 1L;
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

    private ActivityPlugElectricityStatisticBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ElectricityBarChart) objArr[6], (LinearLayout) objArr[2], (CardView) objArr[3], (TabLayout) objArr[1], (TextView) objArr[4], (TextView) objArr[5]);
        this.f28747i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28746g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
