package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.CloudTerraceControlPanel;
import io.reactivex.subjects.PublishSubject;
import iz.j0;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentMarkPositionAddBindingImpl extends FragmentMarkPositionAddBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33457v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33458w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final FrameLayout f33459r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33460s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33458w = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 4);
        sparseIntArray.put(R.id.mtb_title, 5);
        sparseIntArray.put(R.id.fl_add_viewpoint, 6);
        sparseIntArray.put(R.id.rv_pan_mark_point, 7);
        sparseIntArray.put(R.id.loading_view, 8);
    }

    public FragmentMarkPositionAddBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f33457v, f33458w));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f33460s |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentMarkPositionAddBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33453k = onClickListener;
        synchronized (this) {
            this.f33460s |= 8;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentMarkPositionAddBinding
    public void e(@Nullable PublishSubject<Integer> publishSubject) {
        this.f33456q = publishSubject;
        synchronized (this) {
            this.f33460s |= 4;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33460s;
            this.f33460s = 0L;
        }
        PublishSubject<Integer> publishSubject = this.f33456q;
        View.OnClickListener onClickListener = this.f33453k;
        ViewPointSettingViewModel viewPointSettingViewModel = this.f33455p;
        View.OnClickListener onClickListener2 = null;
        float f11 = 0.0f;
        if ((j11 & 57) != 0) {
            ObservableBoolean observableBoolean = viewPointSettingViewModel != null ? viewPointSettingViewModel.f61365p : null;
            updateRegistration(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.get() : false;
            if ((j11 & 49) != 0) {
                j11 |= z ? 128L : 64L;
            }
            if ((j11 & 57) != 0) {
                j11 |= z ? 512L : 256L;
            }
            if ((j11 & 49) != 0) {
                f11 = z ? 1.0f : 0.5f;
            }
        }
        long j12 = j11 & 57;
        if (j12 != 0) {
            if (!z) {
                onClickListener = null;
            }
            onClickListener2 = onClickListener;
        }
        if ((j11 & 49) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f33449e.setAlpha(f11);
            this.f33450f.setAlpha(f11);
        }
        if (j12 != 0) {
            this.f33449e.setOnClickListener(onClickListener2);
            this.f33450f.setOnClickListener(onClickListener2);
        }
        if ((j11 & 36) != 0) {
            j0.f(this.f33452i, publishSubject);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentMarkPositionAddBinding
    public void f(@Nullable ViewPointSettingViewModel viewPointSettingViewModel) {
        this.f33455p = viewPointSettingViewModel;
        synchronized (this) {
            this.f33460s |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33460s != 0;
        }
    }

    public void i(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f33454o = onLongClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33460s = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (130 == i11) {
            i((View.OnLongClickListener) obj);
        } else if (171 == i11) {
            e((PublishSubject) obj);
        } else if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((ViewPointSettingViewModel) obj);
        }
        return true;
    }

    private FragmentMarkPositionAddBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[6], (CameraLoadingView) objArr[8], (Toolbar) objArr[4], (TextView) objArr[5], (Button) objArr[3], (CloudTerraceControlPanel) objArr[2], (RecyclerView) objArr[7], (VideoSurfaceViewLayout) objArr[1]);
        this.f33460s = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f33459r = frameLayout;
        frameLayout.setTag(null);
        this.f33449e.setTag(null);
        this.f33450f.setTag(null);
        this.f33452i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
