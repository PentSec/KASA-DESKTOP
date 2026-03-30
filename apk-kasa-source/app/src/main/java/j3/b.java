package j3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import h3.a;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: DvbParser.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f79736h = {0, 7, 8, BinaryMemcacheOpcodes.PREPEND};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f79737i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f79738j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f79739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f79740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Canvas f79741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0553b f79742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f79743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f79744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f79745g;

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f79747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f79748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f79749d;

        public a(int id2, int[] clutEntries2Bit, int[] clutEntries4Bit, int[] clutEntries8bit) {
            this.f79746a = id2;
            this.f79747b = clutEntries2Bit;
            this.f79748c = clutEntries4Bit;
            this.f79749d = clutEntries8bit;
        }
    }

    /* JADX INFO: renamed from: j3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DvbParser.java */
    private static final class C0553b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f79751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f79752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f79753d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f79754e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f79755f;

        public C0553b(int width, int height, int horizontalPositionMinimum, int horizontalPositionMaximum, int verticalPositionMinimum, int verticalPositionMaximum) {
            this.f79750a = width;
            this.f79751b = height;
            this.f79752c = horizontalPositionMinimum;
            this.f79753d = horizontalPositionMaximum;
            this.f79754e = verticalPositionMinimum;
            this.f79755f = verticalPositionMaximum;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f79757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f79758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f79759d;

        public c(int id2, boolean nonModifyingColorFlag, byte[] topFieldData, byte[] bottomFieldData) {
            this.f79756a = id2;
            this.f79757b = nonModifyingColorFlag;
            this.f79758c = topFieldData;
            this.f79759d = bottomFieldData;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f79761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f79762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<e> f79763d;

        public d(int timeoutSecs, int version, int state, SparseArray<e> regions) {
            this.f79760a = timeoutSecs;
            this.f79761b = version;
            this.f79762c = state;
            this.f79763d = regions;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f79765b;

        public e(int horizontalAddress, int verticalAddress) {
            this.f79764a = horizontalAddress;
            this.f79765b = verticalAddress;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f79767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f79768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f79769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f79770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f79771f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f79772g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f79773h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f79774i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f79775j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<g> f79776k;

        public f(int id2, boolean fillFlag, int width, int height, int levelOfCompatibility, int depth, int clutId, int pixelCode8Bit, int pixelCode4Bit, int pixelCode2Bit, SparseArray<g> regionObjects) {
            this.f79766a = id2;
            this.f79767b = fillFlag;
            this.f79768c = width;
            this.f79769d = height;
            this.f79770e = levelOfCompatibility;
            this.f79771f = depth;
            this.f79772g = clutId;
            this.f79773h = pixelCode8Bit;
            this.f79774i = pixelCode4Bit;
            this.f79775j = pixelCode2Bit;
            this.f79776k = regionObjects;
        }

        public void a(f otherRegionComposition) {
            SparseArray<g> sparseArray = otherRegionComposition.f79776k;
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                this.f79776k.put(sparseArray.keyAt(i11), sparseArray.valueAt(i11));
            }
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f79778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f79779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f79780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f79781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f79782f;

        public g(int type, int provider, int horizontalPosition, int verticalPosition, int foregroundPixelCode, int backgroundPixelCode) {
            this.f79777a = type;
            this.f79778b = provider;
            this.f79779c = horizontalPosition;
            this.f79780d = verticalPosition;
            this.f79781e = foregroundPixelCode;
            this.f79782f = backgroundPixelCode;
        }
    }

    /* JADX INFO: compiled from: DvbParser.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f79783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f79784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f79785c = new SparseArray<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<a> f79786d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f79787e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<a> f79788f = new SparseArray<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f79789g = new SparseArray<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public C0553b f79790h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public d f79791i;

        public h(int subtitlePageId, int ancillaryPageId) {
            this.f79783a = subtitlePageId;
            this.f79784b = ancillaryPageId;
        }

        public void a() {
            this.f79785c.clear();
            this.f79786d.clear();
            this.f79787e.clear();
            this.f79788f.clear();
            this.f79789g.clear();
            this.f79790h = null;
            this.f79791i = null;
        }
    }

    public b(int subtitlePageId, int ancillaryPageId) {
        Paint paint = new Paint();
        this.f79739a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f79740b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f79741c = new Canvas();
        this.f79742d = new C0553b(719, 575, 0, 719, 0, 575);
        this.f79743e = new a(0, c(), d(), e());
        this.f79744f = new h(subtitlePageId, ancillaryPageId);
    }

    private static byte[] a(int length, int bitsPerEntry, c0 data) {
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = (byte) data.h(bitsPerEntry);
        }
        return bArr;
    }

    private static int[] c() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] d() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i11 = 1; i11 < 16; i11++) {
            if (i11 < 8) {
                iArr[i11] = f(255, (i11 & 1) != 0 ? 255 : 0, (i11 & 2) != 0 ? 255 : 0, (i11 & 4) != 0 ? 255 : 0);
            } else {
                int i12 = i11 & 1;
                int i13 = BR.liveTagVisible;
                int i14 = i12 != 0 ? 127 : 0;
                int i15 = (i11 & 2) != 0 ? 127 : 0;
                if ((i11 & 4) == 0) {
                    i13 = 0;
                }
                iArr[i11] = f(255, i14, i15, i13);
            }
        }
        return iArr;
    }

    private static int[] e() {
        int i11;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i12 = 0; i12 < 256; i12++) {
            if (i12 < 8) {
                iArr[i12] = f(63, (i12 & 1) != 0 ? 255 : 0, (i12 & 2) != 0 ? 255 : 0, (i12 & 4) == 0 ? 0 : 255);
            } else {
                int i13 = i12 & BR.mapNameVisible;
                int i14 = BR.recordDuration;
                if (i13 == 0) {
                    int i15 = ((i12 & 1) != 0 ? 85 : 0) + ((i12 & 16) != 0 ? 170 : 0);
                    int i16 = ((i12 & 2) != 0 ? 85 : 0) + ((i12 & 32) != 0 ? 170 : 0);
                    i11 = (i12 & 4) == 0 ? 0 : 85;
                    if ((i12 & 64) == 0) {
                        i14 = 0;
                    }
                    iArr[i12] = f(255, i15, i16, i11 + i14);
                } else if (i13 == 8) {
                    int i17 = ((i12 & 1) != 0 ? 85 : 0) + ((i12 & 16) != 0 ? 170 : 0);
                    int i18 = ((i12 & 2) != 0 ? 85 : 0) + ((i12 & 32) != 0 ? 170 : 0);
                    i11 = (i12 & 4) == 0 ? 0 : 85;
                    if ((i12 & 64) == 0) {
                        i14 = 0;
                    }
                    iArr[i12] = f(BR.liveTagVisible, i17, i18, i11 + i14);
                } else if (i13 == 128) {
                    iArr[i12] = f(255, ((i12 & 1) != 0 ? 43 : 0) + BR.liveTagVisible + ((i12 & 16) != 0 ? 85 : 0), ((i12 & 2) != 0 ? 43 : 0) + BR.liveTagVisible + ((i12 & 32) != 0 ? 85 : 0), ((i12 & 4) == 0 ? 0 : 43) + BR.liveTagVisible + ((i12 & 64) == 0 ? 0 : 85));
                } else if (i13 == 136) {
                    iArr[i12] = f(255, ((i12 & 1) != 0 ? 43 : 0) + ((i12 & 16) != 0 ? 85 : 0), ((i12 & 2) != 0 ? 43 : 0) + ((i12 & 32) != 0 ? 85 : 0), ((i12 & 4) == 0 ? 0 : 43) + ((i12 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int f(int a11, int r11, int g11, int b11) {
        return (a11 << 24) | (r11 << 16) | (g11 << 8) | b11;
    }

    private static int g(c0 data, int[] clutEntries, @Nullable byte[] clutMapTable, int column, int line, @Nullable Paint paint, Canvas canvas) {
        boolean z11;
        int i11;
        int iH;
        int iH2;
        int i12 = column;
        boolean z12 = false;
        while (true) {
            int iH3 = data.h(2);
            if (iH3 != 0) {
                z11 = z12;
                i11 = 1;
            } else {
                if (data.g()) {
                    iH = data.h(3) + 3;
                    iH2 = data.h(2);
                } else {
                    if (data.g()) {
                        z11 = z12;
                        i11 = 1;
                    } else {
                        int iH4 = data.h(2);
                        if (iH4 == 0) {
                            z11 = true;
                        } else if (iH4 == 1) {
                            z11 = z12;
                            i11 = 2;
                        } else if (iH4 == 2) {
                            iH = data.h(4) + 12;
                            iH2 = data.h(2);
                        } else if (iH4 != 3) {
                            z11 = z12;
                        } else {
                            iH = data.h(8) + 29;
                            iH2 = data.h(2);
                        }
                        iH3 = 0;
                        i11 = 0;
                    }
                    iH3 = 0;
                }
                z11 = z12;
                i11 = iH;
                iH3 = iH2;
            }
            if (i11 != 0 && paint != null) {
                if (clutMapTable != null) {
                    iH3 = clutMapTable[iH3];
                }
                paint.setColor(clutEntries[iH3]);
                canvas.drawRect(i12, line, i12 + i11, line + 1, paint);
            }
            i12 += i11;
            if (z11) {
                return i12;
            }
            z12 = z11;
        }
    }

    private static int h(c0 data, int[] clutEntries, @Nullable byte[] clutMapTable, int column, int line, @Nullable Paint paint, Canvas canvas) {
        boolean z11;
        int i11;
        int iH;
        int iH2;
        int i12 = column;
        boolean z12 = false;
        while (true) {
            int iH3 = data.h(4);
            if (iH3 != 0) {
                z11 = z12;
                i11 = 1;
            } else if (data.g()) {
                if (data.g()) {
                    int iH4 = data.h(2);
                    if (iH4 == 0) {
                        z11 = z12;
                        i11 = 1;
                    } else if (iH4 == 1) {
                        z11 = z12;
                        i11 = 2;
                    } else if (iH4 == 2) {
                        iH = data.h(4) + 9;
                        iH2 = data.h(4);
                    } else if (iH4 != 3) {
                        z11 = z12;
                        iH3 = 0;
                        i11 = 0;
                    } else {
                        iH = data.h(8) + 25;
                        iH2 = data.h(4);
                    }
                    iH3 = 0;
                } else {
                    iH = data.h(2) + 4;
                    iH2 = data.h(4);
                }
                z11 = z12;
                i11 = iH;
                iH3 = iH2;
            } else {
                int iH5 = data.h(3);
                if (iH5 != 0) {
                    z11 = z12;
                    i11 = iH5 + 2;
                    iH3 = 0;
                } else {
                    z11 = true;
                    iH3 = 0;
                    i11 = 0;
                }
            }
            if (i11 != 0 && paint != null) {
                if (clutMapTable != null) {
                    iH3 = clutMapTable[iH3];
                }
                paint.setColor(clutEntries[iH3]);
                canvas.drawRect(i12, line, i12 + i11, line + 1, paint);
            }
            i12 += i11;
            if (z11) {
                return i12;
            }
            z12 = z11;
        }
    }

    private static int i(c0 data, int[] clutEntries, @Nullable byte[] clutMapTable, int column, int line, @Nullable Paint paint, Canvas canvas) {
        boolean z11;
        int iH;
        int i11 = column;
        boolean z12 = false;
        while (true) {
            int iH2 = data.h(8);
            if (iH2 != 0) {
                z11 = z12;
                iH = 1;
            } else if (data.g()) {
                z11 = z12;
                iH = data.h(7);
                iH2 = data.h(8);
            } else {
                int iH3 = data.h(7);
                if (iH3 != 0) {
                    z11 = z12;
                    iH = iH3;
                    iH2 = 0;
                } else {
                    z11 = true;
                    iH2 = 0;
                    iH = 0;
                }
            }
            if (iH != 0 && paint != null) {
                if (clutMapTable != null) {
                    iH2 = clutMapTable[iH2];
                }
                paint.setColor(clutEntries[iH2]);
                canvas.drawRect(i11, line, i11 + iH, line + 1, paint);
            }
            i11 += iH;
            if (z11) {
                return i11;
            }
            z12 = z11;
        }
    }

    private static void j(byte[] pixelData, int[] clutEntries, int regionDepth, int horizontalAddress, int verticalAddress, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr;
        byte[] bArr2;
        c0 c0Var = new c0(pixelData);
        int iG = horizontalAddress;
        int i11 = verticalAddress;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (c0Var.b() != 0) {
            int iH = c0Var.h(8);
            if (iH != 240) {
                switch (iH) {
                    case 16:
                        if (regionDepth == 3) {
                            bArr2 = bArrA == null ? f79737i : bArrA;
                        } else if (regionDepth != 2) {
                            bArr = null;
                            iG = g(c0Var, clutEntries, bArr, iG, i11, paint, canvas);
                            c0Var.c();
                        } else {
                            bArr2 = bArrA3 == null ? f79736h : bArrA3;
                        }
                        bArr = bArr2;
                        iG = g(c0Var, clutEntries, bArr, iG, i11, paint, canvas);
                        c0Var.c();
                        break;
                    case 17:
                        iG = h(c0Var, clutEntries, regionDepth == 3 ? bArrA2 == null ? f79738j : bArrA2 : null, iG, i11, paint, canvas);
                        c0Var.c();
                        break;
                    case 18:
                        iG = i(c0Var, clutEntries, null, iG, i11, paint, canvas);
                        break;
                    default:
                        switch (iH) {
                            case 32:
                                bArrA3 = a(4, 4, c0Var);
                                break;
                            case 33:
                                bArrA = a(4, 8, c0Var);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, c0Var);
                                break;
                        }
                        break;
                }
            } else {
                i11 += 2;
                iG = horizontalAddress;
            }
        }
    }

    private static void k(c objectData, a clutDefinition, int regionDepth, int horizontalAddress, int verticalAddress, @Nullable Paint paint, Canvas canvas) {
        int[] iArr = regionDepth == 3 ? clutDefinition.f79749d : regionDepth == 2 ? clutDefinition.f79748c : clutDefinition.f79747b;
        j(objectData.f79758c, iArr, regionDepth, horizontalAddress, verticalAddress, paint, canvas);
        j(objectData.f79759d, iArr, regionDepth, horizontalAddress, verticalAddress + 1, paint, canvas);
    }

    private static a l(c0 data, int length) {
        int iH;
        int i11;
        int iH2;
        int iH3;
        int iH4;
        int i12 = 8;
        int iH5 = data.h(8);
        data.r(8);
        int i13 = 2;
        int i14 = length - 2;
        int[] iArrC = c();
        int[] iArrD = d();
        int[] iArrE = e();
        while (i14 > 0) {
            int iH6 = data.h(i12);
            int iH7 = data.h(i12);
            int i15 = i14 - 2;
            int[] iArr = (iH7 & 128) != 0 ? iArrC : (iH7 & 64) != 0 ? iArrD : iArrE;
            if ((iH7 & 1) != 0) {
                iH3 = data.h(i12);
                iH4 = data.h(i12);
                iH = data.h(i12);
                iH2 = data.h(i12);
                i11 = i15 - 4;
            } else {
                int iH8 = data.h(6) << i13;
                int iH9 = data.h(4) << 4;
                iH = data.h(4) << 4;
                i11 = i15 - 2;
                iH2 = data.h(i13) << 6;
                iH3 = iH8;
                iH4 = iH9;
            }
            if (iH3 == 0) {
                iH2 = 255;
                iH4 = 0;
                iH = 0;
            }
            double d11 = iH3;
            double d12 = iH4 - 128;
            double d13 = iH - 128;
            iArr[iH6] = f((byte) (255 - (iH2 & 255)), s0.q((int) (d11 + (1.402d * d12)), 0, 255), s0.q((int) ((d11 - (0.34414d * d13)) - (d12 * 0.71414d)), 0, 255), s0.q((int) (d11 + (d13 * 1.772d)), 0, 255));
            i14 = i11;
            iH5 = iH5;
            i12 = 8;
            i13 = 2;
        }
        return new a(iH5, iArrC, iArrD, iArrE);
    }

    private static C0553b m(c0 data) {
        int i11;
        int i12;
        int i13;
        int iH;
        data.r(4);
        boolean zG = data.g();
        data.r(3);
        int iH2 = data.h(16);
        int iH3 = data.h(16);
        if (zG) {
            int iH4 = data.h(16);
            int iH5 = data.h(16);
            int iH6 = data.h(16);
            iH = data.h(16);
            i13 = iH5;
            i12 = iH6;
            i11 = iH4;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = iH2;
            iH = iH3;
        }
        return new C0553b(iH2, iH3, i11, i13, i12, iH);
    }

    private static c n(c0 data) {
        byte[] bArr;
        int iH = data.h(16);
        data.r(4);
        int iH2 = data.h(2);
        boolean zG = data.g();
        data.r(1);
        byte[] bArr2 = s0.f6674f;
        if (iH2 != 1) {
            if (iH2 == 0) {
                int iH3 = data.h(16);
                int iH4 = data.h(16);
                if (iH3 > 0) {
                    bArr2 = new byte[iH3];
                    data.k(bArr2, 0, iH3);
                }
                if (iH4 > 0) {
                    bArr = new byte[iH4];
                    data.k(bArr, 0, iH4);
                }
            }
            return new c(iH, zG, bArr2, bArr);
        }
        data.r(data.h(8) * 16);
        bArr = bArr2;
        return new c(iH, zG, bArr2, bArr);
    }

    private static d o(c0 data, int length) {
        int iH = data.h(8);
        int iH2 = data.h(4);
        int iH3 = data.h(2);
        data.r(2);
        int i11 = length - 2;
        SparseArray sparseArray = new SparseArray();
        while (i11 > 0) {
            int iH4 = data.h(8);
            data.r(8);
            i11 -= 6;
            sparseArray.put(iH4, new e(data.h(16), data.h(16)));
        }
        return new d(iH, iH2, iH3, sparseArray);
    }

    private static f p(c0 data, int length) {
        int iH;
        int iH2;
        int iH3 = data.h(8);
        data.r(4);
        boolean zG = data.g();
        data.r(3);
        int i11 = 16;
        int iH4 = data.h(16);
        int iH5 = data.h(16);
        int iH6 = data.h(3);
        int iH7 = data.h(3);
        int i12 = 2;
        data.r(2);
        int iH8 = data.h(8);
        int iH9 = data.h(8);
        int iH10 = data.h(4);
        int iH11 = data.h(2);
        data.r(2);
        int i13 = length - 10;
        SparseArray sparseArray = new SparseArray();
        while (i13 > 0) {
            int iH12 = data.h(i11);
            int iH13 = data.h(i12);
            int iH14 = data.h(i12);
            int iH15 = data.h(12);
            int i14 = iH11;
            data.r(4);
            int iH16 = data.h(12);
            i13 -= 6;
            if (iH13 == 1 || iH13 == 2) {
                i13 -= 2;
                iH = data.h(8);
                iH2 = data.h(8);
            } else {
                iH = 0;
                iH2 = 0;
            }
            sparseArray.put(iH12, new g(iH13, iH14, iH15, iH16, iH, iH2));
            iH11 = i14;
            i12 = 2;
            i11 = 16;
        }
        return new f(iH3, zG, iH4, iH5, iH6, iH7, iH8, iH9, iH10, iH11, sparseArray);
    }

    private static void q(c0 data, h service) {
        f fVar;
        int iH = data.h(8);
        int iH2 = data.h(16);
        int iH3 = data.h(16);
        int iD = data.d() + iH3;
        if (iH3 * 8 > data.b()) {
            s.h("DvbParser", "Data field length exceeds limit");
            data.r(data.b());
            return;
        }
        switch (iH) {
            case 16:
                if (iH2 == service.f79783a) {
                    d dVar = service.f79791i;
                    d dVarO = o(data, iH3);
                    if (dVarO.f79762c != 0) {
                        service.f79791i = dVarO;
                        service.f79785c.clear();
                        service.f79786d.clear();
                        service.f79787e.clear();
                    } else if (dVar != null && dVar.f79761b != dVarO.f79761b) {
                        service.f79791i = dVarO;
                    }
                }
                break;
            case 17:
                d dVar2 = service.f79791i;
                if (iH2 == service.f79783a && dVar2 != null) {
                    f fVarP = p(data, iH3);
                    if (dVar2.f79762c == 0 && (fVar = service.f79785c.get(fVarP.f79766a)) != null) {
                        fVarP.a(fVar);
                    }
                    service.f79785c.put(fVarP.f79766a, fVarP);
                }
                break;
            case 18:
                if (iH2 == service.f79783a) {
                    a aVarL = l(data, iH3);
                    service.f79786d.put(aVarL.f79746a, aVarL);
                } else if (iH2 == service.f79784b) {
                    a aVarL2 = l(data, iH3);
                    service.f79788f.put(aVarL2.f79746a, aVarL2);
                }
                break;
            case 19:
                if (iH2 == service.f79783a) {
                    c cVarN = n(data);
                    service.f79787e.put(cVarN.f79756a, cVarN);
                } else if (iH2 == service.f79784b) {
                    c cVarN2 = n(data);
                    service.f79789g.put(cVarN2.f79756a, cVarN2);
                }
                break;
            case 20:
                if (iH2 == service.f79783a) {
                    service.f79790h = m(data);
                }
                break;
        }
        data.s(iD - data.d());
    }

    public List<h3.a> b(byte[] data, int limit) {
        int i11;
        SparseArray<g> sparseArray;
        c0 c0Var = new c0(data, limit);
        while (c0Var.b() >= 48 && c0Var.h(8) == 15) {
            q(c0Var, this.f79744f);
        }
        h hVar = this.f79744f;
        d dVar = hVar.f79791i;
        if (dVar == null) {
            return Collections.emptyList();
        }
        C0553b c0553b = hVar.f79790h;
        if (c0553b == null) {
            c0553b = this.f79742d;
        }
        Bitmap bitmap = this.f79745g;
        if (bitmap == null || c0553b.f79750a + 1 != bitmap.getWidth() || c0553b.f79751b + 1 != this.f79745g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c0553b.f79750a + 1, c0553b.f79751b + 1, Bitmap.Config.ARGB_8888);
            this.f79745g = bitmapCreateBitmap;
            this.f79741c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar.f79763d;
        for (int i12 = 0; i12 < sparseArray2.size(); i12++) {
            this.f79741c.save();
            e eVarValueAt = sparseArray2.valueAt(i12);
            f fVar = this.f79744f.f79785c.get(sparseArray2.keyAt(i12));
            int i13 = eVarValueAt.f79764a + c0553b.f79752c;
            int i14 = eVarValueAt.f79765b + c0553b.f79754e;
            this.f79741c.clipRect(i13, i14, Math.min(fVar.f79768c + i13, c0553b.f79753d), Math.min(fVar.f79769d + i14, c0553b.f79755f));
            a aVar = this.f79744f.f79786d.get(fVar.f79772g);
            if (aVar == null && (aVar = this.f79744f.f79788f.get(fVar.f79772g)) == null) {
                aVar = this.f79743e;
            }
            SparseArray<g> sparseArray3 = fVar.f79776k;
            int i15 = 0;
            while (i15 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i15);
                g gVarValueAt = sparseArray3.valueAt(i15);
                c cVar = this.f79744f.f79787e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f79744f.f79789g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    i11 = i15;
                    sparseArray = sparseArray3;
                    k(cVar2, aVar, fVar.f79771f, gVarValueAt.f79779c + i13, i14 + gVarValueAt.f79780d, cVar2.f79757b ? null : this.f79739a, this.f79741c);
                } else {
                    i11 = i15;
                    sparseArray = sparseArray3;
                }
                i15 = i11 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.f79767b) {
                int i16 = fVar.f79771f;
                this.f79740b.setColor(i16 == 3 ? aVar.f79749d[fVar.f79773h] : i16 == 2 ? aVar.f79748c[fVar.f79774i] : aVar.f79747b[fVar.f79775j]);
                this.f79741c.drawRect(i13, i14, fVar.f79768c + i13, fVar.f79769d + i14, this.f79740b);
            }
            arrayList.add(new a.b().f(Bitmap.createBitmap(this.f79745g, i13, i14, fVar.f79768c, fVar.f79769d)).k(i13 / c0553b.f79750a).l(0).h(i14 / c0553b.f79751b, 0).i(0).n(fVar.f79768c / c0553b.f79750a).g(fVar.f79769d / c0553b.f79751b).a());
            this.f79741c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f79741c.restore();
        }
        return Collections.unmodifiableList(arrayList);
    }

    public void r() {
        this.f79744f.a();
    }
}
