package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeSoundDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaModeSoundDetectionBindingImpl extends ActivityKasaModeSoundDetectionBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27502x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27503y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f27504s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27505v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f27506w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27503y = sparseIntArray;
        sparseIntArray.put(R.id.iv_md_photo, 8);
        sparseIntArray.put(R.id.ll_baby_cry, 9);
        sparseIntArray.put(R.id.rl_baby_cry_switch, 10);
        sparseIntArray.put(R.id.baby_crying_detection_sensitivity_tv, 11);
    }

    public ActivityKasaModeSoundDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f27502x, f27503y));
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27506w |= 4;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27506w |= 1;
        }
        return true;
    }

    private boolean j(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27506w |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaModeSoundDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27500q = onClickListener;
        synchronized (this) {
            this.f27506w |= 16;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityKasaModeSoundDetectionBinding
    public void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.f27501r = onStopTrackingTouch;
        synchronized (this) {
            this.f27506w |= 8;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        int i12;
        int colorFromResource;
        boolean zSafeUnbox;
        int i13;
        int colorFromResource2;
        boolean zSafeUnbox2;
        long j12;
        long j13;
        int colorFromResource3;
        int iSafeUnbox;
        boolean z11;
        MutableLiveData<Integer> mutableLiveData;
        int i14;
        int i15;
        synchronized (this) {
            j11 = this.f27506w;
            this.f27506w = 0L;
        }
        SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch = this.f27501r;
        View.OnClickListener onClickListener = this.f27500q;
        KasaModeSoundDetectionViewModel kasaModeSoundDetectionViewModel = this.f27499p;
        if ((103 & j11) != 0) {
            long j14 = j11 & 98;
            if (j14 != 0) {
                if (kasaModeSoundDetectionViewModel != null) {
                    i13 = kasaModeSoundDetectionViewModel.f59599c;
                    i14 = kasaModeSoundDetectionViewModel.f59598b;
                    i15 = kasaModeSoundDetectionViewModel.f59597a;
                    mutableLiveData = kasaModeSoundDetectionViewModel.f59600d;
                } else {
                    mutableLiveData = null;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                }
                updateLiveDataRegistration(1, mutableLiveData);
                Integer value = mutableLiveData != null ? mutableLiveData.getValue() : null;
                iSafeUnbox = ViewDataBinding.safeUnbox(value);
                int iSafeUnbox2 = ViewDataBinding.safeUnbox(value);
                boolean z12 = iSafeUnbox2 == i15;
                boolean z13 = iSafeUnbox2 == i13;
                boolean z14 = iSafeUnbox2 == i14;
                if (j14 != 0) {
                    j11 |= z12 ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                if ((j11 & 98) != 0) {
                    j11 |= z13 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
                }
                if ((j11 & 98) != 0) {
                    j11 |= z14 ? 256L : 128L;
                }
                TextView textView = this.f27496i;
                colorFromResource2 = z12 ? ViewDataBinding.getColorFromResource(textView, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView, R.color.transparent_grey);
                TextView textView2 = this.f27495g;
                colorFromResource3 = z13 ? ViewDataBinding.getColorFromResource(textView2, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView2, R.color.transparent_grey);
                colorFromResource = z14 ? ViewDataBinding.getColorFromResource(this.f27497k, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(this.f27497k, R.color.transparent_grey);
                j13 = 97;
            } else {
                colorFromResource = 0;
                j13 = 97;
                i13 = 0;
                colorFromResource2 = 0;
                colorFromResource3 = 0;
                iSafeUnbox = 0;
            }
            if ((j11 & j13) != 0) {
                MutableLiveData<Boolean> mutableLiveData2 = kasaModeSoundDetectionViewModel != null ? kasaModeSoundDetectionViewModel.f59602f : null;
                z11 = false;
                updateLiveDataRegistration(0, mutableLiveData2);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData2 != null ? mutableLiveData2.getValue() : null);
            } else {
                z11 = false;
                zSafeUnbox = false;
            }
            if ((j11 & 100) != 0) {
                MutableLiveData<Boolean> mutableLiveData3 = kasaModeSoundDetectionViewModel != null ? kasaModeSoundDetectionViewModel.f59601e : null;
                updateLiveDataRegistration(2, mutableLiveData3);
                i11 = iSafeUnbox;
                j12 = 100;
                int i16 = colorFromResource3;
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
                i12 = i16;
            } else {
                i12 = colorFromResource3;
                j12 = 100;
                zSafeUnbox2 = z11;
                i11 = iSafeUnbox;
            }
        } else {
            i11 = 0;
            i12 = 0;
            colorFromResource = 0;
            zSafeUnbox = false;
            i13 = 0;
            colorFromResource2 = 0;
            zSafeUnbox2 = false;
            j12 = 100;
        }
        if ((j11 & j12) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f27490b, zSafeUnbox2);
        }
        if ((80 & j11) != 0) {
            this.f27490b.setOnClickListener(onClickListener);
            this.f27495g.setOnClickListener(onClickListener);
            this.f27496i.setOnClickListener(onClickListener);
            this.f27497k.setOnClickListener(onClickListener);
            this.f27498o.setOnClickListener(onClickListener);
        }
        if ((96 & j11) != 0) {
            this.f27494f.setMax(i13);
        }
        if ((98 & j11) != 0) {
            SeekBarBindingAdapter.setProgress(this.f27494f, i11);
            this.f27495g.setTextColor(i12);
            this.f27496i.setTextColor(colorFromResource2);
            this.f27497k.setTextColor(colorFromResource);
        }
        if ((72 & j11) != 0) {
            SeekBarBindingAdapter.setOnSeekBarChangeListener(this.f27494f, null, onStopTrackingTouch, null, null);
        }
        if ((j11 & 97) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f27498o, zSafeUnbox);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityKasaModeSoundDetectionBinding
    public void f(@Nullable KasaModeSoundDetectionViewModel kasaModeSoundDetectionViewModel) {
        this.f27499p = kasaModeSoundDetectionViewModel;
        synchronized (this) {
            this.f27506w |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27506w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27506w = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (196 == i11) {
            e((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((KasaModeSoundDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityKasaModeSoundDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[11], (NoninteractiveCheckBox) objArr[3], (ImageView) objArr[8], (LinearLayout) objArr[9], (RelativeLayout) objArr[10], (SeekBar) objArr[7], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (NoninteractiveCheckBox) objArr[2]);
        this.f27506w = -1L;
        this.f27490b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f27504s = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f27505v = linearLayout;
        linearLayout.setTag(null);
        this.f27494f.setTag(null);
        this.f27495g.setTag(null);
        this.f27496i.setTag(null);
        this.f27497k.setTag(null);
        this.f27498o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
