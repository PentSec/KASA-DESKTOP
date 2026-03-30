package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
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
public class LayoutCameraMenuButtonBindingImpl extends LayoutCameraMenuButtonBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36922s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36923v = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36924q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36925r;

    public LayoutCameraMenuButtonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36922s, f36923v));
    }

    private boolean d(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 64;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 2;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 16;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 256;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 8;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 32;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 128;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36925r |= 4;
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
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z21;
        float f11;
        synchronized (this) {
            j11 = this.f36925r;
            this.f36925r = 0L;
        }
        ObservableBoolean observableBoolean = this.f36915e;
        ObservableBoolean observableBoolean2 = this.f36918i;
        ObservableBoolean observableBoolean3 = this.f36917g;
        ObservableBoolean observableBoolean4 = this.f36919k;
        ObservableBoolean observableBoolean5 = this.f36921p;
        ObservableBoolean observableBoolean6 = this.f36914d;
        MutableLiveData<Boolean> mutableLiveData = this.f36913c;
        ObservableBoolean observableBoolean7 = this.f36916f;
        ObservableBoolean observableBoolean8 = this.f36920o;
        if ((j11 & 627) != 0) {
            z11 = !(observableBoolean2 != null ? observableBoolean2.get() : false);
            if ((j11 & 611) != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : j11 | PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            }
            if ((j11 & 627) != 0) {
                j11 = z11 ? j11 | 33554432 : j11 | 16777216;
            }
        } else {
            z11 = false;
        }
        long j12 = j11 & 776;
        if (j12 != 0) {
            z12 = observableBoolean4 != null ? observableBoolean4.get() : false;
            if (j12 != 0) {
                j11 = z12 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : j11 | 16384;
            }
        } else {
            z12 = false;
        }
        long j13 = j11 & 644;
        if (j13 != 0) {
            z13 = observableBoolean7 != null ? observableBoolean7.get() : false;
            if (j13 != 0) {
                j11 = z13 ? j11 | 8192 : j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
        } else {
            z13 = false;
        }
        boolean z22 = ((j11 & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) == 0 || observableBoolean3 == null) ? false : observableBoolean3.get();
        if ((j11 & 33554432) != 0) {
            z14 = !(observableBoolean5 != null ? observableBoolean5.get() : false);
        } else {
            z14 = false;
        }
        boolean z23 = ((j11 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == 0 || observableBoolean6 == null) ? false : observableBoolean6.get();
        boolean z24 = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) == 0 || observableBoolean8 == null) ? false : observableBoolean8.get();
        if ((j11 & 644) == 0) {
            z22 = false;
        } else if (z13) {
            z22 = true;
        }
        if ((j11 & 776) == 0 || !z12) {
            z24 = false;
        }
        if ((j11 & 611) != 0) {
            z15 = z11 ? z23 : false;
            if ((j11 & 547) != 0) {
                j11 = z15 ? j11 | 134217728 : j11 | 67108864;
            }
            if ((j11 & 611) != 0) {
                j11 = z15 ? j11 | 2147483648L : j11 | 1073741824;
            }
        } else {
            z15 = false;
        }
        long j14 = j11 & 627;
        if (j14 != 0) {
            if (!z11) {
                z14 = false;
            }
            if (j14 != 0) {
                j11 = z14 ? j11 | 8589934592L : j11 | 4294967296L;
            }
        } else {
            z14 = false;
        }
        if ((j11 & 134217728) != 0) {
            z16 = observableBoolean != null ? observableBoolean.get() : false;
            z17 = !z16;
        } else {
            z16 = false;
            z17 = false;
        }
        if ((j11 & 8589934592L) != 0 && observableBoolean6 != null) {
            z23 = observableBoolean6.get();
        }
        if ((j11 & 2147483648L) != 0) {
            value = mutableLiveData != null ? mutableLiveData.getValue() : null;
            z18 = !ViewDataBinding.safeUnbox(value);
        } else {
            z18 = false;
        }
        if ((j11 & 547) != 0) {
            z19 = z15 ? z17 : false;
        } else {
            z19 = false;
        }
        long j15 = j11 & 611;
        if (j15 != 0) {
            z21 = z15 ? z18 : false;
            if (j15 != 0) {
                j11 |= z21 ? 8388608L : PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
            }
        } else {
            z21 = false;
        }
        long j16 = j11 & 627;
        if (j16 != 0) {
            if (!z14) {
                z23 = false;
            }
            if (j16 != 0) {
                j11 = z23 ? j11 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : j11 | PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if ((j11 & 563) != 0) {
                j11 |= z23 ? 536870912L : 268435456L;
            }
        } else {
            z23 = false;
        }
        if ((j11 & 545259520) != 0) {
            if (observableBoolean != null) {
                z16 = observableBoolean.get();
            }
            z17 = !z16;
        }
        if ((j11 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) != 0) {
            if (mutableLiveData != null) {
                value = mutableLiveData.getValue();
            }
            z18 = !ViewDataBinding.safeUnbox(value);
        }
        long j17 = j11 & 627;
        if (j17 != 0) {
            if (!z23) {
                z18 = false;
            }
            if (j17 != 0) {
                j11 = z18 ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
        } else {
            z18 = false;
        }
        long j18 = j11 & 611;
        float f12 = 1.0f;
        if (j18 != 0) {
            boolean z25 = z21 ? z17 : false;
            if (j18 != 0) {
                j11 |= z25 ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            f11 = z25 ? 1.0f : 0.4f;
        } else {
            f11 = 0.0f;
        }
        boolean z26 = ((j11 & 563) == 0 || !z23) ? false : z17;
        if ((j11 & PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) != 0) {
            if (observableBoolean != null) {
                z16 = observableBoolean.get();
            }
            z17 = !z16;
        }
        long j19 = j11 & 627;
        if (j19 != 0) {
            boolean z27 = z18 ? z17 : false;
            if (j19 != 0) {
                j11 |= z27 ? 34359738368L : 17179869184L;
            }
            if (!z27) {
                f12 = 0.4f;
            }
        } else {
            f12 = 0.0f;
        }
        if ((627 & j11) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36911a.setAlpha(f12);
        }
        if ((j11 & 563) != 0) {
            this.f36911a.setEnabled(z26);
        }
        if ((j11 & 644) != 0) {
            b.f0(this.f36911a, z22);
        }
        if ((j11 & 611) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36912b.setAlpha(f11);
        }
        if ((j11 & 547) != 0) {
            this.f36912b.setEnabled(z19);
        }
        if ((j11 & 776) != 0) {
            b.f0(this.f36912b, z24);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36925r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36925r = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableBoolean) obj, i12);
            case 1:
                return e((ObservableBoolean) obj, i12);
            case 2:
                return o((ObservableBoolean) obj, i12);
            case 3:
                return i((ObservableBoolean) obj, i12);
            case 4:
                return f((ObservableBoolean) obj, i12);
            case 5:
                return l((ObservableBoolean) obj, i12);
            case 6:
                return d((MutableLiveData) obj, i12);
            case 7:
                return m((ObservableBoolean) obj, i12);
            case 8:
                return h((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    public void p(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(6, mutableLiveData);
        this.f36913c = mutableLiveData;
        synchronized (this) {
            this.f36925r |= 64;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36918i = observableBoolean;
        synchronized (this) {
            this.f36925r |= 2;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    public void s(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(4, observableBoolean);
        this.f36921p = observableBoolean;
        synchronized (this) {
            this.f36925r |= 16;
        }
        notifyPropertyChanged(95);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            v((ObservableBoolean) obj);
        } else if (69 == i11) {
            q((ObservableBoolean) obj);
        } else if (226 == i11) {
            y((ObservableBoolean) obj);
        } else if (109 == i11) {
            u((ObservableBoolean) obj);
        } else if (95 == i11) {
            s((ObservableBoolean) obj);
        } else if (158 == i11) {
            w((ObservableBoolean) obj);
        } else if (38 == i11) {
            p((MutableLiveData) obj);
        } else if (224 == i11) {
            x((ObservableBoolean) obj);
        } else {
            if (104 != i11) {
                return false;
            }
            t((ObservableBoolean) obj);
        }
        return true;
    }

    public void t(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(8, observableBoolean);
        this.f36920o = observableBoolean;
        synchronized (this) {
            this.f36925r |= 256;
        }
        notifyPropertyChanged(104);
        super.requestRebind();
    }

    public void u(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f36919k = observableBoolean;
        synchronized (this) {
            this.f36925r |= 8;
        }
        notifyPropertyChanged(109);
        super.requestRebind();
    }

    public void v(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36915e = observableBoolean;
        synchronized (this) {
            this.f36925r |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    public void w(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f36914d = observableBoolean;
        synchronized (this) {
            this.f36925r |= 32;
        }
        notifyPropertyChanged(BR.playProperly);
        super.requestRebind();
    }

    public void x(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(7, observableBoolean);
        this.f36916f = observableBoolean;
        synchronized (this) {
            this.f36925r |= 128;
        }
        notifyPropertyChanged(BR.visible);
        super.requestRebind();
    }

    public void y(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36917g = observableBoolean;
        synchronized (this) {
            this.f36925r |= 4;
        }
        notifyPropertyChanged(BR.visibleSmartHqLq);
        super.requestRebind();
    }

    private LayoutCameraMenuButtonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 9, (TextView) objArr[2], (TextView) objArr[1]);
        this.f36925r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36924q = linearLayout;
        linearLayout.setTag(null);
        this.f36911a.setTag(null);
        this.f36912b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
