package l70;

import android.text.TextUtils;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: compiled from: RemoteMessageParser.java */
/* JADX INFO: loaded from: classes6.dex */
public class k {
    private static String a(Map<String, String> map, String str, String str2) {
        String str3;
        return (map == null || map.size() <= 0 || !map.containsKey(str) || (str3 = map.get(str)) == null) ? str2 : str3;
    }

    public static String b(RemoteMessage remoteMessage) {
        String strA = a(remoteMessage.getData(), "iac", "");
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        try {
            return new org.json.b(strA).optString("msgType", "");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String c(RemoteMessage remoteMessage) {
        String strA = a(remoteMessage.getData(), "iac", "");
        String strB = b(remoteMessage);
        if (TextUtils.isEmpty(strA) || !"pushWithTaskId".equals(strB)) {
            return "";
        }
        try {
            return new org.json.b(strA).optString("taskId", "");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
