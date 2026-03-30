package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraMenuRefactorBindingImpl extends LayoutCameraMenuRefactorBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final ConstraintLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.action_back, 7);
        sparseIntArray.put(R.id.action_settings, 8);
    }

    public LayoutCameraMenuRefactorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, H, I));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 256;
        }
        return true;
    }

    private boolean s(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 128;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 64;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 512;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    public void G(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36998x = observableBoolean;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(BR.visibleSmartHqLq);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(8, observableBoolean);
        this.f36994r = observableBoolean;
        synchronized (this) {
            this.B |= 256;
        }
        notifyPropertyChanged(33);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void e(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(7, mutableLiveData);
        this.f36990k = mutableLiveData;
        synchronized (this) {
            this.B |= 128;
        }
        notifyPropertyChanged(38);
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
        boolean z16;
        boolean z17;
        float f11;
        boolean z18;
        boolean z19;
        boolean z21;
        float f12;
        boolean z22;
        float f13;
        synchronized (this) {
            j11 = this.B;
            this.B = 0L;
        }
        ObservableBoolean observableBoolean = this.f36992p;
        ObservableBoolean observableBoolean2 = this.f36996v;
        ObservableBoolean observableBoolean3 = this.f36998x;
        ObservableBoolean observableBoolean4 = this.f36999y;
        ObservableBoolean observableBoolean5 = this.f36991o;
        ObservableBoolean observableBoolean6 = this.f37000z;
        ObservableBoolean observableBoolean7 = this.f36997w;
        MutableLiveData<Boolean> mutableLiveData = this.f36990k;
        ObservableBoolean observableBoolean8 = this.f36994r;
        ObservableBoolean observableBoolean9 = this.f36993q;
        ObservableBoolean observableBoolean10 = this.f36995s;
        if ((j11 & 2259) != 0) {
            z11 = !(observableBoolean2 != null ? observableBoolean2.get() : false);
            if ((j11 & 2067) != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_URI : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            if ((j11 & 2259) != 0) {
                j11 = z11 ? j11 | 2147483648L : j11 | 1073741824;
            }
        } else {
            z11 = false;
        }
        long j12 = j11 & 2088;
        if (j12 != 0) {
            z12 = observableBoolean4 != null ? observableBoolean4.get() : false;
            if (j12 != 0) {
                j11 = z12 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : j11 | 16384;
            }
        } else {
            z12 = false;
        }
        boolean z23 = ((j11 & 2304) == 0 || observableBoolean8 == null) ? false : observableBoolean8.get();
        boolean z24 = ((j11 & 2560) == 0 || observableBoolean9 == null) ? false : observableBoolean9.get();
        long j13 = j11 & 3076;
        if (j13 != 0) {
            z13 = observableBoolean10 != null ? observableBoolean10.get() : false;
            if (j13 != 0) {
                j11 = z13 ? j11 | 8589934592L : j11 | 4294967296L;
            }
        } else {
            z13 = false;
        }
        boolean z25 = ((j11 & 4294967296L) == 0 || observableBoolean3 == null) ? false : observableBoolean3.get();
        boolean z26 = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_URI) == 0 || observableBoolean5 == null) ? false : observableBoolean5.get();
        boolean z27 = ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) == 0 || observableBoolean6 == null) ? false : observableBoolean6.get();
        if ((j11 & 2147483648L) != 0) {
            z14 = !(observableBoolean7 != null ? observableBoolean7.get() : false);
        } else {
            z14 = false;
        }
        if ((j11 & 2088) == 0 || !z12) {
            z27 = false;
        }
        long j14 = j11 & 2067;
        if (j14 != 0) {
            z15 = z11 ? z26 : false;
            if (j14 != 0) {
                j11 = z15 ? j11 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : j11 | PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            }
        } else {
            z15 = false;
        }
        long j15 = j11 & 2259;
        if (j15 != 0) {
            if (!z11) {
                z14 = false;
            }
            if (j15 != 0) {
                j11 = z14 ? j11 | 8388608 : j11 | PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
            }
        } else {
            z14 = false;
        }
        if ((j11 & 3076) == 0) {
            z25 = false;
        } else if (z13) {
            z25 = true;
        }
        if ((j11 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) != 0) {
            z16 = observableBoolean != null ? observableBoolean.get() : false;
            z17 = !z16;
        } else {
            z16 = false;
            z17 = false;
        }
        if ((j11 & 8388608) != 0 && observableBoolean5 != null) {
            z26 = observableBoolean5.get();
        }
        long j16 = j11 & 2067;
        if (j16 != 0) {
            boolean z28 = z15 ? z17 : false;
            if (j16 != 0) {
                j11 |= z28 ? 8192L : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
            f11 = z28 ? 1.0f : 0.4f;
            z18 = z28;
        } else {
            f11 = 0.0f;
            z18 = false;
        }
        if ((j11 & 2259) != 0) {
            if (!z14) {
                z26 = false;
            }
            if ((j11 & 2131) != 0) {
                j11 = z26 ? j11 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : j11 | PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if ((j11 & 2259) != 0) {
                j11 = z26 ? j11 | 536870912 : j11 | 268435456;
            }
        } else {
            z26 = false;
        }
        if ((j11 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) != 0) {
            if (observableBoolean != null) {
                z16 = observableBoolean.get();
            }
            z17 = !z16;
        }
        if ((j11 & 536870912) != 0) {
            z19 = !ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            z19 = false;
        }
        long j17 = j11 & 2131;
        if (j17 != 0) {
            boolean z29 = z26 ? z17 : false;
            if (j17 != 0) {
                j11 |= z29 ? 34359738368L : 17179869184L;
            }
            f12 = z29 ? 1.0f : 0.4f;
            boolean z31 = z29;
            z21 = z16;
            z22 = z31;
        } else {
            z21 = z16;
            f12 = 0.0f;
            z22 = false;
        }
        long j18 = j11 & 2259;
        if (j18 != 0) {
            if (!z26) {
                z19 = false;
            }
            if (j18 != 0) {
                j11 |= z19 ? 134217728L : 67108864L;
            }
        } else {
            z19 = false;
        }
        if ((j11 & 134217728) != 0) {
            z17 = !(observableBoolean != null ? observableBoolean.get() : z21);
        }
        long j19 = j11 & 2259;
        if (j19 != 0) {
            boolean z32 = z19 ? z17 : false;
            if (j19 != 0) {
                j11 |= z32 ? 33554432L : 16777216L;
            }
            f13 = z32 ? 1.0f : 0.4f;
        } else {
            f13 = 0.0f;
        }
        if ((j11 & 2259) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36984c.setAlpha(f13);
            this.f36985d.setAlpha(f13);
            this.f36988g.setAlpha(f13);
        }
        if ((j11 & 2131) != 0) {
            this.f36984c.setEnabled(z22);
            this.f36985d.setEnabled(z22);
            this.f36988g.setEnabled(z22);
            this.f36989i.setEnabled(z22);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f36989i.setAlpha(f12);
            }
        }
        if ((j11 & 2560) != 0) {
            b.f0(this.f36985d, z24);
        }
        if ((j11 & 2304) != 0) {
            b.f0(this.f36986e, z23);
        }
        if ((j11 & 2067) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f36987f.setAlpha(f11);
            }
            this.f36987f.setEnabled(z18);
        }
        if ((j11 & 2088) != 0) {
            b.f0(this.f36987f, z27);
        }
        if ((j11 & 3076) != 0) {
            b.f0(this.f36989i, z25);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36996v = observableBoolean;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(6, observableBoolean);
        this.f36997w = observableBoolean;
        synchronized (this) {
            this.B |= 64;
        }
        notifyPropertyChanged(95);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void i(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f37000z = observableBoolean;
        synchronized (this) {
            this.B |= 32;
        }
        notifyPropertyChanged(104);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void j(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.f36999y = observableBoolean;
        synchronized (this) {
            this.B |= 8;
        }
        notifyPropertyChanged(109);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void l(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(9, observableBoolean);
        this.f36993q = observableBoolean;
        synchronized (this) {
            this.B |= 512;
        }
        notifyPropertyChanged(114);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void m(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36992p = observableBoolean;
        synchronized (this) {
            this.B |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void o(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(4, observableBoolean);
        this.f36991o = observableBoolean;
        synchronized (this) {
            this.B |= 16;
        }
        notifyPropertyChanged(BR.playProperly);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return y((ObservableBoolean) obj, i12);
            case 1:
                return t((ObservableBoolean) obj, i12);
            case 2:
                return F((ObservableBoolean) obj, i12);
            case 3:
                return w((ObservableBoolean) obj, i12);
            case 4:
                return A((ObservableBoolean) obj, i12);
            case 5:
                return v((ObservableBoolean) obj, i12);
            case 6:
                return u((ObservableBoolean) obj, i12);
            case 7:
                return s((MutableLiveData) obj, i12);
            case 8:
                return q((ObservableBoolean) obj, i12);
            case 9:
                return x((ObservableBoolean) obj, i12);
            case 10:
                return B((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // com.tplink.iot.databinding.LayoutCameraMenuRefactorBinding
    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(10, observableBoolean);
        this.f36995s = observableBoolean;
        synchronized (this) {
            this.B |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.resolutionVisible);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            m((ObservableBoolean) obj);
        } else if (69 == i11) {
            f((ObservableBoolean) obj);
        } else if (226 == i11) {
            G((ObservableBoolean) obj);
        } else if (109 == i11) {
            j((ObservableBoolean) obj);
        } else if (158 == i11) {
            o((ObservableBoolean) obj);
        } else if (104 == i11) {
            i((ObservableBoolean) obj);
        } else if (95 == i11) {
            h((ObservableBoolean) obj);
        } else if (38 == i11) {
            e((MutableLiveData) obj);
        } else if (33 == i11) {
            d((ObservableBoolean) obj);
        } else if (114 == i11) {
            l((ObservableBoolean) obj);
        } else {
            if (173 != i11) {
                return false;
            }
            p((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutCameraMenuRefactorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 11, (ImageView) objArr[7], (ImageView) objArr[8], (ImageView) objArr[5], (ImageView) objArr[6], (LinearLayout) objArr[3], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[2]);
        this.B = -1L;
        this.f36984c.setTag(null);
        this.f36985d.setTag(null);
        this.f36986e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        this.f36987f.setTag(null);
        this.f36988g.setTag(null);
        this.f36989i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
