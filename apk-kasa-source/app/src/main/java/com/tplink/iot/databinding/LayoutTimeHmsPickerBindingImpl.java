package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutTimeHmsPickerBindingImpl extends LayoutTimeHmsPickerBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38287y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38288z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38289w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f38290x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38288z = sparseIntArray;
        sparseIntArray.put(R.id.hour_picker, 1);
        sparseIntArray.put(R.id.unit_hrs_rtl, 2);
        sparseIntArray.put(R.id.unit_hrs, 3);
        sparseIntArray.put(R.id.min_picker, 4);
        sparseIntArray.put(R.id.unit_min_rtl, 5);
        sparseIntArray.put(R.id.unit_min, 6);
        sparseIntArray.put(R.id.sec_picker, 7);
        sparseIntArray.put(R.id.unit_sec_rtl, 8);
        sparseIntArray.put(R.id.unit_sec, 9);
        sparseIntArray.put(R.id.tv_space_divider1, 10);
        sparseIntArray.put(R.id.tv_space_divider1_rtl, 11);
        sparseIntArray.put(R.id.tv_space_divider2, 12);
        sparseIntArray.put(R.id.tv_space_divider2_rtl, 13);
        sparseIntArray.put(R.id.view_divider1, 14);
        sparseIntArray.put(R.id.view_divider2, 15);
    }

    public LayoutTimeHmsPickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f38287y, f38288z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38290x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38290x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38290x = 1L;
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

    private LayoutTimeHmsPickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NumberPickerView) objArr[1], (NumberPickerView) objArr[4], (NumberPickerView) objArr[7], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[8], (View) objArr[14], (View) objArr[15]);
        this.f38290x = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38289w = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
