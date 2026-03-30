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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSetNameViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2NameBindingImpl extends FragmentCameraV2NameBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32143s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32144v;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32145o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InverseBindingListener f32147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32148r;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = b.e(FragmentCameraV2NameBindingImpl.this.f32135b);
            CameraOnBoardingViewModel cameraOnBoardingViewModel = FragmentCameraV2NameBindingImpl.this.f32141i;
            if (cameraOnBoardingViewModel != null) {
                ObservableField<String> observableField = cameraOnBoardingViewModel.f58958c;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32144v = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.rl_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
    }

    public FragmentCameraV2NameBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32143s, f32144v));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32148r |= 1;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32148r |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32142k;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f32148r     // Catch: java.lang.Throwable -> L63
            r2 = 0
            r11.f32148r = r2     // Catch: java.lang.Throwable -> L63
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L63
            com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel r4 = r11.f32141i
            com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSetNameViewModel r5 = r11.f32140g
            r6 = 41
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 0
            r8 = 0
            if (r6 == 0) goto L27
            if (r4 == 0) goto L1a
            androidx.databinding.ObservableField<java.lang.String> r4 = r4.f58958c
            goto L1b
        L1a:
            r4 = r8
        L1b:
            r11.updateRegistration(r7, r4)
            if (r4 == 0) goto L27
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            goto L28
        L27:
            r4 = r8
        L28:
            r9 = 50
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 == 0) goto L3f
            if (r5 == 0) goto L34
            androidx.databinding.ObservableBoolean r5 = r5.f59013a
            goto L35
        L34:
            r5 = r8
        L35:
            r10 = 1
            r11.updateRegistration(r10, r5)
            if (r5 == 0) goto L3f
            boolean r7 = r5.get()
        L3f:
            if (r9 == 0) goto L46
            android.widget.Button r5 = r11.f32134a
            r5.setEnabled(r7)
        L46:
            r9 = 32
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L5b
            android.widget.Button r0 = r11.f32134a
            android.view.View$OnClickListener r1 = r11.f32146p
            r0.setOnClickListener(r1)
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r11.f32135b
            androidx.databinding.InverseBindingListener r1 = r11.f32147q
            vv.b.T(r0, r8, r8, r8, r1)
        L5b:
            if (r6 == 0) goto L62
            com.tplink.libbaseui.base.widget.DrawableEditText r0 = r11.f32135b
            vv.b.U(r0, r4)
        L62:
            return
        L63:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L63
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraV2NameBindingImpl.executeBindings():void");
    }

    public void f(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32141i = cameraOnBoardingViewModel;
        synchronized (this) {
            this.f32148r |= 8;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    public void h(@Nullable f fVar) {
        this.f32142k = fVar;
        synchronized (this) {
            this.f32148r |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32148r != 0;
        }
    }

    public void i(@Nullable CameraSetNameViewModel cameraSetNameViewModel) {
        this.f32140g = cameraSetNameViewModel;
        synchronized (this) {
            this.f32148r |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32148r = 32L;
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
        if (163 == i11) {
            h((f) obj);
        } else if (150 == i11) {
            f((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            i((CameraSetNameViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2NameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[2], (DrawableEditText) objArr[1], (RelativeLayout) objArr[4], (Toolbar) objArr[3], (TextView) objArr[6], (TextView) objArr[5]);
        this.f32147q = new a();
        this.f32148r = -1L;
        this.f32134a.setTag(null);
        this.f32135b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32145o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32146p = new wr.a(this, 1);
        invalidateAll();
    }
}
