package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.play.EasyViewPager;
import com.tplink.kasa_android.R;
import net.lucode.hackware.magicindicator.MagicIndicator;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentOperationShellBindingImpl extends FragmentOperationShellBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33644o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33645p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33646i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33647k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33645p = sparseIntArray;
        sparseIntArray.put(R.id.back_tv, 2);
        sparseIntArray.put(R.id.guideline_1, 3);
        sparseIntArray.put(R.id.guideline_2, 4);
        sparseIntArray.put(R.id.magic_indicator, 5);
        sparseIntArray.put(R.id.view_pager, 6);
    }

    public FragmentOperationShellBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33644o, f33645p));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33647k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentOperationShellBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f33643g = mutableLiveData;
        synchronized (this) {
            this.f33647k |= 1;
        }
        notifyPropertyChanged(BR.rightBtnVisible);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f33647k;
            this.f33647k = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f33643g;
        long j12 = j11 & 3;
        if (j12 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        if (j12 != 0) {
            b.f0(this.f33641e, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33647k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33647k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (175 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private FragmentOperationShellBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[2], (Guideline) objArr[3], (Guideline) objArr[4], (MagicIndicator) objArr[5], (ImageView) objArr[1], (EasyViewPager) objArr[6]);
        this.f33647k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33646i = constraintLayout;
        constraintLayout.setTag(null);
        this.f33641e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
