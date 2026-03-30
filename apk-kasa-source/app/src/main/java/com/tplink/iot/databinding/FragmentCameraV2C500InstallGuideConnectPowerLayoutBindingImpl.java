package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2C500InstallGuideConnectPowerLayoutBindingImpl extends FragmentCameraV2C500InstallGuideConnectPowerLayoutBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31886i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31887k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31888g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31887k = sparseIntArray;
        sparseIntArray.put(R.id.install_guide_page_no, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_content, 3);
        sparseIntArray.put(R.id.ll_top2, 4);
        sparseIntArray.put(R.id.ll_bottom2, 5);
    }

    public FragmentCameraV2C500InstallGuideConnectPowerLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31886i, f31887k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31888g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31888g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31888g = 1L;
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

    private FragmentCameraV2C500InstallGuideConnectPowerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (LinearLayout) objArr[5], (LinearLayout) objArr[0], (LinearLayout) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.f31888g = -1L;
        this.f31882c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
