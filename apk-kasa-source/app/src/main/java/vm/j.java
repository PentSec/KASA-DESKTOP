package vm;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Comparator;

/* JADX INFO: compiled from: StandardTimezomeComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements Comparator<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91696a = "j";

    private int b(k kVar) {
        String[] strArrSplit;
        String strA = kVar.a();
        if (TextUtils.isEmpty(strA) || (strArrSplit = strA.split("UTC")) == null || strArrSplit.length < 2) {
            return 0;
        }
        try {
            return Integer.parseInt(strArrSplit[1].replace("+", "").replace(SSLClient.COLON, ""));
        } catch (NumberFormatException e11) {
            r.b(f91696a, Log.getStackTraceString(e11));
            return Integer.MAX_VALUE;
        }
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(k kVar, k kVar2) {
        int iB = b(kVar) - b(kVar2);
        return iB != 0 ? iB : kVar.b().compareTo(kVar2.b());
    }
}
