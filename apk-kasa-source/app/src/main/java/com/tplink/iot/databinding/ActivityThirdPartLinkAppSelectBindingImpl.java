package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityThirdPartLinkAppSelectBindingImpl extends ActivityThirdPartLinkAppSelectBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30192r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30193s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30195q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30193s = sparseIntArray;
        sparseIntArray.put(R.id.layout_apps, 3);
        sparseIntArray.put(R.id.layout_tapo, 4);
        sparseIntArray.put(R.id.iv_tapo, 5);
        sparseIntArray.put(R.id.tv_tapo_title, 6);
        sparseIntArray.put(R.id.layout_kasa, 7);
        sparseIntArray.put(R.id.iv_kasa, 8);
        sparseIntArray.put(R.id.tv_kasa_title, 9);
    }

    public ActivityThirdPartLinkAppSelectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f30192r, f30193s));
    }

    private boolean e(MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30195q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityThirdPartLinkAppSelectBinding
    public void d(@Nullable MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f30191o = mutableLiveData;
        synchronized (this) {
            this.f30195q |= 1;
        }
        notifyPropertyChanged(5);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String string;
        LinkingInfoResult linkingInfoResult;
        synchronized (this) {
            j11 = this.f30195q;
            this.f30195q = 0L;
        }
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveData = this.f30191o;
        long j12 = j11 & 3;
        String string2 = null;
        LinkingInfoResult linkingInfoResult2 = null;
        if (j12 != 0) {
            Map<ThirdPartLinkAppType, LinkingInfoResult> value = mutableLiveData != null ? mutableLiveData.getValue() : null;
            if (value != null) {
                linkingInfoResult2 = value.get(ThirdPartLinkAppType.KASA);
                linkingInfoResult = value.get(ThirdPartLinkAppType.TAPO);
            } else {
                linkingInfoResult = null;
            }
            boolean linkStatus = linkingInfoResult2 != null ? linkingInfoResult2.getLinkStatus() : false;
            if (j12 != 0) {
                j11 |= linkStatus ? 32L : 16L;
            }
            boolean linkStatus2 = linkingInfoResult != null ? linkingInfoResult.getLinkStatus() : false;
            if ((j11 & 3) != 0) {
                j11 |= linkStatus2 ? 8L : 4L;
            }
            string2 = linkStatus ? this.f30187f.getResources().getString(R.string.third_part_status_linked) : this.f30187f.getResources().getString(R.string.third_part_status_unlinked);
            string = linkStatus2 ? this.f30189i.getResources().getString(R.string.third_part_status_linked) : this.f30189i.getResources().getString(R.string.third_part_status_unlinked);
        } else {
            string = null;
        }
        if ((j11 & 3) != 0) {
            TextViewBindingAdapter.setText(this.f30187f, string2);
            TextViewBindingAdapter.setText(this.f30189i, string);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30195q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30195q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (5 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private ActivityThirdPartLinkAppSelectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[8], (ImageView) objArr[5], (Group) objArr[3], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[4], (TextView) objArr[2], (TextView) objArr[9], (TextView) objArr[1], (TextView) objArr[6]);
        this.f30195q = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30194p = constraintLayout;
        constraintLayout.setTag(null);
        this.f30187f.setTag(null);
        this.f30189i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
