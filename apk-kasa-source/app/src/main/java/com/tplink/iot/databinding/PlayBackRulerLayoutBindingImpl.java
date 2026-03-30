package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class PlayBackRulerLayoutBindingImpl extends PlayBackRulerLayoutBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38590g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38591i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38593f;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(2);
        f38590g = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"play_back_time_ruler"}, new int[]{1}, new int[]{R.layout.play_back_time_ruler});
        f38591i = null;
    }

    public PlayBackRulerLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f38590g, f38591i));
    }

    private boolean h(PlayBackTimeRulerBinding playBackTimeRulerBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38593f |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.PlayBackRulerLayoutBinding
    public void d(@Nullable f fVar) {
        this.f38588c = fVar;
        synchronized (this) {
            this.f38593f |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.PlayBackRulerLayoutBinding
    public void e(@Nullable TimeAxisLayout.b bVar) {
        this.f38589d = bVar;
        synchronized (this) {
            this.f38593f |= 4;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f38593f;
            this.f38593f = 0L;
        }
        f fVar = this.f38588c;
        TimeAxisLayout.b bVar = this.f38589d;
        PlayBackControlViewModel playBackControlViewModel = this.f38587b;
        long j12 = 18 & j11;
        long j13 = 20 & j11;
        long j14 = j11 & 24;
        if (j12 != 0) {
            this.f38586a.d(fVar);
        }
        if (j14 != 0) {
            this.f38586a.f(playBackControlViewModel);
        }
        if (j13 != 0) {
            this.f38586a.e(bVar);
        }
        ViewDataBinding.executeBindingsOn(this.f38586a);
    }

    @Override // com.tplink.iot.databinding.PlayBackRulerLayoutBinding
    public void f(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f38587b = playBackControlViewModel;
        synchronized (this) {
            this.f38593f |= 8;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f38593f != 0) {
                return true;
            }
            return this.f38586a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38593f = 16L;
        }
        this.f38586a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return h((PlayBackTimeRulerBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f38586a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else if (208 == i11) {
            e((TimeAxisLayout.b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            f((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private PlayBackRulerLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (PlayBackTimeRulerBinding) objArr[1]);
        this.f38593f = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38592e = relativeLayout;
        relativeLayout.setTag(null);
        setContainedBinding(this.f38586a);
        setRootTag(view);
        invalidateAll();
    }
}
