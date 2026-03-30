package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotMaintenanceBindingImpl extends ItemRobotMaintenanceBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36596r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36597s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36598p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f36599q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36597s = sparseIntArray;
        sparseIntArray.put(R.id.layout_avatar, 1);
        sparseIntArray.put(R.id.iv_item_maintenance, 2);
        sparseIntArray.put(R.id.iv_item_warn, 3);
        sparseIntArray.put(R.id.tv_item_name, 4);
        sparseIntArray.put(R.id.iv_right_arrow, 5);
        sparseIntArray.put(R.id.tv_estimated_remaining_hours, 6);
        sparseIntArray.put(R.id.layout_progress, 7);
        sparseIntArray.put(R.id.progress_bar, 8);
        sparseIntArray.put(R.id.tv_remaining_rate, 9);
    }

    public ItemRobotMaintenanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f36596r, f36597s));
    }

    @Override // com.tplink.iot.databinding.ItemRobotMaintenanceBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36595o = onClickListener;
        synchronized (this) {
            this.f36599q |= 1;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36599q;
            this.f36599q = 0L;
        }
        View.OnClickListener onClickListener = this.f36595o;
        if ((j11 & 3) != 0) {
            this.f36598p.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36599q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36599q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (23 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ItemRobotMaintenanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[5], (FrameLayout) objArr[1], (LinearLayout) objArr[7], (ProgressBar) objArr[8], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[9]);
        this.f36599q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36598p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
