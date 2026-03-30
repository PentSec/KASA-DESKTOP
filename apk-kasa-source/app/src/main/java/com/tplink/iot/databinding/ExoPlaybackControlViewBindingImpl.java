package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ExoPlaybackControlViewBindingImpl extends ExoPlaybackControlViewBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31043y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31044z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final DialogMemorySlideOperationBinding f31045s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f31046v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31047w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f31048x;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(13);
        f31043y = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"dialog_memory_slide_operation"}, new int[]{6}, new int[]{R.layout.dialog_memory_slide_operation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31044z = sparseIntArray;
        sparseIntArray.put(R.id.exo_controller, 7);
        sparseIntArray.put(R.id.videoControlBarLayout, 8);
        sparseIntArray.put(R.id.exo_play, 9);
        sparseIntArray.put(R.id.exo_pause, 10);
        sparseIntArray.put(R.id.exo_position, 11);
        sparseIntArray.put(R.id.exo_progress, 12);
    }

    public ExoPlaybackControlViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f31043y, f31044z));
    }

    private boolean f(ObservableField<CharSequence> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31048x |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31048x |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f31041q;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.ExoPlaybackControlViewBinding
    public void d(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f31042r = memoriesViewModel;
        synchronized (this) {
            this.f31048x |= 4;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ExoPlaybackControlViewBinding
    public void e(@Nullable f fVar) {
        this.f31041q = fVar;
        synchronized (this) {
            this.f31048x |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0082  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ExoPlaybackControlViewBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f31048x != 0) {
                return true;
            }
            return this.f31045s.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31048x = 16L;
        }
        this.f31045s.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f31045s.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 == i11) {
            d((MemoriesViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            e((f) obj);
        }
        return true;
    }

    private ExoPlaybackControlViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[2], (RelativeLayout) objArr[7], (LinearLayout) objArr[0], (TextView) objArr[5], (ImageView) objArr[10], (ImageView) objArr[9], (TextView) objArr[11], (DefaultTimeBar) objArr[12], (RelativeLayout) objArr[4], (RelativeLayout) objArr[1], (RelativeLayout) objArr[8]);
        this.f31048x = -1L;
        this.f31030a.setTag(null);
        this.f31032c.setTag(null);
        this.f31033d.setTag(null);
        DialogMemorySlideOperationBinding dialogMemorySlideOperationBinding = (DialogMemorySlideOperationBinding) objArr[6];
        this.f31045s = dialogMemorySlideOperationBinding;
        setContainedBinding(dialogMemorySlideOperationBinding);
        TextView textView = (TextView) objArr[3];
        this.f31046v = textView;
        textView.setTag(null);
        this.f31038k.setTag(null);
        this.f31039o.setTag(null);
        setRootTag(view);
        this.f31047w = new a(this, 1);
        invalidateAll();
    }
}
