package ab0;

import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpstreamclientmanager.TPStreamConnectionManager;

/* JADX INFO: compiled from: TPMediaDeviceInterface.java */
/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: compiled from: TPMediaDeviceInterface.java */
    static class a implements m40.a {
        a() {
        }

        @Override // m40.a
        public boolean a(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isSupportMinorStream();
            }
            return false;
        }

        @Override // m40.a
        public String b(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            String userSharePassword = tPMediaDeviceA != null ? tPMediaDeviceA.getUserSharePassword() : null;
            return userSharePassword == null ? "" : userSharePassword;
        }

        @Override // m40.a
        public boolean c(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isDeviceLocal();
            }
            return false;
        }

        @Override // m40.a
        public boolean d(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isDeviceRemoteOnline();
            }
            return false;
        }

        @Override // m40.a
        public boolean e(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            return tPMediaDeviceA != null && tPMediaDeviceA.isSubDevice() && tPMediaDeviceA.isParentDeviceOnline();
        }

        @Override // m40.a
        public boolean f(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isRelayPreConnectionEnable();
            }
            return false;
        }

        @Override // m40.a
        public boolean g(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isP2PAvailable();
            }
            return false;
        }

        @Override // m40.a
        public String h(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            String localIp = tPMediaDeviceA != null ? tPMediaDeviceA.getLocalIp() : null;
            return localIp == null ? "" : localIp;
        }

        @Override // m40.a
        public TPMediaDevice i(String deviceIdMD5) {
            return TPStreamConnectionManager.a(deviceIdMD5);
        }

        @Override // m40.a
        public boolean j(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            if (tPMediaDeviceA != null) {
                return tPMediaDeviceA.isUserRoleTypeDevice();
            }
            return false;
        }

        @Override // m40.a
        public boolean k(String deviceIdMD5) {
            return TPStreamConnectionManager.a(deviceIdMD5) == null;
        }

        @Override // m40.a
        public String l(String deviceIdMD5) {
            TPMediaDevice tPMediaDeviceA = TPStreamConnectionManager.a(deviceIdMD5);
            String userShareUsername = tPMediaDeviceA != null ? tPMediaDeviceA.getUserShareUsername() : null;
            return userShareUsername == null ? "" : userShareUsername;
        }
    }

    public static void a() {
        m40.b.a(new a());
    }
}
