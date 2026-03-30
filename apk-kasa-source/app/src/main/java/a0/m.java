package a0;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f28d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f29e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f30f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f31g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f32h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f33a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<b, Bitmap> f34b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f35c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f36a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f37a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f38b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f39c;

        public b(c cVar) {
            this.f37a = cVar;
        }

        @Override // a0.l
        public void a() {
            this.f37a.c(this);
        }

        public void b(int i11, Bitmap.Config config) {
            this.f38b = i11;
            this.f39c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f38b == bVar.f38b && r0.j.d(this.f39c, bVar.f39c);
        }

        public int hashCode() {
            int i11 = this.f38b * 31;
            Bitmap.Config config = this.f39c;
            return i11 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f38b, this.f39c);
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    static class c extends a0.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // a0.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i11, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i11, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f28d = configArr;
        f29e = configArr;
        f30f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f31g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f32h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    private b g(int i11, Bitmap.Config config) {
        b bVarE = this.f33a.e(i11, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i11));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i11 * 8) {
                if (numCeilingKey.intValue() == i11) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVarE;
                        }
                    } else if (config2.equals(config)) {
                        return bVarE;
                    }
                }
                this.f33a.c(bVarE);
                return this.f33a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i11, Bitmap.Config config) {
        return "[" + i11 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f29e;
        }
        int i11 = a.f36a[config.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? new Bitmap.Config[]{config} : f32h : f31g : f30f : f28d;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f35c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f35c.put(config, treeMap);
        return treeMap;
    }

    @Override // a0.k
    public String a(int i11, int i12, Bitmap.Config config) {
        return h(r0.j.g(i11, i12, config), config);
    }

    @Override // a0.k
    public int b(Bitmap bitmap) {
        return r0.j.h(bitmap);
    }

    @Override // a0.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f33a.e(r0.j.h(bitmap), bitmap.getConfig());
        this.f34b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f38b));
        navigableMapJ.put(Integer.valueOf(bVarE.f38b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // a0.k
    @Nullable
    public Bitmap d(int i11, int i12, Bitmap.Config config) {
        b bVarG = g(r0.j.g(i11, i12, config), config);
        Bitmap bitmapA = this.f34b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f38b), bitmapA);
            bitmapA.reconfigure(i11, i12, config);
        }
        return bitmapA;
    }

    @Override // a0.k
    public String e(Bitmap bitmap) {
        return h(r0.j.h(bitmap), bitmap.getConfig());
    }

    @Override // a0.k
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f34b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(r0.j.h(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f34b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f35c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f35c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
