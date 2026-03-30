package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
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
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiInputPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotWifiInputPwdBindingImpl extends FragmentRobotWifiInputPwdBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34598v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34599w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34600x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InverseBindingListener f34601y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InverseBindingListener f34602z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = FragmentRobotWifiInputPwdBindingImpl.this.f34585b.isChecked();
            RobotSetupViewModel robotSetupViewModel = FragmentRobotWifiInputPwdBindingImpl.this.f34595q;
            if (robotSetupViewModel != null) {
                ObservableBoolean isSavePwd = robotSetupViewModel.getIsSavePwd();
                if (isSavePwd != null) {
                    isSavePwd.set(zIsChecked);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentRobotWifiInputPwdBindingImpl.this.f34586c);
            RobotSetupViewModel robotSetupViewModel = FragmentRobotWifiInputPwdBindingImpl.this.f34595q;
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
        H = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.scrollview, 7);
        sparseIntArray.put(R.id.rl_content, 8);
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_content, 10);
        sparseIntArray.put(R.id.tv_tip, 11);
    }

    public FragmentRobotWifiInputPwdBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, B, H));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34597s;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f34597s;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotWifiInputPwdBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    public void i(@Nullable f fVar) {
        this.f34597s = fVar;
        synchronized (this) {
            this.A |= 16;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 128L;
        }
        requestRebind();
    }

    public void j(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34595q = robotSetupViewModel;
        synchronized (this) {
            this.A |= 32;
        }
        notifyPropertyChanged(BR.robotSetupViewModel);
        super.requestRebind();
    }

    public void l(@Nullable RobotWifiInputPwdViewModel robotWifiInputPwdViewModel) {
        this.f34596r = robotWifiInputPwdViewModel;
        synchronized (this) {
            this.A |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            i((f) obj);
        } else if (176 == i11) {
            j((RobotSetupViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            l((RobotWifiInputPwdViewModel) obj);
        }
        return true;
    }

    private FragmentRobotWifiInputPwdBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (Button) objArr[5], (CheckBox) objArr[4], (DrawableEditText) objArr[3], (LinearLayout) objArr[8], (ScrollView) objArr[7], (Toolbar) objArr[6], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[11], (TextView) objArr[9]);
        this.f34601y = new a();
        this.f34602z = new b();
        this.A = -1L;
        this.f34584a.setTag(null);
        this.f34585b.setTag(null);
        this.f34586c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34598v = linearLayout;
        linearLayout.setTag(null);
        this.f34591i.setTag(null);
        this.f34592k.setTag(null);
        setRootTag(view);
        this.f34599w = new wr.a(this, 2);
        this.f34600x = new wr.a(this, 1);
        invalidateAll();
    }
}
