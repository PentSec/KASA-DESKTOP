package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCloudTerraceControlBindingImpl extends FragmentCloudTerraceControlBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32430v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32431w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32432p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final TextView f32433q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final TextView f32434r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32435s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32431w = sparseIntArray;
        sparseIntArray.put(R.id.cloud_terrace_control_area, 8);
        sparseIntArray.put(R.id.sensitivity_setting, 9);
        sparseIntArray.put(R.id.panel, 10);
    }

    public FragmentCloudTerraceControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f32430v, f32431w));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32435s |= 4;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32435s |= 8;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32435s |= 2;
        }
        return true;
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32435s |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCloudTerraceControlBinding
    public void d(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel) {
        this.f32428k = cloudTerraceControlViewModel;
        synchronized (this) {
            this.f32435s |= 16;
        }
        notifyPropertyChanged(27);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCloudTerraceControlBinding
    public void e(@Nullable Boolean bool) {
        this.f32429o = bool;
        synchronized (this) {
            this.f32435s |= 32;
        }
        notifyPropertyChanged(49);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Drawable drawable;
        Drawable drawable2;
        boolean zSafeUnbox;
        boolean z11;
        boolean zSafeUnbox2;
        boolean zSafeUnbox3;
        boolean z12;
        boolean z13;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        synchronized (this) {
            j11 = this.f32435s;
            this.f32435s = 0L;
        }
        CloudTerraceControlViewModel cloudTerraceControlViewModel = this.f32428k;
        Boolean bool = this.f32429o;
        if ((95 & j11) != 0) {
            if ((j11 & 81) != 0) {
                MutableLiveData<Boolean> mutableLiveData3 = cloudTerraceControlViewModel != null ? cloudTerraceControlViewModel.f59054v : null;
                updateLiveDataRegistration(0, mutableLiveData3);
                z11 = !ViewDataBinding.safeUnbox(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
            } else {
                z11 = false;
            }
            if ((j11 & 82) != 0) {
                MutableLiveData<Boolean> mutableLiveData4 = cloudTerraceControlViewModel != null ? cloudTerraceControlViewModel.A : null;
                updateLiveDataRegistration(1, mutableLiveData4);
                zSafeUnbox3 = ViewDataBinding.safeUnbox(mutableLiveData4 != null ? mutableLiveData4.getValue() : null);
            } else {
                zSafeUnbox3 = false;
            }
            if ((j11 & 92) != 0) {
                if (cloudTerraceControlViewModel != null) {
                    mutableLiveData2 = cloudTerraceControlViewModel.f59058z;
                    mutableLiveData = cloudTerraceControlViewModel.f59057y;
                } else {
                    mutableLiveData = null;
                    mutableLiveData2 = null;
                }
                updateLiveDataRegistration(2, mutableLiveData2);
                updateLiveDataRegistration(3, mutableLiveData);
                Boolean value = mutableLiveData2 != null ? mutableLiveData2.getValue() : null;
                Boolean value2 = mutableLiveData != null ? mutableLiveData.getValue() : null;
                zSafeUnbox2 = ViewDataBinding.safeUnbox(value);
                zSafeUnbox = ViewDataBinding.safeUnbox(value2);
                if ((j11 & 84) != 0) {
                    j11 |= zSafeUnbox2 ? 256L : 128L;
                }
                if ((j11 & 92) != 0) {
                    j11 |= zSafeUnbox2 ? 16384L : 8192L;
                }
                if ((j11 & 92) != 0) {
                    j11 |= zSafeUnbox ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
                }
                if ((j11 & 88) != 0) {
                    j11 |= zSafeUnbox ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                if ((j11 & 84) != 0) {
                    Context context = this.f32421b.getContext();
                    drawable2 = zSafeUnbox2 ? AppCompatResources.getDrawable(context, 2131232503) : AppCompatResources.getDrawable(context, 2131232502);
                } else {
                    drawable2 = null;
                }
                drawable = (j11 & 88) != 0 ? zSafeUnbox ? AppCompatResources.getDrawable(this.f32422c.getContext(), 2131232503) : AppCompatResources.getDrawable(this.f32422c.getContext(), 2131232504) : null;
            } else {
                drawable = null;
                drawable2 = null;
                zSafeUnbox = false;
                zSafeUnbox2 = false;
            }
        } else {
            drawable = null;
            drawable2 = null;
            zSafeUnbox = false;
            z11 = false;
            zSafeUnbox2 = false;
            zSafeUnbox3 = false;
        }
        long j12 = j11 & 96;
        boolean zSafeUnbox4 = j12 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j13 = j11 & 92;
        if (j13 != 0) {
            z12 = zSafeUnbox ? true : zSafeUnbox2;
            z13 = zSafeUnbox2 ? true : zSafeUnbox;
        } else {
            z12 = false;
            z13 = false;
        }
        if ((81 & j11) != 0) {
            this.f32421b.setClickable(z11);
            this.f32422c.setClickable(z11);
            this.f32424e.setClickable(z11);
        }
        if ((84 & j11) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f32421b, drawable2);
            b.d(this.f32422c, Boolean.valueOf(zSafeUnbox2), null);
            b.d(this.f32433q, Boolean.valueOf(zSafeUnbox2), null);
        }
        if (j12 != 0) {
            b.f0(this.f32421b, zSafeUnbox4);
            b.f0(this.f32422c, zSafeUnbox4);
            b.f0(this.f32424e, zSafeUnbox4);
            b.f0(this.f32433q, zSafeUnbox4);
            b.f0(this.f32434r, zSafeUnbox4);
            b.f0(this.f32427i, zSafeUnbox4);
        }
        if ((88 & j11) != 0) {
            b.d(this.f32421b, Boolean.valueOf(zSafeUnbox), null);
            ImageViewBindingAdapter.setImageDrawable(this.f32422c, drawable);
            b.d(this.f32427i, Boolean.valueOf(zSafeUnbox), null);
        }
        if ((j11 & 82) != 0) {
            b.V(this.f32423d, Boolean.valueOf(zSafeUnbox3));
        }
        if (j13 != 0) {
            b.d(this.f32424e, Boolean.valueOf(z13), null);
            b.d(this.f32434r, Boolean.valueOf(z12), null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32435s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32435s = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return h((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (27 == i11) {
            d((CloudTerraceControlViewModel) obj);
        } else {
            if (49 != i11) {
                return false;
            }
            e((Boolean) obj);
        }
        return true;
    }

    private FragmentCloudTerraceControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ConstraintLayout) objArr[8], (ImageView) objArr[3], (ImageView) objArr[1], (CameraLoadingView) objArr[7], (ImageView) objArr[5], (CloudTerraceControlPanel) objArr[10], (ImageView) objArr[9], (TextView) objArr[4]);
        this.f32435s = -1L;
        this.f32421b.setTag(null);
        this.f32422c.setTag(null);
        this.f32423d.setTag(null);
        this.f32424e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32432p = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f32433q = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.f32434r = textView2;
        textView2.setTag(null);
        this.f32427i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
