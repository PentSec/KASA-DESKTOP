package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLedBrightnessTypeBindingImpl extends ActivityLedBrightnessTypeBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27979f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27980g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f27982e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27980g = sparseIntArray;
        sparseIntArray.put(R.id.rg_bri_type, 1);
        sparseIntArray.put(R.id.rb_constant_brightness, 2);
        sparseIntArray.put(R.id.rb_scheduled_brightness, 3);
    }

    public ActivityLedBrightnessTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f27979f, f27980g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27982e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27982e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27982e = 1L;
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

    private ActivityLedBrightnessTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRadioButton) objArr[2], (TPRadioButton) objArr[3], (RadioGroup) objArr[1]);
        this.f27982e = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27981d = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
