package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerConstraintLayout;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.MultiColorSeekBar;

/* JADX INFO: loaded from: classes4.dex */
public class DialogMicrophoneControlBindingImpl extends DialogMicrophoneControlBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30931o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30932p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InverseBindingListener f30933g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InverseBindingListener f30934i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f30935k;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zA = sw.a.a(DialogMicrophoneControlBindingImpl.this.f30927c);
            ObservableBoolean observableBoolean = DialogMicrophoneControlBindingImpl.this.f30929e;
            if (observableBoolean != null) {
                observableBoolean.set(zA);
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int iB = sw.a.b(DialogMicrophoneControlBindingImpl.this.f30927c);
            TalkViewModel talkViewModel = DialogMicrophoneControlBindingImpl.this.f30930f;
            if (talkViewModel != null) {
                ObservableInt observableInt = talkViewModel.f59390e;
                if (observableInt != null) {
                    observableInt.set(iB);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30932p = sparseIntArray;
        sparseIntArray.put(R.id.title, 3);
    }

    public DialogMicrophoneControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f30931o, f30932p));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30935k |= 2;
        }
        return true;
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30935k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.DialogMicrophoneControlBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f30929e = observableBoolean;
        synchronized (this) {
            this.f30935k |= 2;
        }
        notifyPropertyChanged(BR.recommendVisible);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.DialogMicrophoneControlBinding
    public void e(@Nullable TalkViewModel talkViewModel) {
        this.f30930f = talkViewModel;
        synchronized (this) {
            this.f30935k |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        int i11;
        synchronized (this) {
            j11 = this.f30935k;
            this.f30935k = 0L;
        }
        ObservableBoolean observableBoolean = this.f30929e;
        TalkViewModel talkViewModel = this.f30930f;
        long j12 = j11 & 10;
        int i12 = 0;
        if (j12 != 0) {
            z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j12 != 0) {
                j11 |= z11 ? 32L : 16L;
            }
            i11 = z11 ? 0 : 4;
        } else {
            z11 = false;
            i11 = 0;
        }
        long j13 = 13 & j11;
        if (j13 != 0) {
            ObservableInt observableInt = talkViewModel != null ? talkViewModel.f59390e : null;
            updateRegistration(0, observableInt);
            if (observableInt != null) {
                i12 = observableInt.get();
            }
        }
        if ((j11 & 10) != 0) {
            this.f30926b.setVisibility(i11);
            sw.a.c(this.f30927c, z11);
        }
        if (j13 != 0) {
            sw.a.d(this.f30927c, i12);
        }
        if ((j11 & 8) != 0) {
            sw.a.e(this.f30927c, this.f30934i, this.f30933g);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30935k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30935k = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableInt) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (169 == i11) {
            d((ObservableBoolean) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((TalkViewModel) obj);
        }
        return true;
    }

    private DialogMicrophoneControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TouchListenerConstraintLayout) objArr[0], (TextView) objArr[1], (MultiColorSeekBar) objArr[2], (TextView) objArr[3]);
        this.f30933g = new a();
        this.f30934i = new b();
        this.f30935k = -1L;
        this.f30925a.setTag(null);
        this.f30926b.setTag(null);
        this.f30927c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
