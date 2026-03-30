package com.tplink.iot.view.cloudvideo;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter;
import com.tplink.iot.adapter.home.HomeMainSpaceItemDecoration;
import com.tplink.iot.cloud.bean.cloudvideo.common.HasVideoTime;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoEvent;
import com.tplink.iot.cloud.bean.cloudvideo.params.CloudVideoShareParam;
import com.tplink.iot.cloud.bean.cloudvideo.result.CloudVideoShareResult;
import com.tplink.iot.dailysummary.util.SummaryManager;
import com.tplink.iot.dailysummary.view.DailySummaryActivity;
import com.tplink.iot.privacypolicy.view.PrivacyPolicyActivity;
import com.tplink.iot.view.cloudvideo.CloudVideoListFragment;
import com.tplink.iot.view.cloudvideo.VideoPlayerFragment;
import com.tplink.iot.view.cloudvideo.filter.CloudVideoFilterDialog;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.model.cloudvideo.CloudVideoItem;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.r;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoV2;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;
import com.tplink.libiotcloud.bean.cloudvideo.EnumVideoEventType;
import com.tplink.libiotcloud.bean.cloudvideo.PartCloudVideoSecure;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import uo.z;
import yf0.l;
import yf0.q;

/* JADX INFO: loaded from: classes5.dex */
public class CloudVideoListFragment extends BaseFragment implements r00.b, r00.c, CloudVideoListAdapter.d, CloudVideoListAdapter.b, CloudVideoListAdapter.c, hz.a, VideoPlayerFragment.i {
    private Boolean A;
    private Boolean B;
    private Boolean H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudVideoViewModel f49560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Calendar f49561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Calendar f49562e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CloudVideoListAdapter f49564g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private VideoPlayerFragment f49566k;

    @BindView
    View mBottomOperationView;

    @BindView
    View mBtnIntoDailySummary;

    @BindView
    View mCloudVideoListEmptyView;

    @BindView
    View mCloudVideoPlayView;

    @BindView
    RecyclerView mCloudVideoRv;

    @BindView
    TextView mDailySummaryCanaryFlag;

    @BindView
    TextView mDailySummaryIntoInfo;

    @BindView
    TextView mDataCurDateTv;

    @BindView
    ImageView mDataIndexBackIv;

    @BindView
    LinearLayout mDateSelectWidget;

    @BindView
    View mDateSelectorView;

    @BindView
    TextView mDateToday;

    @BindView
    ImageView mEditBtn;

    @BindView
    ImageView mNewDailySummaryPoint;

    @BindView
    ImageView mNextIv;

    @BindView
    ImageView mNextMonthIv;

    @BindView
    TPSmartRefreshLayout mRefreshLayout;

    @BindView
    ScrollCalendar mScrollCalendar;

    @BindView
    View mSelectDateTopBar;

    @BindView
    View mShadowView;

    @BindView
    TPCalendarView mTPCalendar;

    @BindView
    View mTPCalendarCover;

    @BindView
    Toolbar mToolbar;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CloudVideoFilterDialog f49567o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ALCameraDevice f49569q;

    @BindView
    ToastTipBarView toastView;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private MenuItem f49573w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f49574x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f49575y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Boolean f49576z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f49563f = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<HasVideoTime> f49565i = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f49568p = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f49570r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f49571s = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f49572v = -1;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (org.apache.commons.lang.b.d(bool)) {
                f0.w(CloudVideoListFragment.this.requireActivity());
            } else {
                f0.j();
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            TSnackbar.y(CloudVideoListFragment.this.requireActivity(), CloudVideoListFragment.this.getString(R.string.general_failed), 3000).O();
        }
    }

    class c implements BottomCloudVideoShareFragment.a {
        c() {
        }

        @Override // com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment.a
        public void a(@NonNull q<? super String, ? super String, ? super Long, pf0.j> qVar, @NonNull l<? super String, pf0.j> lVar) {
            if (CloudVideoListFragment.this.f49560c == null) {
                return;
            }
            CloudVideoListFragment.this.f49560c.s0(false, qVar, lVar);
        }

        @Override // com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment.a
        public void b(@NonNull q<? super String, ? super String, ? super Long, pf0.j> qVar, @NonNull l<? super String, pf0.j> lVar) {
            if (CloudVideoListFragment.this.f49560c == null) {
                return;
            }
            CloudVideoListFragment.this.f49560c.s0(true, qVar, lVar);
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            f0.w(CloudVideoListFragment.this.getActivity());
            CloudVideoListFragment.this.f49560c.C0(CloudVideoListFragment.this.f49568p, CloudVideoListFragment.this.f49564g.C());
        }
    }

    class e implements a7.g {
        e() {
        }

        @Override // a7.g
        public void c(@NonNull x6.f fVar) {
            CloudVideoListFragment.this.If(false);
        }
    }

    class f implements a7.e {
        f() {
        }

        @Override // a7.e
        public void n(@NonNull x6.f fVar) {
            CloudVideoListFragment.this.If(true);
        }
    }

    class g implements Observer<xz.a> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable xz.a aVar) {
            if (aVar == null) {
                CloudVideoListFragment.this.mRefreshLayout.r();
                CloudVideoListFragment.this.mRefreshLayout.m();
                CloudVideoListFragment.this.Bf();
                return;
            }
            if (aVar.b()) {
                CloudVideoListFragment.this.mRefreshLayout.m();
                CloudVideoListFragment.this.tf();
            } else {
                CloudVideoListFragment.this.mRefreshLayout.r();
                CloudVideoListFragment.this.wf();
            }
            if (aVar.a()) {
                CloudVideoListFragment.this.zg(aVar.b());
            }
            CloudVideoListFragment.this.mRefreshLayout.F(!aVar.c());
        }
    }

    class h implements Observer<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            f0.j();
            if (bool == null || !bool.booleanValue()) {
                f0.A(CloudVideoListFragment.this.getActivity(), R.string.operation_failed_try_again);
            } else if (CloudVideoListFragment.this.f49566k == null || !CloudVideoListFragment.this.f49566k.isVisible()) {
                if (CloudVideoListFragment.this.f49564g.G()) {
                    CloudVideoListFragment.this.Lf();
                } else {
                    CloudVideoListFragment.this.f49560c.n2(CloudVideoListFragment.this.f49564g.C());
                    CloudVideoListFragment.this.zg(true);
                }
                if (CloudVideoListFragment.this.f49560c.L0().isEmpty()) {
                    Calendar calendarFe = CloudVideoListFragment.this.fe();
                    if (calendarFe == null) {
                        return;
                    }
                    CloudVideoListFragment.this.f49560c.o2(CloudVideoListFragment.this.f49568p, calendarFe.getTimeInMillis());
                }
            } else {
                CloudVideoListFragment.this.zg(false);
                CloudVideoListFragment.this.f49566k.re();
            }
            CloudVideoListFragment.this.f49564g.Q(0);
            CloudVideoListFragment.this.de(true);
        }
    }

    class i implements Observer<List<HasVideoTime>> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<HasVideoTime> list) {
            if (list != null) {
                CloudVideoListFragment.this.f49565i.clear();
                CloudVideoListFragment.this.f49565i.addAll(list);
                CloudVideoListFragment.this.ve();
            } else {
                f0.C(CloudVideoListFragment.this.getActivity(), CloudVideoListFragment.this.getString(R.string.home_network_unstable));
                CloudVideoListFragment.this.zg(false);
                CloudVideoListFragment.this.mRefreshLayout.r();
            }
        }
    }

    class j implements Observer<List<HasVideoTime>> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<HasVideoTime> list) {
            List<com.tplink.libbaseui.base.widget.calendar.a> listV2 = CloudVideoListFragment.this.f49560c.v2(list, CloudVideoListFragment.this.f49563f);
            if (listV2 == null || listV2.isEmpty()) {
                return;
            }
            CloudVideoListFragment.this.mScrollCalendar.setMarkDays(listV2);
        }
    }

    class k implements Observer<CloudVideoShareResult> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CloudVideoShareResult cloudVideoShareResult) {
            CloudVideoListFragment.this.Sf(cloudVideoShareResult.getShortUrl(), cloudVideoShareResult.getPassword(), cloudVideoShareResult.getExpireTtlSeconds());
        }
    }

    public CloudVideoListFragment() {
        Boolean bool = Boolean.FALSE;
        this.f49575y = bool;
        this.f49576z = bool;
        this.A = bool;
        this.B = bool;
        this.H = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bf() {
        VideoPlayerFragment videoPlayerFragment = this.f49566k;
        if (videoPlayerFragment != null) {
            videoPlayerFragment.Ld();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean De(MenuItem menuItem) {
        enterSelectMode();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Fe(MenuItem menuItem) {
        enterSelectMode();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Ke(MenuItem menuItem) {
        Wf();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(View view) {
        this.f49564g.Q(0);
        de(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(View view) {
        getActivity().finish();
    }

    private void Vf() {
        new TPMaterialDialogV2.Builder(getContext()).j(getResources().getString(R.string.delete_cloud_videos)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_red, new d()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void Wf() {
        if (this.f49567o == null) {
            this.f49567o = new CloudVideoFilterDialog(this.f49568p, new CloudVideoFilterDialog.b() { // from class: yu.n
                @Override // com.tplink.iot.view.cloudvideo.filter.CloudVideoFilterDialog.b
                public final void a(HashSet hashSet) {
                    this.f93471a.Ye(hashSet);
                }
            });
        }
        if (this.f49567o.isAdded() || (this.f49567o.getHost() != null && getChildFragmentManager().findFragmentByTag("CloudVideoFilterDialog") != null)) {
            this.f49567o.dismiss();
        }
        this.f49567o.show(getChildFragmentManager(), "CloudVideoFilterDialog");
    }

    private void Xf() {
        if (this.f49560c.m2()) {
            this.f49560c.B0().H(new df0.g() { // from class: yu.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f93469a.Ze((io.reactivex.disposables.b) obj);
                }
            }).o0(bf0.a.a()).A(new df0.a() { // from class: yu.o
                @Override // df0.a
                public final void run() throws Exception {
                    CloudVideoListFragment.ff();
                }
            }).G(new df0.g() { // from class: yu.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f93472a.jf((Boolean) obj);
                }
            }).E(new df0.g() { // from class: yu.q
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f93473a.nf((Throwable) obj);
                }
            }).L0();
        } else {
            me();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(HashSet hashSet) {
        this.f49560c.p2(hashSet);
        If(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(io.reactivex.disposables.b bVar) throws Exception {
        f0.w(requireActivity());
    }

    private void ag() {
        this.f49560c.O0().observe(this, new g());
        this.f49560c.R0().observe(this, new h());
        this.f49560c.Z0().observe(getViewLifecycleOwner(), new i());
        this.f49560c.b1().observe(getViewLifecycleOwner(), new j());
        this.f49560c.W0().observe(getViewLifecycleOwner(), new Observer() { // from class: yu.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f93476a.qf((HashSet) obj);
            }
        });
        this.f49560c.N0().observe(getViewLifecycleOwner(), new k());
        this.f49560c.a1().observe(getViewLifecycleOwner(), new a());
        this.f49560c.p1().observe(requireActivity(), new b());
    }

    private void bg(boolean z11) {
        ImageView imageView = this.mNextMonthIv;
        if (imageView == null || this.mNextIv == null) {
            return;
        }
        if (z11) {
            sg(this.f49561d);
        } else {
            imageView.setEnabled(false);
            this.mNextMonthIv.setAlpha(0.4f);
        }
        this.mNextIv.setEnabled(z11);
        this.mNextIv.setAlpha(z11 ? 1.0f : 0.4f);
    }

    private void ce(CloudVideoItem cloudVideoItem) {
        if (this.f49566k == null) {
            VideoPlayerFragment videoPlayerFragment = (VideoPlayerFragment) Fragment.instantiate(getActivity(), VideoPlayerFragment.class.getName());
            this.f49566k = videoPlayerFragment;
            videoPlayerFragment.Le(this);
            Bundle bundle = new Bundle();
            bundle.putString("cloud_video_device_id", this.f49568p);
            ALCameraDevice aLCameraDevice = this.f49569q;
            if (aLCameraDevice != null) {
                bundle.putSerializable("cloud_video_device", aLCameraDevice);
            }
            bundle.putBoolean("cloud_video_open_from_me", this.f49570r);
            this.f49566k.setArguments(bundle);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        if (!this.f49566k.isAdded()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.pop_down_in, R.anim.pop_down_out);
            VideoPlayerFragment videoPlayerFragment2 = this.f49566k;
            fragmentTransactionBeginTransaction.add(R.id.cloud_video_play_layout, videoPlayerFragment2, videoPlayerFragment2.getClass().getName());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (this.f49566k.isVisible()) {
            this.f49566k.ve(cloudVideoItem);
        } else {
            this.f49566k.Ve(cloudVideoItem);
        }
        this.f49564g.U(cloudVideoItem.getCloudVideo().getUuid());
        this.f49566k.Ke(this.f49564g.x());
        this.f49566k.Ye(cloudVideoItem.getCloudVideo().getUuid());
        this.mToolbar.setAlpha(0.0f);
        this.mCloudVideoPlayView.setVisibility(0);
        this.mBtnIntoDailySummary.setVisibility(8);
        new Handler().postDelayed(new Runnable() { // from class: yu.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f93477a.xe();
            }
        }, 100L);
    }

    private void cg() {
        if (this.mDateSelectorView.getVisibility() == 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(this.f49563f));
            this.mDataCurDateTv.setText(simpleDateFormat.format(this.f49561d.getTime()));
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        calendar.setTimeInMillis(a0.d());
        boolean zJ = a0.j(calendar, this.f49561d);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        this.mDataCurDateTv.setText(zJ ? getString(R.string.play_back_today) : simpleDateFormat2.format(this.f49561d.getTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(boolean z11) {
        View view = this.mTPCalendarCover;
        if (view != null) {
            view.setVisibility(z11 ? 8 : 0);
        }
    }

    private void dg(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        calendar2.setTimeInMillis(a0.d());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        this.mDataCurDateTv.setText(simpleDateFormat.format(calendar.getTime()));
        sg(this.f49562e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Calendar fe() {
        if (this.f49561d == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        calendar.set(1, this.f49561d.get(1));
        calendar.set(2, this.f49561d.get(2));
        calendar.set(5, this.f49561d.get(5));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ff() throws Exception {
        if (f0.o()) {
            f0.j();
        }
    }

    private void initView() {
        if (getActivity() != null) {
            ((BaseActivity) getActivity()).setSupportActionBar(this.mToolbar);
        }
        this.f49574x = n00.a.d(getActivity());
        this.mToolbar.setTitle(getString(R.string.cloud_videos));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        gridLayoutManager.setOrientation(1);
        this.mCloudVideoRv.setLayoutManager(gridLayoutManager);
        this.mCloudVideoRv.addItemDecoration(new HomeMainSpaceItemDecoration(getActivity(), 4));
        xe();
        CloudVideoListAdapter cloudVideoListAdapter = new CloudVideoListAdapter(getActivity(), false);
        this.f49564g = cloudVideoListAdapter;
        this.mCloudVideoRv.setAdapter(cloudVideoListAdapter);
        this.f49564g.P(this);
        this.f49564g.R(this);
        this.f49564g.T(this);
        this.mRefreshLayout.R(new SmartRefreshHeader(getContext()));
        this.mRefreshLayout.P(new SmartRefreshFooter(getContext()));
        this.mRefreshLayout.H(true);
        this.mRefreshLayout.F(false);
        this.mRefreshLayout.G(false);
        this.mRefreshLayout.O(new e());
        this.mRefreshLayout.M(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jf(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            me();
        } else {
            qb0.a.e("CheckSupportDailySummary: summaryInit = false");
            f0.A(requireActivity(), R.string.operation_failed_try_again);
        }
    }

    private void le() {
        this.f49560c.Y0(this.f49568p);
    }

    private void me() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DailySummaryActivity.INSTANCE.a(activity, this.f49560c.F0());
    }

    private void ne(boolean z11) {
        if (z11) {
            this.f49561d.add(5, 1);
        } else {
            this.f49561d.add(5, -1);
        }
        this.mScrollCalendar.setSelectedDay(new com.tplink.libbaseui.base.widget.calendar.a(this.f49561d.get(1), this.f49561d.get(2) + 1, this.f49561d.get(5)));
        cg();
        sg(this.f49561d);
        Ff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nf(Throwable th2) throws Exception {
        f0.A(requireActivity(), R.string.operation_failed_try_again);
        qb0.a.e("checkSupportDailySummaryBeforeInto failed: " + th2.getMessage());
    }

    private void ng(boolean z11) {
        this.mEditBtn.setEnabled(z11);
        this.mEditBtn.setAlpha(z11 ? 1.0f : 0.4f);
    }

    private void pe(boolean z11) {
        if (z11) {
            this.f49562e.add(2, 1);
        } else {
            this.f49562e.add(2, -1);
        }
        this.mScrollCalendar.setSelectMonth(new com.tplink.libbaseui.base.widget.calendar.a(this.f49562e.get(1), this.f49562e.get(2) + 1, 1));
        dg(this.f49562e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qf(HashSet hashSet) {
        MenuItem menuItem = this.f49573w;
        if (menuItem != null) {
            menuItem.setIcon((hashSet == null || hashSet.isEmpty()) ? R.mipmap.memory_filter : R.mipmap.nav_blue_filter);
        }
    }

    private void re() {
        PrivacyPolicyActivity.INSTANCE.b(this, "privacy_for_daily_summary");
    }

    private void sg(Calendar calendar) {
        if (calendar == null) {
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        calendar2.setTimeInMillis(this.f49572v);
        boolean zM = this.mDateSelectorView.getVisibility() == 0 ? a0.m(calendar2, calendar) : a0.u(calendar2, calendar);
        this.mNextMonthIv.setEnabled(!zM);
        this.mNextMonthIv.setAlpha(zM ? 0.4f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tf() {
        VideoPlayerFragment videoPlayerFragment = this.f49566k;
        if (videoPlayerFragment != null) {
            videoPlayerFragment.Ed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        String strM1 = this.f49560c.m1();
        this.f49563f = strM1;
        if (TextUtils.isEmpty(strM1)) {
            this.f49563f = TimeZone.getDefault().getID();
            qb0.a.d("CloudVideoListFragment", "initCalendar DeviceTimezone is empty use phone timezone:" + this.f49563f);
        }
        this.mTPCalendar.setTimeZone(this.f49563f);
        this.mTPCalendar.setOnDateSelectListener(this);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        if (this.f49565i.isEmpty() || this.f49565i.get(0) == null || this.f49565i.get(0).getUtcTime() <= System.currentTimeMillis()) {
            calendar.setTimeInMillis(System.currentTimeMillis());
        } else {
            calendar.setTimeInMillis(this.f49565i.get(0).getUtcTime());
        }
        this.f49572v = calendar.getTimeInMillis();
        this.mScrollCalendar.setCurrentDate(new com.tplink.libbaseui.base.widget.calendar.a(calendar.get(1), calendar.get(2) + 1, calendar.get(5)));
        this.mScrollCalendar.setIgnoreLastDay(false);
        this.mScrollCalendar.d(calendar);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        calendar2.setTimeInMillis(System.currentTimeMillis());
        long j11 = this.f49571s;
        if (j11 != -1) {
            calendar2.setTimeInMillis(j11);
            this.mTPCalendar.l(this.f49571s, false);
        }
        qb0.a.d("CloudVideoListFragment", "initCalendar getDeviceTimezone:" + this.f49563f + " getCurrentTime:" + calendar2.getTimeInMillis());
        lg(calendar2.get(1), calendar2.get(2), calendar2.get(5));
        Calendar calendar3 = Calendar.getInstance();
        this.f49562e = calendar3;
        calendar3.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        this.f49562e.setTimeInMillis(System.currentTimeMillis());
        long j12 = this.f49571s;
        if (j12 != -1) {
            this.f49562e.setTimeInMillis(j12);
        }
        sg(this.f49562e);
        this.mScrollCalendar.setMonthDateClickListener(this);
        this.mScrollCalendar.setOnMonthSelectedListener(this);
        this.mSelectDateTopBar.setClickable(true);
        this.mSelectDateTopBar.setAlpha(1.0f);
        List<com.tplink.libbaseui.base.widget.calendar.a> listV2 = this.f49560c.v2(this.f49565i, this.f49563f);
        if (listV2 != null && !listV2.isEmpty()) {
            this.mScrollCalendar.setMarkDays(listV2);
            this.mTPCalendar.setMarkedDate(listV2);
        }
        Ff();
    }

    private void vg(boolean z11) {
        int i11 = R.color.common_iot_dark_black;
        if (z11) {
            this.mDateSelectorView.setVisibility(0);
            this.mDataIndexBackIv.setVisibility(0);
            this.mEditBtn.setVisibility(8);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
            calendar.setTimeInMillis(a0.d());
            this.mDateToday.setVisibility(a0.j(calendar, this.f49561d) ? 8 : 0);
            FragmentActivity activity = getActivity();
            VideoPlayerFragment videoPlayerFragment = this.f49566k;
            if (videoPlayerFragment == null || !videoPlayerFragment.isVisible()) {
                i11 = R.color.dialog_background_black;
            }
            com.tplink.iot.view.quicksetup.base.j.l0(activity, i11);
        } else {
            this.mDateSelectorView.setVisibility(8);
            this.mDataIndexBackIv.setVisibility(8);
            this.mEditBtn.setVisibility(0);
            this.mDateToday.setVisibility(8);
            FragmentActivity activity2 = getActivity();
            VideoPlayerFragment videoPlayerFragment2 = this.f49566k;
            if (videoPlayerFragment2 == null || !videoPlayerFragment2.isVisible()) {
                i11 = R.color.pure_white;
            }
            com.tplink.iot.view.quicksetup.base.j.l0(activity2, i11);
        }
        cg();
        sg(this.f49561d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wf() {
        VideoPlayerFragment videoPlayerFragment = this.f49566k;
        if (videoPlayerFragment != null) {
            videoPlayerFragment.Gd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: yg, reason: merged with bridge method [inline-methods] */
    public void xe() {
        if (this.mCloudVideoPlayView != null) {
            getActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zg(boolean z11) {
        VideoPlayerFragment videoPlayerFragment;
        this.f49564g.M(this.f49560c.L0());
        if (this.f49564g.E() == 0) {
            this.mCloudVideoListEmptyView.setVisibility(0);
            this.mRefreshLayout.F(false);
            this.mCloudVideoRv.setVisibility(8);
        } else {
            this.mCloudVideoListEmptyView.setVisibility(8);
            this.mRefreshLayout.F(true);
            this.mCloudVideoRv.setVisibility(0);
            if (!z11) {
                this.mCloudVideoRv.scrollToPosition(0);
            }
        }
        if (this.mCloudVideoPlayView.getVisibility() == 0 && (videoPlayerFragment = this.f49566k) != null) {
            videoPlayerFragment.Ke(this.f49560c.L0());
        }
        xe();
        ng(this.f49564g.E() > 0);
    }

    @Override // com.tplink.iot.view.cloudvideo.VideoPlayerFragment.i
    public void B9() {
        Wf();
    }

    @Override // hz.a
    public void Ee(int i11, int i12, int i13) {
        Calendar calendar = this.f49561d;
        if (calendar != null && calendar.get(1) == i11 && this.f49561d.get(2) == i12 && this.f49561d.get(5) == i13) {
            return;
        }
        lg(i11, i12, i13);
        TPCalendarView tPCalendarView = this.mTPCalendar;
        if (tPCalendarView != null) {
            tPCalendarView.k(i11, i12, i13, true);
        }
        VideoPlayerFragment videoPlayerFragment = this.f49566k;
        if (videoPlayerFragment != null) {
            videoPlayerFragment.Ff(i11, i12, i13);
        }
        if (this.mRefreshLayout.getState() == RefreshState.None) {
            Ff();
            return;
        }
        if (this.mRefreshLayout.z()) {
            this.mRefreshLayout.m();
        }
        If(false);
    }

    public void Ff() {
        if (this.mRefreshLayout != null) {
            this.mCloudVideoRv.setVisibility(8);
            this.mCloudVideoListEmptyView.setVisibility(8);
            this.mRefreshLayout.j();
        }
    }

    @Override // com.tplink.iot.view.cloudvideo.VideoPlayerFragment.i
    public void I0() {
        enterSelectMode();
    }

    public void If(boolean z11) {
        Calendar calendarFe;
        if (TextUtils.isEmpty(this.f49568p) || (calendarFe = fe()) == null) {
            return;
        }
        ng(false);
        long timeInMillis = calendarFe.getTimeInMillis();
        qb0.a.d("CloudVideoListFragment", "refreshVideoList startTime = " + timeInMillis + "   mTimeZoneStr = " + this.f49563f);
        String strH = y.h(timeInMillis, this.f49563f);
        String strH2 = y.h(86400000 + timeInMillis, this.f49563f);
        if (this.f49574x) {
            strH = n00.a.a(strH);
            strH2 = n00.a.a(strH2);
        }
        String str = strH;
        String str2 = strH2;
        qb0.a.d("CloudVideoListFragment", "refreshVideoList startTimeStr = " + str + "   endTimeStr = " + str2);
        if (z11) {
            this.f49560c.k2(this.f49568p, str, str2, false);
        } else {
            this.f49560c.o1(this.f49568p, str, str2, timeInMillis);
        }
    }

    public void Lf() {
        Calendar calendarFe;
        if (TextUtils.isEmpty(this.f49568p) || (calendarFe = fe()) == null) {
            return;
        }
        ng(false);
        long timeInMillis = calendarFe.getTimeInMillis();
        qb0.a.d("CloudVideoListFragment", "refreshVideoList startTime = " + timeInMillis + "   mTimeZoneStr = " + this.f49563f);
        String strH = y.h(timeInMillis, this.f49563f);
        String strH2 = y.h(timeInMillis + 86400000, this.f49563f);
        if (this.f49574x) {
            strH = n00.a.a(strH);
            strH2 = n00.a.a(strH2);
        }
        qb0.a.d("CloudVideoListFragment", "refreshVideoList startTimeStr = " + strH + "   endTimeStr = " + strH2);
        this.f49560c.k2(this.f49568p, strH, strH2, true);
    }

    public void Pf() {
        if (this.f49566k != null) {
            this.mToolbar.setAlpha(1.0f);
            FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.f49566k);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.f49566k = null;
        }
        this.mCloudVideoPlayView.setVisibility(8);
        this.mBtnIntoDailySummary.setVisibility(this.f49575y.booleanValue() ? 0 : 8);
        this.f49564g.U("");
        xe();
    }

    protected void Sf(String str, String str2, long j11) {
        BottomCloudVideoShareFragment bottomCloudVideoShareFragmentUd = BottomCloudVideoShareFragment.ud(str, str2, Long.valueOf(j11), false);
        if (bottomCloudVideoShareFragmentUd != null) {
            bottomCloudVideoShareFragmentUd.Ad(new c());
            bottomCloudVideoShareFragmentUd.show(getChildFragmentManager(), BottomCloudVideoShareFragment.INSTANCE.e());
        }
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.d
    public void V5() {
        CloudVideoViewModel cloudVideoViewModel = this.f49560c;
        if (cloudVideoViewModel != null) {
            cloudVideoViewModel.B2(this.f49568p);
        }
    }

    @Override // r00.b
    public void Xd(int i11, int i12, int i13) {
        vg(false);
        Calendar calendar = this.f49561d;
        if (calendar != null && calendar.get(1) == i11 && this.f49561d.get(2) == i12 && this.f49561d.get(5) == i13) {
            return;
        }
        lg(i11, i12, i13);
        sg(this.f49561d);
        if (this.mRefreshLayout.getState() != RefreshState.None) {
            If(false);
        } else {
            Ff();
        }
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.c
    public void ab(int i11) {
        if (i11 == 0) {
            this.mToolbar.setTitle(getResources().getString(R.string.select_videos));
            this.mEditBtn.setAlpha(this.f49564g.z() == 1 ? 0.4f : 1.0f);
        } else {
            this.mEditBtn.setAlpha(1.0f);
            if (i11 == 1) {
                this.mToolbar.setTitle(getResources().getString(R.string.select_videos_count, Integer.valueOf(i11)));
            } else {
                this.mToolbar.setTitle(getResources().getString(R.string.select_videos_counts, Integer.valueOf(i11)));
            }
        }
        getActivity().invalidateOptionsMenu();
    }

    @OnClick
    void dateCurDate() {
        if (this.f49564g.z() == 1 || this.f49561d == null || this.mDateSelectorView.getVisibility() != 8) {
            return;
        }
        vg(true);
    }

    @OnClick
    void dateMoveBackward() {
        if (this.f49564g.z() == 1 || this.f49561d == null) {
            return;
        }
        if (this.mDateSelectorView.getVisibility() == 0) {
            pe(false);
        } else {
            ne(false);
        }
    }

    @OnClick
    void dateMoveForward() {
        if (this.f49564g.z() == 1 || this.f49561d == null) {
            return;
        }
        if (this.mDateSelectorView.getVisibility() == 0) {
            pe(true);
        } else {
            ne(true);
        }
    }

    @OnClick
    void dateToday() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        if (!a0.j(calendar, this.f49561d)) {
            Ff();
        }
        Calendar calendar2 = Calendar.getInstance();
        this.f49561d = calendar2;
        calendar2.setTimeInMillis(System.currentTimeMillis());
        this.f49561d.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        lg(this.f49561d.get(1), this.f49561d.get(2), this.f49561d.get(5));
        this.mScrollCalendar.setSelectMonth(new com.tplink.libbaseui.base.widget.calendar.a(this.f49561d.get(1), this.f49561d.get(2) + 1, this.f49561d.get(5)));
        this.f49562e.setTimeInMillis(this.f49561d.getTimeInMillis());
        sg(this.f49562e);
        vg(false);
    }

    @OnClick
    void enterSelectMode() {
        if (this.f49564g.z() != 0) {
            if (this.f49564g.D() == 0) {
                return;
            }
            Vf();
        } else if (this.f49564g.E() > 0) {
            this.f49564g.Q(1);
            de(false);
        }
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.b
    public void f3(int i11) {
        if (i11 == 1) {
            this.mBottomOperationView.setVisibility(0);
            this.mToolbar.setTitle("");
            this.mToolbar.setNavigationIcon(R.mipmap.close);
            this.mToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yu.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f93474a.Le(view);
                }
            });
            this.mEditBtn.setImageDrawable(ContextCompat.getDrawable(requireActivity(), R.mipmap.ic_delete_20));
            bg(false);
            this.mRefreshLayout.H(false);
            View view = this.mCloudVideoPlayView;
            if (view != null && view.isShown()) {
                Pf();
            }
        } else {
            this.mBottomOperationView.setVisibility(8);
            this.mToolbar.setTitle(getString(R.string.cloud_videos));
            this.mToolbar.setNavigationIcon(2131233293);
            this.mToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: yu.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f93475a.Ve(view2);
                }
            });
            this.mEditBtn.setImageDrawable(ContextCompat.getDrawable(requireActivity(), R.mipmap.ic_edit));
            bg(true);
            this.mRefreshLayout.H(true);
        }
        xe();
    }

    @Override // com.tplink.iot.adapter.cloudvideo.CloudVideoListAdapter.d
    public void g8(CloudVideoItem cloudVideoItem) {
        if (cloudVideoItem.getType() != 0) {
            if (cloudVideoItem.isHasVideo()) {
                ce(cloudVideoItem);
                return;
            } else {
                f0.C(getActivity(), getString(R.string.video_can_not_play_remind));
                return;
            }
        }
        if (this.f49564g.z() == 1) {
            return;
        }
        z.s();
        BillingActivity.fh(getActivity(), v.k(this.f49568p, m.r(ac0.a.h(this.f49568p))));
    }

    @OnClick
    void handleClickDailySummaryBtn() {
        if (getActivity() == null) {
            return;
        }
        if (this.f49564g.z() == 1) {
            this.f49564g.Q(0);
            de(true);
        }
        if (this.A.booleanValue()) {
            FirmwareSlideActivity.Bh(getActivity(), "daily summary");
            return;
        }
        if (!org.apache.commons.lang.b.d(SummaryManager.f24937a.g(this.f49568p))) {
            me();
        } else if (this.f49560c.D2()) {
            Xf();
        } else {
            re();
        }
    }

    @OnClick
    void hideDateSelector() {
        vg(false);
        Calendar calendar = this.f49561d;
        if (calendar != null) {
            lg(calendar.get(1), this.f49561d.get(2), this.f49561d.get(5));
            this.mScrollCalendar.setSelectMonth(new com.tplink.libbaseui.base.widget.calendar.a(this.f49561d.get(1), this.f49561d.get(2) + 1, this.f49561d.get(5)));
            this.f49562e.setTimeInMillis(this.f49561d.getTimeInMillis());
            sg(this.f49562e);
        }
    }

    public Calendar je() {
        return this.f49561d;
    }

    public void lg(int i11, int i12, int i13) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateCurrentSelectDate:");
        sb2.append(i11);
        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        int i14 = i12 + 1;
        sb2.append(i14);
        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        sb2.append(i13);
        qb0.a.d("CloudVideoListFragment", sb2.toString());
        if (this.f49561d == null) {
            Calendar calendar = Calendar.getInstance();
            this.f49561d = calendar;
            calendar.setTimeZone(TimeZone.getTimeZone(this.f49563f));
        }
        this.f49561d.set(1, i11);
        this.f49561d.set(2, i12);
        this.f49561d.set(5, i13);
        this.mScrollCalendar.setSelectedDay(new com.tplink.libbaseui.base.widget.calendar.a(i11, i14, i13));
        cg();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f49560c = (CloudVideoViewModel) ViewModelProviders.of(getActivity()).get(CloudVideoViewModel.class);
        if (getArguments() != null) {
            String string = getArguments().getString("cloud_video_device_id");
            this.f49568p = string;
            if (this.f49564g != null && !TextUtils.isEmpty(string)) {
                this.f49564g.O(ac0.a.h(this.f49568p));
            }
            this.f49569q = (ALCameraDevice) getArguments().getSerializable("cloud_video_device");
            this.f49570r = getArguments().getBoolean("cloud_video_open_from_me");
            String string2 = getArguments().getString("cloud_video_m3u8");
            String string3 = getArguments().getString("cloud_video_uri");
            String string4 = getArguments().getString("cloud_video_uuid");
            String string5 = getArguments().getString("cloud_video_event_local_time");
            long j11 = getArguments().getLong("cloud_video_duration", -1L);
            this.f49571s = getArguments().getLong("cloud_video_timestamp", -1L);
            String string6 = getArguments().getString("cloud_video_encrypt", null);
            String string7 = getArguments().getString("cloud_video_encrypt_key", null);
            String string8 = getArguments().getString("cloud_video_encrypt_key_uri", null);
            if (string2 != null && string3 != null) {
                CloudVideoV2 cloudVideoV2 = new CloudVideoV2();
                cloudVideoV2.setUuid(string4);
                if (string5 != null) {
                    cloudVideoV2.setEventLocalTime(string5);
                }
                PartCloudVideoSecure partCloudVideoSecure = new PartCloudVideoSecure();
                partCloudVideoSecure.setM3u8(string2);
                partCloudVideoSecure.setUri(string3);
                if (j11 != -1) {
                    partCloudVideoSecure.setDuration(j11);
                }
                long j12 = this.f49571s;
                if (j12 != -1) {
                    partCloudVideoSecure.setStartTimestamp(j12);
                }
                partCloudVideoSecure.setEncryptionMethod(string6);
                DecryptionInfo decryptionInfo = new DecryptionInfo();
                decryptionInfo.setKey(string7);
                decryptionInfo.setKeyUri(string8);
                partCloudVideoSecure.setDecryptionInfo(decryptionInfo);
                cloudVideoV2.setPartCloudVideos(Collections.singletonList(partCloudVideoSecure));
                ce(new CloudVideoItem(cloudVideoV2, 1));
            }
        }
        ag();
        le();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 1345) {
            Ff();
            r.a().b();
        } else if (i11 != 2048) {
            super.onActivityResult(i11, i12, intent);
        } else if (i12 == 1024) {
            this.f49560c.z2();
        } else if (i12 == 1027) {
            f0.C(requireActivity(), getString(R.string.home_network_unstable));
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (this.f49564g.z() == 1) {
            this.f49564g.Q(0);
            de(true);
        } else if (this.mDateSelectorView.getVisibility() == 0) {
            vg(false);
        } else {
            getActivity().finish();
        }
        return true;
    }

    @OnClick
    void onClickDelete() {
        Vf();
    }

    @OnClick
    void onClickShare() {
        if (this.f49568p == null) {
            return;
        }
        List<CloudVideoItem> listC = this.f49564g.C();
        if (listC.size() > 5) {
            this.toastView.setMessage(getString(R.string.cloud_video_shared_up_to_limit, 5));
            this.toastView.f(3000);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudVideoItem> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(new CloudVideoEvent(it.next().getCloudVideo().getUuid(), this.f49568p, 1));
        }
        CloudVideoShareParam cloudVideoShareParam = new CloudVideoShareParam();
        cloudVideoShareParam.setEvents(arrayList);
        cloudVideoShareParam.setPassword("");
        this.f49560c.q2(cloudVideoShareParam);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            this.mCloudVideoRv.setVisibility(8);
        } else {
            this.mCloudVideoRv.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        getActivity().getMenuInflater().inflate(R.menu.menu_cloud_video_list, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.menu_select);
        this.f49573w = menu.findItem(R.id.menu_filter);
        MenuItem menuItemFindItem2 = menu.findItem(R.id.menu_delete);
        MenuItem menuItemFindItem3 = menu.findItem(R.id.menu_edit);
        if (this.f49564g.z() == 1) {
            this.f49573w.setVisible(false);
            menuItemFindItem2.setVisible(this.f49564g.D() > 0);
            menuItemFindItem3.setVisible(false);
            menuItemFindItem.setVisible(true);
            if (this.f49564g.G()) {
                menuItemFindItem.setIcon(R.mipmap.photo_selected);
            } else {
                menuItemFindItem.setIcon(R.mipmap.photo_unselected);
            }
        } else {
            this.f49573w.setVisible(true);
            CloudVideoViewModel cloudVideoViewModel = this.f49560c;
            if (cloudVideoViewModel != null) {
                HashSet<EnumVideoEventType> hashSetQ0 = cloudVideoViewModel.Q0();
                this.f49573w.setIcon((hashSetQ0 == null || hashSetQ0.isEmpty()) ? R.mipmap.memory_filter : R.mipmap.nav_blue_filter);
            }
            menuItemFindItem2.setVisible(false);
            menuItemFindItem3.setVisible(true);
            menuItemFindItem.setVisible(false);
            this.mToolbar.setTitle(getString(R.string.cloud_videos));
        }
        menuItemFindItem3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: yu.v
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f93478a.De(menuItem);
            }
        });
        menuItemFindItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: yu.w
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f93479a.Fe(menuItem);
            }
        });
        this.f49573w.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: yu.m
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f93470a.Ke(menuItem);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.cloud_video_fragment, viewGroup, false);
        setHasOptionsMenu(true);
        ButterKnife.b(this, viewInflate);
        initView();
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        CloudVideoFilterDialog cloudVideoFilterDialog = this.f49567o;
        if (cloudVideoFilterDialog != null) {
            cloudVideoFilterDialog.dismissAllowingStateLoss();
        }
        if (f0.o() && (f0.n() instanceof CloudVideoListActivity)) {
            f0.j();
        }
        super.onDestroyView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_select) {
            if (this.f49564g.G()) {
                this.f49564g.w();
                menuItem.setIcon(R.mipmap.photo_unselected);
            } else {
                this.f49564g.L();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void tg(String str) {
        CloudVideoListAdapter cloudVideoListAdapter = this.f49564g;
        if (cloudVideoListAdapter != null) {
            cloudVideoListAdapter.U(str);
        }
        this.mBtnIntoDailySummary.setVisibility(8);
    }

    @Override // r00.c
    public void u8(com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar == null) {
            return;
        }
        com.tplink.libbaseui.base.widget.calendar.a aVar2 = new com.tplink.libbaseui.base.widget.calendar.a(this.f49562e.get(1), this.f49562e.get(2) + 1, this.f49562e.get(5));
        if (aVar.b(aVar2) > 0) {
            this.f49562e.add(2, 1);
        } else if (aVar.b(aVar2) < 0) {
            this.f49562e.add(2, -1);
        }
        this.mScrollCalendar.setSelectMonth(aVar);
        dg(this.f49562e);
    }
}
