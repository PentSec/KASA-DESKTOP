package r30;

import android.app.Application;
import android.net.Network;
import android.os.Trace;
import android.util.Base64;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtdp.bean.TDPKasaDevice;
import com.tplink.libtdp.bean.camera.TDPCameraDiscoverRequest;
import com.tplink.libtdp.bean.camera.TDPCameraEncryptResult;
import com.tplink.libtdp.bean.camera.TDPCameraResult;
import com.tplink.libtdp.bean.common.CommonTDPResult;
import com.tplink.libtdp.bean.iot.TDPIoTResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplink.tdp.bean.BaseTDPDevice;
import df0.l;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import ze0.q;

/* JADX INFO: compiled from: TDPNetworkService.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f87630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.reactivex.disposables.a f87631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private xc0.a f87632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ce0.k f87633d;

    /* JADX INFO: renamed from: r30.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TDPNetworkService.java */
    class C0698a implements l<List<TDPCameraResult>, List<TDPCameraResult>> {
        C0698a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<TDPCameraResult> apply(List<TDPCameraResult> list) throws Exception {
            return a.this.m(list);
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class b implements l<List<CommonTDPResult>, Map<String, ? extends TDPIoTDevice>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, ? extends TDPIoTDevice> apply(List<CommonTDPResult> list) throws Exception {
            HashMap map = new HashMap();
            Iterator<CommonTDPResult> it = list.iterator();
            while (it.hasNext()) {
                TDPIoTDevice tDPIoTDeviceH = a.this.h(it.next());
                map.put(tDPIoTDeviceH.getDeviceIdMd5(), tDPIoTDeviceH);
            }
            xc0.c.s(map.size());
            return map;
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class c implements l<List<CommonTDPResult>, List<CommonTDPResult>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<CommonTDPResult> apply(List<CommonTDPResult> list) throws Exception {
            return a.this.l(list, yc0.a.d());
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class d implements l<List<CommonTDPResult>, Map<String, ? extends TDPIoTDevice>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, ? extends TDPIoTDevice> apply(List<CommonTDPResult> list) throws Exception {
            HashMap map = new HashMap();
            Iterator<CommonTDPResult> it = list.iterator();
            while (it.hasNext()) {
                TDPIoTDevice tDPIoTDeviceH = a.this.h(it.next());
                map.put(tDPIoTDeviceH.getDeviceIdMd5(), tDPIoTDeviceH);
            }
            xc0.c.r(map.size());
            return map;
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class e implements l<List<CommonTDPResult>, List<CommonTDPResult>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<CommonTDPResult> apply(List<CommonTDPResult> list) throws Exception {
            return a.this.l(list, yc0.a.d());
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class f implements l<List<TDPIoTResult>, Map<String, TDPIoTDevice>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f87639a;

        f(List list) {
            this.f87639a = list;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TDPIoTDevice> apply(List<TDPIoTResult> list) throws Exception {
            return a.this.n(list, this.f87639a);
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class g implements df0.g<io.reactivex.disposables.b> {
        g() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            a.this.f87631b.c(bVar);
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class h implements l<List<TDPCameraResult>, Map<String, TDPCameraDevice>> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TDPCameraDevice> apply(List<TDPCameraResult> list) throws Exception {
            HashMap map = new HashMap();
            Iterator<TDPCameraResult> it = list.iterator();
            while (it.hasNext()) {
                TDPCameraDevice tDPCameraDeviceI = a.this.i(it.next());
                map.put(tDPCameraDeviceI.getDeviceIdMd5(), tDPCameraDeviceI);
            }
            return map;
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class i implements l<List<TDPCameraResult>, List<TDPCameraResult>> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<TDPCameraResult> apply(List<TDPCameraResult> list) throws Exception {
            return a.this.m(list);
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    class j implements l<List<TDPCameraResult>, Map<String, TDPCameraDevice>> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TDPCameraDevice> apply(List<TDPCameraResult> list) throws Exception {
            HashMap map = new HashMap();
            Iterator<TDPCameraResult> it = list.iterator();
            while (it.hasNext()) {
                TDPCameraDevice tDPCameraDeviceI = a.this.i(it.next());
                map.put(tDPCameraDeviceI.getDeviceIdMd5(), tDPCameraDeviceI);
            }
            return map;
        }
    }

    /* JADX INFO: compiled from: TDPNetworkService.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f87645a = new a(null);
    }

    /* synthetic */ a(b bVar) {
        this();
    }

    private <T extends BaseTDPDevice> q<List<T>> g(de0.c<T> cVar) {
        ce0.k kVar = new ce0.k(this.f87630a, true);
        this.f87633d = kVar;
        return kVar.D(cVar).p(new ArrayList()).t0(new ArrayList()).H(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TDPIoTDevice h(CommonTDPResult commonTDPResult) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(commonTDPResult.getDeviceType());
        return (yc0.c.i(enumDeviceTypeFromType) || yc0.c.f(enumDeviceTypeFromType, commonTDPResult.getDeviceModel())) ? j(commonTDPResult) : (enumDeviceTypeFromType == null || !enumDeviceTypeFromType.isKasa()) ? new TDPIoTDevice(commonTDPResult) : new TDPKasaDevice(commonTDPResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TDPCameraDevice i(TDPCameraResult tDPCameraResult) {
        TDPCameraDevice tDPCameraDevice = new TDPCameraDevice();
        tDPCameraDevice.setDeviceName(tDPCameraResult.getDeviceName());
        tDPCameraDevice.setFirmwareVer(tDPCameraResult.getFirmwareVer());
        tDPCameraDevice.setHardwareVer(tDPCameraResult.getHardwareVer());
        tDPCameraDevice.setIp(tDPCameraResult.getIp());
        tDPCameraDevice.setMac(xc0.d.a(tDPCameraResult.getMac()));
        tDPCameraDevice.setDeviceModel(tDPCameraResult.getDeviceModel());
        tDPCameraDevice.setResetWiFi(tDPCameraResult.isResetWiFi());
        tDPCameraDevice.setSupportIoTCloud(tDPCameraResult.isSupportIoTCloud());
        tDPCameraDevice.setDeviceType(tDPCameraResult.getDeviceType());
        k(tDPCameraDevice, tDPCameraResult.getEncryptedInfo().getKey(), tDPCameraResult.getEncryptedInfo().getData());
        return tDPCameraDevice;
    }

    private TDPCameraDevice j(CommonTDPResult commonTDPResult) {
        TDPCameraDevice tDPCameraDevice = new TDPCameraDevice();
        tDPCameraDevice.setDeviceName(commonTDPResult.getDeviceName());
        tDPCameraDevice.setFirmwareVer(commonTDPResult.getFirmwareVer());
        tDPCameraDevice.setHardwareVer(commonTDPResult.getHardwareVer());
        tDPCameraDevice.setIp(commonTDPResult.getIp());
        tDPCameraDevice.setMac(xc0.d.a(commonTDPResult.getMac()));
        tDPCameraDevice.setDeviceModel(commonTDPResult.getDeviceModel());
        tDPCameraDevice.setResetWiFi(commonTDPResult.isResetWiFi());
        tDPCameraDevice.setSupportIoTCloud(commonTDPResult.isSupportIoTCloud());
        tDPCameraDevice.setDeviceType(commonTDPResult.getDeviceType());
        k(tDPCameraDevice, commonTDPResult.getEncryptedInfo().getKey(), commonTDPResult.getEncryptedInfo().getData());
        return tDPCameraDevice;
    }

    private void k(TDPCameraDevice tDPCameraDevice, String str, String str2) {
        try {
            byte[] bArrA = xc0.f.b().a(Base64.decode(str, 2));
            byte[] bArrDecode = Base64.decode(str2, 2);
            this.f87632c.c(Arrays.copyOfRange(bArrA, 0, 16), Arrays.copyOfRange(bArrA, 16, 32));
            byte[] bArr = new byte[4096];
            TDPCameraEncryptResult tDPCameraEncryptResult = (TDPCameraEncryptResult) xc0.b.b(new String(bArr, 0, this.f87632c.a(bArrDecode, bArr, bArrDecode.length)), TDPCameraEncryptResult.class);
            tDPCameraDevice.setConnectSsid(tDPCameraEncryptResult.getConnectSsid());
            tDPCameraDevice.setConnectType(tDPCameraEncryptResult.getConnectType());
            tDPCameraDevice.setDeviceId(tDPCameraEncryptResult.getDeviceId());
            tDPCameraDevice.setDeviceIdMd5(ac0.a.h(tDPCameraEncryptResult.getDeviceId()));
            tDPCameraDevice.setHttpPort(tDPCameraEncryptResult.getHttpPort());
            tDPCameraDevice.setLastAlarmTime(tDPCameraEncryptResult.getLastAlarmTime());
            tDPCameraDevice.setLastAlarmType(tDPCameraEncryptResult.getLastAlarmType());
            tDPCameraDevice.setOwner(tDPCameraEncryptResult.getOwner());
            tDPCameraDevice.setSdStatus(tDPCameraEncryptResult.getSdStatus());
        } catch (InvalidAlgorithmParameterException e11) {
            e11.printStackTrace();
        } catch (InvalidKeyException e12) {
            e12.printStackTrace();
        } catch (BadPaddingException e13) {
            e13.printStackTrace();
        } catch (IllegalBlockSizeException e14) {
            e14.printStackTrace();
        } catch (Exception e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CommonTDPResult> l(List<CommonTDPResult> list, List<String> list2) {
        ArrayList arrayList = new ArrayList();
        for (CommonTDPResult commonTDPResult : list) {
            if (list2.contains(commonTDPResult.getDeviceType())) {
                arrayList.add(commonTDPResult);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<TDPCameraResult> m(List<TDPCameraResult> list) {
        ArrayList arrayList = new ArrayList();
        for (TDPCameraResult tDPCameraResult : list) {
            if (yc0.c.j(tDPCameraResult.getDeviceType()) || yc0.c.g(tDPCameraResult.getDeviceType(), tDPCameraResult.getDeviceModel())) {
                arrayList.add(tDPCameraResult);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, TDPIoTDevice> n(List<TDPIoTResult> list, List<String> list2) {
        HashMap map = new HashMap();
        for (TDPIoTResult tDPIoTResult : list) {
            String deviceIdMd5 = tDPIoTResult.getDeviceIdMd5();
            if (deviceIdMd5 != null && !deviceIdMd5.isEmpty() && list2.contains(tDPIoTResult.getDeviceType())) {
                map.put(deviceIdMd5, new TDPIoTDevice(tDPIoTResult));
            }
        }
        return map;
    }

    private de0.c<TDPCameraResult> o(int i11, int i12, int i13) {
        de0.c<TDPCameraResult> cVar = new de0.c<>((byte) 2, TDPCameraResult.class, "255.255.255.255", i11, i12, i13);
        try {
            cVar.j(xc0.b.g(new TDPCameraDiscoverRequest(xc0.f.b().c())));
        } catch (IOException e11) {
            qb0.a.f(getClass().toString(), e11.toString());
        }
        return cVar;
    }

    private de0.c<CommonTDPResult> p(int i11, int i12, int i13) {
        de0.c<CommonTDPResult> cVar = new de0.c<>((byte) 2, CommonTDPResult.class, "255.255.255.255", i11, i12, i13);
        try {
            cVar.j(xc0.b.g(new TDPCameraDiscoverRequest(xc0.f.b().c())));
        } catch (IOException e11) {
            qb0.a.f(getClass().toString(), e11.toString());
        }
        return cVar;
    }

    public static a q() {
        return k.f87645a;
    }

    public Network r() {
        ce0.k kVar = this.f87633d;
        if (kVar == null) {
            return null;
        }
        return kVar.n();
    }

    public void s(Application application) {
        Trace.beginSection("TDPNetworkService.init");
        this.f87630a = application;
        Trace.endSection();
    }

    public q<Map<String, ? extends TDPIoTDevice>> t(int i11, int i12, int i13) {
        xc0.c.N();
        return g(p(i11, i12, i13)).X0(1).i0(new c()).i0(new b());
    }

    public q<Map<String, ? extends TDPIoTDevice>> u(int i11, int i12, int i13) {
        return g(p(i11, i12, i13)).i0(new e()).i0(new d());
    }

    public q<Map<String, TDPCameraDevice>> v(int i11, int i12, int i13) {
        return g(o(i11, i12, i13)).X0(1).i0(new i()).i0(new h());
    }

    public q<Map<String, TDPCameraDevice>> w(int i11, int i12, int i13) {
        return g(o(i11, i12, i13)).i0(new C0698a()).i0(new j());
    }

    public q<Map<String, TDPIoTDevice>> x(String str, int i11, int i12, int i13) {
        return y(str, i11, i12, i13, yc0.a.e());
    }

    public q<Map<String, TDPIoTDevice>> y(String str, int i11, int i12, int i13, List<String> list) {
        return g(new de0.c((byte) 2, TDPIoTResult.class, str, i11, i12, i13)).i0(new f(list));
    }

    public void z() {
        this.f87631b.e();
    }

    private a() {
        this.f87631b = new io.reactivex.disposables.a();
        this.f87632c = new xc0.a();
    }
}
