package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityIotDeviceSetupCodeBindingImpl extends ActivityIotDeviceSetupCodeBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts X = null;

    @Nullable
    private static final SparseIntArray Y;

    @NonNull
    private final LinearLayout Q;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.view_code, 4);
        sparseIntArray.put(R.id.device_icon, 5);
        sparseIntArray.put(R.id.device_name, 6);
        sparseIntArray.put(R.id.device_location, 7);
        sparseIntArray.put(R.id.device_mac, 8);
        sparseIntArray.put(R.id.divider, 9);
        sparseIntArray.put(R.id.fl_matter_or_homekit, 10);
        sparseIntArray.put(R.id.iv_matter, 11);
        sparseIntArray.put(R.id.cl_homekit, 12);
        sparseIntArray.put(R.id.iv_homekit, 13);
        sparseIntArray.put(R.id.tv_homekit_code_1, 14);
        sparseIntArray.put(R.id.tv_homekit_code_2, 15);
        sparseIntArray.put(R.id.tv_homekit_code_3, 16);
        sparseIntArray.put(R.id.tv_homekit_code_4, 17);
        sparseIntArray.put(R.id.tv_homekit_code_5, 18);
        sparseIntArray.put(R.id.tv_homekit_code_6, 19);
        sparseIntArray.put(R.id.tv_homekit_code_7, 20);
        sparseIntArray.put(R.id.tv_homekit_code_8, 21);
        sparseIntArray.put(R.id.qr_code, 22);
        sparseIntArray.put(R.id.ll_loading, 23);
        sparseIntArray.put(R.id.iv_loading, 24);
        sparseIntArray.put(R.id.tv_code, 25);
    }

    public ActivityIotDeviceSetupCodeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, X, Y));
    }

    @Override // com.tplink.iot.databinding.ActivityIotDeviceSetupCodeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.P = onClickListener;
        synchronized (this) {
            this.W |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.W;
            this.W = 0L;
        }
        View.OnClickListener onClickListener = this.P;
        if ((j11 & 3) != 0) {
            this.f27209s.setOnClickListener(onClickListener);
            this.I.setOnClickListener(onClickListener);
            this.L.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.W = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityIotDeviceSetupCodeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[12], (ImageView) objArr[5], (TextViewPlus) objArr[7], (TextViewPlus) objArr[8], (TextViewPlus) objArr[6], (View) objArr[9], (FrameLayout) objArr[10], (ImageView) objArr[13], (ImageView) objArr[24], (ImageView) objArr[11], (LinearLayout) objArr[23], (ImageView) objArr[22], (TextViewPlus) objArr[25], (TextViewPlus) objArr[2], (TextViewPlus) objArr[14], (TextViewPlus) objArr[15], (TextViewPlus) objArr[16], (TextViewPlus) objArr[17], (TextViewPlus) objArr[18], (TextViewPlus) objArr[19], (TextViewPlus) objArr[20], (TextViewPlus) objArr[21], (TextViewPlus) objArr[1], (TextViewPlus) objArr[3], (ConstraintLayout) objArr[4]);
        this.W = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.Q = linearLayout;
        linearLayout.setTag(null);
        this.f27209s.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
