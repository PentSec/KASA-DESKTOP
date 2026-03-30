package androidx.constraintlayout.motion.utils;

import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class StopLogic extends MotionInterpolator {
    private boolean mBackwards = false;
    private float mLastPosition;
    private int mNumberOfStages;
    private float mStage1Duration;
    private float mStage1EndPosition;
    private float mStage1Velocity;
    private float mStage2Duration;
    private float mStage2EndPosition;
    private float mStage2Velocity;
    private float mStage3Duration;
    private float mStage3EndPosition;
    private float mStage3Velocity;
    private float mStartPosition;
    private String mType;

    private float calcY(float f11) {
        float f12 = this.mStage1Duration;
        if (f11 <= f12) {
            float f13 = this.mStage1Velocity;
            return (f13 * f11) + ((((this.mStage2Velocity - f13) * f11) * f11) / (f12 * 2.0f));
        }
        int i11 = this.mNumberOfStages;
        if (i11 == 1) {
            return this.mStage1EndPosition;
        }
        float f14 = f11 - f12;
        float f15 = this.mStage2Duration;
        if (f14 < f15) {
            float f16 = this.mStage1EndPosition;
            float f17 = this.mStage2Velocity;
            return f16 + (f17 * f14) + ((((this.mStage3Velocity - f17) * f14) * f14) / (f15 * 2.0f));
        }
        if (i11 == 2) {
            return this.mStage2EndPosition;
        }
        float f18 = f14 - f15;
        float f19 = this.mStage3Duration;
        if (f18 >= f19) {
            return this.mStage3EndPosition;
        }
        float f21 = this.mStage2EndPosition;
        float f22 = this.mStage3Velocity;
        return (f21 + (f22 * f18)) - (((f22 * f18) * f18) / (f19 * 2.0f));
    }

    private void setup(float f11, float f12, float f13, float f14, float f15) {
        if (f11 == 0.0f) {
            f11 = 1.0E-4f;
        }
        this.mStage1Velocity = f11;
        float f16 = f11 / f13;
        float f17 = (f16 * f11) / 2.0f;
        if (f11 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f12 - ((((-f11) / f13) * f11) / 2.0f)) * f13);
            if (fSqrt < f14) {
                this.mType = "backward accelerate, decelerate";
                this.mNumberOfStages = 2;
                this.mStage1Velocity = f11;
                this.mStage2Velocity = fSqrt;
                this.mStage3Velocity = 0.0f;
                float f18 = (fSqrt - f11) / f13;
                this.mStage1Duration = f18;
                this.mStage2Duration = fSqrt / f13;
                this.mStage1EndPosition = ((f11 + fSqrt) * f18) / 2.0f;
                this.mStage2EndPosition = f12;
                this.mStage3EndPosition = f12;
                return;
            }
            this.mType = "backward accelerate cruse decelerate";
            this.mNumberOfStages = 3;
            this.mStage1Velocity = f11;
            this.mStage2Velocity = f14;
            this.mStage3Velocity = f14;
            float f19 = (f14 - f11) / f13;
            this.mStage1Duration = f19;
            float f21 = f14 / f13;
            this.mStage3Duration = f21;
            float f22 = ((f11 + f14) * f19) / 2.0f;
            float f23 = (f21 * f14) / 2.0f;
            this.mStage2Duration = ((f12 - f22) - f23) / f14;
            this.mStage1EndPosition = f22;
            this.mStage2EndPosition = f12 - f23;
            this.mStage3EndPosition = f12;
            return;
        }
        if (f17 >= f12) {
            this.mType = "hard stop";
            this.mNumberOfStages = 1;
            this.mStage1Velocity = f11;
            this.mStage2Velocity = 0.0f;
            this.mStage1EndPosition = f12;
            this.mStage1Duration = (2.0f * f12) / f11;
            return;
        }
        float f24 = f12 - f17;
        float f25 = f24 / f11;
        if (f25 + f16 < f15) {
            this.mType = "cruse decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = f11;
            this.mStage2Velocity = f11;
            this.mStage3Velocity = 0.0f;
            this.mStage1EndPosition = f24;
            this.mStage2EndPosition = f12;
            this.mStage1Duration = f25;
            this.mStage2Duration = f16;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f13 * f12) + ((f11 * f11) / 2.0f));
        float f26 = (fSqrt2 - f11) / f13;
        this.mStage1Duration = f26;
        float f27 = fSqrt2 / f13;
        this.mStage2Duration = f27;
        if (fSqrt2 < f14) {
            this.mType = "accelerate decelerate";
            this.mNumberOfStages = 2;
            this.mStage1Velocity = f11;
            this.mStage2Velocity = fSqrt2;
            this.mStage3Velocity = 0.0f;
            this.mStage1Duration = f26;
            this.mStage2Duration = f27;
            this.mStage1EndPosition = ((f11 + fSqrt2) * f26) / 2.0f;
            this.mStage2EndPosition = f12;
            return;
        }
        this.mType = "accelerate cruse decelerate";
        this.mNumberOfStages = 3;
        this.mStage1Velocity = f11;
        this.mStage2Velocity = f14;
        this.mStage3Velocity = f14;
        float f28 = (f14 - f11) / f13;
        this.mStage1Duration = f28;
        float f29 = f14 / f13;
        this.mStage3Duration = f29;
        float f31 = ((f11 + f14) * f28) / 2.0f;
        float f32 = (f29 * f14) / 2.0f;
        this.mStage2Duration = ((f12 - f31) - f32) / f14;
        this.mStage1EndPosition = f31;
        this.mStage2EndPosition = f12 - f32;
        this.mStage3EndPosition = f12;
    }

    public void config(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.mStartPosition = f11;
        boolean z11 = f11 > f12;
        this.mBackwards = z11;
        if (z11) {
            setup(-f13, f11 - f12, f15, f16, f14);
        } else {
            setup(f13, f12 - f11, f15, f16, f14);
        }
    }

    public void debug(String str, String str2, float f11) {
        Log.v(str, str2 + " ===== " + this.mType);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append(this.mBackwards ? "backwards" : "forward ");
        sb2.append(" time = ");
        sb2.append(f11);
        sb2.append("  stages ");
        sb2.append(this.mNumberOfStages);
        Log.v(str, sb2.toString());
        Log.v(str, str2 + " dur " + this.mStage1Duration + " vel " + this.mStage1Velocity + " pos " + this.mStage1EndPosition);
        if (this.mNumberOfStages > 1) {
            Log.v(str, str2 + " dur " + this.mStage2Duration + " vel " + this.mStage2Velocity + " pos " + this.mStage2EndPosition);
        }
        if (this.mNumberOfStages > 2) {
            Log.v(str, str2 + " dur " + this.mStage3Duration + " vel " + this.mStage3Velocity + " pos " + this.mStage3EndPosition);
        }
        float f12 = this.mStage1Duration;
        if (f11 <= f12) {
            Log.v(str, str2 + "stage 0");
            return;
        }
        int i11 = this.mNumberOfStages;
        if (i11 == 1) {
            Log.v(str, str2 + "end stage 0");
            return;
        }
        float f13 = f11 - f12;
        float f14 = this.mStage2Duration;
        if (f13 < f14) {
            Log.v(str, str2 + " stage 1");
            return;
        }
        if (i11 == 2) {
            Log.v(str, str2 + "end stage 1");
            return;
        }
        if (f13 - f14 < this.mStage3Duration) {
            Log.v(str, str2 + " stage 2");
            return;
        }
        Log.v(str, str2 + " end stage 2");
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        float fCalcY = calcY(f11);
        this.mLastPosition = f11;
        return this.mBackwards ? this.mStartPosition - fCalcY : this.mStartPosition + fCalcY;
    }

    public float getVelocity(float f11) {
        float f12 = this.mStage1Duration;
        if (f11 <= f12) {
            float f13 = this.mStage1Velocity;
            return f13 + (((this.mStage2Velocity - f13) * f11) / f12);
        }
        int i11 = this.mNumberOfStages;
        if (i11 == 1) {
            return 0.0f;
        }
        float f14 = f11 - f12;
        float f15 = this.mStage2Duration;
        if (f14 < f15) {
            float f16 = this.mStage2Velocity;
            return f16 + (((this.mStage3Velocity - f16) * f14) / f15);
        }
        if (i11 == 2) {
            return this.mStage2EndPosition;
        }
        float f17 = f14 - f15;
        float f18 = this.mStage3Duration;
        if (f17 >= f18) {
            return this.mStage3EndPosition;
        }
        float f19 = this.mStage3Velocity;
        return f19 - ((f17 * f19) / f18);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    public float getVelocity() {
        return this.mBackwards ? -getVelocity(this.mLastPosition) : getVelocity(this.mLastPosition);
    }
}
