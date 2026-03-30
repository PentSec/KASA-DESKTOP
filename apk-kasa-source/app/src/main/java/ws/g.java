package ws;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.features.cameralist.troubleshootpage.CameraOffLineTroubleshootDialog;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.devicelist.AddItemViewModel;
import com.tplink.hellotp.features.device.devicelist.DeviceListAdapter;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.EditItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelist.item.groups.GroupActionMenuBottomSheet;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.ui.adapter.decoration.AllLineItemDecoration;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.kasahome.CameraOffLineTroubleshootTapoStyleDialog;
import com.tplink.iot.kasahome.adapter.KasaItemTouchHelperCallback;
import com.tplink.iot.kasahome.view.KasaDevicesClassifyEditActivity;
import com.tplink.iot.kasahome.viewmodel.KasaHomeInteractViewModel;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.group.detail.GroupDetailActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import en.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import uo.n;

/* JADX INFO: compiled from: KasaRoomDeviceListAdapterPlugin.java */
/* JADX INFO: loaded from: classes4.dex */
public class g implements fn.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f92268x = g.class.getSimpleName() + ".TAG_PROGRESS_FRAGMENT";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f92269y = g.class.getSimpleName() + ".TAG_UNREACHABLE_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f92270z = g.class.getSimpleName() + ".TAG_INFO_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private xs.a f92271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceListAdapter f92272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KasaHomeInteractViewModel f92273c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupActionMenuBottomSheet f92275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FragmentManager f92276f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Activity f92281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f92282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TPIoTClientManager f92283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.devicelist.a f92284s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f92285v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final a.e f92286w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f92274d = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f92277g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f92278i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f92279k = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, nt.g> f92280o = new HashMap();

    /* JADX INFO: compiled from: KasaRoomDeviceListAdapterPlugin.java */
    class b implements a.e {
        b() {
        }

        @Override // en.a.e
        public boolean r6(RecyclerView recyclerView, int i11, View view) {
            if (g.this.f92274d) {
                return true;
            }
            if (g.this.f92281p != null) {
                h0.d(g.this.f92281p, 100L);
            }
            xa.a aVarX = g.this.f92272b.x(i11);
            if ((aVarX instanceof DeviceListItemViewModel) || (aVarX instanceof TapoDeviceListItemViewModel) || (aVarX instanceof MixGroupsListItemViewModel)) {
                g.this.f92272b.K(aVarX);
                if (g.this.f92271a != null) {
                    g.this.f92271a.k(g.this.f92272b.A());
                }
            }
            g.this.O();
            g.this.f92274d = true;
            g.this.f92272b.r1(true);
            g.this.f92272b.notifyDataSetChanged();
            return true;
        }
    }

    /* JADX INFO: compiled from: KasaRoomDeviceListAdapterPlugin.java */
    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xa.a f92289a;

        c(xa.a aVar) {
            this.f92289a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.f92275e.dismiss();
            if (this.f92289a != null) {
                i00.b.a().b(this.f92289a.getId());
            }
        }
    }

    public g(Activity activity, FragmentManager fragmentManager) {
        a aVar = new a();
        this.f92284s = aVar;
        this.f92285v = new Runnable() { // from class: ws.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f92267a.J();
            }
        };
        this.f92286w = new b();
        this.f92281p = activity;
        this.f92276f = fragmentManager;
        this.f92272b = new DeviceListAdapter(activity, null, new sd.a(new DeviceImageResolver(PortraitManager.D(activity), activity.getResources(), activity)), aVar);
        this.f92282q = new Handler(Looper.getMainLooper());
        this.f92283r = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    private boolean I(DeviceContext deviceContext) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        TPIoTClientManager tPIoTClientManager = this.f92283r;
        if (tPIoTClientManager != null) {
            tPIoTClientManager.m3(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(RecyclerView recyclerView, int i11, View view) {
        xa.a aVarX = this.f92272b.x(i11);
        if (this.f92274d) {
            if (((aVarX instanceof MixGroupsListItemViewModel) || (aVarX instanceof DeviceListItemViewModel) || (aVarX instanceof TapoDeviceListItemViewModel)) && (view instanceof AbstractDeviceListItemView)) {
                AbstractDeviceListItemView abstractDeviceListItemView = (AbstractDeviceListItemView) view;
                if (this.f92272b.q(aVarX)) {
                    this.f92272b.I(aVarX);
                    abstractDeviceListItemView.setSelect(false);
                } else {
                    this.f92272b.K(aVarX);
                    abstractDeviceListItemView.setSelect(true);
                }
                xs.a aVar = this.f92271a;
                if (aVar != null) {
                    aVar.k(this.f92272b.A());
                    return;
                }
                return;
            }
            return;
        }
        if (aVarX instanceof EditItemViewModel) {
            KasaDevicesClassifyEditActivity.eh(recyclerView.getContext(), xc0.b.g(this.f92272b.t()));
            n.m();
            return;
        }
        if (aVarX instanceof AddItemViewModel) {
            xs.a aVar2 = this.f92271a;
            if (aVar2 != null) {
                aVar2.ia();
                return;
            }
            return;
        }
        if (aVarX instanceof MixGroupsListItemViewModel) {
            if (g80.e.z(aVarX.getId())) {
                W(aVarX);
                return;
            }
            if (g80.e.u(aVarX.getId())) {
                X(aVarX);
                l00.b.c();
                return;
            }
            GroupDetailActivity.yh(this.f92281p, aVarX.getId());
            KasaHomeInteractViewModel kasaHomeInteractViewModel = this.f92273c;
            if (kasaHomeInteractViewModel != null) {
                kasaHomeInteractViewModel.G();
                return;
            }
            return;
        }
        if (aVarX instanceof TapoDeviceListItemViewModel) {
            nt.g gVar = this.f92280o.get(aVarX.getId());
            if (gVar != null) {
                ((LocalDeviceBean) gVar).z(false);
                xs.a aVar3 = this.f92271a;
                if (aVar3 != null) {
                    aVar3.aa(gVar);
                }
                xs.a aVar4 = this.f92271a;
                if (aVar4 != null) {
                    aVar4.W6(gVar);
                    return;
                }
                return;
            }
            return;
        }
        if (aVarX instanceof DeviceListItemViewModel) {
            DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVarX;
            nt.g gVar2 = this.f92280o.get(deviceListItemViewModel.getId());
            if (gVar2 instanceof LocalDeviceBean) {
                ((LocalDeviceBean) gVar2).z(false);
                xs.a aVar5 = this.f92271a;
                if (aVar5 != null) {
                    aVar5.aa(gVar2);
                }
            }
            if (!aVarX.a() || !x(deviceListItemViewModel.c())) {
                v(aVarX);
                n.x(ac0.a.h(aVarX.getId()));
                return;
            }
            if (view instanceof AbstractDeviceListItemView) {
                AbstractDeviceListItemView abstractDeviceListItemView2 = (AbstractDeviceListItemView) view;
                Activity activity = this.f92281p;
                if (activity != null) {
                    abstractDeviceListItemView2.A(activity, i11);
                    n.p(ac0.a.h(aVarX.getId()));
                    KasaHomeInteractViewModel kasaHomeInteractViewModel2 = this.f92273c;
                    if (kasaHomeInteractViewModel2 != null) {
                        kasaHomeInteractViewModel2.G();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        xs.a aVar = this.f92271a;
        if (aVar != null) {
            aVar.N(null);
        }
    }

    private void V(String str, String str2, int i11, int i12, boolean z11, View.OnClickListener onClickListener) {
        w(f92268x);
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.setCancelable(z11);
        actionDialogFragment.Lc(onClickListener);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Jc(i12);
        try {
            actionDialogFragment.show(this.f92276f, f92269y);
        } catch (IllegalStateException unused) {
        }
    }

    private void W(xa.a aVar) {
        GroupActionMenuBottomSheet groupActionMenuBottomSheet = this.f92275e;
        if (groupActionMenuBottomSheet != null) {
            groupActionMenuBottomSheet.dismiss();
        }
        GroupActionMenuBottomSheet groupActionMenuBottomSheetUc = GroupActionMenuBottomSheet.Uc(aVar.getId(), GroupActionMenuBottomSheet.ActionType.EMPTY_GROUP, new c(aVar));
        this.f92275e = groupActionMenuBottomSheetUc;
        Activity activity = this.f92281p;
        if (activity instanceof AppCompatActivity) {
            groupActionMenuBottomSheetUc.show(((AppCompatActivity) activity).getSupportFragmentManager(), GroupActionMenuBottomSheet.f15041p);
        }
    }

    private void X(xa.a aVar) {
        GroupActionMenuBottomSheet groupActionMenuBottomSheet = this.f92275e;
        if (groupActionMenuBottomSheet != null) {
            groupActionMenuBottomSheet.dismiss();
        }
        GroupActionMenuBottomSheet groupActionMenuBottomSheetTc = GroupActionMenuBottomSheet.Tc(aVar.getId(), GroupActionMenuBottomSheet.ActionType.TROUBLESHOOTING);
        this.f92275e = groupActionMenuBottomSheetTc;
        Activity activity = this.f92281p;
        if (activity instanceof AppCompatActivity) {
            groupActionMenuBottomSheetTc.show(((AppCompatActivity) activity).getSupportFragmentManager(), GroupActionMenuBottomSheet.f15041p);
        }
    }

    private List<xa.a> Y(List<nt.g> list) {
        GroupBean groupBeanH;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (nt.g gVar : list) {
            this.f92280o.put(gVar.d(), gVar);
            if (gVar instanceof LocalDeviceBean) {
                BaseALIoTDevice baseALIoTDeviceG = ((LocalDeviceBean) gVar).g();
                if (baseALIoTDeviceG instanceof ALKasaDevice) {
                    arrayList.add(DeviceListItemViewModel.b(((ALKasaDevice) baseALIoTDeviceG).getDeviceContext(), com.tplink.libbaseui.base.utils.f.a(this.f92281p, baseALIoTDeviceG), false, baseALIoTDeviceG.getDeviceState() == EnumIoTDeviceState.LOADING));
                } else if ((baseALIoTDeviceG instanceof ALIoTDevice) || (baseALIoTDeviceG instanceof ALCameraDevice)) {
                    arrayList.add(TapoDeviceListItemViewModel.b(baseALIoTDeviceG, q.f(this.f92281p, baseALIoTDeviceG), q.e(this.f92281p, baseALIoTDeviceG), false, baseALIoTDeviceG.getDeviceState() == EnumIoTDeviceState.LOADING));
                }
            } else if ((gVar instanceof HomeGroupBean) && (groupBeanH = ((HomeGroupBean) gVar).h()) != null) {
                arrayList.add(MixGroupsListItemViewModel.b(groupBeanH, t.b(groupBeanH)));
            }
        }
        return arrayList;
    }

    private void v(xa.a aVar) {
        if (!y(aVar) && zd0.a.s(this.f92281p).c0()) {
            if (!DeviceListItemViewModel.class.isInstance(aVar)) {
                if (aVar instanceof TapoDeviceListItemViewModel) {
                    this.f92284s.g0(this.f92281p.getResources().getString(R.string.alert_device_unreachable_title), this.f92281p.getResources().getString(R.string.alert_device_unreachable_message));
                    return;
                }
                return;
            }
            DeviceContext deviceContextC = ((DeviceListItemViewModel) aVar).c();
            if (H(deviceContextC)) {
                V(this.f92281p.getResources().getString(R.string.alert_device_unreachable_title), this.f92281p.getResources().getString(R.string.alert_device_unreachable_message2), R.string.button_detail, R.string.button_cancel, true, new d(deviceContextC, aVar));
                return;
            }
            if (DeviceRegistry.IOT_CAMERA.equals(deviceContextC.getDeviceType())) {
                V(this.f92281p.getResources().getString(R.string.alert_device_unreachable_title), this.f92281p.getResources().getString(R.string.alert_device_unreachable_message2), R.string.button_detail, R.string.button_cancel, true, new d(deviceContextC));
            } else if (org.apache.commons.lang.b.d(deviceContextC.isBoundToCloud())) {
                this.f92284s.g0(this.f92281p.getResources().getString(R.string.alert_device_unreachable_title), this.f92281p.getResources().getString(R.string.alert_device_unreachable_message));
            } else {
                this.f92284s.g0(this.f92281p.getResources().getString(R.string.alert_remote_control_disabled_title), this.f92281p.getResources().getString(R.string.alert_remote_control_disabled_not_home_network));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(String str) {
        ln.b.g((AppCompatActivity) this.f92281p, str);
    }

    private boolean x(DeviceContext deviceContext) {
        return !I(deviceContext) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(zd0.a.s(this.f92281p).I());
    }

    private boolean y(xa.a aVar) {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) aVar).c();
        if (!x(deviceContextC)) {
            this.f92284s.g0("このデバイスは使用中です。", "電気用品安全法の定めにより、同時に2箇所以上からこのデバイスを操作することはできません。後程お試しください。");
            return true;
        }
        if (!I(deviceContextC)) {
            return false;
        }
        this.f92284s.g0(this.f92281p.getResources().getString(R.string.alert_device_unreachable_title), this.f92281p.getResources().getString(R.string.alert_device_unreachable_message));
        return true;
    }

    public List<nt.g> A() {
        List<xa.a> listM;
        nt.g gVar;
        ArrayList arrayList = new ArrayList();
        DeviceListAdapter deviceListAdapter = this.f92272b;
        if (deviceListAdapter != null && (listM = deviceListAdapter.m()) != null) {
            for (xa.a aVar : listM) {
                if (aVar != null && (gVar = this.f92280o.get(aVar.getId())) != null) {
                    arrayList.add(gVar);
                }
            }
        }
        return arrayList;
    }

    public List<nt.g> B() {
        nt.g gVar;
        ArrayList arrayList = new ArrayList();
        List<xa.a> listZ = this.f92272b.z();
        if (listZ != null) {
            for (xa.a aVar : listZ) {
                if (aVar != null && (gVar = this.f92280o.get(aVar.getId())) != null) {
                    arrayList.add(gVar);
                }
            }
        }
        return arrayList;
    }

    public boolean C() {
        List<xa.a> listZ = this.f92272b.z();
        if (listZ.isEmpty()) {
            return false;
        }
        Iterator<xa.a> it = listZ.iterator();
        while (it.hasNext()) {
            nt.g gVar = this.f92280o.get(it.next().getId());
            if (gVar != null) {
                if (gVar instanceof LocalDeviceBean) {
                    if (!((LocalDeviceBean) gVar).n()) {
                        return true;
                    }
                } else if ((gVar instanceof HomeGroupBean) && !((HomeGroupBean) gVar).j()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void D(RecyclerView recyclerView, boolean z11, boolean z12) {
        this.f92277g = z12;
        this.f92278i = z11;
        this.f92272b.setHasStableIds(true);
        this.f92272b.M(z12);
        this.f92272b.O(z12);
        recyclerView.setAdapter(this.f92272b);
        en.a.f(recyclerView).g(new e(this));
        en.a.f(recyclerView).h(this.f92286w);
        KasaItemTouchHelperCallback kasaItemTouchHelperCallback = new KasaItemTouchHelperCallback(this);
        kasaItemTouchHelperCallback.a(!z12);
        AllLineItemDecoration allLineItemDecoration = new AllLineItemDecoration(this.f92281p, R.drawable.device_list_divider_grey_left_margin_item);
        allLineItemDecoration.a(this);
        recyclerView.addItemDecoration(allLineItemDecoration);
        new ItemTouchHelper(kasaItemTouchHelperCallback).attachToRecyclerView(recyclerView);
    }

    public void E(RecyclerView recyclerView, boolean z11, boolean z12) {
        this.f92277g = z12;
        this.f92278i = z11;
        this.f92272b.setHasStableIds(true);
        this.f92272b.M(z12);
        this.f92272b.O(z12);
        recyclerView.setAdapter(this.f92272b);
        en.a.f(recyclerView).g(new e(this));
        AllLineItemDecoration allLineItemDecoration = new AllLineItemDecoration(this.f92281p, R.drawable.device_list_divider_grey_margin_20);
        allLineItemDecoration.a(this);
        recyclerView.addItemDecoration(allLineItemDecoration);
        this.f92279k = false;
    }

    public void F(RecyclerView recyclerView, boolean z11, boolean z12) {
        this.f92277g = z12;
        this.f92278i = z11;
        this.f92272b.setHasStableIds(true);
        this.f92272b.M(z12);
        this.f92272b.O(z12);
        recyclerView.setAdapter(this.f92272b);
        en.a.f(recyclerView).g(new e(this));
        AllLineItemDecoration allLineItemDecoration = new AllLineItemDecoration(this.f92281p, R.drawable.device_list_divider_grey_left_margin_item);
        allLineItemDecoration.a(this);
        recyclerView.addItemDecoration(allLineItemDecoration);
    }

    public boolean G() {
        return this.f92274d;
    }

    public boolean H(DeviceContext deviceContext) {
        return Arrays.asList(DeviceRegistry.IPCamera.EC60, DeviceRegistry.IPCamera.EC70, DeviceRegistry.IPCamera.KC400, DeviceRegistry.IPCamera.KC401, DeviceRegistry.IPCamera.KC410S, DeviceRegistry.IPCamera.KC411S, DeviceRegistry.IPCamera.KC420WS, DeviceRegistry.IPCamera.KD110).contains(r.h(deviceContext.getDeviceModel()));
    }

    @Override // fn.a
    public boolean H3() {
        return this.f92272b.D();
    }

    public void K() {
        DeviceListAdapter deviceListAdapter = this.f92272b;
        if (deviceListAdapter != null) {
            deviceListAdapter.notifyDataSetChanged();
        }
    }

    public void L() {
        GroupActionMenuBottomSheet groupActionMenuBottomSheet = this.f92275e;
        if (groupActionMenuBottomSheet != null) {
            groupActionMenuBottomSheet.dismiss();
        }
    }

    public boolean P(int i11, int i12) {
        this.f92272b.H(i11, i12);
        xs.a aVar = this.f92271a;
        if (aVar == null) {
            return true;
        }
        aVar.S(i11, i12);
        return true;
    }

    public void Q(List<nt.g> list) {
        List<xa.a> listY = Y(list);
        if (this.f92277g) {
            ys.a.b("transform", listY);
        }
        this.f92272b.L(listY);
    }

    public void R(List<String> list) {
        this.f92272b.J(list);
    }

    public void S(xs.a aVar) {
        this.f92271a = aVar;
    }

    public void T(KasaHomeInteractViewModel kasaHomeInteractViewModel) {
        this.f92273c = kasaHomeInteractViewModel;
    }

    public void U(boolean z11) {
        this.f92274d = z11;
        if (!z11) {
            this.f92272b.p();
        }
        this.f92272b.r1(this.f92274d);
        K();
    }

    public void Z(List<EnumClassifyType> list) {
        if (this.f92274d) {
            return;
        }
        this.f92272b.P(list);
    }

    @Override // fn.a
    public int b3(int i11, RecyclerView.ViewHolder viewHolder) {
        return this.f92272b.y(i11, viewHolder);
    }

    @Override // fn.a
    public boolean e4(int i11, RecyclerView.ViewHolder viewHolder) {
        return this.f92272b.G(i11, viewHolder);
    }

    public void z(List<String> list) {
        this.f92272b.r(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: KasaRoomDeviceListAdapterPlugin.java */
    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeviceContext f92291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private xa.a f92292b;

        public d(DeviceContext deviceContext) {
            this.f92291a = deviceContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (g.this.f92271a != null) {
                g.this.f92271a.x8((nt.g) g.this.f92280o.get(this.f92292b.getId()));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceContext deviceContext = this.f92291a;
            if (deviceContext != null && !TextUtils.isEmpty(deviceContext.getDeviceId())) {
                l00.b.a(ac0.a.h(this.f92291a.getDeviceId()));
            }
            if (!g.this.H(this.f92291a)) {
                if (((CameraOffLineTroubleshootDialog) g.this.f92276f.findFragmentByTag("TroubleShootingDialog")) != null || g.this.f92276f == null) {
                    return;
                }
                CameraOffLineTroubleshootDialog.INSTANCE.b(this.f92291a, g.this.f92281p.getResources()).show(g.this.f92276f, "TroubleShootingDialog");
                Fragment fragmentFindFragmentByTag = g.this.f92276f.findFragmentByTag(g.f92269y);
                if (fragmentFindFragmentByTag instanceof ActionDialogFragment) {
                    ((ActionDialogFragment) fragmentFindFragmentByTag).dismiss();
                    return;
                }
                return;
            }
            if (((CameraOffLineTroubleshootTapoStyleDialog) g.this.f92276f.findFragmentByTag("TroubleShootingDialog")) != null || g.this.f92276f == null) {
                return;
            }
            CameraOffLineTroubleshootTapoStyleDialog cameraOffLineTroubleshootTapoStyleDialogA = CameraOffLineTroubleshootTapoStyleDialog.INSTANCE.a(this.f92291a);
            cameraOffLineTroubleshootTapoStyleDialogA.cd(new CameraOffLineTroubleshootTapoStyleDialog.b() { // from class: ws.h
                @Override // com.tplink.iot.kasahome.CameraOffLineTroubleshootTapoStyleDialog.b
                public final void a() {
                    this.f92294a.b();
                }
            });
            cameraOffLineTroubleshootTapoStyleDialogA.show(g.this.f92276f, "TroubleShootingDialog");
            Fragment fragmentFindFragmentByTag2 = g.this.f92276f.findFragmentByTag(g.f92269y);
            if (fragmentFindFragmentByTag2 instanceof ActionDialogFragment) {
                ((ActionDialogFragment) fragmentFindFragmentByTag2).dismiss();
            }
        }

        public d(DeviceContext deviceContext, xa.a aVar) {
            this.f92291a = deviceContext;
            this.f92292b = aVar;
        }
    }

    public g(Activity activity, FragmentManager fragmentManager, boolean z11, boolean z12) {
        a aVar = new a();
        this.f92284s = aVar;
        this.f92285v = new Runnable() { // from class: ws.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f92267a.J();
            }
        };
        this.f92286w = new b();
        this.f92281p = activity;
        this.f92276f = fragmentManager;
        this.f92272b = new DeviceListAdapter(activity, null, new sd.a(new DeviceImageResolver(PortraitManager.D(activity), activity.getResources(), activity)), aVar, z11, z12);
        this.f92282q = new Handler(Looper.getMainLooper());
        this.f92283r = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    public void N(int i11) {
    }

    public g(Activity activity, FragmentManager fragmentManager, boolean z11, boolean z12, boolean z13) {
        a aVar = new a();
        this.f92284s = aVar;
        this.f92285v = new Runnable() { // from class: ws.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f92267a.J();
            }
        };
        this.f92286w = new b();
        this.f92281p = activity;
        this.f92276f = fragmentManager;
        this.f92272b = new DeviceListAdapter(activity, null, new sd.a(new DeviceImageResolver(PortraitManager.D(activity), activity.getResources(), activity)), aVar, z11, z12, z13);
        this.f92282q = new Handler(Looper.getMainLooper());
        this.f92283r = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
    }

    /* JADX INFO: compiled from: KasaRoomDeviceListAdapterPlugin.java */
    class a implements com.tplink.hellotp.features.device.devicelist.a {
        a() {
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void U(String str) {
            ln.b.f((AppCompatActivity) g.this.f92281p, g.f92268x, str);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void W(Intent intent, int i11) {
            g.this.f92281p.startActivityForResult(intent, i11);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void X() {
            if (g.this.f92271a != null) {
                g.this.f92271a.k(g.this.f92272b.A());
            }
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean Y() {
            return g.this.f92274d;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void Z(long j11) {
            g.this.f92282q.removeCallbacks(g.this.f92285v);
            if (g.this.f92283r != null) {
                g.this.f92283r.m3(Boolean.TRUE);
            }
            g.this.f92282q.postDelayed(g.this.f92285v, j11);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void a0(xa.a aVar) {
            g.this.f92272b.K(aVar);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean b0() {
            return g.this.f92279k;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public int c0(xa.a aVar) {
            return g.this.f92272b.w(aVar);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void d0(xa.a aVar) {
            if (g.this.f92271a == null || aVar == null) {
                return;
            }
            g.this.f92271a.E0((nt.g) g.this.f92280o.get(aVar.getId()));
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void e0(xa.a aVar) {
            g.this.f92272b.I(aVar);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean f0() {
            return g.this.f92277g || g.this.f92278i;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void g0(String str, String str2) {
            g.this.w(g.f92268x);
            InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
            bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
            infoDialogFragment.setArguments(bundle);
            infoDialogFragment.setCancelable(false);
            try {
                infoDialogFragment.show(g.this.f92276f, g.f92270z);
            } catch (IllegalStateException unused) {
            }
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public boolean h0(xa.a aVar) {
            return g.this.f92272b.q(aVar);
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public <T extends DialogFragment> void x(T t11, String str) {
            try {
                Fragment fragmentFindFragmentByTag = g.this.f92276f.findFragmentByTag(str);
                if ((fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) && !t11.isVisible()) {
                    t11.show(g.this.f92276f, str);
                }
            } catch (IllegalStateException unused) {
            }
        }

        @Override // com.tplink.hellotp.features.device.devicelist.a
        public void i0(String str, View view, com.tplink.hellotp.features.device.devicelist.b bVar) {
        }
    }
}
