package jk0;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import jk0.b;
import kk0.i;

/* JADX INFO: compiled from: ReLinkerInstance.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Set<String> f80188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final b.InterfaceC0569b f80189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final b.a f80190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f80191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f80192e;

    /* JADX INFO: compiled from: ReLinkerInstance.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f80193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f80194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f80195c;

        a(Context context, String str, String str2, b.c cVar) {
            this.f80193a = context;
            this.f80194b = str;
            this.f80195c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                jk0.c r1 = jk0.c.this     // Catch: org.extra.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.f80193a     // Catch: org.extra.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.f80194b     // Catch: org.extra.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.f80195c     // Catch: org.extra.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                jk0.c.a(r1, r2, r3, r4)     // Catch: org.extra.relinker.MissingLibraryException -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: jk0.c.a.run():void");
        }
    }

    /* JADX INFO: compiled from: ReLinkerInstance.java */
    class b implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f80197a;

        b(String str) {
            this.f80197a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f80197a);
        }
    }

    protected c() {
        this(new d(), new jk0.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, String str, String str2) throws Throwable {
        i iVar;
        if (this.f80188a.contains(str) && !this.f80191d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.f80189b.d(str);
            this.f80188a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e11) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e11));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.f80191d) {
                if (this.f80191d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                this.f80190c.a(context, this.f80189b.b(), this.f80189b.e(str), fileD, this);
            }
            try {
                if (this.f80192e) {
                    i iVar2 = null;
                    try {
                        iVar = new i(fileD);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        List<String> listC = iVar.c();
                        iVar.close();
                        Iterator<String> it = listC.iterator();
                        while (it.hasNext()) {
                            e(context, this.f80189b.a(it.next()));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        iVar2 = iVar;
                        iVar2.close();
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
            this.f80189b.c(fileD.getAbsolutePath());
            this.f80188a.add(str);
            i("%s (%s) was re-linked!", str, str2);
        }
    }

    protected void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.f80189b.e(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f80191d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                try {
                    file.delete();
                } catch (SecurityException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    protected File c(Context context) {
        return context.getDir("lib", 0);
    }

    protected File d(Context context, String str, String str2) {
        String strE = this.f80189b.e(str);
        if (e.a(str2)) {
            return new File(c(context), strE);
        }
        return new File(c(context), strE + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, b.c cVar) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (e.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        i("Beginning load of %s...", str);
        if (cVar == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, cVar)).start();
        }
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    protected c(b.InterfaceC0569b interfaceC0569b, b.a aVar) {
        this.f80188a = new HashSet();
        if (interfaceC0569b == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f80189b = interfaceC0569b;
        this.f80190c = aVar;
    }

    public void h(String str) {
    }
}
