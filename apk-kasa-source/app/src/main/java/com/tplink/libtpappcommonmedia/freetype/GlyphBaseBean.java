package com.tplink.libtpappcommonmedia.freetype;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class GlyphBaseBean {
    public int advanceX;
    public int advanceY;
    public int bitmapLeft;
    public int bitmapRows;
    public int bitmapTop;
    public int bitmapWidth;
    public ByteBuffer buffer;
    public int metricsHeight;
    public int metricsWidth;

    private void initGlyphBase(int w11, int r11, int l11, int t11, int x11, int y11, int width, int height) {
        this.bitmapWidth = w11;
        this.bitmapRows = r11;
        this.bitmapLeft = l11;
        this.bitmapTop = t11;
        this.advanceX = x11;
        this.advanceY = y11;
        this.metricsWidth = width;
        this.metricsHeight = height;
        int i11 = w11 * r11 * 4;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null || byteBuffer.capacity() < i11) {
            this.buffer = ByteBuffer.allocateDirect(i11);
        } else {
            this.buffer.clear();
        }
    }

    public String toString() {
        return "GlyphBaseBean{bitmapWidth=" + this.bitmapWidth + ", bitmapRows=" + this.bitmapRows + ", bitmapLeft=" + this.bitmapLeft + ", bitmapTop=" + this.bitmapTop + ", buffer=" + this.buffer + ", advanceX=" + this.advanceX + ", advanceY=" + this.advanceY + ", metricsWidth=" + this.metricsWidth + ", metricsHeight=" + this.metricsHeight + '}';
    }
}
