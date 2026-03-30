package com.tplink.iot.robot.setting.view.network;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.ActivityRobotNetworkManagementBinding;
import com.tplink.iot.robot.onboarding.view.RobotSetupActivity;
import com.tplink.iot.robot.setting.adapter.RobotWirelessListAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.base.SwipeRecyclerView;
import com.tplink.iot.robot.setting.model.WirelessConnectedStatusEnum;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.robot.widget.RobotNetworkBottomFragment;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotNetworkManagementActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\b\u0010\u000e\u001a\u00020\u0007H\u0014J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/robot/setting/view/network/RobotNetworkManagementActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotNetworkManagementBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel;", "Landroid/view/View$OnClickListener;", "", FirebaseAnalytics.Param.CONTENT, "Lpf0/j;", "yh", "", "getLayoutId", "initDataBinding", "initView", "loadData", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "e", "Ljava/util/List;", "wirelessList", "f", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "currentWireless", "Lcom/tplink/iot/robot/setting/adapter/RobotWirelessListAdapter;", "g", "Lcom/tplink/iot/robot/setting/adapter/RobotWirelessListAdapter;", "wirelessAdapter", "i", "I", "deleteWirelessPosition", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNetworkManagementActivity extends RobotBaseSettingsActivity<ActivityRobotNetworkManagementBinding, RobotNetworkViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<WirelessConnectedStatus> wirelessList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private WirelessConnectedStatus currentWireless;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotWirelessListAdapter wirelessAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int deleteWirelessPosition;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48206k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotNetworkManagementActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/network/RobotNetworkManagementActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotNetworkManagementActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotNetworkManagementActivity() {
        super(RobotNetworkViewModel.class);
        this.wirelessList = new ArrayList();
        this.deleteWirelessPosition = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotNetworkManagementBinding ph(RobotNetworkManagementActivity robotNetworkManagementActivity) {
        return robotNetworkManagementActivity.eh();
    }

    public static final /* synthetic */ RobotNetworkViewModel sh(RobotNetworkManagementActivity robotNetworkManagementActivity) {
        return robotNetworkManagementActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh(String str) {
        new TPMaterialDialogV3.Builder(this).i(str).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.setting.view.network.n
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotNetworkManagementActivity.zh(view);
            }
        }).create().show();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_network_management;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(this);
        eh().e(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        SwipeRecyclerView swipeRecyclerView = eh().f29317f;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        swipeRecyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotWirelessListAdapter robotWirelessListAdapter = new RobotWirelessListAdapter(this, this.wirelessList, new RobotNetworkManagementActivity$initView$1$1(this));
        this.wirelessAdapter = robotWirelessListAdapter;
        swipeRecyclerView.setAdapter(robotWirelessListAdapter);
        swipeRecyclerView.setFirstItemCanSwipe(false);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        super.loadData();
        gh().B1();
        gh().E1();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29312a.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotNetworkBottomFragment.Companion companion = RobotNetworkBottomFragment.INSTANCE;
            String string = getString(R.string.robot_add_wifi_networks);
            kotlin.jvm.internal.j.g(string, "getString(R.string.robot_add_wifi_networks)");
            String string2 = getString(R.string.robot_network_add_msg);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.robot_network_add_msg)");
            String string3 = getString(R.string.robot_network_add_now);
            kotlin.jvm.internal.j.g(string3, "getString(R.string.robot_network_add_now)");
            RobotNetworkBottomFragment robotNetworkBottomFragmentB = RobotNetworkBottomFragment.Companion.b(companion, string, string2, string3, null, 8, null);
            robotNetworkBottomFragmentB.qd(new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity$onClick$1$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RobotNetworkManagementActivity.sh(this.this$0).J1();
                }
            });
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            robotNetworkBottomFragmentB.rd(supportFragmentManager);
            return;
        }
        int id3 = eh().f29313b.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            RobotNetworkBottomFragment.Companion companion2 = RobotNetworkBottomFragment.INSTANCE;
            String string4 = getString(R.string.robot_reset_network);
            kotlin.jvm.internal.j.g(string4, "getString(R.string.robot_reset_network)");
            String string5 = getString(R.string.robot_network_reset_msg);
            kotlin.jvm.internal.j.g(string5, "getString(R.string.robot_network_reset_msg)");
            String string6 = getString(R.string.robot_network_reset_and_add_new);
            kotlin.jvm.internal.j.g(string6, "getString(R.string.robot…etwork_reset_and_add_new)");
            RobotNetworkBottomFragment robotNetworkBottomFragmentB2 = RobotNetworkBottomFragment.Companion.b(companion2, string4, string5, string6, null, 8, null);
            robotNetworkBottomFragmentB2.qd(new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity$onClick$2$1
                {
                    super(0);
                }

                @Override // yf0.a
                public /* bridge */ /* synthetic */ pf0.j invoke() {
                    invoke2();
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    RobotNetworkManagementActivity.sh(this.this$0).O1();
                }
            });
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager2, "supportFragmentManager");
            robotNetworkBottomFragmentB2.rd(supportFragmentManager2);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataN1 = gh().n1();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                boolean zIsUserRoleTypeDevice = baseALIoTDevice != null ? baseALIoTDevice.isUserRoleTypeDevice() : false;
                RobotNetworkManagementActivity.ph(RobotNetworkManagementActivity.this).f29312a.setItemEnabled(!zIsUserRoleTypeDevice);
                RobotNetworkManagementActivity.ph(RobotNetworkManagementActivity.this).f29313b.setItemEnabled(!zIsUserRoleTypeDevice);
            }
        };
        liveDataN1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<RobotComponent> liveDataX = gh().X();
        final yf0.l<RobotComponent, pf0.j> lVar2 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                ItemSettingLayoutNew itemSettingLayoutNew = RobotNetworkManagementActivity.ph(RobotNetworkManagementActivity.this).f29312a;
                kotlin.jvm.internal.j.g(itemSettingLayoutNew, "binding.itemAddWifiNetwork");
                itemSettingLayoutNew.setVisibility(robotComponent.isSupportManageNetwork() ? 0 : 8);
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.Ah(lVar2, obj);
            }
        });
        LiveData<WirelessConnectedStatus> liveDataI1 = gh().I1();
        final yf0.l<WirelessConnectedStatus, pf0.j> lVar3 = new yf0.l<WirelessConnectedStatus, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WirelessConnectedStatus wirelessConnectedStatus) {
                invoke2(wirelessConnectedStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WirelessConnectedStatus wirelessConnectedStatus) {
                if (wirelessConnectedStatus == null || !kotlin.jvm.internal.j.c(wirelessConnectedStatus.getStatus(), WirelessConnectedStatusEnum.CONNECTED.getValue())) {
                    return;
                }
                RobotNetworkManagementActivity.this.currentWireless = wirelessConnectedStatus;
                int size = RobotNetworkManagementActivity.this.wirelessList.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        i11 = -1;
                        break;
                    } else if (kotlin.jvm.internal.j.c(((WirelessConnectedStatus) RobotNetworkManagementActivity.this.wirelessList.get(i11)).getSsid(), wirelessConnectedStatus.getSsid())) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 != -1) {
                    RobotNetworkManagementActivity.this.wirelessList.remove(i11);
                }
                RobotNetworkManagementActivity.this.wirelessList.add(0, wirelessConnectedStatus);
                RobotWirelessListAdapter robotWirelessListAdapter = RobotNetworkManagementActivity.this.wirelessAdapter;
                if (robotWirelessListAdapter == null) {
                    kotlin.jvm.internal.j.y("wirelessAdapter");
                    robotWirelessListAdapter = null;
                }
                robotWirelessListAdapter.u(RobotNetworkManagementActivity.this.wirelessList);
            }
        };
        liveDataI1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.Bh(lVar3, obj);
            }
        });
        LiveData<List<WirelessConnectedStatus>> liveDataH1 = gh().H1();
        final yf0.l<List<? extends WirelessConnectedStatus>, pf0.j> lVar4 = new yf0.l<List<? extends WirelessConnectedStatus>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends WirelessConnectedStatus> list) {
                invoke2((List<WirelessConnectedStatus>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<WirelessConnectedStatus> list) {
                List<WirelessConnectedStatus> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                RobotNetworkManagementActivity.this.wirelessList.clear();
                WirelessConnectedStatus wirelessConnectedStatus = RobotNetworkManagementActivity.this.currentWireless;
                RobotWirelessListAdapter robotWirelessListAdapter = null;
                if (kotlin.jvm.internal.j.c(wirelessConnectedStatus != null ? wirelessConnectedStatus.getStatus() : null, WirelessConnectedStatusEnum.CONNECTED.getValue())) {
                    List list3 = RobotNetworkManagementActivity.this.wirelessList;
                    WirelessConnectedStatus wirelessConnectedStatus2 = RobotNetworkManagementActivity.this.currentWireless;
                    kotlin.jvm.internal.j.e(wirelessConnectedStatus2);
                    list3.add(wirelessConnectedStatus2);
                }
                RobotNetworkManagementActivity robotNetworkManagementActivity = RobotNetworkManagementActivity.this;
                for (WirelessConnectedStatus wirelessConnectedStatus3 : list) {
                    String ssid = wirelessConnectedStatus3.getSsid();
                    WirelessConnectedStatus wirelessConnectedStatus4 = robotNetworkManagementActivity.currentWireless;
                    if (!kotlin.jvm.internal.j.c(ssid, wirelessConnectedStatus4 != null ? wirelessConnectedStatus4.getSsid() : null)) {
                        robotNetworkManagementActivity.wirelessList.add(wirelessConnectedStatus3);
                    }
                }
                RobotWirelessListAdapter robotWirelessListAdapter2 = RobotNetworkManagementActivity.this.wirelessAdapter;
                if (robotWirelessListAdapter2 == null) {
                    kotlin.jvm.internal.j.y("wirelessAdapter");
                } else {
                    robotWirelessListAdapter = robotWirelessListAdapter2;
                }
                robotWirelessListAdapter.u(RobotNetworkManagementActivity.this.wirelessList);
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.Ch(lVar4, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO1 = gh().o1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                if (!boolA.booleanValue()) {
                    f0.A(RobotNetworkManagementActivity.this, R.string.general_failed);
                    return;
                }
                int size = RobotNetworkManagementActivity.this.wirelessList.size();
                int i11 = RobotNetworkManagementActivity.this.deleteWirelessPosition;
                boolean z11 = false;
                if (i11 >= 0 && i11 < size) {
                    z11 = true;
                }
                if (z11) {
                    RobotNetworkManagementActivity.this.wirelessList.remove(RobotNetworkManagementActivity.this.deleteWirelessPosition);
                    RobotWirelessListAdapter robotWirelessListAdapter = RobotNetworkManagementActivity.this.wirelessAdapter;
                    if (robotWirelessListAdapter == null) {
                        kotlin.jvm.internal.j.y("wirelessAdapter");
                        robotWirelessListAdapter = null;
                    }
                    robotWirelessListAdapter.u(RobotNetworkManagementActivity.this.wirelessList);
                }
            }
        };
        liveDataO1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.subscribeToViewModel$lambda$5(lVar5, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataQ1 = gh().q1();
        final yf0.l<p20.a<Integer>, pf0.j> lVar6 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotNetworkManagementActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA;
                if (aVar == null || (numA = aVar.a()) == null) {
                    return;
                }
                int iIntValue = numA.intValue();
                if (iIntValue == -1) {
                    f0.A(RobotNetworkManagementActivity.this, R.string.common_operation_failed);
                }
                if (iIntValue == 0) {
                    String deviceModel = RobotNetworkManagementActivity.sh(RobotNetworkManagementActivity.this).getDeviceModel();
                    if (deviceModel != null) {
                        RobotSetupActivity.INSTANCE.a(RobotNetworkManagementActivity.this, deviceModel);
                        return;
                    }
                    return;
                }
                switch (iIntValue) {
                    case -3008:
                        RobotNetworkManagementActivity robotNetworkManagementActivity = RobotNetworkManagementActivity.this;
                        String string = robotNetworkManagementActivity.getString(R.string.robot_power_switch_turn_off);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.robot_power_switch_turn_off)");
                        robotNetworkManagementActivity.yh(string);
                        break;
                    case -3007:
                    case -3006:
                        RobotNetworkManagementActivity robotNetworkManagementActivity2 = RobotNetworkManagementActivity.this;
                        String string2 = robotNetworkManagementActivity2.getString(R.string.robot_something_wrong);
                        kotlin.jvm.internal.j.g(string2, "getString(R.string.robot_something_wrong)");
                        robotNetworkManagementActivity2.yh(string2);
                        break;
                    case -3005:
                        RobotNetworkManagementActivity robotNetworkManagementActivity3 = RobotNetworkManagementActivity.this;
                        String string3 = robotNetworkManagementActivity3.getString(R.string.robot_operation_start_clean_failed_upgrading);
                        kotlin.jvm.internal.j.g(string3, "getString(R.string.robot…t_clean_failed_upgrading)");
                        robotNetworkManagementActivity3.yh(string3);
                        break;
                    default:
                        switch (iIntValue) {
                            case -3003:
                                RobotNetworkManagementActivity robotNetworkManagementActivity4 = RobotNetworkManagementActivity.this;
                                String string4 = robotNetworkManagementActivity4.getString(R.string.robot_operation_start_clean_failed_emptying);
                                kotlin.jvm.internal.j.g(string4, "getString(R.string.robot…rt_clean_failed_emptying)");
                                robotNetworkManagementActivity4.yh(string4);
                                break;
                            case -3002:
                                RobotNetworkManagementActivity robotNetworkManagementActivity5 = RobotNetworkManagementActivity.this;
                                String string5 = robotNetworkManagementActivity5.getString(R.string.robot_unable_to_change_wifi);
                                kotlin.jvm.internal.j.g(string5, "getString(R.string.robot_unable_to_change_wifi)");
                                robotNetworkManagementActivity5.yh(string5);
                                break;
                            case -3001:
                                RobotNetworkManagementActivity robotNetworkManagementActivity6 = RobotNetworkManagementActivity.this;
                                String string6 = robotNetworkManagementActivity6.getString(R.string.robot_operation_start_clean_failed_low_battery);
                                kotlin.jvm.internal.j.g(string6, "getString(R.string.robot…clean_failed_low_battery)");
                                robotNetworkManagementActivity6.yh(string6);
                                break;
                            default:
                                f0.A(RobotNetworkManagementActivity.this, R.string.operation_failed_try_again);
                                break;
                        }
                        break;
                }
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotNetworkManagementActivity.Dh(lVar6, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(View view) {
    }
}
