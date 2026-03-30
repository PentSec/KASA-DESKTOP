package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityThsReportModeKasaStyleBindingImpl extends ActivityThsReportModeKasaStyleBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30261k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30262o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30263g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30264i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30262o = sparseIntArray;
        sparseIntArray.put(R.id.rl_high_sensitivity, 1);
        sparseIntArray.put(R.id.tv_high_sensitivity, 2);
        sparseIntArray.put(R.id.iv_high_sensitivity_check, 3);
        sparseIntArray.put(R.id.rl_long_endurance, 4);
        sparseIntArray.put(R.id.tv_long_endurance, 5);
        sparseIntArray.put(R.id.iv_long_endurance_check, 6);
    }

    public ActivityThsReportModeKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f30261k, f30262o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30264i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30264i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30264i = 1L;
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

    private ActivityThsReportModeKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[6], (RelativeLayout) objArr[1], (RelativeLayout) objArr[4], (TextView) objArr[2], (TextView) objArr[5]);
        this.f30264i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30263g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
