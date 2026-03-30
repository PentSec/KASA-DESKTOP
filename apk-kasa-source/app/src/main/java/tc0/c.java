package tc0;

import android.opengl.GLES20;
import android.opengl.GLU;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import v70.d;

/* JADX INFO: compiled from: GlUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private static void a(int type, String source, int program) {
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, source);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            f(GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + source);
        }
        GLES20.glAttachShader(program, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        b();
    }

    public static void b() {
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("glError ");
            sb2.append(GLU.gluErrorString(iGlGetError));
            sb2.append(", track:");
            sb2.append(Log.getStackTraceString(new Exception("" + iGlGetError)));
            d.e("GlUtil", sb2.toString());
        }
    }

    public static int c(String vertexCode, String fragmentCode) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        b();
        a(35633, vertexCode, iGlCreateProgram);
        a(35632, fragmentCode, iGlCreateProgram);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            f("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        }
        b();
        return iGlCreateProgram;
    }

    public static FloatBuffer d(int capacity) {
        return ByteBuffer.allocateDirect(capacity * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer e(float[] data) {
        return (FloatBuffer) d(data.length).put(data).flip();
    }

    private static void f(String errorMsg) {
        d.e("GlUtil", errorMsg);
    }
}
