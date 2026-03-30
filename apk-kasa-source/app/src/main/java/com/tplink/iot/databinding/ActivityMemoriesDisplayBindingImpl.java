package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMemoriesDisplayBindingImpl extends ActivityMemoriesDisplayBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28218i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28219k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28221g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28219k = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.fragment_viewpager, 4);
    }

    public ActivityMemoriesDisplayBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f28218i, f28219k));
    }

    private boolean e(ObservableField<CharSequence> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28221g |= 2;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28221g |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28221g |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesDisplayBinding
    public void d(@Nullable MemoriesViewModel memoriesViewModel) {
        this.f28217e = memoriesViewModel;
        synchronized (this) {
            this.f28221g |= 8;
        }
        notifyPropertyChanged(BR.memoriesViewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080 A[PHI: r2
  0x0080: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:33:0x005f, B:46:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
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
            long r2 = r1.f28221g     // Catch: java.lang.Throwable -> L9f
            r4 = 0
            r1.f28221g = r4     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L9f
            com.tplink.iot.viewmodel.ipcamera.memories.MemoriesViewModel r0 = r1.f28217e
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 29
            r9 = 26
            r11 = 128(0x80, double:6.3E-322)
            r14 = 0
            if (r6 == 0) goto L59
            long r15 = r2 & r9
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L33
            if (r0 == 0) goto L25
            androidx.databinding.ObservableField<java.lang.CharSequence> r6 = r0.f58927o
            goto L26
        L25:
            r6 = 0
        L26:
            r15 = 1
            r1.updateRegistration(r15, r6)
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.get()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            goto L34
        L33:
            r6 = 0
        L34:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L57
            if (r0 == 0) goto L3f
            androidx.databinding.ObservableBoolean r13 = r0.f58929q
            goto L40
        L3f:
            r13 = 0
        L40:
            r9 = 2
            r1.updateRegistration(r9, r13)
            if (r13 == 0) goto L4b
            boolean r9 = r13.get()
            goto L4c
        L4b:
            r9 = r14
        L4c:
            if (r15 == 0) goto L5b
            if (r9 == 0) goto L55
            r17 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r17
            goto L5b
        L55:
            long r2 = r2 | r11
            goto L5b
        L57:
            r9 = r14
            goto L5b
        L59:
            r9 = r14
            r6 = 0
        L5b:
            long r10 = r2 & r11
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L80
            if (r0 == 0) goto L66
            androidx.databinding.ObservableBoolean r13 = r0.f58930r
            goto L67
        L66:
            r13 = 0
        L67:
            r1.updateRegistration(r14, r13)
            if (r13 == 0) goto L71
            boolean r0 = r13.get()
            goto L72
        L71:
            r0 = r14
        L72:
            if (r10 == 0) goto L7c
            if (r0 == 0) goto L79
            r10 = 64
            goto L7b
        L79:
            r10 = 32
        L7b:
            long r2 = r2 | r10
        L7c:
            if (r0 == 0) goto L80
            r0 = 4
            goto L81
        L80:
            r0 = r14
        L81:
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L8b
            if (r9 == 0) goto L8a
            r0 = 8
        L8a:
            r14 = r0
        L8b:
            if (r7 == 0) goto L92
            com.google.android.material.appbar.AppBarLayout r0 = r1.f28215c
            r0.setVisibility(r14)
        L92:
            r7 = 26
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L9e
            android.widget.TextView r0 = r1.f28216d
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r6)
        L9e:
            return
        L9f:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L9f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityMemoriesDisplayBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28221g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28221g = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return e((ObservableField) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (142 != i11) {
            return false;
        }
        d((MemoriesViewModel) obj);
        return true;
    }

    private ActivityMemoriesDisplayBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ViewPager2) objArr[4], (Toolbar) objArr[3], (AppBarLayout) objArr[1], (TextView) objArr[2]);
        this.f28221g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28220f = constraintLayout;
        constraintLayout.setTag(null);
        this.f28215c.setTag(null);
        this.f28216d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
