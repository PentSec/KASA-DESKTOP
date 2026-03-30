package com.google.android.gms.dynamite;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzb {

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    private static volatile ClassLoader zza;

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    private static volatile Thread zzb;

    @Nullable
    public static synchronized ClassLoader zza() {
        if (zza == null) {
            zza = zzb();
        }
        return zza;
    }

    @Nullable
    private static synchronized ClassLoader zzb() {
        ClassLoader contextClassLoader = null;
        if (zzb == null) {
            zzb = zzc();
            if (zzb == null) {
                return null;
            }
        }
        synchronized (zzb) {
            try {
                contextClassLoader = zzb.getContextClassLoader();
            } catch (SecurityException e11) {
                Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e11.getMessage());
            }
        }
        return contextClassLoader;
    }

    @Nullable
    private static synchronized Thread zzc() {
        SecurityException e11;
        Thread zzaVar;
        Thread thread;
        ThreadGroup threadGroup;
        ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup2 == null) {
            return null;
        }
        synchronized (Void.class) {
            try {
                int iActiveGroupCount = threadGroup2.activeGroupCount();
                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                threadGroup2.enumerate(threadGroupArr);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i12 >= iActiveGroupCount) {
                        threadGroup = null;
                        break;
                    }
                    threadGroup = threadGroupArr[i12];
                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                        break;
                    }
                    i12++;
                }
                if (threadGroup == null) {
                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                }
                int iActiveCount = threadGroup.activeCount();
                Thread[] threadArr = new Thread[iActiveCount];
                threadGroup.enumerate(threadArr);
                while (true) {
                    if (i11 >= iActiveCount) {
                        thread = null;
                        break;
                    }
                    thread = threadArr[i11];
                    if ("GmsDynamite".equals(thread.getName())) {
                        break;
                    }
                    i11++;
                }
            } catch (SecurityException e12) {
                e11 = e12;
                zzaVar = null;
            }
            if (thread == null) {
                try {
                    zzaVar = new zza(threadGroup, "GmsDynamite");
                } catch (SecurityException e13) {
                    e11 = e13;
                    zzaVar = thread;
                }
                try {
                    zzaVar.setContextClassLoader(null);
                    zzaVar.start();
                } catch (SecurityException e14) {
                    e11 = e14;
                    Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e11.getMessage());
                }
                thread = zzaVar;
            }
        }
        return thread;
    }
}
