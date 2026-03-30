package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentVoiceCallBindingImpl extends FragmentVoiceCallBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35992w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35993x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f35995s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35996v;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f35997a;

        public a a(View.OnClickListener onClickListener) {
            this.f35997a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f35997a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35993x = sparseIntArray;
        sparseIntArray.put(R.id.guide_line1, 9);
        sparseIntArray.put(R.id.guide_line2, 10);
    }

    public FragmentVoiceCallBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f35992w, f35993x));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35996v |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35996v |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35996v |= 8;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35996v |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentVoiceCallBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35991q = onClickListener;
        synchronized (this) {
            this.f35996v |= 16;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentVoiceCallBinding
    public void e(@Nullable TalkViewModel talkViewModel) {
        this.f35990p = talkViewModel;
        synchronized (this) {
            this.f35996v |= 32;
        }
        notifyPropertyChanged(BR.talkViewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0153  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentVoiceCallBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35996v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35996v = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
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

    private FragmentVoiceCallBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[2], (ImageView) objArr[3], (TextView) objArr[8], (Guideline) objArr[9], (Guideline) objArr[10], (TextView) objArr[6], (ImageView) objArr[5], (TextView) objArr[7], (ImageView) objArr[4], (TextView) objArr[1]);
        this.f35996v = -1L;
        this.f35980a.setTag(null);
        this.f35981b.setTag(null);
        this.f35982c.setTag(null);
        this.f35985f.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35994r = constraintLayout;
        constraintLayout.setTag(null);
        this.f35986g.setTag(null);
        this.f35987i.setTag(null);
        this.f35988k.setTag(null);
        this.f35989o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
