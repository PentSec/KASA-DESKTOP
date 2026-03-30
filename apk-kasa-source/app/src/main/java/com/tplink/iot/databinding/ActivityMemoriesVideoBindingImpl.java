package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMemoriesVideoBindingImpl extends ActivityMemoriesVideoBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28283p;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f28284k;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        f28282o = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"dialog_memory_bottom_operation"}, new int[]{3}, new int[]{R.layout.dialog_memory_bottom_operation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28283p = sparseIntArray;
        sparseIntArray.put(R.id.video_play_layout, 4);
        sparseIntArray.put(R.id.video_play_time, 5);
    }

    public ActivityMemoriesVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28282o, f28283p));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28284k |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28284k |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28284k |= 8;
        }
        return true;
    }

    private boolean m(DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28284k |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x008c A[PHI: r2
  0x008c: PHI (r2v2 long) = (r2v1 long), (r2v7 long) binds: [B:39:0x006a, B:52:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityMemoriesVideoBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesVideoBinding
    public void f(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f28281i = memoriesViewModel;
        synchronized (this) {
            this.f28284k |= 16;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesVideoBinding
    public void h(@Nullable f fVar) {
        this.f28280g = fVar;
        synchronized (this) {
            this.f28284k |= 32;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f28284k != 0) {
                return true;
            }
            return this.f28279f.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28284k = 64L;
        }
        this.f28279f.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return m((DialogMemoryBottomOperationBinding) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return l((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f28279f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            f((MemoriesViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            h((f) obj);
        }
        return true;
    }

    private ActivityMemoriesVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (CameraLoadingView) objArr[2], (ConstraintLayout) objArr[0], (View) objArr[1], (FrameLayout) objArr[4], (TextView) objArr[5], (DialogMemoryBottomOperationBinding) objArr[3]);
        this.f28284k = -1L;
        this.f28274a.setTag(null);
        this.f28275b.setTag(null);
        this.f28276c.setTag(null);
        setContainedBinding(this.f28279f);
        setRootTag(view);
        invalidateAll();
    }
}
