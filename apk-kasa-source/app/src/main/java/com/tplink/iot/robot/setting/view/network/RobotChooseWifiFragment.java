package com.tplink.iot.robot.setting.view.network;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.FragmentRobotChooseWifiBinding;
import com.tplink.iot.robot.onboarding.adapter.RobotScanAPListAdapter;
import com.tplink.iot.robot.setting.base.RobotSettingBaseFragment;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.robot.widget.RobotNetworkCannotFindBottomFragment;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotChooseWifiFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/robot/setting/view/network/RobotChooseWifiFragment;", "Lcom/tplink/iot/robot/setting/base/RobotSettingBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotChooseWifiBinding;", "Lpf0/j;", "kd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", ResetParams.WIFI, "td", "", "getLayoutId", "Pc", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel;", "d", "Lpf0/f;", "jd", "()Lcom/tplink/iot/robot/setting/viewmodel/RobotNetworkViewModel;", "viewModel", "Lcom/tplink/iot/robot/onboarding/adapter/RobotScanAPListAdapter;", "e", "Lcom/tplink/iot/robot/onboarding/adapter/RobotScanAPListAdapter;", "adapter", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotChooseWifiFragment extends RobotSettingBaseFragment<FragmentRobotChooseWifiBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f48192i = "RobotChooseWifiFragment";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RobotScanAPListAdapter adapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f48195f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f viewModel = kotlin.b.b(new yf0.a<RobotNetworkViewModel>() { // from class: com.tplink.iot.robot.setting.view.network.RobotChooseWifiFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotNetworkViewModel invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.robot.setting.view.network.RobotAddWifiNetworkActivity");
            return ((RobotAddWifiNetworkActivity) activity).mh();
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.network.RobotChooseWifiFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotChooseWifiFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/network/RobotChooseWifiFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotChooseWifiFragment.f48192i;
        }

        private Companion() {
        }
    }

    private final void kd() {
        this.adapter = new RobotScanAPListAdapter(jd().z1(), false, new RobotScanAPListAdapter.a() { // from class: com.tplink.iot.robot.setting.view.network.e
            @Override // com.tplink.iot.robot.onboarding.adapter.RobotScanAPListAdapter.a
            public final void a(WirelessScanInfoBean wirelessScanInfoBean) {
                RobotChooseWifiFragment.pd(this.f48211a, wirelessScanInfoBean);
            }
        });
        RecyclerView recyclerView = Jc().f34050b;
        RobotScanAPListAdapter robotScanAPListAdapter = this.adapter;
        if (robotScanAPListAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            robotScanAPListAdapter = null;
        }
        recyclerView.setAdapter(robotScanAPListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotChooseWifiFragment this$0, WirelessScanInfoBean wirelessScanInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (wirelessScanInfoBean == null) {
            h2 stepCallback = this$0.getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotJoinNetworkFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.j.c(wirelessScanInfoBean.getKeyType(), "none")) {
            this$0.td(wirelessScanInfoBean);
            return;
        }
        this$0.jd().T1(wirelessScanInfoBean);
        this$0.jd().m1(wirelessScanInfoBean);
        h2 stepCallback2 = this$0.getStepCallback();
        if (stepCallback2 != null) {
            stepCallback2.Od(RobotJoinNetworkFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(RobotChooseWifiFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jd().U1(RobotNetworkViewModel.INSTANCE.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void td(WirelessScanInfoBean wirelessScanInfoBean) {
        if (isAdded()) {
            new UniversalDialog.a().r(getString(R.string.quicksetup_ap_password_key_none)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.robot.setting.view.network.f
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    RobotChooseWifiFragment.ud();
                }
            }).m().show(getChildFragmentManager(), "");
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotSettingBaseFragment
    public void Pc() {
        Jc().f34051c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.network.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotChooseWifiFragment.qd(this.f48208a, view);
            }
        });
        kd();
        MutableLiveData<p20.a<Boolean>> mutableLiveDataW1 = jd().w1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotChooseWifiFragment$initViews$2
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
                this.this$0.Jc().f34049a.A();
                if (aVar == null || (boolA = aVar.a()) == null || boolA.booleanValue()) {
                    return;
                }
                RobotScanAPListAdapter robotScanAPListAdapter = this.this$0.adapter;
                if (robotScanAPListAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    robotScanAPListAdapter = null;
                }
                robotScanAPListAdapter.r(null);
            }
        };
        mutableLiveDataW1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChooseWifiFragment.rd(lVar, obj);
            }
        });
        LiveData<List<WirelessScanInfoBean>> liveDataA1 = jd().A1();
        final yf0.l<List<? extends WirelessScanInfoBean>, pf0.j> lVar2 = new yf0.l<List<? extends WirelessScanInfoBean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.network.RobotChooseWifiFragment$initViews$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends WirelessScanInfoBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends WirelessScanInfoBean> list) {
                this.this$0.Jc().f34049a.A();
                List<? extends WirelessScanInfoBean> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                RobotScanAPListAdapter robotScanAPListAdapter = this.this$0.adapter;
                if (robotScanAPListAdapter == null) {
                    kotlin.jvm.internal.j.y("adapter");
                    robotScanAPListAdapter = null;
                }
                robotScanAPListAdapter.r(list);
            }
        };
        liveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.network.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChooseWifiFragment.sd(lVar2, obj);
            }
        });
        PullToRefreshContainer pullToRefreshContainer = Jc().f34049a;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
        pullToRefreshContainer.e();
        Jc().d(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotSettingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f48195f.clear();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotSettingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_choose_wifi;
    }

    public final RobotNetworkViewModel jd() {
        return (RobotNetworkViewModel) this.viewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity activity;
        FragmentManager supportFragmentManager;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = Jc().f34052d.getId();
        if (numValueOf == null || numValueOf.intValue() != id2 || (activity = getActivity()) == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        RobotNetworkCannotFindBottomFragment.INSTANCE.a().kd(supportFragmentManager);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotSettingBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: compiled from: RobotChooseWifiFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/robot/setting/view/network/RobotChooseWifiFragment$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            RobotChooseWifiFragment.this.jd().t1();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud() {
    }
}
