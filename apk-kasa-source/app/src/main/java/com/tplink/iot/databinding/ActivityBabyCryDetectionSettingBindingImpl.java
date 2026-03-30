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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBabyCryDetectionSettingBindingImpl extends ActivityBabyCryDetectionSettingBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25703x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25704y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f25707s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final View f25708v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f25709w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25704y = sparseIntArray;
        sparseIntArray.put(R.id.iv_md_photo, 11);
    }

    public ActivityBabyCryDetectionSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f25703x, f25704y));
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25709w |= 1;
        }
        return true;
    }

    private boolean i(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25709w |= 4;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25709w |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBabyCryDetectionSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25701o = onClickListener;
        synchronized (this) {
            this.f25709w |= 16;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBabyCryDetectionSettingBinding
    public void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.f25702p = onStopTrackingTouch;
        synchronized (this) {
            this.f25709w |= 8;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        int i11;
        int colorFromResource;
        int progress_high;
        int iSafeUnbox;
        int colorFromResource2;
        boolean z11;
        long j12;
        int colorFromResource3;
        boolean zSafeUnbox2;
        int progress_mid;
        MutableLiveData<Integer> mutableLiveDataA0;
        int progress_low;
        synchronized (this) {
            j11 = this.f25709w;
            this.f25709w = 0L;
        }
        SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch = this.f25702p;
        View.OnClickListener onClickListener = this.f25701o;
        AIDetectionViewModel aIDetectionViewModel = this.f25700k;
        if ((103 & j11) != 0) {
            long j13 = j11 & 100;
            if (j13 != 0) {
                if (aIDetectionViewModel != null) {
                    progress_high = aIDetectionViewModel.getPROGRESS_HIGH();
                    progress_mid = aIDetectionViewModel.getPROGRESS_MID();
                    progress_low = aIDetectionViewModel.getPROGRESS_LOW();
                    mutableLiveDataA0 = aIDetectionViewModel.a0();
                } else {
                    progress_mid = 0;
                    progress_high = 0;
                    mutableLiveDataA0 = null;
                    progress_low = 0;
                }
                updateLiveDataRegistration(2, mutableLiveDataA0);
                Integer value = mutableLiveDataA0 != null ? mutableLiveDataA0.getValue() : null;
                int iSafeUnbox2 = ViewDataBinding.safeUnbox(value);
                iSafeUnbox = ViewDataBinding.safeUnbox(value);
                boolean z12 = iSafeUnbox2 == progress_low;
                boolean z13 = iSafeUnbox2 == progress_high;
                boolean z14 = iSafeUnbox2 == progress_mid;
                if (j13 != 0) {
                    j11 |= z12 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
                }
                if ((j11 & 100) != 0) {
                    j11 |= z13 ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                if ((j11 & 100) != 0) {
                    j11 |= z14 ? 256L : 128L;
                }
                colorFromResource3 = z12 ? ViewDataBinding.getColorFromResource(this.f25698g, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(this.f25698g, R.color.transparent_grey);
                TextView textView = this.f25697f;
                colorFromResource2 = z13 ? ViewDataBinding.getColorFromResource(textView, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView, R.color.transparent_grey);
                colorFromResource = z14 ? ViewDataBinding.getColorFromResource(this.f25699i, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(this.f25699i, R.color.transparent_grey);
            } else {
                colorFromResource = 0;
                progress_high = 0;
                iSafeUnbox = 0;
                colorFromResource2 = 0;
                colorFromResource3 = 0;
            }
            if ((j11 & 97) != 0) {
                MutableLiveData<Boolean> mutableLiveDataZ = aIDetectionViewModel != null ? aIDetectionViewModel.Z() : null;
                zSafeUnbox = false;
                updateLiveDataRegistration(0, mutableLiveDataZ);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataZ != null ? mutableLiveDataZ.getValue() : null);
            } else {
                zSafeUnbox = false;
                zSafeUnbox2 = false;
            }
            if ((j11 & 98) != 0) {
                MutableLiveData<Boolean> mutableLiveDataY0 = aIDetectionViewModel != null ? aIDetectionViewModel.y0() : null;
                updateLiveDataRegistration(1, mutableLiveDataY0);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataY0 != null ? mutableLiveDataY0.getValue() : null);
            }
            i11 = colorFromResource3;
            j12 = 97;
            z11 = zSafeUnbox2;
        } else {
            zSafeUnbox = false;
            i11 = 0;
            colorFromResource = 0;
            progress_high = 0;
            iSafeUnbox = 0;
            colorFromResource2 = 0;
            z11 = false;
            j12 = 97;
        }
        if ((j11 & j12) != 0) {
            b.f0(this.f25692a, z11);
            CompoundButtonBindingAdapter.setChecked(this.f25693b, z11);
            b.f0(this.f25707s, z11);
            b.f0(this.f25708v, z11);
        }
        if ((80 & j11) != 0) {
            this.f25693b.setOnClickListener(onClickListener);
            this.f25697f.setOnClickListener(onClickListener);
            this.f25698g.setOnClickListener(onClickListener);
            this.f25699i.setOnClickListener(onClickListener);
        }
        if ((98 & j11) != 0) {
            b.V(this.f25695d, Boolean.valueOf(zSafeUnbox));
        }
        if ((96 & j11) != 0) {
            this.f25696e.setMax(progress_high);
        }
        if ((100 & j11) != 0) {
            SeekBarBindingAdapter.setProgress(this.f25696e, iSafeUnbox);
            this.f25697f.setTextColor(colorFromResource2);
            this.f25698g.setTextColor(i11);
            this.f25699i.setTextColor(colorFromResource);
        }
        if ((j11 & 72) != 0) {
            SeekBarBindingAdapter.setOnSeekBarChangeListener(this.f25696e, null, onStopTrackingTouch, null, null);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityBabyCryDetectionSettingBinding
    public void f(@Nullable AIDetectionViewModel aIDetectionViewModel) {
        this.f25700k = aIDetectionViewModel;
        synchronized (this) {
            this.f25709w |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25709w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25709w = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((MutableLiveData) obj, i12);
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
            f((AIDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityBabyCryDetectionSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[3], (NoninteractiveCheckBox) objArr[2], (ImageView) objArr[11], (CameraLoadingView) objArr[10], (SeekBar) objArr[8], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[6]);
        this.f25709w = -1L;
        this.f25692a.setTag(null);
        this.f25693b.setTag(null);
        this.f25695d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f25705q = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25706r = linearLayout;
        linearLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[4];
        this.f25707s = relativeLayout2;
        relativeLayout2.setTag(null);
        View view2 = (View) objArr[9];
        this.f25708v = view2;
        view2.setTag(null);
        this.f25696e.setTag(null);
        this.f25697f.setTag(null);
        this.f25698g.setTag(null);
        this.f25699i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
