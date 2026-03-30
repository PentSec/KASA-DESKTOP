package a20;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import df0.g;
import java.util.List;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: KasaWidgetApi.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static Drawable d(Context context, String str) {
        return k80.a.f80703l.V(context, str);
    }

    public static q<List<LightState>> e(String str, boolean z11) {
        return ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(str, KasaProviderRepository.class)).b0(((ALKasaDevice) TPIoTClientManager.W0(str)).getLocalIoTDevice(), z11);
    }

    public static q<List<Activity>> f(String str, Long l11, boolean z11) {
        return ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(str, KasaProviderRepository.class)).W(((ALKasaDevice) TPIoTClientManager.W0(str)).getLocalIoTDevice(), l11, z11);
    }

    public static q<Boolean> g(String str) {
        return ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(str, KasaProviderRepository.class)).c0(((ALKasaDevice) TPIoTClientManager.W0(str)).getLocalIoTDevice(), a.b(a.a()));
    }

    public static boolean h(ALKasaDevice aLKasaDevice) {
        return ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(aLKasaDevice.getDeviceIdMD5(), KasaProviderRepository.class)).e0(aLKasaDevice.getLocalIoTDevice());
    }

    public static boolean i(DeviceContext deviceContext) {
        return k80.a.f80703l.Y(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(r rVar) throws Exception {
        rVar.onNext(Boolean.TRUE);
        rVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(ALKasaDevice aLKasaDevice, boolean z11, final r rVar) throws Exception {
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).n1(aLKasaDevice.getDeviceIdMD5()).P(aLKasaDevice, z11).E(new df0.a() { // from class: a20.c
            @Override // df0.a
            public final void run() throws Exception {
                e.j(rVar);
            }
        }, new g() { // from class: a20.d
            @Override // df0.g
            public final void accept(Object obj) {
                rVar.onError((Throwable) obj);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public static q<Boolean> m(final ALKasaDevice aLKasaDevice, final boolean z11) {
        return q.o(new s() { // from class: a20.b
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                e.l(aLKasaDevice, z11, rVar);
            }
        });
    }

    public static q<Boolean> n(String str, LightState lightState) {
        return ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(str, KasaProviderRepository.class)).G0(((ALKasaDevice) TPIoTClientManager.W0(str)).getLocalIoTDevice(), lightState);
    }
}
