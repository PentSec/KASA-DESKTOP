package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerConstraintLayout;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class DialogVolumeControlFullScreenBindingImpl extends DialogVolumeControlFullScreenBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31023o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31024p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InverseBindingListener f31025g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InverseBindingListener f31026i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31027k;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = DialogVolumeControlFullScreenBindingImpl.this.f31018b.getProgress();
            TalkViewModel talkViewModel = DialogVolumeControlFullScreenBindingImpl.this.f31022f;
            if (talkViewModel != null) {
                ObservableInt observableInt = talkViewModel.f59390e;
                if (observableInt != null) {
                    observableInt.set(progress);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = DialogVolumeControlFullScreenBindingImpl.this.f31019c.getProgress();
            TalkViewModel talkViewModel = DialogVolumeControlFullScreenBindingImpl.this.f31022f;
            if (talkViewModel != null) {
                ObservableInt observableInt = talkViewModel.f59391f;
                if (observableInt != null) {
                    observableInt.set(progress);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31024p = sparseIntArray;
        sparseIntArray.put(R.id.textView5, 3);
        sparseIntArray.put(R.id.textView3, 4);
    }

    public DialogVolumeControlFullScreenBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f31023o, f31024p));
    }

    private boolean e(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31027k |= 1;
        }
        return true;
    }

    private boolean f(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31027k |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogVolumeControlFullScreenBinding
    public void d(@Nullable TalkViewModel talkViewModel) {
        this.f31022f = talkViewModel;
        synchronized (this) {
            this.f31027k |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f31027k     // Catch: java.lang.Throwable -> L72
            r2 = 0
            r14.f31027k = r2     // Catch: java.lang.Throwable -> L72
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L72
            com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel r4 = r14.f31022f
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            r11 = 0
            if (r5 == 0) goto L47
            long r12 = r0 & r8
            int r5 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L2d
            if (r4 == 0) goto L22
            androidx.databinding.ObservableInt r5 = r4.f59390e
            goto L23
        L22:
            r5 = r11
        L23:
            r14.updateRegistration(r10, r5)
            if (r5 == 0) goto L2d
            int r5 = r5.get()
            goto L2e
        L2d:
            r5 = r10
        L2e:
            long r12 = r0 & r6
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L44
            if (r4 == 0) goto L39
            androidx.databinding.ObservableInt r4 = r4.f59391f
            goto L3a
        L39:
            r4 = r11
        L3a:
            r12 = 1
            r14.updateRegistration(r12, r4)
            if (r4 == 0) goto L44
            int r10 = r4.get()
        L44:
            r4 = r10
            r10 = r5
            goto L48
        L47:
            r4 = r10
        L48:
            long r8 = r8 & r0
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 == 0) goto L52
            android.widget.SeekBar r5 = r14.f31018b
            androidx.databinding.adapters.SeekBarBindingAdapter.setProgress(r5, r10)
        L52:
            r8 = 8
            long r8 = r8 & r0
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 == 0) goto L67
            android.widget.SeekBar r5 = r14.f31018b
            androidx.databinding.InverseBindingListener r8 = r14.f31025g
            androidx.databinding.adapters.SeekBarBindingAdapter.setOnSeekBarChangeListener(r5, r11, r11, r11, r8)
            android.widget.SeekBar r5 = r14.f31019c
            androidx.databinding.InverseBindingListener r8 = r14.f31026i
            androidx.databinding.adapters.SeekBarBindingAdapter.setOnSeekBarChangeListener(r5, r11, r11, r11, r8)
        L67:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L71
            android.widget.SeekBar r0 = r14.f31019c
            androidx.databinding.adapters.SeekBarBindingAdapter.setProgress(r0, r4)
        L71:
            return
        L72:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L72
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.DialogVolumeControlFullScreenBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31027k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31027k = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((ObservableInt) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((TalkViewModel) obj);
        return true;
    }

    private DialogVolumeControlFullScreenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TouchListenerConstraintLayout) objArr[0], (SeekBar) objArr[2], (SeekBar) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.f31025g = new a();
        this.f31026i = new b();
        this.f31027k = -1L;
        this.f31017a.setTag(null);
        this.f31018b.setTag(null);
        this.f31019c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
