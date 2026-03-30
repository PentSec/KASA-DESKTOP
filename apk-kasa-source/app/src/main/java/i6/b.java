package i6;

import androidx.core.app.FrameMetricsAggregator;
import java.text.MessageFormat;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: LogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static void a(StringBuffer stringBuffer, Object[] objArr) {
        stringBuffer.append("[params: ");
        if (objArr != null) {
            int length = objArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 != 0) {
                    stringBuffer.append(", ");
                }
                stringBuffer.append(objArr[i11]);
            }
        }
        stringBuffer.append(']');
    }

    public static String b(Object[] objArr) {
        StringBuffer stringBuffer = new StringBuffer(FrameMetricsAggregator.EVERY_DURATION);
        a(stringBuffer, objArr);
        return stringBuffer.toString();
    }

    public static String c(String str, String str2, Object[] objArr) {
        ResourceBundle bundle;
        String string;
        if (str2 == null) {
            return objArr == null ? "" : b(objArr);
        }
        if (str != null && (bundle = ResourceBundle.getBundle(str)) != null && (string = bundle.getString(str2)) != null) {
            str2 = string;
        }
        return objArr == null ? str2 : MessageFormat.format(str2, objArr);
    }
}
