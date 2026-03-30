package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentEditMaxPowerBindingImpl extends FragmentEditMaxPowerBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32727o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32728p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32729i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32730k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32728p = sparseIntArray;
        sparseIntArray.put(R.id.tv_toolbar, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.tv_1, 3);
        sparseIntArray.put(R.id.tv_save, 4);
        sparseIntArray.put(R.id.text_input_layout_threshold, 5);
        sparseIntArray.put(R.id.edit_threshold, 6);
        sparseIntArray.put(R.id.btn_save, 7);
    }

    public FragmentEditMaxPowerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32727o, f32728p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32730k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32730k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32730k = 1L;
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

    private FragmentEditMaxPowerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[7], (DrawableEditText) objArr[6], (ImageView) objArr[2], (TextInputLayout) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (FrameLayout) objArr[1]);
        this.f32730k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32729i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
