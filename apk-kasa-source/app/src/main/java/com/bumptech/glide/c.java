package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.d;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.b0;
import com.bumptech.glide.load.resource.bitmap.d0;
import com.bumptech.glide.load.resource.bitmap.f0;
import com.bumptech.glide.load.resource.bitmap.r;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import d0.a;
import d0.b;
import d0.d;
import d0.e;
import d0.f;
import d0.k;
import d0.s;
import d0.t;
import d0.u;
import d0.v;
import d0.w;
import d0.x;
import e0.a;
import e0.b;
import e0.c;
import e0.d;
import e0.g;
import g0.a;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @GuardedBy("Glide.class")
    private static volatile c f2665q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static volatile boolean f2666r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.i f2667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.d f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0.h f2669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f2670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Registry f2671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0.b f2672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.i f2673g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l0.b f2674i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a f2676o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("managers")
    private final List<i> f2675k = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MemoryCategory f2677p = MemoryCategory.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        @NonNull
        com.bumptech.glide.request.g build();
    }

    c(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.i iVar, @NonNull b0.h hVar, @NonNull a0.d dVar, @NonNull a0.b bVar, @NonNull com.bumptech.glide.manager.i iVar2, @NonNull l0.b bVar2, int i11, @NonNull a aVar, @NonNull Map<Class<?>, j<?, ?>> map, @NonNull List<com.bumptech.glide.request.f<Object>> list, f fVar) {
        y.f gVar;
        y.f d0Var;
        Registry registry;
        this.f2667a = iVar;
        this.f2668b = dVar;
        this.f2672f = bVar;
        this.f2669c = hVar;
        this.f2673g = iVar2;
        this.f2674i = bVar2;
        this.f2676o = aVar;
        Resources resources = context.getResources();
        Registry registry2 = new Registry();
        this.f2671e = registry2;
        registry2.o(new DefaultImageHeaderParser());
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 27) {
            registry2.o(new u());
        }
        List<ImageHeaderParser> listG = registry2.g();
        j0.a aVar2 = new j0.a(context, listG, dVar, bVar);
        y.f<ParcelFileDescriptor, Bitmap> fVarH = VideoDecoder.h(dVar);
        r rVar = new r(registry2.g(), resources.getDisplayMetrics(), dVar, bVar);
        if (!fVar.a(d.b.class) || i12 < 28) {
            gVar = new com.bumptech.glide.load.resource.bitmap.g(rVar);
            d0Var = new d0(rVar, bVar);
        } else {
            d0Var = new y();
            gVar = new com.bumptech.glide.load.resource.bitmap.i();
        }
        h0.e eVar = new h0.e(context);
        s.c cVar = new s.c(resources);
        s.d dVar2 = new s.d(resources);
        s.b bVar3 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        com.bumptech.glide.load.resource.bitmap.c cVar2 = new com.bumptech.glide.load.resource.bitmap.c(bVar);
        k0.a aVar4 = new k0.a();
        k0.d dVar3 = new k0.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry2.c(ByteBuffer.class, new d0.c()).c(InputStream.class, new t(bVar)).e("Bitmap", ByteBuffer.class, Bitmap.class, gVar).e("Bitmap", InputStream.class, Bitmap.class, d0Var);
        if (ParcelFileDescriptorRewinder.c()) {
            registry2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new a0(rVar));
        }
        registry2.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, fVarH).e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(dVar)).a(Bitmap.class, Bitmap.class, v.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new f0()).d(Bitmap.class, cVar2).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, d0Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, fVarH)).d(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(dVar, cVar2)).e("Gif", InputStream.class, GifDrawable.class, new j0.h(listG, aVar2, bVar)).e("Gif", ByteBuffer.class, GifDrawable.class, aVar2).d(GifDrawable.class, new j0.c()).a(x.a.class, x.a.class, v.a.a()).e("Bitmap", x.a.class, Bitmap.class, new j0.f(dVar)).b(Uri.class, Drawable.class, eVar).b(Uri.class, Bitmap.class, new b0(eVar, dVar)).p(new a.C0492a()).a(File.class, ByteBuffer.class, new d.b()).a(File.class, InputStream.class, new f.e()).b(File.class, File.class, new i0.a()).a(File.class, ParcelFileDescriptor.class, new f.b()).a(File.class, File.class, v.a.a()).p(new k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            registry = registry2;
            registry.p(new ParcelFileDescriptorRewinder.a());
        } else {
            registry = registry2;
        }
        Class cls = Integer.TYPE;
        registry.a(cls, InputStream.class, cVar).a(cls, ParcelFileDescriptor.class, bVar3).a(Integer.class, InputStream.class, cVar).a(Integer.class, ParcelFileDescriptor.class, bVar3).a(Integer.class, Uri.class, dVar2).a(cls, AssetFileDescriptor.class, aVar3).a(Integer.class, AssetFileDescriptor.class, aVar3).a(cls, Uri.class, dVar2).a(String.class, InputStream.class, new e.c()).a(Uri.class, InputStream.class, new e.c()).a(String.class, InputStream.class, new u.c()).a(String.class, ParcelFileDescriptor.class, new u.b()).a(String.class, AssetFileDescriptor.class, new u.a()).a(Uri.class, InputStream.class, new a.c(context.getAssets())).a(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets())).a(Uri.class, InputStream.class, new b.a(context)).a(Uri.class, InputStream.class, new c.a(context));
        if (i12 >= 29) {
            registry.a(Uri.class, InputStream.class, new d.c(context));
            registry.a(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        registry.a(Uri.class, InputStream.class, new w.d(contentResolver)).a(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver)).a(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver)).a(Uri.class, InputStream.class, new x.a()).a(URL.class, InputStream.class, new g.a()).a(Uri.class, File.class, new k.a(context)).a(d0.g.class, InputStream.class, new a.C0458a()).a(byte[].class, ByteBuffer.class, new b.a()).a(byte[].class, InputStream.class, new b.d()).a(Uri.class, Uri.class, v.a.a()).a(Drawable.class, Drawable.class, v.a.a()).b(Drawable.class, Drawable.class, new h0.f()).q(Bitmap.class, BitmapDrawable.class, new k0.b(resources)).q(Bitmap.class, byte[].class, aVar4).q(Drawable.class, byte[].class, new k0.c(dVar, aVar4, dVar3)).q(GifDrawable.class, byte[].class, dVar3);
        y.f<ByteBuffer, Bitmap> fVarD = VideoDecoder.d(dVar);
        registry.b(ByteBuffer.class, Bitmap.class, fVarD);
        registry.b(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, fVarD));
        this.f2670d = new e(context, bVar, registry, new o0.g(), aVar, map, list, iVar, fVar, i11);
    }

    @GuardedBy("Glide.class")
    private static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (f2666r) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f2666r = true;
        m(context, generatedAppGlideModule);
        f2666r = false;
    }

    @NonNull
    public static c c(@NonNull Context context) {
        if (f2665q == null) {
            GeneratedAppGlideModule generatedAppGlideModuleD = d(context.getApplicationContext());
            synchronized (c.class) {
                if (f2665q == null) {
                    a(context, generatedAppGlideModuleD);
                }
            }
        }
        return f2665q;
    }

    @Nullable
    private static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e11) {
            q(e11);
            return null;
        } catch (InstantiationException e12) {
            q(e12);
            return null;
        } catch (NoSuchMethodException e13) {
            q(e13);
            return null;
        } catch (InvocationTargetException e14) {
            q(e14);
            return null;
        }
    }

    @NonNull
    private static com.bumptech.glide.manager.i l(@Nullable Context context) {
        r0.i.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    @GuardedBy("Glide.class")
    private static void m(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new d(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    private static void n(@NonNull Context context, @NonNull d dVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<m0.b> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listEmptyList = new m0.d(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<m0.b> it = listEmptyList.iterator();
            while (it.hasNext()) {
                m0.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<m0.b> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<m0.b> it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext);
        for (m0.b bVar : listEmptyList) {
            try {
                bVar.b(applicationContext, cVarA, cVarA.f2671e);
            } catch (AbstractMethodError e11) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e11);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, cVarA, cVarA.f2671e);
        }
        applicationContext.registerComponentCallbacks(cVarA);
        f2665q = cVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static i t(@NonNull Activity activity) {
        return l(activity).j(activity);
    }

    @NonNull
    public static i u(@NonNull Context context) {
        return l(context).l(context);
    }

    @NonNull
    public static i v(@NonNull View view) {
        return l(view.getContext()).m(view);
    }

    @NonNull
    public static i w(@NonNull Fragment fragment) {
        return l(fragment.getContext()).n(fragment);
    }

    @NonNull
    public static i x(@NonNull FragmentActivity fragmentActivity) {
        return l(fragmentActivity).o(fragmentActivity);
    }

    public void b() {
        r0.j.b();
        this.f2669c.b();
        this.f2668b.b();
        this.f2672f.b();
    }

    @NonNull
    public a0.b e() {
        return this.f2672f;
    }

    @NonNull
    public a0.d f() {
        return this.f2668b;
    }

    l0.b g() {
        return this.f2674i;
    }

    @NonNull
    public Context h() {
        return this.f2670d.getBaseContext();
    }

    @NonNull
    e i() {
        return this.f2670d;
    }

    @NonNull
    public Registry j() {
        return this.f2671e;
    }

    @NonNull
    public com.bumptech.glide.manager.i k() {
        return this.f2673g;
    }

    void o(i iVar) {
        synchronized (this.f2675k) {
            if (this.f2675k.contains(iVar)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.f2675k.add(iVar);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        r(i11);
    }

    boolean p(@NonNull o0.k<?> kVar) {
        synchronized (this.f2675k) {
            Iterator<i> it = this.f2675k.iterator();
            while (it.hasNext()) {
                if (it.next().C(kVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void r(int i11) {
        r0.j.b();
        synchronized (this.f2675k) {
            Iterator<i> it = this.f2675k.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i11);
            }
        }
        this.f2669c.a(i11);
        this.f2668b.a(i11);
        this.f2672f.a(i11);
    }

    void s(i iVar) {
        synchronized (this.f2675k) {
            if (!this.f2675k.contains(iVar)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.f2675k.remove(iVar);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
