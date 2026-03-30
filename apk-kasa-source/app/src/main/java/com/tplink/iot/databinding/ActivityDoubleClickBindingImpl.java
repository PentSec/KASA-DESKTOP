package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicefeature.doubleclick.DoubleClickViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoubleClickBindingImpl extends ActivityDoubleClickBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26645i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26646k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final TextView f26649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f26650g;

    public ActivityDoubleClickBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f26645i, f26646k));
    }

    private boolean e(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26650g |= 4;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26650g |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26650g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDoubleClickBinding
    public void d(@Nullable DoubleClickViewModel doubleClickViewModel) {
        this.f26644c = doubleClickViewModel;
        synchronized (this) {
            this.f26650g |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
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
            long r2 = r1.f26650g     // Catch: java.lang.Throwable -> La9
            r4 = 0
            r1.f26650g = r4     // Catch: java.lang.Throwable -> La9
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La9
            com.tplink.iot.devicefeature.doubleclick.DoubleClickViewModel r0 = r1.f26644c
            r6 = 31
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 28
            r9 = 27
            r11 = 64
            r14 = 0
            if (r6 == 0) goto L63
            long r15 = r2 & r9
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L3f
            if (r0 == 0) goto L27
            androidx.databinding.ObservableBoolean r15 = r0.getIsDoubleClickEnabled()
            goto L28
        L27:
            r15 = 0
        L28:
            r13 = 1
            r1.updateRegistration(r13, r15)
            if (r15 == 0) goto L33
            boolean r13 = r15.get()
            goto L34
        L33:
            r13 = r14
        L34:
            if (r6 == 0) goto L40
            if (r13 == 0) goto L3a
            long r2 = r2 | r11
            goto L40
        L3a:
            r17 = 32
            long r2 = r2 | r17
            goto L40
        L3f:
            r13 = r14
        L40:
            long r17 = r2 & r7
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 == 0) goto L61
            if (r0 == 0) goto L4d
            androidx.databinding.ObservableInt r6 = r0.getIntervalProgress()
            goto L4e
        L4d:
            r6 = 0
        L4e:
            r15 = 2
            r1.updateRegistration(r15, r6)
            if (r6 == 0) goto L59
            int r6 = r6.get()
            goto L5a
        L59:
            r6 = r14
        L5a:
            int r15 = r6 + 100
            java.lang.String r15 = java.lang.String.valueOf(r15)
            goto L66
        L61:
            r6 = r14
            goto L65
        L63:
            r6 = r14
            r13 = r6
        L65:
            r15 = 0
        L66:
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L7d
            if (r0 == 0) goto L72
            androidx.databinding.ObservableBoolean r0 = r0.getIsDoubleClickIntervalOpen()
            goto L73
        L72:
            r0 = 0
        L73:
            r1.updateRegistration(r14, r0)
            if (r0 == 0) goto L7d
            boolean r0 = r0.get()
            goto L7e
        L7d:
            r0 = r14
        L7e:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L86
            if (r13 == 0) goto L86
            r14 = r0
        L86:
            if (r9 == 0) goto L8d
            android.widget.LinearLayout r0 = r1.f26648e
            com.tplink.iot.Utils.extension.b.k(r0, r14)
        L8d:
            long r7 = r7 & r2
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L9c
            android.widget.TextView r0 = r1.f26649f
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r15)
            android.widget.SeekBar r0 = r1.f26642a
            androidx.databinding.adapters.SeekBarBindingAdapter.setProgress(r0, r6)
        L9c:
            r6 = 26
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La8
            com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat r0 = r1.f26643b
            com.tplink.iot.Utils.extension.b.j(r0, r13)
        La8:
            return
        La9:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> La9
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDoubleClickBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26650g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26650g = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((DoubleClickViewModel) obj);
        return true;
    }

    private ActivityDoubleClickBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (SeekBar) objArr[4], (TPSwitchCompat) objArr[1]);
        this.f26650g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26647d = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.f26648e = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[3];
        this.f26649f = textView;
        textView.setTag(null);
        this.f26642a.setTag(null);
        this.f26643b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
