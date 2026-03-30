package ha;

import android.content.Context;
import android.util.Log;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.devices.DeviceContext;
import f00.EventValuePair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AppSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<ha.b> implements ha.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f77110d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppSettingsManager f77111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private vm.f f77112c;

    /* JADX INFO: compiled from: AppSettingPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            List listI8 = c.this.I8(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().Kg();
                if (listI8.size() > 0) {
                    c.this.B8().dd(listI8.size());
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f77110d, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77110d, "onFailed create or update location lat long for devices");
        }
    }

    /* JADX INFO: compiled from: AppSettingPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Location f77114c;

        b(Location location) {
            this.f77114c = location;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f77110d, String.format("onComplete Update location with new lat %s and lon %s", String.valueOf(this.f77114c.getLatitude()), String.valueOf(this.f77114c.getLongitude())));
            f00.c.l("account_opt", "change_location", new EventValuePair[0]);
            if (c.this.C8()) {
                c.this.B8().j();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f77110d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().showMessage(iOTResponse.getMsg());
                c.this.B8().v(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77110d, "onFailed create or update location lat long");
            if (c.this.C8()) {
                c.this.B8().showMessage(iOTResponse.getMsg());
                c.this.B8().v(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().v(false);
            }
        }
    }

    public c(AppSettingsManager appSettingsManager, vm.f fVar) {
        this.f77111b = appSettingsManager;
        this.f77112c = fVar;
    }

    private boolean F8(String str, String str2) {
        try {
            double dDoubleValue = Double.valueOf(str).doubleValue();
            return dDoubleValue == Double.valueOf(str2).doubleValue() && dDoubleValue == 0.0d;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r7.doubleValue() <= 90.0d) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int G8(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.trim()
            int r0 = com.tplink.common.i.a(r0)
            r1 = 5002(0x138a, float:7.009E-42)
            switch(r0) {
                case 5000: goto L18;
                case 5001: goto L15;
                case 5002: goto L14;
                default: goto Ld;
            }
        Ld:
            if (r0 != 0) goto L36
            java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L35
            goto L1b
        L14:
            return r1
        L15:
            r7 = 5001(0x1389, float:7.008E-42)
            return r7
        L18:
            r7 = 5000(0x1388, float:7.006E-42)
            return r7
        L1b:
            double r2 = r7.doubleValue()
            r4 = -4587338432941916160(0xc056800000000000, double:-90.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L35
            double r2 = r7.doubleValue()
            r4 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L36
        L35:
            return r1
        L36:
            java.lang.String r7 = ha.c.f77110d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Latitude error code "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.tplink.hellotp.util.r.e(r7, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.c.G8(java.lang.String):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r7.doubleValue() <= 180.0d) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int H8(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.trim()
            int r0 = com.tplink.common.i.a(r0)
            r1 = 5002(0x138a, float:7.009E-42)
            switch(r0) {
                case 5000: goto L18;
                case 5001: goto L15;
                case 5002: goto L14;
                default: goto Ld;
            }
        Ld:
            if (r0 != 0) goto L36
            java.lang.Double r7 = java.lang.Double.valueOf(r7)     // Catch: java.lang.NumberFormatException -> L35
            goto L1b
        L14:
            return r1
        L15:
            r7 = 5001(0x1389, float:7.008E-42)
            return r7
        L18:
            r7 = 5000(0x1388, float:7.006E-42)
            return r7
        L1b:
            double r2 = r7.doubleValue()
            r4 = -4582834833314545664(0xc066800000000000, double:-180.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L35
            double r2 = r7.doubleValue()
            r4 = 4640537203540230144(0x4066800000000000, double:180.0)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L36
        L35:
            return r1
        L36:
            java.lang.String r7 = ha.c.f77110d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Longtitute error code "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.tplink.hellotp.util.r.e(r7, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.c.H8(java.lang.String):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<IOTResponse> I8(IOTResponse iOTResponse) {
        List<IOTResponse> list = (List) iOTResponse.getData();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (IOTResponse iOTResponse2 : list) {
                if (iOTResponse2.getStatus() == IOTResponseStatus.ERROR || iOTResponse2.getStatus() == IOTResponseStatus.FAILED) {
                    arrayList.add(iOTResponse2);
                }
            }
        }
        return arrayList;
    }

    public void J8(double d11, double d12) {
        Location location = new Location();
        location.setLatitude(Double.valueOf(d11));
        location.setLongitude(Double.valueOf(d12));
        this.f77112c.e(location, new b(location));
    }

    @Override // ha.a
    public void j8(Context context, List<DeviceContext> list) {
        r.e(f77110d, "set location to all device");
        try {
            this.f77111b.j(list, this.f77112c.g(), new a());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
            if (C8()) {
                B8().showMessage("there are unknown device in your device list");
            }
        }
    }

    @Override // ha.a
    public int l0(String str, String str2) {
        return G8(str) != 0 ? G8(str) : H8(str2) != 0 ? H8(str2) : F8(str, str2) ? 1002 : 0;
    }

    @Override // ha.a
    public Location u1() {
        return this.f77112c.g();
    }

    @Override // ha.a
    public void w7(String str, String str2) {
        if (l0(str, str2) == 0) {
            J8(Double.valueOf(str).doubleValue(), Double.valueOf(str2).doubleValue());
        }
    }
}
