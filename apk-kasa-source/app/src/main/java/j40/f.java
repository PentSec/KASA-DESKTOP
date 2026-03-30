package j40;

import android.content.Context;
import android.os.Handler;
import android.util.Base64;
import i40.j;
import java.io.File;

/* JADX INFO: compiled from: TPAAesEncrypter.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements g40.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f79879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile xb0.a f79880f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g40.b f79881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f79882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d40.a f79883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f79884d = new Handler(w30.a.f91950a.getLooper());

    private void c(Context context, xb0.b bVar) throws Throwable {
        f79880f = new xb0.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        j.j(context).n(jCurrentTimeMillis);
        n("evo" + jCurrentTimeMillis);
        j(bVar.b(f79880f.h(), "tpa_model_file_key"), bVar.b(f79880f.g(), "tpa_model_file_key"));
    }

    private boolean g(Context context) {
        long jF = j.j(context).f();
        return jF != -1 && System.currentTimeMillis() - jF < 86400000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(d40.a aVar) {
        this.f79881a.d(aVar);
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
    private org.json.b i() throws java.lang.Throwable {
        /*
            r6 = this;
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = j40.f.f79879e
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r3 = "tpa_model"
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
        throw new UnsupportedOperationException("Method not decompiled: j40.f.i():org.json.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a A[Catch: IOException -> 0x007e, TRY_ENTER, TryCatch #8 {IOException -> 0x007e, blocks: (B:9:0x004f, B:29:0x007a, B:33:0x0082), top: B:49:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[Catch: IOException -> 0x007e, TRY_LEAVE, TryCatch #8 {IOException -> 0x007e, blocks: (B:9:0x004f, B:29:0x007a, B:33:0x0082), top: B:49:0x002c }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j(java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = j40.f.f79879e
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = "tpa_model"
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
            java.lang.String r3 = "TPA_TPSERIALIZEUTILS_AES_KEY"
            r2.put(r3, r6)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.lang.String r6 = "TPA_TPSERIALIZEUTILS_AES_VECTOR"
            r2.put(r6, r7)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.io.FileWriter r6 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L66 org.json.JSONException -> L6b java.io.IOException -> L6d
            java.io.BufferedWriter r7 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L5a org.json.JSONException -> L5f java.io.IOException -> L61
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L5a org.json.JSONException -> L5f java.io.IOException -> L61
            java.lang.String r0 = r2.toString()     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r7.write(r0)     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r7.flush()     // Catch: org.json.JSONException -> L56 java.io.IOException -> L58 java.lang.Throwable -> L8e
            r7.close()     // Catch: java.io.IOException -> L7e
            r6.close()     // Catch: java.io.IOException -> L7e
            goto L8d
        L56:
            r0 = move-exception
            goto L71
        L58:
            r0 = move-exception
            goto L71
        L5a:
            r7 = move-exception
            r4 = r0
            r0 = r7
            r7 = r4
            goto L8f
        L5f:
            r7 = move-exception
            goto L62
        L61:
            r7 = move-exception
        L62:
            r4 = r0
            r0 = r7
            r7 = r4
            goto L71
        L66:
            r6 = move-exception
            r7 = r0
            r0 = r6
            r6 = r7
            goto L8f
        L6b:
            r6 = move-exception
            goto L6e
        L6d:
            r6 = move-exception
        L6e:
            r7 = r0
            r0 = r6
            r6 = r7
        L71:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L8e
            qb0.a.e(r0)     // Catch: java.lang.Throwable -> L8e
            if (r7 == 0) goto L80
            r7.close()     // Catch: java.io.IOException -> L7e
            goto L80
        L7e:
            r6 = move-exception
            goto L86
        L80:
            if (r6 == 0) goto L8d
            r6.close()     // Catch: java.io.IOException -> L7e
            goto L8d
        L86:
            java.lang.String r6 = r6.toString()
            qb0.a.e(r6)
        L8d:
            return
        L8e:
            r0 = move-exception
        L8f:
            if (r7 == 0) goto L97
            r7.close()     // Catch: java.io.IOException -> L95
            goto L97
        L95:
            r6 = move-exception
            goto L9d
        L97:
            if (r6 == 0) goto La4
            r6.close()     // Catch: java.io.IOException -> L95
            goto La4
        L9d:
            java.lang.String r6 = r6.toString()
            qb0.a.e(r6)
        La4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j40.f.j(java.lang.String, java.lang.String):void");
    }

    private void m(Context context) {
        n("evo" + j.j(context).f());
    }

    private void n(String str) {
        final d40.a aVar = new d40.a();
        this.f79883c = aVar;
        aVar.e(str);
        aVar.g(256);
        aVar.h("AES/CBC/PKCS7Padding");
        byte[] bArrDecode = Base64.decode(f79880f.h(), 0);
        byte[] bArrDecode2 = Base64.decode(f79880f.g(), 0);
        byte[] bArr = new byte[bArrDecode.length + bArrDecode2.length];
        System.arraycopy(bArrDecode, 0, bArr, 0, bArrDecode.length);
        System.arraycopy(bArrDecode2, 0, bArr, bArrDecode.length, bArrDecode2.length);
        try {
            aVar.f(Base64.encodeToString(this.f79882b.n(bArr), 2));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f79884d.post(new Runnable() { // from class: j40.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f79877a.h(aVar);
            }
        });
    }

    @Override // g40.c
    public String a(String str) {
        if (!ac0.b.d(str) && f79880f != null) {
            try {
                return Base64.encodeToString(f79880f.d(str.getBytes()), 2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return "";
    }

    public d40.a d() {
        return this.f79883c;
    }

    public String e() {
        d40.a aVar = this.f79883c;
        return aVar != null ? aVar.a() : "";
    }

    public void f(Context context) {
        String strA;
        String strA2;
        if (f79879e == null) {
            synchronized (f.class) {
                f79879e = context.getCacheDir().getAbsolutePath() + File.separator + "tpa_model_cache";
                File file = new File(f79879e);
                if (!file.exists()) {
                    file.mkdirs();
                }
                xb0.b bVarC = xb0.b.c();
                if (bVarC.f("tpa_model_file_key")) {
                    org.json.b bVarI = i();
                    if (bVarI != null) {
                        strA = bVarC.a(bVarI.optString("TPA_TPSERIALIZEUTILS_AES_KEY", ""), "tpa_model_file_key");
                        strA2 = bVarC.a(bVarI.optString("TPA_TPSERIALIZEUTILS_AES_VECTOR", ""), "tpa_model_file_key");
                    } else {
                        strA = null;
                        strA2 = null;
                    }
                    if (ac0.b.d(strA) || ac0.b.d(strA2) || !g(context)) {
                        ob0.b.d(file);
                        c(context, bVarC);
                    } else {
                        f79880f = new xb0.a(strA, strA2);
                        m(context);
                    }
                } else {
                    bVarC.e(context, "tpa_model_file_key");
                    c(context, bVarC);
                }
            }
        }
    }

    public void k(g40.b bVar) {
        this.f79881a = bVar;
    }

    public void l(c cVar) {
        this.f79882b = cVar;
    }
}
