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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomCustomViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2RoomCustomBindingImpl extends FragmentCameraV2RoomCustomBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32221r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32222s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f32225q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32222s = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.draw_edit_text, 4);
        sparseIntArray.put(R.id.flow_tag_layout, 5);
        sparseIntArray.put(R.id.bottom_layout, 6);
    }

    public FragmentCameraV2RoomCustomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32221r, f32222s));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32220k;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32219i = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32220k = fVar;
        synchronized (this) {
            this.f32225q |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32225q;
            this.f32225q = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32215d.setOnClickListener(this.f32224p);
        }
    }

    public void f(@Nullable CameraRoomCustomViewModel cameraRoomCustomViewModel) {
        this.f32218g = cameraRoomCustomViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32225q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32225q = 8L;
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
            f((CameraRoomCustomViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2RoomCustomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[6], (DrawableEditText) objArr[4], (FlowTagLayout) objArr[5], (Button) objArr[1], (Toolbar) objArr[2], (TextView) objArr[3]);
        this.f32225q = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32223o = linearLayout;
        linearLayout.setTag(null);
        this.f32215d.setTag(null);
        setRootTag(view);
        this.f32224p = new a(this, 1);
        invalidateAll();
    }
}
