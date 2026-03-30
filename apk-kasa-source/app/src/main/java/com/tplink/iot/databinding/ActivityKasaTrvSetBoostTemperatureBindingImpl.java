package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSetBoostTemperatureBindingImpl extends ActivityKasaTrvSetBoostTemperatureBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27776r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27777s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f27779q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27777s = sparseIntArray;
        sparseIntArray.put(R.id.tv_guide_content, 2);
        sparseIntArray.put(R.id.tv_how_to_start, 3);
        sparseIntArray.put(R.id.rg_sensor, 4);
        sparseIntArray.put(R.id.sensor_10_min, 5);
        sparseIntArray.put(R.id.sensor_20_min, 6);
        sparseIntArray.put(R.id.sensor_30_min, 7);
        sparseIntArray.put(R.id.sensor_45_min, 8);
        sparseIntArray.put(R.id.sensor_60_min, 9);
        sparseIntArray.put(R.id.sensor_120_min, 10);
    }

    public ActivityKasaTrvSetBoostTemperatureBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f27776r, f27777s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27779q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27779q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27779q = 1L;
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

    private ActivityKasaTrvSetBoostTemperatureBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioGroup) objArr[4], (TPRadioButton) objArr[5], (TPRadioButton) objArr[10], (TPRadioButton) objArr[6], (TPRadioButton) objArr[7], (TPRadioButton) objArr[8], (TPRadioButton) objArr[9], (TitleBarView) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f27779q = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27778p = linearLayout;
        linearLayout.setTag(null);
        this.f27773i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
