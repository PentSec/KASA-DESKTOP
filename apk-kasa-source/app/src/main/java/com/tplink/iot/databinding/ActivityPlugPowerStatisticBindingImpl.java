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
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChart;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPlugPowerStatisticBindingImpl extends ActivityPlugPowerStatisticBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28754k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28755o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28756g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f28757i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28755o = sparseIntArray;
        sparseIntArray.put(R.id.pem_tab_layout, 1);
        sparseIntArray.put(R.id.pem_chart_container, 2);
        sparseIntArray.put(R.id.pem_marker_view, 3);
        sparseIntArray.put(R.id.tv_power, 4);
        sparseIntArray.put(R.id.tv_time, 5);
        sparseIntArray.put(R.id.pem_line_chart, 6);
    }

    public ActivityPlugPowerStatisticBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f28754k, f28755o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28757i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28757i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28757i = 1L;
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

    private ActivityPlugPowerStatisticBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[2], (PowerLineChart) objArr[6], (CardView) objArr[3], (TabLayout) objArr[1], (TextView) objArr[4], (TextView) objArr[5]);
        this.f28757i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28756g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
