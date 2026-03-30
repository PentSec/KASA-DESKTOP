package r2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f87563a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int brand, boolean acceptHeic) {
        if ((brand >>> 8) == 3368816) {
            return true;
        }
        if (brand == 1751476579 && acceptHeic) {
            return true;
        }
        for (int i11 : f87563a) {
            if (i11 == brand) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(k2.i input) throws IOException {
        return c(input, true, false);
    }

    private static boolean c(k2.i iVar, boolean z11, boolean z12) throws IOException {
        boolean z13;
        boolean z14;
        boolean z15;
        int i11;
        boolean z16;
        boolean z17;
        long length = iVar.getLength();
        long j11 = -1;
        int i12 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j12 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i12 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j12 = length;
        }
        int i13 = (int) j12;
        d0 d0Var = new d0(64);
        boolean z18 = false;
        int i14 = 0;
        boolean z19 = false;
        while (i14 < i13) {
            d0Var.L(8);
            if (!iVar.h(d0Var.d(), z18 ? 1 : 0, 8, true)) {
                break;
            }
            long jF = d0Var.F();
            int iN = d0Var.n();
            if (jF == 1) {
                iVar.g(d0Var.d(), 8, 8);
                d0Var.O(16);
                i11 = 16;
                jF = d0Var.w();
            } else {
                if (jF == 0) {
                    long length2 = iVar.getLength();
                    if (length2 != j11) {
                        jF = (length2 - iVar.j()) + ((long) 8);
                    }
                }
                i11 = 8;
            }
            long j13 = i11;
            if (jF < j13) {
                return z18;
            }
            i14 += i11;
            if (iN == 1836019574) {
                i13 += (int) jF;
                if (i12 != 0 && i13 > length) {
                    i13 = (int) length;
                }
            } else {
                if (iN == 1836019558 || iN == 1836475768) {
                    z13 = z18 ? 1 : 0;
                    z14 = true;
                    z15 = true;
                    break;
                }
                int i15 = i12;
                if ((((long) i14) + jF) - j13 >= i13) {
                    z13 = false;
                    z14 = true;
                    break;
                }
                int i16 = (int) (jF - j13);
                i14 += i16;
                if (iN != 1718909296) {
                    z16 = false;
                    z19 = z19;
                    if (i16 != 0) {
                        iVar.k(i16);
                        z19 = z19;
                    }
                } else {
                    if (i16 < 8) {
                        return false;
                    }
                    d0Var.L(i16);
                    iVar.g(d0Var.d(), 0, i16);
                    int i17 = i16 / 4;
                    int i18 = 0;
                    while (true) {
                        if (i18 >= i17) {
                            z17 = z19;
                            break;
                        }
                        if (i18 == 1) {
                            d0Var.Q(4);
                        } else if (a(d0Var.n(), z12)) {
                            z17 = true;
                            break;
                        }
                        i18++;
                    }
                    if (!z17) {
                        return false;
                    }
                    z16 = false;
                    z19 = z17;
                }
                z18 = z16;
                i12 = i15;
            }
            j11 = -1;
            z19 = z19;
        }
        z13 = z18 ? 1 : 0;
        z14 = true;
        z15 = z13 ? 1 : 0;
        return (z19 && z11 == z15) ? z14 : z13;
    }

    public static boolean d(k2.i input, boolean acceptHeic) throws IOException {
        return c(input, false, acceptHeic);
    }
}
