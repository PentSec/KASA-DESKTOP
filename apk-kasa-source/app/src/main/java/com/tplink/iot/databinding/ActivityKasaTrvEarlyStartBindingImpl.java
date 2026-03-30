package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvEarlyStartBindingImpl extends ActivityKasaTrvEarlyStartBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27654i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27655k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f27657g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27655k = sparseIntArray;
        sparseIntArray.put(R.id.pag_early_start, 1);
        sparseIntArray.put(R.id.rl_switch, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.switch_button, 4);
        sparseIntArray.put(R.id.tv_hint, 5);
    }

    public ActivityKasaTrvEarlyStartBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27654i, f27655k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27657g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27657g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27657g = 1L;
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

    private ActivityKasaTrvEarlyStartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PAGView) objArr[1], (RelativeLayout) objArr[2], (TPSwitchCompat) objArr[4], (TextViewPlus) objArr[5], (TextViewPlus) objArr[3]);
        this.f27657g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27656f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
