package com.tplink.iot.robot.customclean.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotCustomCleanDetailBinding;
import com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$mCustomCleanConfigListener$2;
import com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$mRoomSelectedListener$2;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.widget.CommonRenameBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.robot.widget.RobotMopLevelGuidanceBottomFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import cu.RobotCleanRoomItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001$B\u0007¢\u0006\u0004\bO\u0010PJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002J\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000fH\u0016R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00106\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010.R\u0018\u00108\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010)\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010)\u001a\u0004\bL\u0010M¨\u0006R"}, d2 = {"Lcom/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment$b;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "ruleData", "Lpf0/j;", "Nh", "", "showType", "Oh", "", "needRefreshData", "Rh", "", "", "roomIdList", "Mh", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "Lh", "Ph", "initData", "initView", "Ch", "Dh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "onBackPressed", "saveName", "L8", "Lcom/tplink/iot/databinding/ActivityRobotCustomCleanDetailBinding;", "a", "Lcom/tplink/iot/databinding/ActivityRobotCustomCleanDetailBinding;", "mBinding", "Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanDetailViewModel;", "b", "Lpf0/f;", "Bh", "()Lcom/tplink/iot/robot/customclean/viewmodel/RobotCustomCleanDetailViewModel;", "mViewModel", "c", "Ljava/lang/String;", "mDeviceIdMD5", "d", "Ljava/lang/Integer;", "mMapId", "e", "mCustomCleanRuleId", "f", "mSelectedRoomId", "g", "mCurShowType", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "i", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "mRoomCleanOrderAdapter", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "k", "Lcom/tplink/iot/robot/widget/CommonRenameBottomFragment;", "mCustomCleanEditNameFragment", "Landroid/view/ViewGroup;", "o", "Landroid/view/ViewGroup;", "mMapViewContainer", "Lua0/b;", "p", "zh", "()Lua0/b;", "mCustomCleanConfigListener", "Lua0/g;", "q", "Ah", "()Lua0/g;", "mRoomSelectedListener", "<init>", "()V", "s", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanDetailActivity extends BaseActivity implements View.OnClickListener, CommonRenameBottomFragment.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityRobotCustomCleanDetailBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Integer mMapId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Integer mCustomCleanRuleId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mSelectedRoomId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Integer mCurShowType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotRoomCleanOrderAdapter mRoomCleanOrderAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CommonRenameBottomFragment mCustomCleanEditNameFragment;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ViewGroup mMapViewContainer;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f46877r = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<RobotCustomCleanDetailViewModel>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotCustomCleanDetailViewModel invoke() {
            RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = this.this$0;
            RobotCustomCleanDetailActivity robotCustomCleanDetailActivity2 = this.this$0;
            return (RobotCustomCleanDetailViewModel) new ViewModelProvider(robotCustomCleanDetailActivity, new RobotViewModelFactory(robotCustomCleanDetailActivity2, robotCustomCleanDetailActivity2.mDeviceIdMD5)).get(RobotCustomCleanDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCustomCleanConfigListener = kotlin.b.b(new yf0.a<RobotCustomCleanDetailActivity$mCustomCleanConfigListener$2.a>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$mCustomCleanConfigListener$2

        /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$mCustomCleanConfigListener$2$a", "Lua0/b;", "", "itemId", "itemName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "config", "Lpf0/j;", "t4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotCustomCleanDetailActivity f46881a;

            a(RobotCustomCleanDetailActivity robotCustomCleanDetailActivity) {
                this.f46881a = robotCustomCleanDetailActivity;
            }

            @Override // ua0.b
            public void t4(String str, String str2, RobotCleanConfig robotCleanConfig) {
                String string;
                this.f46881a.mSelectedRoomId = str;
                this.f46881a.Bh().v0(str);
                ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding = this.f46881a.mBinding;
                if (activityRobotCustomCleanDetailBinding == null) {
                    j.y("mBinding");
                    activityRobotCustomCleanDetailBinding = null;
                }
                RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = this.f46881a;
                RobotMapCleanConfigView robotMapCleanConfigView = activityRobotCustomCleanDetailBinding.f29039z;
                Integer num = robotCustomCleanDetailActivity.mCurShowType;
                RobotMapCleanConfigView robotMapCleanConfigView2 = num != null && num.intValue() == 2 ? robotMapCleanConfigView : null;
                if (robotMapCleanConfigView2 != null) {
                    if (str == null) {
                        activityRobotCustomCleanDetailBinding.f29022b.setVisibility(8);
                        return;
                    }
                    activityRobotCustomCleanDetailBinding.f29022b.setVisibility(0);
                    if (robotCleanConfig == null) {
                        robotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
                    }
                    robotMapCleanConfigView2.setRobotCleanConfig(robotCleanConfig);
                    StringBuilder sb2 = new StringBuilder();
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb2.append(str2);
                    sb2.append(' ');
                    Context context = robotMapCleanConfigView2.getContext();
                    if (context != null && (string = context.getString(R.string.robot_cleaning_preferences)) != null) {
                        str3 = string;
                    }
                    sb2.append(str3);
                    activityRobotCustomCleanDetailBinding.f29035v.setText(sb2.toString());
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

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRoomSelectedListener = kotlin.b.b(new yf0.a<RobotCustomCleanDetailActivity$mRoomSelectedListener$2.a>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$mRoomSelectedListener$2

        /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$mRoomSelectedListener$2$a", "Lua0/g;", "", "", "selectedRoomIdList", "Lpf0/j;", "j1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ua0.g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RobotCustomCleanDetailActivity f46882a;

            a(RobotCustomCleanDetailActivity robotCustomCleanDetailActivity) {
                this.f46882a = robotCustomCleanDetailActivity;
            }

            @Override // ua0.g
            public void j1(List<String> list) {
                Integer num = this.f46882a.mCurShowType;
                if (num != null && num.intValue() == 1) {
                    this.f46882a.Rh(true);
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

    /* JADX INFO: renamed from: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "mapId", "customRuleId", "", "requestCode", "Lpf0/j;", "a", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "INTENT_KEY_CUSTOM_RULE_ID", "Ljava/lang/String;", "INTENT_KEY_MAP_ID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5, String mapId, String customRuleId, Integer requestCode) {
            pf0.j jVar;
            j.h(context, "context");
            j.h(deviceIdMD5, "deviceIdMD5");
            j.h(mapId, "mapId");
            j.h(customRuleId, "customRuleId");
            Intent intent = new Intent(context, (Class<?>) RobotCustomCleanDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("map_id", mapId);
            intent.putExtra("custom_rule_id", customRuleId);
            if (requestCode != null) {
                context.startActivityForResult(intent, requestCode.intValue());
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                Companion companion = RobotCustomCleanDetailActivity.INSTANCE;
                context.startActivity(intent);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$b", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "", "Lcu/a;", "roomList", "Lpf0/j;", "L1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotRoomCleanOrderAdapter.a {
        b() {
        }

        @Override // com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter.a
        public void L1(List<RobotCleanRoomItem> roomList) {
            j.h(roomList, "roomList");
            List<RobotCleanRoomItem> list = roomList;
            ArrayList arrayList = new ArrayList(s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((RobotCleanRoomItem) it.next()).getRoomId());
            }
            RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = RobotCustomCleanDetailActivity.this;
            robotCustomCleanDetailActivity.Mh(arrayList);
            ViewGroup viewGroup = robotCustomCleanDetailActivity.mMapViewContainer;
            if (viewGroup != null) {
                ra0.b.c0(robotCustomCleanDetailActivity.mDeviceIdMD5, viewGroup, arrayList);
            }
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$c", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotMapCleanConfigView.b {
        c() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
        public void D8() {
            RobotMopLevelGuidanceBottomFragment robotMopLevelGuidanceBottomFragmentA = RobotMopLevelGuidanceBottomFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = RobotCustomCleanDetailActivity.this.getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            robotMopLevelGuidanceBottomFragmentA.Zc(supportFragmentManager);
        }
    }

    /* JADX INFO: compiled from: RobotCustomCleanDetailActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/customclean/view/RobotCustomCleanDetailActivity$d", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements RobotMapCleanConfigView.a {
        d() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            j.h(configType, "configType");
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            j.h(cleanConfig, "cleanConfig");
            RobotCustomCleanDetailActivity.this.Lh(cleanConfig);
        }
    }

    private final ua0.g Ah() {
        return (ua0.g) this.mRoomSelectedListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotCustomCleanDetailViewModel Bh() {
        return (RobotCustomCleanDetailViewModel) this.mViewModel.getValue();
    }

    private final void Ch() {
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = this.mRoomCleanOrderAdapter;
        if (robotRoomCleanOrderAdapter != null) {
            robotRoomCleanOrderAdapter.r(new b());
        }
        ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding = this.mBinding;
        if (activityRobotCustomCleanDetailBinding == null) {
            j.y("mBinding");
            activityRobotCustomCleanDetailBinding = null;
        }
        RobotMapCleanConfigView robotMapCleanConfigView = activityRobotCustomCleanDetailBinding.f29039z;
        robotMapCleanConfigView.setShowMopQuestionIcon(true, new c());
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(new d());
    }

    private final void Dh() {
        RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModelBh = Bh();
        LiveData<Boolean> liveDataN0 = robotCustomCleanDetailViewModelBh.n0();
        final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$1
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
                j.g(it, "it");
                if (it.booleanValue()) {
                    CommonRenameBottomFragment commonRenameBottomFragment = this.this$0.mCustomCleanEditNameFragment;
                    if (commonRenameBottomFragment != null) {
                        commonRenameBottomFragment.dismissAllowingStateLoss();
                    }
                    this.this$0.mCustomCleanEditNameFragment = null;
                    this.this$0.finish();
                }
            }
        };
        liveDataN0.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Eh(lVar, obj);
            }
        });
        LiveData<CustomCleanRuleData> liveDataU = robotCustomCleanDetailViewModelBh.U();
        final l<CustomCleanRuleData, pf0.j> lVar2 = new l<CustomCleanRuleData, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomCleanRuleData customCleanRuleData) {
                invoke2(customCleanRuleData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomCleanRuleData it) {
                RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = this.this$0;
                j.g(it, "it");
                robotCustomCleanDetailActivity.Nh(it);
            }
        };
        liveDataU.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Fh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = robotCustomCleanDetailViewModelBh.a0();
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$3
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
                j.g(it, "it");
                if (it.booleanValue()) {
                    RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = this.this$0;
                    Intent intent = new Intent();
                    intent.putExtra("intent_flag_delete_custom_clean_rule", true);
                    pf0.j jVar = pf0.j.f86523a;
                    robotCustomCleanDetailActivity.setResult(-1, intent);
                    this.this$0.finish();
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Gh(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataP0 = robotCustomCleanDetailViewModelBh.p0();
        final l<Boolean, pf0.j> lVar4 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$4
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
                j.g(it, "it");
                if (it.booleanValue()) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataP0.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Hh(lVar4, obj);
            }
        });
        LiveData<Boolean> liveDataQ0 = robotCustomCleanDetailViewModelBh.q0();
        final l<Boolean, pf0.j> lVar5 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$5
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
                j.g(it, "it");
                if (it.booleanValue()) {
                    f0.w(this.this$0);
                } else {
                    f0.j();
                }
            }
        };
        liveDataQ0.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Ih(lVar5, obj);
            }
        });
        LiveData<Integer> liveDataT = robotCustomCleanDetailViewModelBh.T();
        final l<Integer, pf0.j> lVar6 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.customclean.view.RobotCustomCleanDetailActivity$initSubscribe$1$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                RobotCustomCleanDetailActivity robotCustomCleanDetailActivity = this.this$0;
                j.g(it, "it");
                robotCustomCleanDetailActivity.Oh(it.intValue());
            }
        };
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.robot.customclean.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCustomCleanDetailActivity.Jh(lVar6, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(RobotCustomCleanDetailActivity this$0) {
        j.h(this$0, "this$0");
        qb0.a.f("TPRobotMapAPI", "displayRobotMapView done");
        RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModelBh = this$0.Bh();
        CustomCleanRuleData it = robotCustomCleanDetailViewModelBh.U().getValue();
        if (it != null) {
            j.g(it, "it");
            this$0.Nh(it);
        }
        Integer it2 = robotCustomCleanDetailViewModelBh.T().getValue();
        if (it2 != null) {
            j.g(it2, "it");
            this$0.Oh(it2.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh(RobotCleanConfig robotCleanConfig) {
        String str;
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup == null || (str = this.mSelectedRoomId) == null) {
            return;
        }
        Bh().x0(str, robotCleanConfig);
        ra0.b.e0(this.mDeviceIdMD5, viewGroup, str, robotCleanConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(List<String> list) {
        Bh().y0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(CustomCleanRuleData customCleanRuleData) {
        List<RobotCleanItemParams> cleanItemList;
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup == null || (cleanItemList = customCleanRuleData.getCleanItemList()) == null) {
            return;
        }
        ArrayList<RobotCleanItemParams> arrayList = new ArrayList();
        for (Object obj : cleanItemList) {
            if (((RobotCleanItemParams) obj).getId() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
        for (RobotCleanItemParams robotCleanItemParams : arrayList) {
            arrayList2.add(new Pair(String.valueOf(robotCleanItemParams.getId()), new RobotCleanConfig(robotCleanItemParams.getCleanTimes(), robotCleanItemParams.getSweepLevel(), robotCleanItemParams.getMopLevel(), null, 8, null)));
        }
        ra0.b.a0(this.mDeviceIdMD5, viewGroup, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(int i11) {
        List listI;
        List<RobotCleanItemParams> cleanItemList;
        RobotCleanItemParams robotCleanItemParams;
        Integer id2;
        ViewGroup viewGroup = this.mMapViewContainer;
        ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding = null;
        if (viewGroup != null) {
            if (i11 == 0) {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_DISPLAY_CUSTOM_CLEAN);
                ra0.b.c0(this.mDeviceIdMD5, viewGroup, r.i());
            } else if (i11 == 1) {
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_UPDATE_ROOM_ORDER);
                ra0.b.d0(this.mDeviceIdMD5, viewGroup);
                Sh(this, false, 1, null);
            } else if (i11 == 2) {
                CustomCleanRuleData value = Bh().U().getValue();
                String string = (value == null || (cleanItemList = value.getCleanItemList()) == null || (robotCleanItemParams = (RobotCleanItemParams) CollectionsKt___CollectionsKt.N(cleanItemList)) == null || (id2 = robotCleanItemParams.getId()) == null) ? null : id2.toString();
                ra0.b.N(this.mDeviceIdMD5, viewGroup, RobotMapEditOperation.OPERATION_CUSTOM_ROOM_CLEAN);
                String str = this.mDeviceIdMD5;
                if (string == null || (listI = q.d(string)) == null) {
                    listI = r.i();
                }
                ra0.b.c0(str, viewGroup, listI);
            }
            this.mCurShowType = Integer.valueOf(i11);
        }
        ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding2 = this.mBinding;
        if (activityRobotCustomCleanDetailBinding2 == null) {
            j.y("mBinding");
        } else {
            activityRobotCustomCleanDetailBinding = activityRobotCustomCleanDetailBinding2;
        }
        activityRobotCustomCleanDetailBinding.f29022b.setVisibility(8);
    }

    private final void Ph() {
        new TPMaterialDialogV3.Builder(this).setMessage(R.string.robot_delete_custom_confirm_tips).n(R.string.common_delete, R.color.common_iot_red, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.customclean.view.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotCustomCleanDetailActivity.Qh(this.f46891a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_main_blue, null).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(RobotCustomCleanDetailActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Bh().J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Rh(boolean z11) {
        List<Pair<String, String>> listM;
        ViewGroup viewGroup = this.mMapViewContainer;
        if (viewGroup == null || (listM = ra0.b.m(this.mDeviceIdMD5, viewGroup)) == null) {
            return;
        }
        List<Pair<String, String>> list = listM;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            j.g(first, "roomInfo.first");
            Object second = pair.getSecond();
            j.g(second, "roomInfo.second");
            arrayList.add(new RobotCleanRoomItem((String) first, (String) second));
        }
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = this.mRoomCleanOrderAdapter;
        if (robotRoomCleanOrderAdapter != null) {
            robotRoomCleanOrderAdapter.t(arrayList);
        }
        if (!z11) {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(s.s(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((RobotCleanRoomItem) it2.next()).getRoomId());
            }
            Mh(arrayList2);
        }
    }

    static /* synthetic */ void Sh(RobotCustomCleanDetailActivity robotCustomCleanDetailActivity, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        robotCustomCleanDetailActivity.Rh(z11);
    }

    private final void initData() {
        Integer numK;
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("device_id_md5");
            if (stringExtra == null) {
                stringExtra = "";
            } else {
                j.g(stringExtra, "getStringExtra(Constant.DEVICE_ID_MD5) ?: \"\"");
            }
            this.mDeviceIdMD5 = stringExtra;
            String stringExtra2 = intent.getStringExtra("map_id");
            Integer numK2 = null;
            if (stringExtra2 != null) {
                j.g(stringExtra2, "getStringExtra(INTENT_KEY_MAP_ID)");
                numK = kotlin.text.s.k(stringExtra2);
            } else {
                numK = null;
            }
            this.mMapId = numK;
            String stringExtra3 = intent.getStringExtra("custom_rule_id");
            if (stringExtra3 != null) {
                j.g(stringExtra3, "getStringExtra(INTENT_KEY_CUSTOM_RULE_ID)");
                numK2 = kotlin.text.s.k(stringExtra3);
            }
            this.mCustomCleanRuleId = numK2;
            if (this.mMapId == null || numK2 == null) {
                finish();
            }
            Bh().r0(this.mMapId, this.mCustomCleanRuleId);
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
        com.tplink.iot.view.quicksetup.base.j.l0(this, R.color.transparent);
        ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding = this.mBinding;
        if (activityRobotCustomCleanDetailBinding == null) {
            j.y("mBinding");
            activityRobotCustomCleanDetailBinding = null;
        }
        FrameLayout frameLayout = activityRobotCustomCleanDetailBinding.f29030o;
        ra0.b.h(this.mDeviceIdMD5, frameLayout, null, false, r.l(zh(), Ah())).l(new df0.a() { // from class: com.tplink.iot.robot.customclean.view.a
            @Override // df0.a
            public final void run() {
                RobotCustomCleanDetailActivity.Kh(this.f46890a);
            }
        }).C();
        this.mMapViewContainer = frameLayout;
        RecyclerView recyclerView = activityRobotCustomCleanDetailBinding.f29031p;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter = new RobotRoomCleanOrderAdapter(this);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RobotRoomCleanOrderAdapter.SortTouchHelperCallback(robotRoomCleanOrderAdapter));
        itemTouchHelper.attachToRecyclerView(recyclerView);
        robotRoomCleanOrderAdapter.s(itemTouchHelper);
        this.mRoomCleanOrderAdapter = robotRoomCleanOrderAdapter;
        recyclerView.setAdapter(robotRoomCleanOrderAdapter);
    }

    private final ua0.b zh() {
        return (ua0.b) this.mCustomCleanConfigListener.getValue();
    }

    @Override // com.tplink.iot.robot.widget.CommonRenameBottomFragment.b
    public void L8(String saveName) {
        j.h(saveName, "saveName");
        Bh().S(saveName);
        CommonRenameBottomFragment commonRenameBottomFragment = this.mCustomCleanEditNameFragment;
        if (commonRenameBottomFragment != null) {
            commonRenameBottomFragment.dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModelBh = Bh();
        Integer value = robotCustomCleanDetailViewModelBh.T().getValue();
        if (value != null && value.intValue() == 0) {
            super.onBackPressed();
        } else {
            robotCustomCleanDetailViewModelBh.w0(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.iv_robot_custom_clean_detail_back) || (numValueOf != null && numValueOf.intValue() == R.id.iv_back_custom_clean_detail)) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_custom_clean_detail_title) {
            CommonRenameBottomFragment commonRenameBottomFragmentB = CommonRenameBottomFragment.Companion.b(CommonRenameBottomFragment.INSTANCE, 0, 1, null);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            commonRenameBottomFragmentB.cd(supportFragmentManager, this, Bh().V().getValue());
            this.mCustomCleanEditNameFragment = commonRenameBottomFragmentB;
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_custom_clean_detail_save) {
            Bh().s0();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_edit_custom_clean_order) {
            Bh().w0(1);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_robot_edit_custom_clean_preference) {
            Bh().w0(2);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_delete_custom_clean) {
            Ph();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_robot_custom_clean_detail);
        ActivityRobotCustomCleanDetailBinding activityRobotCustomCleanDetailBinding = (ActivityRobotCustomCleanDetailBinding) contentView;
        activityRobotCustomCleanDetailBinding.setLifecycleOwner(this);
        activityRobotCustomCleanDetailBinding.d(this);
        activityRobotCustomCleanDetailBinding.e(Bh());
        j.g(contentView, "setContentView<ActivityR…el = mViewModel\n        }");
        this.mBinding = activityRobotCustomCleanDetailBinding;
        initView();
        Ch();
        Dh();
    }
}
