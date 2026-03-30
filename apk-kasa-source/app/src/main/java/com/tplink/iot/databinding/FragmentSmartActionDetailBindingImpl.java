package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.iot.widget.viewgroup.InnerTimeHMSPicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSmartActionDetailBindingImpl extends FragmentSmartActionDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts V1 = null;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34740b2;
    private long M1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34741b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final Group f34742i1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34743p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final View f34744v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34745x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final TextView f34746y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34740b2 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 14);
        sparseIntArray.put(R.id.toolbar_title, 15);
        sparseIntArray.put(R.id.cv_local_smart_disabled_hint, 16);
        sparseIntArray.put(R.id.ll_detail_content, 17);
        sparseIntArray.put(R.id.tv_condition_met_all_warning, 18);
        sparseIntArray.put(R.id.tv_smart_action_name, 19);
        sparseIntArray.put(R.id.condition_type_tv, 20);
        sparseIntArray.put(R.id.iv_add_conditions_in_head, 21);
        sparseIntArray.put(R.id.condition_type_spinner, 22);
        sparseIntArray.put(R.id.iv_warning, 23);
        sparseIntArray.put(R.id.rl_add_conditions, 24);
        sparseIntArray.put(R.id.tv_condition_add_tips, 25);
        sparseIntArray.put(R.id.iv_add_actions_in_head, 26);
        sparseIntArray.put(R.id.cy_action_tasks, 27);
        sparseIntArray.put(R.id.rl_add_tasks, 28);
        sparseIntArray.put(R.id.layout_action_tasks_delay, 29);
        sparseIntArray.put(R.id.iv_action_tasks_delay, 30);
        sparseIntArray.put(R.id.tv_action_tasks_delay_title, 31);
        sparseIntArray.put(R.id.switch_action_tasks_delay, 32);
        sparseIntArray.put(R.id.guideline, 33);
        sparseIntArray.put(R.id.time_picker, 34);
        sparseIntArray.put(R.id.tv_local_smart_hint, 35);
        sparseIntArray.put(R.id.view_detail_mask, 36);
    }

    public FragmentSmartActionDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 37, V1, f34740b2));
    }

    private boolean d(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M1 |= 8;
        }
        return true;
    }

    private boolean e(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M1 |= 16;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M1 |= 1;
        }
        return true;
    }

    private boolean h(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M1 |= 4;
        }
        return true;
    }

    private boolean i(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M1 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[PHI: r2
  0x0057: PHI (r2v11 long) = (r2v0 long), (r2v36 long) binds: [B:9:0x0023, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentSmartActionDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M1 = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable ActionSetupViewModel actionSetupViewModel) {
        this.f34731p0 = actionSetupViewModel;
        synchronized (this) {
            this.M1 |= 32;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 == 3) {
            return d((MutableLiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (2 != i11) {
            return false;
        }
        j((ActionSetupViewModel) obj);
        return true;
    }

    private FragmentSmartActionDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (Button) objArr[13], (AppCompatSpinner) objArr[22], (TextView) objArr[20], (CardView) objArr[16], (RecyclerView) objArr[6], (RecyclerView) objArr[27], (View) objArr[33], (ImageView) objArr[30], (ImageView) objArr[26], (ImageView) objArr[21], (ImageView) objArr[23], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[3], (LinearLayout) objArr[17], (ItemSmartSettingLayout) objArr[24], (ItemSmartSettingLayout) objArr[28], (SwitchCompat) objArr[32], (InnerTimeHMSPicker) objArr[34], (Toolbar) objArr[14], (TextView) objArr[15], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[31], (TextView) objArr[25], (TextView) objArr[18], (TextView) objArr[35], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[19], (View) objArr[36]);
        this.M1 = -1L;
        this.f34720a.setTag(null);
        this.f34724e.setTag(null);
        this.f34733r.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34741b1 = linearLayout;
        linearLayout.setTag(null);
        Group group = (Group) objArr[10];
        this.f34742i1 = group;
        group.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[5];
        this.f34743p1 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[7];
        this.f34744v1 = view2;
        view2.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[8];
        this.f34745x1 = constraintLayout2;
        constraintLayout2.setTag(null);
        TextView textView = (TextView) objArr[9];
        this.f34746y1 = textView;
        textView.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
