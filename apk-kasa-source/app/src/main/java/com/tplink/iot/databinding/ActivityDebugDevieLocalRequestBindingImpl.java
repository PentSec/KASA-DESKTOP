package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDebugDevieLocalRequestBindingImpl extends ActivityDebugDevieLocalRequestBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26307w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26308x;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26309p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final Spinner f26310q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private InverseBindingListener f26311r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InverseBindingListener f26312s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f26313v;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityDebugDevieLocalRequestBindingImpl.this.f26310q.getSelectedItemPosition();
            DebugDeviceLocalRequestViewModel debugDeviceLocalRequestViewModel = ActivityDebugDevieLocalRequestBindingImpl.this.f26306o;
            if (debugDeviceLocalRequestViewModel != null) {
                ObservableInt slotIdPos = debugDeviceLocalRequestViewModel.getSlotIdPos();
                if (slotIdPos != null) {
                    slotIdPos.set(selectedItemPosition);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityDebugDevieLocalRequestBindingImpl.this.f26303g.getSelectedItemPosition();
            DebugDeviceLocalRequestViewModel debugDeviceLocalRequestViewModel = ActivityDebugDevieLocalRequestBindingImpl.this.f26306o;
            if (debugDeviceLocalRequestViewModel != null) {
                ObservableInt overheatStatusPos = debugDeviceLocalRequestViewModel.getOverheatStatusPos();
                if (overheatStatusPos != null) {
                    overheatStatusPos.set(selectedItemPosition);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26308x = sparseIntArray;
        sparseIntArray.put(R.id.tv_temp_detect_test, 3);
        sparseIntArray.put(R.id.btn_temp_detect_test, 4);
        sparseIntArray.put(R.id.tv_connection_title, 5);
        sparseIntArray.put(R.id.et_tss_secret_pub, 6);
        sparseIntArray.put(R.id.et_tss_secret_pri, 7);
        sparseIntArray.put(R.id.btn_set_tss_info, 8);
        sparseIntArray.put(R.id.btn_get_tss_info, 9);
        sparseIntArray.put(R.id.btn_tss_query, 10);
    }

    public ActivityDebugDevieLocalRequestBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f26307w, f26308x));
    }

    private boolean f(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26313v |= 1;
        }
        return true;
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26313v |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDebugDevieLocalRequestBinding
    public void d(@Nullable DebugDeviceLocalRequestViewModel debugDeviceLocalRequestViewModel) {
        this.f26306o = debugDeviceLocalRequestViewModel;
        synchronized (this) {
            this.f26313v |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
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
            long r0 = r14.f26313v     // Catch: java.lang.Throwable -> L82
            r2 = 0
            r14.f26313v = r2     // Catch: java.lang.Throwable -> L82
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L82
            com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel r4 = r14.f26306o
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            r11 = 0
            if (r5 == 0) goto L49
            long r12 = r0 & r8
            int r5 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L2f
            if (r4 == 0) goto L24
            androidx.databinding.ObservableInt r5 = r4.getOverheatStatusPos()
            goto L25
        L24:
            r5 = r11
        L25:
            r14.updateRegistration(r10, r5)
            if (r5 == 0) goto L2f
            int r5 = r5.get()
            goto L30
        L2f:
            r5 = r10
        L30:
            long r12 = r0 & r6
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L4a
            if (r4 == 0) goto L3d
            androidx.databinding.ObservableInt r4 = r4.getSlotIdPos()
            goto L3e
        L3d:
            r4 = r11
        L3e:
            r12 = 1
            r14.updateRegistration(r12, r4)
            if (r4 == 0) goto L4a
            int r10 = r4.get()
            goto L4a
        L49:
            r5 = r10
        L4a:
            r12 = 8
            long r12 = r12 & r0
            int r4 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r4 == 0) goto L6d
            android.widget.Spinner r4 = r14.f26310q
            java.util.List<java.lang.Integer> r12 = com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel.SlotIds
            androidx.databinding.adapters.AbsSpinnerBindingAdapter.setEntries(r4, r12)
            android.widget.Spinner r4 = r14.f26310q
            androidx.databinding.InverseBindingListener r12 = r14.f26311r
            androidx.databinding.adapters.AdapterViewBindingAdapter.setOnItemSelectedListener(r4, r11, r11, r12)
            android.widget.Spinner r4 = r14.f26303g
            java.util.List<java.lang.String> r12 = com.tplink.iot.debug.device.DebugDeviceLocalRequestViewModel.OverheatStatus
            androidx.databinding.adapters.AbsSpinnerBindingAdapter.setEntries(r4, r12)
            android.widget.Spinner r4 = r14.f26303g
            androidx.databinding.InverseBindingListener r12 = r14.f26312s
            androidx.databinding.adapters.AdapterViewBindingAdapter.setOnItemSelectedListener(r4, r11, r11, r12)
        L6d:
            long r6 = r6 & r0
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L77
            android.widget.Spinner r4 = r14.f26310q
            androidx.databinding.adapters.AdapterViewBindingAdapter.setSelectedItemPosition(r4, r10)
        L77:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L81
            android.widget.Spinner r0 = r14.f26303g
            androidx.databinding.adapters.AdapterViewBindingAdapter.setSelectedItemPosition(r0, r5)
        L81:
            return
        L82:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L82
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDebugDevieLocalRequestBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26313v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26313v = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableInt) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((DebugDeviceLocalRequestViewModel) obj);
        return true;
    }

    private ActivityDebugDevieLocalRequestBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (MaterialButton) objArr[9], (MaterialButton) objArr[8], (MaterialButton) objArr[4], (MaterialButton) objArr[10], (TextInputEditText) objArr[7], (TextInputEditText) objArr[6], (Spinner) objArr[2], (TextView) objArr[5], (TextView) objArr[3]);
        this.f26311r = new a();
        this.f26312s = new b();
        this.f26313v = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26309p = linearLayout;
        linearLayout.setTag(null);
        Spinner spinner = (Spinner) objArr[1];
        this.f26310q = spinner;
        spinner.setTag(null);
        this.f26303g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
