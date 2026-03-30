package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutGeofencingLearnMoreDialogBindingImpl extends LayoutGeofencingLearnMoreDialogBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37210z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.close, 1);
        sparseIntArray.put(R.id.right_iv, 2);
        sparseIntArray.put(R.id.number_0, 3);
        sparseIntArray.put(R.id.text_0, 4);
        sparseIntArray.put(R.id.iv_0, 5);
        sparseIntArray.put(R.id.number_1, 6);
        sparseIntArray.put(R.id.text_1, 7);
        sparseIntArray.put(R.id.iv_1, 8);
        sparseIntArray.put(R.id.number_2, 9);
        sparseIntArray.put(R.id.text_2, 10);
        sparseIntArray.put(R.id.iv_2, 11);
        sparseIntArray.put(R.id.number_3, 12);
        sparseIntArray.put(R.id.text_3, 13);
        sparseIntArray.put(R.id.text_3_1, 14);
        sparseIntArray.put(R.id.text_3_2, 15);
        sparseIntArray.put(R.id.text_3_3, 16);
        sparseIntArray.put(R.id.iv_3, 17);
        sparseIntArray.put(R.id.tv_feedback, 18);
    }

    public LayoutGeofencingLearnMoreDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, B, H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 1L;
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

    private LayoutGeofencingLearnMoreDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[5], (ImageView) objArr[8], (ImageView) objArr[11], (ImageView) objArr[17], (ImageView) objArr[3], (ImageView) objArr[6], (ImageView) objArr[9], (ImageView) objArr[12], (ImageView) objArr[2], (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[10], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[18]);
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37210z = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
