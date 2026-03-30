package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorbellHubRingSettingBindingImpl extends ActivityDoorbellHubRingSettingBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26622s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26623v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f26625r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26623v = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 1);
        sparseIntArray.put(R.id.doorbell_title, 2);
        sparseIntArray.put(R.id.tv_volume, 3);
        sparseIntArray.put(R.id.tv_low, 4);
        sparseIntArray.put(R.id.tv_normal, 5);
        sparseIntArray.put(R.id.tv_high, 6);
        sparseIntArray.put(R.id.volume_seekbar, 7);
        sparseIntArray.put(R.id.tv_ring, 8);
        sparseIntArray.put(R.id.rv_ring_sound, 9);
        sparseIntArray.put(R.id.loading_view, 10);
    }

    public ActivityDoorbellHubRingSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f26622s, f26623v));
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellHubRingSettingBinding
    public void d(@Nullable DoorBellRingViewModel doorBellRingViewModel) {
        this.f26621p = doorBellRingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26625r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26625r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26625r = 2L;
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

    private ActivityDoorbellHubRingSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (CameraLoadingView) objArr[10], (Toolbar) objArr[1], (RecyclerView) objArr[9], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[3], (SeekBar) objArr[7]);
        this.f26625r = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f26624q = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
