package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSetProgressCalibrationBindingImpl extends ActivityKasaTrvSetProgressCalibrationBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27823q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27824r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27826p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27824r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.ll_tip1, 2);
        sparseIntArray.put(R.id.iv_tip1, 3);
        sparseIntArray.put(R.id.tv_tip1, 4);
        sparseIntArray.put(R.id.ll_tip2, 5);
        sparseIntArray.put(R.id.iv_tip2, 6);
        sparseIntArray.put(R.id.tv_tip2, 7);
        sparseIntArray.put(R.id.toast_tip_bar, 8);
        sparseIntArray.put(R.id.btn_bottom, 9);
    }

    public ActivityKasaTrvSetProgressCalibrationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f27823q, f27824r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27826p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27826p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27826p = 1L;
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

    private ActivityKasaTrvSetProgressCalibrationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton) objArr[9], (ImageView) objArr[3], (ImageView) objArr[6], (LinearLayout) objArr[2], (LinearLayout) objArr[5], (ToastTipBarView) objArr[8], (View) objArr[1], (TextViewPlus) objArr[4], (TextViewPlus) objArr[7]);
        this.f27826p = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27825o = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
