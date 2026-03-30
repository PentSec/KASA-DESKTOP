package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraPreviewBindingImpl extends FragmentCameraPreviewBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31823r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31824s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f31826q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31824s = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.refresh_container, 4);
        sparseIntArray.put(R.id.nested_scroll, 5);
        sparseIntArray.put(R.id.recyclerView, 6);
    }

    public FragmentCameraPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f31823r, f31824s));
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31826q |= 2;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31826q |= 4;
        }
        return true;
    }

    private boolean l(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31826q |= 8;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31826q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCameraPreviewBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        this.f31822o = mutableLiveData;
    }

    @Override // com.tplink.iot.databinding.FragmentCameraPreviewBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(2, mutableLiveData);
        this.f31819g = mutableLiveData;
        synchronized (this) {
            this.f31826q |= 4;
        }
        notifyPropertyChanged(75);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f31826q;
            this.f31826q = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f31819g;
        long j12 = j11 & 20;
        if (j12 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        if (j12 != 0) {
            b.f0(this.f31813a, zSafeUnbox);
            b.f0(this.f31814b, zSafeUnbox);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentCameraPreviewBinding
    public void f(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        this.f31820i = mutableLiveData;
    }

    @Override // com.tplink.iot.databinding.FragmentCameraPreviewBinding
    public void h(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        this.f31821k = mutableLiveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31826q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31826q = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return m((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return l((MutableLiveData) obj, i12);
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

    private FragmentCameraPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[2], (ImageView) objArr[1], (NestedScrollView) objArr[5], (RecyclerView) objArr[6], (PullToRefreshContainer) objArr[4], (TextView) objArr[3]);
        this.f31826q = -1L;
        this.f31813a.setTag(null);
        this.f31814b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31825p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
