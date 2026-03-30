package ul;

import android.content.Context;
import android.content.Intent;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;

/* JADX INFO: compiled from: PromotionsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static Intent a(String str, String str2) {
        String strTrim = (str2 + SSLClient.WHITE_SPACE + str).trim();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", strTrim);
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        return intent;
    }

    public static boolean b(Context context) {
        b bVarB = b.b(context);
        long jLongValue = bVarB.c(b.f90932d).longValue();
        return bVarB.c(b.f90931c).longValue() > jLongValue && System.currentTimeMillis() < bVarB.c(b.f90930b).longValue() && jLongValue != b.f90933e.longValue();
    }

    public static void c(a aVar) {
        ve0.c.b().i(aVar);
    }
}
