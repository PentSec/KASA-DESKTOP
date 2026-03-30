package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotJoinNetworkBindingImpl extends FragmentRobotJoinNetworkBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34316y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34317z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34318s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InverseBindingListener f34319v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InverseBindingListener f34320w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f34321x;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentRobotJoinNetworkBindingImpl.this.f34304b);
            RobotNetworkViewModel robotNetworkViewModel = FragmentRobotJoinNetworkBindingImpl.this.f34314q;
            if (robotNetworkViewModel != null) {
                ObservableField<String> observableFieldX1 = robotNetworkViewModel.x1();
                if (observableFieldX1 != null) {
                    observableFieldX1.set(strE);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentRobotJoinNetworkBindingImpl.this.f34305c);
            RobotNetworkViewModel robotNetworkViewModel = FragmentRobotJoinNetworkBindingImpl.this.f34314q;
            if (robotNetworkViewModel != null) {
                ObservableField<String> observableFieldR1 = robotNetworkViewModel.r1();
                if (observableFieldR1 != null) {
                    observableFieldR1.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34317z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_title_msg, 6);
        sparseIntArray.put(R.id.layout_name_and_password, 7);
        sparseIntArray.put(R.id.iv_network_name, 8);
        sparseIntArray.put(R.id.bottom_divider, 9);
        sparseIntArray.put(R.id.iv_network_password, 10);
        sparseIntArray.put(R.id.tv_password_tip, 11);
    }

    public FragmentRobotJoinNetworkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f34316y, f34317z));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34321x |= 2;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f34321x |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f34321x     // Catch: java.lang.Throwable -> L89
            r2 = 0
            r15.f34321x = r2     // Catch: java.lang.Throwable -> L89
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L89
            android.view.View$OnClickListener r4 = r15.f34315r
            com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel r5 = r15.f34314q
            r6 = 20
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 27
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 26
            r10 = 25
            r12 = 0
            if (r7 == 0) goto L56
            long r13 = r0 & r10
            int r7 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r7 == 0) goto L38
            if (r5 == 0) goto L2a
            androidx.databinding.ObservableField r7 = r5.x1()
            goto L2b
        L2a:
            r7 = r12
        L2b:
            r13 = 0
            r15.updateRegistration(r13, r7)
            if (r7 == 0) goto L38
            java.lang.Object r7 = r7.get()
            java.lang.String r7 = (java.lang.String) r7
            goto L39
        L38:
            r7 = r12
        L39:
            long r13 = r0 & r8
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L54
            if (r5 == 0) goto L46
            androidx.databinding.ObservableField r5 = r5.r1()
            goto L47
        L46:
            r5 = r12
        L47:
            r13 = 1
            r15.updateRegistration(r13, r5)
            if (r5 == 0) goto L54
            java.lang.Object r5 = r5.get()
            java.lang.String r5 = (java.lang.String) r5
            goto L58
        L54:
            r5 = r12
            goto L58
        L56:
            r5 = r12
            r7 = r5
        L58:
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 == 0) goto L62
            com.tplink.libbaseui.base.widget.DrawableEditText r10 = r15.f34304b
            vv.b.U(r10, r7)
        L62:
            r10 = 16
            long r10 = r10 & r0
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L77
            com.tplink.libbaseui.base.widget.DrawableEditText r7 = r15.f34304b
            androidx.databinding.InverseBindingListener r10 = r15.f34319v
            vv.b.T(r7, r12, r12, r12, r10)
            com.tplink.libbaseui.base.widget.DrawableEditText r7 = r15.f34305c
            androidx.databinding.InverseBindingListener r10 = r15.f34320w
            vv.b.T(r7, r12, r12, r12, r10)
        L77:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L81
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r15.f34305c
            vv.b.U(r0, r5)
        L81:
            if (r6 == 0) goto L88
            androidx.appcompat.widget.AppCompatTextView r0 = r15.f34310i
            r0.setOnClickListener(r4)
        L88:
            return
        L89:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L89
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotJoinNetworkBindingImpl.executeBindings():void");
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f34315r = onClickListener;
        synchronized (this) {
            this.f34321x |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void h(@Nullable RobotNetworkViewModel robotNetworkViewModel) {
        this.f34314q = robotNetworkViewModel;
        synchronized (this) {
            this.f34321x |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34321x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34321x = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return d((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            f((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((RobotNetworkViewModel) obj);
        }
        return true;
    }

    private FragmentRobotJoinNetworkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (View) objArr[9], (DrawableEditText) objArr[1], (DrawableEditText) objArr[2], (AppCompatImageView) objArr[8], (AppCompatImageView) objArr[10], (ConstraintLayout) objArr[7], (Toolbar) objArr[4], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[6]);
        this.f34319v = new a();
        this.f34320w = new b();
        this.f34321x = -1L;
        this.f34304b.setTag(null);
        this.f34305c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34318s = constraintLayout;
        constraintLayout.setTag(null);
        this.f34310i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
