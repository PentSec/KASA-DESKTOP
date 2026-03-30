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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityHubAlarmSettingBindingImpl extends ActivityHubAlarmSettingBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27105r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27106s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f27108q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27106s = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 1);
        sparseIntArray.put(R.id.hub_alarm_title, 2);
        sparseIntArray.put(R.id.tv_volume, 3);
        sparseIntArray.put(R.id.tv_low, 4);
        sparseIntArray.put(R.id.tv_normal, 5);
        sparseIntArray.put(R.id.tv_high, 6);
        sparseIntArray.put(R.id.volume_seekbar, 7);
        sparseIntArray.put(R.id.tv_ring, 8);
        sparseIntArray.put(R.id.rv_ring_sound, 9);
        sparseIntArray.put(R.id.loading_view, 10);
    }

    public ActivityHubAlarmSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f27105r, f27106s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27108q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27108q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27108q = 1L;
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

    private ActivityHubAlarmSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (CameraLoadingView) objArr[10], (Toolbar) objArr[1], (RecyclerView) objArr[9], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[8], (TextView) objArr[3], (SeekBar) objArr[7]);
        this.f27108q = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27107p = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
