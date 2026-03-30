package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewItemSettingTitleLayoutNewBindingImpl extends ViewItemSettingTitleLayoutNewBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38721p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38722q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38723k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38724o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38722q = sparseIntArray;
        sparseIntArray.put(R.id.fl_item_title_hint, 1);
        sparseIntArray.put(R.id.item_title_hint, 2);
        sparseIntArray.put(R.id.iv_notification, 3);
        sparseIntArray.put(R.id.item_info, 4);
        sparseIntArray.put(R.id.ll_right, 5);
        sparseIntArray.put(R.id.tv_right_annotation, 6);
        sparseIntArray.put(R.id.right_arrow, 7);
        sparseIntArray.put(R.id.bottom_divider, 8);
    }

    public ViewItemSettingTitleLayoutNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f38721p, f38722q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f38724o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38724o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38724o = 1L;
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

    private ViewItemSettingTitleLayoutNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[8], (FrameLayout) objArr[1], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[2], (AppCompatImageView) objArr[3], (LinearLayout) objArr[5], (AppCompatImageView) objArr[7], (AppCompatTextView) objArr[6]);
        this.f38724o = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38723k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
