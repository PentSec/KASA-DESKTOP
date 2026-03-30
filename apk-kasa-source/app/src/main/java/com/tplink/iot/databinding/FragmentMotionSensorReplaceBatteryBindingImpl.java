package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentMotionSensorReplaceBatteryBindingImpl extends FragmentMotionSensorReplaceBatteryBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33531y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33532z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayoutCompat f33533s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final FrameLayout f33534v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final FrameLayout f33535w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f33536x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33532z = sparseIntArray;
        sparseIntArray.put(R.id.btn_watch_remove_cover, 3);
        sparseIntArray.put(R.id.btn_watch_replace_battery, 4);
        sparseIntArray.put(R.id.img_close, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_guide, 7);
        sparseIntArray.put(R.id.tv_guide_a, 8);
        sparseIntArray.put(R.id.tv_guide_b, 9);
        sparseIntArray.put(R.id.tv_guide_c, 10);
        sparseIntArray.put(R.id.pag_remove_cover, 11);
        sparseIntArray.put(R.id.tv_remove_battery, 12);
        sparseIntArray.put(R.id.iv_op2, 13);
        sparseIntArray.put(R.id.tv_insert_battery_back, 14);
        sparseIntArray.put(R.id.iv_op3, 15);
    }

    public FragmentMotionSensorReplaceBatteryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f33531y, f33532z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33536x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33536x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33536x = 1L;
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

    private FragmentMotionSensorReplaceBatteryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (View) objArr[4], (ImageView) objArr[5], (ImageView) objArr[13], (ImageView) objArr[15], (PAGView) objArr[11], (TextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (TextView) objArr[14], (TextView) objArr[12], (TextView) objArr[6]);
        this.f33536x = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.f33533s = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f33534v = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[2];
        this.f33535w = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
