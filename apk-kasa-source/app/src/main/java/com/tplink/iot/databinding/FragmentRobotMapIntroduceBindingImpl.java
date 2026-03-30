package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotMapIntroduceBindingImpl extends FragmentRobotMapIntroduceBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts V1 = null;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34370b2;
    private long M1;

    @NonNull
    private final ConstraintLayout X;

    @NonNull
    private final View Y;

    @NonNull
    private final View Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final View f34371b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final View f34372i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final View f34373p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final View f34374p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final View f34375v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final View f34376x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final View f34377y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34370b2 = sparseIntArray;
        sparseIntArray.put(R.id.card_got_it, 19);
        sparseIntArray.put(R.id.tv_got_it, 20);
        sparseIntArray.put(R.id.layout_robot_map_edit_panel, 21);
        sparseIntArray.put(R.id.guide_line, 22);
        sparseIntArray.put(R.id.layout_robot_map_edit_item, 23);
        sparseIntArray.put(R.id.layout_robot_map_edit_room_split, 24);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_split, 25);
        sparseIntArray.put(R.id.layout_robot_map_edit_room_merge, 26);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_merge, 27);
        sparseIntArray.put(R.id.layout_robot_map_edit_room_more, 28);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_more, 29);
        sparseIntArray.put(R.id.layout_robot_map_edit_virtual_wall, 30);
        sparseIntArray.put(R.id.iv_robot_map_edit_virtual_wall, 31);
        sparseIntArray.put(R.id.layout_robot_map_edit_exclusion_area, 32);
        sparseIntArray.put(R.id.iv_robot_map_edit_exclusion_area, 33);
    }

    public FragmentRobotMapIntroduceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 34, V1, f34370b2));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMapIntroduceBinding
    public void d(@Nullable Boolean bool) {
        this.P = bool;
        synchronized (this) {
            this.M1 |= 1;
        }
        notifyPropertyChanged(115);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMapIntroduceBinding
    public void e(@Nullable Integer num) {
        this.Q = num;
        synchronized (this) {
            this.M1 |= 8;
        }
        notifyPropertyChanged(BR.step);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0211 A[PHI: r2
  0x0211: PHI (r2v8 long) = (r2v7 long), (r2v14 long) binds: [B:101:0x01f2, B:111:0x020b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023e A[PHI: r2
  0x023e: PHI (r2v10 long) = (r2v9 long), (r2v12 long) binds: [B:116:0x021d, B:126:0x0238] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01eb A[PHI: r2
  0x01eb: PHI (r2v6 long) = (r2v2 long), (r2v16 long) binds: [B:87:0x01cd, B:96:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotMapIntroduceBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMapIntroduceBinding
    public void f(@Nullable String str) {
        this.W = str;
        synchronized (this) {
            this.M1 |= 2;
        }
        notifyPropertyChanged(BR.tip);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRobotMapIntroduceBinding
    public void h(@Nullable Integer num) {
        this.M = num;
        synchronized (this) {
            this.M1 |= 4;
        }
        notifyPropertyChanged(BR.type);
        super.requestRebind();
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
            this.M1 = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (115 == i11) {
            d((Boolean) obj);
        } else if (209 == i11) {
            f((String) obj);
        } else if (213 == i11) {
            h((Integer) obj);
        } else {
            if (195 != i11) {
                return false;
            }
            e((Integer) obj);
        }
        return true;
    }

    private FragmentRobotMapIntroduceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[19], (Guideline) objArr[22], (AppCompatImageView) objArr[3], (ImageView) objArr[33], (ImageView) objArr[27], (ImageView) objArr[29], (ImageView) objArr[25], (ImageView) objArr[31], (ConstraintLayout) objArr[32], (LinearLayout) objArr[23], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[26], (ConstraintLayout) objArr[28], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[30], (LinearLayout) objArr[16], (LinearLayout) objArr[12], (PAGView) objArr[2], (TextView) objArr[20], (TextView) objArr[5], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[1]);
        this.M1 = -1L;
        this.f34353c.setTag(null);
        this.f34366w.setTag(null);
        this.f34367x.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.X = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[13];
        this.Y = view2;
        view2.setTag(null);
        View view3 = (View) objArr[14];
        this.Z = view3;
        view3.setTag(null);
        View view4 = (View) objArr[15];
        this.f34373p0 = view4;
        view4.setTag(null);
        View view5 = (View) objArr[17];
        this.f34371b1 = view5;
        view5.setTag(null);
        View view6 = (View) objArr[18];
        this.f34372i1 = view6;
        view6.setTag(null);
        View view7 = (View) objArr[6];
        this.f34374p1 = view7;
        view7.setTag(null);
        View view8 = (View) objArr[7];
        this.f34375v1 = view8;
        view8.setTag(null);
        View view9 = (View) objArr[8];
        this.f34376x1 = view9;
        view9.setTag(null);
        View view10 = (View) objArr[9];
        this.f34377y1 = view10;
        view10.setTag(null);
        this.f34368y.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
