package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotCleanOrderBindingImpl extends FragmentRobotCleanOrderBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34066i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34067k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34069g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34067k = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_clean_order_title, 2);
        sparseIntArray.put(R.id.tv_robot_clean_order_edit_tips, 3);
        sparseIntArray.put(R.id.recycler_view_robot_clean_order, 4);
    }

    public FragmentRobotCleanOrderBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f34066i, f34067k));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotCleanOrderBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34065e = onClickListener;
        synchronized (this) {
            this.f34069g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34069g;
            this.f34069g = 0L;
        }
        View.OnClickListener onClickListener = this.f34065e;
        if ((j11 & 3) != 0) {
            this.f34063c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34069g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34069g = 2L;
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

    private FragmentRobotCleanOrderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[4], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.f34069g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34068f = constraintLayout;
        constraintLayout.setTag(null);
        this.f34063c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
