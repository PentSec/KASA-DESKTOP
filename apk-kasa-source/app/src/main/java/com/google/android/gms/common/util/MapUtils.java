package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder sb2, @NonNull HashMap<String, String> map) {
        sb2.append("{");
        boolean z11 = true;
        for (String str : map.keySet()) {
            if (!z11) {
                sb2.append(SSLClient.COMMA);
            }
            String str2 = map.get(str);
            sb2.append(SSLClient.DOUBLE_QUOTATION);
            sb2.append(str);
            sb2.append("\":");
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(SSLClient.DOUBLE_QUOTATION);
                sb2.append(str2);
                sb2.append(SSLClient.DOUBLE_QUOTATION);
            }
            z11 = false;
        }
        sb2.append("}");
    }
}
