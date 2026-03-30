package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewFirmwareErrorStatusKasauiBindingImpl extends ViewFirmwareErrorStatusKasauiBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38692i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38693k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38694g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38693k = sparseIntArray;
        sparseIntArray.put(R.id.ll_firmware_error, 1);
        sparseIntArray.put(R.id.tv_error_hint, 2);
        sparseIntArray.put(R.id.iv_refresh, 3);
        sparseIntArray.put(R.id.iv_checking, 4);
        sparseIntArray.put(R.id.tv_restart, 5);
    }

    public ViewFirmwareErrorStatusKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f38692i, f38693k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38694g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38694g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38694g = 1L;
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

    private ViewFirmwareErrorStatusKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0], (ImageView) objArr[4], (ImageView) objArr[3], (LinearLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[5]);
        this.f38694g = -1L;
        this.f38686a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
