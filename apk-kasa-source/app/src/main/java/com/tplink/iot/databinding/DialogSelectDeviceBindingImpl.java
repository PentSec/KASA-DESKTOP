package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class DialogSelectDeviceBindingImpl extends DialogSelectDeviceBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31000k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31001o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31002g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31003i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31001o = sparseIntArray;
        sparseIntArray.put(R.id.select_all_btn, 2);
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.top_divider, 4);
        sparseIntArray.put(R.id.recycler_view, 5);
    }

    public DialogSelectDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31000k, f31001o));
    }

    private boolean e(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31003i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogSelectDeviceBinding
    public void d(@Nullable SelectDeviceViewModel selectDeviceViewModel) {
        this.f30999f = selectDeviceViewModel;
        synchronized (this) {
            this.f31003i |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        String strY;
        synchronized (this) {
            j11 = this.f31003i;
            this.f31003i = 0L;
        }
        SelectDeviceViewModel selectDeviceViewModel = this.f30999f;
        long j12 = j11 & 7;
        if (j12 != 0) {
            MutableLiveData<Integer> mutableLiveDataD = selectDeviceViewModel != null ? selectDeviceViewModel.D() : null;
            updateLiveDataRegistration(0, mutableLiveDataD);
            int iSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataD != null ? mutableLiveDataD.getValue() : null);
            z = iSafeUnbox > 32;
            if (j12 != 0) {
                j11 |= z ? 16L : 8L;
            }
            strY = selectDeviceViewModel != null ? selectDeviceViewModel.y(iSafeUnbox) : null;
            f11 = z ? 0.4f : 1.0f;
        } else {
            f11 = 0.0f;
            strY = null;
        }
        if ((j11 & 7) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f30994a.setAlpha(f11);
            }
            TextViewBindingAdapter.setText(this.f30994a, strY);
            b.d(this.f30994a, Boolean.valueOf(z), null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31003i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31003i = 4L;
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
        if (221 != i11) {
            return false;
        }
        d((SelectDeviceViewModel) obj);
        return true;
    }

    private DialogSelectDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[1], (RecyclerView) objArr[5], (TextView) objArr[2], (TextView) objArr[3], (View) objArr[4]);
        this.f31003i = -1L;
        this.f30994a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31002g = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
