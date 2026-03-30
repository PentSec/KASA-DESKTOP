package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomSelectViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2RoomSelectBindingImpl extends FragmentCameraV2RoomSelectBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32234q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32235r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32236k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f32238p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32235r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.location_title, 3);
        sparseIntArray.put(R.id.bottom_layout, 4);
        sparseIntArray.put(R.id.device_place_list, 5);
    }

    public FragmentCameraV2RoomSelectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32234q, f32235r));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32233i;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32232g = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32233i = fVar;
        synchronized (this) {
            this.f32238p |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32238p;
            this.f32238p = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32229d.setOnClickListener(this.f32237o);
        }
    }

    public void f(@Nullable CameraRoomSelectViewModel cameraRoomSelectViewModel) {
        this.f32231f = cameraRoomSelectViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32238p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32238p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else if (150 == i11) {
            d((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((CameraRoomSelectViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2RoomSelectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[4], (RecyclerView) objArr[5], (TextView) objArr[3], (Button) objArr[1], (Toolbar) objArr[2]);
        this.f32238p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32236k = linearLayout;
        linearLayout.setTag(null);
        this.f32229d.setTag(null);
        setRootTag(view);
        this.f32237o = new a(this, 1);
        invalidateAll();
    }
}
