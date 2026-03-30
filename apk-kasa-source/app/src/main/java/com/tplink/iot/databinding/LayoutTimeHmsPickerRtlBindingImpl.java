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
public class LayoutTimeHmsPickerRtlBindingImpl extends LayoutTimeHmsPickerRtlBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38301r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38302s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38303p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f38304q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38302s = sparseIntArray;
        sparseIntArray.put(R.id.min_picker, 1);
        sparseIntArray.put(R.id.sec_picker, 2);
        sparseIntArray.put(R.id.hour_picker, 3);
        sparseIntArray.put(R.id.tv_picker_hr, 4);
        sparseIntArray.put(R.id.tv_picker_min, 5);
        sparseIntArray.put(R.id.tv_picker_second, 6);
        sparseIntArray.put(R.id.tv_space_divider1, 7);
        sparseIntArray.put(R.id.tv_space_divider2, 8);
        sparseIntArray.put(R.id.view_divider1, 9);
        sparseIntArray.put(R.id.view_divider2, 10);
    }

    public LayoutTimeHmsPickerRtlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f38301r, f38302s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38304q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38304q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38304q = 1L;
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

    private LayoutTimeHmsPickerRtlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NumberPickerView) objArr[3], (NumberPickerView) objArr[1], (NumberPickerView) objArr[2], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (View) objArr[9], (View) objArr[10]);
        this.f38304q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38303p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
