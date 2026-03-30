package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPrivacyModeBindingImpl extends ActivityPrivacyModeBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28888p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28889q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28890k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f28891o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28889q = sparseIntArray;
        sparseIntArray.put(R.id.privacy_mode_item_bg, 3);
        sparseIntArray.put(R.id.textView8, 4);
        sparseIntArray.put(R.id.textView9, 5);
    }

    public ActivityPrivacyModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28888p, f28889q));
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28891o |= 1;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28891o |= 2;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28891o |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyModeBinding
    public void d(@Nullable String str) {
        this.f28887i = str;
    }

    @Override // com.tplink.iot.databinding.ActivityPrivacyModeBinding
    public void e(@Nullable LensMaskViewModel lensMaskViewModel) {
        this.f28885f = lensMaskViewModel;
        synchronized (this) {
            this.f28891o |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f28891o;
            this.f28891o = 0L;
        }
        LensMaskViewModel lensMaskViewModel = this.f28885f;
        boolean zSafeUnbox2 = false;
        if ((54 & j11) != 0) {
            if ((j11 & 50) != 0) {
                MutableLiveData<Boolean> mutableLiveData = lensMaskViewModel != null ? lensMaskViewModel.f59109a : null;
                updateLiveDataRegistration(1, mutableLiveData);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 52) != 0) {
                MutableLiveData<Boolean> mutableLiveData2 = lensMaskViewModel != null ? lensMaskViewModel.f59110b : null;
                updateLiveDataRegistration(2, mutableLiveData2);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveData2 != null ? mutableLiveData2.getValue() : null);
            }
        } else {
            zSafeUnbox = false;
        }
        if ((52 & j11) != 0) {
            b.V(this.f28880a, Boolean.valueOf(zSafeUnbox2));
        }
        if ((j11 & 50) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f28882c, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28891o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28891o = 32L;
        }
        requestRebind();
    }

    public void j(@Nullable LiveData<Boolean> liveData) {
        this.f28886g = liveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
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
        if (128 == i11) {
            j((LiveData) obj);
        } else if (131 == i11) {
            d((String) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((LensMaskViewModel) obj);
        }
        return true;
    }

    private ActivityPrivacyModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (CameraLoadingView) objArr[2], (View) objArr[3], (CheckBox) objArr[1], (TextView) objArr[4], (TextView) objArr[5]);
        this.f28891o = -1L;
        this.f28880a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28890k = constraintLayout;
        constraintLayout.setTag(null);
        this.f28882c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
