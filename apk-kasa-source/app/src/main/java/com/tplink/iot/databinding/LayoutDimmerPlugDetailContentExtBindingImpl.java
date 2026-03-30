package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbPresetsView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutDimmerPlugDetailContentExtBindingImpl extends LayoutDimmerPlugDetailContentExtBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37107v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37108w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final FrameLayout f37109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f37110s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37108w = sparseIntArray;
        sparseIntArray.put(R.id.diffuse_view, 7);
        sparseIntArray.put(R.id.ll_switch_bg, 8);
        sparseIntArray.put(R.id.brightness_preset_view, 9);
        sparseIntArray.put(R.id.brightness_controller, 10);
    }

    public LayoutDimmerPlugDetailContentExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f37107v, f37108w));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37110s |= 1;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37110s |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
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
            long r2 = r1.f37110s     // Catch: java.lang.Throwable -> Lc2
            r4 = 0
            r1.f37110s = r4     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lc2
            com.tplink.iot.devices.dimmerplug.viewmodel.DimmerPlugDetailViewModel r0 = r1.f37106q
            android.view.View$OnClickListener r6 = r1.f37105p
            r7 = 23
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 22
            r10 = 21
            r12 = 0
            r13 = 0
            if (r7 == 0) goto L8f
            long r14 = r2 & r10
            int r7 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r7 == 0) goto L37
            if (r0 == 0) goto L28
            androidx.databinding.ObservableBoolean r7 = r0.getIsSupportBrightness()
            goto L29
        L28:
            r7 = r13
        L29:
            r1.updateRegistration(r12, r7)
            if (r7 == 0) goto L33
            boolean r7 = r7.get()
            goto L34
        L33:
            r7 = r12
        L34:
            r14 = r7 ^ 1
            goto L39
        L37:
            r7 = r12
            r14 = r7
        L39:
            long r15 = r2 & r8
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L8d
            if (r0 == 0) goto L45
            androidx.databinding.ObservableBoolean r13 = r0.getIsSwitchOn()
        L45:
            r0 = 1
            r1.updateRegistration(r0, r13)
            if (r13 == 0) goto L4f
            boolean r12 = r13.get()
        L4f:
            if (r15 == 0) goto L5f
            if (r12 == 0) goto L59
            r15 = 64
            long r2 = r2 | r15
            r15 = 256(0x100, double:1.265E-321)
            goto L5e
        L59:
            r15 = 32
            long r2 = r2 | r15
            r15 = 128(0x80, double:6.3E-322)
        L5e:
            long r2 = r2 | r15
        L5f:
            android.widget.TextView r0 = r1.f37104o
            android.content.res.Resources r0 = r0.getResources()
            if (r12 == 0) goto L6b
            r13 = 2131961782(0x7f1327b6, float:1.956027E38)
            goto L6e
        L6b:
            r13 = 2131961783(0x7f1327b7, float:1.9560273E38)
        L6e:
            java.lang.String r0 = r0.getString(r13)
            r13 = r0
            android.widget.TextView r0 = r1.f37103k
            android.content.res.Resources r0 = r0.getResources()
            if (r12 == 0) goto L7f
            r12 = 2131953903(0x7f1308ef, float:1.954429E38)
            goto L82
        L7f:
            r12 = 2131953901(0x7f1308ed, float:1.9544286E38)
        L82:
            java.lang.String r0 = r0.getString(r12)
            r12 = r7
            r17 = r13
            r13 = r0
            r0 = r17
            goto L91
        L8d:
            r12 = r7
            goto L90
        L8f:
            r14 = r12
        L90:
            r0 = r13
        L91:
            r15 = 24
            long r15 = r15 & r2
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto La2
            android.widget.ImageView r7 = r1.f37098d
            r7.setOnClickListener(r6)
            android.widget.LinearLayout r7 = r1.f37102i
            r7.setOnClickListener(r6)
        La2:
            long r6 = r2 & r10
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto Lb2
            android.widget.LinearLayout r6 = r1.f37099e
            com.tplink.iot.Utils.extension.b.k(r6, r12)
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f37100f
            com.tplink.iot.Utils.extension.b.k(r6, r14)
        Lb2:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lc1
            android.widget.TextView r2 = r1.f37103k
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r2, r13)
            android.widget.TextView r2 = r1.f37104o
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r2, r0)
        Lc1:
            return
        Lc2:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lc2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutDimmerPlugDetailContentExtBindingImpl.executeBindings():void");
    }

    public void f(@Nullable DimmerPlugDetailViewModel dimmerPlugDetailViewModel) {
        this.f37106q = dimmerPlugDetailViewModel;
        synchronized (this) {
            this.f37110s |= 4;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    public void h(@Nullable View.OnClickListener onClickListener) {
        this.f37105p = onClickListener;
        synchronized (this) {
            this.f37110s |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37110s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37110s = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            f((DimmerPlugDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutDimmerPlugDetailContentExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (BrightnessControllerLayout) objArr[10], (BulbPresetsView) objArr[9], (DiffuseViewV2) objArr[7], (ImageView) objArr[2], (LinearLayout) objArr[6], (ConstraintLayout) objArr[1], (LinearLayout) objArr[8], (LinearLayout) objArr[3], (TextView) objArr[4], (TextView) objArr[5]);
        this.f37110s = -1L;
        this.f37098d.setTag(null);
        this.f37099e.setTag(null);
        this.f37100f.setTag(null);
        this.f37102i.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f37109r = frameLayout;
        frameLayout.setTag(null);
        this.f37103k.setTag(null);
        this.f37104o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
