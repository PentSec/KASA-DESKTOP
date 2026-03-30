package com.enrique.stackblur;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class NativeBlurProcess {
    static final ExecutorService EXECUTOR;
    static final int EXECUTOR_THREADS;

    private static class NativeTask implements Callable<Void> {
        private final Bitmap _bitmapOut;
        private final int _coreIndex;
        private final int _radius;
        private final int _round;
        private final int _totalCores;

        public NativeTask(Bitmap bitmap, int i11, int i12, int i13, int i14) {
            this._bitmapOut = bitmap;
            this._radius = i11;
            this._totalCores = i12;
            this._coreIndex = i13;
            this._round = i14;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            NativeBlurProcess.functionToBlur(this._bitmapOut, this._radius, this._totalCores, this._coreIndex, this._round);
            return null;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        EXECUTOR_THREADS = iAvailableProcessors;
        EXECUTOR = Executors.newFixedThreadPool(iAvailableProcessors);
        System.loadLibrary("blur");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void functionToBlur(Bitmap bitmap, int i11, int i12, int i13, int i14);

    public Bitmap blur(Bitmap bitmap, float f11) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        int i11 = EXECUTOR_THREADS;
        ArrayList arrayList = new ArrayList(i11);
        ArrayList arrayList2 = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (int) f11;
            int i14 = i12;
            arrayList.add(new NativeTask(bitmapCopy, i13, i11, i14, 1));
            arrayList2.add(new NativeTask(bitmapCopy, i13, i11, i14, 2));
        }
        try {
            ExecutorService executorService = EXECUTOR;
            executorService.invokeAll(arrayList);
            executorService.invokeAll(arrayList2);
        } catch (InterruptedException unused) {
        }
        return bitmapCopy;
    }
}
