package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotAboutMapManagementBindingImpl extends FragmentRobotAboutMapManagementBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts X = null;

    @Nullable
    private static final SparseIntArray Y;

    @NonNull
    private final ConstraintLayout Q;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.iv_map_optimize, 8);
        sparseIntArray.put(R.id.tv_map_optimize, 9);
        sparseIntArray.put(R.id.iv_right_arrow1, 10);
        sparseIntArray.put(R.id.tv_map_optimize_tip, 11);
        sparseIntArray.put(R.id.iv_map_edit, 12);
        sparseIntArray.put(R.id.tv_map_edit, 13);
        sparseIntArray.put(R.id.iv_right_arrow2, 14);
        sparseIntArray.put(R.id.tv_map_edit_tip, 15);
        sparseIntArray.put(R.id.tv_faq, 16);
        sparseIntArray.put(R.id.layout_faq, 17);
        sparseIntArray.put(R.id.iv_question1, 18);
        sparseIntArray.put(R.id.tv_answer1, 19);
        sparseIntArray.put(R.id.bottom_divider1, 20);
        sparseIntArray.put(R.id.iv_question2, 21);
        sparseIntArray.put(R.id.tv_answer2, 22);
        sparseIntArray.put(R.id.bottom_divider2, 23);
        sparseIntArray.put(R.id.iv_question3, 24);
        sparseIntArray.put(R.id.tv_answer3, 25);
    }

    public FragmentRobotAboutMapManagementBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, X, Y));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotAboutMapManagementBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.P = onClickListener;
        synchronized (this) {
            this.W |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.W;
            this.W = 0L;
        }
        View.OnClickListener onClickListener = this.P;
        if ((j11 & 3) != 0) {
            this.f33927c.setOnClickListener(onClickListener);
            this.f33936q.setOnClickListener(onClickListener);
            this.f33937r.setOnClickListener(onClickListener);
            this.H.setOnClickListener(onClickListener);
            this.I.setOnClickListener(onClickListener);
            this.L.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.W = 2L;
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

    private FragmentRobotAboutMapManagementBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[20], (View) objArr[23], (AppCompatImageView) objArr[1], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[8], (AppCompatImageView) objArr[18], (AppCompatImageView) objArr[21], (AppCompatImageView) objArr[24], (AppCompatImageView) objArr[10], (AppCompatImageView) objArr[14], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[2], (TextView) objArr[19], (TextView) objArr[22], (TextView) objArr[25], (TextView) objArr[16], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[7]);
        this.W = -1L;
        this.f33927c.setTag(null);
        this.f33936q.setTag(null);
        this.f33937r.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Q = constraintLayout;
        constraintLayout.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
