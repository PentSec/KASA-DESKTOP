package com.google.android.exoplayer2.audio;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: Sonic.java */
/* JADX INFO: loaded from: classes.dex */
final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f4244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f4248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f4249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f4251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f4253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4259t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4260u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4261v;

    public o0(int inputSampleRateHz, int channelCount, float speed, float pitch, int outputSampleRateHz) {
        this.f4240a = inputSampleRateHz;
        this.f4241b = channelCount;
        this.f4242c = speed;
        this.f4243d = pitch;
        this.f4244e = inputSampleRateHz / outputSampleRateHz;
        this.f4245f = inputSampleRateHz / 400;
        int i11 = inputSampleRateHz / 65;
        this.f4246g = i11;
        int i12 = i11 * 2;
        this.f4247h = i12;
        this.f4248i = new short[i12];
        this.f4249j = new short[i12 * channelCount];
        this.f4251l = new short[i12 * channelCount];
        this.f4253n = new short[i12 * channelCount];
    }

    private void a(float rate, int originalOutputFrameCount) {
        int i11;
        int i12;
        if (this.f4252m == originalOutputFrameCount) {
            return;
        }
        int i13 = this.f4240a;
        int i14 = (int) (i13 / rate);
        while (true) {
            if (i14 <= 16384 && i13 <= 16384) {
                break;
            }
            i14 /= 2;
            i13 /= 2;
        }
        o(originalOutputFrameCount);
        int i15 = 0;
        while (true) {
            int i16 = this.f4254o;
            if (i15 >= i16 - 1) {
                u(i16 - 1);
                return;
            }
            while (true) {
                i11 = this.f4255p;
                int i17 = (i11 + 1) * i14;
                i12 = this.f4256q;
                if (i17 <= i12 * i13) {
                    break;
                }
                this.f4251l = f(this.f4251l, this.f4252m, 1);
                int i18 = 0;
                while (true) {
                    int i19 = this.f4241b;
                    if (i18 < i19) {
                        this.f4251l[(this.f4252m * i19) + i18] = n(this.f4253n, (i19 * i15) + i18, i13, i14);
                        i18++;
                    }
                }
                this.f4256q++;
                this.f4252m++;
            }
            int i21 = i11 + 1;
            this.f4255p = i21;
            if (i21 == i13) {
                this.f4255p = 0;
                com.google.android.exoplayer2.util.a.g(i12 == i14);
                this.f4256q = 0;
            }
            i15++;
        }
    }

    private void b(float speed) {
        int iW;
        int i11 = this.f4250k;
        if (i11 < this.f4247h) {
            return;
        }
        int i12 = 0;
        do {
            if (this.f4257r > 0) {
                iW = c(i12);
            } else {
                int iG = g(this.f4249j, i12);
                iW = ((double) speed) > 1.0d ? iG + w(this.f4249j, i12, speed, iG) : m(this.f4249j, i12, speed, iG);
            }
            i12 += iW;
        } while (this.f4247h + i12 <= i11);
        v(i12);
    }

    private int c(int positionFrames) {
        int iMin = Math.min(this.f4247h, this.f4257r);
        d(this.f4249j, positionFrames, iMin);
        this.f4257r -= iMin;
        return iMin;
    }

    private void d(short[] samples, int positionFrames, int frameCount) {
        short[] sArrF = f(this.f4251l, this.f4252m, frameCount);
        this.f4251l = sArrF;
        int i11 = this.f4241b;
        System.arraycopy(samples, positionFrames * i11, sArrF, this.f4252m * i11, i11 * frameCount);
        this.f4252m += frameCount;
    }

    private void e(short[] samples, int position, int skip) {
        int i11 = this.f4247h / skip;
        int i12 = this.f4241b;
        int i13 = skip * i12;
        int i14 = position * i12;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = 0;
            for (int i17 = 0; i17 < i13; i17++) {
                i16 += samples[(i15 * i13) + i14 + i17];
            }
            this.f4248i[i15] = (short) (i16 / i13);
        }
    }

    private short[] f(short[] buffer, int frameCount, int additionalFrameCount) {
        int length = buffer.length;
        int i11 = this.f4241b;
        int i12 = length / i11;
        return frameCount + additionalFrameCount <= i12 ? buffer : Arrays.copyOf(buffer, (((i12 * 3) / 2) + additionalFrameCount) * i11);
    }

    private int g(short[] samples, int position) {
        int iH;
        int i11 = this.f4240a;
        int i12 = i11 > 4000 ? i11 / 4000 : 1;
        if (this.f4241b == 1 && i12 == 1) {
            iH = h(samples, position, this.f4245f, this.f4246g);
        } else {
            e(samples, position, i12);
            int iH2 = h(this.f4248i, 0, this.f4245f / i12, this.f4246g / i12);
            if (i12 != 1) {
                int i13 = iH2 * i12;
                int i14 = i12 * 4;
                int i15 = i13 - i14;
                int i16 = i13 + i14;
                int i17 = this.f4245f;
                if (i15 < i17) {
                    i15 = i17;
                }
                int i18 = this.f4246g;
                if (i16 > i18) {
                    i16 = i18;
                }
                if (this.f4241b == 1) {
                    iH = h(samples, position, i15, i16);
                } else {
                    e(samples, position, 1);
                    iH = h(this.f4248i, 0, i15, i16);
                }
            } else {
                iH = iH2;
            }
        }
        int i19 = q(this.f4260u, this.f4261v) ? this.f4258s : iH;
        this.f4259t = this.f4260u;
        this.f4258s = iH;
        return i19;
    }

    private int h(short[] samples, int position, int minPeriod, int maxPeriod) {
        int i11 = position * this.f4241b;
        int i12 = 255;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (minPeriod <= maxPeriod) {
            int iAbs = 0;
            for (int i16 = 0; i16 < minPeriod; i16++) {
                iAbs += Math.abs(samples[i11 + i16] - samples[(i11 + minPeriod) + i16]);
            }
            if (iAbs * i14 < i13 * minPeriod) {
                i14 = minPeriod;
                i13 = iAbs;
            }
            if (iAbs * i12 > i15 * minPeriod) {
                i12 = minPeriod;
                i15 = iAbs;
            }
            minPeriod++;
        }
        this.f4260u = i13 / i14;
        this.f4261v = i15 / i12;
        return i14;
    }

    private int m(short[] samples, int position, float speed, int period) {
        int i11;
        if (speed < 0.5f) {
            i11 = (int) ((period * speed) / (1.0f - speed));
        } else {
            this.f4257r = (int) ((period * ((2.0f * speed) - 1.0f)) / (1.0f - speed));
            i11 = period;
        }
        int i12 = period + i11;
        short[] sArrF = f(this.f4251l, this.f4252m, i12);
        this.f4251l = sArrF;
        int i13 = this.f4241b;
        System.arraycopy(samples, position * i13, sArrF, this.f4252m * i13, i13 * period);
        p(i11, this.f4241b, this.f4251l, this.f4252m + period, samples, position + period, samples, position);
        this.f4252m += i12;
        return i11;
    }

    private short n(short[] in2, int inPos, int oldSampleRate, int newSampleRate) {
        short s11 = in2[inPos];
        short s12 = in2[inPos + this.f4241b];
        int i11 = this.f4256q * oldSampleRate;
        int i12 = this.f4255p;
        int i13 = i12 * newSampleRate;
        int i14 = (i12 + 1) * newSampleRate;
        int i15 = i14 - i11;
        int i16 = i14 - i13;
        return (short) (((s11 * i15) + ((i16 - i15) * s12)) / i16);
    }

    private void o(int originalOutputFrameCount) {
        int i11 = this.f4252m - originalOutputFrameCount;
        short[] sArrF = f(this.f4253n, this.f4254o, i11);
        this.f4253n = sArrF;
        short[] sArr = this.f4251l;
        int i12 = this.f4241b;
        System.arraycopy(sArr, originalOutputFrameCount * i12, sArrF, this.f4254o * i12, i12 * i11);
        this.f4252m = originalOutputFrameCount;
        this.f4254o += i11;
    }

    private static void p(int frameCount, int channelCount, short[] out, int outPosition, short[] rampDown, int rampDownPosition, short[] rampUp, int rampUpPosition) {
        for (int i11 = 0; i11 < channelCount; i11++) {
            int i12 = (outPosition * channelCount) + i11;
            int i13 = (rampUpPosition * channelCount) + i11;
            int i14 = (rampDownPosition * channelCount) + i11;
            for (int i15 = 0; i15 < frameCount; i15++) {
                out[i12] = (short) (((rampDown[i14] * (frameCount - i15)) + (rampUp[i13] * i15)) / frameCount);
                i12 += channelCount;
                i14 += channelCount;
                i13 += channelCount;
            }
        }
    }

    private boolean q(int minDiff, int maxDiff) {
        return minDiff != 0 && this.f4258s != 0 && maxDiff <= minDiff * 3 && minDiff * 2 > this.f4259t * 3;
    }

    private void r() {
        int i11 = this.f4252m;
        float f11 = this.f4242c;
        float f12 = this.f4243d;
        float f13 = f11 / f12;
        float f14 = this.f4244e * f12;
        double d11 = f13;
        if (d11 > 1.00001d || d11 < 0.99999d) {
            b(f13);
        } else {
            d(this.f4249j, 0, this.f4250k);
            this.f4250k = 0;
        }
        if (f14 != 1.0f) {
            a(f14, i11);
        }
    }

    private void u(int frameCount) {
        if (frameCount == 0) {
            return;
        }
        short[] sArr = this.f4253n;
        int i11 = this.f4241b;
        System.arraycopy(sArr, frameCount * i11, sArr, 0, (this.f4254o - frameCount) * i11);
        this.f4254o -= frameCount;
    }

    private void v(int positionFrames) {
        int i11 = this.f4250k - positionFrames;
        short[] sArr = this.f4249j;
        int i12 = this.f4241b;
        System.arraycopy(sArr, positionFrames * i12, sArr, 0, i12 * i11);
        this.f4250k = i11;
    }

    private int w(short[] samples, int position, float speed, int period) {
        int i11;
        if (speed >= 2.0f) {
            i11 = (int) (period / (speed - 1.0f));
        } else {
            this.f4257r = (int) ((period * (2.0f - speed)) / (speed - 1.0f));
            i11 = period;
        }
        short[] sArrF = f(this.f4251l, this.f4252m, i11);
        this.f4251l = sArrF;
        p(i11, this.f4241b, sArrF, this.f4252m, samples, position, samples, position + period);
        this.f4252m += i11;
        return i11;
    }

    public void i() {
        this.f4250k = 0;
        this.f4252m = 0;
        this.f4254o = 0;
        this.f4255p = 0;
        this.f4256q = 0;
        this.f4257r = 0;
        this.f4258s = 0;
        this.f4259t = 0;
        this.f4260u = 0;
        this.f4261v = 0;
    }

    public void j(ShortBuffer buffer) {
        int iMin = Math.min(buffer.remaining() / this.f4241b, this.f4252m);
        buffer.put(this.f4251l, 0, this.f4241b * iMin);
        int i11 = this.f4252m - iMin;
        this.f4252m = i11;
        short[] sArr = this.f4251l;
        int i12 = this.f4241b;
        System.arraycopy(sArr, iMin * i12, sArr, 0, i11 * i12);
    }

    public int k() {
        return this.f4252m * this.f4241b * 2;
    }

    public int l() {
        return this.f4250k * this.f4241b * 2;
    }

    public void s() {
        int i11;
        int i12 = this.f4250k;
        float f11 = this.f4242c;
        float f12 = this.f4243d;
        int i13 = this.f4252m + ((int) ((((i12 / (f11 / f12)) + this.f4254o) / (this.f4244e * f12)) + 0.5f));
        this.f4249j = f(this.f4249j, i12, (this.f4247h * 2) + i12);
        int i14 = 0;
        while (true) {
            i11 = this.f4247h;
            int i15 = this.f4241b;
            if (i14 >= i11 * 2 * i15) {
                break;
            }
            this.f4249j[(i15 * i12) + i14] = 0;
            i14++;
        }
        this.f4250k += i11 * 2;
        r();
        if (this.f4252m > i13) {
            this.f4252m = i13;
        }
        this.f4250k = 0;
        this.f4257r = 0;
        this.f4254o = 0;
    }

    public void t(ShortBuffer buffer) {
        int iRemaining = buffer.remaining();
        int i11 = this.f4241b;
        int i12 = iRemaining / i11;
        short[] sArrF = f(this.f4249j, this.f4250k, i12);
        this.f4249j = sArrF;
        buffer.get(sArrF, this.f4250k * this.f4241b, ((i11 * i12) * 2) / 2);
        this.f4250k += i12;
        r();
    }
}
