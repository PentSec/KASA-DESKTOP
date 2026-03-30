package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPatrolModeBindingImpl extends ActivityPatrolModeBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28661z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final FrameLayout f28662w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f28663x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f28664y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.patrol_mode_toolbar, 7);
        sparseIntArray.put(R.id.patrol_mode_toolbar_title, 8);
        sparseIntArray.put(R.id.ll_patrol_mode_switch, 9);
        sparseIntArray.put(R.id.divider2, 10);
        sparseIntArray.put(R.id.iv_sort, 11);
        sparseIntArray.put(R.id.rv_mark_point_container, 12);
        sparseIntArray.put(R.id.patrol_mode_switch_toast, 13);
        sparseIntArray.put(R.id.loading_view, 14);
    }

    public ActivityPatrolModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f28661z, A));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28664y |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28664y |= 2;
        }
        return true;
    }

    private boolean i(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28664y |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPatrolModeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28659s = onClickListener;
        synchronized (this) {
            this.f28664y |= 8;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityPatrolModeBinding
    public void e(@Nullable PatrolModeViewModel patrolModeViewModel) {
        this.f28660v = patrolModeViewModel;
        synchronized (this) {
            this.f28664y |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityPatrolModeBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28664y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28664y = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((PatrolModeViewModel) obj);
        }
        return true;
    }

    private ActivityPatrolModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (View) objArr[10], (ImageView) objArr[5], (ImageView) objArr[11], (LinearLayout) objArr[4], (LinearLayout) objArr[9], (CameraLoadingView) objArr[14], (LinearLayout) objArr[2], (CheckBox) objArr[1], (ToastTipBarView) objArr[13], (Toolbar) objArr[7], (TextView) objArr[8], (RecyclerView) objArr[12], (TextView) objArr[3]);
        this.f28664y = -1L;
        this.f28647b.setTag(null);
        this.f28649d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f28662w = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.f28663x = textView;
        textView.setTag(null);
        this.f28652g.setTag(null);
        this.f28653i.setTag(null);
        this.f28658r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
