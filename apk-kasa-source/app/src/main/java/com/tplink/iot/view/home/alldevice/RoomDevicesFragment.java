package com.tplink.iot.view.home.alldevice;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.j;
import com.tplink.iot.adapter.home.RoomDeviceListAdapter;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.viewmodel.home.HomeRoomDeviceViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import java.util.ArrayList;
import java.util.List;
import nt.g;

/* JADX INFO: loaded from: classes5.dex */
public class RoomDevicesFragment extends HomeBaseFragment implements lp.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50724d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f50725e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50726f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PullToRefreshContainer f50727g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RoomDeviceListAdapter f50728i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RecyclerView f50729k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f50730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LoseControlDialogController f50731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HomeRoomDeviceViewModel f50732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HomeAllDevicesActivity f50733r;

    class b implements Observer<List<g>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<g> list) {
            RoomDevicesFragment.this.f50728i.r(RoomDevicesFragment.this.Ah(list));
            RoomDevicesFragment.this.oh();
        }
    }

    class c implements Observer<List<g>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<g> list) {
            RoomDevicesFragment.this.f50727g.A();
            if (RoomDevicesFragment.this.f50728i.Y()) {
                return;
            }
            List<g> listAh = RoomDevicesFragment.this.Ah(list);
            RoomDevicesFragment.this.f50728i.r(listAh);
            RoomDevicesFragment.this.oh();
            if (listAh == null || listAh.isEmpty()) {
                RoomDevicesFragment.this.f50730o.setVisibility(0);
                RoomDevicesFragment.this.f50729k.setVisibility(8);
            } else {
                RoomDevicesFragment.this.f50730o.setVisibility(8);
                RoomDevicesFragment.this.f50729k.setVisibility(0);
            }
        }
    }

    class d implements Observer<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            RoomDevicesFragment.this.f50727g.A();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RoomDevicesFragment.this.f50728i.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<g> Ah(List<g> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f50724d) {
            arrayList.addAll(list);
        } else if (this.f50725e) {
            for (g gVar : list) {
                if (gVar instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                    if (localDeviceBean.g() != null && localDeviceBean.g().isUserRoleTypeDevice()) {
                        arrayList.add(localDeviceBean);
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.f50726f)) {
            for (g gVar2 : list) {
                if (gVar2 instanceof LocalDeviceBean) {
                    LocalDeviceBean localDeviceBean2 = (LocalDeviceBean) gVar2;
                    if (localDeviceBean2.g() != null && !localDeviceBean2.g().isUserRoleTypeDevice() && TextUtils.equals(localDeviceBean2.g().getRoomId(), this.f50726f)) {
                        arrayList.add(localDeviceBean2);
                    }
                } else if (gVar2 instanceof HomeGroupBean) {
                    HomeGroupBean homeGroupBean = (HomeGroupBean) gVar2;
                    if (homeGroupBean.h() != null && TextUtils.equals(homeGroupBean.h().getRoomId(), this.f50726f)) {
                        arrayList.add(homeGroupBean);
                    }
                }
            }
        }
        return arrayList;
    }

    private void Dh() {
        this.f50732q.R().observe(getViewLifecycleOwner(), new b());
        this.f50732q.S().observe(getViewLifecycleOwner(), new c());
        this.f50732q.P().observe(getViewLifecycleOwner(), new d());
        this.f50732q.Q().observe(getViewLifecycleOwner(), new Observer() { // from class: iv.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f79609a.vh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        if (this.f50728i.getItemCount() == 0) {
            return;
        }
        this.f50729k.setPadding(j.a(getActivity(), 11.0f), 0, j.a(getActivity(), 11.0f), j.a(getActivity(), 80.0f));
    }

    private void th() {
        if (getArguments() != null) {
            this.f50724d = getArguments().getBoolean("tag_all_devices");
            this.f50725e = getArguments().getBoolean("tag_share_device");
            this.f50726f = getArguments().getString("tag_room_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh() {
        this.f50728i.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(p20.a aVar) {
        BaseALIoTDevice baseALIoTDevice;
        if (aVar == null || (baseALIoTDevice = (BaseALIoTDevice) aVar.a()) == null) {
            return;
        }
        this.f50731p.g(getActivity(), baseALIoTDevice);
    }

    static RoomDevicesFragment wh() {
        return xh(true, false, null);
    }

    private static RoomDevicesFragment xh(boolean z11, boolean z12, String str) {
        RoomDevicesFragment roomDevicesFragment = new RoomDevicesFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("tag_all_devices", z11);
        bundle.putBoolean("tag_share_device", z12);
        bundle.putString("tag_room_id", str);
        roomDevicesFragment.setArguments(bundle);
        return roomDevicesFragment;
    }

    static RoomDevicesFragment yh(String str) {
        return xh(false, false, str);
    }

    static RoomDevicesFragment zh() {
        return xh(false, true, null);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Bf() {
        this.f64105a.post(new e());
    }

    void Bh() {
        List<g> listO = this.f50728i.o();
        if (listO.isEmpty()) {
            return;
        }
        ag(listO);
        uo.a.h(listO);
    }

    void Ch() {
        List<g> listO = this.f50728i.o();
        if (listO.isEmpty()) {
            return;
        }
        tg(listO);
        uo.a.g(listO);
    }

    @Override // lp.a
    public void E0(g gVar) {
        Ke(gVar);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void If(List<g> list) {
        this.f50732q.y(list);
        fa();
    }

    @Override // lp.a
    public void L0(g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            Gd((LocalDeviceBean) gVar, false);
        } else if (gVar instanceof HomeGroupBean) {
            Ld((HomeGroupBean) gVar);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Lf(String str, boolean z11) {
        this.f50732q.B(z11, str);
    }

    @Override // lp.a
    public void N(g gVar) {
        this.f50732q.H();
        HomeAllDevicesActivity homeAllDevicesActivity = this.f50733r;
        if (homeAllDevicesActivity != null) {
            homeAllDevicesActivity.Bh();
        }
        PullToRefreshContainer pullToRefreshContainer = this.f50727g;
        if (pullToRefreshContainer != null) {
            pullToRefreshContainer.setEnableHeader(false);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Pf(List<g> list) {
        this.f50732q.A(list);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment
    public boolean Rc(String str, NotificationEvent notificationEvent) {
        this.f64105a.post(new Runnable() { // from class: iv.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f79610a.uh();
            }
        });
        return false;
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Sf(List<String> list) {
        this.f50728i.s(list);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Vf(boolean z11, String str) {
        this.f50732q.C(false, str);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wf(String str, boolean z11) {
        this.f50732q.E(str, z11);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Xf(BaseALIoTDevice baseALIoTDevice) {
        this.f50732q.G(baseALIoTDevice);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void fa() {
        HomeAllDevicesActivity homeAllDevicesActivity = this.f50733r;
        if (homeAllDevicesActivity != null) {
            homeAllDevicesActivity.sh();
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void jf(String str) {
        uo.a.d(str);
    }

    @Override // lp.a
    public void k(int i11) {
        HomeAllDevicesActivity homeAllDevicesActivity = this.f50733r;
        if (homeAllDevicesActivity != null) {
            homeAllDevicesActivity.wh(i11, this.f50728i.p(), this.f50728i.o());
        }
    }

    @Override // lp.a
    public void n1(int i11, g gVar, boolean z11) {
        if (gVar instanceof HomeGroupBean) {
            Wd((HomeGroupBean) gVar, z11);
        } else if (gVar instanceof LocalDeviceBean) {
            Sd((LocalDeviceBean) gVar, z11);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void nf(BaseALIoTDevice baseALIoTDevice, boolean z11) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoBulb()) {
            uo.a.a(deviceIdMD5, z11);
        } else if (baseALIoTDevice.isTapoProtocolPlug()) {
            uo.a.e(deviceIdMD5, z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof HomeAllDevicesActivity) {
            this.f50733r = (HomeAllDevicesActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_room_classified, viewGroup, false);
        this.f50732q = (HomeRoomDeviceViewModel) ViewModelProviders.of(this).get(HomeRoomDeviceViewModel.class);
        th();
        this.f50731p = new LoseControlDialogController();
        this.f50727g = (PullToRefreshContainer) viewInflate.findViewById(R.id.refresh_layout);
        this.f50730o = viewInflate.findViewById(R.id.layout_empty);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.recycler_view);
        this.f50729k = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        RoomDeviceListAdapter roomDeviceListAdapter = new RoomDeviceListAdapter(getActivity());
        this.f50728i = roomDeviceListAdapter;
        roomDeviceListAdapter.u(this);
        this.f50728i.setHasStableIds(true);
        this.f50729k.setAdapter(this.f50728i);
        this.f50727g.setHeader(new com.tplink.iot.widget.g());
        this.f50727g.setEnableFooter(false);
        this.f50727g.setListener(new a());
        Dh();
        return viewInflate;
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void pd(List<g> list) {
        this.f50732q.o(list);
    }

    void ph() {
        List<g> listO = this.f50728i.o();
        if (listO.isEmpty()) {
            return;
        }
        qd(listO);
        uo.a.b(listO);
    }

    void qh() {
        List<g> listO = this.f50728i.o();
        if (listO.isEmpty()) {
            return;
        }
        rd(listO);
        uo.a.f(listO);
    }

    void rh() {
        List<g> listO = this.f50728i.o();
        if (listO.isEmpty()) {
            return;
        }
        sd(listO);
        uo.a.i(listO);
    }

    void sh() {
        RoomDeviceListAdapter roomDeviceListAdapter = this.f50728i;
        if (roomDeviceListAdapter != null) {
            roomDeviceListAdapter.r1(false);
        }
        PullToRefreshContainer pullToRefreshContainer = this.f50727g;
        if (pullToRefreshContainer != null) {
            pullToRefreshContainer.setEnableHeader(true);
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void td(List<String> list) {
        this.f50728i.m(list);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public FamilyInfo ud() {
        return this.f50732q.p();
    }

    class a implements PullToRefreshContainer.f {
        a() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            RoomDevicesFragment.this.f50732q.d0();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Ff() {
    }

    @Override // lp.a
    public void S(int i11, int i12) {
    }
}
