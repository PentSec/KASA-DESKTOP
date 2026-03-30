package com.tplink.iot.view.home;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.o0;
import com.tplink.iot.Utils.s0;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.aclauth.model.AclAuthEntry;
import com.tplink.iot.aclauth.view.AclAuthActivity;
import com.tplink.iot.aclauth.viewmodel.AclAuthViewModel;
import com.tplink.iot.adapter.home.HomeFamilySelectBean;
import com.tplink.iot.adapter.home.HomeMainAdapter;
import com.tplink.iot.adapter.home.HomeShortcutAdapter;
import com.tplink.iot.adapter.home.HomeShortcutItemDecoration;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devicefeature.tss.view.TSSController;
import com.tplink.iot.devicefeature.tss.view.TSSHomeProvisioneeDevicesFragment;
import com.tplink.iot.devices.sensor.view.SensorDetailActivity;
import com.tplink.iot.devices.ths.view.THSDetailActivity;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.home.SecureAccountWithMFADialog;
import com.tplink.iot.mfa.home.VerificationCodeBottomActivity;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity;
import com.tplink.iot.robot.detail.view.RobotDetailActivity;
import com.tplink.iot.view.about.CommonWebActivity;
import com.tplink.iot.view.cloudvideo.CloudVideoListActivity;
import com.tplink.iot.view.familymanager.FamilyDetailActivity;
import com.tplink.iot.view.familymanager.FamilyListActivity;
import com.tplink.iot.view.feedback.FeedBackWebActivity;
import com.tplink.iot.view.group.create.CreateGroupActivity;
import com.tplink.iot.view.home.HomeFragment;
import com.tplink.iot.view.home.alldevice.HomeAllDevicesActivity;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.view.home.funcguidance.NewFunctionGuidanceDialogFragment;
import com.tplink.iot.view.home.message.NotificationCategoryListActivity;
import com.tplink.iot.view.home.nextevent.NextEventListActivity;
import com.tplink.iot.view.ifttt.IftttHintActivity;
import com.tplink.iot.view.ipcamera.play.PlaybackAndMemoriesActivity;
import com.tplink.iot.view.ipcamera.play.VideoPlayActivity;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity;
import com.tplink.iot.view.ipcamera.setting.CameraSettingsActivity;
import com.tplink.iot.view.ipcamera.setting.StoreManageActivity;
import com.tplink.iot.view.ipcamera.setting.battery.BatterySettingActivity;
import com.tplink.iot.view.ipcamera.setting.hubandcamerastoremanage.ChildCamAndHubStoreManageActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.kasaDataMigration.KasaDataMigrationWebActivity;
import com.tplink.iot.view.login.CloudRegionChooseActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.common.SelectCategoryV2Activity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppSelectActivity;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.home.HomeMainViewModel;
import com.tplink.iot.viewmodel.home.i0;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.iot.weeklyreport.view.WeeklyReportWebActivity;
import com.tplink.iot.widget.ListContentDialog;
import com.tplink.iot.widget.colorbulb.NextEventBulbTintView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.iot.widget.viewgroup.AdvancedNestedScrollView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.DetectEventState;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.enumerate.EnumHomeState;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.events.SimpleEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HomeFragment extends HomeBaseFragment implements lp.a, View.OnClickListener, TSSController.b {
    private View A;
    private String A4;
    private AdvancedNestedScrollView B;
    private String B4;
    private long C4;
    private boolean D4;
    private boolean E4;
    private boolean F4;
    private String G4;
    private HomeMainViewModel H;
    private String H4;
    private KasaDataMigrationViewModel I;
    private String I4;
    private AclAuthViewModel L;
    private Dialog L4;
    private boolean M;
    private MenuItem M1;
    private AlertDialog M4;
    private AlertDialog N4;
    private AlertDialog O4;
    private PullToRefreshContainer P;
    private LoseControlDialogController P4;
    private View Q;
    private ListContentDialog Q4;
    private Runnable R4;
    private Handler S4;
    private String T4;
    private String U4;
    private MenuItem V1;
    private i0 V2;
    private String V4;
    private View W;

    @Nullable
    private TSSController W4;
    private TextView X;

    @Nullable
    private TSSHomeProvisioneeDevicesFragment X4;
    private TextView Z;
    private QuickDiscoveryViewModel Z4;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private TextView f50611b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View f50612b2;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    List<nt.g> f50614c5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f50616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f50617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HomeMainAdapter f50618g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HomeShortcutAdapter f50619i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f50620i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private TextView f50621i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f50622k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private String f50623m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private String f50624n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CardView f50625o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private o1.a f50626o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CardView f50627p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f50628p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f50629p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private ImageView f50630p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private View f50631p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NextEventBulbTintView f50633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f50635r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f50637s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private String f50638s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private long f50639t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private String f50640u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f50641v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private View f50642v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private int f50643v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private String f50644v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private long f50645v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f50646w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private String f50647w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f50648x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private View f50649x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f50650x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private String f50651x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f50652y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private MenuItem f50653y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ItemTouchHelperCallback f50654y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private io.reactivex.disposables.b f50655y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f50656z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private String f50657z4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f50615d = HomeFragment.class.getSimpleName();
    private int Y = -1;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private long f50632p4 = 0;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private AlertDialog f50634q4 = null;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private AlertDialog f50636r4 = null;
    private boolean J4 = false;
    private boolean K4 = false;
    private hv.e Y4 = new hv.e();

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private boolean f50610a5 = false;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private boolean f50613b5 = false;

    class a implements Observer<ThingNextEvent> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingNextEvent thingNextEvent) {
            BaseALIoTDevice baseALIoTDeviceW0;
            String deviceRegion = (thingNextEvent == null || TextUtils.isEmpty(thingNextEvent.getThingName()) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingNextEvent.getThingName()))) == null) ? null : baseALIoTDeviceW0.getDeviceRegion();
            if (!com.tplink.iot.Utils.q.k(thingNextEvent, deviceRegion)) {
                HomeFragment.this.f50625o.setVisibility(8);
                HomeFragment.this.sm();
                return;
            }
            if (com.tplink.iot.Utils.q.i(thingNextEvent.getNextEvent())) {
                HomeFragment.this.f50633q.setVisibility(8);
                HomeFragment.this.f50635r.setVisibility(0);
            } else {
                HomeFragment.this.f50635r.setVisibility(8);
                HomeFragment.this.f50633q.setVisibility(0);
                HomeFragment.this.f50633q.setTintColor(com.tplink.iot.Utils.q.d(thingNextEvent.getNextEvent()));
            }
            HomeFragment.this.f50637s.setText(String.format("%s %s", thingNextEvent.getNickname(), com.tplink.iot.Utils.q.e(HomeFragment.this.getContext(), thingNextEvent.getNextEvent(), deviceRegion)));
            HomeFragment.this.Rl();
        }
    }

    class a0 implements Observer<Boolean> {
        a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeFragment.this.Ul();
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeFragment.this.P.A();
        }
    }

    class b0 implements Observer<Boolean> {
        b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null) {
                com.tplink.libbaseui.base.utils.f0.w(HomeFragment.this.getActivity());
            } else {
                HomeFragment.this.Zj();
            }
        }
    }

    class d0 implements Observer<TCAccountBean> {
        d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            if (tCAccountBean == null) {
                return;
            }
            HomeFragment.this.f50644v3 = tCAccountBean.getCloudUserName();
            HomeFragment.this.f50623m4 = tCAccountBean.getEmail();
            HomeFragment.this.f50624n4 = tCAccountBean.getNickName();
            if (!TextUtils.isEmpty(tCAccountBean.getCountryCode())) {
                if (TextUtils.isEmpty(HomeFragment.this.f50644v3) || TextUtils.isEmpty(HomeFragment.this.f50623m4)) {
                    return;
                }
                HomeFragment.this.km(tCAccountBean);
                return;
            }
            String strE = r10.d.H0().E(HomeFragment.this.f50644v3);
            if (strE != null) {
                HomeFragment.this.H.E3(HomeFragment.this.f50644v3, HomeFragment.this.f50624n4, strE);
                return;
            }
            Intent intent = new Intent(HomeFragment.this.getActivity(), (Class<?>) CloudRegionChooseActivity.class);
            intent.putExtra("REGION_CODE", ap.a.b(HomeFragment.this.getActivity()));
            intent.putExtra("args_is_from_dashboard", true);
            HomeFragment.this.startActivityForResult(intent, 1001);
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
                com.tplink.libbaseui.base.utils.f0.A(HomeFragment.this.getActivity(), R.string.smart_action_condition_fail_toast);
                HomeFragment.this.H.i3();
                return;
            }
            if (runShortCutResultBean.isSuccess()) {
                List<String> failedDeviceNames = runShortCutResultBean.getFailedDeviceNames();
                if (failedDeviceNames != null && !failedDeviceNames.isEmpty()) {
                    String string = HomeFragment.this.getString(R.string.smart_action_execute_fail_summary);
                    if (runShortCutResultBean.getSmartName() != null) {
                        string = HomeFragment.this.getString(R.string.smart_action_execute_shortcut, runShortCutResultBean.getSmartName()) + "\n" + string;
                    }
                    com.tplink.iot.view.smart.utils.h.C(HomeFragment.this.getContext(), failedDeviceNames, HomeFragment.this.getString(R.string.smart_action_execute_fail_title), string);
                }
            } else {
                com.tplink.libbaseui.base.utils.f0.A(HomeFragment.this.getActivity(), R.string.operation_failed_try_again);
            }
            HomeFragment.this.f50619i.u(runShortCutResultBean);
        }
    }

    class e0 implements Observer<List<nt.g>> {
        e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
            HomeFragment.this.f50618g.w(list);
            HomeFragment.this.nj(list);
        }
    }

    class f implements Observer<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            HomeFragment.this.um(bool != null && bool.booleanValue());
        }
    }

    class f0 implements Observer<List<nt.g>> {
        f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<nt.g> list) {
            if (HomeFragment.this.uk()) {
                return;
            }
            HomeFragment.this.Ll();
            HomeFragment.this.f50618g.v(list);
            HomeFragment.this.nj(list);
            HomeFragment.this.Ol(list);
            HomeFragment homeFragment = HomeFragment.this;
            homeFragment.f50614c5 = list;
            Boolean value = homeFragment.H.e1().getValue();
            if (value != null && value.booleanValue()) {
                HomeFragment.this.Pl(list);
            }
            HomeFragment.this.Cl();
        }
    }

    class g0 implements Observer<List<SmartInfo>> {
        g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SmartInfo> list) {
            if (list == null || list.isEmpty()) {
                HomeFragment.this.f50619i.t(new ArrayList());
                HomeFragment.this.f50622k.setVisibility(8);
                HomeFragment.this.sm();
            } else {
                HomeShortcutAdapter homeShortcutAdapter = HomeFragment.this.f50619i;
                HomeFragment homeFragment = HomeFragment.this;
                homeShortcutAdapter.t(homeFragment.tj(list, homeFragment.f50619i.o()));
                HomeFragment.this.Tl();
            }
        }
    }

    class h implements Observer<Integer> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num != null) {
                if (num.intValue() == 1 || num.intValue() == 2) {
                    HomeFragment.this.hm(num.intValue());
                }
            }
        }
    }

    class i implements Observer<Integer> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num == null || com.tplink.libbaseui.base.utils.l.c() || !w10.c.D()) {
                return;
            }
            HomeFragment.this.Zl();
        }
    }

    class j implements Observer<p20.a<Boolean>> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (boolA.booleanValue()) {
                TSnackbar.B(HomeFragment.this, R.string.home_fragment_group_turn_on, -1).O();
            } else {
                TSnackbar.B(HomeFragment.this, R.string.home_fragment_group_turn_off, -1).O();
            }
        }
    }

    class k implements Observer<EnumHomeState> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable EnumHomeState enumHomeState) {
            qb0.a.d("`currentHomeState`", "HomeFragment=" + enumHomeState);
            HomeFragment.this.xj(enumHomeState);
            HomeFragment.this.rm();
        }
    }

    class l implements AppBarLayout.OnOffsetChangedListener {
        l() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int i11) {
            if (HomeFragment.this.Y == i11) {
                return;
            }
            HomeFragment.this.Y = i11;
            float fAbs = (float) ((((double) Math.abs(i11)) * 1.0d) / ((double) appBarLayout.getTotalScrollRange()));
            if (HomeFragment.this.P != null) {
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) HomeFragment.this.P.getLayoutParams();
                layoutParams.setMargins(0, -((int) ((1.0f - fAbs) * HomeFragment.this.f50643v2)), 0, 0);
                HomeFragment.this.P.setLayoutParams(layoutParams);
            }
            if (HomeFragment.this.f50612b2 != null) {
                HomeFragment.this.f50621i2.setTextSize(2, 24.0f - (4.0f * fAbs));
                CollapsingToolbarLayout.LayoutParams layoutParams2 = (CollapsingToolbarLayout.LayoutParams) HomeFragment.this.f50612b2.getLayoutParams();
                layoutParams2.setMargins(((FrameLayout.LayoutParams) layoutParams2).leftMargin, ((FrameLayout.LayoutParams) layoutParams2).topMargin, ((FrameLayout.LayoutParams) layoutParams2).rightMargin, (int) ((1.0f - fAbs) * HomeFragment.this.f50650x2));
                HomeFragment.this.f50612b2.setLayoutParams(layoutParams2);
            }
        }
    }

    class n implements HomeShortcutAdapter.c {
        n() {
        }

        @Override // com.tplink.iot.adapter.home.HomeShortcutAdapter.c
        public void a(View view, int i11, String str) {
            if (HomeFragment.this.uk()) {
                return;
            }
            HomeFragment.this.H.m3(str);
            uo.n.H();
        }
    }

    class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomeFragment.this.fa();
        }
    }

    class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomeFragment.this.El();
        }
    }

    class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f50681a;

        q(int i11) {
            this.f50681a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeFragment.this.X.setText(HomeFragment.this.getResources().getString(R.string.home_toolbar_selected_with_number, Integer.valueOf(this.f50681a)));
            HomeFragment.this.rj();
        }
    }

    class r implements i0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50683a;

        r(List list) {
            this.f50683a = list;
        }

        @Override // com.tplink.iot.viewmodel.home.i0.c
        public void a(View view, int i11) {
            if (i11 < 0 || i11 >= this.f50683a.size()) {
                return;
            }
            HomeFragment.this.mj((HomeFamilySelectBean) this.f50683a.get(i11));
        }

        @Override // com.tplink.iot.viewmodel.home.i0.c
        public void b(View view) {
            if (this.f50683a.size() == 1) {
                Intent intent = new Intent(HomeFragment.this.getActivity(), (Class<?>) FamilyDetailActivity.class);
                intent.putExtra("args_key_need_add_home", true);
                HomeFragment.this.startActivity(intent);
            } else {
                HomeFragment.this.Pc(FamilyListActivity.class);
            }
            uo.n.t();
        }
    }

    class s implements PopupWindow.OnDismissListener {
        s() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ObjectAnimator.ofFloat(HomeFragment.this.f50630p2, View.ROTATION.getName(), -180.0f, 0.0f).start();
        }
    }

    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HomeFragment.this.f50618g.notifyDataSetChanged();
        }
    }

    class u implements df0.g<o1.a> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(o1.a aVar) throws Exception {
            if (aVar == null) {
                return;
            }
            if (HomeFragment.this.f50626o4 == null || (HomeFragment.this.f50626o4.i() == 0 && aVar.i() == 0)) {
                HomeFragment.this.f50626o4 = aVar;
                return;
            }
            HomeFragment.this.f50626o4 = aVar;
            if (HomeFragment.this.H == null) {
                return;
            }
            if (HomeFragment.this.H.w2()) {
                HomeFragment.this.H.d3();
                LiveMediaAPI.onNetworkChanged();
                LiveMediaAPI.destroyAllDoubleTalkClient();
            } else if (HomeFragment.this.H.s2()) {
                if (aVar.i() == 0) {
                    HomeFragment.this.H.j3();
                }
            } else if (com.tplink.libbaseui.base.core.l.e()) {
                HomeFragment.this.H.c3();
            }
        }
    }

    class v implements Observer<FamilyInfo> {
        v() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            HomeFragment.this.Ul();
        }
    }

    class w implements TPMaterialDialogV2.c {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f50690a;

            a(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f50690a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeFragment.this.H.O3(HomeFragment.this.f50623m4, true);
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f50690a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f50692a;

            b(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f50692a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TPMaterialDialogV2 tPMaterialDialogV2 = this.f50692a;
                if (tPMaterialDialogV2 != null) {
                    tPMaterialDialogV2.dismiss();
                }
            }
        }

        w() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            ((TextView) view.findViewById(R.id.tv_subscribe_info)).setText(R.string.cloud_account_register_receive_email_tips_new);
            ((TextView) view.getRootView().findViewById(R.id.tv_accept_email)).setOnClickListener(new a(tPMaterialDialogV2));
            ((TextView) view.findViewById(R.id.tv_not_accept_email)).setOnClickListener(new b(tPMaterialDialogV2));
        }
    }

    class x implements df0.g<CloudVideoV2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f50694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f50695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50696c;

        x(boolean z11, BaseALIoTDevice baseALIoTDevice, String str) {
            this.f50694a = z11;
            this.f50695b = baseALIoTDevice;
            this.f50696c = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudVideoV2 cloudVideoV2) throws Exception {
            if (cloudVideoV2 == null) {
                qb0.a.d("testNotificaiton", "offline getCloudVideo-none");
                HomeFragment.this.dm(this.f50694a, this.f50695b);
            } else {
                com.tplink.libbaseui.base.utils.f0.j();
                qb0.a.d("testNotificaiton", "offline getCloudVideo--去云存储 1111111111");
                HomeFragment.this.bk(cloudVideoV2, this.f50696c);
            }
        }
    }

    class y implements df0.g<CloudVideoV2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f50698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f50699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f50700c;

        y(BaseALIoTDevice baseALIoTDevice, String str, String str2) {
            this.f50698a = baseALIoTDevice;
            this.f50699b = str;
            this.f50700c = str2;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudVideoV2 cloudVideoV2) throws Exception {
            if (cloudVideoV2 == null) {
                qb0.a.d("testNotificaiton", "getCloudVideo--云存储 SD卡1111");
                HomeFragment.this.Mj(this.f50698a, this.f50699b);
            } else {
                com.tplink.libbaseui.base.utils.f0.j();
                qb0.a.d("testNotificaiton", "getCloudVideo--去云存储 1111111111");
                HomeFragment.this.bk(cloudVideoV2, this.f50700c);
            }
        }
    }

    static /* synthetic */ class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f50702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f50703b;

        static {
            int[] iArr = new int[EnumMsgSubscribeType.values().length];
            f50703b = iArr;
            try {
                iArr[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CAN_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50703b[EnumMsgSubscribeType.TAPO_DAILY_SUMMARY_CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_POWER_SAVING_MODE_ENABLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_BATTERY_FULLY_CHARGED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_LOW_BATTERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f50703b[EnumMsgSubscribeType.CAMERA_BATTERY_EMPTY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[EnumHomeState.values().length];
            f50702a = iArr2;
            try {
                iArr2[EnumHomeState.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f50702a[EnumHomeState.LOCAL_OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private void Aj() {
        Ul();
        Ll();
        this.f50648x.setVisibility(0);
        this.f50646w.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ak(ALKasaDevice aLKasaDevice, Boolean bool) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        if (bool == null || !bool.booleanValue() || (System.currentTimeMillis() / 1000) - this.f50645v4 <= 60) {
            Xj(getActivity(), aLKasaDevice);
        } else {
            b10.a.g(getActivity(), aLKasaDevice.getDeviceId(), String.valueOf(this.f50645v4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Al(nt.f fVar, View view) {
        TrialDialogActivity.gh(getActivity(), com.tplink.libbaseui.base.utils.v.C(fVar.e(), fVar.c()));
        cm();
    }

    private void Bj() {
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.Y0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bk(ALKasaDevice aLKasaDevice, Throwable th2) throws Exception {
        qb0.a.d("handleKasaCamera", "exception error_" + th2.getMessage());
        com.tplink.libbaseui.base.utils.f0.j();
        Xj(getActivity(), aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bl() {
        this.B.a(this.A.getHeight());
    }

    @SuppressLint({"CheckResult"})
    private void Cj(final BaseALIoTDevice baseALIoTDevice, final String str) {
        String deviceId = baseALIoTDevice.getDeviceId();
        String str2 = this.f50647w4;
        if (str2 == null) {
            str2 = "";
        }
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(str);
        qb0.a.d("testNotificaiton", "handleByMsgType--uuid=" + str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (enumNotificationMsgTypeFromString == EnumNotificationMsgType.CHARGING_PRIVACY_MODE_ENABLE) {
            com.tplink.libbaseui.base.utils.f0.j();
            dk(ac0.a.h(deviceId));
            return;
        }
        if ((enumNotificationMsgTypeFromString == EnumNotificationMsgType.MOTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.AREA_INTRUSION_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.LINE_CROSSING_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.CAMERA_TAMPERING || enumNotificationMsgTypeFromString == EnumNotificationMsgType.CRYING || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PERSON_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PERSON_ENHANCED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.GLASS_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.BARK_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.MEOW_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.SMOKE_ALARM_DETECTION || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PET_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.VEHICLE_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED || enumNotificationMsgTypeFromString == EnumNotificationMsgType.RING_EVENT || enumNotificationMsgTypeFromString == EnumNotificationMsgType.MISS_RING_EVENT || enumNotificationMsgTypeFromString == EnumNotificationMsgType.ANTI_THEFT) && Math.abs((jCurrentTimeMillis / 1000) - this.f50645v4) < 15) {
            com.tplink.libbaseui.base.utils.f0.j();
            dk(ac0.a.h(deviceId));
            qb0.a.d("testNotificaiton", "getCloudVideo---去直播1111111111");
        } else if (TextUtils.isEmpty(str2) || !s0.a(str2)) {
            qb0.a.d("testNotificaiton", "getCloudVideo---获取SD卡状态 1111111111");
            Mj(baseALIoTDevice, str);
        } else {
            qb0.a.d("testNotificaiton", "getCloudVideo---获取云存储 1111111111");
            this.H.f1(deviceId, str2).o0(bf0.a.a()).N0(new y(baseALIoTDevice, str, deviceId), new df0.g() { // from class: hv.f
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77556a.xk(baseALIoTDevice, str, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ck(boolean z11, BaseALIoTDevice baseALIoTDevice, Throwable th2) throws Exception {
        qb0.a.f(this.f50615d, "offlie notification cloudVideo error=" + th2.getMessage());
        dm(z11, baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cl() {
        uo.n.d(!this.f50618g.p(), this.f50638s4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f50639t4 > 86400000) {
            uo.n.J(this.f50618g.n());
            this.f50639t4 = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Dk(CameraSettingRepository cameraSettingRepository, CameraComponent cameraComponent) throws Exception {
        if (!cameraComponent.isSupportCheckDetectEventState()) {
            return ze0.q.h0(Boolean.TRUE);
        }
        qb0.a.d("testNotificaiton", "getSdCardStatus--playbackV2 2222222222");
        return cameraSettingRepository.s0(this.f50645v4).i0(new lp.h());
    }

    private void Dl() {
        this.M = false;
        o0.b(this.W);
        this.X.setText(R.string.home_toolbar_selected);
    }

    private String Ej(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ek(CameraSettingRepository cameraSettingRepository, String str, String str2, Boolean bool) throws Exception {
        SdCardInfoCache sdCardInfoCache = cameraSettingRepository.u0().getSdCardInfoCache();
        SdCardStatus status = sdCardInfoCache != null ? sdCardInfoCache.getStatus() : null;
        EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(str);
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION) {
            qb0.a.d("testNotificaiton", "getSdCardStatus--直播3333333");
            dk(str2);
        } else if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                if (SdCardStatus.NORMAL.equals(status) || SdCardStatus.UNFORMATTED.equals(status) || SdCardStatus.INSUFFICIENT.equals(status) || SdCardStatus.FULL.equals(status)) {
                    Intent intent = com.tplink.iot.Utils.iot.m.M(str2) ? new Intent(activity, (Class<?>) ChildCamAndHubStoreManageActivity.class) : new Intent(activity, (Class<?>) StoreManageActivity.class);
                    intent.putExtra("device_id_md5", str2);
                    activity.startActivity(intent);
                    qb0.a.d("testNotificaiton", "getSdCardStatus--SD卡管理");
                } else {
                    qb0.a.d("testNotificaiton", "getSdCardStatus--设置页");
                    CameraSettingsActivity.Di(activity, str2, true);
                }
            }
        } else if ((SdCardStatus.NORMAL.equals(status) || SdCardStatus.FULL.equals(status)) && this.f50645v4 > 0 && (System.currentTimeMillis() / 1000) - this.f50645v4 > 60) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                PlaybackAndMemoriesActivity.Jh(activity2, str2, this.f50645v4);
            }
        } else {
            dk(str2);
        }
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void El() {
        this.M = true;
        this.H.k3(this.f50618g.n());
        fa();
        this.H.K3(this.f50618g.n());
    }

    private long Fj(MainActivity mainActivity) {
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
    public /* synthetic */ void Fk(Throwable th2) throws Exception {
        qb0.a.d("testNotificaiton", "error--11111111111111");
        th2.printStackTrace();
        lm();
        com.tplink.libbaseui.base.utils.f0.j();
    }

    private void Fl() {
        if (EnumMsgSubscribeType.fromString(this.f50651x4) == EnumMsgSubscribeType.RING_EVENT) {
            gk();
        }
    }

    private String Gj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gk(final String str, final CameraSettingRepository cameraSettingRepository, final String str2, Object obj) throws Exception {
        if (!(obj instanceof DetectEventState)) {
            this.f50655y4 = this.H.K1(str).o0(bf0.a.a()).N0(new df0.g() { // from class: hv.h0
                @Override // df0.g
                public final void accept(Object obj2) throws Exception {
                    this.f77567a.Ek(cameraSettingRepository, str2, str, (Boolean) obj2);
                }
            }, new df0.g() { // from class: hv.i0
                @Override // df0.g
                public final void accept(Object obj2) throws Exception {
                    this.f77573a.Fk((Throwable) obj2);
                }
            });
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        DetectEventState detectEventState = (DetectEventState) obj;
        if (detectEventState.isEventFinish() && detectEventState.isVideoReady()) {
            qb0.a.d("testNotificaiton", "getSdCardStatus--playbackV2 回放");
            PlaybackAndMemoriesActivity.Jh(getActivity(), str, this.f50645v4);
        } else {
            qb0.a.d("testNotificaiton", "getSdCardStatus--playbackV2 直播");
            dk(str);
        }
    }

    @SuppressLint({"CheckResult"})
    private void Hj(final BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
        String str = this.f50647w4;
        if (str == null) {
            str = "";
        }
        final ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
        if (TextUtils.isEmpty(str) || !s0.a(str)) {
            Ij(aLKasaDevice);
        } else {
            k80.a.f80702k.f(str).o0(bf0.a.a()).N0(new df0.g() { // from class: hv.x
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77615a.yk(baseALIoTDevice, aLKasaDevice, (RetrieveActivityResponse) obj);
                }
            }, new df0.g() { // from class: hv.y
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77619a.zk(aLKasaDevice, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hk(String str, Throwable th2) throws Exception {
        qb0.a.d("testNotificaiton", "error--222222222222");
        th2.printStackTrace();
        dk(str);
        com.tplink.libbaseui.base.utils.f0.j();
    }

    private void Hl() {
        this.H.W0();
    }

    @SuppressLint({"CheckResult"})
    private void Ij(final ALKasaDevice aLKasaDevice) {
        k80.a.f80702k.A(aLKasaDevice.getLocalIoTDevice(), io.b.d(io.b.c())).o0(bf0.a.a()).N0(new df0.g() { // from class: hv.t0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77600a.Ak(aLKasaDevice, (Boolean) obj);
            }
        }, new df0.g() { // from class: hv.u0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77604a.Bk(aLKasaDevice, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ik(Boolean bool) {
        if (bool.booleanValue()) {
            Pl(this.f50614c5);
        }
    }

    private void Il(boolean z11) {
        Jl(this.Z, z11);
        Jl(this.f50628p0, z11);
        Jl(this.f50611b1, z11);
        Jl(this.f50620i1, z11);
    }

    private String Jj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jk() {
        this.f50618g.r();
    }

    private void Jl(TextView textView, boolean z11) {
        if (z11) {
            textView.setAlpha(1.0f);
            textView.setClickable(true);
        } else {
            textView.setAlpha(0.6f);
            textView.setClickable(false);
        }
    }

    private void Kj(final BaseALIoTDevice baseALIoTDevice, final boolean z11) {
        String str = this.f50647w4;
        if (str == null) {
            str = "";
        }
        String deviceId = baseALIoTDevice.getDeviceId();
        if (!TextUtils.isEmpty(str) && s0.a(str)) {
            this.H.f1(deviceId, str).o0(bf0.a.a()).N0(new x(z11, baseALIoTDevice, deviceId), new df0.g() { // from class: hv.z
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77623a.Ck(z11, baseALIoTDevice, (Throwable) obj);
                }
            });
        } else {
            dm(z11, baseALIoTDevice);
            lm();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Kk() {
        LoginSecurityActivity.INSTANCE.a(getActivity(), true);
    }

    private nt.j Lj(String str, List<nt.j> list) {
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
    public /* synthetic */ void Lk(boolean z11, List list) {
        if (z11) {
            com.tplink.iot.view.quicksetup.discovery.a.a(getActivity(), (TPDiscoverDevice) list.get(0), this.Z4);
        } else {
            Pc(DiscoveryDeviceListActivity.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ll() {
        Kl();
        Nl();
        Sl();
        Ml();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void Mj(BaseALIoTDevice baseALIoTDevice, final String str) {
        if (qj(baseALIoTDevice)) {
            return;
        }
        final String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        EnumNotificationMsgType enumNotificationMsgTypeFromString = EnumNotificationMsgType.fromString(str);
        if ((enumNotificationMsgTypeFromString != EnumNotificationMsgType.MOTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.AREA_INTRUSION_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.LINE_CROSSING_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.CAMERA_TAMPERING && enumNotificationMsgTypeFromString != EnumNotificationMsgType.CRYING && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PERSON_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PERSON_ENHANCED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.MEOW_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.BARK_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.GLASS_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.SMOKE_ALARM_DETECTION && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PET_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.VEHICLE_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.PICK_UP_PACKAGE_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.DELIVER_PACKAGE_DETECTED && enumNotificationMsgTypeFromString != EnumNotificationMsgType.RING_EVENT && enumNotificationMsgTypeFromString != EnumNotificationMsgType.MISS_RING_EVENT && enumNotificationMsgTypeFromString != EnumNotificationMsgType.ANTI_THEFT) || (System.currentTimeMillis() / 1000) - this.f50645v4 >= 60) {
            ze0.q.h0((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class)).P(new lp.n()).P(new df0.l() { // from class: hv.u
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f77602a.Dk(cameraSettingRepository, (CameraComponent) obj);
                }
            }).o0(bf0.a.a()).N0(new df0.g() { // from class: hv.v
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77606a.Gk(deviceIdMD5, cameraSettingRepository, str, obj);
                }
            }, new df0.g() { // from class: hv.w
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f77612a.Hk(deviceIdMD5, (Throwable) obj);
                }
            });
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        qb0.a.d("testNotificaiton", "getSdCardStatus--直播 2222222222");
        dk(deviceIdMD5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mk(Activity activity) {
        if (this.L4 == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        this.L4.dismiss();
        cm();
    }

    private void Ml() {
        if (this.H.l2()) {
            this.f50627p.setVisibility(0);
        } else {
            this.f50627p.setVisibility(8);
        }
    }

    private String Nj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Nk(Activity activity, View view) {
        String strC = kt.d.c(activity, null, null);
        Intent intent = new Intent(activity, (Class<?>) FeedBackWebActivity.class);
        intent.putExtra("feed_back_faq_params", strC);
        startActivity(intent);
        if (this.O4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.O4.dismiss();
        }
        this.O4 = null;
    }

    private void Nl() {
        if (!this.H.v2() || this.H.l2()) {
            this.f50652y.setVisibility(8);
        } else {
            this.f50652y.setVisibility(0);
        }
    }

    private long Oj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return -1L;
        }
        return mainActivity.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ok(Activity activity, View view) {
        if (this.O4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.O4.dismiss();
        }
        this.O4 = null;
        cm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ol(List<? extends nt.g> list) {
        if (com.tplink.iot.Utils.o.b(list) || list.size() < 3 || !r10.d.H0().g0()) {
            return;
        }
        qb0.a.f("dialog", "show  HomeLongPressTips");
        this.H.s3();
    }

    private boolean Pj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Ah();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pk() {
        HomeMainViewModel homeMainViewModel;
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) || isHidden() || (homeMainViewModel = this.H) == null) {
            return;
        }
        homeMainViewModel.u3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pl(List<? extends nt.g> list) {
        Boolean boolU2 = this.H.u2();
        if (boolU2 == null || boolU2.booleanValue() || com.tplink.iot.Utils.o.b(list)) {
            return;
        }
        if (w10.c.g0() && w10.c.f0()) {
            return;
        }
        boolean z11 = false;
        boolean z12 = true;
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                if (z12 && !localDeviceBean.t()) {
                    z12 = false;
                }
                if (!z11 && localDeviceBean.g().isKasa()) {
                    z11 = true;
                }
                if (!z12 && z11) {
                    break;
                }
            }
        }
        if (!w10.c.g0() || (!w10.c.f0() && z11)) {
            int i11 = z12 ? 2 : 1;
            qb0.a.b("setHomeVoiceControlGuide");
            this.H.w3(i11);
        }
    }

    private boolean Qj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Bh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qk(Activity activity, View view) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + activity.getPackageName())));
        } catch (Exception unused) {
            qb0.a.d(this.f50615d, "go to market details failed");
        }
        if (this.N4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.N4.dismiss();
        }
        this.N4 = null;
    }

    private void Ql(boolean z11) {
        if (getActivity() != null) {
            ((MainActivity) getActivity()).bi(z11);
        }
    }

    private String Rj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rk(Activity activity, View view) {
        if (this.N4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.N4.dismiss();
        }
        this.N4 = null;
        cm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rl() {
        if (!this.H.v2() || this.H.l2()) {
            this.f50625o.setVisibility(8);
        } else {
            this.f50625o.setVisibility(0);
        }
        sm();
    }

    private boolean Sj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return true;
        }
        return mainActivity.Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sk(Activity activity, View view) {
        f00.e.a().d("home", "rating_enjoy_tapo");
        em();
        if (this.M4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.M4.dismiss();
        }
        this.M4 = null;
    }

    private void Sl() {
        if (this.H.v2() && !this.H.l2() && this.H.r2()) {
            this.f50641v.setVisibility(0);
        } else {
            this.f50641v.setVisibility(8);
        }
    }

    private String Tj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tk(Activity activity, View view) {
        f00.e.a().d("home", "rating_not_enjoy_tapo");
        bm();
        if (this.M4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.M4.dismiss();
        }
        this.M4 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tl() {
        this.f50622k.setVisibility(0);
        sm();
    }

    private String Uj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Uk(Activity activity, View view) {
        if (this.M4 != null && !activity.isDestroyed() && !activity.isFinishing()) {
            this.M4.dismiss();
        }
        this.M4 = null;
        cm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ul() {
        if (uk()) {
            this.f50612b2.setVisibility(4);
            return;
        }
        FamilyInfo familyInfoP = this.H.p();
        if (this.H.t2() || familyInfoP == null) {
            this.f50621i2.setCompoundDrawables(null, null, null, null);
            this.f50621i2.setText(R.string.home_default_family);
            this.f50630p2.setVisibility(8);
            this.f50612b2.setVisibility(0);
            return;
        }
        String name = familyInfoP.getName();
        if (TextUtils.isEmpty(name)) {
            name = getString(R.string.home_default_family);
        }
        this.f50621i2.setCompoundDrawables(null, null, null, null);
        this.f50621i2.setText(name);
        this.f50630p2.setVisibility(0);
        this.f50612b2.setVisibility(0);
    }

    private String Vj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vk(View view) {
        AlertDialog alertDialog = this.f50636r4;
        if (alertDialog != null) {
            alertDialog.dismiss();
            cm();
        }
    }

    private boolean Vl(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        if (com.tplink.iot.viewmodel.home.m.J(requireActivity(), baseALIoTDevice.getDeviceIdMD5(), getParentFragmentManager())) {
            qb0.a.d("testNotificaiton", "shouldShowCameraUpdateDialog--show");
            return true;
        }
        String parentDeviceIDMD5 = baseALIoTDevice.getParentDeviceIDMD5();
        if (!baseALIoTDevice.isSubDevice() || TextUtils.isEmpty(parentDeviceIDMD5)) {
            return false;
        }
        qb0.a.d("testNotificaiton", "shouldShowCameraUpdateDialog--show parent");
        return com.tplink.iot.viewmodel.home.m.J(requireActivity(), parentDeviceIDMD5, getParentFragmentManager());
    }

    private String Wj(MainActivity mainActivity) {
        if (mainActivity == null) {
            return null;
        }
        return mainActivity.Jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wk(View view) {
        AlertDialog alertDialog = this.f50636r4;
        if (alertDialog != null) {
            alertDialog.dismiss();
            cm();
        }
    }

    private void Wl(@NonNull final List<TPDiscoverDevice> list) {
        ListContentDialog listContentDialog = this.Q4;
        if (listContentDialog != null) {
            listContentDialog.dismiss();
            this.Q4 = null;
        }
        int size = list.size();
        final boolean z11 = size == 1;
        ListContentDialog.Builder builderG = new ListContentDialog.Builder(requireContext()).setTitle(getString(R.string.discovery_discovered_device_title)).b(getString(R.string.discovery_discovered_device_dialog_hint, Integer.valueOf(size))).e(getString(R.string.tapo_care_trial_cancel_not_now)).f(new ListContentDialog.d() { // from class: hv.b1
            @Override // com.tplink.iot.widget.ListContentDialog.d
            public final void dismiss() {
                this.f77542a.cm();
            }
        }).h(getString(z11 ? R.string.add_device : R.string.view_all)).g(new ListContentDialog.e() { // from class: hv.c1
            @Override // com.tplink.iot.widget.ListContentDialog.e
            public final void dismiss() {
                this.f77544a.Lk(z11, list);
            }
        });
        if (z11) {
            builderG.d(Collections.singletonList(com.tplink.iot.Utils.iot.r.g(list.get(0).getDeviceModel())));
        }
        ListContentDialog listContentDialogCreate = builderG.create();
        this.Q4 = listContentDialogCreate;
        listContentDialogCreate.setCancelable(false);
        this.Q4.setCanceledOnTouchOutside(false);
        this.Q4.show();
    }

    private void Xj(Activity activity, ALKasaDevice aLKasaDevice) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        b10.a.e(activity, aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Xk(View view) {
        uj();
    }

    private void Xl() {
        new TPMaterialDialogV2.Builder(getActivity()).d(R.layout.layout_subscribe_remind).f(new w()).show();
    }

    private void Yj() {
        if (this.f50613b5) {
            return;
        }
        this.f50613b5 = true;
        KasaDataMigrationWebActivity.uh(getActivity(), "", com.tplink.libbaseui.base.core.i.c(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yk(View view) {
        uj();
        ThirdPartLinkAppSelectActivity.INSTANCE.a(getActivity(), ThirdPartLinkNetworkType.GOOGLE);
        uo.q.m();
    }

    private void Yl(View view) {
        i0 i0Var = this.V2;
        if (i0Var == null || !i0Var.isShowing()) {
            ArrayList arrayList = new ArrayList();
            for (FamilyInfo familyInfo : this.H.b1()) {
                HomeFamilySelectBean homeFamilySelectBean = new HomeFamilySelectBean();
                homeFamilySelectBean.setFamilyId(familyInfo.getId());
                if (familyInfo.isDefault() && familyInfo.getName() != null && familyInfo.getName().isEmpty()) {
                    homeFamilySelectBean.setFamilyName(getString(R.string.home_default_family));
                } else {
                    homeFamilySelectBean.setFamilyName(familyInfo.getName());
                }
                homeFamilySelectBean.setSelected(this.H.n2(familyInfo));
                arrayList.add(homeFamilySelectBean);
            }
            i0 i0Var2 = new i0(getActivity(), arrayList);
            this.V2 = i0Var2;
            i0Var2.setAnimationStyle(R.style.home_popupAnim);
            this.V2.f(new r(arrayList));
            this.V2.g(view);
            ObjectAnimator.ofFloat(this.f50630p2, View.ROTATION.getName(), 180.0f).start();
            this.V2.setOnDismissListener(new s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zj() {
        com.tplink.libbaseui.base.utils.f0.j();
        this.f50640u4 = null;
        this.f50645v4 = 0L;
        this.f50651x4 = null;
        this.f50647w4 = null;
        this.f50657z4 = null;
        this.A4 = null;
        this.B4 = null;
        this.C4 = -1L;
        this.D4 = true;
        this.E4 = true;
        this.F4 = true;
        this.G4 = null;
        this.H4 = null;
        this.I4 = null;
        this.K4 = false;
        this.J4 = false;
        ap.a.g(getActivity(), true);
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zk(View view) {
        uj();
        Pc(IftttHintActivity.class);
        uo.q.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zl() {
        this.I.R();
        Yj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ak(String str) {
        if (com.tplink.libbaseui.base.utils.f0.o()) {
            com.tplink.libbaseui.base.utils.f0.j();
        }
        if (TextUtils.isEmpty(str)) {
            com.tplink.libbaseui.base.utils.f0.A(requireActivity(), R.string.operation_failed_try_again);
        } else {
            PrivacyPolicyActivity.INSTANCE.b(this, str);
        }
        this.I.F().observe(getViewLifecycleOwner(), new i());
        this.H.e1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77543a.Ik((Boolean) obj);
            }
        });
        this.H.q1().observe(getViewLifecycleOwner(), new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void al(View view) {
        uj();
        CommonWebActivity.sh(getActivity(), getResources().getString(R.string.clova), "https://www.tp-link.com/support/faq/3451?locale=" + kt.d.g());
        uo.q.i();
    }

    private void am() {
        final FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        r10.d.H0().M1(false);
        Dialog dialog = new Dialog(activity, R.style.TPLoadingDialog);
        this.L4 = dialog;
        dialog.setContentView(R.layout.layout_home_long_press_tip);
        this.L4.setCancelable(false);
        this.L4.show();
        new Handler().postDelayed(new Runnable() { // from class: hv.v0
            @Override // java.lang.Runnable
            public final void run() {
                this.f77610a.Mk(activity);
            }
        }, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bk(CloudVideoV2 cloudVideoV2, String str) {
        if (cloudVideoV2 != null) {
            if (cloudVideoV2.getPartCloudVideos() == null || cloudVideoV2.getPartCloudVideos().size() <= 0) {
                com.tplink.libbaseui.base.utils.f0.C(getActivity(), getString(R.string.video_can_not_play_remind));
                return;
            }
            PartCloudVideoSecure partCloudVideoSecure = cloudVideoV2.getPartCloudVideos().get(0);
            if (partCloudVideoSecure != null && partCloudVideoSecure.getUri() != null) {
                ck(str, partCloudVideoSecure.getM3u8(), partCloudVideoSecure.getUri(), partCloudVideoSecure.getDuration(), partCloudVideoSecure.getStartTimestamp(), cloudVideoV2.getUuid(), cloudVideoV2.getEventLocalTime(), partCloudVideoSecure.getEncryptionMethod(), partCloudVideoSecure.getDecryptionInfo());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bl(View view) {
        uj();
        ThirdPartLinkAppSelectActivity.INSTANCE.a(getActivity(), ThirdPartLinkNetworkType.AMAZON);
        uo.q.c();
    }

    private void bm() {
        final FragmentActivity activity;
        if (this.O4 != null || (activity = getActivity()) == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.TPDialog);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_negative_rate_dialog, (ViewGroup) null);
        viewInflate.findViewById(R.id.positive_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77560a.Nk(activity, view);
            }
        });
        viewInflate.findViewById(R.id.negative_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77564a.Ok(activity, view);
            }
        });
        AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
        this.O4 = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            this.O4.show();
        }
        Window window = this.O4.getWindow();
        if (window != null) {
            window.setLayout(a30.d.a(320, activity), -2);
        }
    }

    private void ck(String str, String str2, String str3, long j11, long j12, String str4, String str5, String str6, DecryptionInfo decryptionInfo) {
        Intent intent = new Intent(getActivity(), (Class<?>) CloudVideoListActivity.class);
        intent.putExtra("cloud_video_device_id", str);
        if (str2 != null && str3 != null) {
            intent.putExtra("cloud_video_m3u8", str2);
            intent.putExtra("cloud_video_uri", str3);
            intent.putExtra("cloud_video_duration", j11);
            intent.putExtra("cloud_video_timestamp", j12);
            intent.putExtra("cloud_video_uuid", str4);
        }
        if (str5 != null) {
            intent.putExtra("cloud_video_event_local_time", str5);
        }
        if (str6 != null && decryptionInfo != null) {
            intent.putExtra("cloud_video_encrypt", str6);
            if (decryptionInfo.getKey() != null) {
                intent.putExtra("cloud_video_encrypt_key", decryptionInfo.getKey());
            }
            if (decryptionInfo.getKeyUri() != null) {
                intent.putExtra("cloud_video_encrypt_key_uri", decryptionInfo.getKeyUri());
            }
        }
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cl(View view) {
        uj();
        CommonWebActivity.sh(getActivity(), getResources().getString(R.string.samsung_smart_things), "https://www.tapo.com/app/#/guidance/smartThings?locale=" + kt.d.g());
        uo.q.A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cm() {
        if (this.R4 == null) {
            this.R4 = new Runnable() { // from class: hv.w0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77614a.Pk();
                }
            };
        }
        if (this.S4 == null) {
            this.S4 = new Handler();
        }
        this.S4.postDelayed(this.R4, 1000L);
    }

    private void dk(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) VideoPlayActivity.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra(IoTSubDevice.STATUS_ONLINE, true);
            activity.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void dl(View view) {
        uj();
        CommonWebActivity.sh(getActivity(), getResources().getString(R.string.yandex_alice), "https://www.tapo.com/app/#/guidance/alice?locale=" + kt.d.g());
        uo.q.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm(boolean z11, BaseALIoTDevice baseALIoTDevice) {
        this.f50640u4 = null;
        com.tplink.libbaseui.base.utils.f0.j();
        if (z11) {
            ew.e.g(requireActivity(), baseALIoTDevice);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
        }
    }

    private void ek(BaseALIoTDevice baseALIoTDevice, String str) {
        qb0.a.d("testNotificaiton", "handleByMsgType" + this.f50651x4);
        switch (z.f50703b[EnumMsgSubscribeType.fromString(str).ordinal()]) {
            case 1:
            case 2:
            case 8:
                break;
            case 3:
            case 4:
                if (!ve(baseALIoTDevice)) {
                    if (!Vl(baseALIoTDevice)) {
                        Mj(baseALIoTDevice, str);
                    } else {
                        com.tplink.libbaseui.base.utils.f0.j();
                    }
                }
                break;
            case 5:
            case 6:
            case 7:
                if (!qj(baseALIoTDevice)) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    BatterySettingActivity.ph(getActivity(), baseALIoTDevice.getDeviceIdMD5());
                }
                break;
            default:
                qb0.a.d("testNotificaiton", "handleByMsgType--getCloudVideo");
                if (ve(baseALIoTDevice)) {
                    Kj(baseALIoTDevice, true);
                } else if (!(baseALIoTDevice instanceof ALCameraDevice)) {
                    Hj(baseALIoTDevice);
                } else if (!Vl(baseALIoTDevice)) {
                    Cj(baseALIoTDevice, str);
                } else {
                    com.tplink.libbaseui.base.utils.f0.j();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void el(View view) {
        uj();
        CommonWebActivity.sh(getActivity(), getResources().getString(R.string.mail_ru), "https://www.tapo.com/app/#/guidance/mailRu?locale=" + kt.d.g());
        uo.q.q();
    }

    private void em() {
        final FragmentActivity activity;
        if (this.N4 != null || (activity = getActivity()) == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.TPDialog);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_positive_rate_dialog, (ViewGroup) null);
        viewInflate.findViewById(R.id.positive_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77549a.Qk(activity, view);
            }
        });
        viewInflate.findViewById(R.id.negative_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77554a.Rk(activity, view);
            }
        });
        AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
        this.N4 = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            this.N4.show();
        }
        Window window = this.N4.getWindow();
        if (window != null) {
            window.setLayout(a30.d.a(320, activity), -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fk(List<TPDiscoverDevice> list) {
        if (list != null && !list.isEmpty()) {
            Wl(list);
            return;
        }
        ListContentDialog listContentDialog = this.Q4;
        if (listContentDialog != null) {
            listContentDialog.dismiss();
            this.Q4 = null;
        }
        cm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fl(View view) {
        AlertDialog alertDialog = this.f50634q4;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f50634q4.dismiss();
        }
        gm();
    }

    private void fm() {
        final FragmentActivity activity;
        if (this.M4 != null || (activity = getActivity()) == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.TPDialog);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_rate_dialog, (ViewGroup) null);
        viewInflate.findViewById(R.id.positive_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77621a.Sk(activity, view);
            }
        });
        viewInflate.findViewById(R.id.negative_btn).setOnClickListener(new View.OnClickListener() { // from class: hv.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77626a.Tk(activity, view);
            }
        });
        viewInflate.findViewById(R.id.close).setOnClickListener(new View.OnClickListener() { // from class: hv.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77538a.Uk(activity, view);
            }
        });
        AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
        this.M4 = alertDialogCreate;
        alertDialogCreate.setCancelable(false);
        if (!activity.isDestroyed() && !activity.isFinishing()) {
            this.M4.show();
            r10.d.H0().h("rate_us_has_show", true);
        }
        Window window = this.M4.getWindow();
        if (window != null) {
            window.setLayout(a30.d.a(320, activity), -2);
        }
    }

    private void gk() {
        HomeMainViewModel homeMainViewModel;
        if (getContext() == null) {
            return;
        }
        qb0.a.d("testNotificaiton", "handleNotificationEvent: notificationMsgType=" + this.f50651x4 + ",fcmDeviceIdMD5=" + this.f50640u4 + ", fcmUUID=" + this.f50647w4);
        EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(this.f50651x4);
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.RING_EVENT && w10.e.e(this.f50640u4) && (System.currentTimeMillis() / 1000) - this.f50645v4 < 60) {
            if (TPIoTClientManager.Y0(this.f50640u4).getCameraDevice() != null) {
                tw.i.n(this.f50640u4, NotificationEvent.RING_EVENT_PREVIEW);
                this.f50651x4 = null;
                this.f50640u4 = null;
                com.tplink.libbaseui.base.utils.f0.j();
                return;
            }
            if (this.f50610a5) {
                Toast.makeText(requireActivity(), R.string.device_unreachable, 0).show();
                Rc(this.f50640u4, NotificationEvent.RING_EVENT_HANGUP);
                this.f50651x4 = null;
                this.f50640u4 = null;
                com.tplink.libbaseui.base.utils.f0.j();
                return;
            }
            return;
        }
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.MFA_VERIFICATION) {
            hk(this.V4);
            this.f50651x4 = null;
            return;
        }
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT_NEW_FEATURE) {
            jk();
            this.f50651x4 = null;
            return;
        }
        String strOh = ((MainActivity) getContext()).oh();
        if (enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.TAPO_CARE_WEEKLY_REPORT && !TextUtils.isEmpty(strOh)) {
            ik(strOh);
            this.f50651x4 = null;
            return;
        }
        if (ax.a.b(enumMsgSubscribeTypeFromString)) {
            BillingActivity.fh(getActivity(), com.tplink.libbaseui.base.utils.v.D());
            this.f50651x4 = null;
            return;
        }
        String str = this.f50640u4;
        if (str == null || (homeMainViewModel = this.H) == null) {
            return;
        }
        String str2 = this.f50651x4;
        BaseALIoTDevice baseALIoTDeviceC1 = homeMainViewModel.c1(str);
        if (baseALIoTDeviceC1 == null || baseALIoTDeviceC1.getDeviceState() != EnumIoTDeviceState.LOADING) {
            if (EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.getName().equals(this.f50651x4) && baseALIoTDeviceC1 != null && (baseALIoTDeviceC1.isTapoHub() || baseALIoTDeviceC1.isTapoRemodelKasaHub())) {
                this.f50640u4 = null;
                this.f50651x4 = null;
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity, R.string.tip_device_offline);
                    }
                    lm();
                    return;
                } else {
                    if (!baseALIoTDeviceC1.isOnline() || activity == null) {
                        return;
                    }
                    com.tplink.iot.devicecommon.utils.a.a(activity, baseALIoTDeviceC1);
                    return;
                }
            }
            boolean z11 = true;
            if ((EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_MOTION_SENSOR_TRIGGERED.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_CONTACT_SENSOR_TRIGGERED.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_SMART_BUTTON_TRIGGERED.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_DETECTED.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_SENSOR_WATER_LEAK_SOLVED.getName().equals(this.f50651x4)) && baseALIoTDeviceC1 != null && baseALIoTDeviceC1.isTapoSensor()) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity2 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity2 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity2, R.string.tip_device_offline);
                    }
                    lm();
                } else if (baseALIoTDeviceC1.isOnline() && activity2 != null) {
                    SensorDetailActivity.Ci(activity2, baseALIoTDeviceC1.getDeviceIdMD5(), this.f50651x4);
                }
                this.f50640u4 = null;
                this.f50651x4 = null;
                return;
            }
            if ((EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_DEVICE_OVERHEAT_RELIEVE.getName().equals(this.f50651x4) || EnumNotificationMsgType.TAPO_DEVICE_POWER_PROTECTION.getName().equals(this.f50651x4)) && baseALIoTDeviceC1 != null) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity3 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity3 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity3, R.string.tip_device_offline);
                    }
                    lm();
                } else if (baseALIoTDeviceC1.isOnline() && activity3 != null) {
                    com.tplink.iot.devicecommon.utils.a.a(activity3, baseALIoTDeviceC1);
                }
                this.f50640u4 = null;
                this.f50651x4 = null;
                return;
            }
            if (!EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_WARM.getName().equals(this.f50651x4) && !EnumNotificationMsgType.TAPO_SENSOR_TEMP_TOO_COOL.getName().equals(this.f50651x4) && !EnumNotificationMsgType.TAPO_SENSOR_TOO_HUMID.getName().equals(this.f50651x4) && !EnumNotificationMsgType.TAPO_SENSOR_TOO_DRY.getName().equals(this.f50651x4)) {
                z11 = false;
            }
            if (z11 && baseALIoTDeviceC1 != null && rr.a.e(baseALIoTDeviceC1)) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity4 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity4 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity4, R.string.tip_device_offline);
                    }
                    lm();
                } else if (baseALIoTDeviceC1.isOnline() && activity4 != null) {
                    THSDetailActivity.oi(activity4, baseALIoTDeviceC1.getDeviceIdMD5());
                }
                this.f50640u4 = null;
                this.f50651x4 = null;
                return;
            }
            if (baseALIoTDeviceC1 instanceof ALRobotDevice) {
                com.tplink.libbaseui.base.utils.f0.j();
                FragmentActivity activity5 = getActivity();
                if (baseALIoTDeviceC1.isDeviceOffLine()) {
                    if (activity5 != null) {
                        com.tplink.libbaseui.base.utils.f0.F(activity5, R.string.tip_device_offline);
                    }
                } else if (baseALIoTDeviceC1.isOnline() && activity5 != null) {
                    RobotDetailActivity.INSTANCE.a(activity5, baseALIoTDeviceC1.getDeviceIdMD5(), false);
                }
                this.f50640u4 = null;
                this.f50651x4 = null;
                return;
            }
            if (EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName().equals(this.f50651x4) && com.tplink.iot.Utils.iot.y.r(this.f50640u4)) {
                Cd(baseALIoTDeviceC1);
                return;
            }
            if (baseALIoTDeviceC1 == null || !baseALIoTDeviceC1.isCamera()) {
                this.f50640u4 = null;
                lm();
                com.tplink.libbaseui.base.utils.f0.j();
                return;
            }
            if (baseALIoTDeviceC1 instanceof ALCameraDevice) {
                ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceC1;
                if (aLCameraDevice.isCameraLocked()) {
                    this.f50640u4 = null;
                    com.tplink.libbaseui.base.utils.f0.j();
                    FragmentActivity activity6 = getActivity();
                    if (activity6 != null) {
                        com.tplink.iot.viewmodel.home.m.g(activity6, aLCameraDevice.getLockMessage());
                        return;
                    }
                    return;
                }
            }
            if (EnumNotificationMsgType.CAMERA_BATTERY_EMPTY.getName().equals(this.f50651x4)) {
                this.f50640u4 = null;
                com.tplink.libbaseui.base.utils.f0.j();
            } else if (baseALIoTDeviceC1.isDeviceOffLine()) {
                this.f50640u4 = null;
                Kj(baseALIoTDeviceC1, false);
            } else {
                this.f50640u4 = null;
                this.f50651x4 = null;
                ek(baseALIoTDeviceC1, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gl(Boolean bool) {
        if (bool != null) {
            oj(bool.booleanValue());
        }
    }

    private void gm() {
        if (this.f50636r4 == null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), R.style.TPDialog);
            View viewInflate = getLayoutInflater().inflate(R.layout.dialog_third_voice_control_got_it_layout, (ViewGroup) null);
            viewInflate.findViewById(R.id.img_close).setOnClickListener(new View.OnClickListener() { // from class: hv.h1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77571a.Vk(view);
                }
            });
            viewInflate.findViewById(R.id.btn_bottom).setOnClickListener(new View.OnClickListener() { // from class: hv.j1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77577a.Wk(view);
                }
            });
            AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
            this.f50636r4 = alertDialogCreate;
            alertDialogCreate.setCancelable(false);
            Window window = this.f50636r4.getWindow();
            if (window != null) {
                window.setGravity(80);
                window.getDecorView().setPadding(0, og0.b.a(getActivity(), 60.0d), 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.horizontalMargin = 0.0f;
                window.setAttributes(attributes);
                window.setWindowAnimations(R.style.AnimationBottomStyle);
            }
            this.f50636r4.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hl(Boolean bool) {
        tm(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hm(int i11) {
        if (this.f50634q4 == null) {
            boolean zT0 = this.H.T0();
            w10.c.J0();
            if (zT0) {
                w10.c.I0();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), R.style.TPDialog);
            View viewInflate = getLayoutInflater().inflate(R.layout.dialog_third_voice_control_layout, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.tv_msg)).setText(zT0 ? R.string.work_with_third_party_tips1_kasa : R.string.work_with_third_party_tips1);
            viewInflate.findViewById(R.id.img_back).setOnClickListener(new View.OnClickListener() { // from class: hv.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77576a.Xk(view);
                }
            });
            viewInflate.findViewById(R.id.tv_google).setOnClickListener(new View.OnClickListener() { // from class: hv.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77579a.Yk(view);
                }
            });
            viewInflate.findViewById(R.id.tv_ifttt).setOnClickListener(new View.OnClickListener() { // from class: hv.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77582a.Zk(view);
                }
            });
            viewInflate.findViewById(R.id.tv_clova).setOnClickListener(new View.OnClickListener() { // from class: hv.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77588a.al(view);
                }
            });
            viewInflate.findViewById(R.id.tv_amazon).setOnClickListener(new View.OnClickListener() { // from class: hv.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77590a.bl(view);
                }
            });
            viewInflate.findViewById(R.id.tv_smart_things).setOnClickListener(new View.OnClickListener() { // from class: hv.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77592a.cl(view);
                }
            });
            View viewFindViewById = viewInflate.findViewById(R.id.ll_alice);
            View viewFindViewById2 = viewInflate.findViewById(R.id.ll_mail_ru);
            if (i11 == 2) {
                viewFindViewById.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(g80.t.a() ? 0 : 8);
                viewInflate.findViewById(R.id.tv_alice).setOnClickListener(new View.OnClickListener() { // from class: hv.q0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f77594a.dl(view);
                    }
                });
                viewFindViewById2.setVisibility(g80.t.a() ? 0 : 8);
                viewInflate.findViewById(R.id.tv_mail_ru).setOnClickListener(new View.OnClickListener() { // from class: hv.r0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f77596a.el(view);
                    }
                });
            }
            viewInflate.findViewById(R.id.tv_later).setOnClickListener(new View.OnClickListener() { // from class: hv.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77598a.fl(view);
                }
            });
            AlertDialog alertDialogCreate = builder.setView(viewInflate).create();
            this.f50634q4 = alertDialogCreate;
            alertDialogCreate.setCancelable(false);
            Window window = this.f50634q4.getWindow();
            if (window != null) {
                window.setGravity(80);
                window.getDecorView().setPadding(0, og0.b.a(getActivity(), 60.0d), 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.horizontalMargin = 0.0f;
                window.setAttributes(attributes);
                window.setWindowAnimations(R.style.AnimationBottomStyle);
            }
            this.f50634q4.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void il(final nt.f fVar) {
        if (fVar != null) {
            if (fVar.f()) {
                com.tplink.iot.viewmodel.home.m.o(getActivity(), fVar.c(), fVar.b(), fVar.d(), new TPMaterialDialogV2.d() { // from class: hv.f0
                    @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                    public final void onClick(View view) {
                        this.f77559a.zl(view);
                    }
                });
                return;
            }
            int iO = w10.c.o();
            if (iO >= 3) {
                cm();
            } else {
                w10.c.y0(iO + 1);
                com.tplink.iot.viewmodel.home.m.q(getActivity(), fVar.c(), new TPMaterialDialogV2.d() { // from class: hv.g0
                    @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                    public final void onClick(View view) {
                        this.f77562a.Al(fVar, view);
                    }
                });
            }
        }
    }

    private void initView() {
        this.f50643v2 = com.tplink.libbaseui.base.utils.e.a(this.f50616e.getContext(), 70.0f);
        Toolbar toolbar = (Toolbar) this.f50616e.findViewById(R.id.main_toolbar);
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(toolbar);
        }
        this.P4 = new LoseControlDialogController();
        this.f50646w = this.f50616e.findViewById(R.id.view_no_internet);
        this.f50648x = this.f50616e.findViewById(R.id.view_data);
        this.f50652y = this.f50616e.findViewById(R.id.device_list_title);
        CardView cardView = (CardView) this.f50616e.findViewById(R.id.cl_home_empty_view);
        this.f50627p = cardView;
        cardView.setVisibility(8);
        this.f50627p.setOnClickListener(this);
        TextView textView = (TextView) this.f50616e.findViewById(R.id.tv_no_common_device);
        this.f50641v = textView;
        textView.setVisibility(8);
        this.A = this.f50616e.findViewById(R.id.ll_header_container);
        this.B = (AdvancedNestedScrollView) this.f50616e.findViewById(R.id.nested_scroll_view);
        sk();
        pk();
        qk();
        ((AppBarLayout) this.f50616e.findViewById(R.id.abl_home_bar)).addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) new l());
        View viewFindViewById = this.f50616e.findViewById(R.id.view_bottom_operation);
        this.Q = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.X = (TextView) this.f50616e.findViewById(R.id.tv_top_operation_title);
        this.W = this.f50616e.findViewById(R.id.rl_top_operation);
        nk();
        tk();
        TextView textView2 = (TextView) this.f50616e.findViewById(R.id.tv_all_device);
        this.f50656z = textView2;
        textView2.setOnClickListener(this);
        CardView cardView2 = (CardView) this.f50616e.findViewById(R.id.card_next_event);
        this.f50625o = cardView2;
        cardView2.setOnClickListener(this);
        this.f50625o.setVisibility(8);
        this.f50637s = (TextView) this.f50616e.findViewById(R.id.tv_next_event);
        this.f50633q = (NextEventBulbTintView) this.f50616e.findViewById(R.id.next_event_bulb_tint_view);
        this.f50635r = (ImageView) this.f50616e.findViewById(R.id.iv_lighting_effect);
        this.f50631p3 = this.f50616e.findViewById(R.id.card_account_at_risk);
        w0.o((TextView) this.f50616e.findViewById(R.id.tv_go_to_mfa), getString(R.string.turn_on_mfa), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: hv.s
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f77597a.Kk();
            }
        });
        this.f50616e.findViewById(R.id.iv_account_warm_close).setOnClickListener(this);
        sm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jl(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            mv.a.b();
            lj();
            NewFunctionGuidanceDialogFragment newFunctionGuidanceDialogFragment = new NewFunctionGuidanceDialogFragment();
            newFunctionGuidanceDialogFragment.setTargetFragment(this, 279);
            newFunctionGuidanceDialogFragment.showSingle(getParentFragmentManager());
        }
    }

    private void jm() {
        this.H.s1().observe(getViewLifecycleOwner(), new k());
        this.H.o1().observe(getViewLifecycleOwner(), new v());
        this.H.n1().observe(getViewLifecycleOwner(), new a0());
        this.H.d1().observe(getViewLifecycleOwner(), new b0());
        this.H.a2().observe(getViewLifecycleOwner(), new c0());
        this.H.W1().observe(getViewLifecycleOwner(), new d0());
        this.H.j1().observe(getViewLifecycleOwner(), new e0());
        this.H.r1().observe(getViewLifecycleOwner(), new f0());
        this.H.L1().observe(getViewLifecycleOwner(), new g0());
        this.H.c2().observe(getViewLifecycleOwner(), new a());
        this.H.h1().observe(getViewLifecycleOwner(), new b());
        this.H.t1().observe(getViewLifecycleOwner(), new c());
        this.H.y1().observe(getViewLifecycleOwner(), new d());
        this.H.J1().observe(getViewLifecycleOwner(), new e());
        this.H.R1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77593a.gl((Boolean) obj);
            }
        });
        this.H.A1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77572a.hl((Boolean) obj);
            }
        });
        this.H.I1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77575a.sl((Boolean) obj);
            }
        });
        this.H.d2().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77578a.ul((Boolean) obj);
            }
        });
        this.H.u1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77581a.vl((Boolean) obj);
            }
        });
        this.H.i1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77584a.wl((p20.a) obj);
            }
        });
        this.H.E1().observe(getViewLifecycleOwner(), new f());
        this.H.b2().observe(getViewLifecycleOwner(), new g());
        this.H.U1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77587a.xl((Boolean) obj);
            }
        });
        this.H.O1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77589a.yl((Boolean) obj);
            }
        });
        this.H.V1().observe(getViewLifecycleOwner(), new h());
        this.H.M1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77591a.il((nt.f) obj);
            }
        });
        this.H.P1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77595a.fk((List) obj);
            }
        });
        this.H.Q1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77541a.jl((Boolean) obj);
            }
        });
        this.H.k1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77585a.nm((Boolean) obj);
            }
        });
        this.H.p1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77618a.ak((String) obj);
            }
        });
        this.H.N1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77574a.kl((Boolean) obj);
            }
        });
        this.H.B1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77580a.ll((Boolean) obj);
            }
        });
        this.H.S1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.l1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77583a.ol((Boolean) obj);
            }
        });
        this.H.T1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77586a.pl((Boolean) obj);
            }
        });
        this.H.G1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeFragment.ql((Boolean) obj);
            }
        });
        this.H.z1().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeFragment.rl((Boolean) obj);
            }
        });
        this.L.L().observe(getViewLifecycleOwner(), new Observer() { // from class: hv.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f77566a.tl((p20.a) obj);
            }
        });
    }

    private void kk() {
        qb0.a.d("handleWidgetCameraClickEvent", "deviceidmd5=" + this.f50657z4);
        if (this.f50657z4 == null || this.H == null) {
            return;
        }
        if (this.A4 != null) {
            uz.a aVar = new uz.a(getActivity(), "/kasacamera/cloudVideo/cameraCloudVideo");
            aVar.e("EXTRA_KEY_DEVICE_ID", this.f50657z4);
            aVar.e("cloud_video_m3u8", this.A4);
            aVar.e("cloud_video_uuid", this.B4);
            aVar.c("cloud_video_duration", this.C4);
            aVar.j();
        }
        if (!this.D4) {
            uz.a aVar2 = new uz.a(getActivity(), "/kasacamera/play/videoPlay");
            aVar2.e("EXTRA_KEY_DEVICE_ID", this.f50657z4);
            aVar2.f("EXTRA_IS_WATCH_LIVE", false);
            aVar2.f("EXTRA_FORCE_LANDSCAPE", false);
            aVar2.f("EXTRA_SHOW_CLIP_STILL_PROCESSING", false);
            aVar2.j();
        }
        this.f50657z4 = null;
        this.A4 = null;
        this.D4 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kl(Boolean bool) {
        if (bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(requireActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void km(TCAccountBean tCAccountBean) {
        if (tCAccountBean == null) {
            return;
        }
        String cloudUserName = tCAccountBean.getCloudUserName();
        String email = tCAccountBean.getEmail();
        if (r10.d.H0().Y(cloudUserName)) {
            return;
        }
        int iZ = r10.d.H0().Z(cloudUserName);
        long jL0 = r10.d.H0().l0(cloudUserName);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iZ == 0) {
            r10.d.H0().O1(cloudUserName, jCurrentTimeMillis);
            r10.d.H0().F1(cloudUserName, 1);
        } else {
            if (iZ != 1 || jCurrentTimeMillis - jL0 <= 172800000) {
                return;
            }
            this.H.m1(email);
        }
    }

    private void lj() {
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.Q0();
        }
    }

    private void lk() {
        qb0.a.d("handleWidgetTapoCameraClickEvent", "deviceidmd5=" + this.H4);
        if (this.H == null) {
            return;
        }
        if (this.H4 != null) {
            if (this.J4) {
                uz.a aVar = new uz.a(getActivity(), "/tapocamera/play/videoPlay");
                aVar.e("device_id_md5", this.H4);
                aVar.j();
            }
            if (this.K4) {
                uz.a aVar2 = new uz.a(getActivity(), "/tapocamera/play/PlaybackAndMemoriesActivity");
                aVar2.e("device_id_md5", this.H4);
                aVar2.j();
            }
            this.H4 = null;
            this.J4 = false;
            this.K4 = false;
        }
        if (this.I4 == null || !this.K4) {
            return;
        }
        uz.a aVar3 = new uz.a(getActivity(), "/tapocamera/cloudVideo/cameraCloudVideo");
        aVar3.e("cloud_video_device_id", this.I4);
        aVar3.j();
        this.I4 = null;
        this.K4 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ll(Boolean bool) {
        if (bool.booleanValue()) {
            r10.d.H0().k1(true);
            r10.d.H0().S1(System.currentTimeMillis());
            SecureAccountWithMFADialog secureAccountWithMFADialog = new SecureAccountWithMFADialog();
            secureAccountWithMFADialog.setTargetFragment(this, 278);
            secureAccountWithMFADialog.showSingle(getParentFragmentManager());
        }
    }

    private void lm() {
        Runnable runnable;
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel == null || !homeMainViewModel.B2()) {
            return;
        }
        Handler handler = this.S4;
        if (handler != null && (runnable = this.R4) != null) {
            handler.removeCallbacks(runnable);
        }
        this.H.D3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mj(HomeFamilySelectBean homeFamilySelectBean) {
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
        this.H.R0(homeFamilySelectBean.getFamilyId());
    }

    private void mk() {
        qb0.a.d("handleWidgetTroubleShootingClickEvent", "deviceidmd5=" + this.G4);
        String str = this.G4;
        if (str == null || this.H == null || str == null) {
            return;
        }
        uz.a aVar = new uz.a(getActivity(), "/home/DeviceOfflineTroubleshootingActivity");
        aVar.e("troubleshooting_device_id_md5", this.G4);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.G4);
        aVar.e("device_hw_ver", baseALIoTDeviceW0.getDeviceHwVer());
        aVar.e("device_model", baseALIoTDeviceW0.getDeviceModel());
        aVar.e("device_type", baseALIoTDeviceW0.getDeviceType());
        aVar.j();
        this.G4 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ml(View view) {
        this.H.p3(false);
        LoginSecurityActivity.INSTANCE.a(getActivity(), true);
    }

    private void mm() {
        boolean zA = this.Y4.a();
        MenuItem menuItem = this.M1;
        if (menuItem != null) {
            menuItem.setIcon(zA ? 2131233060 : R.mipmap.home_menu_add);
        }
        MenuItem menuItem2 = this.V1;
        if (menuItem2 != null) {
            menuItem2.setIcon(zA ? R.drawable.ic_home_menu_add_device_red_point : R.drawable.ic_home_menu_add_device);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nj(List<? extends nt.g> list) {
        if (com.tplink.iot.Utils.o.b(list)) {
            return;
        }
        this.f50617f.setPadding(com.tplink.iot.Utils.j.a(getActivity(), 11.0f), com.tplink.iot.Utils.j.a(getActivity(), 10.0f), com.tplink.iot.Utils.j.a(getActivity(), 11.0f), com.tplink.iot.Utils.j.a(getActivity(), 80.0f));
    }

    private void nk() {
        this.f50629p1 = this.f50616e.findViewById(R.id.view_line_remove_favorite);
        this.f50642v1 = this.f50616e.findViewById(R.id.view_line_move);
        this.f50649x1 = this.f50616e.findViewById(R.id.view_line_share);
        TextView textView = (TextView) this.f50616e.findViewById(R.id.iv_delete_item);
        this.Z = textView;
        textView.setAlpha(1.0f);
        this.Z.setClickable(true);
        this.Z.setOnClickListener(this);
        TextView textView2 = (TextView) this.f50616e.findViewById(R.id.tv_device_share);
        this.f50620i1 = textView2;
        textView2.setAlpha(1.0f);
        this.f50620i1.setClickable(true);
        this.f50620i1.setOnClickListener(this);
        TextView textView3 = (TextView) this.f50616e.findViewById(R.id.tv_move_location);
        this.f50611b1 = textView3;
        textView3.setAlpha(1.0f);
        this.f50611b1.setClickable(true);
        this.f50611b1.setOnClickListener(this);
        TextView textView4 = (TextView) this.f50616e.findViewById(R.id.tv_remove_favorite);
        this.f50628p0 = textView4;
        textView4.setAlpha(1.0f);
        this.f50628p0.setClickable(true);
        this.f50628p0.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nl(View view) {
        this.H.p3(false);
        this.H.g3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nm(Boolean bool) {
        this.Y4.b(bool != null && bool.booleanValue());
        mm();
    }

    @SuppressLint({"CheckResult"})
    private void ok() {
        if (getActivity() == null) {
            return;
        }
        o1.d.a(AppContext.f64084c).R0(jf0.a.c()).N(o1.b.b(NetworkInfo.State.CONNECTED)).N(o1.b.c(0, 1)).o0(bf0.a.a()).M0(new u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ol(Boolean bool) {
        if (bool.booleanValue() && (getActivity() instanceof MainActivity) && "main_home".equals(((MainActivity) getActivity()).nh())) {
            this.H.p3(true);
            com.tplink.iot.Utils.e.h(getActivity(), new TPLongMaterialDialogV2.c() { // from class: hv.d0
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    this.f77548a.ml(view);
                }
            }, new TPLongMaterialDialogV2.c() { // from class: hv.e0
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view) {
                    this.f77553a.nl(view);
                }
            });
        }
    }

    private void om(boolean z11) {
        this.Y4.d(z11);
        mm();
    }

    private void pj() {
        if (r10.d.H0().c("rate_us_has_show", false) || isHidden()) {
            return;
        }
        long jE = r10.d.H0().e("rate_us_time_stamp", 0L);
        if (jE == 0 || System.currentTimeMillis() - jE <= 259200000) {
            return;
        }
        this.H.v3();
    }

    private void pk() {
        this.f50617f = (RecyclerView) this.f50616e.findViewById(R.id.rv_main_list);
        HomeMainAdapter homeMainAdapter = new HomeMainAdapter(getActivity());
        this.f50618g = homeMainAdapter;
        homeMainAdapter.x(this);
        this.f50618g.setHasStableIds(true);
        this.f50617f.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        this.f50617f.setAdapter(this.f50618g);
        RecyclerView.ItemAnimator itemAnimator = this.f50617f.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setAddDuration(100L);
            itemAnimator.setMoveDuration(100L);
            itemAnimator.setMoveDuration(100L);
            itemAnimator.setChangeDuration(100L);
        }
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) this.f50616e.findViewById(R.id.srv_home_list);
        this.P = pullToRefreshContainer;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        this.P.setEnableFooter(false);
        this.P.setListener(new m());
        ItemTouchHelperCallback itemTouchHelperCallback = new ItemTouchHelperCallback(this.f50618g);
        this.f50654y2 = itemTouchHelperCallback;
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(itemTouchHelperCallback);
        itemTouchHelper.attachToRecyclerView(this.f50617f);
        this.f50618g.y(itemTouchHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pl(Boolean bool) {
        this.f50631p3.setVisibility(bool.booleanValue() ? 0 : 8);
        sm();
    }

    private void pm(boolean z11, String str, String str2) {
        u10.a.g().u(z11);
        u10.a.g().v(str);
        u10.a.g().w(str2);
    }

    private boolean qj(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALCameraDevice) || !((ALCameraDevice) baseALIoTDevice).isBatteryEmpty()) {
            return false;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        ew.e.g(requireActivity(), baseALIoTDevice);
        return true;
    }

    private void qk() {
        this.f50619i = new HomeShortcutAdapter(getActivity());
        this.f50622k = (RecyclerView) this.f50616e.findViewById(R.id.recycle_view_shortcut);
        this.f50622k.addItemDecoration(new HomeShortcutItemDecoration(getActivity()));
        this.f50622k.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f50622k.setItemAnimator(new DefaultItemAnimator());
        this.f50622k.setAdapter(this.f50619i);
        this.f50622k.setVisibility(8);
        this.f50619i.q(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rj() {
        List<nt.g> listO = this.f50618g.o();
        if (listO.isEmpty()) {
            this.Q.setAlpha(0.8f);
            Il(false);
            return;
        }
        this.Q.setAlpha(1.0f);
        Il(true);
        boolean z11 = false;
        boolean z12 = false;
        for (nt.g gVar : listO) {
            if (gVar instanceof HomeGroupBean) {
                z12 = true;
            } else if ((gVar instanceof LocalDeviceBean) && ((LocalDeviceBean) gVar).u()) {
                z11 = true;
            }
        }
        if (z11) {
            Jl(this.f50611b1, false);
        }
        if (z11 || z12) {
            Jl(this.f50620i1, false);
        }
    }

    private void rk() {
        TSSController tSSController = new TSSController(this);
        this.W4 = tSSController;
        tSSController.K(false);
        this.W4.L(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rm() {
        this.f50654y2.a(this.H.v2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sj, reason: merged with bridge method [inline-methods] */
    public void ul(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r10.d.H0().E1(this.f50644v3, true);
            return;
        }
        r10.d.H0().O1(this.f50644v3, System.currentTimeMillis());
        r10.d.H0().F1(this.f50644v3, r10.d.H0().Z(this.f50644v3) + 1);
        Xl();
    }

    private void sk() {
        if (getContext() != null) {
            this.f50650x2 = com.tplink.libbaseui.base.utils.e.a(getContext(), 100.0f);
        }
        this.f50612b2 = this.f50616e.findViewById(R.id.ll_title);
        this.f50621i2 = (TextView) this.f50616e.findViewById(R.id.title_scale_scroll_view);
        this.f50621i2.setMaxWidth((getResources().getDisplayMetrics().widthPixels * 3) / 5);
        ImageView imageView = (ImageView) this.f50616e.findViewById(R.id.title_arrow);
        this.f50630p2 = imageView;
        imageView.setVisibility(8);
        CollapsingToolbarLayout.LayoutParams layoutParams = (CollapsingToolbarLayout.LayoutParams) this.f50612b2.getLayoutParams();
        layoutParams.setMargins(((FrameLayout.LayoutParams) layoutParams).leftMargin, ((FrameLayout.LayoutParams) layoutParams).topMargin, ((FrameLayout.LayoutParams) layoutParams).rightMargin, this.f50650x2);
        this.f50612b2.setLayoutParams(layoutParams);
        this.f50612b2.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sl(Boolean bool) {
        vm(bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sm() {
        View view;
        if (this.B == null || (view = this.A) == null) {
            return;
        }
        view.post(new Runnable() { // from class: hv.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f77537a.Bl();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<nt.j> tj(List<SmartInfo> list, List<nt.j> list2) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int iMin = Math.min(list.size(), 5);
        for (int i11 = 0; i11 < iMin; i11++) {
            SmartInfo smartInfo = list.get(i11);
            nt.j jVarLj = Lj(smartInfo.getId(), list2);
            if (jVarLj != null) {
                jVarLj.f(smartInfo);
                jVarLj.d(this.H.A2(smartInfo.getId()));
                arrayList.add(jVarLj);
            } else {
                arrayList.add(new nt.j(0, smartInfo, this.H.A2(smartInfo.getId())));
            }
        }
        return arrayList;
    }

    private void tk() {
        this.f50616e.findViewById(R.id.iv_top_operation_close).setOnClickListener(new o());
        View viewFindViewById = this.f50616e.findViewById(R.id.tv_top_operation_save);
        viewFindViewById.setVisibility(0);
        viewFindViewById.setOnClickListener(new p());
        View viewFindViewById2 = this.f50616e.findViewById(R.id.view_status_bar_cover);
        if (getActivity() != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            layoutParams.height = com.tplink.iot.Utils.j.b(getActivity());
            viewFindViewById2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tl(p20.a aVar) {
        if (aVar == null || !org.apache.commons.lang.b.d((Boolean) aVar.a())) {
            return;
        }
        w10.c.P0(false);
        AclAuthActivity.sh(requireContext(), AclAuthEntry.FIRST_TIME);
    }

    private void tm(boolean z11) {
        if (getActivity() != null) {
            ((MainActivity) getActivity()).Zh(z11);
        }
    }

    private void uj() {
        AlertDialog alertDialog = this.f50634q4;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f50634q4.dismiss();
        cm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean uk() {
        HomeMainAdapter homeMainAdapter = this.f50618g;
        return homeMainAdapter != null && homeMainAdapter.Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void um(boolean z11) {
        MenuItem menuItem = this.f50653y1;
        if (menuItem != null) {
            menuItem.setIcon(z11 ? R.drawable.home_menu_message_redpoint_new : R.mipmap.home_menu_message);
        }
    }

    private boolean ve(BaseALIoTDevice baseALIoTDevice) {
        return (baseALIoTDevice instanceof ALCameraDevice) && ((ALCameraDevice) baseALIoTDevice).isBatteryEmpty();
    }

    private void vj() {
        i0 i0Var = this.V2;
        if (i0Var == null || !i0Var.isShowing()) {
            return;
        }
        this.V2.dismiss();
    }

    private boolean vk(MainActivity mainActivity) {
        if (mainActivity == null) {
            return false;
        }
        return mainActivity.Sh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vl(Boolean bool) {
        this.P.A();
        this.f50610a5 = true;
        gk();
        kk();
        mk();
        lk();
        this.H.U2();
    }

    private void vm(boolean z11) {
        if (getActivity() != null) {
            ((MainActivity) getActivity()).ai(z11);
        }
    }

    private void wj() {
        TSSHomeProvisioneeDevicesFragment tSSHomeProvisioneeDevicesFragment = this.X4;
        if (tSSHomeProvisioneeDevicesFragment == null || !tSSHomeProvisioneeDevicesFragment.isVisible()) {
            return;
        }
        this.X4.dismissAllowingStateLoss();
        this.X4 = null;
    }

    private boolean wk(MainActivity mainActivity) {
        if (mainActivity == null) {
            return false;
        }
        return mainActivity.Th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wl(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.P4.g(getActivity(), baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xj(EnumHomeState enumHomeState) {
        if (enumHomeState == null) {
            yj();
            return;
        }
        int i11 = z.f50702a[enumHomeState.ordinal()];
        if (i11 == 1) {
            Aj();
        } else if (i11 != 2) {
            yj();
        } else {
            zj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xk(BaseALIoTDevice baseALIoTDevice, String str, Throwable th2) throws Exception {
        qb0.a.f(this.f50615d, "notification cloudVideo error=" + th2.getMessage());
        Mj(baseALIoTDevice, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xl(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            fm();
        }
    }

    private void yj() {
        Ul();
        this.f50648x.setVisibility(0);
        this.f50646w.setVisibility(8);
        vj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yk(BaseALIoTDevice baseALIoTDevice, ALKasaDevice aLKasaDevice, RetrieveActivityResponse retrieveActivityResponse) throws Exception {
        if (retrieveActivityResponse != null && retrieveActivityResponse.getActivity() != null) {
            com.tplinkra.iot.activities.Activity activity = retrieveActivityResponse.getActivity();
            if (activity.getEvent() != null) {
                SimpleEvent event = activity.getEvent();
                Video videoC = pv.a.c(event.getData());
                if (!TextUtils.isEmpty(event.getId()) && videoC != null) {
                    com.tplink.libbaseui.base.utils.f0.j();
                    b10.a.c(getActivity(), baseALIoTDevice.getDeviceId(), videoC.getStreamUrl(), event.getId(), videoC.getDuration().longValue());
                    return;
                }
            }
        }
        Ij(aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yl(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            am();
        }
    }

    private void zj() {
        Ul();
        Rl();
        Ll();
        this.f50648x.setVisibility(0);
        this.f50646w.setVisibility(8);
        vj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zk(ALKasaDevice aLKasaDevice, Throwable th2) throws Exception {
        Ij(aLKasaDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zl(View view) {
        cm();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Bf() {
        this.f64105a.post(new t());
    }

    public void Dj() {
        this.H.l1();
    }

    @Override // lp.a
    public void E0(nt.g gVar) {
        Ke(gVar);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Ff() {
        Bj();
        if (r10.d.H0().e("rate_us_time_stamp", 0L) == 0) {
            r10.d.H0().j("rate_us_time_stamp", System.currentTimeMillis());
        }
    }

    public void Gl() {
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.h3();
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void If(List<nt.g> list) {
        boolean z11;
        this.H.y(list);
        this.M = true;
        this.H.k3(this.f50618g.n());
        fa();
        boolean z12 = false;
        if (list == null || list.isEmpty()) {
            z11 = false;
        } else {
            boolean z13 = false;
            for (nt.g gVar : list) {
                if (gVar instanceof LocalDeviceBean) {
                    z12 = true;
                } else if (gVar instanceof HomeGroupBean) {
                    z13 = true;
                }
            }
            z11 = z12;
            z12 = z13;
        }
        com.tplink.iot.viewmodel.home.m.r(getActivity(), this.f50644v3, z12, z11);
    }

    @Override // lp.a
    public void L0(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            Gd((LocalDeviceBean) gVar, false);
        } else if (gVar instanceof HomeGroupBean) {
            Ld((HomeGroupBean) gVar);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Lf(String str, boolean z11) {
        List<String> listB;
        this.M = true;
        if (z11 || (!(com.tplink.iot.Utils.iot.z.m(str) || qs.a.f87274a.h(str)) || TPIoTClientManager.W0(ac0.a.h(str)).isUserRoleTypeDevice())) {
            this.H.B(z11, str);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (com.tplink.iot.Utils.iot.z.m(str)) {
            listB = com.tplink.iot.Utils.iot.z.b(str);
        } else {
            qs.a aVar = qs.a.f87274a;
            listB = aVar.h(str) ? aVar.b(str) : null;
        }
        if (listB != null) {
            Iterator<String> it = listB.iterator();
            while (it.hasNext()) {
                arrayList.add(this.H.q(false, it.next()));
            }
            this.H.A(arrayList);
        }
    }

    @Override // lp.a
    public void N(nt.g gVar) {
        this.H.H();
        this.f50628p0.setVisibility(0);
        this.f50620i1.setVisibility(0);
        this.f50611b1.setVisibility(0);
        this.f50642v1.setVisibility(0);
        this.f50649x1.setVisibility(8);
        this.f50629p1.setVisibility(0);
        Ql(false);
        o0.a(this.Q);
        this.Q.setAlpha(0.8f);
        Dl();
        this.P.setEnableHeader(false);
        this.f50612b2.setVisibility(4);
        this.f50622k.setAlpha(0.6f);
        this.f50619i.p(true);
        this.f50625o.setAlpha(0.6f);
        this.f50656z.setAlpha(0.6f);
        lj();
        uo.n.l();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Pf(List<nt.g> list) {
        this.M = true;
        this.H.A(list);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment
    public boolean Rc(String str, NotificationEvent notificationEvent) {
        this.f64105a.post(new Runnable() { // from class: hv.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f77599a.Jk();
            }
        });
        return false;
    }

    @Override // lp.a
    public void S(int i11, int i12) {
        this.H.e2(i12, this.f50618g.n());
        uo.n.q();
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Sf(List<String> list) {
        this.f50618g.u(list);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Vf(boolean z11, String str) {
        this.H.C(false, str);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wd(HomeGroupBean homeGroupBean, boolean z11) {
        GroupBean groupBeanH;
        if (homeGroupBean == null || homeGroupBean.h() == null || (groupBeanH = homeGroupBean.h()) == null) {
            return;
        }
        ((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).l0(groupBeanH.getGroupId(), z11, true);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wf(String str, boolean z11) {
        this.H.E(str, z11);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Xf(BaseALIoTDevice baseALIoTDevice) {
        this.H.G(baseALIoTDevice);
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void Z4(@NonNull List<? extends DeviceProvisioneeInfoResult> list) {
        om(!list.isEmpty());
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void fa() {
        View view = this.W;
        if (view != null) {
            o0.c(view);
            this.f50618g.r1(false);
            this.Q.setAlpha(1.0f);
            this.Q.setVisibility(8);
            Ql(true);
            if (!this.M) {
                this.H.l3();
            }
            this.P.setEnableHeader(true);
            this.f50612b2.setVisibility(0);
            this.f50622k.setAlpha(1.0f);
            this.f50619i.p(false);
            this.f50625o.setAlpha(1.0f);
            this.f50656z.setAlpha(1.0f);
        }
        lm();
    }

    public void hk(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) VerificationCodeBottomActivity.class);
        intent.putExtra("VERIFICATION_CODE", str);
        startActivity(intent);
    }

    public void ik(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        WeeklyReportWebActivity.INSTANCE.a(requireContext(), str);
    }

    public void im() {
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.X2();
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void jf(String str) {
        uo.n.x(str);
    }

    public void jk() {
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel == null) {
            return;
        }
        homeMainViewModel.U0();
    }

    @Override // lp.a
    public void k(int i11) {
        this.f64105a.post(new q(i11));
    }

    @Override // lp.a
    public void n1(int i11, nt.g gVar, boolean z11) {
        if (gVar instanceof HomeGroupBean) {
            Wd((HomeGroupBean) gVar, z11);
        } else if (gVar instanceof LocalDeviceBean) {
            Sd((LocalDeviceBean) gVar, z11);
        }
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void nb(@NonNull List<? extends DeviceProvisioneeInfoResult> list) {
        com.tplink.iot.devicefeature.tss.utils.a aVar = com.tplink.iot.devicefeature.tss.utils.a.f39512a;
        aVar.a("Home displayNewProvisioneesView isVisible: " + isVisible() + " state: " + getViewLifecycleOwner().getLifecycle().getCurrentState() + " isResumed: " + isResumed());
        if (!isVisible() || !isResumed()) {
            aVar.a("Home displayNewProvisioneesView failed. Not visible or not resumed.");
            return;
        }
        if (list.isEmpty()) {
            wj();
            return;
        }
        aVar.a("Home displayNewProvisioneesView");
        TSSHomeProvisioneeDevicesFragment tSSHomeProvisioneeDevicesFragment = this.X4;
        if (tSSHomeProvisioneeDevicesFragment != null && tSSHomeProvisioneeDevicesFragment.isVisible()) {
            aVar.a("Home displayNewProvisioneesView visible show directly.");
            this.X4.showSingle(getParentFragmentManager());
            return;
        }
        aVar.a("Home displayNewProvisioneesView show new.");
        TSSHomeProvisioneeDevicesFragment tSSHomeProvisioneeDevicesFragment2 = new TSSHomeProvisioneeDevicesFragment();
        this.X4 = tSSHomeProvisioneeDevicesFragment2;
        tSSHomeProvisioneeDevicesFragment2.Ad(this.W4);
        this.X4.showSingle(getParentFragmentManager());
        this.X4.Cd();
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
        if (mv.a.a()) {
            this.H.t3();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 278) {
            this.H.V0();
        } else if (i11 == 279) {
            lm();
        } else if (i11 != 1001) {
            if (i11 == 2048 && i12 == 1027) {
                com.tplink.libbaseui.base.utils.f0.C(requireActivity(), getString(R.string.home_network_unstable));
            }
        } else if (i12 == -1) {
            String stringExtra = intent.getStringExtra("REGION_CODE");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(this.f50644v3)) {
                r10.d.H0().n1(this.f50644v3, stringExtra);
                this.H.E3(this.f50644v3, this.f50624n4, stringExtra);
            }
        } else if (i12 == 101) {
            this.H.T2();
        }
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (!uk()) {
            return super.onBackPressed();
        }
        fa();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.camera_preview_count /* 2131362821 */:
                if (!uk()) {
                    Intent intent = new Intent(getContext(), (Class<?>) CameraPreviewActivity.class);
                    intent.putExtra(CameraPreviewActivity.INSTANCE.a(), this.f50644v3);
                    intent.addFlags(67108864);
                    startActivity(intent);
                    uo.n.z();
                }
                break;
            case R.id.card_next_event /* 2131362885 */:
                if (!uk() && this.H.p() != null && this.H.p().getId() != null) {
                    NextEventListActivity.gh(getActivity(), this.H.p().getId());
                    uo.n.v();
                    break;
                }
                break;
            case R.id.cl_home_empty_view /* 2131363040 */:
                Pc(SelectCategoryV2Activity.class);
                break;
            case R.id.iv_account_warm_close /* 2131364921 */:
                this.H.q3(true);
                break;
            case R.id.iv_delete_item /* 2131365032 */:
                tg(this.f50618g.o());
                uo.n.B(this.f50618g.o());
                break;
            case R.id.ll_title /* 2131366251 */:
                if (!uk() && !this.H.t2()) {
                    Yl(view);
                    break;
                }
                break;
            case R.id.tv_all_device /* 2131368937 */:
                if (!uk()) {
                    Bj();
                    Pc(HomeAllDevicesActivity.class);
                    uo.n.j();
                }
                break;
            case R.id.tv_device_share /* 2131369183 */:
                ag(this.f50618g.o());
                uo.n.G(this.f50618g.o());
                break;
            case R.id.tv_move_location /* 2131369562 */:
                rd(this.f50618g.o());
                uo.n.A(this.f50618g.o());
                break;
            case R.id.tv_remove_favorite /* 2131369760 */:
                sd(this.f50618g.o());
                uo.n.I(this.f50618g.o());
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_home_toolbar, menu);
        this.f50653y1 = menu.findItem(R.id.action_message);
        this.M1 = menu.findItem(R.id.action_add_more);
        this.V1 = menu.findItem(R.id.action_add_device);
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            Boolean value = homeMainViewModel.E1().getValue();
            um(value != null && value.booleanValue());
            nm(this.H.k1().getValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f50616e = layoutInflater.inflate(R.layout.app_bar_home, viewGroup, false);
        com.tplink.iot.view.quicksetup.base.j.P(getActivity(), this.f50616e.findViewById(R.id.main_toolbar));
        setHasOptionsMenu(true);
        this.H = (HomeMainViewModel) ViewModelProviders.of(this).get(HomeMainViewModel.class);
        this.I = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
        this.L = (AclAuthViewModel) new ViewModelProvider(this).get(AclAuthViewModel.class);
        this.Z4 = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        initView();
        rk();
        qm(getContext());
        pm(w10.c.x(), w10.c.i(), w10.c.j());
        jm();
        Hl();
        ok();
        e70.e.t().d("tapo_pageid_home");
        e70.e.t().i("tapo_pageid_home");
        Fl();
        return this.f50616e;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.B3();
        }
        io.reactivex.disposables.b bVar = this.f50655y4;
        if (bVar != null) {
            bVar.dispose();
        }
        Dialog dialog = this.L4;
        if (dialog != null) {
            dialog.dismiss();
            this.L4 = null;
        }
        AlertDialog alertDialog = this.M4;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.M4 = null;
        }
        AlertDialog alertDialog2 = this.N4;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
            this.N4 = null;
        }
        AlertDialog alertDialog3 = this.O4;
        if (alertDialog3 != null) {
            alertDialog3.dismiss();
            this.O4 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (z11) {
            HomeMainViewModel homeMainViewModel = this.H;
            if (homeMainViewModel != null) {
                homeMainViewModel.X2();
            }
            lj();
            return;
        }
        HomeMainViewModel homeMainViewModel2 = this.H;
        if (homeMainViewModel2 != null) {
            homeMainViewModel2.Y2();
        }
        TSSController tSSController = this.W4;
        if (tSSController != null) {
            tSSController.onResume();
        }
        lm();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (uk()) {
            return super.onOptionsItemSelected(menuItem);
        }
        switch (menuItem.getItemId()) {
            case R.id.action_add_device /* 2131361890 */:
                Pc(SelectCategoryV2Activity.class);
                uo.n.f();
                break;
            case R.id.action_add_group /* 2131361891 */:
                CreateGroupActivity.kh(getContext(), null);
                break;
            case R.id.action_message /* 2131361939 */:
                Pc(NotificationCategoryListActivity.class);
                uo.n.w();
                break;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        HomeMainViewModel homeMainViewModel = this.H;
        if (homeMainViewModel != null) {
            homeMainViewModel.X2();
        }
        lj();
        wj();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!isHidden()) {
            HomeMainViewModel homeMainViewModel = this.H;
            if (homeMainViewModel != null) {
                homeMainViewModel.Y2();
            }
            lm();
        }
        if (this.f50640u4 != null && this.f50651x4 != null && (System.currentTimeMillis() / 1000) - this.f50645v4 < 60) {
            EnumMsgSubscribeType enumMsgSubscribeTypeFromString = EnumMsgSubscribeType.fromString(this.f50651x4);
            if (TPIoTClientManager.Y0(this.f50640u4).getCameraDevice() != null && enumMsgSubscribeTypeFromString == EnumMsgSubscribeType.RING_EVENT) {
                com.tplink.iot.Utils.iot.m.C(requireActivity(), this.f50640u4, false);
                com.tplink.libbaseui.base.utils.f0.j();
                this.f50640u4 = null;
                this.f50651x4 = null;
            }
        }
        this.L.w();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        pj();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.iot.view.quicksetup.base.j.g(getActivity(), this.f50616e.findViewById(R.id.view_status_bar_cover));
    }

    public void qm(Context context) {
        if (context instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) context;
            this.f50651x4 = Jj(mainActivity);
            String strEj = Ej(mainActivity);
            if (strEj != null && this.H != null) {
                io.reactivex.disposables.b bVar = this.f50655y4;
                if (bVar != null) {
                    bVar.dispose();
                }
                lj();
                com.tplink.libbaseui.base.utils.f0.w(getActivity());
                this.f50645v4 = Fj(mainActivity);
                this.f50640u4 = strEj;
                this.f50647w4 = Gj(mainActivity);
            }
            this.T4 = mainActivity.ph();
            this.U4 = mainActivity.rh();
            this.V4 = mainActivity.xh();
            String strNj = Nj(mainActivity);
            if (strNj != null) {
                this.A4 = Rj(mainActivity);
                this.B4 = Tj(mainActivity);
                this.f50657z4 = strNj;
                this.C4 = Oj(mainActivity);
                this.D4 = Qj(mainActivity);
                this.E4 = Pj(mainActivity);
                this.F4 = Sj(mainActivity);
            }
            String strUj = Uj(mainActivity);
            if (strUj != null) {
                this.G4 = strUj;
            }
            String strWj = Wj(mainActivity);
            if (strWj != null) {
                this.H4 = strWj;
                this.J4 = vk(mainActivity);
                this.K4 = wk(mainActivity);
            }
            String strVj = Vj(mainActivity);
            if (strVj != null) {
                this.I4 = strVj;
                this.J4 = vk(mainActivity);
                this.K4 = wk(mainActivity);
            }
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void td(List<String> list) {
        this.f50618g.m(list);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public FamilyInfo ud() {
        return this.H.p();
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void ue() {
        TSSHomeProvisioneeDevicesFragment tSSHomeProvisioneeDevicesFragment = this.X4;
        if (tSSHomeProvisioneeDevicesFragment != null) {
            tSSHomeProvisioneeDevicesFragment.dismissAllowingStateLoss();
        }
    }

    class c implements Observer<Boolean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
        }
    }

    class c0 implements Observer<TCAccountBean> {
        c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
        }
    }

    class g implements Observer<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
        }
    }

    private void oj(boolean z11) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ql(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void rl(Boolean bool) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void Ua(int i11) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void g6(boolean z11) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void pd(List<nt.g> list) {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void u4(boolean z11) {
    }

    class m implements PullToRefreshContainer.f {
        m() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            HomeFragment.this.H.f3();
            qz.d.j();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }

    private void Kl() {
    }

    @Override // com.tplink.iot.devicefeature.tss.view.TSSController.b
    public void d3() {
    }
}
