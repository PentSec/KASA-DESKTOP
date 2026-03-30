package wb0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* JADX INFO: compiled from: PlatformUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @SuppressLint({"HardwareIds"})
    public static String a(Context context) {
        return b();
    }

    public static String b() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.getName().equalsIgnoreCase("wlan0") && (hardwareAddress = networkInterfaceNextElement.getHardwareAddress()) != null && hardwareAddress.length != 0) {
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b11 : hardwareAddress) {
                        sb2.append(String.format("%02X:", Byte.valueOf(b11)));
                    }
                    if (sb2.length() > 0) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    String string = sb2.toString();
                    qb0.a.d("mac", "interfaceName=" + networkInterfaceNextElement.getName() + ", mac=" + string);
                    return string;
                }
            }
            return null;
        } catch (Exception e11) {
            qb0.a.e(e11.toString());
            return null;
        }
    }

    private static int c(int i11) {
        if (i11 == 20) {
            return 4;
        }
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 2;
            case 13:
                return 3;
            default:
                return 0;
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static String d(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return "none";
        }
        int iC = c(activeNetworkInfo.getSubtype());
        if (activeNetworkInfo.getType() == 1) {
            return ResetParams.WIFI;
        }
        if (iC != 1) {
            if (iC == 2) {
                return "3g";
            }
            if (iC == 3) {
                return "4g";
            }
            if (iC == 4) {
                return "5g";
            }
            String subtypeName = activeNetworkInfo.getSubtypeName();
            return ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) ? "3g" : "other";
        }
        try {
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap")) {
                Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://telephony/carriers/preferapn"), null, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                    int columnIndex = cursorQuery.getColumnIndex("user");
                    string = columnIndex > -1 ? cursorQuery.getString(columnIndex) : null;
                    cursorQuery.close();
                }
                if (string == null) {
                    return "2g_net";
                }
                if (!string.startsWith("ctwap")) {
                    return "2g_net";
                }
            }
            return "2g_wap";
        } catch (Exception e11) {
            qb0.a.e(e11.toString());
            return "2g_net";
        }
    }

    public static int e(@NonNull Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return packageManager.getPackageInfo(str, 0).versionCode;
            } catch (PackageManager.NameNotFoundException e11) {
                qb0.a.e(e11.toString());
            }
        }
        return -1;
    }

    public static String f(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return packageManager.getPackageInfo(str, 0).versionName;
            } catch (PackageManager.NameNotFoundException e11) {
                qb0.a.e(e11.toString());
            }
        }
        return "";
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean h(Context context) {
        return ResetParams.WIFI.equals(d(context));
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean i(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager != null ? connectivityManager.getNetworkInfo(1) : null;
        return networkInfo != null && networkInfo.isConnectedOrConnecting();
    }
}
