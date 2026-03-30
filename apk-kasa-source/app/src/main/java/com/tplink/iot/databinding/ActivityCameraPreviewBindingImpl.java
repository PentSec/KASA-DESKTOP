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
public class ActivityCameraPreviewBindingImpl extends ActivityCameraPreviewBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26108v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26109w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26110q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26111r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f26112s;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        f26108v = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"activity_camera_preview_mode_part", "activity_camera_preview_cloud_video_server"}, new int[]{4, 5}, new int[]{R.layout.activity_camera_preview_mode_part, R.layout.activity_camera_preview_cloud_video_server});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26109w = sparseIntArray;
        sparseIntArray.put(R.id.refresh_container, 6);
        sparseIntArray.put(R.id.scroll_view, 7);
        sparseIntArray.put(R.id.recyclerView, 8);
    }

    public ActivityCameraPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f26108v, f26109w));
    }

    private boolean i(ActivityCameraPreviewModePartBinding activityCameraPreviewModePartBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 4;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 2;
        }
        return true;
    }

    private boolean l(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 8;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 32;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 1;
        }
        return true;
    }

    private boolean p(ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26112s |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f26107p = mutableLiveData;
        synchronized (this) {
            this.f26112s |= 2;
        }
        notifyPropertyChanged(71);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(3, mutableLiveData);
        this.f26104i = mutableLiveData;
        synchronized (this) {
            this.f26112s |= 8;
        }
        notifyPropertyChanged(75);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26112s;
            this.f26112s = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f26106o;
        MutableLiveData<Boolean> mutableLiveData2 = this.f26107p;
        MutableLiveData<Boolean> mutableLiveData3 = this.f26104i;
        MutableLiveData<Boolean> mutableLiveData4 = this.f26105k;
        long j12 = 65 & j11;
        if (j12 != 0 && mutableLiveData != null) {
            mutableLiveData.getValue();
        }
        long j13 = 66 & j11;
        if (j13 != 0 && mutableLiveData2 != null) {
            mutableLiveData2.getValue();
        }
        long j14 = 72 & j11;
        if (j14 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        long j15 = j11 & 96;
        if (j15 != 0 && mutableLiveData4 != null) {
            mutableLiveData4.getValue();
        }
        if (j14 != 0) {
            b.f0(this.f26097a, zSafeUnbox);
            b.f0(this.f26098b, zSafeUnbox);
        }
        if (j15 != 0) {
            this.f26099c.d(mutableLiveData4);
            this.f26100d.e(mutableLiveData4);
        }
        if (j12 != 0) {
            this.f26099c.e(mutableLiveData);
            this.f26100d.f(mutableLiveData);
        }
        if (j13 != 0) {
            this.f26100d.d(mutableLiveData2);
        }
        ViewDataBinding.executeBindingsOn(this.f26099c);
        ViewDataBinding.executeBindingsOn(this.f26100d);
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewBinding
    public void f(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(5, mutableLiveData);
        this.f26105k = mutableLiveData;
        synchronized (this) {
            this.f26112s |= 32;
        }
        notifyPropertyChanged(94);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewBinding
    public void h(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f26106o = mutableLiveData;
        synchronized (this) {
            this.f26112s |= 1;
        }
        notifyPropertyChanged(110);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f26112s != 0) {
                return true;
            }
            return this.f26099c.hasPendingBindings() || this.f26100d.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26112s = 64L;
        }
        this.f26099c.invalidateAll();
        this.f26100d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return o((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return i((ActivityCameraPreviewModePartBinding) obj, i12);
        }
        if (i11 == 3) {
            return l((MutableLiveData) obj, i12);
        }
        if (i11 == 4) {
            return p((ActivityCameraPreviewCloudVideoServerBinding) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return m((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f26099c.setLifecycleOwner(lifecycleOwner);
        this.f26100d.setLifecycleOwner(lifecycleOwner);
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

    private ActivityCameraPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (TextView) objArr[2], (ImageView) objArr[1], (ActivityCameraPreviewModePartBinding) objArr[4], (ActivityCameraPreviewCloudVideoServerBinding) objArr[5], (RecyclerView) objArr[8], (PullToRefreshContainer) objArr[6], (NestedScrollView) objArr[7]);
        this.f26112s = -1L;
        this.f26097a.setTag(null);
        this.f26098b.setTag(null);
        setContainedBinding(this.f26099c);
        setContainedBinding(this.f26100d);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26110q = constraintLayout;
        constraintLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        this.f26111r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
