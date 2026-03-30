package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLdcSettingBindingImpl extends ActivityLdcSettingBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27971p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27972q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27973i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ImageView f27974k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f27975o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27972q = sparseIntArray;
        sparseIntArray.put(R.id.ldc_mode_item_bg, 4);
        sparseIntArray.put(R.id.textView8, 5);
        sparseIntArray.put(R.id.textView9, 6);
    }

    public ActivityLdcSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27971p, f27972q));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27975o |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27975o |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27975o |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityLdcSettingBinding
    public void d(@Nullable LdcSettingViewModel ldcSettingViewModel) {
        this.f27969f = ldcSettingViewModel;
        synchronized (this) {
            this.f27975o |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean zSafeUnbox;
        Drawable drawable;
        synchronized (this) {
            j11 = this.f27975o;
            this.f27975o = 0L;
        }
        LdcSettingViewModel ldcSettingViewModel = this.f27969f;
        Drawable drawable2 = null;
        if ((30 & j11) != 0) {
            long j12 = j11 & 26;
            if (j12 != 0) {
                LiveData<?> liveData = ldcSettingViewModel != null ? ldcSettingViewModel.f60080a : null;
                updateLiveDataRegistration(1, liveData);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox ? 64L : 32L;
                }
                drawable = AppCompatResources.getDrawable(this.f27974k.getContext(), zSafeUnbox ? R.drawable.ldc_on : R.drawable.ldc_off);
            } else {
                zSafeUnbox = false;
                drawable = null;
            }
            if ((j11 & 28) != 0) {
                ObservableBoolean observableBoolean = ldcSettingViewModel != null ? ldcSettingViewModel.f60081b : null;
                updateRegistration(2, observableBoolean);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
            }
            drawable2 = drawable;
            z11 = zSafeUnbox;
            zSafeUnbox = zSafeUnbox;
        } else {
            z11 = false;
        }
        if ((26 & j11) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f27965b, zSafeUnbox);
            ImageViewBindingAdapter.setImageDrawable(this.f27974k, drawable2);
        }
        if ((j11 & 28) != 0) {
            b.V(this.f27966c, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27975o != 0;
        }
    }

    public void i(@Nullable LiveData<Boolean> liveData) {
        this.f27970g = liveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27975o = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            i((LiveData) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            d((LdcSettingViewModel) obj);
        }
        return true;
    }

    private ActivityLdcSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (View) objArr[4], (CheckBox) objArr[1], (CameraLoadingView) objArr[3], (TextView) objArr[5], (TextView) objArr[6]);
        this.f27975o = -1L;
        this.f27965b.setTag(null);
        this.f27966c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27973i = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f27974k = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
