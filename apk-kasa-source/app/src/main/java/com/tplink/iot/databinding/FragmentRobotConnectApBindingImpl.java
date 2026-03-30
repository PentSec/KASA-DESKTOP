package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotConnectApBindingImpl extends FragmentRobotConnectApBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34099q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34100r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f34101k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34102o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34103p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34100r = sparseIntArray;
        sparseIntArray.put(R.id.image_star, 2);
        sparseIntArray.put(R.id.qs_device_ripple_bg, 3);
        sparseIntArray.put(R.id.qs_device, 4);
        sparseIntArray.put(R.id.qs_device_led, 5);
        sparseIntArray.put(R.id.qs_tv_status, 6);
    }

    public FragmentRobotConnectApBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34099q, f34100r));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f34098i;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34098i = fVar;
        synchronized (this) {
            this.f34103p |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34097g = robotSetupViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34103p;
            this.f34103p = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f34092b.setOnClickListener(this.f34102o);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34103p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34103p = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (176 == i11) {
            e((RobotSetupViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentRobotConnectApBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (ImageView) objArr[5], (TPRippleBackground) objArr[3], (TextView) objArr[6]);
        this.f34103p = -1L;
        this.f34092b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f34101k = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        this.f34102o = new a(this, 1);
        invalidateAll();
    }
}
