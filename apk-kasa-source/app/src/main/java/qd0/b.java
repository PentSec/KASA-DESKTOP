package qd0;

import com.tplink.common.i;
import org.json.JSONException;

/* JADX INFO: compiled from: JSONUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static int a(org.json.b bVar, String str, int i11) {
        if (bVar == null || i.i(str)) {
            return i11;
        }
        if (!bVar.has(str)) {
            return 0;
        }
        try {
            return bVar.getInt(str);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return i11;
        }
    }
}
