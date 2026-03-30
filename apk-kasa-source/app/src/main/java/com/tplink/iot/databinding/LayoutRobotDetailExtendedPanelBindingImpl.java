package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.yinglan.scrolllayout.content.ContentScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotDetailExtendedPanelBindingImpl extends LayoutRobotDetailExtendedPanelBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M1 = null;

    @Nullable
    private static final SparseIntArray V1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final Group f37914b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final Group f37915i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37916p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final Group f37917p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final Group f37918v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final Group f37919x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private long f37920y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V1 = sparseIntArray;
        sparseIntArray.put(R.id.scroll_switch_view, 20);
        sparseIntArray.put(R.id.iv_robot_clean_configuration_title, 21);
        sparseIntArray.put(R.id.tv_robot_clean_configuration_title, 22);
        sparseIntArray.put(R.id.barrier_clean_mode_tab_layout_bottom, 23);
        sparseIntArray.put(R.id.guideline_clean_mode_tab_layout_bottom, 24);
        sparseIntArray.put(R.id.scroll_view_robot_detail_extended, 25);
        sparseIntArray.put(R.id.recycler_view_robot_custom_shortcut, 26);
        sparseIntArray.put(R.id.barrier_robot_map_clean_setting_top, 27);
        sparseIntArray.put(R.id.layout_advanced_clean_overview_map_view, 28);
        sparseIntArray.put(R.id.layout_robot_advanced_clean_edit, 29);
        sparseIntArray.put(R.id.layout_custom_clean_overview_map_view, 30);
        sparseIntArray.put(R.id.iv_robot_edit_custom_rule, 31);
        sparseIntArray.put(R.id.tv_robot_edit_custom_rule, 32);
        sparseIntArray.put(R.id.barrier_white_stub_top, 33);
        sparseIntArray.put(R.id.view_white_stub, 34);
    }

    public LayoutRobotDetailExtendedPanelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 35, M1, V1));
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37920y1 |= 4;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37920y1 |= 8;
        }
        return true;
    }

    private boolean i(LiveData<RobotCleanModeType> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37920y1 |= 16;
        }
        return true;
    }

    private boolean j(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37920y1 |= 1;
        }
        return true;
    }

    private boolean l(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37920y1 |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.Z = onClickListener;
        synchronized (this) {
            this.f37920y1 |= 32;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBinding
    public void e(@Nullable RobotDetailViewModel robotDetailViewModel) {
        this.Y = robotDetailViewModel;
        synchronized (this) {
            this.f37920y1 |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x046d A[PHI: r2
  0x046d: PHI (r2v3 long) = (r2v2 long), (r2v17 long) binds: [B:217:0x042b, B:228:0x044b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04e3 A[PHI: r2
  0x04e3: PHI (r2v6 long) = (r2v5 long), (r2v9 long) binds: [B:263:0x04cb, B:272:0x04dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0174  */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r58v0 */
    /* JADX WARN: Type inference failed for: r58v1 */
    /* JADX WARN: Type inference failed for: r58v2 */
    /* JADX WARN: Type inference failed for: r58v4 */
    /* JADX WARN: Type inference failed for: r58v5 */
    /* JADX WARN: Type inference failed for: r58v6 */
    /* JADX WARN: Type inference failed for: r58v7 */
    /* JADX WARN: Type inference failed for: r58v8 */
    /* JADX WARN: Type inference failed for: r58v9 */
    /* JADX WARN: Type inference failed for: r64v0, types: [androidx.databinding.ViewDataBinding, com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBinding, com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBindingImpl] */
    /* JADX WARN: Type inference failed for: r6v22, types: [androidx.lifecycle.LiveData] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v24, types: [androidx.lifecycle.LiveData] */
    /* JADX WARN: Type inference failed for: r9v32 */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutRobotDetailExtendedPanelBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37920y1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37920y1 = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return h((LiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return i((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotDetailViewModel) obj);
        }
        return true;
    }

    private LayoutRobotDetailExtendedPanelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (Barrier) objArr[23], (Barrier) objArr[27], (Barrier) objArr[33], (View) objArr[24], (LinearLayout) objArr[1], (ImageView) objArr[21], (ImageView) objArr[31], (ImageView) objArr[12], (FrameLayout) objArr[28], (FrameLayout) objArr[30], (LinearLayout) objArr[29], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[17], (LinearLayout) objArr[3], (LinearLayout) objArr[19], (RecyclerView) objArr[26], (ContentScrollView) objArr[20], (NestedScrollView) objArr[25], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (ImageView) objArr[9], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[22], (TextView) objArr[32], (TextView) objArr[13], (RobotMapCleanConfigView) objArr[14], (View) objArr[34]);
        this.f37920y1 = -1L;
        this.f37899e.setTag(null);
        this.f37902i.setTag(null);
        this.f37906q.setTag(null);
        this.f37907r.setTag(null);
        this.f37908s.setTag(null);
        this.f37909v.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37916p0 = linearLayout;
        linearLayout.setTag(null);
        Group group = (Group) objArr[11];
        this.f37914b1 = group;
        group.setTag(null);
        Group group2 = (Group) objArr[15];
        this.f37915i1 = group2;
        group2.setTag(null);
        Group group3 = (Group) objArr[18];
        this.f37917p1 = group3;
        group3.setTag(null);
        Group group4 = (Group) objArr[2];
        this.f37918v1 = group4;
        group4.setTag(null);
        Group group5 = (Group) objArr[7];
        this.f37919x1 = group5;
        group5.setTag(null);
        this.f37913z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
