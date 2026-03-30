package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityIotFirmwareDownloadAndInstallMultiStatusBindingImpl extends ActivityIotFirmwareDownloadAndInstallMultiStatusBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f27232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f27233z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(18);
        A = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_auto_update_item"}, new int[]{2}, new int[]{R.layout.layout_auto_update_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_not_power_off_hint, 3);
        sparseIntArray.put(R.id.iv_multi_top_img, 4);
        sparseIntArray.put(R.id.ll_subg_update_hub, 5);
        sparseIntArray.put(R.id.tv_multi_title, 6);
        sparseIntArray.put(R.id.ll_update_device_info, 7);
        sparseIntArray.put(R.id.tv_plug_name, 8);
        sparseIntArray.put(R.id.ll_location, 9);
        sparseIntArray.put(R.id.tv_location, 10);
        sparseIntArray.put(R.id.tv_latest_fw_version, 11);
        sparseIntArray.put(R.id.ll_what_new, 12);
        sparseIntArray.put(R.id.tv_what_new, 13);
        sparseIntArray.put(R.id.tv_sub_device_hint, 14);
        sparseIntArray.put(R.id.tv_restart_device, 15);
        sparseIntArray.put(R.id.btn_multi_button, 16);
        sparseIntArray.put(R.id.progress_button, 17);
    }

    public ActivityIotFirmwareDownloadAndInstallMultiStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, A, B));
    }

    private boolean d(LayoutAutoUpdateItemBinding layoutAutoUpdateItemBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27233z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27233z = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f27217c);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f27233z != 0) {
                return true;
            }
            return this.f27217c.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27233z = 2L;
        }
        this.f27217c.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LayoutAutoUpdateItemBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27217c.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityIotFirmwareDownloadAndInstallMultiStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[16], (ImageView) objArr[4], (LayoutAutoUpdateItemBinding) objArr[2], (LinearLayout) objArr[1], (LinearLayout) objArr[9], (LinearLayout) objArr[5], (LinearLayout) objArr[7], (LinearLayout) objArr[12], (ProgressBarButton) objArr[17], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[15], (TextView) objArr[14], (TextView) objArr[13]);
        this.f27233z = -1L;
        setContainedBinding(this.f27217c);
        this.f27218d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f27232y = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
