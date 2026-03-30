package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraPreviewModePartBindingImpl extends ActivityCameraPreviewModePartBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26145s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26146v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f26148r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26146v = sparseIntArray;
        sparseIntArray.put(R.id.tv_detection_mode, 1);
        sparseIntArray.put(R.id.item_home_mode, 2);
        sparseIntArray.put(R.id.iv_home_mode_more, 3);
        sparseIntArray.put(R.id.tv_home_mode, 4);
        sparseIntArray.put(R.id.item_away_mode, 5);
        sparseIntArray.put(R.id.iv_away_mode_more, 6);
        sparseIntArray.put(R.id.tv_away_mode, 7);
        sparseIntArray.put(R.id.tv_detection_mode_tip, 8);
        sparseIntArray.put(R.id.tv_live_view, 9);
    }

    public ActivityCameraPreviewModePartBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f26145s, f26146v));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26148r |= 2;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26148r |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewModePartBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f26143o = mutableLiveData;
        synchronized (this) {
            this.f26148r |= 2;
        }
        notifyPropertyChanged(94);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityCameraPreviewModePartBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        this.f26144p = mutableLiveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        synchronized (this) {
            j11 = this.f26148r;
            this.f26148r = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f26143o;
        long j12 = j11 & 6;
        boolean z12 = false;
        if (j12 != 0) {
            value = mutableLiveData != null ? mutableLiveData.getValue() : null;
            z11 = value == null;
            if (j12 != 0) {
                j11 |= z11 ? 16L : 8L;
            }
        } else {
            z11 = false;
        }
        long j13 = j11 & 6;
        if (j13 != 0) {
            z12 = !(z11 ? true : value.booleanValue());
        }
        if (j13 != 0) {
            b.f0(this.f26147q, z12);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26148r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26148r = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (110 == i11) {
            e((MutableLiveData) obj);
        } else {
            if (94 != i11) {
                return false;
            }
            d((MutableLiveData) obj);
        }
        return true;
    }

    private ActivityCameraPreviewModePartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (LinearLayout) objArr[5], (LinearLayout) objArr[2], (ImageView) objArr[6], (ImageView) objArr[3], (TextView) objArr[7], (TextView) objArr[1], (TextView) objArr[8], (TextView) objArr[4], (TextView) objArr[9]);
        this.f26148r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26147q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
