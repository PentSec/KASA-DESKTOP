package com.tplink.iot.viewmodel.quicksetup.switchstrip;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripQuickSetupRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;
import s7.b;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class SwitchStripQuickSetupViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private SwitchStripQuickSetupRepository f62149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FamilyManagerRepository f62150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<IoTWiFiSwitchDevice> f62151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<a> f62152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<n<Boolean>> f62153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62154g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f62155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f62156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f62157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f62158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f62159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f62160f;

        public a(String str, String str2, String str3, String str4, String str5) {
            this.f62155a = str;
            this.f62156b = str2;
            this.f62157c = str3;
            this.f62158d = str4;
            this.f62159e = str5;
        }

        public void a(String str) {
            this.f62160f = str;
        }
    }

    public SwitchStripQuickSetupViewModel(@NonNull Application application) {
        super(application);
        this.f62148a = "";
        this.f62151d = null;
        this.f62152e = new ArrayList();
        this.f62153f = new MutableLiveData<>();
        this.f62154g = 0;
        this.f62150c = (FamilyManagerRepository) b.a(u10.a.g(), FamilyManagerRepository.class);
    }

    private String o(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        return EnumDeviceType.fromType(ioTWiFiSwitchDevice.getType()) == EnumDeviceType.TAPO_BULB ? EnumBulbAvatarType.BULB.getName() : EnumIoTAvatarType.PLUG.getName();
    }

    private String p(IoTWiFiSwitchDevice ioTWiFiSwitchDevice, int i11) {
        return EnumDeviceType.fromType(ioTWiFiSwitchDevice.getType()) == EnumDeviceType.TAPO_BULB ? getApplication().getString(R.string.iot_night_light) : getApplication().getString(R.string.smart_plug_prefix, String.valueOf(i11));
    }

    private void q(@NonNull List<IoTWiFiSwitchDevice> list) {
        this.f62151d = list;
        int i11 = 1;
        for (IoTWiFiSwitchDevice ioTWiFiSwitchDevice : list) {
            a aVar = new a(ioTWiFiSwitchDevice.getDeviceId(), p(ioTWiFiSwitchDevice, i11), o(ioTWiFiSwitchDevice), ioTWiFiSwitchDevice.getModel(), ioTWiFiSwitchDevice.getType());
            aVar.a(ioTWiFiSwitchDevice.getSpecs());
            this.f62152e.add(aVar);
            i11++;
        }
    }

    public SwitchStripQuickSetupViewModel(@NonNull Application application, ThingContext thingContext) {
        super(application);
        this.f62148a = "";
        this.f62151d = null;
        this.f62152e = new ArrayList();
        this.f62153f = new MutableLiveData<>();
        this.f62154g = 0;
        this.f62149b = (SwitchStripQuickSetupRepository) d.c(thingContext, SwitchStripQuickSetupRepository.class);
        this.f62150c = (FamilyManagerRepository) b.a(u10.a.g(), FamilyManagerRepository.class);
        this.f62148a = thingContext.getDeviceIdMD5();
        q(this.f62149b.B1());
    }
}
