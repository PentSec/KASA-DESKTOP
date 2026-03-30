package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSummarySettingsBottomBindingImpl extends FragmentSummarySettingsBottomBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts W = null;

    @Nullable
    private static final SparseIntArray X;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.tv_summary_setting_title, 3);
        sparseIntArray.put(R.id.tv_auto_create, 4);
        sparseIntArray.put(R.id.switch_auto_create, 5);
        sparseIntArray.put(R.id.divide_line1, 6);
        sparseIntArray.put(R.id.tv_auto_create_tips, 7);
        sparseIntArray.put(R.id.divide_line2, 8);
        sparseIntArray.put(R.id.tv_notify, 9);
        sparseIntArray.put(R.id.switch_notify, 10);
        sparseIntArray.put(R.id.divide_line3, 11);
        sparseIntArray.put(R.id.tv_notify_tips, 12);
        sparseIntArray.put(R.id.tv_video_combination_title, 13);
        sparseIntArray.put(R.id.tv_video_combination_recommended, 14);
        sparseIntArray.put(R.id.iv_video_combination_recommended, 15);
        sparseIntArray.put(R.id.btn_video_combination_recommended, 16);
        sparseIntArray.put(R.id.divide_line6, 17);
        sparseIntArray.put(R.id.tv_video_combination_all, 18);
        sparseIntArray.put(R.id.iv_video_combination_all, 19);
        sparseIntArray.put(R.id.btn_video_combination_all, 20);
        sparseIntArray.put(R.id.divide_line7, 21);
        sparseIntArray.put(R.id.tv_video_create_tips, 22);
        sparseIntArray.put(R.id.guideline_start, 23);
        sparseIntArray.put(R.id.guideline_end, 24);
    }

    public FragmentSummarySettingsBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, W, X));
    }

    @Override // com.tplink.iot.databinding.FragmentSummarySettingsBottomBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.P = onClickListener;
        synchronized (this) {
            this.Q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.Q;
            this.Q = 0L;
        }
        View.OnClickListener onClickListener = this.P;
        if ((j11 & 3) != 0) {
            this.f35577a.setOnClickListener(onClickListener);
            this.f35578b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private FragmentSummarySettingsBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (ImageView) objArr[1], (View) objArr[20], (View) objArr[16], (View) objArr[6], (View) objArr[8], (View) objArr[11], (View) objArr[17], (View) objArr[21], (Guideline) objArr[24], (Guideline) objArr[23], (ImageView) objArr[19], (ImageView) objArr[15], (ConstraintLayout) objArr[0], (SwitchCompat) objArr[5], (SwitchCompat) objArr[10], (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[3], (TextView) objArr[18], (TextView) objArr[14], (TextView) objArr[13], (TextView) objArr[22]);
        this.Q = -1L;
        this.f35577a.setTag(null);
        this.f35578b.setTag(null);
        this.f35590s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
