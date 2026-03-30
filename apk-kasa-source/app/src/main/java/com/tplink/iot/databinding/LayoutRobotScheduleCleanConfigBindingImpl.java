package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.AutoWrapLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotScheduleCleanConfigBindingImpl extends LayoutRobotScheduleCleanConfigBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37947o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37948p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37949i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f37950k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37948p = sparseIntArray;
        sparseIntArray.put(R.id.iv_clean_number, 2);
        sparseIntArray.put(R.id.iv_suction_level, 3);
        sparseIntArray.put(R.id.tv_suction_level, 4);
        sparseIntArray.put(R.id.iv_water_yield_level, 5);
        sparseIntArray.put(R.id.tv_water_yield_level, 6);
    }

    public LayoutRobotScheduleCleanConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f37947o, f37948p));
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanConfigBinding
    public void d(@Nullable Boolean bool) {
        this.f37946g = bool;
        synchronized (this) {
            this.f37950k |= 1;
        }
        notifyPropertyChanged(108);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37950k;
            this.f37950k = 0L;
        }
        Boolean bool = this.f37946g;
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
            this.f37949i.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37950k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37950k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (108 != i11) {
            return false;
        }
        d((Boolean) obj);
        return true;
    }

    private LayoutRobotScheduleCleanConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[5], (AutoWrapLayout) objArr[0], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[6]);
        this.f37950k = -1L;
        this.f37943d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f37949i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
