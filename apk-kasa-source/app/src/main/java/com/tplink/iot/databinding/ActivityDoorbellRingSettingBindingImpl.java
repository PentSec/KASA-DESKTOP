package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorbellRingSettingBindingImpl extends ActivityDoorbellRingSettingBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26638v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26639w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26641s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26639w = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 1);
        sparseIntArray.put(R.id.doorbell_title, 2);
        sparseIntArray.put(R.id.tv_volume, 3);
        sparseIntArray.put(R.id.cl_volume_container, 4);
        sparseIntArray.put(R.id.tv_low, 5);
        sparseIntArray.put(R.id.tv_normal, 6);
        sparseIntArray.put(R.id.tv_high, 7);
        sparseIntArray.put(R.id.volume_seekbar, 8);
        sparseIntArray.put(R.id.tv_ring, 9);
        sparseIntArray.put(R.id.rv_ring_sound, 10);
        sparseIntArray.put(R.id.loading_view, 11);
    }

    public ActivityDoorbellRingSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f26638v, f26639w));
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellRingSettingBinding
    public void d(@Nullable DoorBellRingViewModel doorBellRingViewModel) {
        this.f26637q = doorBellRingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26641s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26641s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26641s = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((DoorBellRingViewModel) obj);
        return true;
    }

    private ActivityDoorbellRingSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[4], (TextView) objArr[2], (CameraLoadingView) objArr[11], (Toolbar) objArr[1], (RecyclerView) objArr[10], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[9], (TextView) objArr[3], (SeekBar) objArr[8]);
        this.f26641s = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f26640r = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
