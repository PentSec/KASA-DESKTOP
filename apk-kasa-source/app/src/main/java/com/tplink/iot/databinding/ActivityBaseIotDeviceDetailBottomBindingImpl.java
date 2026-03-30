package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseIotDeviceDetailBottomBindingImpl extends ActivityBaseIotDeviceDetailBottomBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25762w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25763x;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f25764v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25763x = sparseIntArray;
        sparseIntArray.put(R.id.fl_bottom_ext, 7);
        sparseIntArray.put(R.id.divider_line, 8);
        sparseIntArray.put(R.id.arrow_share, 9);
        sparseIntArray.put(R.id.arrow_help, 10);
        sparseIntArray.put(R.id.view_white_stub, 11);
    }

    public ActivityBaseIotDeviceDetailBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f25762w, f25763x));
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 32;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 16;
        }
        return true;
    }

    private boolean j(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 8;
        }
        return true;
    }

    private boolean l(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 2;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25764v |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBottomBinding
    public void d(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel) {
        this.f25761s = ioTDetailBaseViewModel;
        synchronized (this) {
            this.f25764v |= 64;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBottomBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f25760r = onClickListener;
        synchronized (this) {
            this.f25764v |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        float f12;
        boolean z11;
        String strValueOf;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        boolean zSafeUnbox3;
        boolean zSafeUnbox4;
        boolean zSafeUnbox5;
        synchronized (this) {
            j11 = this.f25764v;
            this.f25764v = 0L;
        }
        IoTDetailBaseViewModel ioTDetailBaseViewModel = this.f25761s;
        View.OnClickListener onClickListener = this.f25760r;
        float f13 = 0.0f;
        if ((383 & j11) != 0) {
            if ((j11 & 321) != 0) {
                LiveData<String> liveDataQ = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.Q() : null;
                updateLiveDataRegistration(0, liveDataQ);
                strValueOf = String.valueOf(liveDataQ != null ? liveDataQ.getValue() : null);
            } else {
                strValueOf = null;
            }
            if ((j11 & 322) != 0) {
                LiveData<Boolean> liveDataN0 = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.n0() : null;
                updateLiveDataRegistration(1, liveDataN0);
                zSafeUnbox4 = ViewDataBinding.safeUnbox(Boolean.valueOf(!ViewDataBinding.safeUnbox(liveDataN0 != null ? liveDataN0.getValue() : null)));
            } else {
                zSafeUnbox4 = false;
            }
            if ((j11 & 324) != 0) {
                LiveData<Boolean> liveDataQ0 = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.q0() : null;
                updateLiveDataRegistration(2, liveDataQ0);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(liveDataQ0 != null ? liveDataQ0.getValue() : null);
            } else {
                zSafeUnbox2 = false;
            }
            long j12 = j11 & 328;
            if (j12 != 0) {
                LiveData<Boolean> liveDataL0 = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.l0() : null;
                updateLiveDataRegistration(3, liveDataL0);
                boolean zSafeUnbox6 = ViewDataBinding.safeUnbox(liveDataL0 != null ? liveDataL0.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox6 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
                }
                f12 = zSafeUnbox6 ? 0.5f : 1.0f;
                zSafeUnbox5 = ViewDataBinding.safeUnbox(Boolean.valueOf(true ^ zSafeUnbox6));
            } else {
                f12 = 0.0f;
                zSafeUnbox5 = false;
            }
            long j13 = j11 & 336;
            if (j13 != 0) {
                LiveData<Boolean> liveDataF0 = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.f0() : null;
                updateLiveDataRegistration(4, liveDataF0);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataF0 != null ? liveDataF0.getValue() : null);
                if (j13 != 0) {
                    j11 |= zSafeUnbox ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                f13 = zSafeUnbox ? 1.0f : 0.5f;
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 352) != 0) {
                LiveData<Boolean> liveDataD0 = ioTDetailBaseViewModel != null ? ioTDetailBaseViewModel.d0() : null;
                updateLiveDataRegistration(5, liveDataD0);
                f11 = f13;
                boolean z12 = zSafeUnbox5;
                zSafeUnbox3 = ViewDataBinding.safeUnbox(liveDataD0 != null ? liveDataD0.getValue() : null);
                z11 = z12;
            } else {
                z11 = zSafeUnbox5;
                f11 = f13;
                zSafeUnbox3 = false;
            }
        } else {
            f11 = 0.0f;
            f12 = 0.0f;
            z11 = false;
            strValueOf = null;
            zSafeUnbox = false;
            zSafeUnbox2 = false;
            zSafeUnbox3 = false;
            zSafeUnbox4 = false;
        }
        long j14 = 384 & j11;
        if ((j11 & 352) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f25751d, zSafeUnbox3);
        }
        if ((336 & j11) != 0) {
            this.f25751d.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f25756k.setAlpha(f11);
            }
        }
        if ((328 & j11) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f25753f.setAlpha(f12);
            }
            this.f25753f.setEnabled(z11);
        }
        if (j14 != 0) {
            this.f25753f.setOnClickListener(onClickListener);
            this.f25754g.setOnClickListener(onClickListener);
            this.f25755i.setOnClickListener(onClickListener);
        }
        if ((322 & j11) != 0) {
            b.k(this.f25753f, zSafeUnbox4);
        }
        if ((324 & j11) != 0) {
            b.k(this.f25756k, zSafeUnbox2);
        }
        if ((j11 & 321) != 0) {
            TextViewBindingAdapter.setText(this.f25758p, strValueOf);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25764v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25764v = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return m((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return j((LiveData) obj, i12);
        }
        if (i11 == 4) {
            return i((LiveData) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((IoTDetailBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityBaseIotDeviceDetailBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[10], (ImageView) objArr[9], (View) objArr[8], (TPSwitchCompat) objArr[3], (FrameLayout) objArr[7], (RelativeLayout) objArr[4], (RelativeLayout) objArr[6], (ImageView) objArr[1], (RelativeLayout) objArr[2], (ContentScrollView) objArr[0], (TextView) objArr[5], (View) objArr[11]);
        this.f25764v = -1L;
        this.f25751d.setTag(null);
        this.f25753f.setTag(null);
        this.f25754g.setTag(null);
        this.f25755i.setTag(null);
        this.f25756k.setTag(null);
        this.f25757o.setTag(null);
        this.f25758p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
