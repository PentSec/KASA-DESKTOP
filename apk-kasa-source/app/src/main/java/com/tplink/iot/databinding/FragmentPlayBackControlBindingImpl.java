package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.PlaybackMainViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import r00.b;
import r00.c;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPlayBackControlBindingImpl extends FragmentPlayBackControlBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33750w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33751s;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(7);
        f33749v = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"play_back_top_bar", "play_back_ruler_layout", "play_back_date_selector"}, new int[]{4, 5, 6}, new int[]{R.layout.play_back_top_bar, R.layout.play_back_ruler_layout, R.layout.play_back_date_selector});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33750w = sparseIntArray;
        sparseIntArray.put(R.id.snapshot_list, 2);
        sparseIntArray.put(R.id.record_type_hint, 3);
    }

    public FragmentPlayBackControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33749v, f33750w));
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 8;
        }
        return true;
    }

    private boolean m(PlayBackDateSelectorBinding playBackDateSelectorBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 128;
        }
        return true;
    }

    private boolean o(PlayBackRulerLayoutBinding playBackRulerLayoutBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 1;
        }
        return true;
    }

    private boolean p(PlayBackTopBarBinding playBackTopBarBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 32;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 4;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 16;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 2;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33751s |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void d(@Nullable PlaybackMainViewModel playbackMainViewModel) {
        this.f33746p = playbackMainViewModel;
        synchronized (this) {
            this.f33751s |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.mainViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void e(@Nullable b bVar) {
        this.f33744k = bVar;
        synchronized (this) {
            this.f33751s |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.monthDateClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00f5 A[PHI: r2
  0x00f5: PHI (r2v10 long) = (r2v9 long), (r2v13 long) binds: [B:58:0x00ce, B:71:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentPlayBackControlBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void f(@Nullable c cVar) {
        this.f33748r = cVar;
        synchronized (this) {
            this.f33751s |= 256;
        }
        notifyPropertyChanged(BR.monthSelectedListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void h(@Nullable f fVar) {
        this.f33743i = fVar;
        synchronized (this) {
            this.f33751s |= 512;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f33751s != 0) {
                return true;
            }
            return this.f33739d.hasPendingBindings() || this.f33738c.hasPendingBindings() || this.f33737b.hasPendingBindings();
        }
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void i(@Nullable TimeAxisLayout.b bVar) {
        this.f33747q = bVar;
        synchronized (this) {
            this.f33751s |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.timeChangedListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33751s = 16384L;
        }
        this.f33739d.invalidateAll();
        this.f33738c.invalidateAll();
        this.f33737b.invalidateAll();
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentPlayBackControlBinding
    public void j(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f33745o = playBackControlViewModel;
        synchronized (this) {
            this.f33751s |= 8192;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return o((PlayBackRulerLayoutBinding) obj, i12);
            case 1:
                return t((ObservableBoolean) obj, i12);
            case 2:
                return q((ObservableBoolean) obj, i12);
            case 3:
                return l((ObservableBoolean) obj, i12);
            case 4:
                return s((ObservableBoolean) obj, i12);
            case 5:
                return p((PlayBackTopBarBinding) obj, i12);
            case 6:
                return u((ObservableBoolean) obj, i12);
            case 7:
                return m((PlayBackDateSelectorBinding) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f33739d.setLifecycleOwner(lifecycleOwner);
        this.f33738c.setLifecycleOwner(lifecycleOwner);
        this.f33737b.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (144 == i11) {
            f((c) obj);
        } else if (163 == i11) {
            h((f) obj);
        } else if (143 == i11) {
            e((b) obj);
        } else if (132 == i11) {
            d((PlaybackMainViewModel) obj);
        } else if (208 == i11) {
            i((TimeAxisLayout.b) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            j((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private FragmentPlayBackControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (CameraLoadingView) objArr[1], (PlayBackDateSelectorBinding) objArr[6], (PlayBackRulerLayoutBinding) objArr[5], (PlayBackTopBarBinding) objArr[4], (View) objArr[3], (RelativeLayout) objArr[0], (View) objArr[2]);
        this.f33751s = -1L;
        this.f33736a.setTag(null);
        setContainedBinding(this.f33737b);
        setContainedBinding(this.f33738c);
        setContainedBinding(this.f33739d);
        this.f33741f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
