package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTalkBindingImpl extends FragmentTalkBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35675o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35676p = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35677g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f35678i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35679k;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f35680a;

        public a a(View.OnClickListener onClickListener) {
            this.f35680a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f35680a.onClick(view);
        }
    }

    public FragmentTalkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35675o, f35676p));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35679k |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35679k |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentTalkBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35674f = onClickListener;
        synchronized (this) {
            this.f35679k |= 4;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentTalkBinding
    public void e(@Nullable TalkViewModel talkViewModel) {
        this.f35673e = talkViewModel;
        synchronized (this) {
            this.f35679k |= 8;
        }
        notifyPropertyChanged(BR.talkViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        a aVarA;
        boolean z11;
        String string;
        String str;
        synchronized (this) {
            j11 = this.f35679k;
            this.f35679k = 0L;
        }
        View.OnClickListener onClickListener = this.f35674f;
        TalkViewModel talkViewModel = this.f35673e;
        if ((j11 & 20) == 0 || onClickListener == null) {
            aVarA = null;
        } else {
            a aVar = this.f35678i;
            if (aVar == null) {
                aVar = new a();
                this.f35678i = aVar;
            }
            aVarA = aVar.a(onClickListener);
        }
        long j12 = j11 & 27;
        float f11 = 0.0f;
        if (j12 != 0) {
            ObservableBoolean observableBoolean = talkViewModel != null ? talkViewModel.f59395o : null;
            updateRegistration(0, observableBoolean);
            z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j12 != 0) {
                j11 = z11 ? j11 | 64 : j11 | 32;
            }
            if ((j11 & 25) != 0) {
                j11 |= z11 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
            }
            if ((j11 & 25) != 0) {
                f11 = z11 ? 1.0f : 0.3f;
            }
        } else {
            z11 = false;
        }
        float f12 = f11;
        long j13 = 64 & j11;
        if (j13 != 0) {
            ObservableBoolean observableBoolean2 = talkViewModel != null ? talkViewModel.f59397q : null;
            updateRegistration(1, observableBoolean2);
            boolean z12 = observableBoolean2 != null ? observableBoolean2.get() : false;
            if (j13 != 0) {
                j11 |= z12 ? 256L : 128L;
            }
            string = this.f35670b.getResources().getString(z12 ? R.string.voice_talk_start_talking : R.string.voice_talk_hold_to_talk);
        } else {
            string = null;
        }
        long j14 = j11 & 27;
        if (j14 != 0) {
            if (!z11) {
                string = this.f35670b.getResources().getString(R.string.state_connection_mark);
            }
            str = string;
        } else {
            str = null;
        }
        if ((20 & j11) != 0) {
            this.f35669a.setOnClickListener(aVarA);
            this.f35671c.setOnClickListener(aVarA);
            this.f35672d.setOnClickListener(aVarA);
        }
        if (j14 != 0) {
            TextViewBindingAdapter.setText(this.f35670b, str);
        }
        if ((j11 & 25) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f35672d.setAlpha(f12);
            }
            this.f35672d.setEnabled(z11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35679k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35679k = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (205 != i11) {
                return false;
            }
            e((TalkViewModel) obj);
        }
        return true;
    }

    private FragmentTalkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[4], (TextView) objArr[1], (RippleLayout) objArr[2], (ImageButton) objArr[3]);
        this.f35679k = -1L;
        this.f35669a.setTag(null);
        this.f35670b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35677g = constraintLayout;
        constraintLayout.setTag(null);
        this.f35671c.setTag(null);
        this.f35672d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
