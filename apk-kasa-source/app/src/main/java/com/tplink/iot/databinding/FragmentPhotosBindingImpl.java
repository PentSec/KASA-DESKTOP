package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPhotosBindingImpl extends FragmentPhotosBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33733w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f33734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33735s;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        f33732v = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"dialog_memory_bottom_operation", "dialog_memory_bottom_download_operation"}, new int[]{5, 6}, new int[]{R.layout.dialog_memory_bottom_operation, R.layout.dialog_memory_bottom_download_operation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33733w = sparseIntArray;
        sparseIntArray.put(R.id.no_record_found_iv, 7);
        sparseIntArray.put(R.id.anchor, 8);
    }

    public FragmentPhotosBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33732v, f33733w));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 4;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 16;
        }
        return true;
    }

    private boolean m(DialogMemoryBottomOperationBinding dialogMemoryBottomOperationBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 32;
        }
        return true;
    }

    private boolean o(DialogMemoryBottomDownloadOperationBinding dialogMemoryBottomDownloadOperationBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33735s |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f33729o;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentPhotosBinding
    public void d(@Nullable MemoryDownloadViewModel memoryDownloadViewModel) {
        this.f33731q = memoryDownloadViewModel;
        synchronized (this) {
            this.f33735s |= 256;
        }
        notifyPropertyChanged(44);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPhotosBinding
    public void e(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f33730p = memoriesViewModel;
        synchronized (this) {
            this.f33735s |= 64;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9 A[PHI: r2
  0x00a9: PHI (r2v10 long) = (r2v9 long), (r2v11 long) binds: [B:45:0x0086, B:58:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd A[PHI: r2
  0x00dd: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:63:0x00b8, B:76:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentPhotosBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentPhotosBinding
    public void f(@Nullable f fVar) {
        this.f33729o = fVar;
        synchronized (this) {
            this.f33735s |= 128;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f33735s != 0) {
                return true;
            }
            return this.f33727i.hasPendingBindings() || this.f33728k.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33735s = 512L;
        }
        this.f33727i.invalidateAll();
        this.f33728k.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return o((DialogMemoryBottomDownloadOperationBinding) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return m((DialogMemoryBottomOperationBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33727i.setLifecycleOwner(lifecycleOwner);
        this.f33728k.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            e((MemoriesViewModel) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else {
            if (44 != i11) {
                return false;
            }
            d((MemoryDownloadViewModel) obj);
        }
        return true;
    }

    private FragmentPhotosBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (View) objArr[8], (RelativeLayout) objArr[2], (CollapsingToolbarLayout) objArr[0], (RecyclerView) objArr[1], (CameraLoadingView) objArr[4], (ImageView) objArr[7], (LinearLayout) objArr[3], (DialogMemoryBottomOperationBinding) objArr[5], (DialogMemoryBottomDownloadOperationBinding) objArr[6]);
        this.f33735s = -1L;
        this.f33721b.setTag(null);
        this.f33722c.setTag(null);
        this.f33723d.setTag(null);
        this.f33724e.setTag(null);
        this.f33726g.setTag(null);
        setContainedBinding(this.f33727i);
        setContainedBinding(this.f33728k);
        setRootTag(view);
        this.f33734r = new a(this, 1);
        invalidateAll();
    }
}
