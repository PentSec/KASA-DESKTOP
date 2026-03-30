package re0;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: PlanarYUVLuminanceSource.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f88052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f88054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f88055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f88056g;

    public g(byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16) {
        super(i15, i16);
        if (i15 + i13 > i11 || i16 + i14 > i12) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f88052c = bArr;
        this.f88053d = i11;
        this.f88054e = i12;
        this.f88055f = i13;
        this.f88056g = i14;
    }

    @Override // re0.f
    public byte[] b(int i11, byte[] bArr) {
        if (i11 < 0 || i11 >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i11);
        }
        int iC = c();
        if (bArr == null || bArr.length < iC) {
            bArr = new byte[iC];
        }
        System.arraycopy(this.f88052c, ((i11 + this.f88056g) * this.f88053d) + this.f88055f, bArr, 0, iC);
        return bArr;
    }

    public Bitmap d() {
        int iC = c();
        int iA = a();
        int[] iArr = new int[iC * iA];
        byte[] bArr = this.f88052c;
        int i11 = (this.f88056g * this.f88053d) + this.f88055f;
        for (int i12 = 0; i12 < iA; i12++) {
            int i13 = i12 * iC;
            for (int i14 = 0; i14 < iC; i14++) {
                iArr[i13 + i14] = ((bArr[i11 + i14] & 255) * 65793) | ViewCompat.MEASURED_STATE_MASK;
            }
            i11 += this.f88053d;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iC, iA, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iC, 0, 0, iC, iA);
        return bitmapCreateBitmap;
    }
}
