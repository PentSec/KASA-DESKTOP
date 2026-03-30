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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotScheduleQuestionBindingImpl extends FragmentRobotScheduleQuestionBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34500p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34501q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34502k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34503o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34501q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.tv_notes, 3);
        sparseIntArray.put(R.id.tv_note1, 4);
        sparseIntArray.put(R.id.tv_note2, 5);
        sparseIntArray.put(R.id.tv_note3, 6);
        sparseIntArray.put(R.id.tv_note4, 7);
        sparseIntArray.put(R.id.tv_note5, 8);
    }

    public FragmentRobotScheduleQuestionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34500p, f34501q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34503o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34503o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34503o = 1L;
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

    private FragmentRobotScheduleQuestionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[2], (PointTextView) objArr[4], (PointTextView) objArr[5], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (TextView) objArr[3], (TextView) objArr[1]);
        this.f34503o = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34502k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
