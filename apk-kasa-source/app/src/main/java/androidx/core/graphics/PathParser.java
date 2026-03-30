package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PathParser {
    private static final String LOGTAG = "PathParser";

    private static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c11, float[] fArr) {
        arrayList.add(new PathDataNode(c11, fArr));
    }

    public static boolean canMorph(@Nullable PathDataNode[] pathDataNodeArr, @Nullable PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
            PathDataNode pathDataNode = pathDataNodeArr[i11];
            char c11 = pathDataNode.mType;
            PathDataNode pathDataNode2 = pathDataNodeArr2[i11];
            if (c11 != pathDataNode2.mType || pathDataNode.mParams.length != pathDataNode2.mParams.length) {
                return false;
            }
        }
        return true;
    }

    static float[] copyOfRange(float[] fArr, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i11 < 0 || i11 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i13 = i12 - i11;
        int iMin = Math.min(i13, length - i11);
        float[] fArr2 = new float[i13];
        System.arraycopy(fArr, i11, fArr2, 0, iMin);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 0;
        while (i11 < str.length()) {
            int iNextStart = nextStart(str, i11);
            String strTrim = str.substring(i12, iNextStart).trim();
            if (strTrim.length() > 0) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i12 = iNextStart;
            i11 = iNextStart + 1;
        }
        if (i11 - i12 == 1 && i12 < str.length()) {
            addNode(arrayList, str.charAt(i12), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[arrayList.size()]);
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        PathDataNode[] pathDataNodeArrCreateNodesFromPathData = createNodesFromPathData(str);
        if (pathDataNodeArrCreateNodesFromPathData == null) {
            return null;
        }
        try {
            PathDataNode.nodesToPath(pathDataNodeArrCreateNodesFromPathData, path);
            return path;
        } catch (RuntimeException e11) {
            throw new RuntimeException("Error in parsing " + str, e11);
        }
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
            pathDataNodeArr2[i11] = new PathDataNode(pathDataNodeArr[i11]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a A[LOOP:0: B:3:0x0007->B:24:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void extract(java.lang.String r8, int r9, androidx.core.graphics.PathParser.ExtractFloatResult r10) {
        /*
            r0 = 0
            r10.mEndWithNegOrDot = r0
            r1 = r9
            r2 = r0
            r3 = r2
            r4 = r3
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3d
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L35
            r6 = 69
            if (r5 == r6) goto L33
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L33
            switch(r5) {
                case 44: goto L35;
                case 45: goto L2a;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L31
        L22:
            if (r3 != 0) goto L27
            r2 = r0
            r3 = r7
            goto L37
        L27:
            r10.mEndWithNegOrDot = r7
            goto L35
        L2a:
            if (r1 == r9) goto L31
            if (r2 != 0) goto L31
            r10.mEndWithNegOrDot = r7
            goto L35
        L31:
            r2 = r0
            goto L37
        L33:
            r2 = r7
            goto L37
        L35:
            r2 = r0
            r4 = r7
        L37:
            if (r4 == 0) goto L3a
            goto L3d
        L3a:
            int r1 = r1 + 1
            goto L7
        L3d:
            r10.mEndPosition = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathParser.extract(java.lang.String, int, androidx.core.graphics.PathParser$ExtractFloatResult):void");
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i11 = 1;
            int i12 = 0;
            while (i11 < length) {
                extract(str, i11, extractFloatResult);
                int i13 = extractFloatResult.mEndPosition;
                if (i11 < i13) {
                    fArr[i12] = Float.parseFloat(str.substring(i11, i13));
                    i12++;
                }
                i11 = extractFloatResult.mEndWithNegOrDot ? i13 : i13 + 1;
            }
            return copyOfRange(fArr, 0, i12);
        } catch (NumberFormatException e11) {
            throw new RuntimeException("error in parsing \"" + str + SSLClient.DOUBLE_QUOTATION, e11);
        }
    }

    public static boolean interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3, float f11) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr3 == null) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes cannot be null");
        }
        if (pathDataNodeArr.length != pathDataNodeArr2.length || pathDataNodeArr2.length != pathDataNodeArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
            return false;
        }
        for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
            pathDataNodeArr[i11].interpolatePathDataNode(pathDataNodeArr2[i11], pathDataNodeArr3[i11], f11);
        }
        return true;
    }

    private static int nextStart(String str, int i11) {
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i11;
            }
            i11++;
        }
        return i11;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i11 = 0; i11 < pathDataNodeArr2.length; i11++) {
            pathDataNodeArr[i11].mType = pathDataNodeArr2[i11].mType;
            int i12 = 0;
            while (true) {
                float[] fArr = pathDataNodeArr2[i11].mParams;
                if (i12 < fArr.length) {
                    pathDataNodeArr[i11].mParams[i12] = fArr[i12];
                    i12++;
                }
            }
        }
    }

    public static class PathDataNode {
        public float[] mParams;
        public char mType;

        PathDataNode(char c11, float[] fArr) {
            this.mType = c11;
            this.mParams = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void addCommand(Path path, float[] fArr, char c11, char c12, float[] fArr2) {
            int i11;
            int i12;
            int i13;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            char c13 = c12;
            boolean z11 = false;
            float f19 = fArr[0];
            float f21 = fArr[1];
            float f22 = fArr[2];
            float f23 = fArr[3];
            float f24 = fArr[4];
            float f25 = fArr[5];
            switch (c13) {
                case 'A':
                case 'a':
                    i11 = 7;
                    i12 = i11;
                    break;
                case 'C':
                case 'c':
                    i11 = 6;
                    i12 = i11;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i12 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i12 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i12 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f24, f25);
                    f19 = f24;
                    f22 = f19;
                    f21 = f25;
                    f23 = f21;
                    i12 = 2;
                    break;
            }
            float f26 = f19;
            float f27 = f21;
            float f28 = f24;
            float f29 = f25;
            int i14 = 0;
            char c14 = c11;
            while (i14 < fArr2.length) {
                if (c13 != 'A') {
                    if (c13 == 'C') {
                        i13 = i14;
                        int i15 = i13 + 2;
                        int i16 = i13 + 3;
                        int i17 = i13 + 4;
                        int i18 = i13 + 5;
                        path.cubicTo(fArr2[i13 + 0], fArr2[i13 + 1], fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                        f26 = fArr2[i17];
                        float f31 = fArr2[i18];
                        float f32 = fArr2[i15];
                        float f33 = fArr2[i16];
                        f27 = f31;
                        f23 = f33;
                        f22 = f32;
                    } else if (c13 == 'H') {
                        i13 = i14;
                        int i19 = i13 + 0;
                        path.lineTo(fArr2[i19], f27);
                        f26 = fArr2[i19];
                    } else if (c13 == 'Q') {
                        i13 = i14;
                        int i21 = i13 + 0;
                        int i22 = i13 + 1;
                        int i23 = i13 + 2;
                        int i24 = i13 + 3;
                        path.quadTo(fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                        float f34 = fArr2[i21];
                        float f35 = fArr2[i22];
                        f26 = fArr2[i23];
                        f27 = fArr2[i24];
                        f22 = f34;
                        f23 = f35;
                    } else if (c13 == 'V') {
                        i13 = i14;
                        int i25 = i13 + 0;
                        path.lineTo(f26, fArr2[i25]);
                        f27 = fArr2[i25];
                    } else if (c13 != 'a') {
                        if (c13 != 'c') {
                            if (c13 == 'h') {
                                int i26 = i14 + 0;
                                path.rLineTo(fArr2[i26], 0.0f);
                                f26 += fArr2[i26];
                            } else if (c13 != 'q') {
                                if (c13 == 'v') {
                                    int i27 = i14 + 0;
                                    path.rLineTo(0.0f, fArr2[i27]);
                                    f14 = fArr2[i27];
                                } else if (c13 == 'L') {
                                    int i28 = i14 + 0;
                                    int i29 = i14 + 1;
                                    path.lineTo(fArr2[i28], fArr2[i29]);
                                    f26 = fArr2[i28];
                                    f27 = fArr2[i29];
                                } else if (c13 == 'M') {
                                    f26 = fArr2[i14 + 0];
                                    f27 = fArr2[i14 + 1];
                                    if (i14 > 0) {
                                        path.lineTo(f26, f27);
                                    } else {
                                        path.moveTo(f26, f27);
                                        i13 = i14;
                                        f29 = f27;
                                        f28 = f26;
                                    }
                                } else if (c13 == 'S') {
                                    if (c14 == 'c' || c14 == 's' || c14 == 'C' || c14 == 'S') {
                                        f26 = (f26 * 2.0f) - f22;
                                        f27 = (f27 * 2.0f) - f23;
                                    }
                                    float f36 = f27;
                                    int i31 = i14 + 0;
                                    int i32 = i14 + 1;
                                    int i33 = i14 + 2;
                                    int i34 = i14 + 3;
                                    path.cubicTo(f26, f36, fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f11 = fArr2[i31];
                                    f12 = fArr2[i32];
                                    f26 = fArr2[i33];
                                    f27 = fArr2[i34];
                                    f22 = f11;
                                    f23 = f12;
                                } else if (c13 == 'T') {
                                    if (c14 == 'q' || c14 == 't' || c14 == 'Q' || c14 == 'T') {
                                        f26 = (f26 * 2.0f) - f22;
                                        f27 = (f27 * 2.0f) - f23;
                                    }
                                    int i35 = i14 + 0;
                                    int i36 = i14 + 1;
                                    path.quadTo(f26, f27, fArr2[i35], fArr2[i36]);
                                    float f37 = fArr2[i35];
                                    float f38 = fArr2[i36];
                                    i13 = i14;
                                    f23 = f27;
                                    f22 = f26;
                                    f26 = f37;
                                    f27 = f38;
                                } else if (c13 == 'l') {
                                    int i37 = i14 + 0;
                                    int i38 = i14 + 1;
                                    path.rLineTo(fArr2[i37], fArr2[i38]);
                                    f26 += fArr2[i37];
                                    f14 = fArr2[i38];
                                } else if (c13 == 'm') {
                                    float f39 = fArr2[i14 + 0];
                                    f26 += f39;
                                    float f41 = fArr2[i14 + 1];
                                    f27 += f41;
                                    if (i14 > 0) {
                                        path.rLineTo(f39, f41);
                                    } else {
                                        path.rMoveTo(f39, f41);
                                        i13 = i14;
                                        f29 = f27;
                                        f28 = f26;
                                    }
                                } else if (c13 == 's') {
                                    if (c14 == 'c' || c14 == 's' || c14 == 'C' || c14 == 'S') {
                                        float f42 = f26 - f22;
                                        f15 = f27 - f23;
                                        f16 = f42;
                                    } else {
                                        f16 = 0.0f;
                                        f15 = 0.0f;
                                    }
                                    int i39 = i14 + 0;
                                    int i41 = i14 + 1;
                                    int i42 = i14 + 2;
                                    int i43 = i14 + 3;
                                    path.rCubicTo(f16, f15, fArr2[i39], fArr2[i41], fArr2[i42], fArr2[i43]);
                                    f11 = fArr2[i39] + f26;
                                    f12 = fArr2[i41] + f27;
                                    f26 += fArr2[i42];
                                    f13 = fArr2[i43];
                                } else if (c13 == 't') {
                                    if (c14 == 'q' || c14 == 't' || c14 == 'Q' || c14 == 'T') {
                                        f17 = f26 - f22;
                                        f18 = f27 - f23;
                                    } else {
                                        f18 = 0.0f;
                                        f17 = 0.0f;
                                    }
                                    int i44 = i14 + 0;
                                    int i45 = i14 + 1;
                                    path.rQuadTo(f17, f18, fArr2[i44], fArr2[i45]);
                                    float f43 = f17 + f26;
                                    float f44 = f18 + f27;
                                    f26 += fArr2[i44];
                                    f27 += fArr2[i45];
                                    f23 = f44;
                                    f22 = f43;
                                }
                                f27 += f14;
                            } else {
                                int i46 = i14 + 0;
                                int i47 = i14 + 1;
                                int i48 = i14 + 2;
                                int i49 = i14 + 3;
                                path.rQuadTo(fArr2[i46], fArr2[i47], fArr2[i48], fArr2[i49]);
                                f11 = fArr2[i46] + f26;
                                f12 = fArr2[i47] + f27;
                                f26 += fArr2[i48];
                                f13 = fArr2[i49];
                            }
                            i13 = i14;
                        } else {
                            int i51 = i14 + 2;
                            int i52 = i14 + 3;
                            int i53 = i14 + 4;
                            int i54 = i14 + 5;
                            path.rCubicTo(fArr2[i14 + 0], fArr2[i14 + 1], fArr2[i51], fArr2[i52], fArr2[i53], fArr2[i54]);
                            f11 = fArr2[i51] + f26;
                            f12 = fArr2[i52] + f27;
                            f26 += fArr2[i53];
                            f13 = fArr2[i54];
                        }
                        f27 += f13;
                        f22 = f11;
                        f23 = f12;
                        i13 = i14;
                    } else {
                        int i55 = i14 + 5;
                        int i56 = i14 + 6;
                        i13 = i14;
                        drawArc(path, f26, f27, fArr2[i55] + f26, fArr2[i56] + f27, fArr2[i14 + 0], fArr2[i14 + 1], fArr2[i14 + 2], fArr2[i14 + 3] != 0.0f, fArr2[i14 + 4] != 0.0f);
                        f26 += fArr2[i55];
                        f27 += fArr2[i56];
                    }
                    i14 = i13 + i12;
                    c14 = c12;
                    c13 = c14;
                    z11 = false;
                } else {
                    i13 = i14;
                    int i57 = i13 + 5;
                    int i58 = i13 + 6;
                    drawArc(path, f26, f27, fArr2[i57], fArr2[i58], fArr2[i13 + 0], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
                    f26 = fArr2[i57];
                    f27 = fArr2[i58];
                }
                f23 = f27;
                f22 = f26;
                i14 = i13 + i12;
                c14 = c12;
                c13 = c14;
                z11 = false;
            }
            fArr[z11 ? 1 : 0] = f26;
            fArr[1] = f27;
            fArr[2] = f22;
            fArr[3] = f23;
            fArr[4] = f28;
            fArr[5] = f29;
        }

        private static void arcToBezier(Path path, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
            double d21 = d13;
            int iCeil = (int) Math.ceil(Math.abs((d19 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d17);
            double dSin = Math.sin(d17);
            double dCos2 = Math.cos(d18);
            double dSin2 = Math.sin(d18);
            double d22 = -d21;
            double d23 = d22 * dCos;
            double d24 = d14 * dSin;
            double d25 = (d23 * dSin2) - (d24 * dCos2);
            double d26 = d22 * dSin;
            double d27 = d14 * dCos;
            double d28 = (dSin2 * d26) + (dCos2 * d27);
            double d29 = d19 / ((double) iCeil);
            double d31 = d28;
            double d32 = d25;
            int i11 = 0;
            double d33 = d15;
            double d34 = d16;
            double d35 = d18;
            while (i11 < iCeil) {
                double d36 = d35 + d29;
                double dSin3 = Math.sin(d36);
                double dCos3 = Math.cos(d36);
                double d37 = (d11 + ((d21 * dCos) * dCos3)) - (d24 * dSin3);
                double d38 = d12 + (d21 * dSin * dCos3) + (d27 * dSin3);
                double d39 = (d23 * dSin3) - (d24 * dCos3);
                double d41 = (dSin3 * d26) + (dCos3 * d27);
                double d42 = d36 - d35;
                double dTan = Math.tan(d42 / 2.0d);
                double dSin4 = (Math.sin(d42) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d43 = d33 + (d32 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d43, (float) (d34 + (d31 * dSin4)), (float) (d37 - (dSin4 * d39)), (float) (d38 - (dSin4 * d41)), (float) d37, (float) d38);
                i11++;
                d29 = d29;
                dSin = dSin;
                d33 = d37;
                d26 = d26;
                dCos = dCos;
                d35 = d36;
                d31 = d41;
                d32 = d39;
                iCeil = iCeil;
                d34 = d38;
                d21 = d13;
            }
        }

        private static void drawArc(Path path, float f11, float f12, float f13, float f14, float f15, float f16, float f17, boolean z11, boolean z12) {
            double d11;
            double d12;
            double radians = Math.toRadians(f17);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d13 = f11;
            double d14 = d13 * dCos;
            double d15 = f12;
            double d16 = f15;
            double d17 = (d14 + (d15 * dSin)) / d16;
            double d18 = (((double) (-f11)) * dSin) + (d15 * dCos);
            double d19 = f16;
            double d21 = d18 / d19;
            double d22 = f14;
            double d23 = ((((double) f13) * dCos) + (d22 * dSin)) / d16;
            double d24 = ((((double) (-f13)) * dSin) + (d22 * dCos)) / d19;
            double d25 = d17 - d23;
            double d26 = d21 - d24;
            double d27 = (d17 + d23) / 2.0d;
            double d28 = (d21 + d24) / 2.0d;
            double d29 = (d25 * d25) + (d26 * d26);
            if (d29 == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d31 = (1.0d / d29) - 0.25d;
            if (d31 < 0.0d) {
                Log.w(PathParser.LOGTAG, "Points are too far apart " + d29);
                float fSqrt = (float) (Math.sqrt(d29) / 1.99999d);
                drawArc(path, f11, f12, f13, f14, f15 * fSqrt, f16 * fSqrt, f17, z11, z12);
                return;
            }
            double dSqrt = Math.sqrt(d31);
            double d32 = d25 * dSqrt;
            double d33 = dSqrt * d26;
            if (z11 == z12) {
                d11 = d27 - d33;
                d12 = d28 + d32;
            } else {
                d11 = d27 + d33;
                d12 = d28 - d32;
            }
            double dAtan2 = Math.atan2(d21 - d12, d17 - d11);
            double dAtan22 = Math.atan2(d24 - d12, d23 - d11) - dAtan2;
            if (z12 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d34 = d11 * d16;
            double d35 = d12 * d19;
            arcToBezier(path, (d34 * dCos) - (d35 * dSin), (d34 * dSin) + (d35 * dCos), d16, d19, d13, d15, radians, dAtan2, dAtan22);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c11 = 'm';
            for (int i11 = 0; i11 < pathDataNodeArr.length; i11++) {
                PathDataNode pathDataNode = pathDataNodeArr[i11];
                addCommand(path, fArr, c11, pathDataNode.mType, pathDataNode.mParams);
                c11 = pathDataNodeArr[i11].mType;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f11) {
            this.mType = pathDataNode.mType;
            int i11 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i11 >= fArr.length) {
                    return;
                }
                this.mParams[i11] = (fArr[i11] * (1.0f - f11)) + (pathDataNode2.mParams[i11] * f11);
                i11++;
            }
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }
    }
}
