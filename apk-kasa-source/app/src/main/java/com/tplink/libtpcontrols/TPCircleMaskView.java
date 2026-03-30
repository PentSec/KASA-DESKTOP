package com.tplink.libtpcontrols;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes6.dex */
public class TPCircleMaskView extends AppCompatImageView {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Xfermode f68224g = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Xfermode f68225i = new PorterDuffXfermode(PorterDuff.Mode.DST_OVER);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static ExecutorService f68226k = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f68227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f68228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f68229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f68230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f68231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e f68232f;

    interface a {
        void a(Bitmap bitmap);
    }

    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile c f68233b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f68234a;

        b(String str) {
            this.f68234a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v4, types: [android.graphics.Bitmap] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.io.BufferedInputStream] */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r10v5, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r10v7, types: [java.net.HttpURLConnection, java.net.URLConnection] */
        private Bitmap b(String str) throws Throwable {
            BufferedInputStream bufferedInputStream;
            Throwable th2;
            BufferedInputStream bufferedInputStream2;
            Bitmap bitmapDecodeByteArray;
            ?? r02 = 0;
            r02 = 0;
            ?? r03 = 0;
            r02 = 0;
            try {
                try {
                    str = (HttpURLConnection) new URL(str).openConnection();
                    try {
                        str.setConnectTimeout(10000);
                        str.setReadTimeout(30000);
                        if (str.getResponseCode() == 200) {
                            bufferedInputStream2 = new BufferedInputStream(str.getInputStream());
                            try {
                                byte[] bArr = new byte[4096];
                                byte[] bArr2 = null;
                                while (true) {
                                    int i11 = bufferedInputStream2.read(bArr);
                                    if (i11 == -1) {
                                        break;
                                    }
                                    byte[] bArr3 = new byte[(bArr2 == null ? 0 : bArr2.length) + i11];
                                    if (bArr2 != null) {
                                        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                        System.arraycopy(bArr, 0, bArr3, bArr2.length, i11);
                                    } else {
                                        System.arraycopy(bArr, 0, bArr3, 0, i11);
                                    }
                                    bArr2 = bArr3;
                                }
                                bitmapDecodeByteArray = bArr2 != null ? BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length) : null;
                                qb0.a.d("avatar", "downloaded:" + bitmapDecodeByteArray);
                                r02 = bufferedInputStream2;
                                r03 = r02;
                            } catch (Exception e11) {
                                e = e11;
                                e.printStackTrace();
                                if (bufferedInputStream2 != null) {
                                    try {
                                        bufferedInputStream2.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                                if (str == 0) {
                                    return r02;
                                }
                                str.disconnect();
                                return r02;
                            }
                        } else {
                            bitmapDecodeByteArray = null;
                        }
                        if (r03 != 0) {
                            try {
                                r03.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        str.disconnect();
                        return bitmapDecodeByteArray;
                    } catch (Exception e14) {
                        e = e14;
                        bufferedInputStream2 = null;
                    } catch (Throwable th3) {
                        bufferedInputStream = null;
                        th2 = th3;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (str == 0) {
                            throw th2;
                        }
                        str.disconnect();
                        throw th2;
                    }
                } catch (Exception e16) {
                    e = e16;
                    str = 0;
                    bufferedInputStream2 = null;
                } catch (Throwable th4) {
                    bufferedInputStream = null;
                    th2 = th4;
                    str = 0;
                }
            } catch (Throwable th5) {
                th2 = th5;
            }
        }

        public Bitmap a(Context context) throws Throwable {
            if (f68233b == null) {
                synchronized (c.class) {
                    if (f68233b == null) {
                        f68233b = new c(context);
                    }
                }
            }
            String str = this.f68234a;
            if (str == null || str.isEmpty()) {
                return null;
            }
            Bitmap bitmapF = f68233b.f(this.f68234a);
            if (bitmapF != null) {
                return bitmapF;
            }
            Bitmap bitmapB = b(this.f68234a);
            if (bitmapB == null) {
                return bitmapB;
            }
            f68233b.k(this.f68234a, bitmapB);
            return bitmapB;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ConcurrentHashMap<String, SoftReference<Bitmap>> f68235a = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f68236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f68237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ExecutorService f68238d;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f68239a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bitmap f68240b;

            a(String str, Bitmap bitmap) {
                this.f68239a = str;
                this.f68240b = bitmap;
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:29:0x0063). Please report as a decompilation issue!!! */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() throws java.lang.Throwable {
                /*
                    r8 = this;
                    com.tplink.libtpcontrols.TPCircleMaskView$c r0 = com.tplink.libtpcontrols.TPCircleMaskView.c.this
                    boolean r0 = com.tplink.libtpcontrols.TPCircleMaskView.c.a(r0)
                    if (r0 == 0) goto L63
                    r0 = 0
                    java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    com.tplink.libtpcontrols.TPCircleMaskView$c r4 = com.tplink.libtpcontrols.TPCircleMaskView.c.this     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    java.lang.String r4 = com.tplink.libtpcontrols.TPCircleMaskView.c.b(r4)     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    com.tplink.libtpcontrols.TPCircleMaskView$c r5 = com.tplink.libtpcontrols.TPCircleMaskView.c.this     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    java.lang.String r6 = r8.f68239a     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    java.lang.String r5 = com.tplink.libtpcontrols.TPCircleMaskView.c.c(r5, r6)     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    r3 = 2048(0x800, float:2.87E-42)
                    r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3a java.io.FileNotFoundException -> L3f
                    android.graphics.Bitmap r0 = r8.f68240b     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L54
                    android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L54
                    r3 = 100
                    r0.compress(r2, r3, r1)     // Catch: java.io.FileNotFoundException -> L38 java.lang.Throwable -> L54
                    r1.flush()     // Catch: java.io.IOException -> L4f
                    r1.close()     // Catch: java.io.IOException -> L4f
                    goto L63
                L38:
                    r0 = move-exception
                    goto L43
                L3a:
                    r1 = move-exception
                    r7 = r1
                    r1 = r0
                    r0 = r7
                    goto L55
                L3f:
                    r1 = move-exception
                    r7 = r1
                    r1 = r0
                    r0 = r7
                L43:
                    r0.printStackTrace()     // Catch: java.lang.Throwable -> L54
                    if (r1 == 0) goto L63
                    r1.flush()     // Catch: java.io.IOException -> L4f
                    r1.close()     // Catch: java.io.IOException -> L4f
                    goto L63
                L4f:
                    r0 = move-exception
                    r0.printStackTrace()
                    goto L63
                L54:
                    r0 = move-exception
                L55:
                    if (r1 == 0) goto L62
                    r1.flush()     // Catch: java.io.IOException -> L5e
                    r1.close()     // Catch: java.io.IOException -> L5e
                    goto L62
                L5e:
                    r1 = move-exception
                    r1.printStackTrace()
                L62:
                    throw r0
                L63:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpcontrols.TPCircleMaskView.c.a.run():void");
            }
        }

        c(Context context) {
            this.f68236b = context.getApplicationContext().getCacheDir().getAbsolutePath() + "/image_cache/";
            File file = new File(this.f68236b);
            file.mkdirs();
            this.f68237c = file.exists();
            this.f68238d = Executors.newSingleThreadExecutor();
        }

        private void d(String str, Bitmap bitmap) {
            this.f68238d.execute(new a(str, bitmap));
        }

        private void e(String str, Bitmap bitmap) {
            this.f68235a.put(i(str), new SoftReference<>(bitmap));
        }

        private Bitmap g(String str) {
            if (this.f68237c) {
                String strJ = j(str);
                if (new File(strJ).exists()) {
                    return BitmapFactory.decodeFile(strJ);
                }
            }
            return null;
        }

        private Bitmap h(String str) {
            SoftReference<Bitmap> softReference = this.f68235a.get(i(str));
            if (softReference != null) {
                return softReference.get();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String i(String str) {
            if (str != null) {
                return str.substring(str.lastIndexOf(MqttTopic.TOPIC_LEVEL_SEPARATOR) + 1);
            }
            throw new RuntimeException("Null url passed in");
        }

        private String j(String str) {
            return this.f68236b + i(str);
        }

        public Bitmap f(String str) {
            Bitmap bitmapH = h(str);
            if (bitmapH == null && (bitmapH = g(str)) != null) {
                e(str, bitmapH);
            }
            return bitmapH;
        }

        public void k(String str, Bitmap bitmap) {
            e(str, bitmap);
            d(str, bitmap);
        }
    }

    public static class d extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f68242a;

        d(a aVar) {
            this.f68242a = aVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bitmap bitmap = (Bitmap) message.obj;
            this.f68242a.a(bitmap);
            if (bitmap != null) {
                bitmap.isRecycled();
            }
        }
    }

    public static class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f68243a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f68244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f68245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f68246d;

        e(Context context, b bVar, d dVar) {
            this.f68245c = bVar;
            this.f68246d = context;
            this.f68244b = dVar;
        }

        public void a() {
            this.f68243a = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f68245c;
            if (bVar != null) {
                d dVar = this.f68244b;
                if (dVar != null && !this.f68243a) {
                    dVar.sendMessage(dVar.obtainMessage(0, bVar.a(this.f68246d)));
                }
                this.f68246d = null;
            }
        }
    }

    public TPCircleMaskView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f68227a = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPCircleMaskView);
        this.f68228b = typedArrayObtainStyledAttributes.getColor(n.TPCircleMaskView_tp_strokeColor, -1);
        float dimension = typedArrayObtainStyledAttributes.getDimension(n.TPCircleMaskView_tp_strokeWidth, 0.0f);
        this.f68229c = dimension;
        this.f68230d = (int) (2.0f * dimension);
        this.f68231e = dimension;
        typedArrayObtainStyledAttributes.recycle();
    }

    private Bitmap b() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth() - this.f68230d, getHeight() - this.f68230d, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawOval(new RectF(0.0f, 0.0f, getWidth() - this.f68230d, getHeight() - this.f68230d), new Paint(1));
        return bitmapCreateBitmap;
    }

    private Bitmap c() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(this.f68228b);
        canvas.drawOval(new RectF(0.0f, 0.0f, getWidth(), getHeight()), paint);
        return bitmapCreateBitmap;
    }

    private Bitmap d(Drawable drawable) {
        if (drawable instanceof StateListDrawable) {
            drawable = ((StateListDrawable) drawable).getCurrent();
        }
        return Bitmap.createScaledBitmap(((BitmapDrawable) drawable).getBitmap(), getWidth() - this.f68230d, getHeight() - this.f68230d, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i11, Bitmap bitmap) {
        if (bitmap != null) {
            setStrokeWidth(this.f68231e);
            setImageBitmap(bitmap);
            bitmap.isRecycled();
        } else if (i11 == -1) {
            setStrokeWidth(0.0f);
        } else {
            setStrokeWidth(this.f68231e);
            setImageResource(i11);
        }
    }

    private void f(b bVar, final int i11) {
        if (i11 != -1) {
            setImageResource(i11);
        }
        e eVar = this.f68232f;
        if (eVar != null) {
            eVar.a();
            this.f68232f = null;
        }
        e eVar2 = new e(getContext(), bVar, new d(new a() { // from class: com.tplink.libtpcontrols.y
            @Override // com.tplink.libtpcontrols.TPCircleMaskView.a
            public final void a(Bitmap bitmap) {
                this.f69556a.e(i11, bitmap);
            }
        }));
        this.f68232f = eVar2;
        f68226k.execute(eVar2);
    }

    private void setImage(b bVar) {
        f(bVar, -1);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f68227a == null) {
            this.f68227a = new Paint();
        }
        if (getDrawable() == null) {
            return;
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        Bitmap bitmapD = d(getDrawable());
        float f11 = this.f68229c;
        canvas.drawBitmap(bitmapD, f11, f11, this.f68227a);
        if (bitmapD != null) {
            bitmapD.isRecycled();
        }
        this.f68227a.setXfermode(f68224g);
        Bitmap bitmapB = b();
        float f12 = this.f68229c;
        canvas.drawBitmap(bitmapB, f12, f12, this.f68227a);
        if (bitmapB != null) {
            bitmapB.isRecycled();
        }
        if (this.f68229c != 0.0f) {
            this.f68227a.setXfermode(f68225i);
            Bitmap bitmapC = c();
            canvas.drawBitmap(bitmapC, 0.0f, 0.0f, this.f68227a);
            if (bitmapC != null) {
                bitmapC.isRecycled();
            }
        }
        this.f68227a.setXfermode(null);
        canvas.restore();
    }

    public void setImageUrl(String str) {
        setImage(new b(str));
    }

    public void setStrokeColor(int i11) {
        this.f68228b = i11;
        invalidate();
    }

    public void setStrokeWidth(float f11) {
        this.f68229c = f11;
        this.f68230d = (int) (f11 * 2.0f);
        invalidate();
    }

    public void setImageUrl(String str, int i11) {
        f(new b(str), i11);
    }

    public TPCircleMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPCircleMaskView(Context context) {
        super(context);
        this.f68227a = null;
        this.f68228b = -1;
        this.f68229c = 0.0f;
        this.f68230d = 0;
    }
}
