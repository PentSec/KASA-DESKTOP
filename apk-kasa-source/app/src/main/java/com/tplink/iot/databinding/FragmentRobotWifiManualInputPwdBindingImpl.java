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
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiManualInputPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotWifiManualInputPwdBindingImpl extends FragmentRobotWifiManualInputPwdBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34636y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34637z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34639s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InverseBindingListener f34640v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InverseBindingListener f34641w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f34642x;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentRobotWifiManualInputPwdBindingImpl.this.f34625b);
            RobotSetupViewModel robotSetupViewModel = FragmentRobotWifiManualInputPwdBindingImpl.this.f34633o;
            if (robotSetupViewModel != null) {
                ObservableField<String> observableFieldV1 = robotSetupViewModel.v1();
                if (observableFieldV1 != null) {
                    observableFieldV1.set(strE);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentRobotWifiManualInputPwdBindingImpl.this.f34626c);
            RobotSetupViewModel robotSetupViewModel = FragmentRobotWifiManualInputPwdBindingImpl.this.f34633o;
            if (robotSetupViewModel != null) {
                ObservableField<String> observableFieldI1 = robotSetupViewModel.i1();
                if (observableFieldI1 != null) {
                    observableFieldI1.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34637z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.rl_content, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_tip_name, 7);
        sparseIntArray.put(R.id.tv_tip_password, 8);
        sparseIntArray.put(R.id.tv_password_tip, 9);
    }

    public FragmentRobotWifiManualInputPwdBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34636y, f34637z));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34642x |= 1;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34642x |= 4;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34642x |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f34635q;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotWifiManualInputPwdBindingImpl.executeBindings():void");
    }

    public void h(@Nullable f fVar) {
        this.f34635q = fVar;
        synchronized (this) {
            this.f34642x |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34642x != 0;
        }
    }

    public void i(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34633o = robotSetupViewModel;
        synchronized (this) {
            this.f34642x |= 16;
        }
        notifyPropertyChanged(BR.robotSetupViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34642x = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable RobotWifiManualInputPwdViewModel robotWifiManualInputPwdViewModel) {
        this.f34634p = robotWifiManualInputPwdViewModel;
        synchronized (this) {
            this.f34642x |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            h((f) obj);
        } else if (176 == i11) {
            i((RobotSetupViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            j((RobotWifiManualInputPwdViewModel) obj);
        }
        return true;
    }

    private FragmentRobotWifiManualInputPwdBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (Button) objArr[3], (DrawableEditText) objArr[1], (DrawableEditText) objArr[2], (RelativeLayout) objArr[5], (Toolbar) objArr[4], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[6]);
        this.f34640v = new a();
        this.f34641w = new b();
        this.f34642x = -1L;
        this.f34624a.setTag(null);
        this.f34625b.setTag(null);
        this.f34626c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34638r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f34639s = new wr.a(this, 1);
        invalidateAll();
    }
}
