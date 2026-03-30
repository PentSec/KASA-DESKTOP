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
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotWifiListBindingImpl extends FragmentRobotWifiListBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @Nullable
    private final View.OnClickListener A;
    private long B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f34617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f34618s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f34619v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34620w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34621x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34622y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34623z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 8);
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_tip, 10);
        sparseIntArray.put(R.id.ssid_recycle_view, 11);
        sparseIntArray.put(R.id.ll_content, 12);
    }

    public FragmentRobotWifiListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, H, I));
    }

    private boolean d(ObservableList<WirelessScanInfoBean> observableList, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34616q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34616q;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f34616q;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f34616q;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f34616q;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    public void e(@Nullable f fVar) {
        this.f34616q = fVar;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.B;
            this.B = 0L;
        }
        RobotSetupViewModel robotSetupViewModel = this.f34615p;
        long j14 = j11 & 13;
        int i12 = 0;
        if (j14 != 0) {
            ObservableList<WirelessScanInfoBean> observableListX1 = robotSetupViewModel != null ? robotSetupViewModel.x1() : null;
            updateRegistration(0, observableListX1);
            boolean z11 = (observableListX1 != null ? observableListX1.size() : 0) == 0;
            if (j14 != 0) {
                if (z11) {
                    j12 = j11 | 32;
                    j13 = 128;
                } else {
                    j12 = j11 | 16;
                    j13 = 64;
                }
                j11 = j12 | j13;
            }
            i11 = z11 ? 0 : 8;
            if (z11) {
                i12 = 8;
            }
        } else {
            i11 = 0;
        }
        if ((8 & j11) != 0) {
            this.f34605a.setOnClickListener(this.f34623z);
            this.f34606b.setOnClickListener(this.f34620w);
            this.f34610f.setOnClickListener(this.f34622y);
            this.f34611g.setOnClickListener(this.f34621x);
            this.f34612i.setOnClickListener(this.A);
        }
        if ((j11 & 13) != 0) {
            this.f34618s.setVisibility(i12);
            this.f34619v.setVisibility(i11);
        }
    }

    public void f(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34615p = robotSetupViewModel;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(BR.robotSetupViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableList) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else {
            if (176 != i11) {
                return false;
            }
            f((RobotSetupViewModel) obj);
        }
        return true;
    }

    private FragmentRobotWifiListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[5], (Button) objArr[6], (LinearLayout) objArr[12], (RecyclerView) objArr[11], (Toolbar) objArr[8], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[10], (TextView) objArr[9]);
        this.B = -1L;
        this.f34605a.setTag(null);
        this.f34606b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f34617r = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.f34618s = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[4];
        this.f34619v = relativeLayout3;
        relativeLayout3.setTag(null);
        this.f34610f.setTag(null);
        this.f34611g.setTag(null);
        this.f34612i.setTag(null);
        setRootTag(view);
        this.f34620w = new a(this, 4);
        this.f34621x = new a(this, 2);
        this.f34622y = new a(this, 5);
        this.f34623z = new a(this, 3);
        this.A = new a(this, 1);
        invalidateAll();
    }
}
