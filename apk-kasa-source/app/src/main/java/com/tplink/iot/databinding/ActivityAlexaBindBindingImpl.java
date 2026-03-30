package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlexaBindBindingImpl extends ActivityAlexaBindBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25561v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25562w = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f25563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ImageView f25564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25565s;

    public ActivityAlexaBindBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f25561v, f25562w));
    }

    private boolean i(MutableLiveData<Drawable> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25565s |= 2;
        }
        return true;
    }

    private boolean j(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25565s |= 8;
        }
        return true;
    }

    private boolean l(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25565s |= 4;
        }
        return true;
    }

    private boolean m(MutableLiveData<LinkingInfoResult> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25565s |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAlexaBindBinding
    public void d(@Nullable MutableLiveData<Drawable> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f25558k = mutableLiveData;
        synchronized (this) {
            this.f25565s |= 2;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlexaBindBinding
    public void e(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(3, mutableLiveData);
        this.f25559o = mutableLiveData;
        synchronized (this) {
            this.f25565s |= 8;
        }
        notifyPropertyChanged(122);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        Drawable drawable;
        synchronized (this) {
            j11 = this.f25565s;
            this.f25565s = 0L;
        }
        MutableLiveData<LinkingInfoResult> mutableLiveData = this.f25557i;
        MutableLiveData<Drawable> mutableLiveData2 = this.f25558k;
        MutableLiveData<String> mutableLiveData3 = this.f25560p;
        MutableLiveData<String> mutableLiveData4 = this.f25559o;
        long j12 = j11 & 17;
        String value = null;
        if (j12 != 0) {
            LinkingInfoResult value2 = mutableLiveData != null ? mutableLiveData.getValue() : null;
            linkStatus = value2 != null ? value2.getLinkStatus() : false;
            if (j12 != 0) {
                j11 |= linkStatus ? 64L : 32L;
            }
            drawable = AppCompatResources.getDrawable(this.f25552c.getContext(), linkStatus ? R.drawable.ic_account_linked : R.drawable.ic_account_unlinked);
            z11 = !linkStatus;
        } else {
            z11 = false;
            drawable = null;
        }
        long j13 = 18 & j11;
        Drawable value3 = (j13 == 0 || mutableLiveData2 == null) ? null : mutableLiveData2.getValue();
        long j14 = 20 & j11;
        String value4 = (j14 == 0 || mutableLiveData3 == null) ? null : mutableLiveData3.getValue();
        long j15 = j11 & 24;
        if (j15 != 0 && mutableLiveData4 != null) {
            value = mutableLiveData4.getValue();
        }
        if ((j11 & 17) != 0) {
            b.f0(this.f25550a, z11);
            b.f0(this.f25551b, linkStatus);
            ImageViewBindingAdapter.setImageDrawable(this.f25552c, drawable);
            b.f0(this.f25553d, z11);
            b.f0(this.f25556g, linkStatus);
        }
        if (j13 != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f25564r, value3);
        }
        if (j15 != 0) {
            TextViewBindingAdapter.setText(this.f25554e, value);
        }
        if (j14 != 0) {
            TextViewBindingAdapter.setText(this.f25555f, value4);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityAlexaBindBinding
    public void f(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(2, mutableLiveData);
        this.f25560p = mutableLiveData;
        synchronized (this) {
            this.f25565s |= 4;
        }
        notifyPropertyChanged(123);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlexaBindBinding
    public void h(@Nullable MutableLiveData<LinkingInfoResult> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f25557i = mutableLiveData;
        synchronized (this) {
            this.f25565s |= 1;
        }
        notifyPropertyChanged(124);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25565s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25565s = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return m((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return l((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return j((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (124 == i11) {
            h((MutableLiveData) obj);
        } else if (4 == i11) {
            d((MutableLiveData) obj);
        } else if (123 == i11) {
            f((MutableLiveData) obj);
        } else {
            if (122 != i11) {
                return false;
            }
            e((MutableLiveData) obj);
        }
        return true;
    }

    private ActivityAlexaBindBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[7], (Button) objArr[8], (ImageView) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f25565s = -1L;
        this.f25550a.setTag(null);
        this.f25551b.setTag(null);
        this.f25552c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f25563q = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[2];
        this.f25564r = imageView;
        imageView.setTag(null);
        this.f25553d.setTag(null);
        this.f25554e.setTag(null);
        this.f25555f.setTag(null);
        this.f25556g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
