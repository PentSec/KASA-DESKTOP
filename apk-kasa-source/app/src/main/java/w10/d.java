package w10;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* JADX INFO: compiled from: TPSerializeUpgradeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f91911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile xb0.a f91912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Gson f91913c = new Gson();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, ReadWriteLock> f91914d = new HashMap();

    /* JADX INFO: compiled from: TPSerializeUpgradeUtils.java */
    static class a implements ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type[] f91915a;

        public a(Type[] typeArr) {
            this.f91915a = typeArr;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f91915a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return List.class;
        }
    }

    private static void a(File file, File file2) {
        try {
            ob0.b.b(file, file2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private static void b(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isFile()) {
                        file.delete();
                        return;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            b(file2);
                        }
                    }
                    file.delete();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public static Object c(String str, String str2, String str3) {
        return i(f(str, str2), str3);
    }

    public static <T> T d(String str, String str2, String str3, Class<T> cls) {
        Object objC = c(str, str2, str3);
        if (!(objC instanceof String)) {
            return null;
        }
        try {
            return (T) f91913c.l((String) objC, cls);
        } catch (JsonSyntaxException e11) {
            qb0.a.e(e11.toString());
            return null;
        }
    }

    public static <T> List<T> e(String str, String str2, String str3, Class<T> cls) {
        Object objC = c(str, str2, str3);
        if (objC instanceof String) {
            try {
                return (List) f91913c.m((String) objC, new a(new Class[]{cls}));
            } catch (JsonSyntaxException e11) {
                qb0.a.e(e11.toString());
            }
        }
        return new ArrayList();
    }

    private static String f(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f91911a);
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(ac0.a.h(str));
        sb2.append(str3);
        sb2.append(str2);
        return sb2.toString();
    }

    public static void g(Context context) {
        String strA;
        String strA2;
        if (f91911a == null) {
            synchronized (d.class) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getCacheDir().getAbsolutePath());
                String str = File.separator;
                sb2.append(str);
                sb2.append("model_cache");
                String string = sb2.toString();
                File externalFilesDir = context.getExternalFilesDir("");
                if (externalFilesDir != null) {
                    f91911a = externalFilesDir.getAbsolutePath() + str + "new_model_cache";
                    qb0.a.b("TPSerializeUpgradeUtils initialize externalFilesDir != null");
                    n(string, f91911a, externalFilesDir);
                } else {
                    f91911a = string;
                    qb0.a.b("TPSerializeUpgradeUtils initialize externalFilesDir == null");
                }
                File file = new File(f91911a);
                if (!file.exists()) {
                    file.mkdirs();
                }
                xb0.b bVarC = xb0.b.c();
                if (bVarC.f("deco_model_file_key")) {
                    org.json.b bVarH = h();
                    if (bVarH != null) {
                        strA = bVarC.a(bVarH.optString("DECO_TPSERIALIZEUTILS_AES_KEY", ""), "deco_model_file_key");
                        strA2 = bVarC.a(bVarH.optString("DECO_TPSERIALIZEUTILS_AES_VECTOR", ""), "deco_model_file_key");
                    } else {
                        strA = null;
                        strA2 = null;
                    }
                    if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
                        b(file);
                        f91912b = new xb0.a();
                        k(bVarC.b(f91912b.h(), "deco_model_file_key"), bVarC.b(f91912b.g(), "deco_model_file_key"));
                    } else {
                        f91912b = new xb0.a(strA, strA2);
                    }
                } else {
                    bVarC.e(context, "deco_model_file_key");
                    f91912b = new xb0.a();
                    k(bVarC.b(f91912b.h(), "deco_model_file_key"), bVarC.b(f91912b.g(), "deco_model_file_key"));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.FileReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Reader] */
    private static org.json.b h() throws Throwable {
        BufferedReader bufferedReader;
        ?? sb2 = new StringBuilder();
        sb2.append(f91911a);
        ?? fileReader = File.separator;
        sb2.append(fileReader);
        sb2.append("deco_model");
        sb2.append(fileReader);
        sb2.append("deco_model");
        ?? file = new File(sb2.toString());
        try {
            try {
                try {
                    fileReader = new FileReader((File) file);
                } catch (FileNotFoundException e11) {
                    e = e11;
                    bufferedReader = null;
                    fileReader = 0;
                } catch (IOException e12) {
                    e = e12;
                    bufferedReader = null;
                    fileReader = 0;
                } catch (JSONException e13) {
                    e = e13;
                    bufferedReader = null;
                    fileReader = 0;
                } catch (Throwable th2) {
                    fileReader = 0;
                    th = th2;
                    file = 0;
                }
                try {
                    bufferedReader = new BufferedReader(fileReader);
                } catch (FileNotFoundException e14) {
                    e = e14;
                    bufferedReader = null;
                } catch (IOException e15) {
                    e = e15;
                    bufferedReader = null;
                } catch (JSONException e16) {
                    e = e16;
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    file = 0;
                    if (file != 0) {
                        try {
                            file.close();
                        } catch (IOException e17) {
                            qb0.a.e(e17.toString());
                            throw th;
                        }
                    }
                    if (fileReader != 0) {
                        fileReader.close();
                    }
                    throw th;
                }
                try {
                    StringBuilder sb3 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb3.append(line);
                    }
                    org.json.b bVar = new org.json.b(sb3.toString());
                    try {
                        bufferedReader.close();
                        fileReader.close();
                    } catch (IOException e18) {
                        qb0.a.e(e18.toString());
                    }
                    return bVar;
                } catch (FileNotFoundException e19) {
                    e = e19;
                    qb0.a.e(e.toString());
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileReader == 0) {
                        return null;
                    }
                    fileReader.close();
                    return null;
                } catch (IOException e21) {
                    e = e21;
                    qb0.a.e(e.toString());
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileReader == 0) {
                        return null;
                    }
                    fileReader.close();
                    return null;
                } catch (JSONException e22) {
                    e = e22;
                    qb0.a.e(e.toString());
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileReader == 0) {
                        return null;
                    }
                    fileReader.close();
                    return null;
                }
            } catch (IOException e23) {
                qb0.a.e(e23.toString());
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static Object i(String str, String str2) throws Throwable {
        ObjectInputStream objectInputStream;
        Object object;
        Exception e11;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str + File.separator + str2);
            if (file.exists() && file.isFile() && file.length() != 0) {
                Map<String, ReadWriteLock> map = f91914d;
                ReadWriteLock reentrantReadWriteLock = map.get(str);
                if (reentrantReadWriteLock == null) {
                    synchronized (map) {
                        reentrantReadWriteLock = new ReentrantReadWriteLock();
                        map.put(str, reentrantReadWriteLock);
                    }
                }
                reentrantReadWriteLock.readLock().lock();
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[(int) file.length()];
                        fileInputStream.read(bArr);
                        objectInputStream = new ObjectInputStream(new BufferedInputStream(new ByteArrayInputStream(f91912b.b(bArr))));
                    } catch (FileNotFoundException e12) {
                        e = e12;
                        objectInputStream = null;
                    } catch (Exception e13) {
                        object = null;
                        e11 = e13;
                        objectInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        objectInputStream = null;
                    }
                } catch (FileNotFoundException e14) {
                    e = e14;
                    fileInputStream = null;
                    objectInputStream = null;
                } catch (Exception e15) {
                    objectInputStream = null;
                    object = null;
                    e11 = e15;
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectInputStream = null;
                }
                try {
                    try {
                        try {
                            object = objectInputStream.readObject();
                        } catch (Exception e16) {
                            e11 = e16;
                            object = null;
                        }
                        try {
                            objectInputStream.close();
                            try {
                                fileInputStream.close();
                            } catch (IOException e17) {
                                e17.printStackTrace();
                            }
                            try {
                                objectInputStream.close();
                            } catch (IOException e18) {
                                e = e18;
                                e.printStackTrace();
                            }
                        } catch (Exception e19) {
                            e11 = e19;
                            e11.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e21) {
                                    e21.printStackTrace();
                                }
                            }
                            if (objectInputStream != null) {
                                try {
                                    objectInputStream.close();
                                } catch (IOException e22) {
                                    e = e22;
                                    e.printStackTrace();
                                }
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        return object;
                    } catch (Throwable th4) {
                        th = th4;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e23) {
                                e23.printStackTrace();
                            }
                        }
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e24) {
                                e24.printStackTrace();
                            }
                        }
                        reentrantReadWriteLock.readLock().unlock();
                        throw th;
                    }
                } catch (FileNotFoundException e25) {
                    e = e25;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e26) {
                            e26.printStackTrace();
                        }
                    }
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e27) {
                            e27.printStackTrace();
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return null;
                }
            }
        }
        return null;
    }

    public static void j(String str, String str2, String str3) {
        String strF = f(str, str2);
        Map<String, ReadWriteLock> map = f91914d;
        ReadWriteLock reentrantReadWriteLock = map.get(strF);
        if (reentrantReadWriteLock == null) {
            synchronized (map) {
                reentrantReadWriteLock = new ReentrantReadWriteLock();
                map.put(strF, reentrantReadWriteLock);
            }
        }
        reentrantReadWriteLock.writeLock().lock();
        b(new File(strF, str3));
        reentrantReadWriteLock.writeLock().unlock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.BufferedWriter] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.BufferedWriter] */
    private static void k(String str, String str2) throws Throwable {
        JSONException e11;
        IOException e12;
        FileNotFoundException e13;
        org.json.b bVar;
        File file = new File(f91911a + File.separator + "deco_model");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "deco_model");
        try {
            try {
                try {
                    bVar = new org.json.b();
                    bVar.put("DECO_TPSERIALIZEUTILS_AES_KEY", (Object) str);
                    bVar.put("DECO_TPSERIALIZEUTILS_AES_VECTOR", (Object) str2);
                    str = new FileWriter(file2);
                } catch (FileNotFoundException e14) {
                    str2 = 0;
                    e13 = e14;
                    str = 0;
                } catch (IOException e15) {
                    str2 = 0;
                    e12 = e15;
                    str = 0;
                } catch (JSONException e16) {
                    str2 = 0;
                    e11 = e16;
                    str = 0;
                } catch (Throwable th2) {
                    str2 = 0;
                    th = th2;
                    str = 0;
                }
                try {
                    str2 = new BufferedWriter(str);
                } catch (FileNotFoundException e17) {
                    e13 = e17;
                    str2 = 0;
                } catch (IOException e18) {
                    e12 = e18;
                    str2 = 0;
                } catch (JSONException e19) {
                    e11 = e19;
                    str2 = 0;
                } catch (Throwable th3) {
                    th = th3;
                    str2 = 0;
                    if (str2 != 0) {
                        try {
                            str2.close();
                        } catch (IOException e21) {
                            qb0.a.e(e21.toString());
                            throw th;
                        }
                    }
                    if (str != 0) {
                        str.close();
                    }
                    throw th;
                }
                try {
                    str2.write(bVar.toString());
                    str2.flush();
                    str2.close();
                    str.close();
                } catch (FileNotFoundException e22) {
                    e13 = e22;
                    qb0.a.e(e13.toString());
                    if (str2 != 0) {
                        str2.close();
                    }
                    if (str != 0) {
                        str.close();
                    }
                } catch (IOException e23) {
                    e12 = e23;
                    qb0.a.e(e12.toString());
                    if (str2 != 0) {
                        str2.close();
                    }
                    if (str != 0) {
                        str.close();
                    }
                } catch (JSONException e24) {
                    e11 = e24;
                    qb0.a.e(e11.toString());
                    if (str2 != 0) {
                        str2.close();
                    }
                    if (str != 0) {
                        str.close();
                    }
                }
            } catch (IOException e25) {
                str = e25.toString();
                qb0.a.e(str);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void l(String str, Object obj, String str2, String str3) throws Throwable {
        o(obj, f(str, str2), str3);
    }

    public static void m(String str, Object obj, String str2, String str3) throws Throwable {
        l(str, f91913c.u(obj), str2, str3);
    }

    private static void n(String str, String str2, File file) {
        File file2 = new File(str);
        File file3 = new File(str2);
        qb0.a.b("upgradeCacheDirIfNeeded start...");
        if (!file3.exists() && file2.exists()) {
            qb0.a.j("upgradeCacheDirIfNeeded copy start...");
            a(file2, file);
            qb0.a.j("upgradeCacheDirIfNeeded copy end...");
        }
        qb0.a.b("upgradeCacheDirIfNeeded end...");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [xb0.a] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void o(Object obj, String str, String str2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        if (obj == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        ?? fileOutputStream = str + File.separator + str2;
        Map<String, ReadWriteLock> map = f91914d;
        ReadWriteLock reentrantReadWriteLock = map.get(str);
        if (reentrantReadWriteLock == null) {
            synchronized (map) {
                reentrantReadWriteLock = new ReentrantReadWriteLock();
                map.put(str, reentrantReadWriteLock);
            }
        }
        reentrantReadWriteLock.writeLock().lock();
        ?? r42 = 0;
        r42 = 0;
        r42 = 0;
        r42 = 0;
        r42 = 0;
        r42 = 0;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File((String) fileOutputStream));
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (IOException e11) {
                    e = e11;
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (IOException e13) {
                e = e13;
                fileOutputStream = 0;
            } catch (Exception e14) {
                e = e14;
                fileOutputStream = 0;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = 0;
            }
            try {
                objectOutputStream.writeObject(obj);
                objectOutputStream.flush();
                objectOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                r42 = f91912b;
                fileOutputStream.write(r42.d(byteArray));
                fileOutputStream.flush();
                fileOutputStream.close();
                try {
                    objectOutputStream.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            } catch (IOException e16) {
                e = e16;
                r42 = objectOutputStream;
                e.printStackTrace();
                if (r42 != 0) {
                    try {
                        r42.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                }
                if (fileOutputStream != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e18) {
                        e = e18;
                        e.printStackTrace();
                    }
                }
            } catch (Exception e19) {
                e = e19;
                r42 = objectOutputStream;
                e.printStackTrace();
                if (r42 != 0) {
                    try {
                        r42.close();
                    } catch (IOException e21) {
                        e21.printStackTrace();
                    }
                }
                if (fileOutputStream != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e22) {
                        e = e22;
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r42 = objectOutputStream;
                if (r42 != 0) {
                    try {
                        r42.close();
                    } catch (IOException e23) {
                        e23.printStackTrace();
                    }
                }
                if (fileOutputStream != 0) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e24) {
                        e24.printStackTrace();
                    }
                }
                reentrantReadWriteLock.writeLock().unlock();
                throw th;
            }
            try {
                fileOutputStream.close();
            } catch (IOException e25) {
                e = e25;
                e.printStackTrace();
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
