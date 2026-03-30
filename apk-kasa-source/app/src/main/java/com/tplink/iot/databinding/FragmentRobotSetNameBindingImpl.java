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
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetNameViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.b;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotSetNameBindingImpl extends FragmentRobotSetNameBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34538r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34539s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InverseBindingListener f34541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34542q;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = b.e(FragmentRobotSetNameBindingImpl.this.f34530b);
            RobotSetupViewModel robotSetupViewModel = FragmentRobotSetNameBindingImpl.this.f34536i;
            if (robotSetupViewModel != null) {
                ObservableField<String> observableFieldY0 = robotSetupViewModel.Y0();
                if (observableFieldY0 != null) {
                    observableFieldY0.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34539s = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.rl_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
    }

    public FragmentRobotSetNameBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34538r, f34539s));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34542q |= 1;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34542q |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f34542q     // Catch: java.lang.Throwable -> L6e
            r2 = 0
            r13.f34542q = r2     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6e
            com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel r4 = r13.f34536i
            vv.f r5 = r13.f34537k
            com.tplink.iot.robot.onboarding.viewmodel.RobotSetNameViewModel r6 = r13.f34535g
            r7 = 37
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            r9 = 0
            if (r7 == 0) goto L2b
            if (r4 == 0) goto L1e
            androidx.databinding.ObservableField r4 = r4.Y0()
            goto L1f
        L1e:
            r4 = r9
        L1f:
            r13.updateRegistration(r8, r4)
            if (r4 == 0) goto L2b
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            goto L2c
        L2b:
            r4 = r9
        L2c:
            r10 = 40
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 50
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L4a
            if (r6 == 0) goto L3f
            androidx.databinding.ObservableBoolean r6 = r6.getIsNextEnable()
            goto L40
        L3f:
            r6 = r9
        L40:
            r12 = 1
            r13.updateRegistration(r12, r6)
            if (r6 == 0) goto L4a
            boolean r8 = r6.get()
        L4a:
            if (r11 == 0) goto L51
            android.widget.Button r6 = r13.f34529a
            r6.setEnabled(r8)
        L51:
            if (r10 == 0) goto L58
            android.widget.Button r6 = r13.f34529a
            r6.setOnClickListener(r5)
        L58:
            if (r7 == 0) goto L5f
            com.tplink.libbaseui.base.widget.DrawableEditText r5 = r13.f34530b
            vv.b.U(r5, r4)
        L5f:
            r4 = 32
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6d
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r13.f34530b
            androidx.databinding.InverseBindingListener r1 = r13.f34541p
            vv.b.T(r0, r9, r9, r9, r1)
        L6d:
            return
        L6e:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotSetNameBindingImpl.executeBindings():void");
    }

    public void f(@Nullable f fVar) {
        this.f34537k = fVar;
        synchronized (this) {
            this.f34542q |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void h(@Nullable RobotSetupViewModel robotSetupViewModel) {
        this.f34536i = robotSetupViewModel;
        synchronized (this) {
            this.f34542q |= 4;
        }
        notifyPropertyChanged(BR.robotSetupViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34542q != 0;
        }
    }

    public void i(@Nullable RobotSetNameViewModel robotSetNameViewModel) {
        this.f34535g = robotSetNameViewModel;
        synchronized (this) {
            this.f34542q |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34542q = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (176 == i11) {
            h((RobotSetupViewModel) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            i((RobotSetNameViewModel) obj);
        }
        return true;
    }

    private FragmentRobotSetNameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[2], (DrawableEditText) objArr[1], (RelativeLayout) objArr[4], (Toolbar) objArr[3], (TextView) objArr[6], (TextView) objArr[5]);
        this.f34541p = new a();
        this.f34542q = -1L;
        this.f34529a.setTag(null);
        this.f34530b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34540o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
