package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.Okio;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, n<com.airbnb.lottie.e>> f2298a = new HashMap();

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class a implements i<com.airbnb.lottie.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2299a;

        a(String str) {
            this.f2299a = str;
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(com.airbnb.lottie.e eVar) {
            f.f2298a.remove(this.f2299a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class b implements i<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2300a;

        b(String str) {
            this.f2300a = str;
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            f.f2298a.remove(this.f2300a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class c implements Callable<m<com.airbnb.lottie.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2303c;

        c(Context context, String str, String str2) {
            this.f2301a = context;
            this.f2302b = str;
            this.f2303c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return l.b.e(this.f2301a, this.f2302b, this.f2303c);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class d implements Callable<m<com.airbnb.lottie.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2306c;

        d(Context context, String str, String str2) {
            this.f2304a = context;
            this.f2305b = str;
            this.f2306c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return f.g(this.f2304a, this.f2305b, this.f2306c);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class e implements Callable<m<com.airbnb.lottie.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f2307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f2309c;

        e(WeakReference weakReference, Context context, int i11) {
            this.f2307a = weakReference;
            this.f2308b = context;
            this.f2309c = i11;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            Context context = (Context) this.f2307a.get();
            if (context == null) {
                context = this.f2308b;
            }
            return f.o(context, this.f2309c);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class CallableC0055f implements Callable<m<com.airbnb.lottie.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f2310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2311b;

        CallableC0055f(InputStream inputStream, String str) {
            this.f2310a = inputStream;
            this.f2311b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return f.i(this.f2310a, this.f2311b);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class g implements Callable<m<com.airbnb.lottie.e>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.e f2312a;

        g(com.airbnb.lottie.e eVar) {
            this.f2312a = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return new m<>(this.f2312a);
        }
    }

    private static n<com.airbnb.lottie.e> b(@Nullable String str, Callable<m<com.airbnb.lottie.e>> callable) {
        com.airbnb.lottie.e eVarA = str == null ? null : i.f.b().a(str);
        if (eVarA != null) {
            return new n<>(new g(eVarA));
        }
        if (str != null) {
            Map<String, n<com.airbnb.lottie.e>> map = f2298a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        n<com.airbnb.lottie.e> nVar = new n<>(callable);
        if (str != null) {
            nVar.f(new a(str));
            nVar.e(new b(str));
            f2298a.put(str, nVar);
        }
        return nVar;
    }

    @Nullable
    private static h c(com.airbnb.lottie.e eVar, String str) {
        for (h hVar : eVar.i().values()) {
            if (hVar.b().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    public static n<com.airbnb.lottie.e> d(Context context, String str) {
        return e(context, str, "asset_" + str);
    }

    public static n<com.airbnb.lottie.e> e(Context context, String str, @Nullable String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> f(Context context, String str) {
        return g(context, str, "asset_" + str);
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> g(Context context, String str, @Nullable String str2) {
        try {
            return str.endsWith(".zip") ? s(new ZipInputStream(context.getAssets().open(str)), str2) : i(context.getAssets().open(str), str2);
        } catch (IOException e11) {
            return new m<>((Throwable) e11);
        }
    }

    public static n<com.airbnb.lottie.e> h(InputStream inputStream, @Nullable String str) {
        return b(str, new CallableC0055f(inputStream, str));
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> i(InputStream inputStream, @Nullable String str) {
        return j(inputStream, str, true);
    }

    @WorkerThread
    private static m<com.airbnb.lottie.e> j(InputStream inputStream, @Nullable String str, boolean z11) {
        try {
            return k(JsonReader.n(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z11) {
                n.j.c(inputStream);
            }
        }
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> k(JsonReader jsonReader, @Nullable String str) {
        return l(jsonReader, str, true);
    }

    private static m<com.airbnb.lottie.e> l(JsonReader jsonReader, @Nullable String str, boolean z11) {
        try {
            try {
                com.airbnb.lottie.e eVarA = m.t.a(jsonReader);
                if (str != null) {
                    i.f.b().c(str, eVarA);
                }
                m<com.airbnb.lottie.e> mVar = new m<>(eVarA);
                if (z11) {
                    n.j.c(jsonReader);
                }
                return mVar;
            } catch (Exception e11) {
                m<com.airbnb.lottie.e> mVar2 = new m<>(e11);
                if (z11) {
                    n.j.c(jsonReader);
                }
                return mVar2;
            }
        } catch (Throwable th2) {
            if (z11) {
                n.j.c(jsonReader);
            }
            throw th2;
        }
    }

    public static n<com.airbnb.lottie.e> m(Context context, @RawRes int i11) {
        return n(context, i11, v(context, i11));
    }

    public static n<com.airbnb.lottie.e> n(Context context, @RawRes int i11, @Nullable String str) {
        return b(str, new e(new WeakReference(context), context.getApplicationContext(), i11));
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> o(Context context, @RawRes int i11) {
        return p(context, i11, v(context, i11));
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> p(Context context, @RawRes int i11, @Nullable String str) {
        try {
            return i(context.getResources().openRawResource(i11), str);
        } catch (Resources.NotFoundException e11) {
            return new m<>((Throwable) e11);
        }
    }

    public static n<com.airbnb.lottie.e> q(Context context, String str) {
        return r(context, str, "url_" + str);
    }

    public static n<com.airbnb.lottie.e> r(Context context, String str, @Nullable String str2) {
        return b(str2, new c(context, str, str2));
    }

    @WorkerThread
    public static m<com.airbnb.lottie.e> s(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return t(zipInputStream, str);
        } finally {
            n.j.c(zipInputStream);
        }
    }

    @WorkerThread
    private static m<com.airbnb.lottie.e> t(ZipInputStream zipInputStream, @Nullable String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            com.airbnb.lottie.e eVarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    eVarB = l(JsonReader.n(Okio.buffer(Okio.source(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp")) {
                    map.put(name.split(MqttTopic.TOPIC_LEVEL_SEPARATOR)[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (eVarB == null) {
                return new m<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                h hVarC = c(eVarB, (String) entry.getKey());
                if (hVarC != null) {
                    hVarC.f(n.j.l((Bitmap) entry.getValue(), hVarC.e(), hVarC.c()));
                }
            }
            for (Map.Entry<String, h> entry2 : eVarB.i().entrySet()) {
                if (entry2.getValue().a() == null) {
                    return new m<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b()));
                }
            }
            if (str != null) {
                i.f.b().c(str, eVarB);
            }
            return new m<>(eVarB);
        } catch (IOException e11) {
            return new m<>((Throwable) e11);
        }
    }

    private static boolean u(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static String v(Context context, @RawRes int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(u(context) ? "_night_" : "_day_");
        sb2.append(i11);
        return sb2.toString();
    }
}
