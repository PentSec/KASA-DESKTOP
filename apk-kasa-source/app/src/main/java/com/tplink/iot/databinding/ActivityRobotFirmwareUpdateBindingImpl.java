package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotFirmwareUpdateBindingImpl extends ActivityRobotFirmwareUpdateBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29168g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29169i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final FrameLayout f29171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f29172f;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        f29168g = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"activity_iot_firmware_loading", "activity_iot_firmware_download_and_install__multi_status"}, new int[]{2, 3}, new int[]{R.layout.activity_iot_firmware_loading, R.layout.activity_iot_firmware_download_and_install__multi_status});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29169i = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 4);
    }

    public ActivityRobotFirmwareUpdateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f29168g, f29169i));
    }

    private boolean d(ActivityIotFirmwareLoadingBinding activityIotFirmwareLoadingBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29172f |= 1;
        }
        return true;
    }

    private boolean e(ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29172f |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29172f = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f29166b);
        ViewDataBinding.executeBindingsOn(this.f29167c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29172f != 0) {
                return true;
            }
            return this.f29166b.hasPendingBindings() || this.f29167c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29172f = 4L;
        }
        this.f29166b.invalidateAll();
        this.f29167c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ActivityIotFirmwareLoadingBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ActivityIotFirmwareDownloadAndInstallMultiStatusBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29166b.setLifecycleOwner(lifecycleOwner);
        this.f29167c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityRobotFirmwareUpdateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ToolBar) objArr[4], (ActivityIotFirmwareLoadingBinding) objArr[2], (ActivityIotFirmwareDownloadAndInstallMultiStatusBinding) objArr[3]);
        this.f29172f = -1L;
        setContainedBinding(this.f29166b);
        setContainedBinding(this.f29167c);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29170d = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f29171e = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
