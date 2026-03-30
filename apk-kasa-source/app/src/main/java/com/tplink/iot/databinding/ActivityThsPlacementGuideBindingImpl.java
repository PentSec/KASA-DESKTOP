package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.viewgroup.OptionNumberView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityThsPlacementGuideBindingImpl extends ActivityThsPlacementGuideBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;

    @NonNull
    private final LinearLayout L;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.img_close, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.ll_before_your_start, 3);
        sparseIntArray.put(R.id.tv_before_start, 4);
        sparseIntArray.put(R.id.tv_before_start_option_1, 5);
        sparseIntArray.put(R.id.tv_before_start_option_1_note, 6);
        sparseIntArray.put(R.id.iv_before_start_option_1, 7);
        sparseIntArray.put(R.id.tv_before_start_option_2, 8);
        sparseIntArray.put(R.id.tv_before_start_option_2_note, 9);
        sparseIntArray.put(R.id.iv_before_start_option_2, 10);
        sparseIntArray.put(R.id.number_1, 11);
        sparseIntArray.put(R.id.tv_option_1_note, 12);
        sparseIntArray.put(R.id.iv_option_1, 13);
        sparseIntArray.put(R.id.number_2, 14);
        sparseIntArray.put(R.id.tv_option_2_a, 15);
        sparseIntArray.put(R.id.iv_option_2_a, 16);
        sparseIntArray.put(R.id.tv_option_2_b, 17);
        sparseIntArray.put(R.id.iv_option_2_b, 18);
        sparseIntArray.put(R.id.number_3, 19);
        sparseIntArray.put(R.id.tv_option_3_a, 20);
        sparseIntArray.put(R.id.iv_option_3_a, 21);
        sparseIntArray.put(R.id.tv_option_3_b, 22);
        sparseIntArray.put(R.id.iv_option_3_b, 23);
    }

    public ActivityThsPlacementGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, P, Q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.M = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 1L;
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

    private ActivityThsPlacementGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[7], (ImageView) objArr[10], (ImageView) objArr[13], (ImageView) objArr[16], (ImageView) objArr[18], (ImageView) objArr[21], (ImageView) objArr[23], (LinearLayout) objArr[3], (OptionNumberView) objArr[11], (OptionNumberView) objArr[14], (OptionNumberView) objArr[19], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[20], (TextView) objArr[22], (TextView) objArr[2]);
        this.M = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.L = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
