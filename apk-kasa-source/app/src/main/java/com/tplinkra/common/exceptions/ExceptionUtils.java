package com.tplinkra.common.exceptions;

import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ExceptionUtils {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void a(T t11, String str) {
        if (t11 == 0) {
            throw new MandatoryParameterMissingException(str);
        }
        if (t11 instanceof String) {
            if (e((String) t11)) {
                throw new MandatoryParameterMissingException(str);
            }
        } else if ((t11 instanceof List) && ((List) t11).size() == 0) {
            throw new MandatoryParameterMissingException(str);
        }
    }

    public static int b(IOTRuntimeException iOTRuntimeException) {
        return iOTRuntimeException.getErrorCode().intValue();
    }

    public static int c(IOTException iOTException) {
        return iOTException.getErrorCode().intValue();
    }

    public static int d(Throwable th2, Integer num) {
        if (th2 instanceof IOTRuntimeException) {
            num = Integer.valueOf(b((IOTRuntimeException) th2));
        } else if (th2 instanceof IOTException) {
            num = Integer.valueOf(c((IOTException) th2));
        }
        return num.intValue();
    }

    private static boolean e(String str) {
        return str == null || str.trim().length() == 0;
    }
}
