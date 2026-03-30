package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public class ViewPreviewDisplayBindingImpl extends ViewPreviewDisplayBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M = null;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final ConstraintLayout A;

    @NonNull
    private final RoundImageView B;

    @NonNull
    private final View H;

    @NonNull
    private final ImageView I;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.live_surface_view, 10);
        sparseIntArray.put(R.id.preview_cover, 11);
        sparseIntArray.put(R.id.iv_too_many_user_mask, 12);
        sparseIntArray.put(R.id.camera_play_btn, 13);
        sparseIntArray.put(R.id.tv_too_many_user, 14);
        sparseIntArray.put(R.id.offline_tag, 15);
        sparseIntArray.put(R.id.camera_offline_mask, 16);
        sparseIntArray.put(R.id.device_info, 17);
    }

    public ViewPreviewDisplayBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, M, P));
    }

    private boolean j(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    private boolean l(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 8;
        }
        return true;
    }

    private boolean m(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean o(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 4;
        }
        return true;
    }

    private boolean p(MutableLiveData<DisplayViewState> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ViewPreviewDisplayBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f38756w = mutableLiveData;
        synchronized (this) {
            this.L |= 1;
        }
        notifyPropertyChanged(BR.liveTagLiveData);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewPreviewDisplayBinding
    public void e(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(3, mutableLiveData);
        this.f38758y = mutableLiveData;
        synchronized (this) {
            this.L |= 8;
        }
        notifyPropertyChanged(BR.previewCoverEvent);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ViewPreviewDisplayBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ViewPreviewDisplayBinding
    public void f(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f38759z = mutableLiveData;
        synchronized (this) {
            this.L |= 2;
        }
        notifyPropertyChanged(BR.previewCoverVisibility);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewPreviewDisplayBinding
    public void h(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(2, mutableLiveData);
        this.f38757x = mutableLiveData;
        synchronized (this) {
            this.L |= 4;
        }
        notifyPropertyChanged(BR.speedTagLiveData);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.L != 0;
        }
    }

    @Override // com.tplink.iot.databinding.ViewPreviewDisplayBinding
    public void i(@Nullable MutableLiveData<DisplayViewState> mutableLiveData) {
        updateLiveDataRegistration(4, mutableLiveData);
        this.f38755v = mutableLiveData;
        synchronized (this) {
            this.L |= 16;
        }
        notifyPropertyChanged(BR.viewState);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return m((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return o((MutableLiveData) obj, i12);
        }
        if (i11 == 3) {
            return l((MutableLiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return p((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (126 == i11) {
            d((MutableLiveData) obj);
        } else if (165 == i11) {
            f((MutableLiveData) obj);
        } else if (191 == i11) {
            h((MutableLiveData) obj);
        } else if (164 == i11) {
            e((MutableLiveData) obj);
        } else {
            if (222 != i11) {
                return false;
            }
            i((MutableLiveData) obj);
        }
        return true;
    }

    private ViewPreviewDisplayBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (LinearLayout) objArr[2], (RoundImageView) objArr[16], (ImageView) objArr[13], (TextView) objArr[3], (TextView) objArr[17], (TextView) objArr[8], (RoundImageView) objArr[12], (FrameLayout) objArr[10], (TextView) objArr[6], (TextView) objArr[15], (View) objArr[11], (ImageView) objArr[5], (TextView) objArr[14], (TextView) objArr[4]);
        this.L = -1L;
        this.f38741a.setTag(null);
        this.f38744d.setTag(null);
        this.f38746f.setTag(null);
        this.f38749k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        RoundImageView roundImageView = (RoundImageView) objArr[1];
        this.B = roundImageView;
        roundImageView.setTag(null);
        View view2 = (View) objArr[7];
        this.H = view2;
        view2.setTag(null);
        ImageView imageView = (ImageView) objArr[9];
        this.I = imageView;
        imageView.setTag(null);
        this.f38752q.setTag(null);
        this.f38754s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
