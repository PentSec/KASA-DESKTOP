package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraPreviewCloudVideoServerBindingImpl extends ActivityCameraPreviewCloudVideoServerBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26122p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26123q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f26124o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26123q = sparseIntArray;
        sparseIntArray.put(R.id.iv_cloud_service_close, 1);
        sparseIntArray.put(R.id.tv_ad, 2);
        sparseIntArray.put(R.id.tv_cloud_storage_title, 3);
        sparseIntArray.put(R.id.tv_cloud_service_content, 4);
        sparseIntArray.put(R.id.tv_cloud_service_more, 5);
    }

    public ActivityCameraPreviewCloudVideoServerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f26122p, f26123q));
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26124o |= 2;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26124o |= 4;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26124o |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewCloudVideoServerBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f26119g = mutableLiveData;
        synchronized (this) {
            this.f26124o |= 2;
        }
        notifyPropertyChanged(71);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewCloudVideoServerBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(2, mutableLiveData);
        this.f26120i = mutableLiveData;
        synchronized (this) {
            this.f26124o |= 4;
        }
        notifyPropertyChanged(94);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26124o;
            this.f26124o = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f26121k;
        MutableLiveData<Boolean> mutableLiveData2 = this.f26119g;
        MutableLiveData<Boolean> mutableLiveData3 = this.f26120i;
        long j12 = j11 & 15;
        boolean z13 = false;
        if (j12 != 0) {
            z11 = !ViewDataBinding.safeUnbox(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
            if (j12 != 0) {
                j11 = z11 ? j11 | 128 : j11 | 64;
            }
        } else {
            z11 = false;
        }
        if ((j11 & 128) != 0) {
            z12 = !ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            z12 = false;
        }
        long j13 = j11 & 15;
        if (j13 != 0) {
            if (!z11) {
                z12 = false;
            }
            if (j13 != 0) {
                j11 = z12 ? j11 | 32 : j11 | 16;
            }
        } else {
            z12 = false;
        }
        if ((j11 & 32) != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData2 != null ? mutableLiveData2.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        long j14 = j11 & 15;
        if (j14 != 0 && z12) {
            z13 = zSafeUnbox;
        }
        if (j14 != 0) {
            b.f0(this.f26114b, z13);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewCloudVideoServerBinding
    public void f(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f26121k = mutableLiveData;
        synchronized (this) {
            this.f26124o |= 1;
        }
        notifyPropertyChanged(110);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26124o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26124o = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (110 == i11) {
            f((MutableLiveData) obj);
        } else if (71 == i11) {
            d((MutableLiveData) obj);
        } else {
            if (94 != i11) {
                return false;
            }
            e((MutableLiveData) obj);
        }
        return true;
    }

    private ActivityCameraPreviewCloudVideoServerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f26124o = -1L;
        this.f26114b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
