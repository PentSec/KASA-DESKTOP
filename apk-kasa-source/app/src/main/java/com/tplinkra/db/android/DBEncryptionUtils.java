package com.tplinkra.db.android;

import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.logging.SDKLogger;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class DBEncryptionUtils {
    private static final SDKLogger logger = SDKLogger.v(DBEncryptionUtils.class);

    public static String decryptString(String str, Crypto crypto) {
        if (crypto == null) {
            return str;
        }
        try {
            return crypto.a(str);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return "";
        }
    }

    public static String encryptString(String str, Crypto crypto) {
        if (crypto == null) {
            return str;
        }
        try {
            return crypto.b(str);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return "";
        }
    }
}
