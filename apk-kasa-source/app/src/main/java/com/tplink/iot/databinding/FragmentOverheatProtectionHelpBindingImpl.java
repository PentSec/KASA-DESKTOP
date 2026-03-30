package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentOverheatProtectionHelpBindingImpl extends FragmentOverheatProtectionHelpBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33656p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33657q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33658k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33659o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33657q = sparseIntArray;
        sparseIntArray.put(R.id.iv_close, 1);
        sparseIntArray.put(R.id.tv_overheat_tip_content, 2);
        sparseIntArray.put(R.id.tv_cool_down_tip_content, 3);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip1, 4);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip2, 5);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip3, 6);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip4, 7);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip5, 8);
    }

    public FragmentOverheatProtectionHelpBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33656p, f33657q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33659o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33659o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33659o = 1L;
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

    private FragmentOverheatProtectionHelpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (PointTextView) objArr[4], (PointTextView) objArr[5], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[3], (PointTextView) objArr[2]);
        this.f33659o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33658k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
