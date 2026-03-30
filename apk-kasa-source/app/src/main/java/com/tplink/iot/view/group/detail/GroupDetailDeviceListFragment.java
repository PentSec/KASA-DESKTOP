package com.tplink.iot.view.group.detail;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.devicelist.DeviceListAdapter;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.ui.adapter.decoration.AllLineItemDecoration;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.adapter.home.HomeMainAdapter;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.home.base.HomeBaseFragment;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import en.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uo.n;

/* JADX INFO: loaded from: classes5.dex */
public class GroupDetailDeviceListFragment extends HomeBaseFragment implements lp.a, fn.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f50353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f50354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private GroupDetailViewModel f50356g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private HomeMainAdapter f50357i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceListAdapter f50358k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GroupInfo f50359o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<String, nt.g> f50360p = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.devicelist.a f50361q = new d();

    class a implements Observer<List<GroupInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            GroupInfo groupInfoG = GroupDetailDeviceListFragment.this.f50356g.G(list, GroupDetailDeviceListFragment.this.f50355f);
            if (groupInfoG != null) {
                GroupDetailDeviceListFragment.this.f50359o = groupInfoG;
                GroupDetailDeviceListFragment.this.vh();
            }
        }
    }

    class b implements Observer<List<BaseALIoTDevice>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            GroupDetailDeviceListFragment.this.vh();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GroupDetailDeviceListFragment.this.f50357i.notifyDataSetChanged();
        }
    }

    private boolean mh(DeviceContext deviceContext) {
        return !qh(deviceContext) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(zd0.a.s(getContext()).I());
    }

    private void nh() {
        if (getArguments() != null) {
            this.f50355f = getArguments().getString(FirebaseAnalytics.Param.GROUP_ID);
        }
    }

    private void oh() {
        if (getActivity() instanceof BaseActivity) {
            ((BaseActivity) getActivity()).gotoMainActivity();
        }
    }

    private void ph() {
        this.f50354e = (RecyclerView) this.f50353d.findViewById(R.id.recycler_view_device);
        if (!m.i()) {
            this.f50354e.setLayoutManager(new GridLayoutManager(getActivity(), 2));
            HomeMainAdapter homeMainAdapter = new HomeMainAdapter(getActivity(), false);
            this.f50357i = homeMainAdapter;
            homeMainAdapter.x(this);
            this.f50357i.setHasStableIds(true);
            this.f50354e.setAdapter(this.f50357i);
            return;
        }
        this.f50354e.setLayoutManager(new LinearLayoutManager(getActivity()));
        DeviceListAdapter deviceListAdapter = new DeviceListAdapter(getActivity(), null, new sd.a(new DeviceImageResolver(PortraitManager.D(getContext()), getContext().getResources(), getContext())), this.f50361q, true, false);
        this.f50358k = deviceListAdapter;
        deviceListAdapter.M(false);
        this.f50358k.r1(false);
        this.f50358k.setHasStableIds(true);
        this.f50358k.O(false);
        this.f50354e.setAdapter(this.f50358k);
        en.a.f(this.f50354e).g(new a.d() { // from class: com.tplink.iot.view.group.detail.d
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i11, View view) {
                this.f50410a.sh(recyclerView, i11, view);
            }
        });
        AllLineItemDecoration allLineItemDecoration = new AllLineItemDecoration(getContext(), R.drawable.device_list_divider_grey_left_margin_item);
        allLineItemDecoration.a(this);
        this.f50354e.addItemDecoration(allLineItemDecoration);
    }

    private boolean qh(DeviceContext deviceContext) {
        String deviceModel = deviceContext.getDeviceModel();
        deviceModel.hashCode();
        switch (deviceModel) {
            case "KL110(JP)":
            case "KL130(JP)":
            case "HS105(JP)":
                return true;
            default:
                return false;
        }
    }

    public static GroupDetailDeviceListFragment rh(String str) {
        GroupDetailDeviceListFragment groupDetailDeviceListFragment = new GroupDetailDeviceListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.GROUP_ID, str);
        groupDetailDeviceListFragment.setArguments(bundle);
        return groupDetailDeviceListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(RecyclerView recyclerView, int i11, View view) {
        xa.a aVarX = this.f50358k.x(i11);
        if (aVarX instanceof TapoDeviceListItemViewModel) {
            nt.g gVar = this.f50360p.get(aVarX.getId());
            if (gVar != null) {
                LocalDeviceBean localDeviceBean = (LocalDeviceBean) gVar;
                localDeviceBean.z(false);
                Gd(localDeviceBean, true);
                return;
            }
            return;
        }
        if (aVarX instanceof DeviceListItemViewModel) {
            DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVarX;
            nt.g gVar2 = this.f50360p.get(deviceListItemViewModel.getId());
            if (gVar2 instanceof LocalDeviceBean) {
                ((LocalDeviceBean) gVar2).z(false);
            }
            if (aVarX.a() && mh(deviceListItemViewModel.c()) && (view instanceof AbstractDeviceListItemView)) {
                AbstractDeviceListItemView abstractDeviceListItemView = (AbstractDeviceListItemView) view;
                if (getContext() != null) {
                    abstractDeviceListItemView.A(getActivity(), i11);
                    n.p(ac0.a.h(aVarX.getId()));
                }
            }
        }
    }

    private void th() {
        this.f50356g.H().observe(getViewLifecycleOwner(), new a());
        this.f50356g.C().observe(getViewLifecycleOwner(), new b());
    }

    private List<xa.a> uh(List<nt.g> list) {
        GroupBean groupBeanH;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (nt.g gVar : list) {
            this.f50360p.put(gVar.d(), gVar);
            if (gVar instanceof LocalDeviceBean) {
                BaseALIoTDevice baseALIoTDeviceG = ((LocalDeviceBean) gVar).g();
                if (baseALIoTDeviceG instanceof ALKasaDevice) {
                    arrayList.add(DeviceListItemViewModel.b(((ALKasaDevice) baseALIoTDeviceG).getDeviceContext(), com.tplink.libbaseui.base.utils.f.a(getContext(), baseALIoTDeviceG), false, baseALIoTDeviceG.getDeviceState() == EnumIoTDeviceState.LOADING));
                } else if ((baseALIoTDeviceG instanceof ALIoTDevice) || (baseALIoTDeviceG instanceof ALCameraDevice)) {
                    arrayList.add(TapoDeviceListItemViewModel.b(baseALIoTDeviceG, q.f(getContext(), baseALIoTDeviceG), q.e(getContext(), baseALIoTDeviceG), false, baseALIoTDeviceG.getDeviceState() == EnumIoTDeviceState.LOADING));
                }
            } else if ((gVar instanceof HomeGroupBean) && (groupBeanH = ((HomeGroupBean) gVar).h()) != null) {
                arrayList.add(MixGroupsListItemViewModel.b(groupBeanH, t.b(groupBeanH)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        GroupInfo groupInfo = this.f50359o;
        if (groupInfo == null) {
            oh();
            return;
        }
        List<nt.g> listI = this.f50356g.I(groupInfo);
        if (listI == null || listI.isEmpty()) {
            oh();
            return;
        }
        if (m.i()) {
            this.f50358k.L(uh(listI));
        } else {
            this.f50357i.v(listI);
        }
        this.f50354e.setPadding(com.tplink.iot.Utils.j.a(getActivity(), 16.0f), com.tplink.iot.Utils.j.a(getActivity(), 10.0f), com.tplink.iot.Utils.j.a(getActivity(), 16.0f), com.tplink.iot.Utils.j.a(getActivity(), 10.0f));
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Bf() {
        this.f64105a.post(new c());
    }

    @Override // fn.a
    public boolean H3() {
        return this.f50358k.D();
    }

    @Override // lp.a
    public void L0(nt.g gVar) {
        Gd((LocalDeviceBean) gVar, true);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Vf(boolean z11, String str) {
        this.f50356g.X(false, str);
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Wf(String str, boolean z11) {
        this.f50356g.Z(str, z11);
    }

    @Override // fn.a
    public int b3(int i11, RecyclerView.ViewHolder viewHolder) {
        return this.f50358k.y(i11, viewHolder);
    }

    @Override // fn.a
    public boolean e4(int i11, RecyclerView.ViewHolder viewHolder) {
        return this.f50358k.G(i11, viewHolder);
    }

    @Override // lp.a
    public void n1(int i11, nt.g gVar, boolean z11) {
        if (gVar instanceof LocalDeviceBean) {
            Sd((LocalDeviceBean) gVar, z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f50353d = layoutInflater.inflate(R.layout.fragment_group_detail_bulb_device_list, viewGroup, false);
        nh();
        if (TextUtils.isEmpty(this.f50355f)) {
            return this.f50353d;
        }
        this.f50356g = (GroupDetailViewModel) ViewModelProviders.of(this).get(GroupDetailViewModel.class);
        ph();
        th();
        return this.f50353d;
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public FamilyInfo ud() {
        return null;
    }

    class d implements com.tplink.hellotp.features.device.devicelist.a {
        d() {
        }

        private void a(String str) {
            ln.b.g((AppCompatActivity) GroupDetailDeviceListFragment.this.getContext(), str);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void U(String str) {
            ln.b.f((AppCompatActivity) GroupDetailDeviceListFragment.this.getActivity(), "TAG_PROGRESS_FRAGMENT", str);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void W(Intent intent, int i11) {
            GroupDetailDeviceListFragment.this.getActivity().startActivityForResult(intent, i11);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean Y() {
            return false;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean b0() {
            return true;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public int c0(xa.a aVar) {
            return GroupDetailDeviceListFragment.this.f50358k.w(aVar);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean f0() {
            return true;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void g0(String str, String str2) {
            a("TAG_PROGRESS_FRAGMENT");
            InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
            infoDialogFragment.setArguments(bundle);
            infoDialogFragment.setCancelable(false);
            try {
                infoDialogFragment.show(GroupDetailDeviceListFragment.this.getChildFragmentManager(), "TAG_INFO_DIALOG_FRAGMENT");
            } catch (IllegalStateException unused) {
            }
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean h0(xa.a aVar) {
            return false;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public <T extends DialogFragment> void x(T t11, String str) {
            try {
                Fragment fragmentFindFragmentByTag = GroupDetailDeviceListFragment.this.getChildFragmentManager().findFragmentByTag(str);
                if ((fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) && !t11.isVisible()) {
                    t11.show(GroupDetailDeviceListFragment.this.getChildFragmentManager(), str);
                }
            } catch (IllegalStateException unused) {
            }
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void Z(long j11) {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void a0(xa.a aVar) {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void d0(xa.a aVar) {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void e0(xa.a aVar) {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void X() {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void i0(String str, View view, com.tplink.hellotp.features.device.devicelist.b bVar) {
        }
    }

    @Override // lp.a
    public void E0(nt.g gVar) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void If(List<nt.g> list) {
    }

    @Override // lp.a
    public void N(nt.g gVar) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Pf(List<nt.g> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Sf(List<String> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Xf(BaseALIoTDevice baseALIoTDevice) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void jf(String str) {
    }

    @Override // lp.a
    public void k(int i11) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void pd(List<nt.g> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void td(List<String> list) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void Ff() {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void fa() {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    public void Lf(String str, boolean z11) {
    }

    @Override // lp.a
    public void S(int i11, int i12) {
    }

    @Override // com.tplink.iot.view.home.base.HomeBaseFragment
    protected void nf(BaseALIoTDevice baseALIoTDevice, boolean z11) {
    }
}
