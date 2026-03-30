package com.tplink.iot.view.home.base;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230V2WiringActivity;
import com.tplink.hellotp.features.device.errorwiring.CheckKS230WiringActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet;
import com.tplink.iot.kasahome.view.dialog.TapoDeviceRemoveKasaPromptFragment;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.deviceshare.AddShareDeviceActivity;
import com.tplink.iot.view.deviceshare.DeviceShareHelpActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.group.detail.GroupAddDeviceListActivity;
import com.tplink.iot.view.group.detail.GroupDetailActivity;
import com.tplink.iot.view.home.DeviceMoveActivity;
import com.tplink.iot.view.home.dialog.HomeItemRemoveFragment;
import com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.widget.ListContentDialog;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HomeBaseFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f50746c = 0;

    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f50747a;

        a(BaseALIoTDevice baseALIoTDevice) {
            this.f50747a = baseALIoTDevice;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (td0.b.f0(((ALKasaDevice) this.f50747a).getDeviceContext())) {
                CheckKS230WiringActivity.oh(HomeBaseFragment.this.getActivity());
            } else {
                CheckKS230V2WiringActivity.qh(HomeBaseFragment.this.getActivity());
            }
        }
    }

    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50749a;

        b(List list) {
            this.f50749a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            HomeBaseFragment.this.Pf(this.f50749a);
            HomeBaseFragment.this.fa();
        }
    }

    class c implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50751a;

        c(List list) {
            this.f50751a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            HomeBaseFragment.this.Sf(this.f50751a);
        }
    }

    class d implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f50754b;

        d(List list, List list2) {
            this.f50753a = list;
            this.f50754b = list2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            HomeBaseFragment.this.td(this.f50753a);
            HomeBaseFragment.this.td(this.f50754b);
        }
    }

    class e implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f50756a;

        e(BaseALIoTDevice baseALIoTDevice) {
            this.f50756a = baseALIoTDevice;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            HomeBaseFragment.this.Dd(this.f50756a);
        }
    }

    class f implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50758a;

        f(List list) {
            this.f50758a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            DeviceShareHelpActivity.gh(HomeBaseFragment.this.getActivity(), this.f50758a, 3);
            HomeBaseFragment.this.fa();
        }
    }

    class g implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50760a;

        g(List list) {
            this.f50760a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            HomeBaseFragment.this.Ad(this.f50760a);
        }
    }

    class h implements ListContentLongDialog.e {
        h() {
        }

        @Override // com.tplink.iot.widget.ListContentLongDialog.e
        public void dismiss() {
            HomeBaseFragment.this.Pc(ShareDeviceActivity.class);
            HomeBaseFragment.this.fa();
        }
    }

    class i implements ListContentDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f50763a;

        i(List list) {
            this.f50763a = list;
        }

        @Override // com.tplink.iot.widget.ListContentDialog.e
        public void dismiss() {
            DeviceShareHelpActivity.gh(HomeBaseFragment.this.getActivity(), this.f50763a, 3);
            HomeBaseFragment.this.fa();
        }
    }

    class j implements df0.g<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ALKasaDevice f50765a;

        j(ALKasaDevice aLKasaDevice) {
            this.f50765a = aLKasaDevice;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            if (TextUtils.isEmpty(str)) {
                e10.a.a(HomeBaseFragment.this.getActivity(), this.f50765a);
            } else {
                e10.a.b(HomeBaseFragment.this.getActivity(), this.f50765a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ad(List<BaseALIoTDevice> list) {
        AddShareDeviceActivity.Ch(getActivity(), list);
        fa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd(BaseALIoTDevice baseALIoTDevice) {
        ShareDeviceUserListActivity.uh(getActivity(), baseALIoTDevice.getDeviceIdMD5());
        fa();
    }

    private boolean De(LocalDeviceBean localDeviceBean) {
        return !localDeviceBean.o();
    }

    private boolean Ed(String str) {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice != null && cameraDevice.getCameraComponent() != null && cameraDevice.getCameraComponent().isSupportRing() && ((DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(str, DoorbellRingRepository.class)).c0()) {
            tw.i.n(str, NotificationEvent.RING_EVENT_PREVIEW);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f50746c) < 500) {
            return false;
        }
        this.f50746c = jCurrentTimeMillis;
        m.B(getActivity(), str);
        return true;
    }

    private void Hg(List<BaseALIoTDevice> list) {
        zg(list, getString(R.string.home_remove_favorite_unable), getString(R.string.home_remove_favorite_unable_content));
    }

    private void Ig() {
        dh(getString(R.string.home_remove_favorite_unable), getString(R.string.share_device_share_device_unable_share_check));
    }

    private void Jg(List<BaseALIoTDevice> list) {
        com.tplink.iot.viewmodel.home.m.x(getActivity(), list, new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Le(HomeGroupBean homeGroupBean, View view) {
        GroupAddDeviceListActivity.qh(getContext(), homeGroupBean.i());
    }

    private void Lg(List<BaseALIoTDevice> list) {
        com.tplink.iot.viewmodel.home.m.A(getActivity(), list, getString(R.string.share_device_share_device_unable_share), getString(R.string.share_device_share_device_no_cloud), new i(list));
    }

    private void Od(List<nt.g> list) {
        LocalDeviceBean localDeviceBean;
        BaseALIoTDevice baseALIoTDeviceG;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (nt.g gVar : list) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = (localDeviceBean = (LocalDeviceBean) gVar).g()) != null) {
                if (De(localDeviceBean)) {
                    arrayList.add(baseALIoTDeviceG);
                }
                if (baseALIoTDeviceG.getThingDevice() == null) {
                    arrayList2.add(baseALIoTDeviceG);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            com.tplink.iot.viewmodel.home.m.j(getActivity(), arrayList, null, getString(R.string.device_list_cannot_move));
        } else if (arrayList2.size() > 0) {
            cg(arrayList2);
        } else {
            wf(list);
        }
    }

    private void Pg(BaseALIoTDevice baseALIoTDevice) {
        com.tplink.iot.viewmodel.home.m.G(getActivity(), baseALIoTDevice.getDeviceType(), new e(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ve(HomeGroupBean homeGroupBean, View view) {
        Ke(homeGroupBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ye(HomeItemRemoveFragment homeItemRemoveFragment, boolean z11, String str) {
        Lf(str, z11);
        fa();
        homeItemRemoveFragment.kd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ze(String str) {
        Lf(str, false);
        fa();
    }

    private void ah() {
        com.tplink.iot.viewmodel.home.m.F(getActivity(), getString(R.string.device_home_cannot_move));
    }

    private void bg(List<BaseALIoTDevice> list) {
        if (xe(list)) {
            com.tplink.iot.viewmodel.home.m.i(getActivity(), new g(list));
        } else {
            Ad(list);
        }
    }

    private void ce(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            de((LocalDeviceBean) gVar);
        } else if (gVar instanceof HomeGroupBean) {
            fe((HomeGroupBean) gVar);
        }
    }

    private void cg(List<BaseALIoTDevice> list) {
        zg(list, getString(R.string.home_move_device_unable_move), getString(R.string.home_move_device_unable_move_content));
    }

    private void ch() {
        com.tplink.iot.viewmodel.home.m.F(getActivity(), getString(R.string.device_home_cannot_unfavorite));
    }

    private void de(LocalDeviceBean localDeviceBean) {
        if (De(localDeviceBean)) {
            ah();
            return;
        }
        if (localDeviceBean.g() == null || localDeviceBean.g().getThingDevice() == null) {
            yg();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localDeviceBean);
        wf(arrayList);
    }

    private void dg(List<BaseALIoTDevice> list) {
        com.tplink.iot.viewmodel.home.m.I(getActivity(), getString(R.string.share_device_share_device_unable_share), getString(R.string.share_device_share_device_unable_share_check), new f(list));
    }

    private void dh(String str, String str2) {
        com.tplink.iot.viewmodel.home.m.H(getActivity(), str, str2);
    }

    private void fe(HomeGroupBean homeGroupBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(homeGroupBean);
        wf(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ff(LocalDeviceBean localDeviceBean, String str) {
        Lf(str, false);
        fa();
        if (localDeviceBean.s()) {
            f00.g.g(localDeviceBean.e());
        }
    }

    private void je(List<nt.g> list) {
        LocalDeviceBean localDeviceBean;
        BaseALIoTDevice baseALIoTDeviceG;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (nt.g gVar : list) {
            if ((gVar instanceof LocalDeviceBean) && (baseALIoTDeviceG = (localDeviceBean = (LocalDeviceBean) gVar).g()) != null) {
                if (De(localDeviceBean)) {
                    arrayList.add(baseALIoTDeviceG);
                }
                if (baseALIoTDeviceG.getThingDevice() == null) {
                    arrayList2.add(baseALIoTDeviceG);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            com.tplink.iot.viewmodel.home.m.j(getActivity(), arrayList, null, getString(R.string.device_list_cannot_unfavorite));
        } else if (arrayList2.size() > 0) {
            Hg(arrayList2);
        } else {
            If(list);
        }
    }

    private void le(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            me((LocalDeviceBean) gVar);
        } else if (gVar instanceof HomeGroupBean) {
            ne((HomeGroupBean) gVar);
        }
    }

    private void lg(final HomeGroupBean homeGroupBean) {
        BottomActionSheet bottomActionSheetC = new BottomActionSheet.a(requireContext()).g(R.string.home_group_device_empty).a(new fz.a(R.string.home_group_device_empty_add, R.color.common_iot_main_blue, new View.OnClickListener() { // from class: jv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80296a.Le(homeGroupBean, view);
            }
        })).b(new fz.a(R.string.home_group_device_empty_remove, R.color.common_iot_red, new View.OnClickListener() { // from class: jv.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80298a.Ve(homeGroupBean, view);
            }
        })).d(new fz.a(R.string.common_cancel, R.color.common_iot_light_black, null)).e(false).f(false).c();
        if (isAdded()) {
            bottomActionSheetC.showSingle(getParentFragmentManager());
        }
    }

    private void me(LocalDeviceBean localDeviceBean) {
        if (De(localDeviceBean)) {
            ch();
            return;
        }
        if (localDeviceBean.g() == null || localDeviceBean.g().getThingDevice() == null) {
            Ig();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localDeviceBean);
        If(arrayList);
    }

    private void ne(HomeGroupBean homeGroupBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(homeGroupBean);
        If(arrayList);
    }

    private void ng() {
        new TPMaterialDialogV2.Builder(getActivity()).i(R.string.group_device_all_offline, R.color.common_iot_dark_black).o(R.string.action_got_it, R.color.common_iot_red, null).setCancelable(false).c(false).g(8, 8).show();
    }

    private void pe(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<BaseALIoTDevice> arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (!baseALIoTDevice.isHasThingOrCloudDevice()) {
                arrayList.add(baseALIoTDevice);
            }
            if (baseALIoTDevice.getDeviceManagerInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getUserInfo() != null && baseALIoTDevice.getDeviceManagerInfo().getUserInfo().size() > dv.a.d(baseALIoTDevice.getDeviceType())) {
                arrayList2.add(baseALIoTDevice);
            }
            if (baseALIoTDevice.isTapoCamera()) {
                arrayList3.add(baseALIoTDevice);
            }
            if (baseALIoTDevice.isKasa()) {
                arrayList4.add(baseALIoTDevice);
            }
        }
        if (arrayList4.size() > 0) {
            com.tplink.iot.viewmodel.home.m.z(getActivity(), arrayList4, "", getString(R.string.device_share_camera_cannot_share));
            return;
        }
        if (arrayList3.size() > 0) {
            ArrayList arrayList5 = new ArrayList();
            boolean z11 = true;
            for (BaseALIoTDevice baseALIoTDevice2 : arrayList3) {
                if (!baseALIoTDevice2.isSupportDeviceShare()) {
                    arrayList5.add(baseALIoTDevice2);
                    if (baseALIoTDevice2.isOnline()) {
                        z11 = false;
                    }
                }
            }
            if (arrayList5.size() > 0) {
                if (z11) {
                    com.tplink.iot.viewmodel.home.m.f(getActivity(), arrayList5, getString(R.string.share_device_share_device_unable_share), getString(R.string.offline_camera_not_share));
                    return;
                } else {
                    com.tplink.iot.viewmodel.home.m.f(getActivity(), arrayList5, getString(R.string.share_device_share_device_unable_share), getString(R.string.device_share_camera_list_cannot_share));
                    return;
                }
            }
        }
        if (arrayList.size() > 0) {
            if (list.size() == 1) {
                dg(arrayList);
                return;
            } else {
                Lg(arrayList);
                return;
            }
        }
        if (arrayList2.size() <= 0) {
            bg(list);
        } else if (list.size() == 1) {
            Pg(arrayList2.get(0));
        } else {
            Jg(arrayList2);
        }
    }

    private void qf(ALKasaDevice aLKasaDevice) {
        ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(aLKasaDevice.getDeviceIdMD5(), KasaProviderRepository.class)).u0().M0(new j(aLKasaDevice));
    }

    private void tf(List<String> list, List<String> list2) {
        FamilyInfo familyInfoUd = ud();
        if (familyInfoUd != null && !TextUtils.isEmpty(familyInfoUd.getId()) && (!list.isEmpty() || !list2.isEmpty())) {
            DeviceMoveActivity.oh(getContext(), familyInfoUd.getId(), list, list2);
        }
        fa();
    }

    private boolean ve(@Nullable BaseALIoTDevice baseALIoTDevice) {
        return baseALIoTDevice != null && (baseALIoTDevice instanceof ALCameraDevice) && ((ALCameraDevice) baseALIoTDevice).isBatteryEmpty();
    }

    private void wf(List<nt.g> list) {
        List<String> listB;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                String strH = ((LocalDeviceBean) gVar).h();
                if (!TextUtils.isEmpty(strH)) {
                    arrayList.add(strH);
                    if (z.l(TPIoTClientManager.W0(ac0.a.h(strH))) || qs.a.f87274a.h(strH)) {
                        arrayList3.add(strH);
                    } else if (td0.b.y(t7.a.d(strH))) {
                        arrayList4.add(strH);
                    }
                }
            } else if (gVar instanceof HomeGroupBean) {
                String strI = ((HomeGroupBean) gVar).i();
                if (!TextUtils.isEmpty(strI)) {
                    arrayList2.add(strI);
                }
            }
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (String str : arrayList) {
            if (z.m(str) || qs.a.f87274a.h(str)) {
                if (z.m(str)) {
                    List<String> listB2 = z.b(str);
                    if (listB2 != null) {
                        for (String str2 : listB2) {
                            if (!arrayList3.contains(str2) && !arrayList5.contains(str2)) {
                                arrayList5.add(str2);
                                z11 = true;
                            }
                        }
                    }
                } else {
                    qs.a aVar = qs.a.f87274a;
                    if (aVar.h(str) && (listB = aVar.b(str)) != null) {
                        for (String str3 : listB) {
                            if (!arrayList3.contains(str3) && !arrayList5.contains(str3)) {
                                arrayList5.add(str3);
                                z12 = true;
                            }
                        }
                    }
                }
            } else if (td0.b.y(t7.a.d(str))) {
                DeviceContext deviceContextD = t7.a.d(str);
                for (DeviceContext deviceContext : t7.a.c(td0.b.i(deviceContextD))) {
                    if (!arrayList4.contains(deviceContext.getDeviceId()) && !arrayList5.contains(deviceContext.getDeviceId())) {
                        arrayList5.add(deviceContext.getDeviceId());
                        if (td0.b.I(deviceContextD)) {
                            z11 = true;
                            z13 = true;
                        } else {
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11 || z12) {
            new TPMaterialDialogV2.Builder(getContext()).j(yd(z12, z13)).l(R.string.text_deselect_all, R.color.common_tplink_light_gray, new d(arrayList4, arrayList3)).o(R.string.common_ok, R.color.common_iot_main_blue, new c(arrayList5)).g(8, 8).setCancelable(false).c(false).create().show();
        } else {
            tf(arrayList, arrayList2);
        }
    }

    private boolean xe(List<BaseALIoTDevice> list) {
        Iterator<BaseALIoTDevice> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isTapoCamera()) {
                return true;
            }
        }
        return false;
    }

    private String yd(boolean z11, boolean z12) {
        return z11 ? getString(R.string.all_switch_strip_child_devices_selected_msg) : z12 ? getString(R.string.all_power_strip_child_devices_selected_msg) : getString(R.string.all_multi_outlet_child_devices_selected_msg);
    }

    private void yg() {
        dh(getString(R.string.home_move_device_unable_move), getString(R.string.share_device_share_device_unable_share_check));
    }

    private void zg(List<BaseALIoTDevice> list, String str, String str2) {
        com.tplink.iot.viewmodel.home.m.z(getActivity(), list, str, str2);
    }

    protected abstract void Bf();

    public boolean Cd(BaseALIoTDevice baseALIoTDevice) {
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        if (baseALIoTDevice.isTapoCamera()) {
            if (com.tplink.iot.viewmodel.home.m.J(getActivity(), deviceIdMD5, getFragmentManager())) {
                return false;
            }
            if (!baseALIoTDevice.isSubDevice()) {
                return Ed(deviceIdMD5);
            }
            String parentDeviceIDMD5 = baseALIoTDevice.getParentDeviceIDMD5();
            if ((TextUtils.isEmpty(parentDeviceIDMD5) || TPIoTClientManager.W0(parentDeviceIDMD5) == null) ? false : com.tplink.iot.viewmodel.home.m.J(getActivity(), parentDeviceIDMD5, getFragmentManager())) {
                return false;
            }
            return Ed(deviceIdMD5);
        }
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            return com.tplink.iot.devicecommon.utils.a.a(getActivity(), baseALIoTDevice);
        }
        ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
        if (aLKasaDevice.isKasaCamera() && td0.b.w(aLKasaDevice.getDeviceContext())) {
            com.tplink.iot.viewmodel.home.m.y(getFragmentManager());
            return false;
        }
        if (!aLKasaDevice.isKasaRE()) {
            return y00.a.a(getActivity(), aLKasaDevice);
        }
        qf(aLKasaDevice);
        return false;
    }

    protected abstract void Ff();

    protected void Gd(final LocalDeviceBean localDeviceBean, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        if (baseALIoTDeviceG == null) {
            return;
        }
        DeviceContext deviceContextD = baseALIoTDeviceG.isKasa() ? t7.a.d(baseALIoTDeviceG.getDeviceId()) : null;
        String deviceIdMD5 = baseALIoTDeviceG.getDeviceIdMD5();
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        Vf(false, deviceIdMD5);
        if (baseALIoTDeviceG instanceof ALCameraDevice) {
            ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceG;
            if (aLCameraDevice.isCameraLocked()) {
                com.tplink.iot.viewmodel.home.m.g(getActivity(), aLCameraDevice.getLockMessage());
                return;
            }
        }
        if (baseALIoTDeviceG.isOnline()) {
            if (ve(baseALIoTDeviceG)) {
                ew.e.g(getActivity(), baseALIoTDeviceG);
                return;
            } else if (td0.b.D(deviceContextD)) {
                ((MainActivity) requireActivity()).di(deviceContextD.getDeviceId());
                return;
            } else {
                if (Cd(baseALIoTDeviceG)) {
                    Ff();
                    return;
                }
                return;
            }
        }
        if (baseALIoTDeviceG.isDeviceOffLine()) {
            if (z11) {
                if (com.tplink.libbaseui.base.core.m.i()) {
                    com.tplink.iot.viewmodel.home.m.w(requireActivity(), baseALIoTDeviceG.getDeviceId());
                } else {
                    com.tplink.iot.viewmodel.home.m.u(requireActivity(), baseALIoTDeviceG.getDeviceId());
                }
            } else if (com.tplink.libbaseui.base.core.m.i()) {
                com.tplink.iot.viewmodel.home.m.v(requireActivity(), baseALIoTDeviceG.getDeviceId(), new KasaHomeOfflineDeviceActionSheet.a() { // from class: jv.d
                    @Override // com.tplink.iot.kasahome.dialog.KasaHomeOfflineDeviceActionSheet.a
                    public final void a() {
                        this.f80300a.Fe(localDeviceBean);
                    }
                }, null);
            } else {
                com.tplink.iot.viewmodel.home.m.l(requireActivity(), baseALIoTDeviceG.getDeviceId(), new HomeOfflineDeviceActionSheet.a() { // from class: jv.e
                    @Override // com.tplink.iot.view.home.dialog.HomeOfflineDeviceActionSheet.a
                    public final void a() {
                        this.f80302a.Ke(localDeviceBean);
                    }
                }, null);
            }
            jf(deviceIdMD5);
        }
    }

    public abstract void If(List<nt.g> list);

    protected void Ld(HomeGroupBean homeGroupBean) {
        GroupBean groupBeanH = homeGroupBean.h();
        if (groupBeanH == null || TextUtils.isEmpty(groupBeanH.getGroupId())) {
            return;
        }
        if (groupBeanH.isOnline() || groupBeanH.isPartOffline()) {
            GroupDetailActivity.yh(getContext(), groupBeanH.getGroupId());
        } else if (groupBeanH.isOffLine()) {
            ng();
        } else if (groupBeanH.isEmpty()) {
            lg(homeGroupBean);
        }
    }

    public abstract void Lf(String str, boolean z11);

    public abstract void Pf(List<nt.g> list);

    protected void Sd(LocalDeviceBean localDeviceBean, boolean z11) {
        BaseALIoTDevice baseALIoTDeviceG = localDeviceBean.g();
        if (baseALIoTDeviceG == null) {
            return;
        }
        String deviceIdMD5 = baseALIoTDeviceG.getDeviceIdMD5();
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        if (z.a(baseALIoTDeviceG, EnumOverheatStatus.COOL_DOWN)) {
            z.o(baseALIoTDeviceG.getDeviceId());
        }
        if (y.a(baseALIoTDeviceG, EnumPowerProtectionStatus.OVERLOADED)) {
            y.u(baseALIoTDeviceG.getDeviceIdMD5());
        }
        Wf(deviceIdMD5, z11);
        Xf(baseALIoTDeviceG);
        baseALIoTDeviceG.setDeviceOn(z11);
        Bf();
        nf(baseALIoTDeviceG, z11);
    }

    public abstract void Sf(List<String> list);

    protected abstract void Vf(boolean z11, String str);

    protected void Wd(HomeGroupBean homeGroupBean, boolean z11) {
        GroupBean groupBeanH;
        if (homeGroupBean == null || homeGroupBean.h() == null || (groupBeanH = homeGroupBean.h()) == null) {
            return;
        }
        ((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).k0(groupBeanH.getGroupId(), z11);
    }

    protected abstract void Wf(String str, boolean z11);

    protected abstract void Xf(BaseALIoTDevice baseALIoTDevice);

    protected void ag(List<nt.g> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                BaseALIoTDevice baseALIoTDeviceG = ((LocalDeviceBean) gVar).g();
                if (baseALIoTDeviceG != null) {
                    arrayList.add(baseALIoTDeviceG);
                }
            } else {
                qb0.a.e("bean is not device");
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        pe(arrayList);
    }

    protected void eh(final LocalDeviceBean localDeviceBean) {
        TapoDeviceRemoveKasaPromptFragment tapoDeviceRemoveKasaPromptFragmentSd = TapoDeviceRemoveKasaPromptFragment.sd(localDeviceBean.h());
        tapoDeviceRemoveKasaPromptFragmentSd.td(new TapoDeviceRemoveKasaPromptFragment.b() { // from class: jv.g
            @Override // com.tplink.iot.kasahome.view.dialog.TapoDeviceRemoveKasaPromptFragment.b
            public final void a(String str) {
                this.f80305a.ff(localDeviceBean, str);
            }
        });
        if (isAdded()) {
            tapoDeviceRemoveKasaPromptFragmentSd.showSingle(getParentFragmentManager());
        }
    }

    public abstract void fa();

    protected abstract void jf(String str);

    protected abstract void nf(BaseALIoTDevice baseALIoTDevice, boolean z11);

    public abstract void pd(List<nt.g> list);

    protected void qd(List<nt.g> list) {
        GroupBean groupBeanH;
        ArrayList arrayList = new ArrayList();
        for (nt.g gVar : list) {
            if (gVar instanceof LocalDeviceBean) {
                BaseALIoTDevice baseALIoTDeviceG = ((LocalDeviceBean) gVar).g();
                if (baseALIoTDeviceG != null && baseALIoTDeviceG.isSupportIoTCloud() && !baseALIoTDeviceG.isCommonDevice()) {
                    arrayList.add(gVar);
                }
            } else if ((gVar instanceof HomeGroupBean) && (groupBeanH = ((HomeGroupBean) gVar).h()) != null && !groupBeanH.isCommon()) {
                arrayList.add(gVar);
            }
        }
        if (!arrayList.isEmpty()) {
            pd(arrayList);
        }
        fa();
    }

    protected void rd(List<nt.g> list) {
        if (list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            ce(list.get(0));
        } else {
            Od(list);
        }
    }

    public void re(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).b3();
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            ((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext().setDeviceCheckState(1);
            AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("TAG_WIRING_ISSUE_DIALOG");
            if (alertStyleDialogFragmentGd == null) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_wiring_issue_alert_msg, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.message)).setText(getContext().getString(R.string.ks230_wiring_state_abnormal_alert_msg, baseALIoTDeviceW0.getDeviceName()));
                alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", "", AlertStyleDialogFragment.Lc(getContext()).setCancelable(false).setView(viewInflate).setPositiveButton(R.string.text_troubleshooting, new a(baseALIoTDeviceW0)).setNegativeButton(R.string.text_later, (DialogInterface.OnClickListener) null));
            }
            if (alertStyleDialogFragmentGd.isVisible()) {
                return;
            }
            alertStyleDialogFragmentGd.sd(getActivity(), "TAG_WIRING_ISSUE_DIALOG");
        }
    }

    protected void sd(List<nt.g> list) {
        if (list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            le(list.get(0));
        } else {
            je(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: sg, reason: merged with bridge method [inline-methods] */
    public void Ke(nt.g gVar) {
        final HomeItemRemoveFragment homeItemRemoveFragmentJd = HomeItemRemoveFragment.jd(gVar instanceof LocalDeviceBean ? ((LocalDeviceBean) gVar).h() : gVar instanceof HomeGroupBean ? ((HomeGroupBean) gVar).i() : "", gVar instanceof HomeGroupBean);
        homeItemRemoveFragmentJd.pd(new HomeItemRemoveFragment.b() { // from class: jv.a
            @Override // com.tplink.iot.view.home.dialog.HomeItemRemoveFragment.b
            public final void a(boolean z11, String str) {
                this.f80294a.Ye(homeItemRemoveFragmentJd, z11, str);
            }
        });
        if (isAdded()) {
            homeItemRemoveFragmentJd.showSingle(getParentFragmentManager());
        }
    }

    public abstract void td(List<String> list);

    protected void tg(List<nt.g> list) {
        String string;
        String string2;
        String string3 = getString(R.string.home_item_remove_tips);
        boolean z11 = false;
        boolean z12 = false;
        for (nt.g gVar : list) {
            if (gVar instanceof HomeGroupBean) {
                z12 = true;
            } else if (gVar instanceof LocalDeviceBean) {
                z11 = true;
            }
        }
        if (z11 && z12) {
            string = getString(R.string.home_select_devices_and_group_tips1);
            string2 = getString(R.string.home_select_devices_and_group_tips2);
        } else {
            if (z12) {
                string3 = getString(R.string.home_select_group);
            } else if (z11) {
                string = getString(R.string.home_item_remove_tips_v2);
                string2 = getString(R.string.home_item_remove_tips_v2_tips2);
            }
            string2 = string3;
            string = "";
        }
        new TPMaterialDialogV2.Builder(getActivity()).t(string).k(string2, R.color.common_iot_dark_black).o(R.string.common_remove, R.color.common_iot_red, new b(list)).l(R.string.common_cancel, R.color.common_iot_light_black, null).setCancelable(false).c(false).g(8, 8).show();
    }

    public abstract FamilyInfo ud();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: vg, reason: merged with bridge method [inline-methods] */
    public void Fe(nt.g gVar) {
        String strH = gVar instanceof LocalDeviceBean ? ((LocalDeviceBean) gVar).h() : "";
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        TapoDeviceRemoveKasaPromptFragment tapoDeviceRemoveKasaPromptFragmentSd = TapoDeviceRemoveKasaPromptFragment.sd(strH);
        tapoDeviceRemoveKasaPromptFragmentSd.td(new TapoDeviceRemoveKasaPromptFragment.b() { // from class: jv.f
            @Override // com.tplink.iot.kasahome.view.dialog.TapoDeviceRemoveKasaPromptFragment.b
            public final void a(String str) {
                this.f80304a.Ze(str);
            }
        });
        if (isAdded()) {
            tapoDeviceRemoveKasaPromptFragmentSd.showSingle(getParentFragmentManager());
        }
    }
}
