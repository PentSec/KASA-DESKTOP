package ad0;

import a20.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.g;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import ze0.q;

/* JADX INFO: compiled from: WidgetBulbUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: compiled from: WidgetBulbUtils.java */
    class a implements g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f344a;

        a(c cVar) {
            this.f344a = cVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            c cVar = this.f344a;
            if (cVar != null) {
                cVar.D1(th2);
            }
        }
    }

    /* JADX INFO: renamed from: ad0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WidgetBulbUtils.java */
    class C0008b implements g<DeviceLocationInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f346b;

        /* JADX INFO: renamed from: ad0.b$b$a */
        /* JADX INFO: compiled from: WidgetBulbUtils.java */
        class a implements df0.a {
            a() {
            }

            @Override // df0.a
            public void run() throws Exception {
                c cVar = C0008b.this.f346b;
                if (cVar != null) {
                    cVar.C1();
                }
            }
        }

        /* JADX INFO: renamed from: ad0.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WidgetBulbUtils.java */
        class C0009b implements g<Throwable> {
            C0009b() {
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                c cVar = C0008b.this.f346b;
                if (cVar != null) {
                    cVar.D1(th2);
                }
            }
        }

        C0008b(String str, c cVar) {
            this.f345a = str;
            this.f346b = cVar;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceLocationInfo deviceLocationInfo) throws Exception {
            if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                c cVar = this.f346b;
                if (cVar != null) {
                    cVar.D1(new Throwable("devicelocation info is null"));
                    return;
                }
                return;
            }
            int iIntValue = deviceLocationInfo.getLatitude().intValue();
            int iIntValue2 = deviceLocationInfo.getLongitude().intValue();
            if (b.d(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue))) {
                ((LightStripRepository) d.h(this.f345a, LightStripRepository.class)).setGeographicLocation(iIntValue2, iIntValue).m(new C0009b()).D(new a());
                return;
            }
            c cVar2 = this.f346b;
            if (cVar2 != null) {
                cVar2.D1(new Throwable("location invalid"));
            }
        }
    }

    /* JADX INFO: compiled from: WidgetBulbUtils.java */
    public interface c {
        void C1();

        void D1(Throwable th2);
    }

    public static Bitmap a(String str, Context context) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        Drawable drawableD = baseALIoTDeviceW0 instanceof ALKasaDevice ? e.d(context, str) : (!(baseALIoTDeviceW0 instanceof ALCameraDevice) && (baseALIoTDeviceW0 instanceof ALIoTDevice)) ? f30.d.d(context, str) : null;
        return drawableD == null ? ((BitmapDrawable) context.getDrawable(zc0.c.widget_list_bulb_avatar)).getBitmap() : ed0.b.a(drawableD);
    }

    public static q<BrightnessPresetsBean> b(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 == null ? q.h0(new BrightnessPresetsBean()) : baseALIoTDeviceW0.isTapoBulb() ? f30.d.e(str) : baseALIoTDeviceW0.isTapoRemodelKasaDimmer() ? f30.d.f(str) : q.h0(new BrightnessPresetsBean());
    }

    public static boolean c(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 instanceof ALKasaDevice) {
            return e.h((ALKasaDevice) baseALIoTDeviceW0);
        }
        if (!(baseALIoTDeviceW0 instanceof ALCameraDevice) && (baseALIoTDeviceW0 instanceof ALIoTDevice)) {
            return f30.d.g((ALIoTDevice) baseALIoTDeviceW0);
        }
        return false;
    }

    public static boolean d(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return false;
        }
        return (-1800000 <= num.intValue() && num.intValue() <= 1800000 && -900000 <= num2.intValue() && num2.intValue() <= 900000) && (num2.intValue() != 0 || num.intValue() != 0);
    }

    public static void e(String str, Context context, c cVar) {
        if (m00.a.a(context)) {
            m00.c.h().g(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME).o0(bf0.a.a()).G(new C0008b(str, cVar)).E(new a(cVar)).L0();
        } else if (cVar != null) {
            cVar.D1(new Throwable("no permission"));
        }
    }
}
