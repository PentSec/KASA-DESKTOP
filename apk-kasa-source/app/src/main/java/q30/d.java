package q30;

import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtdp.bean.TDPIoTDevice;

/* JADX INFO: compiled from: TransportUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static j30.c a(TCAccountBean tCAccountBean, TDPIoTDevice tDPIoTDevice) {
        String strH;
        if (tCAccountBean == null || tDPIoTDevice == null) {
            return null;
        }
        int httpPort = (tDPIoTDevice.getHttpPort() == 0 || tDPIoTDevice.isSupportHttps()) ? 80 : tDPIoTDevice.getHttpPort();
        String obdSrc = tDPIoTDevice.getObdSrc();
        if (!("amazon_atr".equals(obdSrc) || "tss".equals(obdSrc)) || tCAccountBean.getCloudUserName() == null) {
            strH = tCAccountBean.getCloudUserName() + "_" + qz.e.a(tDPIoTDevice.getMac());
        } else {
            strH = ac0.a.h(ac0.a.h(tCAccountBean.getCloudUserName()) + "_" + qz.e.a(tDPIoTDevice.getMac()));
        }
        return new j30.c(tDPIoTDevice.getIp(), httpPort, tCAccountBean.getCloudUserName(), tCAccountBean.getPassword(), tDPIoTDevice.getDeviceIdMd5(), strH, tDPIoTDevice.getLoginVersion(), tDPIoTDevice.getEncryptType());
    }
}
