package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel;
import com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMemoryBottomDownloadOperationBindingImpl extends DialogMemoryBottomDownloadOperationBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30893k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30894o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30895g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30896i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30894o = sparseIntArray;
        sparseIntArray.put(R.id.download_title, 3);
        sparseIntArray.put(R.id.download_enter_icon, 4);
    }

    public DialogMemoryBottomDownloadOperationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f30893k, f30894o));
    }

    private boolean f(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30896i |= 2;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30896i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogMemoryBottomDownloadOperationBinding
    public void d(@Nullable MemoryDownloadViewModel memoryDownloadViewModel) {
        this.f30892f = memoryDownloadViewModel;
        synchronized (this) {
            this.f30896i |= 8;
        }
        notifyPropertyChanged(44);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogMemoryBottomDownloadOperationBinding
    public void e(@Nullable f fVar) {
        this.f30891e = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f30896i     // Catch: java.lang.Throwable -> L5b
            r2 = 0
            r14.f30896i = r2     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5b
            com.tplink.iot.viewmodel.ipcamera.memories.MemoryDownloadViewModel r4 = r14.f30892f
            r5 = 27
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 25
            r8 = 26
            r10 = 0
            r11 = 0
            if (r5 == 0) goto L45
            long r12 = r0 & r6
            int r5 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L2f
            if (r4 == 0) goto L22
            androidx.databinding.ObservableField<java.lang.String> r5 = r4.f58941e
            goto L23
        L22:
            r5 = r11
        L23:
            r14.updateRegistration(r10, r5)
            if (r5 == 0) goto L2f
            java.lang.Object r5 = r5.get()
            java.lang.String r5 = (java.lang.String) r5
            goto L30
        L2f:
            r5 = r11
        L30:
            long r12 = r0 & r8
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L44
            if (r4 == 0) goto L3a
            androidx.databinding.ObservableInt r11 = r4.f58940d
        L3a:
            r4 = 1
            r14.updateRegistration(r4, r11)
            if (r11 == 0) goto L44
            int r10 = r11.get()
        L44:
            r11 = r5
        L45:
            long r4 = r0 & r8
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L50
            com.tplink.iot.widget.camerasetting.SimpleProcessBarNewIpc r4 = r14.f30888b
            com.tplink.iot.view.ipcamera.setting.z9.a(r4, r10)
        L50:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L5a
            android.widget.TextView r0 = r14.f30889c
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r11)
        L5a:
            return
        L5b:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L5b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.DialogMemoryBottomDownloadOperationBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30896i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30896i = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else {
            if (44 != i11) {
                return false;
            }
            d((MemoryDownloadViewModel) obj);
        }
        return true;
    }

    private DialogMemoryBottomDownloadOperationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[4], (SimpleProcessBarNewIpc) objArr[2], (TextView) objArr[1], (TextView) objArr[3]);
        this.f30896i = -1L;
        this.f30888b.setTag(null);
        this.f30889c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30895g = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
