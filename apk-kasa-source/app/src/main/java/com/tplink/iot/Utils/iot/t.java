package com.tplink.iot.Utils.iot;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.iot.view.group.common.FailedDeviceAdapter;
import com.tplink.iot.view.group.detail.GroupDetailActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GroupUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class t {

    /* JADX INFO: compiled from: GroupUtils.java */
    class a implements TPMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f23520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f23521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DialogInterface.OnClickListener f23522c;

        /* JADX INFO: renamed from: com.tplink.iot.Utils.iot.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GroupUtils.java */
        class ViewOnClickListenerC0363a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f23523a;

            ViewOnClickListenerC0363a(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f23523a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23523a.dismiss();
                a.this.f23522c.onClick(this.f23523a, R.id.btn_positive);
            }
        }

        /* JADX INFO: compiled from: GroupUtils.java */
        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f23525a;

            b(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f23525a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23525a.dismiss();
            }
        }

        a(Activity activity, List list, DialogInterface.OnClickListener onClickListener) {
            this.f23520a = activity;
            this.f23521b = list;
            this.f23522c = onClickListener;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.failed_device_list);
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f23520a));
            FailedDeviceAdapter failedDeviceAdapter = new FailedDeviceAdapter(this.f23520a);
            recyclerView.setAdapter(failedDeviceAdapter);
            failedDeviceAdapter.o(this.f23521b);
            ((Button) view.findViewById(R.id.btn_positive)).setOnClickListener(new ViewOnClickListenerC0363a(tPMaterialDialogV2));
            ((Button) view.findViewById(R.id.btn_negative)).setOnClickListener(new b(tPMaterialDialogV2));
        }
    }

    public static String a(GroupInfo groupInfo) {
        return groupInfo == null ? "" : c(groupInfo.getFamilyId(), groupInfo.getRoomId());
    }

    public static String b(GroupBean groupBean) {
        return groupBean == null ? "" : c(groupBean.getFamilyId(), groupBean.getRoomId());
    }

    private static String c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        String strP0 = ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).p0(str, str2);
        return TextUtils.isEmpty(strP0) ? "" : strP0;
    }

    public static String d(Context context, String str) {
        return !TextUtils.isEmpty(str) ? str : context == null ? "" : context.getString(R.string.group);
    }

    public static List<nt.g> e(GroupInfo groupInfo) {
        BaseALIoTDevice baseALIoTDeviceW0;
        ArrayList arrayList = new ArrayList();
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames != null) {
            for (String str : thingNames) {
                if (!TextUtils.isEmpty(str) && (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str))) != null) {
                    arrayList.add(new LocalDeviceBean(baseALIoTDeviceW0));
                }
            }
        }
        com.tplink.iot.viewmodel.home.j.m(arrayList);
        return new ArrayList(arrayList);
    }

    public static void f(Activity activity, GroupInfo groupInfo) {
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return;
        }
        GroupDetailActivity.yh(activity, groupInfo.getId());
    }

    public static boolean g(GroupInfo groupInfo) {
        List<String> thingNames;
        if (groupInfo == null || (thingNames = groupInfo.getThingNames()) == null || thingNames.isEmpty()) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 instanceof ALIoTDevice) {
                ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDeviceS1;
                if (aLIoTDevice.isTapoBulb() && !aLIoTDevice.isSupportColor()) {
                    return false;
                }
            } else if (baseALIoTDeviceS1 instanceof ALKasaDevice) {
                DeviceContext deviceContextD = t7.a.d(baseALIoTDeviceS1.getDeviceId());
                if (td0.b.m(deviceContextD, "traits.devices.Brightness") && !td0.b.m(deviceContextD, "traits.devices.ColorSpectrum")) {
                    return false;
                }
            } else {
                continue;
            }
        }
        return true;
    }

    public static boolean h(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return true;
        }
        return baseALIoTDevice.getThingDevice() == null && baseALIoTDevice.getCloudIoTDevice() == null;
    }

    public static void i(GroupInfo groupInfo, ImageView imageView) {
        if (com.tplink.libbaseui.base.core.m.i()) {
            imageView.setImageResource(R.drawable.ic_groups_icon);
        } else {
            j(groupInfo, imageView);
        }
    }

    private static void j(GroupInfo groupInfo, ImageView imageView) {
        imageView.setImageResource(com.tplink.iot.Utils.iot.a.e(groupInfo != null ? EnumBulbAvatarType.fromString(groupInfo.getAvatarUrl()) : null, null));
    }

    public static void k(Activity activity, List<String> list, DialogInterface.OnClickListener onClickListener) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TPIoTClientManager.W0(ac0.a.h(it.next())));
        }
        new TPMaterialDialogV2.Builder(activity).d(R.layout.group_sync_failed_material_dialog).f(new a(activity, arrayList, onClickListener)).create().show();
    }
}
