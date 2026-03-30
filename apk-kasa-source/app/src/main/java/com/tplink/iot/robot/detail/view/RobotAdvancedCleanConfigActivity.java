package com.tplink.iot.robot.detail.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotAdvancedCleanConfigBinding;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2;
import com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotMopLevelGuidanceBottomFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import cu.RobotCleanRoomItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import sa0.RobotCleanRoomInfo;

/* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u00014\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0003H\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0014R!\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\u001c\u001a\u0004\b6\u00107¨\u0006<"}, d2 = {"Lcom/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "rh", "Bh", "initData", "initView", "vh", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "Landroid/view/View;", "v", "onClick", "onBackPressed", "", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityRobotAdvancedCleanConfigBinding;", "b", "Lcom/tplink/iot/databinding/ActivityRobotAdvancedCleanConfigBinding;", "mBinding", "Lcom/tplink/iot/robot/detail/viewmodel/RobotAdvancedCleanConfigViewModel;", "c", "Lpf0/f;", "uh", "()Lcom/tplink/iot/robot/detail/viewmodel/RobotAdvancedCleanConfigViewModel;", "mViewModel", "d", "mAdvancedCleanSelectedRoomId", "", "Lsa0/a;", "e", "sh", "()Ljava/util/List;", "mAdvancedCleanRooms", "Landroid/view/ViewGroup;", "f", "Landroid/view/ViewGroup;", "mAdvancedCleanMapViewContainer", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "g", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "mAdvancedRoomCleanOrderAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "i", "Landroidx/recyclerview/widget/RecyclerView;", "mAdvancedCleanSortableRecyclerView", "com/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2$a", "k", "th", "()Lcom/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2$a;", "mRobotCustomCleanConfigListener", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAdvancedCleanConfigActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityRobotAdvancedCleanConfigBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mAdvancedCleanSelectedRoomId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mAdvancedCleanMapViewContainer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotRoomCleanOrderAdapter mAdvancedRoomCleanOrderAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mAdvancedCleanSortableRecyclerView;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f46999o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RobotAdvancedCleanConfigViewModel>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotAdvancedCleanConfigViewModel invoke() {
            RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity = this.this$0;
            RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity2 = this.this$0;
            return (RobotAdvancedCleanConfigViewModel) new ViewModelProvider(robotAdvancedCleanConfigActivity, new RobotViewModelFactory(robotAdvancedCleanConfigActivity2, robotAdvancedCleanConfigActivity2.mDeviceIdMD5)).get(RobotAdvancedCleanConfigViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mAdvancedCleanRooms = kotlin.b.b(new yf0.a<List<RobotCleanRoomInfo>>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$mAdvancedCleanRooms$2
        @Override // yf0.a
        public final List<RobotCleanRoomInfo> invoke() {
            return new ArrayList();
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotCustomCleanConfigListener = kotlin.b.b(new yf0.a<RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2.a>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2

        /* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2$a", "Lua0/b;", "", "itemId", "itemName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "config", "Lpf0/j;", "t4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotAdvancedCleanConfigActivity f47004a;

            a(RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity) {
                this.f47004a = robotAdvancedCleanConfigActivity;
            }

            @Override // ua0.b
            public void t4(String str, String str2, RobotCleanConfig robotCleanConfig) {
                RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModelUh = this.f47004a.uh();
                RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity = this.f47004a;
                robotAdvancedCleanConfigActivity.mAdvancedCleanSelectedRoomId = str;
                robotAdvancedCleanConfigViewModelUh.j0(str);
                ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding = robotAdvancedCleanConfigActivity.mBinding;
                if (activityRobotAdvancedCleanConfigBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityRobotAdvancedCleanConfigBinding = null;
                }
                RobotMapCleanConfigView robotMapCleanConfigView = activityRobotAdvancedCleanConfigBinding.f28968k;
                Integer value = robotAdvancedCleanConfigViewModelUh.Z().getValue();
                RobotMapCleanConfigView robotMapCleanConfigView2 = value != null && value.intValue() == 2 ? robotMapCleanConfigView : null;
                if (robotMapCleanConfigView2 != null) {
                    if (str == null) {
                        robotMapCleanConfigView2.setVisibility(8);
                        return;
                    }
                    robotMapCleanConfigView2.setVisibility(0);
                    if (robotCleanConfig == null) {
                        robotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
                    }
                    robotMapCleanConfigView2.setRobotCleanConfig(robotCleanConfig);
                }
            }
        }

        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final a invoke() {
            return new a(this.this$0);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "", "showType", "requestCode", "Lpf0/j;", "a", "(Landroid/app/Activity;Ljava/lang/String;ILjava/lang/Integer;)V", "INTENT_ADVANCED_CLEAN_SHOW_TYPE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, int showType, Integer requestCode) {
            pf0.j jVar;
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotAdvancedCleanConfigActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("intent_robot_advanced_clean_show_type", showType);
            if (requestCode != null) {
                context.startActivityForResult(intent, requestCode.intValue());
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                Companion companion = RobotAdvancedCleanConfigActivity.INSTANCE;
                context.startActivity(intent);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapCleanConfigView.a {
        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity;
            String str;
            Object next;
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
            ViewGroup viewGroup = RobotAdvancedCleanConfigActivity.this.mAdvancedCleanMapViewContainer;
            if (viewGroup == null || (str = (robotAdvancedCleanConfigActivity = RobotAdvancedCleanConfigActivity.this).mAdvancedCleanSelectedRoomId) == null) {
                return;
            }
            ra0.b.e0(robotAdvancedCleanConfigActivity.mDeviceIdMD5, viewGroup, str, cleanConfig);
            Iterator it = robotAdvancedCleanConfigActivity.sh().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.j.c(((RobotCleanRoomInfo) next).getRoomId(), str)) {
                        break;
                    }
                }
            }
            RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) next;
            if (robotCleanRoomInfo != null) {
                robotCleanRoomInfo.d(cleanConfig);
            }
        }
    }

    /* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$c", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotMapCleanConfigView.b {
        c() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
        public void D8() {
            RobotMopLevelGuidanceBottomFragment robotMopLevelGuidanceBottomFragmentA = RobotMopLevelGuidanceBottomFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = RobotAdvancedCleanConfigActivity.this.getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotMopLevelGuidanceBottomFragmentA.Zc(supportFragmentManager);
        }
    }

    /* JADX INFO: compiled from: RobotAdvancedCleanConfigActivity.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/detail/view/RobotAdvancedCleanConfigActivity$d", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "", "Lcu/a;", "roomList", "Lpf0/j;", "L1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements RobotRoomCleanOrderAdapter.a {

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        public static final class a<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f47003a;

            public a(List list) {
                this.f47003a = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                int size;
                RobotCleanRoomInfo robotCleanRoomInfo = (RobotCleanRoomInfo) t11;
                Iterator it = this.f47003a.iterator();
                int i11 = 0;
                int size2 = 0;
                while (true) {
                    size = -1;
                    if (!it.hasNext()) {
                        size2 = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.j.c(robotCleanRoomInfo.getRoomId(), (String) it.next())) {
                        break;
                    }
                    size2++;
                }
                if (size2 < 0) {
                    size2 = this.f47003a.size();
                }
                Integer numValueOf = Integer.valueOf(size2);
                RobotCleanRoomInfo robotCleanRoomInfo2 = (RobotCleanRoomInfo) t12;
                Iterator it2 = this.f47003a.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.j.c(robotCleanRoomInfo2.getRoomId(), (String) it2.next())) {
                        size = i11;
                        break;
                    }
                    i11++;
                }
                if (size < 0) {
                    size = this.f47003a.size();
                }
                return rf0.b.a(numValueOf, Integer.valueOf(size));
            }
        }

        d() {
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter.a
        public void L1(List<RobotCleanRoomItem> roomList) {
            kotlin.jvm.internal.j.h(roomList, "roomList");
            ViewGroup viewGroup = RobotAdvancedCleanConfigActivity.this.mAdvancedCleanMapViewContainer;
            if (viewGroup != null) {
                RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity = RobotAdvancedCleanConfigActivity.this;
                List<RobotCleanRoomItem> list = roomList;
                ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RobotCleanRoomItem) it.next()).getRoomId());
                }
                ra0.b.c0(robotAdvancedCleanConfigActivity.mDeviceIdMD5, viewGroup, arrayList);
                List listSh = robotAdvancedCleanConfigActivity.sh();
                if (listSh.size() > 1) {
                    kotlin.collections.v.w(listSh, new a(arrayList));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Bh() {
        uh().d0(sh());
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            uh().k0(intent2.getIntExtra("intent_robot_advanced_clean_show_type", 1));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void initView() {
        ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding = this.mBinding;
        if (activityRobotAdvancedCleanConfigBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotAdvancedCleanConfigBinding = null;
        }
        this.mAdvancedCleanMapViewContainer = activityRobotAdvancedCleanConfigBinding.f28962c;
        RecyclerView recyclerView = activityRobotAdvancedCleanConfigBinding.f28963d;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = new RobotRoomCleanOrderAdapter(this);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RobotRoomCleanOrderAdapter.SortTouchHelperCallback(robotRoomCleanOrderAdapter));
        itemTouchHelper.attachToRecyclerView(recyclerView);
        robotRoomCleanOrderAdapter.s(itemTouchHelper);
        this.mAdvancedRoomCleanOrderAdapter = robotRoomCleanOrderAdapter;
        recyclerView.setAdapter(robotRoomCleanOrderAdapter);
        this.mAdvancedCleanSortableRecyclerView = recyclerView;
    }

    private final void rh() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RobotCleanRoomInfo> sh() {
        return (List) this.mAdvancedCleanRooms.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2.a th() {
        return (RobotAdvancedCleanConfigActivity$mRobotCustomCleanConfigListener$2.a) this.mRobotCustomCleanConfigListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotAdvancedCleanConfigViewModel uh() {
        return (RobotAdvancedCleanConfigViewModel) this.mViewModel.getValue();
    }

    private final void vh() {
        ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding = this.mBinding;
        if (activityRobotAdvancedCleanConfigBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityRobotAdvancedCleanConfigBinding = null;
        }
        RobotMapCleanConfigView robotMapCleanConfigView = activityRobotAdvancedCleanConfigBinding.f28968k;
        robotMapCleanConfigView.setSettingItemGrayBackground(true);
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(new b());
        robotMapCleanConfigView.setShowMopQuestionIcon(true, new c());
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = this.mAdvancedRoomCleanOrderAdapter;
        if (robotRoomCleanOrderAdapter != null) {
            robotRoomCleanOrderAdapter.r(new d());
        }
    }

    private final void wh() {
        RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModelUh = uh();
        LiveData<String> liveDataX = robotAdvancedCleanConfigViewModelUh.X();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$initSubscribe$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ViewGroup viewGroup = this.this$0.mAdvancedCleanMapViewContainer;
                if (viewGroup != null) {
                    RobotAdvancedCleanConfigActivity robotAdvancedCleanConfigActivity = this.this$0;
                    if (str != null) {
                        RobotRoomInfo robotRoomInfoV = ra0.b.v(robotAdvancedCleanConfigActivity.mDeviceIdMD5, viewGroup, str, false);
                        ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding = null;
                        String roomName = robotRoomInfoV != null ? robotRoomInfoV.getRoomName() : null;
                        if (roomName != null) {
                            String str2 = roomName + ' ' + robotAdvancedCleanConfigActivity.getString(R.string.robot_schedule_cleaning_settings);
                            if (str2 != null) {
                                ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding2 = robotAdvancedCleanConfigActivity.mBinding;
                                if (activityRobotAdvancedCleanConfigBinding2 == null) {
                                    kotlin.jvm.internal.j.y("mBinding");
                                } else {
                                    activityRobotAdvancedCleanConfigBinding = activityRobotAdvancedCleanConfigBinding2;
                                }
                                activityRobotAdvancedCleanConfigBinding.f28965f.setText(str2);
                            }
                        }
                    }
                }
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAdvancedCleanConfigActivity.xh(lVar, obj);
            }
        });
        LiveData<Boolean> liveDataW = robotAdvancedCleanConfigViewModelUh.W();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.operation_failed_try_again);
                } else {
                    this.this$0.setResult(-1);
                    this.this$0.finish();
                }
            }
        };
        liveDataW.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAdvancedCleanConfigActivity.yh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataY = robotAdvancedCleanConfigViewModelUh.Y();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.view.RobotAdvancedCleanConfigActivity$initSubscribe$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    com.tplink.libbaseui.base.utils.f0.w(this.this$0);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAdvancedCleanConfigActivity.zh(lVar3, obj);
            }
        });
        LiveData<CustomCleanRuleData> liveDataN = robotAdvancedCleanConfigViewModelUh.N();
        final RobotAdvancedCleanConfigActivity$initSubscribe$1$4 robotAdvancedCleanConfigActivity$initSubscribe$1$4 = new RobotAdvancedCleanConfigActivity$initSubscribe$1$4(this, robotAdvancedCleanConfigViewModelUh);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.robot.detail.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAdvancedCleanConfigActivity.Ah(robotAdvancedCleanConfigActivity$initSubscribe$1$4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        rh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back_advanced_clean_detail) {
            rh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_advanced_clean_save) {
            Bh();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_advanced_clean_config);
        ActivityRobotAdvancedCleanConfigBinding activityRobotAdvancedCleanConfigBinding = (ActivityRobotAdvancedCleanConfigBinding) contentView;
        activityRobotAdvancedCleanConfigBinding.setLifecycleOwner(this);
        activityRobotAdvancedCleanConfigBinding.d(this);
        activityRobotAdvancedCleanConfigBinding.e(uh());
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityR…el = mViewModel\n        }");
        this.mBinding = activityRobotAdvancedCleanConfigBinding;
        initView();
        vh();
        wh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        uh().b0();
    }
}
