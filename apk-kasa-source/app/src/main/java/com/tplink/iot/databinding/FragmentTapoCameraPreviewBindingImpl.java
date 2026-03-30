package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTapoCameraPreviewBindingImpl extends FragmentTapoCameraPreviewBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35694x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35695y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35696s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f35698w;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(11);
        f35694x = includedLayouts;
        includedLayouts.setIncludes(2, new String[]{"activity_camera_preview_empty", "activity_camera_preview_cloud_video_server", "activity_camera_preview_mode_part"}, new int[]{3, 4, 5}, new int[]{R.layout.activity_camera_preview_empty, R.layout.activity_camera_preview_cloud_video_server, R.layout.activity_camera_preview_mode_part});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35695y = sparseIntArray;
        sparseIntArray.put(R.id.camera_preview_header, 6);
        sparseIntArray.put(R.id.camera_add_device, 7);
        sparseIntArray.put(R.id.refresh_container, 8);
        sparseIntArray.put(R.id.scroll_view, 9);
        sparseIntArray.put(R.id.recyclerView, 10);
    }

    public FragmentTapoCameraPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f35694x, f35695y));
    }

    private boolean i(ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 32;
        }
        return true;
    }

    private boolean j(ActivityCameraPreviewModePartBinding activityCameraPreviewModePartBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 4;
        }
        return true;
    }

    private boolean l(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 2;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 8;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 64;
        }
        return true;
    }

    private boolean p(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 1;
        }
        return true;
    }

    private boolean q(ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35698w |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentTapoCameraPreviewBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f35693r = mutableLiveData;
        synchronized (this) {
            this.f35698w |= 2;
        }
        notifyPropertyChanged(71);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentTapoCameraPreviewBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(3, mutableLiveData);
        this.f35690o = mutableLiveData;
        synchronized (this) {
            this.f35698w |= 8;
        }
        notifyPropertyChanged(75);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        synchronized (this) {
            j11 = this.f35698w;
            this.f35698w = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f35692q;
        MutableLiveData<Boolean> mutableLiveData2 = this.f35693r;
        MutableLiveData<Boolean> mutableLiveData3 = this.f35690o;
        MutableLiveData<Boolean> mutableLiveData4 = this.f35691p;
        long j12 = 129 & j11;
        if (j12 != 0 && mutableLiveData != null) {
            mutableLiveData.getValue();
        }
        long j13 = 130 & j11;
        if (j13 != 0 && mutableLiveData2 != null) {
            mutableLiveData2.getValue();
        }
        long j14 = 136 & j11;
        if (j14 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
            zSafeUnbox2 = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox));
        } else {
            zSafeUnbox = false;
            zSafeUnbox2 = false;
        }
        long j15 = j11 & 192;
        if (j15 != 0 && mutableLiveData4 != null) {
            mutableLiveData4.getValue();
        }
        if (j14 != 0) {
            b.f0(this.f35682b.getRoot(), zSafeUnbox);
            b.f0(this.f35685e, zSafeUnbox2);
        }
        if (j15 != 0) {
            this.f35684d.d(mutableLiveData4);
            this.f35686f.e(mutableLiveData4);
        }
        if (j12 != 0) {
            this.f35684d.e(mutableLiveData);
            this.f35686f.f(mutableLiveData);
        }
        if (j13 != 0) {
            this.f35686f.d(mutableLiveData2);
        }
        ViewDataBinding.executeBindingsOn(this.f35682b);
        ViewDataBinding.executeBindingsOn(this.f35686f);
        ViewDataBinding.executeBindingsOn(this.f35684d);
    }

    @Override // com.tplink.iot.databinding.FragmentTapoCameraPreviewBinding
    public void f(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(6, mutableLiveData);
        this.f35691p = mutableLiveData;
        synchronized (this) {
            this.f35698w |= 64;
        }
        notifyPropertyChanged(94);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentTapoCameraPreviewBinding
    public void h(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f35692q = mutableLiveData;
        synchronized (this) {
            this.f35698w |= 1;
        }
        notifyPropertyChanged(110);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f35698w != 0) {
                return true;
            }
            return this.f35682b.hasPendingBindings() || this.f35686f.hasPendingBindings() || this.f35684d.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35698w = 128L;
        }
        this.f35682b.invalidateAll();
        this.f35686f.invalidateAll();
        this.f35684d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return p((MutableLiveData) obj, i12);
            case 1:
                return l((MutableLiveData) obj, i12);
            case 2:
                return j((ActivityCameraPreviewModePartBinding) obj, i12);
            case 3:
                return m((MutableLiveData) obj, i12);
            case 4:
                return q((ActivityCameraPreviewCloudVideoServerBinding) obj, i12);
            case 5:
                return i((ActivityCameraPreviewEmptyBinding) obj, i12);
            case 6:
                return o((MutableLiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f35682b.setLifecycleOwner(lifecycleOwner);
        this.f35686f.setLifecycleOwner(lifecycleOwner);
        this.f35684d.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (110 == i11) {
            h((MutableLiveData) obj);
        } else if (71 == i11) {
            d((MutableLiveData) obj);
        } else if (75 == i11) {
            e((MutableLiveData) obj);
        } else {
            if (94 != i11) {
                return false;
            }
            f((MutableLiveData) obj);
        }
        return true;
    }

    private FragmentTapoCameraPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (ImageView) objArr[7], (ActivityCameraPreviewEmptyBinding) objArr[3], (ConstraintLayout) objArr[6], (ActivityCameraPreviewModePartBinding) objArr[5], (TextView) objArr[1], (ActivityCameraPreviewCloudVideoServerBinding) objArr[4], (RecyclerView) objArr[10], (PullToRefreshContainer) objArr[8], (NestedScrollView) objArr[9]);
        this.f35698w = -1L;
        setContainedBinding(this.f35682b);
        setContainedBinding(this.f35684d);
        this.f35685e.setTag(null);
        setContainedBinding(this.f35686f);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35696s = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.f35697v = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
