package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotReportBindingImpl extends ItemRobotReportBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36650x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36651y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final FrameLayout f36652v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36653w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36651y = sparseIntArray;
        sparseIntArray.put(R.id.iv_status, 4);
        sparseIntArray.put(R.id.iv_error, 5);
        sparseIntArray.put(R.id.tv_task_type, 6);
        sparseIntArray.put(R.id.iv_arrow, 7);
        sparseIntArray.put(R.id.tv_time, 8);
        sparseIntArray.put(R.id.iv_cleaning_area, 9);
        sparseIntArray.put(R.id.tv_cleaning_area, 10);
        sparseIntArray.put(R.id.view_divider1, 11);
        sparseIntArray.put(R.id.iv_cleaning_time, 12);
        sparseIntArray.put(R.id.tv_cleaning_time, 13);
    }

    public ItemRobotReportBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f36650x, f36651y));
    }

    @Override // com.tplink.iot.databinding.ItemRobotReportBinding
    public void d(@Nullable Boolean bool) {
        this.f36649s = bool;
        synchronized (this) {
            this.f36653w |= 1;
        }
        notifyPropertyChanged(45);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36653w;
            this.f36653w = 0L;
        }
        Boolean bool = this.f36649s;
        long j12 = j11 & 3;
        int i11 = 0;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 8L : 4L;
            }
            if (!zSafeUnbox) {
                i11 = 8;
            }
        }
        if ((j11 & 3) != 0) {
            this.f36639d.setVisibility(i11);
            this.f36644k.setVisibility(i11);
            this.f36648r.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36653w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36653w = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (45 != i11) {
            return false;
        }
        d((Boolean) obj);
        return true;
    }

    private ItemRobotReportBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[4], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[13], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[8], (View) objArr[11], (View) objArr[1]);
        this.f36653w = -1L;
        this.f36639d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f36652v = frameLayout;
        frameLayout.setTag(null);
        this.f36644k.setTag(null);
        this.f36648r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
