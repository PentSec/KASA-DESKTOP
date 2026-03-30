package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.AreaIntrusionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAreaIntrusionRegionSettingBindingLandImpl extends ActivityAreaIntrusionRegionSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.setting_area_container, 8);
        sparseIntArray.put(R.id.setting_cover_iv, 9);
        sparseIntArray.put(R.id.action_region, 10);
        sparseIntArray.put(R.id.delete_region_lan_layout, 11);
    }

    public ActivityAreaIntrusionRegionSettingBindingLandImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, P, Q));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.L = onClickListener;
        synchronized (this) {
            this.M |= 4;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBinding
    public void e(@Nullable AreaIntrusionViewModel areaIntrusionViewModel) {
        this.I = areaIntrusionViewModel;
        synchronized (this) {
            this.M |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[PHI: r2
  0x0043: PHI (r2v3 long) = (r2v0 long), (r2v7 long) binds: [B:9:0x0021, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.M     // Catch: java.lang.Throwable -> La3
            r4 = 0
            r1.M = r4     // Catch: java.lang.Throwable -> La3
            monitor-exit(r18)     // Catch: java.lang.Throwable -> La3
            android.view.View$OnClickListener r0 = r1.L
            com.tplink.iot.viewmodel.ipcamera.setting.AreaIntrusionViewModel r6 = r1.I
            r7 = 27
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 26
            r10 = 25
            r12 = 0
            if (r7 == 0) goto L68
            long r13 = r2 & r10
            int r7 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r13 = 8
            r14 = 0
            if (r7 == 0) goto L43
            if (r6 == 0) goto L28
            androidx.databinding.ObservableBoolean r15 = r6.f59827p
            goto L29
        L28:
            r15 = r14
        L29:
            r1.updateRegistration(r12, r15)
            if (r15 == 0) goto L33
            boolean r15 = r15.get()
            goto L34
        L33:
            r15 = r12
        L34:
            if (r7 == 0) goto L3f
            if (r15 == 0) goto L3b
            r16 = 256(0x100, double:1.265E-321)
            goto L3d
        L3b:
            r16 = 128(0x80, double:6.3E-322)
        L3d:
            long r2 = r2 | r16
        L3f:
            if (r15 == 0) goto L43
            r7 = r13
            goto L44
        L43:
            r7 = r12
        L44:
            long r15 = r2 & r8
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L69
            if (r6 == 0) goto L4e
            androidx.databinding.ObservableBoolean r14 = r6.f59826o
        L4e:
            r6 = 1
            r1.updateRegistration(r6, r14)
            if (r14 == 0) goto L59
            boolean r6 = r14.get()
            goto L5a
        L59:
            r6 = r12
        L5a:
            if (r15 == 0) goto L64
            if (r6 == 0) goto L61
            r14 = 64
            goto L63
        L61:
            r14 = 32
        L63:
            long r2 = r2 | r14
        L64:
            if (r6 == 0) goto L69
            r12 = r13
            goto L69
        L68:
            r7 = r12
        L69:
            r13 = 20
            long r13 = r13 & r2
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 == 0) goto L8e
            android.view.View r6 = r1.f25587c
            r6.setOnClickListener(r0)
            android.widget.ImageView r6 = r1.f25589e
            r6.setOnClickListener(r0)
            android.widget.ImageView r6 = r1.f25591g
            r6.setOnClickListener(r0)
            android.widget.ImageView r6 = r1.f25594o
            r6.setOnClickListener(r0)
            android.widget.ImageView r6 = r1.f25596q
            r6.setOnClickListener(r0)
            android.widget.ImageView r6 = r1.f25598s
            r6.setOnClickListener(r0)
        L8e:
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 == 0) goto L98
            android.view.View r0 = r1.f25587c
            r0.setVisibility(r12)
        L98:
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La2
            android.view.View r0 = r1.f25593k
            r0.setVisibility(r7)
        La2:
            return
        La3:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> La3
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityAreaIntrusionRegionSettingBindingLandImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 16L;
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
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AreaIntrusionViewModel) obj);
        }
        return true;
    }

    private ActivityAreaIntrusionRegionSettingBindingLandImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (View) objArr[10], null, (View) objArr[5], null, (ImageView) objArr[4], null, (ImageView) objArr[3], null, (View) objArr[2], (ImageView) objArr[6], null, (ImageView) objArr[1], (RelativeLayout) objArr[11], (ImageView) objArr[7], null, (View) objArr[0], (FrameLayout) objArr[8], null, (ImageView) objArr[9], null, null, null);
        this.M = -1L;
        this.f25587c.setTag(null);
        this.f25589e.setTag(null);
        this.f25591g.setTag(null);
        this.f25593k.setTag(null);
        this.f25594o.setTag(null);
        this.f25596q.setTag(null);
        this.f25598s.setTag(null);
        this.f25600w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
