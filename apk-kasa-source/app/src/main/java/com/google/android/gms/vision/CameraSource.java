package com.google.android.gms.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.SystemClock;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import androidx.annotation.RequiresPermission;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.gms.common.images.Size;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.vision.Frame;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class CameraSource {

    @SuppressLint({"InlinedApi"})
    public static final int CAMERA_FACING_BACK = 0;

    @SuppressLint({"InlinedApi"})
    public static final int CAMERA_FACING_FRONT = 1;
    private int facing;
    private int rotation;
    private Context zzg;
    private final Object zzh;
    private Camera zzi;
    private Size zzj;
    private float zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private String zzo;
    private SurfaceTexture zzp;
    private boolean zzq;
    private Thread zzr;
    private zza zzs;
    private Map<byte[], ByteBuffer> zzt;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public static class Builder {
        private final Detector<?> zzx;
        private CameraSource zzy;

        public Builder(Context context, Detector<?> detector) {
            CameraSource cameraSource = new CameraSource();
            this.zzy = cameraSource;
            if (context == null) {
                throw new IllegalArgumentException("No context supplied.");
            }
            if (detector == null) {
                throw new IllegalArgumentException("No detector supplied.");
            }
            this.zzx = detector;
            cameraSource.zzg = context;
        }

        public CameraSource build() {
            CameraSource cameraSource = this.zzy;
            cameraSource.getClass();
            cameraSource.zzs = cameraSource.new zza(this.zzx);
            return this.zzy;
        }

        public Builder setAutoFocusEnabled(boolean z11) {
            this.zzy.zzn = z11;
            return this;
        }

        public Builder setFacing(int i11) {
            if (i11 == 0 || i11 == 1) {
                this.zzy.facing = i11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(27);
            sb2.append("Invalid camera: ");
            sb2.append(i11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setFocusMode(String str) {
            if (!str.equals("continuous-video") && !str.equals("continuous-picture")) {
                Log.w("CameraSource", String.format("FocusMode %s is not supported for now.", str));
                str = null;
            }
            this.zzy.zzo = str;
            return this;
        }

        public Builder setRequestedFps(float f11) {
            if (f11 > 0.0f) {
                this.zzy.zzk = f11;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(28);
            sb2.append("Invalid fps: ");
            sb2.append(f11);
            throw new IllegalArgumentException(sb2.toString());
        }

        public Builder setRequestedPreviewSize(int i11, int i12) {
            if (i11 > 0 && i11 <= 1000000 && i12 > 0 && i12 <= 1000000) {
                this.zzy.zzl = i11;
                this.zzy.zzm = i12;
                return this;
            }
            StringBuilder sb2 = new StringBuilder(45);
            sb2.append("Invalid preview size: ");
            sb2.append(i11);
            sb2.append("x");
            sb2.append(i12);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public interface PictureCallback {
        void onPictureTaken(byte[] bArr);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    public interface ShutterCallback {
        void onShutter();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    class zza implements Runnable {
        private long zzab;
        private ByteBuffer zzad;
        private Detector<?> zzx;
        private long zzz = SystemClock.elapsedRealtime();
        private final Object lock = new Object();
        private boolean zzaa = true;
        private int zzac = 0;

        zza(Detector<?> detector) {
            this.zzx = detector;
        }

        @SuppressLint({"Assert"})
        final void release() {
            this.zzx.release();
            this.zzx = null;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"InlinedApi"})
        public final void run() {
            boolean z11;
            Frame frameBuild;
            ByteBuffer byteBuffer;
            while (true) {
                synchronized (this.lock) {
                    while (true) {
                        z11 = this.zzaa;
                        if (!z11 || this.zzad != null) {
                            break;
                        }
                        try {
                            this.lock.wait();
                        } catch (InterruptedException e11) {
                            Log.d("CameraSource", "Frame processing loop terminated.", e11);
                            return;
                        }
                    }
                    if (!z11) {
                        return;
                    }
                    frameBuild = new Frame.Builder().setImageData(this.zzad, CameraSource.this.zzj.getWidth(), CameraSource.this.zzj.getHeight(), 17).setId(this.zzac).setTimestampMillis(this.zzab).setRotation(CameraSource.this.rotation).build();
                    byteBuffer = this.zzad;
                    this.zzad = null;
                }
                try {
                    this.zzx.receiveFrame(frameBuild);
                } catch (Exception e12) {
                    Log.e("CameraSource", "Exception thrown from receiver.", e12);
                } finally {
                    CameraSource.this.zzi.addCallbackBuffer(byteBuffer.array());
                }
            }
        }

        final void setActive(boolean z11) {
            synchronized (this.lock) {
                this.zzaa = z11;
                this.lock.notifyAll();
            }
        }

        final void zza(byte[] bArr, Camera camera) {
            synchronized (this.lock) {
                ByteBuffer byteBuffer = this.zzad;
                if (byteBuffer != null) {
                    camera.addCallbackBuffer(byteBuffer.array());
                    this.zzad = null;
                }
                if (!CameraSource.this.zzt.containsKey(bArr)) {
                    Log.d("CameraSource", "Skipping frame. Could not find ByteBuffer associated with the image data from the camera.");
                    return;
                }
                this.zzab = SystemClock.elapsedRealtime() - this.zzz;
                this.zzac++;
                this.zzad = (ByteBuffer) CameraSource.this.zzt.get(bArr);
                this.lock.notifyAll();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    class zzb implements Camera.PreviewCallback {
        private zzb() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] bArr, Camera camera) {
            CameraSource.this.zzs.zza(bArr, camera);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    class zzc implements Camera.PictureCallback {
        private PictureCallback zzaf;

        private zzc() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public final void onPictureTaken(byte[] bArr, Camera camera) {
            PictureCallback pictureCallback = this.zzaf;
            if (pictureCallback != null) {
                pictureCallback.onPictureTaken(bArr);
            }
            synchronized (CameraSource.this.zzh) {
                if (CameraSource.this.zzi != null) {
                    CameraSource.this.zzi.startPreview();
                }
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static class zzd implements Camera.ShutterCallback {
        private ShutterCallback zzag;

        private zzd() {
        }

        @Override // android.hardware.Camera.ShutterCallback
        public final void onShutter() {
            ShutterCallback shutterCallback = this.zzag;
            if (shutterCallback != null) {
                shutterCallback.onShutter();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    @VisibleForTesting
    static class zze {
        private Size zzaj;
        private Size zzak;

        public zze(Camera.Size size, Camera.Size size2) {
            this.zzaj = new Size(size.width, size.height);
            if (size2 != null) {
                this.zzak = new Size(size2.width, size2.height);
            }
        }

        public final Size zzc() {
            return this.zzaj;
        }

        public final Size zzd() {
            return this.zzak;
        }
    }

    private CameraSource() {
        this.zzh = new Object();
        this.facing = 0;
        this.zzk = 30.0f;
        this.zzl = 1024;
        this.zzm = 768;
        this.zzn = false;
        this.zzt = new HashMap();
    }

    @SuppressLint({"InlinedApi"})
    private final byte[] zza(Size size) {
        byte[] bArr = new byte[((int) Math.ceil(((double) ((size.getHeight() * size.getWidth()) * ImageFormat.getBitsPerPixel(17))) / 8.0d)) + 1];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (!byteBufferWrap.hasArray() || byteBufferWrap.array() != bArr) {
            throw new IllegalStateException("Failed to create valid buffer for camera source.");
        }
        this.zzt.put(bArr, byteBufferWrap);
        return bArr;
    }

    @SuppressLint({"InlinedApi"})
    private final Camera zzb() throws IOException {
        int i11;
        int i12;
        int i13;
        int i14 = this.facing;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i15 = 0;
        while (true) {
            if (i15 >= Camera.getNumberOfCameras()) {
                i15 = -1;
                break;
            }
            Camera.getCameraInfo(i15, cameraInfo);
            if (cameraInfo.facing == i14) {
                break;
            }
            i15++;
        }
        if (i15 == -1) {
            throw new IOException("Could not find requested camera.");
        }
        Camera cameraOpen = Camera.open(i15);
        int i16 = this.zzl;
        int i17 = this.zzm;
        Camera.Parameters parameters = cameraOpen.getParameters();
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            float f11 = size.width / size.height;
            Iterator<Camera.Size> it = supportedPictureSizes.iterator();
            while (true) {
                if (it.hasNext()) {
                    Camera.Size next = it.next();
                    if (Math.abs(f11 - (next.width / next.height)) < 0.01f) {
                        arrayList.add(new zze(size, next));
                        break;
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            Log.w("CameraSource", "No preview sizes have a corresponding same-aspect-ratio picture size");
            Iterator<Camera.Size> it2 = supportedPreviewSizes.iterator();
            while (it2.hasNext()) {
                arrayList.add(new zze(it2.next(), null));
            }
        }
        int size2 = arrayList.size();
        int i18 = Integer.MAX_VALUE;
        int i19 = 0;
        int i21 = Integer.MAX_VALUE;
        zze zzeVar = null;
        while (i19 < size2) {
            Object obj = arrayList.get(i19);
            i19++;
            zze zzeVar2 = (zze) obj;
            Size sizeZzc = zzeVar2.zzc();
            int iAbs = Math.abs(sizeZzc.getWidth() - i16) + Math.abs(sizeZzc.getHeight() - i17);
            if (iAbs < i21) {
                zzeVar = zzeVar2;
                i21 = iAbs;
            }
        }
        if (zzeVar == null) {
            throw new IOException("Could not find suitable preview size.");
        }
        Size sizeZzd = zzeVar.zzd();
        this.zzj = zzeVar.zzc();
        int i22 = (int) (this.zzk * 1000.0f);
        int[] iArr = null;
        for (int[] iArr2 : cameraOpen.getParameters().getSupportedPreviewFpsRange()) {
            int iAbs2 = Math.abs(i22 - iArr2[0]) + Math.abs(i22 - iArr2[1]);
            if (iAbs2 < i18) {
                iArr = iArr2;
                i18 = iAbs2;
            }
        }
        if (iArr == null) {
            throw new IOException("Could not find suitable preview frames per second range.");
        }
        Camera.Parameters parameters2 = cameraOpen.getParameters();
        if (sizeZzd != null) {
            parameters2.setPictureSize(sizeZzd.getWidth(), sizeZzd.getHeight());
        }
        parameters2.setPreviewSize(this.zzj.getWidth(), this.zzj.getHeight());
        parameters2.setPreviewFpsRange(iArr[0], iArr[1]);
        parameters2.setPreviewFormat(17);
        int rotation = ((WindowManager) this.zzg.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i11 = 0;
        } else if (rotation == 1) {
            i11 = 90;
        } else if (rotation == 2) {
            i11 = 180;
        } else if (rotation != 3) {
            StringBuilder sb2 = new StringBuilder(31);
            sb2.append("Bad rotation value: ");
            sb2.append(rotation);
            Log.e("CameraSource", sb2.toString());
            i11 = 0;
        } else {
            i11 = SubsamplingScaleImageView.ORIENTATION_270;
        }
        Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
        Camera.getCameraInfo(i15, cameraInfo2);
        if (cameraInfo2.facing == 1) {
            i12 = (cameraInfo2.orientation + i11) % 360;
            i13 = (360 - i12) % 360;
        } else {
            i12 = ((cameraInfo2.orientation - i11) + 360) % 360;
            i13 = i12;
        }
        this.rotation = i12 / 90;
        cameraOpen.setDisplayOrientation(i13);
        parameters2.setRotation(i12);
        if (this.zzo != null) {
            if (parameters2.getSupportedFocusModes().contains(this.zzo)) {
                parameters2.setFocusMode(this.zzo);
            } else {
                Log.w("CameraSource", String.format("FocusMode %s is not supported on this device.", this.zzo));
                this.zzo = null;
            }
        }
        if (this.zzo == null && this.zzn) {
            if (parameters2.getSupportedFocusModes().contains("continuous-video")) {
                parameters2.setFocusMode("continuous-video");
                this.zzo = "continuous-video";
            } else {
                Log.i("CameraSource", "Camera auto focus is not supported on this device.");
            }
        }
        cameraOpen.setParameters(parameters2);
        cameraOpen.setPreviewCallbackWithBuffer(new zzb());
        cameraOpen.addCallbackBuffer(zza(this.zzj));
        cameraOpen.addCallbackBuffer(zza(this.zzj));
        cameraOpen.addCallbackBuffer(zza(this.zzj));
        cameraOpen.addCallbackBuffer(zza(this.zzj));
        return cameraOpen;
    }

    public int getCameraFacing() {
        return this.facing;
    }

    public Size getPreviewSize() {
        return this.zzj;
    }

    public void release() {
        synchronized (this.zzh) {
            stop();
            this.zzs.release();
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    public CameraSource start() throws IOException {
        synchronized (this.zzh) {
            if (this.zzi != null) {
                return this;
            }
            this.zzi = zzb();
            SurfaceTexture surfaceTexture = new SurfaceTexture(100);
            this.zzp = surfaceTexture;
            this.zzi.setPreviewTexture(surfaceTexture);
            this.zzq = true;
            this.zzi.startPreview();
            Thread thread = new Thread(this.zzs);
            this.zzr = thread;
            thread.setName("gms.vision.CameraSource");
            this.zzs.setActive(true);
            this.zzr.start();
            return this;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x000e, B:10:0x0019, B:11:0x001b, B:13:0x001f, B:14:0x0027, B:16:0x002b, B:21:0x0058, B:17:0x0031, B:20:0x0038, B:22:0x005f, B:23:0x0064, B:9:0x0012), top: B:30:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[Catch: all -> 0x0066, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x000e, B:10:0x0019, B:11:0x001b, B:13:0x001f, B:14:0x0027, B:16:0x002b, B:21:0x0058, B:17:0x0031, B:20:0x0038, B:22:0x005f, B:23:0x0064, B:9:0x0012), top: B:30:0x0003, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void stop() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.zzh
            monitor-enter(r0)
            com.google.android.gms.vision.CameraSource$zza r1 = r6.zzs     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r1.setActive(r2)     // Catch: java.lang.Throwable -> L66
            java.lang.Thread r1 = r6.zzr     // Catch: java.lang.Throwable -> L66
            r2 = 0
            if (r1 == 0) goto L1b
            r1.join()     // Catch: java.lang.InterruptedException -> L12 java.lang.Throwable -> L66
            goto L19
        L12:
            java.lang.String r1 = "CameraSource"
            java.lang.String r3 = "Frame processing thread interrupted on release."
            android.util.Log.d(r1, r3)     // Catch: java.lang.Throwable -> L66
        L19:
            r6.zzr = r2     // Catch: java.lang.Throwable -> L66
        L1b:
            android.hardware.Camera r1 = r6.zzi     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L5f
            r1.stopPreview()     // Catch: java.lang.Throwable -> L66
            android.hardware.Camera r1 = r6.zzi     // Catch: java.lang.Throwable -> L66
            r1.setPreviewCallbackWithBuffer(r2)     // Catch: java.lang.Throwable -> L66
            boolean r1 = r6.zzq     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            if (r1 == 0) goto L31
            android.hardware.Camera r1 = r6.zzi     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            r1.setPreviewTexture(r2)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            goto L58
        L31:
            android.hardware.Camera r1 = r6.zzi     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            r1.setPreviewDisplay(r2)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L66
            goto L58
        L37:
            r1 = move-exception
            java.lang.String r3 = "CameraSource"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L66
            int r4 = r1.length()     // Catch: java.lang.Throwable -> L66
            int r4 = r4 + 32
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = "Failed to clear camera preview: "
            r5.append(r4)     // Catch: java.lang.Throwable -> L66
            r5.append(r1)     // Catch: java.lang.Throwable -> L66
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L66
            android.util.Log.e(r3, r1)     // Catch: java.lang.Throwable -> L66
        L58:
            android.hardware.Camera r1 = r6.zzi     // Catch: java.lang.Throwable -> L66
            r1.release()     // Catch: java.lang.Throwable -> L66
            r6.zzi = r2     // Catch: java.lang.Throwable -> L66
        L5f:
            java.util.Map<byte[], java.nio.ByteBuffer> r1 = r6.zzt     // Catch: java.lang.Throwable -> L66
            r1.clear()     // Catch: java.lang.Throwable -> L66
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            return
        L66:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L66
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.vision.CameraSource.stop():void");
    }

    public void takePicture(ShutterCallback shutterCallback, PictureCallback pictureCallback) {
        synchronized (this.zzh) {
            if (this.zzi != null) {
                zzd zzdVar = new zzd();
                zzdVar.zzag = shutterCallback;
                zzc zzcVar = new zzc();
                zzcVar.zzaf = pictureCallback;
                this.zzi.takePicture(zzdVar, null, null, zzcVar);
            }
        }
    }

    @RequiresPermission("android.permission.CAMERA")
    public CameraSource start(SurfaceHolder surfaceHolder) throws IOException {
        synchronized (this.zzh) {
            if (this.zzi != null) {
                return this;
            }
            Camera cameraZzb = zzb();
            this.zzi = cameraZzb;
            cameraZzb.setPreviewDisplay(surfaceHolder);
            this.zzi.startPreview();
            this.zzr = new Thread(this.zzs);
            this.zzs.setActive(true);
            this.zzr.start();
            this.zzq = false;
            return this;
        }
    }
}
