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
public class FragmentMotionSensorResetDeviceGuideBindingImpl extends FragmentMotionSensorResetDeviceGuideBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33548w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33549x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayoutCompat f33550q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final FrameLayout f33551r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final FrameLayout f33552s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f33553v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33549x = sparseIntArray;
        sparseIntArray.put(R.id.btn_watch_remove_cover, 3);
        sparseIntArray.put(R.id.btn_watch_reset, 4);
        sparseIntArray.put(R.id.img_close, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_guide, 7);
        sparseIntArray.put(R.id.tv_guide_a, 8);
        sparseIntArray.put(R.id.tv_guide_b, 9);
        sparseIntArray.put(R.id.tv_guide_c, 10);
        sparseIntArray.put(R.id.pag_remove_cover, 11);
        sparseIntArray.put(R.id.tv_reset_hint, 12);
        sparseIntArray.put(R.id.pag_reset_device, 13);
    }

    public FragmentMotionSensorResetDeviceGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f33548w, f33549x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33553v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33553v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33553v = 1L;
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

    private FragmentMotionSensorResetDeviceGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (View) objArr[4], (ImageView) objArr[5], (PAGView) objArr[11], (PAGView) objArr[13], (TextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (TextView) objArr[12], (TextView) objArr[6]);
        this.f33553v = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.f33550q = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f33551r = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[2];
        this.f33552s = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
