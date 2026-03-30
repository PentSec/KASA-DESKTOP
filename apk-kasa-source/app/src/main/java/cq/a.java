package cq;

import com.google.gson.h;

/* JADX INFO: compiled from: IotCloudErrorCodeUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static boolean a(int i11, h hVar) {
        if (i11 == 12301 && hVar != null) {
            try {
                if (hVar.m()) {
                    int iC = hVar.f().s("codeFromPC").c();
                    qb0.a.d("login", "isLoginInOtherPlaceError code:" + iC);
                    return iC == -20675;
                }
            } catch (Exception e11) {
                qb0.a.d("login", "isLoginInOtherPlaceError e:" + e11.getMessage());
            }
        }
        return false;
    }

    public static boolean b(int i11, h hVar) {
        return i11 == 401 || i11 == 10000 || a(i11, hVar);
    }
}
