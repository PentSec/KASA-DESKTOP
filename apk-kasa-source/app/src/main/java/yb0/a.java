package yb0;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import xb0.b;

/* JADX INFO: compiled from: TPSerializeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f93196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile xb0.a f93197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Gson f93198c = new Gson();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, ReadWriteLock> f93199d = new HashMap();

    /* JADX INFO: renamed from: yb0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPSerializeUtils.java */
    private static class C0810a implements ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type[] f93200a;

        C0810a(Type[] typeArr) {
            this.f93200a = typeArr;
        }

        @Override // java.lang.reflect.ParameterizedType
        @NonNull
        public Type[] getActualTypeArguments() {
            return this.f93200a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        @NonNull
        public Type getRawType() {
            return List.class;
        }
    }

    private a() {
    }

    public static Object a(String str, String str2, String str3) {
        return g(d(str, str2), str3);
    }

    public static <T> T b(String str, String str2, String str3, Class<T> cls) {
        Object objA = a(str, str2, str3);
        if (!(objA instanceof String)) {
            return null;
        }
        try {
            return (T) f93198c.l((String) objA, cls);
        } catch (JsonSyntaxException e11) {
            qb0.a.e(e11.toString());
            return null;
        }
    }

    public static <T> List<T> c(String str, String str2, String str3, Class<T> cls) {
        Object objA = a(str, str2, str3);
        if (objA instanceof String) {
            try {
                return (List) f93198c.m((String) objA, new C0810a(new Class[]{cls}));
            } catch (JsonSyntaxException e11) {
                qb0.a.e(e11.toString());
            }
        }
        return new ArrayList();
    }

    private static String d(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f93196a);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(ac0.a.h(str));
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    public static void e(Context context) {
        String strA;
        String strA2;
        if (f93196a == null) {
            synchronized (a.class) {
                f93196a = context.getCacheDir().getAbsolutePath() + File.separator + "model_cache";
                File file = new File(f93196a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                b bVarC = b.c();
                if (bVarC.f("deco_model_file_key")) {
                    org.json.b bVarF = f();
                    if (bVarF != null) {
                        strA = bVarC.a(bVarF.optString("DECO_TPSERIALIZEUTILS_AES_KEY", ""), "deco_model_file_key");
                        strA2 = bVarC.a(bVarF.optString("DECO_TPSERIALIZEUTILS_AES_VECTOR", ""), "deco_model_file_key");
                    } else {
                        strA = null;
                        strA2 = null;
                    }
                    if (ac0.b.d(strA) || ac0.b.d(strA2)) {
                        ob0.b.d(file);
                        f93197b = new xb0.a();
                        h(bVarC.b(f93197b.h(), "deco_model_file_key"), bVarC.b(f93197b.g(), "deco_model_file_key"));
                    } else {
                        f93197b = new xb0.a(strA, strA2);
                    }
                } else {
                    bVarC.e(context, "deco_model_file_key");
                    f93197b = new xb0.a();
                    h(bVarC.b(f93197b.h(), "deco_model_file_key"), bVarC.b(f93197b.g(), "deco_model_file_key"));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080 A[Catch: IOException -> 0x007c, TRY_LEAVE, TryCatch #9 {IOException -> 0x007c, blocks: (B:33:0x0078, B:37:0x0080), top: B:56:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileReader, java.io.Reader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.b f() throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = yb0.a.f93196a
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "deco_model"
            r1.append(r3)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L65 org.json.JSONException -> L6a java.io.IOException -> L6c
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L65 org.json.JSONException -> L6a java.io.IOException -> L6c
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5b org.json.JSONException -> L60 java.io.IOException -> L62
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L5b org.json.JSONException -> L60 java.io.IOException -> L62
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            r3.<init>()     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
        L33:
            java.lang.String r4 = r0.readLine()     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            if (r4 == 0) goto L3d
            r3.append(r4)     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            goto L33
        L3d:
            org.json.b r4 = new org.json.b     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            java.lang.String r3 = r3.toString()     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            r4.<init>(r3)     // Catch: org.json.JSONException -> L57 java.io.IOException -> L59 java.lang.Throwable -> L8c
            r0.close()     // Catch: java.io.IOException -> L4d
            r2.close()     // Catch: java.io.IOException -> L4d
            goto L55
        L4d:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            qb0.a.e(r0)
        L55:
            r1 = r4
            goto L8b
        L57:
            r3 = move-exception
            goto L6f
        L59:
            r3 = move-exception
            goto L6f
        L5b:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L8d
        L60:
            r3 = move-exception
            goto L63
        L62:
            r3 = move-exception
        L63:
            r0 = r1
            goto L6f
        L65:
            r0 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
            goto L8d
        L6a:
            r3 = move-exception
            goto L6d
        L6c:
            r3 = move-exception
        L6d:
            r0 = r1
            r2 = r0
        L6f:
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L8c
            qb0.a.e(r3)     // Catch: java.lang.Throwable -> L8c
            if (r0 == 0) goto L7e
            r0.close()     // Catch: java.io.IOException -> L7c
            goto L7e
        L7c:
            r0 = move-exception
            goto L84
        L7e:
            if (r2 == 0) goto L8b
            r2.close()     // Catch: java.io.IOException -> L7c
            goto L8b
        L84:
            java.lang.String r0 = r0.toString()
            qb0.a.e(r0)
        L8b:
            return r1
        L8c:
            r1 = move-exception
        L8d:
            if (r0 == 0) goto L95
            r0.close()     // Catch: java.io.IOException -> L93
            goto L95
        L93:
            r0 = move-exception
            goto L9b
        L95:
            if (r2 == 0) goto La2
            r2.close()     // Catch: java.io.IOException -> L93
            goto La2
        L9b:
            java.lang.String r0 = r0.toString()
            qb0.a.e(r0)
        La2:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yb0.a.f():org.json.b");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object g(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yb0.a.g(java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: IOException -> 0x007e, TRY_ENTER, TryCatch #8 {IOException -> 0x007e, blocks: (B:9:0x004f, B:29:0x007a, B:33:0x0082), top: B:49:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[Catch: IOException -> 0x007e, TRY_LEAVE, TryCatch #8 {IOException -> 0x007e, blocks: (B:9:0x004f, B:29:0x007a, B:33:0x0082), top: B:49:0x002c }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h(java.lang.String r5, java.lang.String r6) throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = yb0.a.f93196a
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "deco_model"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L26
            r0.mkdirs()
        L26:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r2)
            r0 = 0
            org.json.b r2 = new org.json.b     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            r2.<init>()     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.lang.String r3 = "DECO_TPSERIALIZEUTILS_AES_KEY"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.lang.String r5 = "DECO_TPSERIALIZEUTILS_AES_VECTOR"
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.io.FileWriter r5 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L5a org.json.JSONException -> L5f java.io.IOException -> L61
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L5a org.json.JSONException -> L5f java.io.IOException -> L61
            java.lang.String r0 = r2.toString()     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r6.write(r0)     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r6.flush()     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r6.close()     // Catch: java.io.IOException -> L7e
            r5.close()     // Catch: java.io.IOException -> L7e
            goto L8d
        L56:
            r0 = move-exception
            goto L71
        L58:
            r0 = move-exception
            goto L71
        L5a:
            r6 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
            goto L8f
        L5f:
            r6 = move-exception
            goto L62
        L61:
            r6 = move-exception
        L62:
            r4 = r0
            r0 = r6
            r6 = r4
            goto L71
        L66:
            r5 = move-exception
            r6 = r0
            r0 = r5
            r5 = r6
            goto L8f
        L6b:
            r5 = move-exception
            goto L6e
        L6d:
            r5 = move-exception
        L6e:
            r6 = r0
            r0 = r5
            r5 = r6
        L71:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L8e
            qb0.a.e(r0)     // Catch: java.lang.Throwable -> L8e
            if (r6 == 0) goto L80
            r6.close()     // Catch: java.io.IOException -> L7e
            goto L80
        L7e:
            r5 = move-exception
            goto L86
        L80:
            if (r5 == 0) goto L8d
            r5.close()     // Catch: java.io.IOException -> L7e
            goto L8d
        L86:
            java.lang.String r5 = r5.toString()
            qb0.a.e(r5)
        L8d:
            return
        L8e:
            r0 = move-exception
        L8f:
            if (r6 == 0) goto L97
            r6.close()     // Catch: java.io.IOException -> L95
            goto L97
        L95:
            r5 = move-exception
            goto L9d
        L97:
            if (r5 == 0) goto La4
            r5.close()     // Catch: java.io.IOException -> L95
            goto La4
        L9d:
            java.lang.String r5 = r5.toString()
            qb0.a.e(r5)
        La4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yb0.a.h(java.lang.String, java.lang.String):void");
    }

    public static void i(String str, Object obj, String str2, String str3) throws Throwable {
        k(obj, d(str, str2), str3);
    }

    public static void j(String str, Object obj, String str2, String str3) {
        i(str, f93198c.u(obj), str2, str3);
    }

    private static void k(Object obj, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        if (obj == null || ac0.b.d(str) || ac0.b.d(str2)) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str3 = str + File.separator + str2;
        Map<String, ReadWriteLock> map = f93199d;
        ReadWriteLock reentrantReadWriteLock = map.get(str);
        if (reentrantReadWriteLock == null) {
            synchronized (map) {
                reentrantReadWriteLock = new ReentrantReadWriteLock();
                map.put(str, reentrantReadWriteLock);
            }
        }
        reentrantReadWriteLock.writeLock().lock();
        ObjectOutputStream objectOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(new File(str3));
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(obj);
                        objectOutputStream2.flush();
                        objectOutputStream2.close();
                        fileOutputStream.write(f93197b.d(byteArrayOutputStream.toByteArray()));
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        try {
                            objectOutputStream2.close();
                        } catch (IOException e11) {
                            qb0.a.e(e11.toString());
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            qb0.a.e(e.toString());
                        }
                    } catch (Exception e13) {
                        e = e13;
                        objectOutputStream = objectOutputStream2;
                        qb0.a.e(e.toString());
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException e14) {
                                qb0.a.e(e14.toString());
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e15) {
                                e = e15;
                                qb0.a.e(e.toString());
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = objectOutputStream2;
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException e16) {
                                qb0.a.e(e16.toString());
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e17) {
                                qb0.a.e(e17.toString());
                            }
                        }
                        reentrantReadWriteLock.writeLock().unlock();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e18) {
                e = e18;
            }
        } catch (Exception e19) {
            e = e19;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        reentrantReadWriteLock.writeLock().unlock();
    }
}
