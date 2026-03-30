package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.targettrack.TargetTrackViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTargetTrackBindingImpl extends ActivityTargetTrackBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30157p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30158q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30159i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final CameraLoadingView f30160k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30161o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30158q = sparseIntArray;
        sparseIntArray.put(R.id.textView8, 3);
        sparseIntArray.put(R.id.target_track_tip_tv, 4);
        sparseIntArray.put(R.id.target_track_care_title_tv, 5);
        sparseIntArray.put(R.id.target_track_care_rl, 6);
        sparseIntArray.put(R.id.target_track_human_switch, 7);
    }

    public ActivityTargetTrackBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30157p, f30158q));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30161o |= 2;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30161o |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityTargetTrackBinding
    public void d(@Nullable TargetTrackViewModel targetTrackViewModel) {
        this.f30156g = targetTrackViewModel;
        synchronized (this) {
            this.f30161o |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f30161o;
            this.f30161o = 0L;
        }
        TargetTrackViewModel targetTrackViewModel = this.f30156g;
        boolean zSafeUnbox2 = false;
        if ((15 & j11) != 0) {
            if ((j11 & 13) != 0) {
                MutableLiveData<Boolean> mutableLiveDataU = targetTrackViewModel != null ? targetTrackViewModel.U() : null;
                updateLiveDataRegistration(0, mutableLiveDataU);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataU != null ? mutableLiveDataU.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 14) != 0) {
                MutableLiveData<Boolean> mutableLiveDataZ = targetTrackViewModel != null ? targetTrackViewModel.Z() : null;
                updateLiveDataRegistration(1, mutableLiveDataZ);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataZ != null ? mutableLiveDataZ.getValue() : null);
            }
        } else {
            zSafeUnbox = false;
        }
        if ((14 & j11) != 0) {
            b.V(this.f30160k, Boolean.valueOf(zSafeUnbox2));
        }
        if ((j11 & 13) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f30153d, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30161o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30161o = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((TargetTrackViewModel) obj);
        return true;
    }

    private ActivityTargetTrackBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RelativeLayout) objArr[6], (TextView) objArr[5], (CheckBox) objArr[7], (NoninteractiveCheckBox) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.f30161o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30159i = linearLayout;
        linearLayout.setTag(null);
        CameraLoadingView cameraLoadingView = (CameraLoadingView) objArr[2];
        this.f30160k = cameraLoadingView;
        cameraLoadingView.setTag(null);
        this.f30153d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
