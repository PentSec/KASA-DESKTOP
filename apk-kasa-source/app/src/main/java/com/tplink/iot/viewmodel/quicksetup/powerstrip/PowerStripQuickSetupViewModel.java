package com.tplink.iot.viewmodel.quicksetup.powerstrip;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.view.quicksetup.base.l;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotapi.repository.parent.PowerStripQuickSetupRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripQuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import df0.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import s7.b;
import yc0.c;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripQuickSetupViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f61923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private PowerStripQuickSetupRepository f61924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SwitchStripQuickSetupRepository f61925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FamilyManagerRepository f61926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f61927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private QuickSetupInfoBundle f61928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<IoTPowerStripDevice> f61929g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<IoTWiFiSwitchDevice> f61930i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<a> f61931k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f61932o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<n<Boolean>> f61933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61934q;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f61935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f61936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f61937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f61939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f61940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f61941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f61942h;

        public a() {
        }

        public String a() {
            return this.f61937c;
        }

        public String b() {
            return this.f61942h;
        }

        public String c() {
            return this.f61935a;
        }

        public String d() {
            return this.f61939e;
        }

        public String e() {
            return this.f61936b;
        }

        public int f() {
            return this.f61938d;
        }

        public String g() {
            return this.f61941g;
        }

        public String h() {
            return this.f61940f;
        }

        public void i(String str) {
            this.f61937c = str;
        }

        public void j(String str) {
            this.f61936b = str;
        }

        public void k(String str) {
            this.f61941g = str;
        }

        public a(String str, String str2, String str3, int i11, String str4, String str5) {
            this.f61935a = str;
            this.f61936b = str2;
            this.f61937c = str3;
            this.f61938d = i11;
            this.f61939e = str4;
            this.f61940f = str5;
        }

        public a(String str, String str2, String str3, int i11, String str4, String str5, String str6) {
            this.f61935a = str;
            this.f61936b = str2;
            this.f61937c = str3;
            this.f61938d = i11;
            this.f61939e = str4;
            this.f61940f = str5;
            this.f61942h = str6;
        }
    }

    public PowerStripQuickSetupViewModel(@NonNull Application application) {
        super(application);
        this.f61923a = "";
        this.f61929g = null;
        this.f61930i = null;
        this.f61931k = new ArrayList();
        this.f61932o = "";
        this.f61933p = new MutableLiveData<>();
        this.f61934q = 0;
        this.f61926d = (FamilyManagerRepository) b.a(u10.a.g(), FamilyManagerRepository.class);
    }

    private void A(@NonNull List<IoTPowerStripDevice> list) {
        this.f61929g = list;
        int i11 = 1;
        for (IoTPowerStripDevice ioTPowerStripDevice : list) {
            a aVar = new a(ioTPowerStripDevice.getDeviceId(), t(ioTPowerStripDevice, i11), s(ioTPowerStripDevice), ioTPowerStripDevice.getPosition().intValue(), ioTPowerStripDevice.getModel(), ioTPowerStripDevice.getType());
            aVar.k(ioTPowerStripDevice.getSpecs());
            this.f61931k.add(aVar);
            i11++;
        }
    }

    private void B(@NonNull List<IoTWiFiSwitchDevice> list) {
        this.f61930i = list;
        int i11 = 0;
        for (IoTWiFiSwitchDevice ioTWiFiSwitchDevice : list) {
            i11++;
            a aVar = new a(ioTWiFiSwitchDevice.getDeviceId(), t(ioTWiFiSwitchDevice, i11), s(ioTWiFiSwitchDevice), i11, ioTWiFiSwitchDevice.getModel(), ioTWiFiSwitchDevice.getType(), ioTWiFiSwitchDevice.getCategory());
            aVar.k(ioTWiFiSwitchDevice.getSpecs());
            this.f61931k.add(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f61933p.postValue(new n<>(0, Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        this.f61933p.postValue(new n<>(1, null));
    }

    private String s(LocalIoTBaseDevice localIoTBaseDevice) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(localIoTBaseDevice.getType());
        return enumDeviceTypeFromType == EnumDeviceType.TAPO_BULB ? EnumBulbAvatarType.BULB.getName() : (enumDeviceTypeFromType == EnumDeviceType.TAPO_SWITCH || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH) ? l.n(localIoTBaseDevice.getModel()) ? EnumSwitchAvatarType.SWITCH_KS240.getValue() : EnumSwitchAvatarType.SWITCH_S500.getValue() : EnumIoTAvatarType.PLUG.getName();
    }

    private String t(LocalIoTBaseDevice localIoTBaseDevice, int i11) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(localIoTBaseDevice.getType());
        String strValueOf = String.valueOf(i11);
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_BULB) {
            return getApplication().getString(R.string.iot_night_light);
        }
        if (enumDeviceTypeFromType != EnumDeviceType.TAPO_REMODEL_KASA_SWITCH && enumDeviceTypeFromType != EnumDeviceType.TAPO_SWITCH) {
            return getApplication().getString(R.string.smart_plug_prefix, strValueOf);
        }
        EnumIoTCategory enumIoTCategoryFromString = EnumIoTCategory.fromString(((IoTWiFiSwitchDevice) localIoTBaseDevice).getCategory());
        return EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN == enumIoTCategoryFromString ? getApplication().getString(R.string.ceiling_fan) : EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER == enumIoTCategoryFromString ? getApplication().getString(R.string.dimmer_switch) : getApplication().getString(R.string.iot_switch_x, Integer.valueOf(i11));
    }

    private List<String> z() {
        ArrayList arrayList = new ArrayList();
        if (c.z(this.f61932o)) {
            List<IoTWiFiSwitchDevice> list = this.f61930i;
            if (list == null || list.isEmpty()) {
                return arrayList;
            }
            Iterator<IoTWiFiSwitchDevice> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        } else {
            List<IoTPowerStripDevice> list2 = this.f61929g;
            if (list2 != null && !list2.isEmpty()) {
                Iterator<IoTPowerStripDevice> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getDeviceId());
                }
            }
        }
        return arrayList;
    }

    public void E(boolean z11) {
        if (this.f61924b == null) {
            qb0.a.f("PowerStripObd", "setChildDeviceInfo null PowerStripRepository");
            this.f61933p.postValue(new n<>(1, null));
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (a aVar : this.f61931k) {
            DeviceInfoParams deviceInfoParams = new DeviceInfoParams(aVar.f61936b, aVar.f61937c);
            if (!z11) {
                deviceInfoParams.setLocation(w());
            }
            linkedHashMap.put(aVar.c(), deviceInfoParams);
        }
        qb0.a.f("PowerStripObd", "setChildDeviceInfo paramsList: " + xc0.b.k(linkedHashMap));
        this.f61924b.B1("set_device_info", Boolean.class, linkedHashMap).B(new df0.a() { // from class: bz.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f1526a.C();
            }
        }).E(new g() { // from class: bz.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1527a.D((Throwable) obj);
            }
        }).L0();
    }

    public void F() {
        boolean z11;
        String id2;
        String strW = w();
        String id3 = this.f61926d.d0() != null ? this.f61926d.d0().getId() : null;
        List<RoomInfo> listR = r();
        if (listR != null) {
            for (RoomInfo roomInfo : listR) {
                if (TextUtils.equals(roomInfo.getName(), strW)) {
                    id2 = roomInfo.getId();
                    z11 = false;
                    break;
                }
            }
            z11 = true;
            id2 = null;
        } else {
            z11 = true;
            id2 = null;
        }
        this.f61926d.Q(z(), id3, id2, strW, z11, true).C();
    }

    public void G(int i11) {
        this.f61934q = i11;
    }

    public void H(String str) {
        this.f61927e = str;
    }

    public void I(QuickSetupInfoBundle quickSetupInfoBundle) {
        this.f61928f = quickSetupInfoBundle;
    }

    public void J() {
        qb0.a.f("PowerStripObd", "setupPowerStripRepository deviceIdMD5: " + this.f61923a);
        this.f61924b = (PowerStripQuickSetupRepository) d.h(this.f61923a, PowerStripQuickSetupRepository.class);
    }

    public void K(String str) {
        this.f61932o = str;
        if (c.z(str)) {
            SwitchStripQuickSetupRepository switchStripQuickSetupRepository = (SwitchStripQuickSetupRepository) d.c(TPIoTClientManager.M1(this.f61923a), SwitchStripQuickSetupRepository.class);
            this.f61925c = switchStripQuickSetupRepository;
            B(switchStripQuickSetupRepository.D1());
        }
    }

    public int q() {
        return this.f61934q;
    }

    @Nullable
    public List<RoomInfo> r() {
        if (this.f61926d.d0() == null) {
            return null;
        }
        return this.f61926d.d0().getRooms();
    }

    public String u() {
        return this.f61923a;
    }

    public List<a> v() {
        return this.f61931k;
    }

    public String w() {
        return this.f61927e;
    }

    public MutableLiveData<n<Boolean>> y() {
        return this.f61933p;
    }

    public PowerStripQuickSetupViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f61923a = "";
        this.f61929g = null;
        this.f61930i = null;
        this.f61931k = new ArrayList();
        this.f61932o = "";
        this.f61933p = new MutableLiveData<>();
        this.f61934q = 0;
        this.f61924b = (PowerStripQuickSetupRepository) d.c(thingContext, PowerStripQuickSetupRepository.class);
        this.f61926d = (FamilyManagerRepository) b.a(u10.a.g(), FamilyManagerRepository.class);
        this.f61923a = thingContext.getDeviceIdMD5();
        A(this.f61924b.D1());
    }
}
