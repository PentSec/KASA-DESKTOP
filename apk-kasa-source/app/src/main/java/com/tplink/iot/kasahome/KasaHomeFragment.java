package com.tplink.iot.kasahome;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.hellotp.features.appsettings.linkieon.LinkieOnSettingViewModel;
import com.tplink.hellotp.features.device.devicelist.CameraOnboardingStatusInteractor;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230V2WiringActivity;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230WiringActivity;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.o0;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.adapter.home.HomeShortcutItemDecoration;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devices.sensor.view.SensorDetailActivity;
import com.tplink.iot.kasaapprating.tracking.TransientEvent;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity;
import com.tplink.iot.kasahome.KasaHomeFragment;
import com.tplink.iot.kasahome.adapter.KasaHomeShortcutAdapter;
import com.tplink.iot.kasahome.promotions.KasaPromotionViewModel;
import com.tplink.iot.kasahome.view.dialog.HomeAddMenuBottomSheet;
import com.tplink.iot.kasahome.viewmodel.KasaHomeInteractViewModel;
import com.tplink.iot.kasahome.widget.BridgeScrollView;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.home.SecureAccountWithMFADialog;
import com.tplink.iot.mfa.home.VerificationCodeBottomActivity;
import com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity;
import com.tplink.iot.view.familymanager.FamilyDetailActivity;
import com.tplink.iot.view.familymanager.FamilyListActivity;
import com.tplink.iot.view.home.alldevice.HomeAllDevicesActivity;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.view.home.nextevent.NextEventListActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.StoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.login.CloudRegionChooseActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.viewmodel.home.HomeMainViewModel;
import com.tplink.iot.weeklyreport.view.WeeklyReportWebActivity;
import com.tplink.iot.widget.ListContentDialog;
import com.tplink.iot.widget.colorbulb.NextEventBulbTintView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.firmware.FirmwareUpdateLevel;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserInfo;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.context.AccountTokenInstance;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.events.data.CameraEventData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qw.a;
import zs.e;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHomeFragment extends HomeBaseFragment implements View.OnClickListener, g10.a {
    private KasaPromotionViewModel A;
    private String A4;
    private KasaDataMigrationViewModel B;
    private String D4;
    private String E4;
    private Dialog F4;
    private LoseControlDialogController G4;
    private AclAuthViewModel H;
    private ListContentDialog H4;
    private LinkieOnSettingViewModel I;
    private Runnable I4;
    private Handler J4;
    private String K4;
    private PullToRefreshContainer L;
    private String L4;
    private View M;
    private ImageView M1;
    private String M4;
    private CameraOnboardingStatusInteractor N4;
    private KasaHomeAllDevicesFragment O4;
    private View P;
    private TextView Q;
    private zs.e V1;
    private String V2;
    private TextView W;
    private TextView X;
    private TextView Y;
    private TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private View f45564b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View f45565b2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f45567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FrameLayout f45568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private KasaHomeShortcutAdapter f45569g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f45570i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View f45571i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private String f45572i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f45573k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private long f45574m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private String f45575n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CardView f45576o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private String f45577o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private NextEventBulbTintView f45578p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View f45579p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Toolbar f45580p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private String f45581p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private long f45582p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private io.reactivex.disposables.b f45583p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f45584q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private String f45585q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f45586r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private String f45587r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f45588s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private String f45589s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private String f45590t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private long f45591u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f45592v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private MenuItem f45593v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private String f45594v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private String f45595v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f45596v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private BridgeScrollView f45597w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f45598w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f45599x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private View f45600x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private o1.a f45601x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private boolean f45602x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HomeMainViewModel f45603y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private TextView f45604y1;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private String f45606y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private KasaHomeInteractViewModel f45607z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private String f45608z4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f45566d = KasaHomeFragment.class.getSimpleName();

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private long f45605y2 = 0;
    private boolean B4 = false;
    private boolean C4 = false;
    private Runnable P4 = new x();

    class a implements Observer<ThingNextEvent> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingNextEvent thingNextEvent) {
            BaseALIoTDevice baseALIoTDeviceW0;
            String deviceRegion = (thingNextEvent == null || TextUtils.isEmpty(thingNextEvent.getThingName()) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingNextEvent.getThingName()))) == null) ? null : baseALIoTDeviceW0.getDeviceRegion();
            if (!com.tplink.iot.Utils.q.k(thingNextEvent, deviceRegion)) {
                KasaHomeFragment.this.f45573k.setVisibility(8);
                KasaHomeFragment.this.ql();
                return;
            }
            if (com.tplink.iot.Utils.q.i(thingNextEvent.getNextEvent())) {
                KasaHomeFragment.this.f45578p.setVisibility(8);
                KasaHomeFragment.this.f45584q.setVisibility(0);
            } else {
                KasaHomeFragment.this.f45584q.setVisibility(8);
                KasaHomeFragment.this.f45578p.setVisibility(0);
                KasaHomeFragment.this.f45578p.setTintColor(com.tplink.iot.Utils.q.d(thingNextEvent.getNextEvent()));
            }
            KasaHomeFragment.this.f45586r.setText(String.format("%s: %s", thingNextEvent.getNickname(), com.tplink.iot.Utils.q.e(KasaHomeFragment.this.getContext(), thingNextEvent.getNextEvent(), deviceRegion)));
            KasaHomeFragment.this.Zk();
        }
    }

    class a0 implements Observer<Boolean> {
        a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            KasaHomeFragment.this.L.A();
        }
    }

    class b0 implements Observer<TCAccountBean> {
        b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                return;
            }
            s30.e.p().f(u10.a.f());
            s30.e.p().a(u10.a.d());
            e70.e.t().l(u10.a.g());
            KasaHomeFragment.this.dj();
            KasaHomeFragment.this.Uj(tCAccountBean.getEmail());
            uo.n.r();
        }
    }

    class c0 implements Observer<TCAccountBean> {
        c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                return;
            }
            KasaHomeFragment.this.f45572i2 = tCAccountBean.getCloudUserName();
            KasaHomeFragment.this.f45581p2 = tCAccountBean.getEmail();
            KasaHomeFragment.this.f45594v2 = tCAccountBean.getNickName();
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null) {
                com.tplink.libbaseui.base.utils.f0.w(KasaHomeFragment.this.getActivity());
            } else {
                KasaHomeFragment.this.zj();
            }
        }
    }

    class e implements Observer<RunShortCutResultBean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RunShortCutResultBean runShortCutResultBean) {
            if (runShortCutResultBean == null || runShortCutResultBean.getSmartId() == null) {
                return;
            }
            if (runShortCutResultBean.getCode() == 404) {
                com.tplink.libbaseui.base.utils.f0.A(KasaHomeFragment.this.getActivity(), R.string.smart_action_condition_fail_toast);
                KasaHomeFragment.this.f45603y.i3();
                return;
            }
            if (runShortCutResultBean.isSuccess()) {
                List<String> failedDeviceNames = runShortCutResultBean.getFailedDeviceNames();
                if (failedDeviceNames != null && !failedDeviceNames.isEmpty()) {
                    String string = KasaHomeFragment.this.getString(R.string.smart_action_execute_fail_summary);
                    if (runShortCutResultBean.getSmartName() != null) {
                        string = KasaHomeFragment.this.getString(R.string.smart_action_execute_shortcut, runShortCutResultBean.getSmartName()) + "\n" + string;
                    }
                    com.tplink.iot.view.smart.utils.h.C(KasaHomeFragment.this.getContext(), failedDeviceNames, KasaHomeFragment.this.getString(R.string.smart_action_execute_fail_title), string);
                }
                KasaHomeFragment.this.f45603y.f3();
            } else {
                com.tplink.libbaseui.base.utils.f0.A(KasaHomeFragment.this.getActivity(), R.string.operation_failed_try_again);
            }
            KasaHomeFragment.this.f45569g.F(runShortCutResultBean);
        }
    }

    class e0 implements Observer<List<nt.g>> {
        e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
            if (KasaHomeFragment.this.Yj()) {
                return;
            }
            KasaHomeFragment.this.Wk();
            bb.j.d().h(t7.a.a());
            KasaHomeFragment.this.Qk(list);
        }
    }

    class f implements Observer<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                KasaHomeFragment.this.Qi(bool.booleanValue());
            }
        }
    }

    class f0 implements Observer<List<SmartInfo>> {
        f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SmartInfo> list) {
            KasaHomeFragment.this.f45569g.B(false);
            if (list == null || list.isEmpty()) {
                KasaHomeFragment.this.f45569g.E(new ArrayList());
                KasaHomeFragment.this.f45570i.setVisibility(8);
                KasaHomeFragment.this.ql();
            } else {
                KasaHomeFragment.this.f45569g.B(list.size() > 5);
                KasaHomeShortcutAdapter kasaHomeShortcutAdapter = KasaHomeFragment.this.f45569g;
                KasaHomeFragment kasaHomeFragment = KasaHomeFragment.this;
                kasaHomeShortcutAdapter.E(kasaHomeFragment.Ti(list, kasaHomeFragment.f45569g.v()));
                KasaHomeFragment.this.al();
            }
        }
    }

    class g implements Observer<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            KasaHomeFragment.this.rl();
        }
    }

    class h implements Observer<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            KasaHomeFragment.this.Ri(bool);
        }
    }

    class i implements Observer<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            KasaHomeFragment.this.L.A();
            KasaHomeFragment.this.Gj();
            KasaHomeFragment.this.Lj();
            KasaHomeFragment.this.Nj();
            KasaHomeFragment.this.Mj();
        }
    }

    class k implements Observer<EnumHomeState> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable EnumHomeState enumHomeState) {
            KasaHomeFragment.this.Vi(enumHomeState);
        }
    }

    class l implements Observer<List<String>> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<String> list) {
            if (com.tplink.iot.Utils.o.b(list)) {
                return;
            }
            qb0.a.d(KasaHomeFragment.this.f45566d, "OtherAppThingsNameListLiveData names = " + xc0.b.i(list));
            KasaHomeFragment.this.jl(list);
        }
    }

    class m implements Observer<p20.a<Boolean>> {
        m() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (boolA.booleanValue()) {
                TSnackbar.B(KasaHomeFragment.this, R.string.home_fragment_group_turn_on, -1).O();
            } else {
                TSnackbar.B(KasaHomeFragment.this, R.string.home_fragment_group_turn_off, -1).O();
            }
        }
    }

    class n implements NestedScrollView.OnScrollChangeListener {
        n() {
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
            KasaHomeFragment.this.f45607z.N(!KasaHomeFragment.this.L.v());
        }
    }

    class p implements KasaHomeShortcutAdapter.b {
        p() {
        }

        @Override // com.tplink.iot.kasahome.adapter.KasaHomeShortcutAdapter.b
        public void a(View view, int i11, String str) {
            if (KasaHomeFragment.this.Yj()) {
                return;
            }
            KasaHomeFragment.this.f45603y.m3(str);
            uo.n.H();
        }

        @Override // com.tplink.iot.kasahome.adapter.KasaHomeShortcutAdapter.b
        public void b() {
            if (KasaHomeFragment.this.getActivity() == null || !(KasaHomeFragment.this.getActivity() instanceof MainActivity)) {
                return;
            }
            ((MainActivity) KasaHomeFragment.this.getActivity()).ii();
        }
    }

    class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaHomeFragment.this.fa();
        }
    }

    class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaHomeFragment.this.Tk();
        }
    }

    class s implements e.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f45633a;

        s(List list) {
            this.f45633a = list;
        }

        @Override // zs.e.c
        public void a(View view, int i11) {
            if (i11 < 0 || i11 >= this.f45633a.size()) {
                return;
            }
            KasaHomeFragment.this.Pi((HomeFamilySelectBean) this.f45633a.get(i11));
        }

        @Override // zs.e.c
        public void b(View view) {
            if (this.f45633a.size() == 1) {
                Intent intent = new Intent(KasaHomeFragment.this.getActivity(), (Class<?>) FamilyDetailActivity.class);
                intent.putExtra("args_key_need_add_home", true);
                KasaHomeFragment.this.startActivity(intent);
            } else {
                KasaHomeFragment.this.Pc(FamilyListActivity.class);
            }
            uo.n.t();
        }
    }

    class t implements df0.g<o1.a> {
        t() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            if (KasaHomeFragment.this.f45601x2 == null || (KasaHomeFragment.this.f45601x2.i() == 0 && aVar.i() == 0)) {
                KasaHomeFragment.this.f45601x2 = aVar;
                return;
            }
            KasaHomeFragment.this.f45601x2 = aVar;
            if (KasaHomeFragment.this.f45603y == null) {
                return;
            }
            if (KasaHomeFragment.this.f45603y.w2()) {
                KasaHomeFragment.this.f45603y.d3();
                LiveMediaAPI.onNetworkChanged();
                LiveMediaAPI.destroyAllDoubleTalkClient();
                bb.j.d().c();
                return;
            }
            if (KasaHomeFragment.this.f45603y.s2()) {
                if (aVar.i() == 0) {
                    KasaHomeFragment.this.f45603y.j3();
                }
            } else if (com.tplink.libbaseui.base.core.l.e()) {
                KasaHomeFragment.this.f45603y.c3();
            }
        }
    }

    class u implements TPMaterialDialogV2.c {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f45637a;

            a(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f45637a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                KasaHomeFragment.this.f45603y.O3(KasaHomeFragment.this.f45581p2, true);
                KasaHomeFragment.this.f45603y.Q3(true);
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f45637a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f45639a;

            b(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f45639a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f45639a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        u() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            ((TextView) view.findViewById(R.id.tv_subscribe_info)).setText(R.string.cloud_account_register_receive_email_tips_new);
            ((TextView) view.getRootView().findViewById(R.id.tv_accept_email)).setOnClickListener(new a(tPMaterialDialogV2));
            ((TextView) view.findViewById(R.id.tv_not_accept_email)).setOnClickListener(new b(tPMaterialDialogV2));
        }
    }

    class v implements Observer<FamilyInfo> {
        v() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            KasaHomeFragment.this.bl();
        }
    }

    class w implements df0.g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALKasaDevice f45642a;

        w(ALKasaDevice aLKasaDevice) {
            this.f45642a = aLKasaDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            com.tplink.libbaseui.base.utils.f0.j();
            if (bool != null && bool.booleanValue()) {
                b10.a.g(KasaHomeFragment.this.getActivity(), this.f45642a.getDeviceId(), String.valueOf(KasaHomeFragment.this.f45574m4 * 1000));
            } else {
                KasaHomeFragment kasaHomeFragment = KasaHomeFragment.this;
                kasaHomeFragment.yj(kasaHomeFragment.getActivity(), this.f45642a);
            }
        }
    }

    class x implements Runnable {
        x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (ALKasaDevice aLKasaDevice : KasaHomeFragment.this.f45603y.w1()) {
                if (aLKasaDevice.isKasaCamera() && KasaHomeFragment.this.Xj(aLKasaDevice.getDeviceContext()) && !KasaHomeFragment.Wj(aLKasaDevice.getDeviceContext())) {
                    KasaHomeFragment.this.N4.R0(aLKasaDevice.getDeviceContext());
                }
            }
        }
    }

    static /* synthetic */ class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f45646b;

        static {
            int[] iArr = new int[EnumMsgSubscribeType.values().length];
            f45646b = iArr;
            try {
                iArr[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45646b[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_LOW_BATTERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45646b[EnumMsgSubscribeType.CAMERA_BATTERY_EMPTY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[EnumHomeState.values().length];
            f45645a = iArr2;
            try {
                iArr2[EnumHomeState.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45645a[EnumHomeState.LOCAL_OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    class z implements Observer<Boolean> {
        z() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            KasaHomeFragment.this.bl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aj(String str) {
        if (com.tplink.libbaseui.base.utils.f0.o()) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
        if (TextUtils.isEmpty(str)) {
            com.tplink.libbaseui.base.utils.f0.A(requireActivity(), R.string.operation_failed_try_again);
        } else {
            PrivacyPolicyActivity.INSTANCE.b(this, str);
        }
        this.f45603y.q1().observe(getViewLifecycleOwner(), new m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ak(Boolean bool) {
        rl();
    }

    private void Bj(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra(IoTSubDevice.STATUS_ONLINE, true);
            activity.startActivity(intent);
        }
    }

    private void Cj(BaseALIoTDevice baseALIoTDevice, String str) {
        switch (y.f45646b[EnumMsgSubscribeType.fromString(str).ordinal()]) {
            case 1:
            case 2:
            case 8:
                break;
            case 3:
            case 4:
                jj(baseALIoTDevice.getDeviceIdMD5(), str);
                break;
            case 5:
            case 6:
            case 7:
                Bj(baseALIoTDevice.getDeviceIdMD5());
                break;
            default:
                if (!(baseALIoTDevice instanceof ALCameraDevice)) {
                    ej(baseALIoTDevice);
                } else {
                    Zi(baseALIoTDevice.getDeviceId(), str);
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dk(List list) {
        this.f45603y.o3(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ek(Boolean bool) {
        if (bool != null) {
            qb0.a.f(this.f45566d, "Sync LnkieOnStatus = " + bool + " for FirstStartAppToday.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fj(List<TPDiscoverDevice> list) {
        if (list != null && !list.isEmpty()) {
            el(list);
            return;
        }
        ListContentDialog listContentDialog = this.H4;
        if (listContentDialog != null) {
            listContentDialog.dismiss();
            this.H4 = null;
        }
        tk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fk(Boolean bool) {
        this.L.setHasViewScroll(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gj() {
        HomeMainViewModel homeMainViewModel;
        if (getContext() == null) {
            return;
        }
        qb0.a.d(this.f45566d, "handleNotificationEvent: notificationMsgType=" + this.f45577o4 + ",fcmDeviceIdMD5=" + this.f45595v3 + ", fcmUUID=" + this.f45575n4);
        EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(this.f45577o4);
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.MFA_VERIFICATION) {
            Ij(this.M4);
            this.f45577o4 = null;
            return;
        }
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.KASA_KS230_DEVICE_ABNORMAL || enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.KASA_KS230_DEVICE_LOAD_ABNORMAL) {
            String str = this.f45595v3;
            if (str != null) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
                if ((baseALIoTDeviceW0 instanceof ALKasaDevice) && td0.b.f0(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext())) {
                    Dj();
                } else {
                    Ej();
                }
            } else {
                Ej();
            }
            this.f45577o4 = null;
            return;
        }
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE) {
            Kj();
            this.f45577o4 = null;
            return;
        }
        String strOh = ((MainActivity) getContext()).oh();
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT && !TextUtils.isEmpty(strOh)) {
            Jj(strOh);
            this.f45577o4 = null;
            return;
        }
        String str2 = this.f45595v3;
        if (str2 == null || (homeMainViewModel = this.f45603y) == null) {
            return;
        }
        String str3 = this.f45577o4;
        BaseALIoTDevice baseALIoTDeviceC1 = homeMainViewModel.c1(str2);
        if (baseALIoTDeviceC1 == null || baseALIoTDeviceC1.getDeviceState() != EnumIoTDeviceState.LOADING) {
            if (EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.getName().equals(this.f45577o4) && baseALIoTDeviceC1 != null && (baseALIoTDeviceC1.isTapoHub() || baseALIoTDeviceC1.isTapoRemodelKasaHub())) {
                this.f45595v3 = null;
                this.f45577o4 = null;
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
                    }
                    ml();
                    return;
                } else {
                    if (!baseALIoTDeviceC1.isOnline() || activity == null) {
                        return;
                    }
                    com.tplink.iot.devicecommon.utils.a.a(activity, baseALIoTDeviceC1);
                    return;
                }
            }
            if ((EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_WARM.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_COOL.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_SENSOR_TOO_HUMID.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_SENSOR_TOO_DRY.getName().equals(this.f45577o4)) && baseALIoTDeviceC1 != null && baseALIoTDeviceC1.isTapoSensor()) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity2 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity2 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity2, R.string.tip_device_offline);
                    }
                    ml();
                } else if (baseALIoTDeviceC1.isOnline() && activity2 != null) {
                    if (es.g.c(baseALIoTDeviceC1)) {
                        KasaTRVKe110DetailActivity.Mj(activity2, baseALIoTDeviceC1.getDeviceIdMD5());
                    } else {
                        SensorDetailActivity.Ci(activity2, baseALIoTDeviceC1.getDeviceIdMD5(), this.f45577o4);
                    }
                }
                this.f45595v3 = null;
                this.f45577o4 = null;
                return;
            }
            if (EnumNotificationMsgType.TAPO_THERMOSTAT_RADIATOR_VALVE.getName().equals(this.f45577o4) && baseALIoTDeviceC1 != null && baseALIoTDeviceC1.isTapoRemodelKasaEnergy()) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity3 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity3 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity3, R.string.tip_device_offline);
                    }
                    ml();
                } else if (baseALIoTDeviceC1.isOnline() && activity3 != null) {
                    if (es.g.c(baseALIoTDeviceC1)) {
                        KasaTRVKe110DetailActivity.Mj(activity3, baseALIoTDeviceC1.getDeviceIdMD5());
                    } else {
                        KasaTRVDetailNewActivity.ai(activity3, baseALIoTDeviceC1.getDeviceIdMD5());
                    }
                }
                this.f45595v3 = null;
                this.f45577o4 = null;
                return;
            }
            if ((EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.getName().equals(this.f45577o4) || EnumNotificationMsgType.TAPO_DEVICE_POWER_PROTECTION.getName().equals(this.f45577o4)) && baseALIoTDeviceC1 != null) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity4 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity4 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity4, R.string.tip_device_offline);
                    }
                    ml();
                } else if (baseALIoTDeviceC1.isOnline() && activity4 != null) {
                    com.tplink.iot.devicecommon.utils.a.a(activity4, baseALIoTDeviceC1);
                }
                this.f45595v3 = null;
                this.f45577o4 = null;
                return;
            }
            if (baseALIoTDeviceC1 == null || !baseALIoTDeviceC1.isCamera()) {
                this.f45595v3 = null;
                ml();
                com.tplink.libbaseui.base.utils.f0.j();
                return;
            }
            if (baseALIoTDeviceC1 instanceof ALCameraDevice) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceC1;
                if (aLCameraDevice.isCameraLocked()) {
                    this.f45595v3 = null;
                    com.tplink.libbaseui.base.utils.f0.j();
                    FragmentActivity activity5 = getActivity();
                    if (activity5 != null) {
                        com.tplink.iot.viewmodel.home.m.g(activity5, aLCameraDevice.getLockMessage());
                        return;
                    }
                    return;
                }
            }
            if (!baseALIoTDeviceC1.isDeviceOffLine()) {
                this.f45595v3 = null;
                this.f45577o4 = null;
                Cj(baseALIoTDeviceC1, str3);
            } else {
                this.f45595v3 = null;
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity6 = getActivity();
                if (activity6 != null) {
                    com.tplink.libbaseui.base.utils.f0.F(activity6, R.string.tip_device_offline);
                }
                ml();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gk(Integer num) {
        if (num.intValue() == 1) {
            this.f45597w.smoothScrollTo(0, 0);
        }
    }

    private void Hj() {
        if (this.f45607z.E()) {
            return;
        }
        qb0.a.d(this.f45566d, "click top view");
        this.f45607z.T(!Boolean.TRUE.equals(this.f45607z.q().getValue()) ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hk(Boolean bool) {
        if (bool.booleanValue()) {
            this.X.setText(getResources().getString(R.string.common_favorite_low_case));
            this.X.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(2131231895, null), (Drawable) null, (Drawable) null);
        } else {
            this.X.setText(getResources().getString(R.string.tap_remove_favorite));
            this.X.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, getResources().getDrawable(2131231898, null), (Drawable) null, (Drawable) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ik(String str) {
        this.Q.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jk(Float f11) {
        this.M.setAlpha(f11.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kk(Boolean bool) {
        Vk(this.X, bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lj() {
        qb0.a.d("handleWidgetCameraClickEvent", "deviceidmd5=" + this.f45587r4);
        if (this.f45603y == null) {
            return;
        }
        if (this.D4 != null && this.E4 != null) {
            uz.a aVar = new uz.a(getActivity(), "/kasacamera/clip/cameraClip");
            aVar.e("EXTRA_CLIP_DATA", this.D4);
            aVar.e("EXTRA_FILTER", this.E4);
            aVar.j();
        } else if (!this.f45596v4 && this.f45587r4 != null) {
            uz.a aVar2 = new uz.a(getActivity(), "/kasacamera/play/videoPlay");
            aVar2.e("EXTRA_KEY_DEVICE_ID", this.f45587r4);
            aVar2.f("EXTRA_IS_WATCH_LIVE", false);
            aVar2.f("EXTRA_FORCE_LANDSCAPE", false);
            aVar2.f("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
            aVar2.j();
        }
        this.D4 = null;
        this.E4 = null;
        this.f45596v4 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lk(Boolean bool) {
        Vk(this.Y, bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mj() {
        qb0.a.d("handleWidgetTapoCameraClickEvent", "deviceidmd5=" + this.f45608z4);
        if (this.f45603y == null) {
            return;
        }
        if (this.f45608z4 != null) {
            if (this.B4) {
                uz.a aVar = new uz.a(getActivity(), "/tapocamera/play/videoPlay");
                aVar.e("device_id_md5", this.f45608z4);
                aVar.j();
            }
            if (this.C4) {
                uz.a aVar2 = new uz.a(getActivity(), "/tapocamera/play/PlaybackAndMemoriesActivity");
                aVar2.e("device_id_md5", this.f45608z4);
                aVar2.j();
            }
            this.f45608z4 = null;
            this.B4 = false;
            this.C4 = false;
        }
        if (this.A4 == null || !this.C4) {
            return;
        }
        uz.a aVar3 = new uz.a(getActivity(), "/tapocamera/cloudVideo/cameraCloudVideo");
        aVar3.e("cloud_video_device_id", this.A4);
        aVar3.j();
        this.A4 = null;
        this.C4 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mk(Boolean bool) {
        Vk(this.Z, bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nj() {
        BaseALIoTDevice baseALIoTDeviceW0;
        qb0.a.d("handleWidgetTroubleShootingClickEvent", "deviceidmd5=" + this.f45606y4);
        String str = this.f45606y4;
        if (str == null || this.f45603y == null || str == null || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) {
            return;
        }
        uz.a aVar = new uz.a(getActivity(), w00.a.b(baseALIoTDeviceW0));
        aVar.e("troubleshooting_device_id_md5", this.f45606y4);
        aVar.e("device_hw_ver", baseALIoTDeviceW0.getDeviceHwVer());
        aVar.e("device_model", baseALIoTDeviceW0.getDeviceModel());
        aVar.e("device_type", baseALIoTDeviceW0.getDeviceType());
        aVar.j();
        this.f45606y4 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Nk(Boolean bool) {
        qb0.a.c("EDIT", bool);
        if (bool.booleanValue()) {
            fl();
        } else {
            Si();
        }
    }

    private void Oi() {
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel != null) {
            homeMainViewModel.Q0();
        }
    }

    private void Oj() {
        this.f45579p0 = this.f45567e.findViewById(R.id.view_line_remove_favorite);
        this.f45564b1 = this.f45567e.findViewById(R.id.view_line_move);
        this.f45571i1 = this.f45567e.findViewById(R.id.view_line_share);
        TextView textView = (TextView) this.f45567e.findViewById(R.id.iv_delete_item);
        this.W = textView;
        textView.setAlpha(1.0f);
        this.W.setClickable(true);
        this.W.setOnClickListener(this);
        TextView textView2 = (TextView) this.f45567e.findViewById(R.id.tv_device_share);
        this.Z = textView2;
        textView2.setAlpha(1.0f);
        this.Z.setClickable(true);
        this.Z.setOnClickListener(this);
        TextView textView3 = (TextView) this.f45567e.findViewById(R.id.tv_move_location);
        this.Y = textView3;
        textView3.setAlpha(1.0f);
        this.Y.setClickable(true);
        this.Y.setOnClickListener(this);
        TextView textView4 = (TextView) this.f45567e.findViewById(R.id.tv_remove_favorite);
        this.X = textView4;
        textView4.setAlpha(1.0f);
        this.X.setClickable(true);
        this.X.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ok(Boolean bool) {
        if (bool.booleanValue()) {
            Ff();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pi(HomeFamilySelectBean homeFamilySelectBean) {
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
        this.f45603y.R0(homeFamilySelectBean.getFamilyId());
    }

    @SuppressLint({"CheckResult"})
    private void Pj() {
        if (getActivity() == null) {
            return;
        }
        o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pk() {
        this.f45597w.setMaxScroll(this.f45599x.getHeight());
    }

    private void Qj(Bundle bundle) {
        this.f45568f = (FrameLayout) this.f45567e.findViewById(R.id.fl_container);
        this.f45580p1.post(new Runnable() { // from class: vs.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f91780a.kk();
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (bundle == null) {
            this.O4 = new KasaHomeAllDevicesFragment();
        } else {
            Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("KasaHomeAllDevicesFragment");
            if (fragmentFindFragmentByTag instanceof KasaHomeAllDevicesFragment) {
                this.O4 = (KasaHomeAllDevicesFragment) fragmentFindFragmentByTag;
            } else {
                this.O4 = new KasaHomeAllDevicesFragment();
            }
        }
        childFragmentManager.beginTransaction().replace(R.id.fl_container, this.O4, "KasaHomeAllDevicesFragment").commitAllowingStateLoss();
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) this.f45567e.findViewById(R.id.srv_home_list);
        this.L = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        this.L.setEnableFooter(false);
        this.L.setListener(new o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qk(List<nt.g> list) {
        uo.n.d(!com.tplink.iot.Utils.o.b(list), this.V2);
        if (list != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f45582p3 > 86400000) {
                uo.n.J(list);
                this.f45582p3 = jCurrentTimeMillis;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ri(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r10.d.H0().E1(this.f45572i2, true);
            return;
        }
        r10.d.H0().O1(this.f45572i2, System.currentTimeMillis());
        r10.d.H0().F1(this.f45572i2, r10.d.H0().Z(this.f45572i2) + 1);
        gl();
    }

    private void Rj() {
        this.f45569g = new KasaHomeShortcutAdapter(getActivity());
        this.f45570i = (RecyclerView) this.f45567e.findViewById(R.id.recycle_view_shortcut);
        this.f45570i.addItemDecoration(new HomeShortcutItemDecoration(getActivity()));
        this.f45570i.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f45570i.setItemAnimator(new DefaultItemAnimator());
        this.f45570i.setAdapter(this.f45569g);
        this.f45570i.setVisibility(8);
        this.f45569g.A(new p());
    }

    private boolean Rk() {
        long jCurrentTimeMillis = System.currentTimeMillis() - w10.c.A();
        qb0.a.d(this.f45566d, "LinkieOn expiredTime = " + jCurrentTimeMillis);
        return w10.c.h0() == -1 || jCurrentTimeMillis > 86400000;
    }

    private void Si() {
        View view = this.P;
        if (view != null) {
            o0.c(view);
            this.M.setAlpha(1.0f);
            this.M.setVisibility(8);
            Yk(true);
            this.f45568f.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDisplayMetrics().heightPixels));
            if (!this.f45607z.getIsSaveEditData()) {
                this.f45603y.l3();
            }
            this.L.setEnableHeader(true);
            this.f45600x1.setVisibility(0);
            this.f45570i.setAlpha(1.0f);
            this.f45569g.z(false);
            this.f45573k.setAlpha(1.0f);
            cl(false);
        }
        ml();
    }

    private void Sj() {
        this.f45600x1 = this.f45567e.findViewById(R.id.ll_title);
        this.f45604y1 = (TextView) this.f45567e.findViewById(R.id.title_scale_scroll_view);
        this.f45604y1.setMaxWidth((getResources().getDisplayMetrics().widthPixels * 3) / 5);
        ImageView imageView = (ImageView) this.f45567e.findViewById(R.id.title_arrow);
        this.M1 = imageView;
        imageView.setVisibility(8);
        this.f45600x1.setOnClickListener(this);
    }

    private void Sk() {
        this.f45607z.S(false);
        o0.b(this.P);
        this.Q.setText(R.string.home_toolbar_selected);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<nt.j> Ti(List<SmartInfo> list, List<nt.j> list2) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int iMin = Math.min(list.size(), 5);
        for (int i11 = 0; i11 < iMin; i11++) {
            SmartInfo smartInfo = list.get(i11);
            nt.j jVarIj = ij(smartInfo.getId(), list2);
            if (jVarIj != null) {
                jVarIj.f(smartInfo);
                jVarIj.d(this.f45603y.A2(smartInfo.getId()));
                arrayList.add(jVarIj);
            } else {
                arrayList.add(new nt.j(0, smartInfo, this.f45603y.A2(smartInfo.getId())));
            }
        }
        return arrayList;
    }

    private void Tj() {
        this.f45567e.findViewById(R.id.iv_top_operation_close).setOnClickListener(new q());
        View viewFindViewById = this.f45567e.findViewById(R.id.tv_top_operation_save);
        viewFindViewById.setVisibility(0);
        viewFindViewById.setOnClickListener(new r());
        View viewFindViewById2 = this.f45567e.findViewById(R.id.view_status_bar_cover);
        if (getActivity() != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            layoutParams.height = com.tplink.iot.Utils.j.b(getActivity());
            viewFindViewById2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tk() {
        this.f45607z.S(true);
        this.f45607z.J();
        fa();
    }

    private void Ui() {
        zs.e eVar = this.V1;
        if (eVar != null && eVar.isShowing()) {
            this.V1.dismiss();
        }
        ys.b.b().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uj(String str) {
        if (TextUtils.isEmpty(str)) {
            this.V2 = "";
        } else {
            this.V2 = ac0.a.h(str);
        }
    }

    private void Uk() {
        this.f45603y.W0();
        this.H.I();
        if (Rk()) {
            this.I.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vi(EnumHomeState enumHomeState) {
        if (enumHomeState == null) {
            return;
        }
        int i11 = y.f45645a[enumHomeState.ordinal()];
        if (i11 == 1) {
            Xi();
        } else if (i11 != 2) {
            Wi();
        } else {
            Xi();
        }
    }

    private void Vj(Bundle bundle) {
        this.G4 = new LoseControlDialogController();
        this.f45588s = this.f45567e.findViewById(R.id.view_no_internet);
        this.f45592v = this.f45567e.findViewById(R.id.view_data);
        CardView cardView = (CardView) this.f45567e.findViewById(R.id.cl_home_empty_view);
        this.f45576o = cardView;
        cardView.setVisibility(8);
        this.f45576o.setOnClickListener(this);
        Sj();
        Qj(bundle);
        Rj();
        this.M = this.f45567e.findViewById(R.id.view_bottom_operation);
        this.Q = (TextView) this.f45567e.findViewById(R.id.tv_top_operation_title);
        this.P = this.f45567e.findViewById(R.id.rl_top_operation);
        Oj();
        Tj();
        View viewFindViewById = this.f45567e.findViewById(R.id.card_next_event);
        this.f45573k = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f45573k.setVisibility(8);
        this.f45586r = (TextView) this.f45567e.findViewById(R.id.tv_next_event);
        this.f45578p = (NextEventBulbTintView) this.f45567e.findViewById(R.id.next_event_bulb_tint_view);
        this.f45584q = (ImageView) this.f45567e.findViewById(R.id.iv_lighting_effect);
        this.f45565b2 = this.f45567e.findViewById(R.id.card_account_at_risk);
        w0.o((TextView) this.f45567e.findViewById(R.id.tv_go_to_mfa), getString(R.string.turn_on_mfa), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: vs.m0
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f91761a.lk();
            }
        });
        this.f45567e.findViewById(R.id.iv_account_warm_close).setOnClickListener(this);
        BridgeScrollView bridgeScrollView = (BridgeScrollView) this.f45567e.findViewById(R.id.view_scroll);
        this.f45597w = bridgeScrollView;
        bridgeScrollView.setOnScrollChangeListener(new n());
        this.f45599x = this.f45567e.findViewById(R.id.ll_header_container);
        ql();
    }

    private void Vk(TextView textView, boolean z11) {
        if (z11) {
            textView.setAlpha(1.0f);
            textView.setClickable(true);
        } else {
            textView.setAlpha(0.6f);
            textView.setClickable(false);
        }
    }

    private void Wi() {
        bl();
        this.f45592v.setVisibility(0);
        this.f45588s.setVisibility(0);
        Ui();
    }

    public static boolean Wj(DeviceContext deviceContext) {
        return deviceContext.getOnboardingStatus() != null && deviceContext.getOnboardingStatus() == OnboardingStatus.CONFIGURED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wk() {
        Xk();
    }

    private void Xi() {
        bl();
        Wk();
        this.f45592v.setVisibility(0);
        this.f45588s.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Xj(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            return org.apache.commons.lang.b.d(cameraDeviceState.getUpdating());
        }
        return false;
    }

    private void Xk() {
        this.f45576o.setVisibility(8);
        this.f45568f.setVisibility(0);
    }

    private void Yi() {
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel != null) {
            homeMainViewModel.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Yj() {
        return org.apache.commons.lang.b.d(this.f45607z.v().getValue());
    }

    private void Yk(boolean z11) {
        if (getActivity() != null) {
            ((MainActivity) getActivity()).bi(z11);
        }
    }

    @SuppressLint({"CheckResult"})
    private void Zi(String str, String str2) {
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((enumNotificationMsgTypeFromString == EnumNotificationMsgType.MOTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.CAMERA_TAMPERING || enumNotificationMsgTypeFromString == EnumNotificationMsgType.CRYING || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PERSON_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PERSON_ENHANCED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.GLASS_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.BARK_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.MEOW_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.SMOKE_ALARM_DETECTION) && Math.abs((jCurrentTimeMillis / 1000) - this.f45574m4) < 15) {
            com.tplink.libbaseui.base.utils.f0.j();
            Bj(ac0.a.h(str));
        }
    }

    private boolean Zj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return false;
        }
        return mainActivity.Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zk() {
        if (!this.f45603y.v2() || this.f45603y.l2()) {
            this.f45573k.setVisibility(8);
        } else {
            this.f45573k.setVisibility(0);
        }
        ql();
    }

    private String aj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.qh();
    }

    private boolean ak(MainActivity mainActivity) {
        if (mainActivity == null) {
            return false;
        }
        return mainActivity.Th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void al() {
        this.f45570i.setVisibility(0);
        ql();
    }

    private long bj(MainActivity mainActivity) {
        if (mainActivity == null || mainActivity.sh() == null) {
            return 0L;
        }
        try {
            return Long.parseLong(mainActivity.sh());
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void bk(CanaryUserStatus canaryUserStatus) throws Exception {
        if (canaryUserStatus == null || canaryUserStatus.getResult() == null) {
            qb0.a.b("Geofencing canaryUserStatus is null");
            return;
        }
        if (canaryUserStatus.getResult().isEmpty()) {
            qb0.a.b("Geofencing canaryUserStatus result is empty");
            return;
        }
        CanaryUserInfo canaryUserInfo = canaryUserStatus.getResult().get(0);
        if (canaryUserInfo == null) {
            qb0.a.b("Geofencing canaryUserInfo is null");
        } else {
            w10.c.T0(System.currentTimeMillis());
            w10.c.R0(canaryUserInfo.isCanaryUser());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bl() {
        if (Yj()) {
            this.f45600x1.setVisibility(4);
            return;
        }
        FamilyInfo familyInfoP = this.f45603y.p();
        if (this.f45603y.t2() || familyInfoP == null) {
            this.f45604y1.setCompoundDrawables(null, null, null, null);
            this.f45604y1.setText(R.string.home_default_family);
            this.f45604y1.setContentDescription(getString(R.string.talkback_change_home, getString(R.string.home_default_family)));
            this.M1.setVisibility(8);
            this.f45600x1.setVisibility(0);
            return;
        }
        String name = familyInfoP.getName();
        if (TextUtils.isEmpty(name)) {
            name = getString(R.string.home_default_family);
        }
        this.f45604y1.setCompoundDrawables(null, null, null, null);
        this.f45604y1.setText(name);
        this.f45604y1.setContentDescription(getString(R.string.talkback_change_home, name));
        this.M1.setVisibility(0);
        this.f45600x1.setVisibility(0);
    }

    private String cj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        if (!com.tplink.iot.view.smart.actionsetup.conditionterminal.f.i() && System.currentTimeMillis() - w10.c.z() >= 259200000) {
            e70.e.t().f("KASA_GEO_FENCING_U2Fsd").G(new df0.g() { // from class: vs.y0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    KasaHomeFragment.bk((CanaryUserStatus) obj);
                }
            }).E(new df0.g() { // from class: vs.z0
                @Override // df0.g
                public final void accept(Object obj) {
                    qb0.a.b("get Geofencing CanaryUserStatus error...");
                }
            }).o0(bf0.a.a()).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void dk(long j11, ALKasaDevice aLKasaDevice, String str, RetrieveActivityResponse retrieveActivityResponse) throws Exception {
        if (retrieveActivityResponse != null && retrieveActivityResponse.getActivity() != null && retrieveActivityResponse.getActivity().getEvent() != null) {
            com.tplink.libbaseui.base.utils.f0.j();
            long j12 = j11 / 1000;
            if (Math.abs(j12 - this.f45574m4) < 15) {
                yj(getActivity(), aLKasaDevice);
                return;
            }
            if (Math.abs(j12 - this.f45574m4) > 190) {
                wj(str, this.f45574m4 * 1000);
                return;
            }
            CameraEventData cameraEventData = (CameraEventData) retrieveActivityResponse.getActivity().getEvent().getData();
            if (cameraEventData != null && Media.Status.ready == cameraEventData.getVideo().getStatus()) {
                wj(str, this.f45574m4 * 1000);
                return;
            }
        }
        fj(aLKasaDevice);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void dl() {
        this.f45580p1.inflateMenu(R.menu.kasa_menu_home_toolbar);
        MenuItem menuItemFindItem = this.f45580p1.getMenu().findItem(R.id.action_add_more);
        this.f45593v1 = menuItemFindItem;
        if (menuItemFindItem != null && Build.VERSION.SDK_INT >= 26) {
            menuItemFindItem.setContentDescription(getString(R.string.talkback_add_device_group));
        }
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel != null) {
            nl(homeMainViewModel.k1().getValue());
        }
        this.f45580p1.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: vs.n0
            @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f91767a.nk(menuItem);
            }
        });
        this.f45580p1.setOnTouchListener(new qw.a(new a.InterfaceC0693a() { // from class: vs.o0
            @Override // qw.a.InterfaceC0693a
            public final void K2(View view) {
                this.f91769a.ok(view);
            }
        }));
    }

    @SuppressLint({"CheckResult"})
    private void ej(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
        final ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.f45585q4;
        if (str == null) {
            str = "";
        }
        final String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            fj(aLKasaDevice);
        } else {
            k80.a.f80702k.f(str2).o0(bf0.a.a()).N0(new df0.g() { // from class: vs.w0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91789a.dk(jCurrentTimeMillis, aLKasaDevice, str2, (RetrieveActivityResponse) obj);
                }
            }, new df0.g() { // from class: vs.c1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91732a.ek(aLKasaDevice, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ek(ALKasaDevice aLKasaDevice, Throwable th2) throws Exception {
        fj(aLKasaDevice);
    }

    private void el(@NonNull List<TPDiscoverDevice> list) {
        ListContentDialog listContentDialog = this.H4;
        if (listContentDialog != null) {
            listContentDialog.dismiss();
            this.H4 = null;
        }
        int size = list.size();
        boolean z11 = size == 1;
        ListContentDialog.Builder builderG = new ListContentDialog.Builder(requireContext()).setTitle(getString(R.string.discovery_discovered_device_title)).b(getString(R.string.discovery_discovered_device_dialog_hint, Integer.valueOf(size))).e(getString(R.string.tapo_care_trial_cancel_not_now)).f(new ListContentDialog.d() { // from class: vs.a1
            @Override // com.tplink.iot.widget.ListContentDialog.d
            public final void dismiss() {
                this.f91726a.tk();
            }
        }).h(getString(z11 ? R.string.add_device : R.string.view_all)).g(new ListContentDialog.e() { // from class: vs.b1
            @Override // com.tplink.iot.widget.ListContentDialog.e
            public final void dismiss() {
                this.f91729a.pk();
            }
        });
        if (z11) {
            builderG.d(Collections.singletonList(com.tplink.iot.Utils.iot.r.g(list.get(0).getDeviceModel())));
        }
        ListContentDialog listContentDialogCreate = builderG.create();
        this.H4 = listContentDialogCreate;
        listContentDialogCreate.setCancelable(false);
        this.H4.setCanceledOnTouchOutside(false);
        this.H4.show();
    }

    @SuppressLint({"CheckResult"})
    private void fj(ALKasaDevice aLKasaDevice) {
        DeviceContextImpl localIoTDevice = aLKasaDevice.getLocalIoTDevice();
        KasaProviderRepository kasaProviderRepository = (KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(aLKasaDevice.getDeviceIdMD5(), KasaProviderRepository.class);
        if (x10.a.d(localIoTDevice, "traits.devices.ContinuousVideoRecording")) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j11 = this.f45574m4;
            if (jCurrentTimeMillis - j11 >= 60) {
                kasaProviderRepository.Y(j11).o0(bf0.a.a()).M0(new w(aLKasaDevice));
                return;
            }
        }
        com.tplink.libbaseui.base.utils.f0.j();
        yj(getActivity(), aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t fk(CameraSettingRepository cameraSettingRepository, CameraComponent cameraComponent) throws Exception {
        return cameraComponent.isSupportCheckDetectEventState() ? cameraSettingRepository.s0(this.f45574m4).i0(new lp.h()) : ze0.q.h0(Boolean.TRUE);
    }

    private void fl() {
        this.f45603y.H();
        this.X.setVisibility(0);
        this.Z.setVisibility(8);
        this.Y.setVisibility(0);
        this.f45564b1.setVisibility(0);
        this.f45571i1.setVisibility(8);
        this.f45579p0.setVisibility(8);
        Yk(false);
        this.f45568f.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDisplayMetrics().heightPixels));
        o0.a(this.M);
        this.M.setAlpha(0.8f);
        Sk();
        this.L.setEnableHeader(false);
        this.f45600x1.setVisibility(4);
        this.f45570i.setAlpha(0.6f);
        this.f45569g.z(true);
        this.f45573k.setAlpha(0.6f);
        Oi();
        cl(true);
        uo.n.l();
    }

    private String gj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gk(String str, CameraSettingRepository cameraSettingRepository, String str2, Boolean bool) throws Exception {
        g20.m mVarG1 = this.f45603y.g1(str);
        if (mVarG1 != null && (!mVarG1.f() || mVarG1.b() == FirmwareUpdateLevel.LEVEL4)) {
            com.tplink.libbaseui.base.utils.f0.j();
            return;
        }
        SdCardInfoCache sdCardInfoCache = cameraSettingRepository.u0().getSdCardInfoCache();
        SdCardStatus status = sdCardInfoCache != null ? sdCardInfoCache.getStatus() : null;
        EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(str2);
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION) {
            Bj(str);
        } else if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (SdCardStatus.NORMAL.equals(status) || SdCardStatus.UNFORMATTED.equals(status) || SdCardStatus.INSUFFICIENT.equals(status) || SdCardStatus.FULL.equals(status)) {
                    Intent intent = com.tplink.iot.Utils.iot.m.M(str) ? new Intent(activity, (Class<?>) ChildCamAndHubStoreManageActivity.class) : new Intent(activity, (Class<?>) StoreManageActivity.class);
                    intent.putExtra("device_id_md5", str);
                    activity.startActivity(intent);
                } else {
                    CameraSettingsActivity.Di(activity, str, true);
                }
            }
        } else if ((SdCardStatus.NORMAL.equals(status) || SdCardStatus.FULL.equals(status)) && this.f45574m4 > 0 && (System.currentTimeMillis() / 1000) - this.f45574m4 > 60) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                PlaybackAndMemoriesActivity.Jh(activity2, str, this.f45574m4);
            }
        } else {
            Bj(str);
        }
        com.tplink.libbaseui.base.utils.f0.j();
    }

    private void gl() {
        new TPMaterialDialogV2.Builder(getActivity()).d(R.layout.layout_subscribe_remind).f(new u()).show();
    }

    private String hj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hk(Throwable th2) throws Exception {
        th2.printStackTrace();
        ml();
        com.tplink.libbaseui.base.utils.f0.j();
    }

    private void hl(View view) {
        zs.e eVar = this.V1;
        if (eVar == null || !eVar.isShowing()) {
            ArrayList arrayList = new ArrayList();
            for (FamilyInfo familyInfo : this.f45603y.b1()) {
                HomeFamilySelectBean homeFamilySelectBean = new HomeFamilySelectBean();
                homeFamilySelectBean.setFamilyId(familyInfo.getId());
                if (familyInfo.isDefault() && familyInfo.getName() != null && familyInfo.getName().isEmpty()) {
                    homeFamilySelectBean.setFamilyName(getString(R.string.home_default_family));
                } else {
                    homeFamilySelectBean.setFamilyName(familyInfo.getName());
                }
                homeFamilySelectBean.setSelected(this.f45603y.n2(familyInfo));
                arrayList.add(homeFamilySelectBean);
            }
            zs.e eVar2 = new zs.e(getActivity(), arrayList);
            this.V1 = eVar2;
            eVar2.setAnimationStyle(R.style.home_popupAnim);
            this.V1.f(new s(arrayList));
            this.V1.g(view);
        }
    }

    private nt.j ij(String str, List<nt.j> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            for (nt.j jVar : list) {
                if (jVar != null && jVar.b() != null && str.equals(jVar.b().getId())) {
                    return jVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ik(final String str, final CameraSettingRepository cameraSettingRepository, final String str2, Object obj) throws Exception {
        if (obj instanceof DetectEventState) {
            com.tplink.libbaseui.base.utils.f0.j();
            DetectEventState detectEventState = (DetectEventState) obj;
            if (detectEventState.isEventFinish() && detectEventState.isVideoReady()) {
                PlaybackAndMemoriesActivity.Jh(getActivity(), str, this.f45574m4);
            } else {
                Bj(str);
            }
        } else {
            this.f45583p4 = this.f45603y.K1(str).o0(bf0.a.a()).N0(new df0.g() { // from class: vs.u0
                @Override // df0.g
                public final void accept(Object obj2) throws Exception {
                    this.f91782a.gk(str, cameraSettingRepository, str2, (Boolean) obj2);
                }
            }, new df0.g() { // from class: vs.v0
                @Override // df0.g
                public final void accept(Object obj2) throws Exception {
                    this.f91787a.hk((Throwable) obj2);
                }
            });
        }
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: il, reason: merged with bridge method [inline-methods] */
    public void tk() {
        if (this.I4 == null) {
            this.I4 = new Runnable() { // from class: vs.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91772a.qk();
                }
            };
        }
        if (this.J4 == null) {
            this.J4 = new Handler();
        }
        this.J4.postDelayed(this.I4, 1000L);
    }

    @SuppressLint({"CheckResult"})
    private void jj(final String str, final String str2) {
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CameraSettingRepository.class);
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(str2);
        if ((enumNotificationMsgTypeFromString != EnumNotificationMsgType.MOTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.AREA_INTRUSION_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.LINE_CROSSING_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.CAMERA_TAMPERING && enumNotificationMsgTypeFromString != EnumNotificationMsgType.CRYING && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PERSON_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PERSON_ENHANCED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.MEOW_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.BARK_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.GLASS_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.SMOKE_ALARM_DETECTION) || (System.currentTimeMillis() / 1000) - this.f45574m4 >= 60) {
            ze0.q.h0((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, CommonCameraRepository.class)).P(new lp.n()).P(new df0.l() { // from class: vs.p
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f91770a.fk(cameraSettingRepository, (CameraComponent) obj);
                }
            }).o0(bf0.a.a()).N0(new df0.g() { // from class: vs.a0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91722a.ik(str, cameraSettingRepository, str2, obj);
                }
            }, new df0.g() { // from class: vs.l0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f91757a.jk(str, (Throwable) obj);
                }
            });
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
            Bj(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jk(String str, Throwable th2) throws Exception {
        th2.printStackTrace();
        Bj(str);
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jl(List<String> list) {
        ListContentDialog listContentDialogCreate = new ListContentDialog.Builder(requireContext()).b(getString(R.string.device_only_accessed_locally_by_kasa)).h(getString(R.string.common_ok)).d(list).create();
        listContentDialogCreate.setCancelable(false);
        listContentDialogCreate.setCanceledOnTouchOutside(false);
        listContentDialogCreate.show();
    }

    private String kj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kk() {
        try {
            this.f45568f.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDisplayMetrics().heightPixels));
        } catch (IllegalStateException e11) {
            com.tplink.hellotp.util.r.g(this.f45566d, Log.getStackTraceString(e11));
        }
    }

    private void kl() {
        this.f45603y.s1().observe(getViewLifecycleOwner(), new k());
        this.f45603y.o1().observe(getViewLifecycleOwner(), new v());
        this.f45603y.n1().observe(getViewLifecycleOwner(), new z());
        this.f45603y.d1().observe(getViewLifecycleOwner(), new a0());
        this.f45603y.a2().observe(getViewLifecycleOwner(), new b0());
        this.f45603y.W1().observe(getViewLifecycleOwner(), new c0());
        this.f45603y.j1().observe(getViewLifecycleOwner(), new d0());
        this.f45603y.r1().observe(getViewLifecycleOwner(), new e0());
        this.f45603y.L1().observe(getViewLifecycleOwner(), new f0());
        this.f45603y.c2().observe(getViewLifecycleOwner(), new a());
        this.f45603y.h1().observe(getViewLifecycleOwner(), new b());
        this.f45603y.t1().observe(getViewLifecycleOwner(), new c());
        this.f45603y.y1().observe(getViewLifecycleOwner(), new d());
        this.f45603y.J1().observe(getViewLifecycleOwner(), new e());
        this.f45603y.R1().observe(getViewLifecycleOwner(), new f());
        this.f45603y.A1().observe(getViewLifecycleOwner(), new g());
        this.f45603y.d2().observe(getViewLifecycleOwner(), new h());
        this.f45603y.u1().observe(getViewLifecycleOwner(), new i());
        this.f45603y.i1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.d1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91736a.rk((p20.a) obj);
            }
        });
        this.f45603y.b2().observe(getViewLifecycleOwner(), new j());
        this.f45603y.P1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91773a.Fj((List) obj);
            }
        });
        this.f45603y.k1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91775a.nl((Boolean) obj);
            }
        });
        this.f45603y.p1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91777a.Aj((String) obj);
            }
        });
        this.f45603y.N1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91779a.sk((Boolean) obj);
            }
        });
        this.f45603y.Z0().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91781a.uk((Boolean) obj);
            }
        });
        this.f45603y.C1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91786a.vk((Boolean) obj);
            }
        });
        this.f45603y.S1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91788a.yk((Boolean) obj);
            }
        });
        this.f45603y.T1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91793a.zk((Boolean) obj);
            }
        });
        this.A.r().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91795a.Ak((Boolean) obj);
            }
        });
        this.f45603y.G1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHomeFragment.Bk((Boolean) obj);
            }
        });
        this.f45603y.z1().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHomeFragment.Ck((Boolean) obj);
            }
        });
        this.H.H().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91743a.Dk((List) obj);
            }
        });
        this.I.v().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91746a.Ek((Boolean) obj);
            }
        });
        this.f45603y.F1().observe(getViewLifecycleOwner(), new l());
    }

    private long lj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return -1L;
        }
        return mainActivity.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lk() {
        ft.a.r();
        LoginSecurityActivity.INSTANCE.a(getActivity(), true);
    }

    private void ll() {
        this.f45607z.o().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91728a.Hk((Boolean) obj);
            }
        });
        this.f45607z.C().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91731a.Ik((String) obj);
            }
        });
        this.f45607z.p().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91735a.Jk((Float) obj);
            }
        });
        this.f45607z.u().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91738a.Kk((Boolean) obj);
            }
        });
        this.f45607z.w().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91740a.Lk((Boolean) obj);
            }
        });
        this.f45607z.y().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91742a.Mk((Boolean) obj);
            }
        });
        this.f45607z.v().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91745a.Nk((Boolean) obj);
            }
        });
        this.f45607z.s().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91748a.Ok((Boolean) obj);
            }
        });
        this.f45607z.q().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91751a.Fk((Boolean) obj);
            }
        });
        this.f45607z.B().observe(getViewLifecycleOwner(), new Observer() { // from class: vs.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f91754a.Gk((Integer) obj);
            }
        });
    }

    private boolean mj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Ah();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mk() {
        qb0.a.d("EDIT", "postDelayed");
        if (Yj()) {
            qb0.a.d("EDIT", StreamFinish.StreamFinishReason.FINISH);
            fa();
        }
    }

    private void ml() {
        Runnable runnable;
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel == null || !homeMainViewModel.B2()) {
            return;
        }
        Handler handler = this.J4;
        if (handler != null && (runnable = this.I4) != null) {
            handler.removeCallbacks(runnable);
        }
        this.f45603y.D3();
    }

    private boolean nj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Bh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean nk(MenuItem menuItem) {
        if (Yj() || menuItem.getItemId() != R.id.action_add_more) {
            return false;
        }
        HomeAddMenuBottomSheet.Yc().show(getActivity().getSupportFragmentManager(), HomeAddMenuBottomSheet.f45743g);
        uo.n.e();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nl(Boolean bool) {
        boolean z11 = bool != null && bool.booleanValue();
        MenuItem menuItem = this.f45593v1;
        if (menuItem != null) {
            menuItem.setIcon(z11 ? R.drawable.kasa_home_menu_add_redpoint_new : 2131233306);
        }
    }

    private String oj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ok(View view) {
        Hj();
    }

    private void ol(boolean z11, String str, String str2) {
        u10.a.g().u(z11);
        u10.a.g().v(str);
        u10.a.g().w(str2);
    }

    private boolean pj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pk() {
        Pc(DiscoveryDeviceListActivity.class);
    }

    private String qj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qk() {
        HomeMainViewModel homeMainViewModel;
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) || isHidden() || (homeMainViewModel = this.f45603y) == null) {
            return;
        }
        homeMainViewModel.u3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ql() {
        BridgeScrollView bridgeScrollView = this.f45597w;
        if (bridgeScrollView == null || this.f45599x == null) {
            return;
        }
        bridgeScrollView.post(new Runnable() { // from class: vs.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f91794a.Pk();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rk(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.G4.g(getActivity(), baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rl() {
        if (getActivity() != null) {
            MainActivity mainActivity = (MainActivity) getActivity();
            boolean z11 = false;
            if (this.f45603y.R1().getValue() == null ? this.A.s(getActivity()) || (!w10.c.Q() && w10.c.e0()) : this.f45603y.R1().getValue().booleanValue() || this.A.s(getActivity()) || (!w10.c.Q() && w10.c.e0())) {
                z11 = true;
            }
            mainActivity.Zh(z11);
        }
    }

    private String sj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sk(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(requireActivity());
        }
    }

    private String uj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uk(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        r10.d.H0().k1(true);
        r10.d.H0().S1(System.currentTimeMillis());
        SecureAccountWithMFADialog secureAccountWithMFADialog = new SecureAccountWithMFADialog();
        secureAccountWithMFADialog.ud(new gt.a() { // from class: vs.q0
            @Override // gt.a
            public final void onClose() {
                this.f91774a.tk();
            }
        });
        secureAccountWithMFADialog.setTargetFragment(this, 278);
        secureAccountWithMFADialog.showSingle(getParentFragmentManager());
    }

    private String vj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vk(Boolean bool) {
        if (bool.booleanValue()) {
            Intent intent = new Intent(getActivity(), (Class<?>) CloudRegionChooseActivity.class);
            intent.putExtra("REGION_CODE", ap.a.b(getActivity()));
            intent.putExtra("args_is_modify_region_code", true);
            startActivityForResult(intent, 1002);
        }
    }

    private void wj(String str, long j11) {
        Intent intentMh = MainActivity.mh(getContext());
        intentMh.putExtra("EXTRA_ACTIVITY_ID", str);
        intentMh.putExtra("EXTRA_ACTIVITY_TIMESTAMP", j11);
        startActivity(intentMh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wk(View view) {
        this.f45603y.p3(false);
        ft.a.r();
        LoginSecurityActivity.INSTANCE.a(getActivity(), true);
    }

    private void xj() {
        com.tplink.iot.Utils.iot.w.t(getActivity(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xk(View view) {
        this.f45603y.p3(false);
        this.f45603y.g3();
        com.tplink.iot.Utils.e.j(getActivity(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yj(Activity activity, ALKasaDevice aLKasaDevice) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        b10.a.e(activity, aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yk(Boolean bool) {
        if (bool.booleanValue() && (getActivity() instanceof MainActivity) && "main_home".equals(((MainActivity) getActivity()).nh())) {
            this.f45603y.p3(true);
            com.tplink.iot.Utils.e.h(getActivity(), new TPLongMaterialDialogV2.c() { // from class: vs.r0
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    this.f91776a.wk(view);
                }
            }, new TPLongMaterialDialogV2.c() { // from class: vs.s0
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    this.f91778a.xk(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zj() {
        com.tplink.libbaseui.base.utils.f0.j();
        this.f45595v3 = null;
        this.f45574m4 = 0L;
        this.f45577o4 = null;
        this.f45575n4 = null;
        this.f45585q4 = null;
        this.f45587r4 = null;
        this.f45589s4 = null;
        this.f45590t4 = null;
        this.f45591u4 = -1L;
        this.f45596v4 = true;
        this.f45598w4 = true;
        this.f45602x4 = true;
        this.f45606y4 = null;
        this.f45608z4 = null;
        this.A4 = null;
        this.C4 = false;
        this.B4 = false;
        this.D4 = null;
        this.E4 = null;
        ap.a.g(getActivity(), getActivity().getIntent().getBooleanExtra("SHOW_DIALOG", true));
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zk(Boolean bool) {
        this.f45565b2.setVisibility(bool.booleanValue() ? 0 : 8);
        ql();
    }

    public void Dj() {
        CheckKS230WiringActivity.ph(getContext());
    }

    public void Ej() {
        CheckKS230V2WiringActivity.rh(getContext());
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Ff() {
        Yi();
        xr.a.a().h(TransientEvent.DEVICE_DETAIL_OR_SIDE_MENU_PAGE_VISIT_EVENT, Boolean.TRUE);
    }

    public void Ij(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) VerificationCodeBottomActivity.class);
        intent.putExtra("VERIFICATION_CODE", str);
        startActivity(intent);
    }

    public void Jj(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        WeeklyReportWebActivity.INSTANCE.a(requireContext(), str);
    }

    public void Kj() {
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel == null) {
            return;
        }
        homeMainViewModel.U0();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Vf(boolean z11, String str) {
        this.f45603y.C(false, str);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wf(String str, boolean z11) {
        this.f45603y.E(str, z11);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Xf(BaseALIoTDevice baseALIoTDevice) {
        this.f45603y.G(baseALIoTDevice);
    }

    public void cl(boolean z11) {
        this.f45580p1.setImportantForAccessibility(z11 ? 4 : 1);
        this.f45600x1.setImportantForAccessibility(z11 ? 4 : 1);
        this.f45573k.setImportantForAccessibility(z11 ? 4 : 1);
        this.f45570i.setImportantForAccessibility(z11 ? 4 : 1);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void fa() {
        this.f45607z.O(false);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void jf(String str) {
        uo.n.x(str);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void nf(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoProtocolPlug()) {
            uo.n.y(deviceIdMD5, z11);
        } else if (baseALIoTDevice.isTapoBulb()) {
            uo.n.k(deviceIdMD5, z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 278) {
            this.f45603y.V0();
        } else if (i11 != 1002) {
            if (i11 == 2048 && i12 == 1027) {
                com.tplink.libbaseui.base.utils.f0.C(requireActivity(), getString(R.string.home_network_unstable));
            }
        } else if (i12 == -1) {
            String stringExtra = intent.getStringExtra("REGION_CODE");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(this.f45572i2)) {
                this.f45603y.V2(this.f45572i2, stringExtra);
            }
        } else if (i12 == 101) {
            getActivity().getIntent().putExtra("SHOW_DIALOG", false);
            this.f45603y.T2();
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (super.onBackPressed()) {
            return true;
        }
        if (!Yj()) {
            return super.onBackPressed();
        }
        fa();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.card_next_event /* 2131362885 */:
                if (!Yj() && this.f45603y.p() != null && this.f45603y.p().getId() != null) {
                    NextEventListActivity.gh(getActivity(), this.f45603y.p().getId());
                    uo.n.v();
                    break;
                }
                break;
            case R.id.cl_home_empty_view /* 2131363040 */:
                xj();
                break;
            case R.id.iv_account_warm_close /* 2131364921 */:
                this.f45603y.q3(true);
                break;
            case R.id.ll_title /* 2131366251 */:
                if (!Yj() && !this.f45603y.t2()) {
                    hl(view);
                    break;
                }
                break;
            case R.id.tv_all_device /* 2131368937 */:
                if (!Yj()) {
                    Yi();
                    Pc(HomeAllDevicesActivity.class);
                    uo.n.j();
                }
                break;
            case R.id.tv_device_share /* 2131369183 */:
                this.f45607z.K();
                break;
            case R.id.tv_move_location /* 2131369562 */:
                this.f45607z.I();
                break;
            case R.id.tv_remove_favorite /* 2131369760 */:
                this.f45607z.H();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.kasa_app_bar_home, viewGroup, false);
        this.f45567e = viewInflate;
        this.f45580p1 = (Toolbar) viewInflate.findViewById(R.id.main_toolbar);
        dl();
        com.tplink.iot.view.quicksetup.base.j.P(getActivity(), (FrameLayout) this.f45567e.findViewById(R.id.fl_title_container));
        this.f45603y = (HomeMainViewModel) ViewModelProviders.of(this).get(HomeMainViewModel.class);
        this.f45607z = (KasaHomeInteractViewModel) new ViewModelProvider(getActivity()).get(KasaHomeInteractViewModel.class);
        KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) new ViewModelProvider(getActivity()).get(KasaDataMigrationViewModel.class);
        this.B = kasaDataMigrationViewModel;
        kasaDataMigrationViewModel.D();
        this.H = (AclAuthViewModel) new ViewModelProvider(this).get(AclAuthViewModel.class);
        this.A = (KasaPromotionViewModel) new ViewModelProvider(getActivity()).get(KasaPromotionViewModel.class);
        this.I = (LinkieOnSettingViewModel) new ViewModelProvider(getActivity()).get(LinkieOnSettingViewModel.class);
        Vj(bundle);
        pl(getContext(), false);
        ol(true, "", "");
        kl();
        ll();
        Uk();
        Pj();
        e70.e.t().d("kasa_pageid_home");
        this.N4 = (CameraOnboardingStatusInteractor) x7.i.u().h().get(CameraOnboardingStatusInteractor.class);
        this.N4.c(io.b.d(io.b.c()));
        com.tplink.iot.view.smart.actionsetup.conditionterminal.f.m(getContext());
        return this.f45567e;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel != null) {
            homeMainViewModel.B3();
        }
        io.reactivex.disposables.b bVar = this.f45583p4;
        if (bVar != null) {
            bVar.dispose();
        }
        Dialog dialog = this.F4;
        if (dialog != null) {
            dialog.dismiss();
            this.F4 = null;
        }
        ys.b.b().a();
        ys.c.c().e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (z11) {
            HomeMainViewModel homeMainViewModel = this.f45603y;
            if (homeMainViewModel != null) {
                homeMainViewModel.X2();
            }
            Oi();
            return;
        }
        HomeMainViewModel homeMainViewModel2 = this.f45603y;
        if (homeMainViewModel2 != null) {
            homeMainViewModel2.Y2();
        }
        ml();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        HomeMainViewModel homeMainViewModel = this.f45603y;
        if (homeMainViewModel != null) {
            homeMainViewModel.X2();
        }
        Oi();
        this.f64105a.removeCallbacks(this.P4);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!isHidden()) {
            HomeMainViewModel homeMainViewModel = this.f45603y;
            if (homeMainViewModel != null) {
                homeMainViewModel.Y2();
            }
            ml();
        }
        this.L.setHasViewScroll(Boolean.TRUE.equals(this.f45607z.q().getValue()));
        this.A.q();
        xr.a.a().e(getActivity());
        this.f64105a.postDelayed(this.P4, WorkRequest.MIN_BACKOFF_MILLIS);
        AccountTokenInstance.getInstance().refreshToken(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.iot.view.quicksetup.base.j.g(getActivity(), this.f45567e.findViewById(R.id.view_status_bar_cover));
    }

    public void pl(Context context, boolean z11) {
        if (context instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) context;
            this.f45577o4 = hj(mainActivity);
            String strAj = aj(mainActivity);
            if (strAj != null && this.f45603y != null) {
                io.reactivex.disposables.b bVar = this.f45583p4;
                if (bVar != null) {
                    bVar.dispose();
                }
                Oi();
                com.tplink.libbaseui.base.utils.f0.w(getActivity());
                this.f45574m4 = bj(mainActivity);
                this.f45595v3 = strAj;
                this.f45575n4 = cj(mainActivity);
                this.f45585q4 = gj(mainActivity);
            }
            this.K4 = mainActivity.ph();
            this.L4 = mainActivity.rh();
            this.M4 = mainActivity.xh();
            String strKj = kj(mainActivity);
            if (strKj != null) {
                this.f45589s4 = oj(mainActivity);
                this.f45590t4 = qj(mainActivity);
                this.f45587r4 = strKj;
                this.f45591u4 = lj(mainActivity);
                this.f45596v4 = nj(mainActivity);
                this.f45598w4 = mj(mainActivity);
                this.f45602x4 = pj(mainActivity);
            }
            String strSj = sj(mainActivity);
            if (strSj != null) {
                this.f45606y4 = strSj;
            }
            String strVj = vj(mainActivity);
            if (strVj != null) {
                this.f45608z4 = strVj;
                this.B4 = Zj(mainActivity);
                this.C4 = ak(mainActivity);
            }
            String strUj = uj(mainActivity);
            if (strUj != null) {
                this.A4 = strUj;
                this.B4 = Zj(mainActivity);
                this.C4 = ak(mainActivity);
            }
            String strRj = rj(mainActivity);
            if (strRj != null) {
                this.D4 = strRj;
            }
            String strTj = tj(mainActivity);
            if (strTj != null) {
                this.E4 = strTj;
            }
            if (z11) {
                Gj();
            }
        }
    }

    public String rj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Fh();
    }

    public String tj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Hh();
    }

    @Override // g10.a
    public void u3() {
        qb0.a.d("EDIT", "onTabUnselected");
        this.f64105a.postDelayed(new Runnable() { // from class: vs.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f91796a.mk();
            }
        }, 150L);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public FamilyInfo ud() {
        return this.f45603y.p();
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
        }
    }

    class d0 implements Observer<List<nt.g>> {
        d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
        }
    }

    class j implements Observer<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
        }
    }

    class o implements PullToRefreshContainer.f {
        o() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            KasaHomeFragment.this.f45603y.f3();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Bk(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Ck(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qi(boolean z11) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void If(List<nt.g> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Pf(List<nt.g> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Sf(List<String> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void pd(List<nt.g> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void td(List<String> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Bf() {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Lf(String str, boolean z11) {
    }
}
