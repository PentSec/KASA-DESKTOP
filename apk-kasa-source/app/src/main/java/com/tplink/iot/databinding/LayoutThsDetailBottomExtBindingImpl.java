package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutThsDetailBottomExtBindingImpl extends LayoutThsDetailBottomExtBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38223f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38224g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f38225e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38224g = sparseIntArray;
        sparseIntArray.put(R.id.arrow_smart_scene, 1);
    }

    public LayoutThsDetailBottomExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f38223f, f38224g));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38225e |= 1;
        }
        return true;
    }

    public void e(@Nullable THSDetailViewModel tHSDetailViewModel) {
        this.f38222d = tHSDetailViewModel;
        synchronized (this) {
            this.f38225e |= 2;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f38225e;
            this.f38225e = 0L;
        }
        THSDetailViewModel tHSDetailViewModel = this.f38222d;
        View.OnClickListener onClickListener = this.f38221c;
        long j12 = j11 & 11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataV0 = tHSDetailViewModel != null ? tHSDetailViewModel.V0() : null;
            updateLiveDataRegistration(0, liveDataV0);
            zSafeUnbox = ViewDataBinding.safeUnbox(liveDataV0 != null ? liveDataV0.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 32L : 16L;
            }
            f11 = zSafeUnbox ? 1.0f : 0.5f;
        } else {
            f11 = 0.0f;
        }
        long j13 = 12 & j11;
        if ((j11 & 11) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f38220b.setAlpha(f11);
            }
            this.f38220b.setEnabled(zSafeUnbox);
        }
        if (j13 != 0) {
            this.f38220b.setOnClickListener(onClickListener);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f38221c = onClickListener;
        synchronized (this) {
            this.f38225e |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38225e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38225e = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            e((THSDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutThsDetailBottomExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[1], (RelativeLayout) objArr[0]);
        this.f38225e = -1L;
        this.f38220b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
