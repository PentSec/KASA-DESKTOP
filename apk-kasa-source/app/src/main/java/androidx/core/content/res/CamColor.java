package androidx.core.content.res;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes.dex */
class CamColor {
    private static final float CHROMA_SEARCH_ENDPOINT = 0.4f;
    private static final float DE_MAX = 1.0f;
    private static final float DL_MAX = 0.2f;
    private static final float LIGHTNESS_SEARCH_ENDPOINT = 0.01f;
    private final float mAstar;
    private final float mBstar;
    private final float mChroma;
    private final float mHue;
    private final float mJ;
    private final float mJstar;
    private final float mM;
    private final float mQ;
    private final float mS;

    CamColor(float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.mHue = f11;
        this.mChroma = f12;
        this.mJ = f13;
        this.mQ = f14;
        this.mM = f15;
        this.mS = f16;
        this.mJstar = f17;
        this.mAstar = f18;
        this.mBstar = f19;
    }

    @Nullable
    private static CamColor findCamByJ(@FloatRange(from = 0.0d, to = 360.0d) float f11, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f12, @FloatRange(from = 0.0d, to = 100.0d) float f13) {
        float f14 = 100.0f;
        float f15 = 1000.0f;
        float f16 = 0.0f;
        CamColor camColor = null;
        float f17 = 1000.0f;
        while (Math.abs(f16 - f14) > LIGHTNESS_SEARCH_ENDPOINT) {
            float f18 = ((f14 - f16) / 2.0f) + f16;
            int iViewedInSrgb = fromJch(f18, f12, f11).viewedInSrgb();
            float fLStarFromInt = CamUtils.lStarFromInt(iViewedInSrgb);
            float fAbs = Math.abs(f13 - fLStarFromInt);
            if (fAbs < 0.2f) {
                CamColor camColorFromColor = fromColor(iViewedInSrgb);
                float fDistance = camColorFromColor.distance(fromJch(camColorFromColor.getJ(), camColorFromColor.getChroma(), f11));
                if (fDistance <= 1.0f) {
                    camColor = camColorFromColor;
                    f15 = fAbs;
                    f17 = fDistance;
                }
            }
            if (f15 == 0.0f && f17 == 0.0f) {
                break;
            }
            if (fLStarFromInt < f13) {
                f16 = f18;
            } else {
                f14 = f18;
            }
        }
        return camColor;
    }

    @NonNull
    static CamColor fromColor(@ColorInt int i11) {
        return fromColorInViewingConditions(i11, ViewingConditions.DEFAULT);
    }

    @NonNull
    static CamColor fromColorInViewingConditions(@ColorInt int i11, @NonNull ViewingConditions viewingConditions) {
        float[] fArrXyzFromInt = CamUtils.xyzFromInt(i11);
        float[][] fArr = CamUtils.XYZ_TO_CAM16RGB;
        float f11 = fArrXyzFromInt[0];
        float[] fArr2 = fArr[0];
        float f12 = fArr2[0] * f11;
        float f13 = fArrXyzFromInt[1];
        float f14 = f12 + (fArr2[1] * f13);
        float f15 = fArrXyzFromInt[2];
        float f16 = f14 + (fArr2[2] * f15);
        float[] fArr3 = fArr[1];
        float f17 = (fArr3[0] * f11) + (fArr3[1] * f13) + (fArr3[2] * f15);
        float[] fArr4 = fArr[2];
        float f18 = (f11 * fArr4[0]) + (f13 * fArr4[1]) + (f15 * fArr4[2]);
        float f19 = viewingConditions.getRgbD()[0] * f16;
        float f21 = viewingConditions.getRgbD()[1] * f17;
        float f22 = viewingConditions.getRgbD()[2] * f18;
        float fPow = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f19))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f21))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f22))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f19) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f21) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f22) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d11 = fSignum3;
        float f23 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d11)) / 11.0f;
        float f24 = ((float) (((double) (fSignum + fSignum2)) - (d11 * 2.0d))) / 9.0f;
        float f25 = fSignum2 * 20.0f;
        float f26 = (((fSignum * 20.0f) + f25) + (21.0f * fSignum3)) / 20.0f;
        float f27 = (((fSignum * 40.0f) + f25) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f24, f23)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f28 = fAtan2;
        float f29 = (3.1415927f * f28) / 180.0f;
        float fPow4 = ((float) Math.pow((f27 * viewingConditions.getNbb()) / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ())) * 100.0f;
        float flRoot = viewingConditions.getFlRoot() * (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (viewingConditions.getAw() + 4.0f);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f28) < 20.14d ? 360.0f + f28 : f28)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * viewingConditions.getNc()) * viewingConditions.getNcb()) * ((float) Math.sqrt((f23 * f23) + (f24 * f24)))) / (f26 + 0.305f), 0.9d)) * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float flRoot2 = fPow5 * viewingConditions.getFlRoot();
        float fSqrt = ((float) Math.sqrt((r3 * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f31 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * flRoot2) + 1.0f)) * 43.85965f;
        double d12 = f29;
        return new CamColor(f28, fPow5, fPow4, flRoot, flRoot2, fSqrt, f31, fLog * ((float) Math.cos(d12)), fLog * ((float) Math.sin(d12)));
    }

    @NonNull
    private static CamColor fromJch(@FloatRange(from = 0.0d, to = 100.0d) float f11, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f12, @FloatRange(from = 0.0d, to = 360.0d) float f13) {
        return fromJchInFrame(f11, f12, f13, ViewingConditions.DEFAULT);
    }

    @NonNull
    private static CamColor fromJchInFrame(@FloatRange(from = 0.0d, to = 100.0d) float f11, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f12, @FloatRange(from = 0.0d, to = 360.0d) float f13, ViewingConditions viewingConditions) {
        float c11 = (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(((double) f11) / 100.0d)) * (viewingConditions.getAw() + 4.0f) * viewingConditions.getFlRoot();
        float flRoot = f12 * viewingConditions.getFlRoot();
        float fSqrt = ((float) Math.sqrt(((f12 / ((float) Math.sqrt(r4))) * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f14 = (1.7f * f11) / ((0.007f * f11) + 1.0f);
        float fLog = ((float) Math.log((((double) flRoot) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f13) / 180.0f;
        return new CamColor(f13, f12, f11, c11, flRoot, fSqrt, f14, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    static int toColor(@FloatRange(from = 0.0d, to = 360.0d) float f11, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f12, @FloatRange(from = 0.0d, to = 100.0d) float f13) {
        return toColor(f11, f12, f13, ViewingConditions.DEFAULT);
    }

    float distance(@NonNull CamColor camColor) {
        float jStar = getJStar() - camColor.getJStar();
        float aStar = getAStar() - camColor.getAStar();
        float bStar = getBStar() - camColor.getBStar();
        return (float) (Math.pow(Math.sqrt((jStar * jStar) + (aStar * aStar) + (bStar * bStar)), 0.63d) * 1.41d);
    }

    @FloatRange(from = Double.NEGATIVE_INFINITY, fromInclusive = false, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getAStar() {
        return this.mAstar;
    }

    @FloatRange(from = Double.NEGATIVE_INFINITY, fromInclusive = false, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getBStar() {
        return this.mBstar;
    }

    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getChroma() {
        return this.mChroma;
    }

    @FloatRange(from = 0.0d, to = 360.0d, toInclusive = false)
    float getHue() {
        return this.mHue;
    }

    @FloatRange(from = 0.0d, to = 100.0d)
    float getJ() {
        return this.mJ;
    }

    @FloatRange(from = 0.0d, to = 100.0d)
    float getJStar() {
        return this.mJstar;
    }

    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getM() {
        return this.mM;
    }

    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getQ() {
        return this.mQ;
    }

    @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false)
    float getS() {
        return this.mS;
    }

    @ColorInt
    int viewed(@NonNull ViewingConditions viewingConditions) {
        float fPow = (float) Math.pow(((double) ((((double) getChroma()) == 0.0d || ((double) getJ()) == 0.0d) ? 0.0f : getChroma() / ((float) Math.sqrt(((double) getJ()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d), 1.1111111111111112d);
        double hue = (getHue() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + hue) + 3.8d)) * 0.25f;
        float aw2 = viewingConditions.getAw() * ((float) Math.pow(((double) getJ()) / 100.0d, (1.0d / ((double) viewingConditions.getC())) / ((double) viewingConditions.getZ())));
        float nc2 = fCos * 3846.1538f * viewingConditions.getNc() * viewingConditions.getNcb();
        float nbb = aw2 / viewingConditions.getNbb();
        float fSin = (float) Math.sin(hue);
        float fCos2 = (float) Math.cos(hue);
        float f11 = (((0.305f + nbb) * 23.0f) * fPow) / (((nc2 * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f12 = fCos2 * f11;
        float f13 = f11 * fSin;
        float f14 = nbb * 460.0f;
        float f15 = (((451.0f * f12) + f14) + (288.0f * f13)) / 1403.0f;
        float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
        float fSignum = Math.signum(f15) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f16) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float fSignum3 = Math.signum(((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(r8)) * 27.13d) / (400.0d - ((double) Math.abs(r8)))), 2.380952380952381d));
        float f17 = fSignum / viewingConditions.getRgbD()[0];
        float f18 = fSignum2 / viewingConditions.getRgbD()[1];
        float f19 = fSignum3 / viewingConditions.getRgbD()[2];
        float[][] fArr = CamUtils.CAM16RGB_TO_XYZ;
        float[] fArr2 = fArr[0];
        float f21 = (fArr2[0] * f17) + (fArr2[1] * f18) + (fArr2[2] * f19);
        float[] fArr3 = fArr[1];
        float f22 = (fArr3[0] * f17) + (fArr3[1] * f18) + (fArr3[2] * f19);
        float[] fArr4 = fArr[2];
        return ColorUtils.XYZToColor(f21, f22, (f17 * fArr4[0]) + (f18 * fArr4[1]) + (f19 * fArr4[2]));
    }

    @ColorInt
    int viewedInSrgb() {
        return viewed(ViewingConditions.DEFAULT);
    }

    @ColorInt
    static int toColor(@FloatRange(from = 0.0d, to = 360.0d) float f11, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f12, @FloatRange(from = 0.0d, to = 100.0d) float f13, @NonNull ViewingConditions viewingConditions) {
        if (f12 < 1.0d || Math.round(f13) <= 0.0d || Math.round(f13) >= 100.0d) {
            return CamUtils.intFromLStar(f13);
        }
        float fMin = f11 < 0.0f ? 0.0f : Math.min(360.0f, f11);
        CamColor camColor = null;
        boolean z11 = true;
        float f14 = 0.0f;
        float f15 = f12;
        while (Math.abs(f14 - f12) >= CHROMA_SEARCH_ENDPOINT) {
            CamColor camColorFindCamByJ = findCamByJ(fMin, f15, f13);
            if (!z11) {
                if (camColorFindCamByJ == null) {
                    f12 = f15;
                } else {
                    f14 = f15;
                    camColor = camColorFindCamByJ;
                }
                f15 = ((f12 - f14) / 2.0f) + f14;
            } else {
                if (camColorFindCamByJ != null) {
                    return camColorFindCamByJ.viewed(viewingConditions);
                }
                f15 = ((f12 - f14) / 2.0f) + f14;
                z11 = false;
            }
        }
        return camColor == null ? CamUtils.intFromLStar(f13) : camColor.viewed(viewingConditions);
    }
}
