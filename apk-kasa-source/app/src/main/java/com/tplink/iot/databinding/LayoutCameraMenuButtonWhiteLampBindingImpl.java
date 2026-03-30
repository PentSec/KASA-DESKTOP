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
public class LayoutCameraMenuButtonWhiteLampBindingImpl extends LayoutCameraMenuButtonWhiteLampBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36957o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36958p = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36959i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f36960k;

    public LayoutCameraMenuButtonWhiteLampBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f36957o, f36958p));
    }

    private boolean d(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 8;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 2;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 4;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 32;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36960k |= 16;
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
        float f11;
        synchronized (this) {
            j11 = this.f36960k;
            this.f36960k = 0L;
        }
        ObservableBoolean observableBoolean = this.f36953d;
        ObservableBoolean observableBoolean2 = this.f36956g;
        ObservableBoolean observableBoolean3 = this.f36952c;
        MutableLiveData<Boolean> mutableLiveData = this.f36951b;
        ObservableBoolean observableBoolean4 = this.f36954e;
        long j12 = j11 & 79;
        if (j12 != 0) {
            z11 = !(observableBoolean2 != null ? observableBoolean2.get() : false);
            if (j12 != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : j11 | 512;
            }
        } else {
            z11 = false;
        }
        boolean z15 = ((j11 & 96) == 0 || observableBoolean4 == null) ? false : observableBoolean4.get();
        boolean z16 = ((j11 & PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) == 0 || observableBoolean3 == null) ? false : observableBoolean3.get();
        if ((j11 & 79) != 0) {
            if (!z11) {
                z16 = false;
            }
            if ((j11 & 71) != 0) {
                j11 = z16 ? j11 | 16384 : j11 | 8192;
            }
            if ((j11 & 79) != 0) {
                j11 = z16 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
        } else {
            z16 = false;
        }
        if ((j11 & 16384) != 0) {
            z12 = observableBoolean != null ? observableBoolean.get() : false;
            z13 = !z12;
        } else {
            z12 = false;
            z13 = false;
        }
        if ((PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH & j11) != 0) {
            z14 = !ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        } else {
            z14 = false;
        }
        boolean z17 = ((j11 & 71) == 0 || !z16) ? false : z13;
        long j13 = j11 & 79;
        if (j13 != 0) {
            if (!z16) {
                z14 = false;
            }
            if (j13 != 0) {
                j11 = z14 ? j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
            }
        } else {
            z14 = false;
        }
        if ((j11 & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) != 0) {
            if (observableBoolean != null) {
                z12 = observableBoolean.get();
            }
            z13 = !z12;
        }
        long j14 = j11 & 79;
        if (j14 != 0) {
            boolean z18 = z14 ? z13 : false;
            if (j14 != 0) {
                j11 |= z18 ? 256L : 128L;
            }
            f11 = z18 ? 1.0f : 0.4f;
        } else {
            f11 = 0.0f;
        }
        if ((j11 & 79) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36950a.setAlpha(f11);
        }
        if ((j11 & 71) != 0) {
            this.f36950a.setEnabled(z17);
        }
        if ((j11 & 96) != 0) {
            b.f0(this.f36950a, z15);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36960k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36960k = 64L;
        }
        requestRebind();
    }

    public void l(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(3, mutableLiveData);
        this.f36951b = mutableLiveData;
        synchronized (this) {
            this.f36960k |= 8;
        }
        notifyPropertyChanged(38);
        super.requestRebind();
    }

    public void m(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36956g = observableBoolean;
        synchronized (this) {
            this.f36960k |= 2;
        }
        notifyPropertyChanged(69);
        super.requestRebind();
    }

    public void o(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36953d = observableBoolean;
        synchronized (this) {
            this.f36960k |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return d((MutableLiveData) obj, i12);
        }
        if (i11 == 4) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    public void p(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36952c = observableBoolean;
        synchronized (this) {
            this.f36960k |= 4;
        }
        notifyPropertyChanged(BR.playProperly);
        super.requestRebind();
    }

    public void q(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(5, observableBoolean);
        this.f36954e = observableBoolean;
        synchronized (this) {
            this.f36960k |= 32;
        }
        notifyPropertyChanged(BR.visible);
        super.requestRebind();
    }

    public void s(@Nullable ObservableBoolean observableBoolean) {
        this.f36955f = observableBoolean;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            o((ObservableBoolean) obj);
        } else if (69 == i11) {
            m((ObservableBoolean) obj);
        } else if (158 == i11) {
            p((ObservableBoolean) obj);
        } else if (38 == i11) {
            l((MutableLiveData) obj);
        } else if (225 == i11) {
            s((ObservableBoolean) obj);
        } else {
            if (224 != i11) {
                return false;
            }
            q((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutCameraMenuButtonWhiteLampBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[1]);
        this.f36960k = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36959i = linearLayout;
        linearLayout.setTag(null);
        this.f36950a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
