package r10;

import android.text.TextUtils;
import com.tplink.libcloud.exception.CloudAccountV2Exception;

/* JADX INFO: compiled from: ErrorCodeAnalysisUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static final boolean a(int i11) {
        return 500 == i11;
    }

    public static final boolean b(int i11) {
        return -20651 == i11 || -20675 == i11;
    }

    public static final boolean c(CloudAccountV2Exception cloudAccountV2Exception) {
        return (cloudAccountV2Exception == null || cloudAccountV2Exception.getLoginV2Result() == null || -20212 != d(cloudAccountV2Exception.getLoginV2Result().getErrorCode())) ? false : true;
    }

    public static final int d(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }
}
