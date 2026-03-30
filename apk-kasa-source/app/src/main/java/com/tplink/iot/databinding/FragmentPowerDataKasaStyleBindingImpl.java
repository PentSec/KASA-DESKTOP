package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPowerDataKasaStyleBindingImpl extends FragmentPowerDataKasaStyleBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33798i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33799k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f33801g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33799k = sparseIntArray;
        sparseIntArray.put(R.id.pem_marker_view, 1);
        sparseIntArray.put(R.id.tv_power, 2);
        sparseIntArray.put(R.id.tv_time, 3);
        sparseIntArray.put(R.id.pem_line_chart, 4);
        sparseIntArray.put(R.id.tv_no_data, 5);
    }

    public FragmentPowerDataKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f33798i, f33799k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33801g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33801g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33801g = 1L;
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

    private FragmentPowerDataKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PowerLineChartV2) objArr[4], (CardView) objArr[1], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[3]);
        this.f33801g = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f33800f = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
