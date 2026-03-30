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
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDevicePasswordCheckBindingImpl extends FragmentDevicePasswordCheckBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32577q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32578r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32579k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final TextView f32580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f32581p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32578r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.password, 7);
    }

    public FragmentDevicePasswordCheckBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32577q, f32578r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32581p |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32581p |= 2;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32581p |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentDevicePasswordCheckBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32576i = onClickListener;
        synchronized (this) {
            this.f32581p |= 8;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentDevicePasswordCheckBinding
    public void e(@Nullable PasswordSettingViewModel passwordSettingViewModel) {
        this.f32575g = passwordSettingViewModel;
        synchronized (this) {
            this.f32581p |= 16;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f32581p     // Catch: java.lang.Throwable -> Lb0
            r4 = 0
            r1.f32581p = r4     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lb0
            android.view.View$OnClickListener r0 = r1.f32576i
            com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel r6 = r1.f32575g
            r7 = 40
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 55
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 50
            r11 = 52
            r13 = 49
            r15 = 0
            r16 = 0
            if (r8 == 0) goto L79
            long r17 = r2 & r13
            int r8 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r8 == 0) goto L3c
            if (r6 == 0) goto L2e
            androidx.databinding.ObservableField<java.lang.String> r8 = r6.f60255b
            goto L30
        L2e:
            r8 = r16
        L30:
            r1.updateRegistration(r15, r8)
            if (r8 == 0) goto L3c
            java.lang.Object r8 = r8.get()
            java.lang.String r8 = (java.lang.String) r8
            goto L3e
        L3c:
            r8 = r16
        L3e:
            long r17 = r2 & r9
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L56
            if (r6 == 0) goto L49
            androidx.databinding.ObservableBoolean r15 = r6.f60259f
            goto L4b
        L49:
            r15 = r16
        L4b:
            r13 = 1
            r1.updateRegistration(r13, r15)
            if (r15 == 0) goto L56
            boolean r13 = r15.get()
            goto L57
        L56:
            r13 = 0
        L57:
            long r14 = r2 & r11
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L7c
            if (r6 == 0) goto L62
            androidx.databinding.ObservableBoolean r6 = r6.f60254a
            goto L64
        L62:
            r6 = r16
        L64:
            r14 = 2
            r1.updateRegistration(r14, r6)
            if (r6 == 0) goto L6f
            boolean r15 = r6.get()
            goto L70
        L6f:
            r15 = 0
        L70:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r15)
            boolean r15 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
            goto L7d
        L79:
            r8 = r16
            r13 = 0
        L7c:
            r15 = 0
        L7d:
            if (r7 == 0) goto L89
            android.widget.TextView r6 = r1.f32569a
            r6.setOnClickListener(r0)
            android.widget.Button r6 = r1.f32572d
            r6.setOnClickListener(r0)
        L89:
            long r6 = r2 & r11
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L98
            com.tplink.libbaseui.base.widget.CameraLoadingView r0 = r1.f32570b
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r15)
            vv.b.V(r0, r6)
        L98:
            long r6 = r2 & r9
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto La3
            android.widget.TextView r0 = r1.f32580o
            vv.b.f0(r0, r13)
        La3:
            r6 = 49
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Laf
            android.widget.TextView r0 = r1.f32574f
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r8)
        Laf:
            return
        Lb0:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lb0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentDevicePasswordCheckBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32581p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32581p = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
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

    private FragmentDevicePasswordCheckBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[3], (CameraLoadingView) objArr[5], (MaterialEditText) objArr[7], (Button) objArr[4], (Toolbar) objArr[6], (TextView) objArr[1]);
        this.f32581p = -1L;
        this.f32569a.setTag(null);
        this.f32570b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32579k = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f32580o = textView;
        textView.setTag(null);
        this.f32572d.setTag(null);
        this.f32574f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
