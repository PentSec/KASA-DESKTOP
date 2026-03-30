package com.github.mikephil.charting.matrix;

/* JADX INFO: loaded from: classes.dex */
public final class Vector3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f3849x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f3850y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f3851z;
    public static final Vector3 ZERO = new Vector3(0.0f, 0.0f, 0.0f);
    public static final Vector3 UNIT_X = new Vector3(1.0f, 0.0f, 0.0f);
    public static final Vector3 UNIT_Y = new Vector3(0.0f, 1.0f, 0.0f);
    public static final Vector3 UNIT_Z = new Vector3(0.0f, 0.0f, 1.0f);

    public Vector3() {
    }

    public final void add(Vector3 vector3) {
        this.f3849x += vector3.f3849x;
        this.f3850y += vector3.f3850y;
        this.f3851z += vector3.f3851z;
    }

    public final Vector3 cross(Vector3 vector3) {
        float f11 = this.f3850y;
        float f12 = vector3.f3851z;
        float f13 = this.f3851z;
        float f14 = vector3.f3850y;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = vector3.f3849x;
        float f17 = this.f3849x;
        return new Vector3(f15, (f13 * f16) - (f12 * f17), (f17 * f14) - (f11 * f16));
    }

    public final float distance2(Vector3 vector3) {
        float f11 = this.f3849x - vector3.f3849x;
        float f12 = this.f3850y - vector3.f3850y;
        float f13 = this.f3851z - vector3.f3851z;
        return (f11 * f11) + (f12 * f12) + (f13 * f13);
    }

    public final void divide(float f11) {
        if (f11 != 0.0f) {
            this.f3849x /= f11;
            this.f3850y /= f11;
            this.f3851z /= f11;
        }
    }

    public final float dot(Vector3 vector3) {
        return (this.f3849x * vector3.f3849x) + (this.f3850y * vector3.f3850y) + (this.f3851z * vector3.f3851z);
    }

    public final float length() {
        return (float) Math.sqrt(length2());
    }

    public final float length2() {
        float f11 = this.f3849x;
        float f12 = this.f3850y;
        float f13 = (f11 * f11) + (f12 * f12);
        float f14 = this.f3851z;
        return f13 + (f14 * f14);
    }

    public final void multiply(float f11) {
        this.f3849x *= f11;
        this.f3850y *= f11;
        this.f3851z *= f11;
    }

    public final float normalize() {
        float length = length();
        if (length != 0.0f) {
            this.f3849x /= length;
            this.f3850y /= length;
            this.f3851z /= length;
        }
        return length;
    }

    public final boolean pointsInSameDirection(Vector3 vector3) {
        return dot(vector3) > 0.0f;
    }

    public final void set(Vector3 vector3) {
        this.f3849x = vector3.f3849x;
        this.f3850y = vector3.f3850y;
        this.f3851z = vector3.f3851z;
    }

    public final void subtract(Vector3 vector3) {
        this.f3849x -= vector3.f3849x;
        this.f3850y -= vector3.f3850y;
        this.f3851z -= vector3.f3851z;
    }

    public final void subtractMultiple(Vector3 vector3, float f11) {
        this.f3849x -= vector3.f3849x * f11;
        this.f3850y -= vector3.f3850y * f11;
        this.f3851z -= vector3.f3851z * f11;
    }

    public final void zero() {
        set(0.0f, 0.0f, 0.0f);
    }

    public Vector3(float[] fArr) {
        set(fArr[0], fArr[1], fArr[2]);
    }

    public Vector3(float f11, float f12, float f13) {
        set(f11, f12, f13);
    }

    public final void add(float f11, float f12, float f13) {
        this.f3849x += f11;
        this.f3850y += f12;
        this.f3851z += f13;
    }

    public final void multiply(Vector3 vector3) {
        this.f3849x *= vector3.f3849x;
        this.f3850y *= vector3.f3850y;
        this.f3851z *= vector3.f3851z;
    }

    public final void set(float f11, float f12, float f13) {
        this.f3849x = f11;
        this.f3850y = f12;
        this.f3851z = f13;
    }

    public Vector3(Vector3 vector3) {
        set(vector3);
    }
}
