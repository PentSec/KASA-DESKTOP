package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAiDetectionBindingImpl extends ActivityAiDetectionBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25436g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25437i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f25439f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25437i = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view_detection_free_list, 2);
    }

    public ActivityAiDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f25436g, f25437i));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25439f |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAiDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25435d = onClickListener;
    }

    @Override // com.tplink.iot.databinding.ActivityAiDetectionBinding
    public void e(@Nullable AIDetectionViewModel aIDetectionViewModel) {
        this.f25434c = aIDetectionViewModel;
        synchronized (this) {
            this.f25439f |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25439f;
            this.f25439f = 0L;
        }
        AIDetectionViewModel aIDetectionViewModel = this.f25434c;
        long j12 = j11 & 13;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            MutableLiveData<Boolean> mutableLiveDataY0 = aIDetectionViewModel != null ? aIDetectionViewModel.y0() : null;
            updateLiveDataRegistration(0, mutableLiveDataY0);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataY0 != null ? mutableLiveDataY0.getValue() : null);
        }
        if (j12 != 0) {
            b.V(this.f25432a, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25439f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25439f = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AIDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityAiDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CameraLoadingView) objArr[1], (RecyclerView) objArr[2]);
        this.f25439f = -1L;
        this.f25432a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25438e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
