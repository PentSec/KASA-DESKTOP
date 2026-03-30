package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotMapManageBindingImpl extends ActivityRobotMapManageBinding {

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29292m4 = null;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29293n4;

    @NonNull
    private final Group V2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29294i2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29295p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private long f29296p3;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @NonNull
    private final TextView f29297v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private long f29298v3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @NonNull
    private final Group f29299x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f29300y2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29293n4 = sparseIntArray;
        sparseIntArray.put(R.id.layout_auto_change_map, 35);
        sparseIntArray.put(R.id.switch_robot_auto_change_map, 36);
        sparseIntArray.put(R.id.tv_layout_auto_change_map_tips, 37);
        sparseIntArray.put(R.id.recycler_view_robot_map_list, 38);
        sparseIntArray.put(R.id.layout_robot_map_edit_item, 39);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_split, 40);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_merge, 41);
        sparseIntArray.put(R.id.iv_robot_map_edit_room_more, 42);
        sparseIntArray.put(R.id.iv_robot_map_edit_virtual_wall, 43);
        sparseIntArray.put(R.id.iv_robot_map_edit_exclusion_area, 44);
    }

    public ActivityRobotMapManageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 45, f29292m4, f29293n4));
    }

    private boolean A(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 2;
        }
        return true;
    }

    private boolean B(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean F(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 8;
        }
        return true;
    }

    private boolean f(LiveData<RobotMapViewItem> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean h(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 4;
        }
        return true;
    }

    private boolean i(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 32;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 1;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 512;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 256;
        }
        return true;
    }

    private boolean o(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 128;
        }
        return true;
    }

    private boolean p(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 8192;
        }
        return true;
    }

    private boolean q(LiveData<RobotMapEditOperation> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean s(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean t(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 64;
        }
        return true;
    }

    private boolean u(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean v(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean w(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean x(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 16384;
        }
        return true;
    }

    private boolean y(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29296p3 |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMapManageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.V1 = onClickListener;
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMapManageBinding
    public void e(@Nullable RobotMapManageViewModel robotMapManageViewModel) {
        this.f29268b2 = robotMapManageViewModel;
        synchronized (this) {
            this.f29296p3 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b A[PHI: r2
  0x009b: PHI (r2v38 long) = (r2v0 long), (r2v108 long) binds: [B:18:0x0065, B:32:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a7  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotMapManageBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29296p3 == 0 && this.f29298v3 == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29296p3 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
            this.f29298v3 = 0L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((LiveData) obj, i12);
            case 1:
                return A((LiveData) obj, i12);
            case 2:
                return h((LiveData) obj, i12);
            case 3:
                return F((LiveData) obj, i12);
            case 4:
                return y((LiveData) obj, i12);
            case 5:
                return i((LiveData) obj, i12);
            case 6:
                return t((LiveData) obj, i12);
            case 7:
                return o((LiveData) obj, i12);
            case 8:
                return m((LiveData) obj, i12);
            case 9:
                return l((LiveData) obj, i12);
            case 10:
                return v((LiveData) obj, i12);
            case 11:
                return f((LiveData) obj, i12);
            case 12:
                return q((LiveData) obj, i12);
            case 13:
                return p((LiveData) obj, i12);
            case 14:
                return x((LiveData) obj, i12);
            case 15:
                return u((LiveData) obj, i12);
            case 16:
                return w((LiveData) obj, i12);
            case 17:
                return B((LiveData) obj, i12);
            case 18:
                return s((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotMapManageViewModel) obj);
        }
        return true;
    }

    private ActivityRobotMapManageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 19, (ImageView) objArr[32], (ImageView) objArr[33], (ImageView) objArr[34], (ImageView) objArr[28], (ImageView) objArr[31], (ImageView) objArr[25], (ImageView) objArr[44], (ImageView) objArr[41], (ImageView) objArr[42], (ImageView) objArr[40], (ImageView) objArr[43], (ImageView) objArr[2], (ImageView) objArr[6], (ImageView) objArr[5], (ConstraintLayout) objArr[35], (ConstraintLayout) objArr[20], (LinearLayout) objArr[39], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[19], (FrameLayout) objArr[9], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[1], (LinearLayout) objArr[10], (RecyclerView) objArr[38], (SwitchCompat) objArr[36], (ImageView) objArr[22], (TextView) objArr[24], (TextView) objArr[23], (TextView) objArr[37], (TextView) objArr[26], (TextView) objArr[27], (TextView) objArr[13], (TextView) objArr[12], (TextView) objArr[4], (TextView) objArr[3]);
        this.f29296p3 = -1L;
        this.f29298v3 = -1L;
        this.f29265a.setTag(null);
        this.f29266b.setTag(null);
        this.f29269c.setTag(null);
        this.f29270d.setTag(null);
        this.f29271e.setTag(null);
        this.f29272f.setTag(null);
        this.f29281q.setTag(null);
        this.f29282r.setTag(null);
        this.f29283s.setTag(null);
        this.f29286w.setTag(null);
        this.f29289y.setTag(null);
        this.f29291z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[14];
        this.f29294i2 = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[18];
        this.f29295p2 = linearLayout2;
        linearLayout2.setTag(null);
        TextView textView = (TextView) objArr[29];
        this.f29297v2 = textView;
        textView.setTag(null);
        Group group = (Group) objArr[30];
        this.f29299x2 = group;
        group.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[7];
        this.f29300y2 = nestedScrollView;
        nestedScrollView.setTag(null);
        Group group2 = (Group) objArr[8];
        this.V2 = group2;
        group2.setTag(null);
        this.Y.setTag(null);
        this.Z.setTag(null);
        this.f29279p0.setTag(null);
        this.f29275i1.setTag(null);
        this.f29280p1.setTag(null);
        this.f29285v1.setTag(null);
        this.f29288x1.setTag(null);
        this.f29290y1.setTag(null);
        this.M1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
