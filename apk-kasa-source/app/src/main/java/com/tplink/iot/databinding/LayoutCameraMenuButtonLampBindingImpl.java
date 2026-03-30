package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraMenuButtonLampBindingImpl extends LayoutCameraMenuButtonLampBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36946p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36947q = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36948k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f36949o;

    public LayoutCameraMenuButtonLampBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f36946p, f36947q));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 16;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 4;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 64;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36949o |= 32;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuButtonLampBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(6, observableBoolean);
        this.f36942e = observableBoolean;
        synchronized (this) {
            this.f36949o |= 64;
        }
        notifyPropertyChanged(BR.visible);
        super.requestRebind();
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
            j11 = this.f36949o;
            this.f36949o = 0L;
        }
        ObservableBoolean observableBoolean = this.f36941d;
        ObservableBoolean observableBoolean2 = this.f36944g;
        ObservableBoolean observableBoolean3 = this.f36945i;
        ObservableBoolean observableBoolean4 = this.f36940c;
        MutableLiveData<Boolean> mutableLiveData = this.f36939b;
        ObservableBoolean observableBoolean5 = this.f36942e;
        long j12 = j11 & 159;
        if (j12 != 0) {
            z11 = !(observableBoolean2 != null ? observableBoolean2.get() : false);
            if (j12 != 0) {
                j11 = z11 ? j11 | 8192 : j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
        } else {
            z11 = false;
        }
        boolean z16 = ((j11 & 192) == 0 || observableBoolean5 == null) ? false : observableBoolean5.get();
        if ((j11 & 8192) != 0) {
            z12 = !(observableBoolean3 != null ? observableBoolean3.get() : false);
        } else {
            z12 = false;
        }
        long j13 = j11 & 159;
        if (j13 != 0) {
            if (!z11) {
                z12 = false;
            }
            if (j13 != 0) {
                j11 = z12 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_URI : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
        } else {
            z12 = false;
        }
        boolean z17 = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_URI) == 0 || observableBoolean4 == null) ? false : observableBoolean4.get();
        long j14 = j11 & 159;
        if (j14 != 0) {
            if (!z12) {
                z17 = false;
            }
            if (j14 != 0) {
                j11 = z17 ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            if ((j11 & 143) != 0) {
                j11 = z17 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : j11 | 16384;
            }
        } else {
            z17 = false;
        }
        if ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0) {
            z13 = observableBoolean != null ? observableBoolean.get() : false;
            z14 = !z13;
        } else {
            z13 = false;
            z14 = false;
        }
        if ((PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH & j11) != 0) {
            z15 = !ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            z15 = false;
        }
        long j15 = j11 & 159;
        if (j15 != 0) {
            if (!z17) {
                z15 = false;
            }
            if (j15 != 0) {
                j11 = z15 ? j11 | 512 : j11 | 256;
            }
        } else {
            z15 = false;
        }
        boolean z18 = ((j11 & 143) == 0 || !z17) ? false : z14;
        if ((j11 & 512) != 0) {
            if (observableBoolean != null) {
                z13 = observableBoolean.get();
            }
            z14 = !z13;
        }
        long j16 = j11 & 159;
        if (j16 != 0) {
            boolean z19 = z15 ? z14 : false;
            if (j16 != 0) {
                j11 |= z19 ? PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            }
            f11 = z19 ? 1.0f : 0.4f;
        } else {
            f11 = 0.0f;
        }
        if ((j11 & 159) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36938a.setAlpha(f11);
        }
        if ((j11 & 143) != 0) {
            this.f36938a.setEnabled(z18);
        }
        if ((j11 & 192) != 0) {
            b.f0(this.f36938a, z16);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36949o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36949o = 128L;
        }
        requestRebind();
    }

    public void o(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(4, mutableLiveData);
        this.f36939b = mutableLiveData;
        synchronized (this) {
            this.f36949o |= 16;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return i((ObservableBoolean) obj, i12);
            case 1:
                return f((ObservableBoolean) obj, i12);
            case 2:
                return h((ObservableBoolean) obj, i12);
            case 3:
                return j((ObservableBoolean) obj, i12);
            case 4:
                return e((MutableLiveData) obj, i12);
            case 5:
                return m((ObservableBoolean) obj, i12);
            case 6:
                return l((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36944g = observableBoolean;
        synchronized (this) {
            this.f36949o |= 2;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36945i = observableBoolean;
        synchronized (this) {
            this.f36949o |= 4;
        }
        notifyPropertyChanged(95);
        super.requestRebind();
    }

    public void s(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36941d = observableBoolean;
        synchronized (this) {
            this.f36949o |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            s((ObservableBoolean) obj);
        } else if (69 == i11) {
            p((ObservableBoolean) obj);
        } else if (95 == i11) {
            q((ObservableBoolean) obj);
        } else if (158 == i11) {
            t((ObservableBoolean) obj);
        } else if (38 == i11) {
            o((MutableLiveData) obj);
        } else if (225 == i11) {
            u((ObservableBoolean) obj);
        } else {
            if (224 != i11) {
                return false;
            }
            d((ObservableBoolean) obj);
        }
        return true;
    }

    public void t(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f36940c = observableBoolean;
        synchronized (this) {
            this.f36949o |= 8;
        }
        notifyPropertyChanged(BR.playProperly);
        super.requestRebind();
    }

    public void u(@Nullable ObservableBoolean observableBoolean) {
        this.f36943f = observableBoolean;
    }

    private LayoutCameraMenuButtonLampBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (ImageView) objArr[1]);
        this.f36949o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36948k = linearLayout;
        linearLayout.setTag(null);
        this.f36938a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
