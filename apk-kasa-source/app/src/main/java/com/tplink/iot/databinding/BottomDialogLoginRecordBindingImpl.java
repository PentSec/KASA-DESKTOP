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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class BottomDialogLoginRecordBindingImpl extends BottomDialogLoginRecordBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30750v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30751w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ImageView f30753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30754s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30751w = sparseIntArray;
        sparseIntArray.put(R.id.icon, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.subtitle, 6);
    }

    public BottomDialogLoginRecordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f30750v, f30751w));
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30744f = onClickListener;
        synchronized (this) {
            this.f30754s |= 2;
        }
        notifyPropertyChanged(17);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f30745g = onClickListener;
        synchronized (this) {
            this.f30754s |= 4;
        }
        notifyPropertyChanged(26);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        int i11;
        String string;
        int i12;
        synchronized (this) {
            j11 = this.f30754s;
            this.f30754s = 0L;
        }
        View.OnClickListener onClickListener = this.f30746i;
        View.OnClickListener onClickListener2 = this.f30744f;
        View.OnClickListener onClickListener3 = this.f30745g;
        Boolean bool = this.f30748o;
        Boolean bool2 = this.f30749p;
        View.OnClickListener onClickListener4 = this.f30747k;
        if ((j11 & 123) != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
            if ((j11 & 88) != 0) {
                j11 = zSafeUnbox ? j11 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM | PlaybackStateCompat.ACTION_SET_REPEAT_MODE : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH | PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
            if ((j11 & 123) != 0) {
                j11 = zSafeUnbox ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
        } else {
            zSafeUnbox = false;
        }
        if ((j11 & 331776) != 0) {
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool);
            if ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) != 0) {
                j11 |= zSafeUnbox2 ? 256L : 128L;
            }
            if ((j11 & PlaybackStateCompat.ACTION_SET_REPEAT_MODE) != 0) {
                j11 |= zSafeUnbox2 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
            }
            if ((j11 & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) != 0) {
                j11 |= zSafeUnbox2 ? 16384L : 8192L;
            }
            string = (j11 & PlaybackStateCompat.ACTION_SET_REPEAT_MODE) != 0 ? zSafeUnbox2 ? this.f30739a.getResources().getString(R.string.untrust_this_device) : this.f30739a.getResources().getString(R.string.common_change_password) : null;
            i11 = ((j11 & PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) == 0 || zSafeUnbox2) ? 0 : 8;
        } else {
            zSafeUnbox2 = false;
            i11 = 0;
            string = null;
        }
        long j12 = j11 & 88;
        if (j12 != 0) {
            int i13 = zSafeUnbox ? i11 : 0;
            if (!zSafeUnbox) {
                string = this.f30739a.getResources().getString(R.string.turn_on_mfa);
            }
            i12 = i13;
        } else {
            i12 = 0;
            string = null;
        }
        if ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == 0) {
            onClickListener4 = null;
        } else if (!zSafeUnbox2) {
            onClickListener4 = onClickListener2;
        }
        long j13 = 123 & j11;
        if (j13 == 0) {
            onClickListener = null;
        } else if (zSafeUnbox) {
            onClickListener = onClickListener4;
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f30739a, string);
            this.f30740b.setVisibility(i12);
        }
        if (j13 != 0) {
            this.f30739a.setOnClickListener(onClickListener);
        }
        if ((66 & j11) != 0) {
            this.f30740b.setOnClickListener(onClickListener2);
        }
        if ((j11 & 68) != 0) {
            this.f30753r.setOnClickListener(onClickListener3);
        }
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void f(@Nullable Boolean bool) {
        this.f30748o = bool;
        synchronized (this) {
            this.f30754s |= 8;
        }
        notifyPropertyChanged(68);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void h(@Nullable Boolean bool) {
        this.f30749p = bool;
        synchronized (this) {
            this.f30754s |= 16;
        }
        notifyPropertyChanged(87);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30754s != 0;
        }
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void i(@Nullable View.OnClickListener onClickListener) {
        this.f30746i = onClickListener;
        synchronized (this) {
            this.f30754s |= 1;
        }
        notifyPropertyChanged(BR.turnOnMFAClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30754s = 64L;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.BottomDialogLoginRecordBinding
    public void j(@Nullable View.OnClickListener onClickListener) {
        this.f30747k = onClickListener;
        synchronized (this) {
            this.f30754s |= 32;
        }
        notifyPropertyChanged(BR.untrustDeviceClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (210 == i11) {
            i((View.OnClickListener) obj);
        } else if (17 == i11) {
            d((View.OnClickListener) obj);
        } else if (26 == i11) {
            e((View.OnClickListener) obj);
        } else if (68 == i11) {
            f((Boolean) obj);
        } else if (87 == i11) {
            h((Boolean) obj);
        } else {
            if (214 != i11) {
                return false;
            }
            j((View.OnClickListener) obj);
        }
        return true;
    }

    private BottomDialogLoginRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (TextView) objArr[3], (ImageView) objArr[4], (TextView) objArr[6], (TextView) objArr[5]);
        this.f30754s = -1L;
        this.f30739a.setTag(null);
        this.f30740b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30752q = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f30753r = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
