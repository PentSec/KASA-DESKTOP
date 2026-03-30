package com.tplink.hellotp.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* JADX INFO: compiled from: JSONSerializer.java */
/* JADX INFO: loaded from: classes3.dex */
public class p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<T> f23011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23013c;

    public p(Context context, String str, Class<T> cls) {
        this.f23012b = context;
        this.f23013c = str;
        this.f23011a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x006f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:112), block:B:31:0x006f */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [T] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public T a() throws Throwable {
        Object obj;
        BufferedReader bufferedReader;
        StringBuilder sb2;
        Gson gson = new Gson();
        ?? r12 = (T) null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(this.f23012b.openFileInput(this.f23013c)));
                } catch (FileNotFoundException unused) {
                    bufferedReader = null;
                } catch (IOException e11) {
                    e = e11;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r12 != 0) {
                        try {
                            r12.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
                try {
                    sb2 = new StringBuilder();
                } catch (FileNotFoundException unused2) {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        r12 = r12;
                    }
                    return (T) r12;
                } catch (IOException e13) {
                    e = e13;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        r12 = r12;
                    }
                    return (T) r12;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                return (T) r12;
            }
            if (TextUtils.isEmpty(sb2)) {
                try {
                    bufferedReader.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
                return null;
            }
            r.e("JSONSerializer", "loading data: " + ((Object) sb2));
            boolean z11 = (T) gson.l(sb2.toString(), this.f23011a);
            bufferedReader.close();
            r12 = z11;
            return (T) r12;
        } catch (Throwable th3) {
            th = th3;
            r12 = obj;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004f -> B:32:0x0052). Please report as a decompilation issue!!! */
    public void b(T t11) throws Throwable {
        String strU = new Gson().u(t11);
        if (TextUtils.isEmpty(strU)) {
            return;
        }
        r.e("JSONSerializer", "saving data: " + strU);
        OutputStreamWriter outputStreamWriter = null;
        try {
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        try {
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(this.f23012b.openFileOutput(this.f23013c, 0));
                try {
                    outputStreamWriter2.write(strU);
                    outputStreamWriter2.close();
                } catch (IOException e12) {
                    e = e12;
                    outputStreamWriter = outputStreamWriter2;
                    e.printStackTrace();
                    if (outputStreamWriter != null) {
                        outputStreamWriter.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
