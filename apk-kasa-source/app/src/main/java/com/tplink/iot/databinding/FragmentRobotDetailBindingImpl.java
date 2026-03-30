package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.tplink.iot.robot.tab.NestedRecyclerView;
import com.tplink.iot.robot.tab.RobotTabDetailViewModel;
import com.tplink.iot.robot.widget.RobotBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import kotlin.Pair;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotDetailBindingImpl extends FragmentRobotDetailBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34193a5;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34194b5;

    @NonNull
    private final ConstraintLayout G4;

    @NonNull
    private final TextView H4;

    @NonNull
    private final TextView I4;

    @NonNull
    private final TextView J4;

    @Nullable
    private final View.OnClickListener K4;

    @Nullable
    private final View.OnClickListener L4;

    @Nullable
    private final View.OnClickListener M4;

    @Nullable
    private final View.OnClickListener N4;

    @Nullable
    private final View.OnClickListener O4;

    @Nullable
    private final View.OnClickListener P4;

    @Nullable
    private final View.OnClickListener Q4;

    @Nullable
    private final View.OnClickListener R4;

    @Nullable
    private final View.OnClickListener S4;

    @Nullable
    private final View.OnClickListener T4;

    @Nullable
    private final View.OnClickListener U4;

    @Nullable
    private final View.OnClickListener V4;

    @Nullable
    private final View.OnClickListener W4;

    @Nullable
    private final View.OnClickListener X4;
    private long Y4;
    private long Z4;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(71);
        f34193a5 = includedLayouts;
        includedLayouts.setIncludes(6, new String[]{"layout_robot_whole_home_clean", "layout_robot_custom_task"}, new int[]{52, 53}, new int[]{R.layout.layout_robot_whole_home_clean, R.layout.layout_robot_custom_task});
        includedLayouts.setIncludes(23, new String[]{"item_robot_schedule_alarm"}, new int[]{51}, new int[]{R.layout.item_robot_schedule_alarm});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34194b5 = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 54);
        sparseIntArray.put(R.id.tv_locate_only, 55);
        sparseIntArray.put(R.id.img_more_local, 56);
        sparseIntArray.put(R.id.iv_robot_error_info, 57);
        sparseIntArray.put(R.id.iv_robot_do_not_disturb_info, 58);
        sparseIntArray.put(R.id.card_view_robot_state_info, 59);
        sparseIntArray.put(R.id.tv_state_emptying_complete, 60);
        sparseIntArray.put(R.id.iv_report, 61);
        sparseIntArray.put(R.id.tv_today_history, 62);
        sparseIntArray.put(R.id.tv_total_time_label, 63);
        sparseIntArray.put(R.id.tv_total_area_label, 64);
        sparseIntArray.put(R.id.tv_cleaning_time_label, 65);
        sparseIntArray.put(R.id.tv_cleaning_area_label, 66);
        sparseIntArray.put(R.id.iv_stop_mapping, 67);
        sparseIntArray.put(R.id.tv_stop_mapping, 68);
        sparseIntArray.put(R.id.iv_next, 69);
        sparseIntArray.put(R.id.view_stub_offline, 70);
    }

    public FragmentRobotDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 71, f34193a5, f34194b5));
    }

    private boolean A(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 8;
        }
        return true;
    }

    private boolean B(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 1099511627776L;
        }
        return true;
    }

    private boolean F(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean G(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 134217728;
        }
        return true;
    }

    private boolean I(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 33554432;
        }
        return true;
    }

    private boolean K(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 268435456;
        }
        return true;
    }

    private boolean L(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 1073741824;
        }
        return true;
    }

    private boolean N(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 4294967296L;
        }
        return true;
    }

    private boolean O(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean Q(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 16777216;
        }
        return true;
    }

    private boolean R(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 67108864;
        }
        return true;
    }

    private boolean S(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean W(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 8192;
        }
        return true;
    }

    private boolean Y(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 536870912;
        }
        return true;
    }

    private boolean Z(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean a0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 4398046511104L;
        }
        return true;
    }

    private boolean b0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 2147483648L;
        }
        return true;
    }

    private boolean c0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 274877906944L;
        }
        return true;
    }

    private boolean d0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 4;
        }
        return true;
    }

    private boolean e0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 16384;
        }
        return true;
    }

    private boolean f(LayoutRobotCustomTaskBinding layoutRobotCustomTaskBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 68719476736L;
        }
        return true;
    }

    private boolean f0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 16;
        }
        return true;
    }

    private boolean g0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 64;
        }
        return true;
    }

    private boolean h(ItemRobotScheduleAlarmBinding itemRobotScheduleAlarmBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 137438953472L;
        }
        return true;
    }

    private boolean h0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 8388608;
        }
        return true;
    }

    private boolean i(LayoutRobotWholeHomeCleanBinding layoutRobotWholeHomeCleanBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 2199023255552L;
        }
        return true;
    }

    private boolean i0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 32;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 1;
        }
        return true;
    }

    private boolean j0(LiveData<SpannableStringBuilder> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 256;
        }
        return true;
    }

    private boolean k0(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 512;
        }
        return true;
    }

    private boolean l(LiveData<Pair<Integer, Boolean>> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 549755813888L;
        }
        return true;
    }

    private boolean l0(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean m(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 8589934592L;
        }
        return true;
    }

    private boolean o(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean p(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean q(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 17179869184L;
        }
        return true;
    }

    private boolean s(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean t(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean u(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 2;
        }
        return true;
    }

    private boolean v(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean w(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 34359738368L;
        }
        return true;
    }

    private boolean x(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean y(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y4 |= 128;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                View.OnClickListener onClickListener = this.F4;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                break;
            case 2:
                View.OnClickListener onClickListener2 = this.F4;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
                break;
            case 3:
                View.OnClickListener onClickListener3 = this.F4;
                if (onClickListener3 != null) {
                    onClickListener3.onClick(view);
                }
                break;
            case 4:
                View.OnClickListener onClickListener4 = this.F4;
                if (onClickListener4 != null) {
                    onClickListener4.onClick(view);
                }
                break;
            case 5:
                View.OnClickListener onClickListener5 = this.F4;
                if (onClickListener5 != null) {
                    onClickListener5.onClick(view);
                }
                break;
            case 6:
                View.OnClickListener onClickListener6 = this.F4;
                if (onClickListener6 != null) {
                    onClickListener6.onClick(view);
                }
                break;
            case 7:
                View.OnClickListener onClickListener7 = this.F4;
                if (onClickListener7 != null) {
                    onClickListener7.onClick(view);
                }
                break;
            case 8:
                View.OnClickListener onClickListener8 = this.F4;
                if (onClickListener8 != null) {
                    onClickListener8.onClick(view);
                }
                break;
            case 9:
                View.OnClickListener onClickListener9 = this.F4;
                if (onClickListener9 != null) {
                    onClickListener9.onClick(view);
                }
                break;
            case 10:
                View.OnClickListener onClickListener10 = this.F4;
                if (onClickListener10 != null) {
                    onClickListener10.onClick(view);
                }
                break;
            case 11:
                View.OnClickListener onClickListener11 = this.F4;
                if (onClickListener11 != null) {
                    onClickListener11.onClick(view);
                }
                break;
            case 12:
                View.OnClickListener onClickListener12 = this.F4;
                if (onClickListener12 != null) {
                    onClickListener12.onClick(view);
                }
                break;
            case 13:
                View.OnClickListener onClickListener13 = this.F4;
                if (onClickListener13 != null) {
                    onClickListener13.onClick(view);
                }
                break;
            case 14:
                View.OnClickListener onClickListener14 = this.F4;
                if (onClickListener14 != null) {
                    onClickListener14.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentRobotDetailBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.F4 = onClickListener;
        synchronized (this) {
            this.Y4 |= 17592186044416L;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRobotDetailBinding
    public void e(@Nullable RobotTabDetailViewModel robotTabDetailViewModel) {
        this.E4 = robotTabDetailViewModel;
        synchronized (this) {
            this.Y4 |= 8796093022208L;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:1001:0x10f8  */
    /* JADX WARN: Removed duplicated region for block: B:1004:0x1109  */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x111a  */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x112f  */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x1143  */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x1150  */
    /* JADX WARN: Removed duplicated region for block: B:1018:0x1159  */
    /* JADX WARN: Removed duplicated region for block: B:1021:0x1170  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x1181  */
    /* JADX WARN: Removed duplicated region for block: B:1027:0x1192  */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x11a3  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x11ac  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x11bf  */
    /* JADX WARN: Removed duplicated region for block: B:1038:0x11d0  */
    /* JADX WARN: Removed duplicated region for block: B:1041:0x11e1  */
    /* JADX WARN: Removed duplicated region for block: B:1044:0x11f2  */
    /* JADX WARN: Removed duplicated region for block: B:1047:0x1203  */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x1214  */
    /* JADX WARN: Removed duplicated region for block: B:1053:0x1225  */
    /* JADX WARN: Removed duplicated region for block: B:1056:0x1236  */
    /* JADX WARN: Removed duplicated region for block: B:1059:0x1247  */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x1258  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x1269  */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x127a  */
    /* JADX WARN: Removed duplicated region for block: B:1071:0x128b  */
    /* JADX WARN: Removed duplicated region for block: B:1074:0x129c  */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x12ad  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x12cb  */
    /* JADX WARN: Removed duplicated region for block: B:1087:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ae A[PHI: r2
  0x01ae: PHI (r2v24 long) = (r2v23 long), (r2v57 long) binds: [B:97:0x0180, B:111:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae A[PHI: r6
  0x00ae: PHI (r6v9 long) = (r6v0 long), (r6v66 long) binds: [B:18:0x007e, B:32:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x08e8  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0b06  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0b5d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x0cc9  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0cd2  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0cdd  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0ce4  */
    /* JADX WARN: Removed duplicated region for block: B:767:0x0cf2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:772:0x0d04  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0d0f  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0d2d  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0d37  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0d41  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0d7d  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x0d8d  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x0dcb  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x0eb8  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0f17  */
    /* JADX WARN: Removed duplicated region for block: B:928:0x0f21  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x0f29  */
    /* JADX WARN: Removed duplicated region for block: B:934:0x0f30  */
    /* JADX WARN: Removed duplicated region for block: B:937:0x0f39  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x0f42  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x0f49  */
    /* JADX WARN: Removed duplicated region for block: B:946:0x0f56  */
    /* JADX WARN: Removed duplicated region for block: B:947:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x0f66  */
    /* JADX WARN: Removed duplicated region for block: B:953:0x0f76  */
    /* JADX WARN: Removed duplicated region for block: B:956:0x0f85  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x0f94  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0177 A[PHI: r6
  0x0177: PHI (r6v13 long) = (r6v12 long), (r6v59 long) binds: [B:78:0x0147, B:92:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:962:0x0fa3  */
    /* JADX WARN: Removed duplicated region for block: B:965:0x0fb2  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x101c  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x102b  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x1036  */
    /* JADX WARN: Removed duplicated region for block: B:977:0x1053  */
    /* JADX WARN: Removed duplicated region for block: B:980:0x1070  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:989:0x10b1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x10c2  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x10d3  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x10e4  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 4824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Y4 == 0 && this.Z4 == 0) {
                return this.f34184x1.hasPendingBindings() || this.V1.hasPendingBindings() || this.Y.hasPendingBindings();
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y4 = 35184372088832L;
            this.Z4 = 0L;
        }
        this.f34184x1.invalidateAll();
        this.V1.invalidateAll();
        this.Y.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((LiveData) obj, i12);
            case 1:
                return u((LiveData) obj, i12);
            case 2:
                return d0((LiveData) obj, i12);
            case 3:
                return A((LiveData) obj, i12);
            case 4:
                return f0((LiveData) obj, i12);
            case 5:
                return i0((LiveData) obj, i12);
            case 6:
                return g0((LiveData) obj, i12);
            case 7:
                return y((LiveData) obj, i12);
            case 8:
                return j0((LiveData) obj, i12);
            case 9:
                return k0((LiveData) obj, i12);
            case 10:
                return p((LiveData) obj, i12);
            case 11:
                return v((LiveData) obj, i12);
            case 12:
                return Z((LiveData) obj, i12);
            case 13:
                return W((LiveData) obj, i12);
            case 14:
                return e0((LiveData) obj, i12);
            case 15:
                return S((LiveData) obj, i12);
            case 16:
                return o((LiveData) obj, i12);
            case 17:
                return l0((LiveData) obj, i12);
            case 18:
                return F((LiveData) obj, i12);
            case 19:
                return x((LiveData) obj, i12);
            case 20:
                return s((LiveData) obj, i12);
            case 21:
                return t((LiveData) obj, i12);
            case 22:
                return O((LiveData) obj, i12);
            case 23:
                return h0((LiveData) obj, i12);
            case 24:
                return Q((LiveData) obj, i12);
            case 25:
                return I((LiveData) obj, i12);
            case 26:
                return R((LiveData) obj, i12);
            case 27:
                return G((LiveData) obj, i12);
            case 28:
                return K((LiveData) obj, i12);
            case 29:
                return Y((LiveData) obj, i12);
            case 30:
                return L((LiveData) obj, i12);
            case 31:
                return b0((LiveData) obj, i12);
            case 32:
                return N((LiveData) obj, i12);
            case 33:
                return m((LiveData) obj, i12);
            case 34:
                return q((LiveData) obj, i12);
            case 35:
                return w((LiveData) obj, i12);
            case 36:
                return f((LayoutRobotCustomTaskBinding) obj, i12);
            case 37:
                return h((ItemRobotScheduleAlarmBinding) obj, i12);
            case 38:
                return c0((LiveData) obj, i12);
            case 39:
                return l((LiveData) obj, i12);
            case 40:
                return B((LiveData) obj, i12);
            case 41:
                return i((LayoutRobotWholeHomeCleanBinding) obj, i12);
            case 42:
                return a0((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f34184x1.setLifecycleOwner(lifecycleOwner);
        this.V1.setLifecycleOwner(lifecycleOwner);
        this.Y.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 == i11) {
            e((RobotTabDetailViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentRobotDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 43, (CardView) objArr[13], (CardView) objArr[18], (CardView) objArr[7], (CardView) objArr[23], (CardView) objArr[59], (Group) objArr[29], (AppCompatImageView) objArr[56], (AppCompatImageView) objArr[41], (AppCompatImageView) objArr[40], (AppCompatImageView) objArr[39], (AppCompatImageView) objArr[69], (AppCompatImageView) objArr[49], (AppCompatImageView) objArr[44], (AppCompatImageView) objArr[61], (ImageView) objArr[58], (ImageView) objArr[20], (ImageView) objArr[57], (ImageView) objArr[12], (ImageView) objArr[17], (ImageView) objArr[15], (ImageView) objArr[11], (AppCompatImageView) objArr[27], (AppCompatImageView) objArr[26], (ImageView) objArr[21], (AppCompatImageView) objArr[67], (FrameLayout) objArr[38], (ConstraintLayout) objArr[33], (ConstraintLayout) objArr[6], (CardView) objArr[47], (LayoutRobotCustomTaskBinding) objArr[53], (LinearLayout) objArr[2], (LinearLayout) objArr[43], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[14], (FrameLayout) objArr[25], (ItemRobotScheduleAlarmBinding) objArr[51], (ConstraintLayout) objArr[28], (LinearLayout) objArr[46], (LayoutRobotWholeHomeCleanBinding) objArr[52], (CameraLoadingView) objArr[50], (NestedRecyclerView) objArr[42], (AppCompatTextView) objArr[66], (AppCompatTextView) objArr[65], (AppCompatTextView) objArr[37], (AppCompatTextView) objArr[48], (AppCompatTextView) objArr[55], (AppCompatTextView) objArr[30], (AppCompatTextView) objArr[1], (AppCompatTextView) objArr[45], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[35], (AppCompatTextView) objArr[36], (AppCompatTextView) objArr[34], (TextView) objArr[10], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[24], (AppCompatTextView) objArr[60], (AppCompatTextView) objArr[68], (AppCompatTextView) objArr[54], (AppCompatTextView) objArr[62], (AppCompatTextView) objArr[32], (AppCompatTextView) objArr[64], (AppCompatTextView) objArr[31], (AppCompatTextView) objArr[63], (RobotBatteryView) objArr[5], new ViewStubProxy((ViewStub) objArr[70]));
        this.Y4 = -1L;
        this.Z4 = -1L;
        this.f34145a.setTag(null);
        this.f34146b.setTag(null);
        this.f34149c.setTag(null);
        this.f34150d.setTag(null);
        this.f34152f.setTag(null);
        this.f34154i.setTag(null);
        this.f34157k.setTag(null);
        this.f34160o.setTag(null);
        this.f34168q.setTag(null);
        this.f34170r.setTag(null);
        this.f34181w.setTag(null);
        this.f34187y.setTag(null);
        this.f34191z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        setContainedBinding(this.Y);
        this.Z.setTag(null);
        this.f34163p0.setTag(null);
        this.f34147b1.setTag(null);
        this.f34155i1.setTag(null);
        this.f34164p1.setTag(null);
        this.f34177v1.setTag(null);
        setContainedBinding(this.f34184x1);
        this.f34188y1.setTag(null);
        this.M1.setTag(null);
        setContainedBinding(this.V1);
        this.f34148b2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.G4 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[16];
        this.H4 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[22];
        this.I4 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[9];
        this.J4 = textView3;
        textView3.setTag(null);
        this.f34156i2.setTag(null);
        this.f34185x2.setTag(null);
        this.f34189y2.setTag(null);
        this.f34166p3.setTag(null);
        this.f34179v3.setTag(null);
        this.f34158m4.setTag(null);
        this.f34159n4.setTag(null);
        this.f34161o4.setTag(null);
        this.f34167p4.setTag(null);
        this.f34169q4.setTag(null);
        this.f34171r4.setTag(null);
        this.f34173s4.setTag(null);
        this.f34174t4.setTag(null);
        this.f34190y4.setTag(null);
        this.A4.setTag(null);
        this.C4.setTag(null);
        this.D4.setContainingBinding(this);
        setRootTag(view);
        this.K4 = new a(this, 4);
        this.L4 = new a(this, 2);
        this.M4 = new a(this, 14);
        this.N4 = new a(this, 3);
        this.O4 = new a(this, 5);
        this.P4 = new a(this, 8);
        this.Q4 = new a(this, 9);
        this.R4 = new a(this, 6);
        this.S4 = new a(this, 7);
        this.T4 = new a(this, 12);
        this.U4 = new a(this, 13);
        this.V4 = new a(this, 1);
        this.W4 = new a(this, 10);
        this.X4 = new a(this, 11);
        invalidateAll();
    }
}
