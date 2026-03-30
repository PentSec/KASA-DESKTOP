package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraMenuButtonDayNightModeBindingImpl extends LayoutCameraMenuButtonDayNightModeBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36934p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36935q = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36936k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36937o;

    public LayoutCameraMenuButtonDayNightModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36934p, f36935q));
    }

    private boolean d(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 16;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 2;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 8;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36937o |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        float f11;
        synchronized (this) {
            j11 = this.f36937o;
            this.f36937o = 0L;
        }
        ObservableBoolean observableBoolean = this.f36930e;
        ObservableBoolean observableBoolean2 = this.f36932g;
        ObservableBoolean observableBoolean3 = this.f36933i;
        ObservableBoolean observableBoolean4 = this.f36929d;
        MutableLiveData<Boolean> mutableLiveData = this.f36928c;
        ObservableBoolean observableBoolean5 = this.f36931f;
        long j12 = j11 & 95;
        if (j12 != 0) {
            z11 = !(observableBoolean2 != null ? observableBoolean2.get() : false);
            if (j12 != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
        } else {
            z11 = false;
        }
        boolean z16 = ((j11 & 96) == 0 || observableBoolean5 == null) ? false : observableBoolean5.get();
        if ((j11 & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) != 0) {
            z12 = !(observableBoolean3 != null ? observableBoolean3.get() : false);
        } else {
            z12 = false;
        }
        long j13 = j11 & 95;
        if (j13 != 0) {
            if (!z11) {
                z12 = false;
            }
            if (j13 != 0) {
                j11 = z12 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
        } else {
            z12 = false;
        }
        boolean z17 = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == 0 || observableBoolean4 == null) ? false : observableBoolean4.get();
        long j14 = j11 & 95;
        if (j14 != 0) {
            if (!z12) {
                z17 = false;
            }
            if (j14 != 0) {
                j11 = z17 ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : j11 | 512;
            }
            if ((j11 & 79) != 0) {
                j11 = z17 ? j11 | 16384 : j11 | 8192;
            }
        } else {
            z17 = false;
        }
        if ((j11 & 16384) != 0) {
            z13 = observableBoolean != null ? observableBoolean.get() : false;
            z14 = !z13;
        } else {
            z13 = false;
            z14 = false;
        }
        if ((PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID & j11) != 0) {
            z15 = !ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            z15 = false;
        }
        long j15 = j11 & 95;
        if (j15 != 0) {
            if (!z17) {
                z15 = false;
            }
            if (j15 != 0) {
                j11 = z15 ? j11 | 256 : j11 | 128;
            }
        } else {
            z15 = false;
        }
        boolean z18 = ((j11 & 79) == 0 || !z17) ? false : z14;
        if ((j11 & 256) != 0) {
            if (observableBoolean != null) {
                z13 = observableBoolean.get();
            }
            z14 = !z13;
        }
        long j16 = j11 & 95;
        if (j16 != 0) {
            boolean z19 = z15 ? z14 : false;
            if (j16 != 0) {
                j11 |= z19 ? PlaybackStateCompat.ACTION_SET_REPEAT_MODE : PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
            f11 = z19 ? 1.0f : 0.4f;
        } else {
            f11 = 0.0f;
        }
        if ((j11 & 95) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36926a.setAlpha(f11);
            this.f36927b.setAlpha(f11);
        }
        if ((j11 & 79) != 0) {
            this.f36926a.setEnabled(z18);
            this.f36927b.setEnabled(z18);
        }
        if ((j11 & 96) != 0) {
            b.f0(this.f36936k, z16);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36937o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36937o = 64L;
        }
        requestRebind();
    }

    public void l(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(4, mutableLiveData);
        this.f36928c = mutableLiveData;
        synchronized (this) {
            this.f36937o |= 16;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    public void m(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36932g = observableBoolean;
        synchronized (this) {
            this.f36937o |= 2;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    public void o(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36933i = observableBoolean;
        synchronized (this) {
            this.f36937o |= 4;
        }
        notifyPropertyChanged(95);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return d((MutableLiveData) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36930e = observableBoolean;
        synchronized (this) {
            this.f36937o |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f36929d = observableBoolean;
        synchronized (this) {
            this.f36937o |= 8;
        }
        notifyPropertyChanged(BR.playProperly);
        super.requestRebind();
    }

    public void s(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f36931f = observableBoolean;
        synchronized (this) {
            this.f36937o |= 32;
        }
        notifyPropertyChanged(BR.visible);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            p((ObservableBoolean) obj);
        } else if (69 == i11) {
            m((ObservableBoolean) obj);
        } else if (95 == i11) {
            o((ObservableBoolean) obj);
        } else if (158 == i11) {
            q((ObservableBoolean) obj);
        } else if (38 == i11) {
            l((MutableLiveData) obj);
        } else {
            if (224 != i11) {
                return false;
            }
            s((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutCameraMenuButtonDayNightModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[2], (TextView) objArr[1]);
        this.f36937o = -1L;
        this.f36926a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36936k = linearLayout;
        linearLayout.setTag(null);
        this.f36927b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
