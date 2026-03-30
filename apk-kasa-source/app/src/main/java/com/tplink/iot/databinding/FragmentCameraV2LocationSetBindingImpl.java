package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraLocationSetViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2LocationSetBindingImpl extends FragmentCameraV2LocationSetBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32107w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32108x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32111s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f32112v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32108x = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.location_title, 4);
        sparseIntArray.put(R.id.location_tips, 5);
        sparseIntArray.put(R.id.bottom_layout, 6);
        sparseIntArray.put(R.id.locate_show_view, 7);
        sparseIntArray.put(R.id.activity_set_location_photo, 8);
    }

    public FragmentCameraV2LocationSetBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f32107w, f32108x));
    }

    private boolean d(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32112v |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32106p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f32106p;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void e(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32105o = cameraOnBoardingViewModel;
        synchronized (this) {
            this.f32112v |= 4;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32112v;
            this.f32112v = 0L;
        }
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f32105o;
        long j12 = j11 & 21;
        String string = null;
        if (j12 != 0) {
            ObservableInt observableInt = cameraOnBoardingViewModel != null ? cameraOnBoardingViewModel.f58962g : null;
            updateRegistration(0, observableInt);
            z = (observableInt != null ? observableInt.get() : 0) > 0;
            if (j12 != 0) {
                j11 |= z ? 64L : 32L;
            }
            string = this.f32102g.getResources().getString(z ? R.string.common_retry : R.string.setting_next);
        }
        if ((16 & j11) != 0) {
            this.f32098c.setOnClickListener(this.f32110r);
            this.f32102g.setOnClickListener(this.f32111s);
        }
        if ((j11 & 21) != 0) {
            b.f0(this.f32098c, z);
            TextViewBindingAdapter.setText(this.f32102g, string);
        }
    }

    public void f(@Nullable f fVar) {
        this.f32106p = fVar;
        synchronized (this) {
            this.f32112v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void h(@Nullable CameraLocationSetViewModel cameraLocationSetViewModel) {
        this.f32104k = cameraLocationSetViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32112v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32112v = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            f((f) obj);
        } else if (150 == i11) {
            e((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((CameraLocationSetViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2LocationSetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[8], (RelativeLayout) objArr[6], (TextView) objArr[2], (RecyclerView) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (Button) objArr[1], (Toolbar) objArr[3]);
        this.f32112v = -1L;
        this.f32098c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32109q = linearLayout;
        linearLayout.setTag(null);
        this.f32102g.setTag(null);
        setRootTag(view);
        this.f32110r = new a(this, 2);
        this.f32111s = new a(this, 1);
        invalidateAll();
    }
}
