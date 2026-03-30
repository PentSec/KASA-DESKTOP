package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDevicePasswordSettingBindingImpl extends FragmentDevicePasswordSettingBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32590q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32591r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32592k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final TextView f32593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f32594p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32591r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.username, 6);
        sparseIntArray.put(R.id.password, 7);
    }

    public FragmentDevicePasswordSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32590q, f32591r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32594p |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32594p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentDevicePasswordSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32589i = onClickListener;
        synchronized (this) {
            this.f32594p |= 4;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentDevicePasswordSettingBinding
    public void e(@Nullable PasswordSettingViewModel passwordSettingViewModel) {
        this.f32588g = passwordSettingViewModel;
        synchronized (this) {
            this.f32594p |= 8;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f32594p     // Catch: java.lang.Throwable -> L75
            r4 = 0
            r1.f32594p = r4     // Catch: java.lang.Throwable -> L75
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L75
            android.view.View$OnClickListener r0 = r1.f32589i
            com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel r6 = r1.f32588g
            r7 = 20
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 27
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 25
            r11 = 26
            r13 = 0
            if (r8 == 0) goto L54
            long r14 = r2 & r9
            int r8 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 0
            if (r8 == 0) goto L36
            if (r6 == 0) goto L2b
            androidx.databinding.ObservableBoolean r8 = r6.f60259f
            goto L2c
        L2b:
            r8 = r14
        L2c:
            r1.updateRegistration(r13, r8)
            if (r8 == 0) goto L36
            boolean r8 = r8.get()
            goto L37
        L36:
            r8 = r13
        L37:
            long r15 = r2 & r11
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L55
            if (r6 == 0) goto L41
            androidx.databinding.ObservableBoolean r14 = r6.f60254a
        L41:
            r6 = 1
            r1.updateRegistration(r6, r14)
            if (r14 == 0) goto L4b
            boolean r13 = r14.get()
        L4b:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r13)
            boolean r13 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
            goto L55
        L54:
            r8 = r13
        L55:
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L63
            com.tplink.libbaseui.base.widget.CameraLoadingView r6 = r1.f32582a
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r13)
            vv.b.V(r6, r11)
        L63:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L6d
            android.widget.TextView r2 = r1.f32593o
            vv.b.f0(r2, r8)
        L6d:
            if (r7 == 0) goto L74
            android.widget.Button r2 = r1.f32584c
            r2.setOnClickListener(r0)
        L74:
            return
        L75:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L75
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentDevicePasswordSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32594p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32594p = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((PasswordSettingViewModel) obj);
        }
        return true;
    }

    private FragmentDevicePasswordSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (CameraLoadingView) objArr[3], (MaterialEditText) objArr[7], (Button) objArr[2], (TextView) objArr[5], (Toolbar) objArr[4], (MaterialEditText) objArr[6]);
        this.f32594p = -1L;
        this.f32582a.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32592k = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f32593o = textView;
        textView.setTag(null);
        this.f32584c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
