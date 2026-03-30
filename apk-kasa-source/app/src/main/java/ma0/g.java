package ma0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Enumeration;

/* JADX INFO: compiled from: Tools.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static InetAddress a() throws Exception {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            InetAddress inetAddress = null;
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        if (inetAddressNextElement.isSiteLocalAddress()) {
                            return inetAddressNextElement;
                        }
                        if (inetAddress == null) {
                            inetAddress = inetAddressNextElement;
                        }
                    }
                }
            }
            return inetAddress != null ? inetAddress : InetAddress.getLocalHost();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static long[] b(String strIp) {
        String[] strArrSplit = strIp.split(SSLClient.COLON);
        return new long[]{(Long.parseLong(strArrSplit[3]) << 24) + (Long.parseLong(strArrSplit[2]) << 16) + (Long.parseLong(strArrSplit[1]) << 8) + Long.parseLong(strArrSplit[0]), (Long.parseLong(strArrSplit[7]) << 24) + (Long.parseLong(strArrSplit[6]) << 16) + (Long.parseLong(strArrSplit[5]) << 8) + Long.parseLong(strArrSplit[4]), (Long.parseLong(strArrSplit[11]) << 24) + (Long.parseLong(strArrSplit[10]) << 16) + (Long.parseLong(strArrSplit[9]) << 8) + Long.parseLong(strArrSplit[8]), (Long.parseLong(strArrSplit[15]) << 24) + (Long.parseLong(strArrSplit[14]) << 16) + (Long.parseLong(strArrSplit[13]) << 8) + Long.parseLong(strArrSplit[12])};
    }

    public static long c(String strIp) {
        String[] strArrSplit = strIp.split("\\.");
        return (Long.parseLong(strArrSplit[0]) << 24) + (Long.parseLong(strArrSplit[1]) << 16) + (Long.parseLong(strArrSplit[2]) << 8) + Long.parseLong(strArrSplit[3]);
    }

    public static long[] d(String addr) {
        long[] jArr = new long[4];
        if (!addr.contains(".")) {
            return b(addr);
        }
        jArr[0] = c(addr);
        return jArr;
    }

    public static String e(String inStr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            char[] charArray = inStr.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i11 = 0; i11 < charArray.length; i11++) {
                bArr[i11] = (byte) charArray[i11];
            }
            byte[] bArrDigest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b11 : bArrDigest) {
                int i12 = b11 & 255;
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            return stringBuffer.toString();
        } catch (Exception e11) {
            v70.d.a(e11.toString());
            e11.printStackTrace();
            return "";
        }
    }
}
