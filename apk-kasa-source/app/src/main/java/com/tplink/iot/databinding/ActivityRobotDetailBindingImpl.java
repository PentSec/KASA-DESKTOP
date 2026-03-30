package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.widget.RobotBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.yinglan.scrolllayout.ScrollLayout;
import kotlin.Pair;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotDetailBindingImpl extends ActivityRobotDetailBinding {

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29114p5;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29115q5;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    @NonNull
    private final TextView f29116h5;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    @NonNull
    private final TextView f29117i5;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    @NonNull
    private final TextView f29118j5;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    @NonNull
    private final TextView f29119k5;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29120l5;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    @NonNull
    private final TextView f29121m5;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private long f29122n5;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private long f29123o5;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(100);
        f29114p5 = includedLayouts;
        includedLayouts.setIncludes(27, new String[]{"item_robot_schedule_alarm"}, new int[]{64}, new int[]{R.layout.item_robot_schedule_alarm});
        includedLayouts.setIncludes(54, new String[]{"layout_robot_detail_extended_panel"}, new int[]{65}, new int[]{R.layout.layout_robot_detail_extended_panel});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29115q5 = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 66);
        sparseIntArray.put(R.id.iv_setting, 67);
        sparseIntArray.put(R.id.layout_robot_init_view, 68);
        sparseIntArray.put(R.id.layout_robot_map_container, 69);
        sparseIntArray.put(R.id.iv_robot_error_info, 70);
        sparseIntArray.put(R.id.iv_robot_do_not_disturb_info, 71);
        sparseIntArray.put(R.id.card_view_robot_collect_dust_done, 72);
        sparseIntArray.put(R.id.iv_robot_collect_dust_done, 73);
        sparseIntArray.put(R.id.tv_robot_clean_duration_title, 74);
        sparseIntArray.put(R.id.tv_robot_clean_area_title, 75);
        sparseIntArray.put(R.id.view_divider_clean_info, 76);
        sparseIntArray.put(R.id.tv_robot_clean_report_duration_title, 77);
        sparseIntArray.put(R.id.tv_robot_clean_report_area_title, 78);
        sparseIntArray.put(R.id.view_divider_clean_report_info, 79);
        sparseIntArray.put(R.id.iv_stop_build_map, 80);
        sparseIntArray.put(R.id.tv_stop_build_map, 81);
        sparseIntArray.put(R.id.iv_robot_clean_guidance, 82);
        sparseIntArray.put(R.id.tv_robot_not_init_tips, 83);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_title, 84);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_1, 85);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_2, 86);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_3, 87);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_4, 88);
        sparseIntArray.put(R.id.tv_robot_clean_guidance_tips_5, 89);
        sparseIntArray.put(R.id.recycler_view_robot_error_status_list, 90);
        sparseIntArray.put(R.id.layout_robot_detail_init_loading, 91);
        sparseIntArray.put(R.id.group_robot_detail_init_loading, 92);
        sparseIntArray.put(R.id.pag_robot_detail_loading, 93);
        sparseIntArray.put(R.id.tv_robot_detail_loading_tips, 94);
        sparseIntArray.put(R.id.group_robot_detail_init_failed, 95);
        sparseIntArray.put(R.id.iv_robot_detail_init_failed, 96);
        sparseIntArray.put(R.id.tv_robot_detail_init_failed, 97);
        sparseIntArray.put(R.id.tv_about_map, 98);
        sparseIntArray.put(R.id.iv_about_map, 99);
    }

    public ActivityRobotDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 100, f29114p5, f29115q5));
    }

    private boolean A(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean B(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 128;
        }
        return true;
    }

    private boolean F(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 8;
        }
        return true;
    }

    private boolean G(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 32;
        }
        return true;
    }

    private boolean I(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 137438953472L;
        }
        return true;
    }

    private boolean K(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 281474976710656L;
        }
        return true;
    }

    private boolean L(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean N(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 4294967296L;
        }
        return true;
    }

    private boolean O(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 68719476736L;
        }
        return true;
    }

    private boolean Q(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean R(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 16777216;
        }
        return true;
    }

    private boolean S(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 8589934592L;
        }
        return true;
    }

    private boolean W(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean Y(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 8388608;
        }
        return true;
    }

    private boolean Z(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 2147483648L;
        }
        return true;
    }

    private boolean a0(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 64;
        }
        return true;
    }

    private boolean b0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 134217728;
        }
        return true;
    }

    private boolean c0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 268435456;
        }
        return true;
    }

    private boolean d0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 17179869184L;
        }
        return true;
    }

    private boolean e0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 33554432;
        }
        return true;
    }

    private boolean f(LayoutRobotDetailExtendedPanelBinding layoutRobotDetailExtendedPanelBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 1073741824;
        }
        return true;
    }

    private boolean f0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean g0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 8192;
        }
        return true;
    }

    private boolean h(ItemRobotScheduleAlarmBinding itemRobotScheduleAlarmBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 35184372088832L;
        }
        return true;
    }

    private boolean h0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 562949953421312L;
        }
        return true;
    }

    private boolean i(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 512;
        }
        return true;
    }

    private boolean i0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 549755813888L;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 2;
        }
        return true;
    }

    private boolean j0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean k0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 67108864;
        }
        return true;
    }

    private boolean l(LiveData<Pair<Integer, Boolean>> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 140737488355328L;
        }
        return true;
    }

    private boolean l0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 70368744177664L;
        }
        return true;
    }

    private boolean m(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 2199023255552L;
        }
        return true;
    }

    private boolean m0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean n0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 4;
        }
        return true;
    }

    private boolean o(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 16;
        }
        return true;
    }

    private boolean o0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 256;
        }
        return true;
    }

    private boolean p(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 274877906944L;
        }
        return true;
    }

    private boolean p0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 16384;
        }
        return true;
    }

    private boolean q(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 4398046511104L;
        }
        return true;
    }

    private boolean q0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean r0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 34359738368L;
        }
        return true;
    }

    private boolean s(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 1;
        }
        return true;
    }

    private boolean s0(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean t(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 1099511627776L;
        }
        return true;
    }

    private boolean u(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 536870912;
        }
        return true;
    }

    private boolean v(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean w(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 8796093022208L;
        }
        return true;
    }

    private boolean x(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean y(LiveData<Drawable> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29122n5 |= 17592186044416L;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotDetailBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29074g5 = onClickListener;
        synchronized (this) {
            this.f29122n5 |= 1125899906842624L;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotDetailBinding
    public void e(@Nullable RobotDetailViewModel robotDetailViewModel) {
        this.f29072f5 = robotDetailViewModel;
        synchronized (this) {
            this.f29122n5 |= 2251799813685248L;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:1000:0x11df  */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x11f0  */
    /* JADX WARN: Removed duplicated region for block: B:1006:0x1201  */
    /* JADX WARN: Removed duplicated region for block: B:1009:0x1212  */
    /* JADX WARN: Removed duplicated region for block: B:1012:0x1223  */
    /* JADX WARN: Removed duplicated region for block: B:1015:0x1234  */
    /* JADX WARN: Removed duplicated region for block: B:1018:0x1241  */
    /* JADX WARN: Removed duplicated region for block: B:1021:0x1257  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x1268  */
    /* JADX WARN: Removed duplicated region for block: B:1027:0x127e  */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x128f  */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x12a0  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x12b1  */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x12c2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:1042:0x12d3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0780  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x094b  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x09c0  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x0a16  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0aa0  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0af2  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x0d19 A[PHI: r60
  0x0d19: PHI (r60v7 long) = (r60v6 long), (r60v33 long) binds: [B:728:0x0cfa, B:737:0x0d13] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0d39 A[PHI: r60
  0x0d39: PHI (r60v9 long) = (r60v8 long), (r60v31 long) binds: [B:742:0x0d20, B:751:0x0d34] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x0f03  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x0f0e  */
    /* JADX WARN: Removed duplicated region for block: B:889:0x0f15  */
    /* JADX WARN: Removed duplicated region for block: B:892:0x0f21  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x0f26  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x0fa0  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x0fa4  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x0fb1  */
    /* JADX WARN: Removed duplicated region for block: B:906:0x0fd1  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x0fe0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x0fe7  */
    /* JADX WARN: Removed duplicated region for block: B:914:0x0ff4  */
    /* JADX WARN: Removed duplicated region for block: B:917:0x1003  */
    /* JADX WARN: Removed duplicated region for block: B:920:0x1012  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x1021  */
    /* JADX WARN: Removed duplicated region for block: B:926:0x102e  */
    /* JADX WARN: Removed duplicated region for block: B:929:0x103f  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x104c  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x105d  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x106e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:941:0x107f  */
    /* JADX WARN: Removed duplicated region for block: B:944:0x1090  */
    /* JADX WARN: Removed duplicated region for block: B:947:0x10a8  */
    /* JADX WARN: Removed duplicated region for block: B:950:0x10c7  */
    /* JADX WARN: Removed duplicated region for block: B:953:0x10d8  */
    /* JADX WARN: Removed duplicated region for block: B:956:0x10e9  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x10fa  */
    /* JADX WARN: Removed duplicated region for block: B:962:0x110b  */
    /* JADX WARN: Removed duplicated region for block: B:965:0x1123  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x1130  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x1141  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x114a  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x115a  */
    /* JADX WARN: Removed duplicated region for block: B:979:0x116b  */
    /* JADX WARN: Removed duplicated region for block: B:982:0x117c  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x118d  */
    /* JADX WARN: Removed duplicated region for block: B:988:0x119b  */
    /* JADX WARN: Removed duplicated region for block: B:991:0x11ac  */
    /* JADX WARN: Removed duplicated region for block: B:994:0x11bd  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x11ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b1  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 4840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29122n5 == 0 && this.f29123o5 == 0) {
                return this.f29092r4.hasPendingBindings() || this.V2.hasPendingBindings();
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29122n5 = 4503599627370496L;
            this.f29123o5 = 0L;
        }
        this.f29092r4.invalidateAll();
        this.V2.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return s((LiveData) obj, i12);
            case 1:
                return j((LiveData) obj, i12);
            case 2:
                return n0((LiveData) obj, i12);
            case 3:
                return F((LiveData) obj, i12);
            case 4:
                return o((LiveData) obj, i12);
            case 5:
                return G((LiveData) obj, i12);
            case 6:
                return a0((LiveData) obj, i12);
            case 7:
                return B((LiveData) obj, i12);
            case 8:
                return o0((LiveData) obj, i12);
            case 9:
                return i((LiveData) obj, i12);
            case 10:
                return Q((LiveData) obj, i12);
            case 11:
                return f0((LiveData) obj, i12);
            case 12:
                return s0((LiveData) obj, i12);
            case 13:
                return g0((LiveData) obj, i12);
            case 14:
                return p0((LiveData) obj, i12);
            case 15:
                return q0((LiveData) obj, i12);
            case 16:
                return j0((LiveData) obj, i12);
            case 17:
                return L((LiveData) obj, i12);
            case 18:
                return A((LiveData) obj, i12);
            case 19:
                return m0((LiveData) obj, i12);
            case 20:
                return x((LiveData) obj, i12);
            case 21:
                return W((LiveData) obj, i12);
            case 22:
                return v((LiveData) obj, i12);
            case 23:
                return Y((LiveData) obj, i12);
            case 24:
                return R((LiveData) obj, i12);
            case 25:
                return e0((LiveData) obj, i12);
            case 26:
                return k0((LiveData) obj, i12);
            case 27:
                return b0((LiveData) obj, i12);
            case 28:
                return c0((LiveData) obj, i12);
            case 29:
                return u((LiveData) obj, i12);
            case 30:
                return f((LayoutRobotDetailExtendedPanelBinding) obj, i12);
            case 31:
                return Z((LiveData) obj, i12);
            case 32:
                return N((LiveData) obj, i12);
            case 33:
                return S((LiveData) obj, i12);
            case 34:
                return d0((LiveData) obj, i12);
            case 35:
                return r0((LiveData) obj, i12);
            case 36:
                return O((LiveData) obj, i12);
            case 37:
                return I((LiveData) obj, i12);
            case 38:
                return p((LiveData) obj, i12);
            case 39:
                return i0((LiveData) obj, i12);
            case 40:
                return t((LiveData) obj, i12);
            case 41:
                return m((LiveData) obj, i12);
            case 42:
                return q((LiveData) obj, i12);
            case 43:
                return w((LiveData) obj, i12);
            case 44:
                return y((LiveData) obj, i12);
            case 45:
                return h((ItemRobotScheduleAlarmBinding) obj, i12);
            case 46:
                return l0((LiveData) obj, i12);
            case 47:
                return l((LiveData) obj, i12);
            case 48:
                return K((LiveData) obj, i12);
            case 49:
                return h0((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29092r4.setLifecycleOwner(lifecycleOwner);
        this.V2.setLifecycleOwner(lifecycleOwner);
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

    private ActivityRobotDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 50, (Button) objArr[56], (ConstraintLayout) objArr[42], (FrameLayout) objArr[5], (ConstraintLayout) objArr[46], (CardView) objArr[16], (CardView) objArr[41], (CardView) objArr[28], (CardView) objArr[32], (CardView) objArr[72], (CardView) objArr[21], (CardView) objArr[10], (CardView) objArr[27], (CardView) objArr[24], (CardView) objArr[45], (Group) objArr[95], (Group) objArr[92], (AppCompatImageView) objArr[99], (AppCompatImageView) objArr[63], (ImageView) objArr[51], (ImageView) objArr[1], (ImageView) objArr[50], (ImageView) objArr[40], (ImageView) objArr[43], (ImageView) objArr[6], (ImageView) objArr[82], (ImageView) objArr[34], (ImageView) objArr[73], (ImageView) objArr[96], (ImageView) objArr[71], (ImageView) objArr[23], (ImageView) objArr[70], (ImageView) objArr[15], (ImageView) objArr[8], (ImageView) objArr[7], (ImageView) objArr[20], (ImageView) objArr[18], (ImageView) objArr[52], (ImageView) objArr[14], (ImageView) objArr[25], (ImageView) objArr[47], (ImageView) objArr[67], (ImageView) objArr[58], (ImageView) objArr[80], (ConstraintLayout) objArr[62], (ConstraintLayout) objArr[33], (ConstraintLayout) objArr[0], (LayoutRobotDetailExtendedPanelBinding) objArr[65], (ConstraintLayout) objArr[91], (ConstraintLayout) objArr[22], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[57], (ConstraintLayout) objArr[68], (ConstraintLayout) objArr[17], (FrameLayout) objArr[69], (ItemRobotScheduleAlarmBinding) objArr[64], (PAGView) objArr[48], (ConstraintLayout) objArr[66], (CameraLoadingView) objArr[60], (PAGView) objArr[93], (RecyclerView) objArr[90], (ScrollLayout) objArr[54], (TextView) objArr[98], (TextView) objArr[2], (TextView) objArr[44], (TextView) objArr[4], (TextView) objArr[30], (TextView) objArr[75], (TextView) objArr[31], (TextView) objArr[29], (TextView) objArr[74], (PointTextView) objArr[85], (PointTextView) objArr[86], (PointTextView) objArr[87], (PointTextView) objArr[88], (PointTextView) objArr[89], (TextView) objArr[84], (TextView) objArr[37], (TextView) objArr[78], (TextView) objArr[38], (TextView) objArr[36], (TextView) objArr[77], (TextView) objArr[35], (TextView) objArr[97], (TextView) objArr[61], (TextView) objArr[94], (TextView) objArr[39], (TextView) objArr[13], (TextView) objArr[83], (TextView) objArr[59], (TextView) objArr[81], (View) objArr[76], (View) objArr[79], (RobotBatteryView) objArr[3], (View) objArr[53]);
        this.f29122n5 = -1L;
        this.f29123o5 = -1L;
        this.f29059a.setTag(null);
        this.f29061b.setTag(null);
        this.f29065c.setTag(null);
        this.f29067d.setTag(null);
        this.f29069e.setTag(null);
        this.f29071f.setTag(null);
        this.f29073g.setTag(null);
        this.f29075i.setTag(null);
        this.f29081o.setTag(null);
        this.f29083p.setTag(null);
        this.f29089q.setTag(null);
        this.f29091r.setTag(null);
        this.f29093s.setTag(null);
        this.f29108y.setTag(null);
        this.f29112z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.P.setTag(null);
        this.Y.setTag(null);
        this.f29084p0.setTag(null);
        this.f29062b1.setTag(null);
        this.f29076i1.setTag(null);
        this.f29085p1.setTag(null);
        this.f29098v1.setTag(null);
        this.f29105x1.setTag(null);
        this.f29109y1.setTag(null);
        this.M1.setTag(null);
        this.V1.setTag(null);
        this.f29077i2.setTag(null);
        this.f29099v2.setTag(null);
        this.f29106x2.setTag(null);
        this.f29110y2.setTag(null);
        setContainedBinding(this.V2);
        this.f29100v3.setTag(null);
        this.f29079m4.setTag(null);
        this.f29080n4.setTag(null);
        this.f29088p4.setTag(null);
        setContainedBinding(this.f29092r4);
        this.f29094s4.setTag(null);
        this.f29096u4.setTag(null);
        TextView textView = (TextView) objArr[12];
        this.f29116h5 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[19];
        this.f29117i5 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[26];
        this.f29118j5 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[49];
        this.f29119k5 = textView4;
        textView4.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[55];
        this.f29120l5 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView5 = (TextView) objArr[9];
        this.f29121m5 = textView5;
        textView5.setTag(null);
        this.f29107x4.setTag(null);
        this.f29113z4.setTag(null);
        this.A4.setTag(null);
        this.B4.setTag(null);
        this.C4.setTag(null);
        this.E4.setTag(null);
        this.F4.setTag(null);
        this.N4.setTag(null);
        this.P4.setTag(null);
        this.Q4.setTag(null);
        this.S4.setTag(null);
        this.U4.setTag(null);
        this.W4.setTag(null);
        this.X4.setTag(null);
        this.Z4.setTag(null);
        this.f29068d5.setTag(null);
        this.f29070e5.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
