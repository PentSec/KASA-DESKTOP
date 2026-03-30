package j40;

import ai0.h;
import android.content.Context;
import ii0.w;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.security.PrivateKey;
import java.security.PublicKey;

/* JADX INFO: compiled from: RsaKeyUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.InputStream] */
    public static PrivateKey a(Context context, String str) throws Throwable {
        BufferedReader bufferedReader;
        ?? assets = context.getAssets();
        StringBuilder sb2 = new StringBuilder();
        ?? r12 = 0;
        r12 = 0;
        try {
            try {
                assets = assets.open(str);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(assets));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                            sb2.append('\n');
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                    return null;
                                }
                            }
                            if (assets != 0) {
                                assets.close();
                            }
                            return null;
                        }
                    }
                    org.bouncycastle.openssl.e eVar = new org.bouncycastle.openssl.e(new StringReader(sb2.toString()));
                    org.bouncycastle.openssl.e eVar2 = new org.bouncycastle.openssl.e(new StringReader(sb2.toString()));
                    try {
                        PrivateKey privateKeyC = new qj0.a().c((h) eVar.readObject());
                        try {
                            bufferedReader.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        return privateKeyC;
                    } catch (Exception e14) {
                        e14.printStackTrace();
                        PrivateKey privateKey = new qj0.a().b((org.bouncycastle.openssl.c) eVar2.readObject()).getPrivate();
                        try {
                            bufferedReader.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                        return privateKey;
                    }
                } catch (Exception e16) {
                    e = e16;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r12 != 0) {
                        try {
                            r12.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                    if (assets != 0) {
                        assets.close();
                    }
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                assets = 0;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                assets = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            r12 = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.res.AssetManager] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.InputStream] */
    public static PublicKey b(Context context, String str) throws Throwable {
        BufferedReader bufferedReader;
        ?? assets = context.getAssets();
        StringBuilder sb2 = new StringBuilder();
        ?? r12 = 0;
        r12 = 0;
        try {
            try {
                assets = assets.open(str);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(assets));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                            sb2.append('\n');
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                    return null;
                                }
                            }
                            if (assets != 0) {
                                assets.close();
                            }
                            return null;
                        }
                    }
                    org.bouncycastle.openssl.e eVar = new org.bouncycastle.openssl.e(new StringReader(sb2.toString()));
                    org.bouncycastle.openssl.e eVar2 = new org.bouncycastle.openssl.e(new StringReader(sb2.toString()));
                    try {
                        PublicKey publicKeyD = new qj0.a().d((w) eVar.readObject());
                        try {
                            bufferedReader.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        return publicKeyD;
                    } catch (Exception e14) {
                        e14.printStackTrace();
                        PublicKey publicKey = new qj0.a().b((org.bouncycastle.openssl.c) eVar2.readObject()).getPublic();
                        try {
                            bufferedReader.close();
                            if (assets != 0) {
                                assets.close();
                            }
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                        return publicKey;
                    }
                } catch (Exception e16) {
                    e = e16;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r12 != 0) {
                        try {
                            r12.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                    if (assets != 0) {
                        assets.close();
                    }
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                assets = 0;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                assets = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            r12 = str;
        }
    }
}
