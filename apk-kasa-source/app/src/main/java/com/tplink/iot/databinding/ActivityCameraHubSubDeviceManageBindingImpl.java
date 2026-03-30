package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraHubSubDeviceManageBindingImpl extends ActivityCameraHubSubDeviceManageBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26093q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26094r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26096p;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        f26093q = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_camera_sd_card_hint"}, new int[]{2}, new int[]{R.layout.layout_camera_sd_card_hint});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26094r = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.ll_hub_childs_store_manage, 4);
        sparseIntArray.put(R.id.rv_child_camera_List, 5);
        sparseIntArray.put(R.id.tv_sub_device_sdcard_tip, 6);
        sparseIntArray.put(R.id.tv_empty_layout, 7);
    }

    public ActivityCameraHubSubDeviceManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f26093q, f26094r));
    }

    private boolean f(LayoutCameraSdCardHintBinding layoutCameraSdCardHintBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26096p |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26096p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraHubSubDeviceManageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26092k = onClickListener;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraHubSubDeviceManageBinding
    public void e(@Nullable StoreManageViewModel storeManageViewModel) {
        this.f26091i = storeManageViewModel;
        synchronized (this) {
            this.f26096p |= 8;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26096p;
            this.f26096p = 0L;
        }
        StoreManageViewModel storeManageViewModel = this.f26091i;
        long j12 = j11 & 26;
        if (j12 != 0) {
            ObservableBoolean observableBoolean = storeManageViewModel != null ? storeManageViewModel.f60284a : null;
            updateRegistration(1, observableBoolean);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        }
        if (j12 != 0) {
            b.V(this.f26085b, Boolean.valueOf(zSafeUnbox));
        }
        ViewDataBinding.executeBindingsOn(this.f26084a);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f26096p != 0) {
                return true;
            }
            return this.f26084a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26096p = 16L;
        }
        this.f26084a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LayoutCameraSdCardHintBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f26084a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((StoreManageViewModel) obj);
        }
        return true;
    }

    private ActivityCameraHubSubDeviceManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (LayoutCameraSdCardHintBinding) objArr[2], (CameraLoadingView) objArr[1], (LinearLayout) objArr[3], (LinearLayout) objArr[4], (RecyclerView) objArr[5], (TextView) objArr[7], (TextView) objArr[6]);
        this.f26096p = -1L;
        setContainedBinding(this.f26084a);
        this.f26085b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26095o = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
