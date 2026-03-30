package com.tplink.iot.robot.tab;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.databinding.FragmentRobotBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.robot.tab.RobotAddDeviceActivity;
import com.tplink.iot.robot.tab.RobotDetailFragment;
import com.tplink.iot.robot.tab.adapter.RobotBannerAdapter;
import com.tplink.iot.robot.tab.banner.Banner;
import com.tplink.iot.robot.tab.banner.indicator.CircleIndicator;
import com.tplink.iot.robot.widget.CircleIndicatorView;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import lu.BannerModel;
import org.libpag.PAGView;

/* JADX INFO: compiled from: RobotFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0014J\b\u0010\r\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000eJ\b\u0010\u0015\u001a\u00020\u0004H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\nH\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R!\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotFragment;", "Lcom/tplink/iot/robot/tab/RobotBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotBinding;", "Lcom/tplink/iot/robot/tab/RobotTabViewModel;", "Lpf0/j;", "Dd", "Ld", "Zc", "Landroid/content/Intent;", "intent", "", "Tc", "cd", "kd", "", "getLayoutId", "Landroid/view/View;", "v", "onClick", "resId", "Gd", "onResume", "onPause", "hidden", "onHiddenChanged", "Lcom/tplink/iot/robot/tab/RobotTabAdapter;", "i", "Lcom/tplink/iot/robot/tab/RobotTabAdapter;", "tabAdapter", "Lcom/tplink/iot/robot/tab/adapter/RobotBannerAdapter;", "k", "Lcom/tplink/iot/robot/tab/adapter/RobotBannerAdapter;", "bannerAdapter", "", "o", "Ljava/lang/String;", "targetDeviceIdMD5", "p", "Landroid/view/View;", "viewEmpty", "", "Llu/a;", "q", "Lpf0/f;", "Cd", "()Ljava/util/List;", "bannerList", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotFragment extends RobotBaseFragment<FragmentRobotBinding, RobotTabViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotTabAdapter tabAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotBannerAdapter bannerAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String targetDeviceIdMD5;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private View viewEmpty;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f bannerList;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f48702r = new LinkedHashMap();

    /* JADX INFO: compiled from: RobotFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/robot/tab/RobotFragment$a", "Lpu/a;", "Llu/a;", "data", "", "position", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements pu.a<BannerModel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Banner<BannerModel, RobotBannerAdapter> f48703a;

        a(Banner<BannerModel, RobotBannerAdapter> banner) {
            this.f48703a = banner;
        }

        @Override // pu.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(BannerModel data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            WssAmazonInstrWebActivity.mh(this.f48703a.getContext(), data.getUrl());
        }
    }

    public RobotFragment() {
        super(RobotTabViewModel.class);
        this.targetDeviceIdMD5 = "";
        this.bannerList = kotlin.b.b(new yf0.a<List<? extends BannerModel>>() { // from class: com.tplink.iot.robot.tab.RobotFragment$bannerList$2
            @Override // yf0.a
            public final List<? extends BannerModel> invoke() {
                return kotlin.collections.r.l(new BannerModel(R.mipmap.vac_hyper_suction_thorough_clean, "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo"), new BannerModel(R.mipmap.vac_auto_empty, "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo"), new BannerModel(R.mipmap.vac_customizable_cleaning, "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo"), new BannerModel(R.mipmap.vac_vacuum_and_mop_combo, "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo"), new BannerModel(R.mipmap.vac_strongly_quiet, "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo"));
            }
        });
    }

    private final List<BannerModel> Cd() {
        return (List) this.bannerList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd() {
        TextView textView;
        PAGView pAGView;
        if (Uc().f34020g.isInflated()) {
            return;
        }
        ViewStub viewStub = Uc().f34020g.getViewStub();
        RobotBannerAdapter robotBannerAdapter = null;
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        this.viewEmpty = viewInflate;
        final Group group = viewInflate != null ? (Group) viewInflate.findViewById(R.id.group_banner) : null;
        View view = this.viewEmpty;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.layout_delete) : null;
        View view2 = this.viewEmpty;
        Banner banner = view2 != null ? (Banner) view2.findViewById(R.id.view_banner) : null;
        View view3 = this.viewEmpty;
        CircleIndicator circleIndicator = view3 != null ? (CircleIndicator) view3.findViewById(R.id.banner_circle_indicator) : null;
        if (group != null) {
            group.setVisibility(8);
        }
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.w0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    RobotFragment.Ed(group, view4);
                }
            });
        }
        if (banner != null) {
            Context context = banner.getContext();
            kotlin.jvm.internal.j.g(context, "context");
            RobotBannerAdapter robotBannerAdapter2 = new RobotBannerAdapter(context, Cd());
            this.bannerAdapter = robotBannerAdapter2;
            robotBannerAdapter2.s(new a(banner));
            RobotBannerAdapter robotBannerAdapter3 = this.bannerAdapter;
            if (robotBannerAdapter3 == null) {
                kotlin.jvm.internal.j.y("bannerAdapter");
            } else {
                robotBannerAdapter = robotBannerAdapter3;
            }
            banner.s(robotBannerAdapter);
            banner.p(true);
            banner.I(2000L);
            if (circleIndicator != null) {
                banner.v(circleIndicator, false);
            }
        }
        View view4 = this.viewEmpty;
        if (view4 != null && (pAGView = (PAGView) view4.findViewById(R.id.pag_robot)) != null) {
            PAGViewFeature.Companion.d(PAGViewFeature.INSTANCE, this, pAGView, du.a.b(), null, 8, null);
        }
        View view5 = this.viewEmpty;
        if (view5 == null || (textView = (TextView) view5.findViewById(R.id.tv_add_device)) == null) {
            return;
        }
        textView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(Group group, View view) {
        if (group == null) {
            return;
        }
        group.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld() {
        RobotTabAdapter robotTabAdapter = this.tabAdapter;
        if (robotTabAdapter != null) {
            if (robotTabAdapter == null) {
                kotlin.jvm.internal.j.y("tabAdapter");
                robotTabAdapter = null;
            }
            List<RobotDetailFragment> listM = robotTabAdapter.m();
            List<RobotDetailFragment> list = listM;
            if (list == null || list.isEmpty()) {
                return;
            }
            int size = listM.size();
            for (final int i11 = 0; i11 < size; i11++) {
                if (kotlin.jvm.internal.j.c(this.targetDeviceIdMD5, listM.get(i11).getDeviceIdMD5())) {
                    Uc().f34019f.post(new Runnable() { // from class: com.tplink.iot.robot.tab.v0
                        @Override // java.lang.Runnable
                        public final void run() {
                            RobotFragment.Od(this.f48881a, i11);
                        }
                    });
                    this.targetDeviceIdMD5 = "";
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(RobotFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Uc().f34019f.setCurrentItem(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void Gd(int i11) {
        Uc().getRoot().setBackgroundResource(i11);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment
    public boolean Tc(Intent intent) {
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.targetDeviceIdMD5 = stringExtra;
        if (stringExtra.length() > 0) {
            Ld();
        }
        return super.Tc(intent);
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    protected void Zc() {
        super.Zc();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("device_id_md5");
            if (string == null) {
                string = "";
            } else {
                kotlin.jvm.internal.j.g(string, "getString(Constant.DEVICE_ID_MD5) ?: \"\"");
            }
            this.targetDeviceIdMD5 = string;
            if (string.length() > 0) {
                Ld();
            }
        }
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f48702r.clear();
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    protected void cd() {
        super.cd();
        com.tplink.iot.view.quicksetup.base.j.P(getActivity(), Uc().f34018e);
        FragmentRobotBinding fragmentRobotBindingUc = Uc();
        fragmentRobotBindingUc.d(this);
        RobotTabAdapter robotTabAdapter = new RobotTabAdapter(this, null, 2, 0 == true ? 1 : 0);
        this.tabAdapter = robotTabAdapter;
        fragmentRobotBindingUc.f34019f.setAdapter(robotTabAdapter);
        fragmentRobotBindingUc.f34019f.setOffscreenPageLimit(2);
        CircleIndicatorView circleIndicatorView = fragmentRobotBindingUc.f34014a;
        ViewPager2 viewPager2 = fragmentRobotBindingUc.f34019f;
        kotlin.jvm.internal.j.g(viewPager2, "viewPager2");
        circleIndicatorView.setUpWithViewPager(viewPager2);
        PullToRefreshContainer pullToRefreshContainer = fragmentRobotBindingUc.f34017d;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b(pullToRefreshContainer));
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot;
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment
    protected void kd() {
        LiveData<List<ALRobotDevice>> liveDataP = Yc().p();
        final yf0.l<List<? extends ALRobotDevice>, pf0.j> lVar = new yf0.l<List<? extends ALRobotDevice>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ALRobotDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ALRobotDevice> list) {
                boolean z11;
                this.this$0.Uc().f34017d.A();
                List<? extends ALRobotDevice> list2 = list;
                RobotTabAdapter robotTabAdapter = null;
                if (list2 == null || list2.isEmpty()) {
                    RobotTabAdapter robotTabAdapter2 = this.this$0.tabAdapter;
                    if (robotTabAdapter2 == null) {
                        kotlin.jvm.internal.j.y("tabAdapter");
                        robotTabAdapter2 = null;
                    }
                    robotTabAdapter2.o(null);
                    this.this$0.Uc().f34014a.setVisibility(8);
                    this.this$0.Uc().f34016c.setVisibility(8);
                    this.this$0.Dd();
                    View view = this.this$0.viewEmpty;
                    if (view == null) {
                        return;
                    }
                    view.setVisibility(0);
                    return;
                }
                this.this$0.Uc().f34016c.setVisibility(0);
                View view2 = this.this$0.viewEmpty;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                int size = list.size();
                RobotTabAdapter robotTabAdapter3 = this.this$0.tabAdapter;
                if (robotTabAdapter3 == null) {
                    kotlin.jvm.internal.j.y("tabAdapter");
                    robotTabAdapter3 = null;
                }
                if (size != robotTabAdapter3.m().size()) {
                    z11 = true;
                    break;
                }
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String deviceId = list.get(i11).getDeviceId();
                    RobotTabAdapter robotTabAdapter4 = this.this$0.tabAdapter;
                    if (robotTabAdapter4 == null) {
                        kotlin.jvm.internal.j.y("tabAdapter");
                        robotTabAdapter4 = null;
                    }
                    if (!kotlin.jvm.internal.j.c(deviceId, robotTabAdapter4.m().get(i11).getDeviceId())) {
                        z11 = true;
                        break;
                    }
                }
                z11 = false;
                if (z11) {
                    ArrayList arrayList = new ArrayList();
                    for (ALRobotDevice aLRobotDevice : list) {
                        RobotDetailFragment.Companion companion = RobotDetailFragment.INSTANCE;
                        String deviceId2 = aLRobotDevice.getDeviceId();
                        kotlin.jvm.internal.j.g(deviceId2, "device.deviceId");
                        String deviceIdMD5 = aLRobotDevice.getDeviceIdMD5();
                        kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                        arrayList.add(companion.a(deviceId2, deviceIdMD5));
                    }
                    RobotTabAdapter robotTabAdapter5 = this.this$0.tabAdapter;
                    if (robotTabAdapter5 == null) {
                        kotlin.jvm.internal.j.y("tabAdapter");
                    } else {
                        robotTabAdapter = robotTabAdapter5;
                    }
                    robotTabAdapter.o(arrayList);
                    CircleIndicatorView invoke$lambda$0 = this.this$0.Uc().f34014a;
                    kotlin.jvm.internal.j.g(invoke$lambda$0, "invoke$lambda$0");
                    invoke$lambda$0.setVisibility(arrayList.size() < 2 ? 4 : 0);
                    invoke$lambda$0.setCount(arrayList.size());
                }
                if (!kotlin.text.t.t(this.this$0.targetDeviceIdMD5)) {
                    this.this$0.Ld();
                }
            }
        };
        liveDataP.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFragment.Sd(lVar, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = Uc().f34015b.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotAddDeviceActivity.Companion aVar = RobotAddDeviceActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            aVar.a(contextRequireContext, "path_ob");
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_add_device) {
            RobotAddDeviceActivity.Companion aVar2 = RobotAddDeviceActivity.INSTANCE;
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext2, "requireContext()");
            aVar2.a(contextRequireContext2, "path_ob");
        }
    }

    @Override // com.tplink.iot.robot.tab.RobotBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (z11) {
            MainActivity mainActivity = (MainActivity) getActivity();
            if (mainActivity != null) {
                mainActivity.fi();
            }
        } else {
            MainActivity mainActivity2 = (MainActivity) getActivity();
            if (mainActivity2 != null) {
                mainActivity2.Xh();
            }
            qz.d.m("RobotFragment#onHiddenChanged");
        }
        try {
            RobotTabAdapter robotTabAdapter = this.tabAdapter;
            RobotTabAdapter robotTabAdapter2 = null;
            if (robotTabAdapter == null) {
                kotlin.jvm.internal.j.y("tabAdapter");
                robotTabAdapter = null;
            }
            int size = robotTabAdapter.m().size();
            int currentItem = Uc().f34019f.getCurrentItem();
            boolean z12 = false;
            if (currentItem >= 0 && currentItem < size) {
                z12 = true;
            }
            if (z12) {
                RobotTabAdapter robotTabAdapter3 = this.tabAdapter;
                if (robotTabAdapter3 == null) {
                    kotlin.jvm.internal.j.y("tabAdapter");
                } else {
                    robotTabAdapter2 = robotTabAdapter3;
                }
                RobotDetailFragment robotDetailFragment = robotTabAdapter2.m().get(Uc().f34019f.getCurrentItem());
                if (robotDetailFragment.isAdded()) {
                    if (z11) {
                        robotDetailFragment.Bf();
                    } else {
                        robotDetailFragment.wf();
                    }
                }
            }
        } catch (Exception e11) {
            qb0.a.d("robotTab", "onHiddenChanged control DetailFragment:" + e11.getMessage());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.fi();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null) {
            mainActivity.Xh();
        }
        qz.d.m("RobotFragment#onResume");
    }

    /* JADX INFO: compiled from: RobotFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/robot/tab/RobotFragment$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PullToRefreshContainer f48705b;

        b(PullToRefreshContainer pullToRefreshContainer) {
            this.f48705b = pullToRefreshContainer;
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            MainActivity mainActivity = (MainActivity) RobotFragment.this.getActivity();
            if (mainActivity != null) {
                mainActivity.Xh();
            }
            this.f48705b.B(15000);
            qz.d.l();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
