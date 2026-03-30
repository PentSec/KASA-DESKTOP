package com.tplink.libtpappcommonmedia.bean.renderer;

import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.detect.DetectRect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class YUVBuffer {
    public static final int FRAME_FORMAT_I420 = 10;
    public static final int FRAME_FORMAT_NV12 = 11;
    public int colorspace;

    @Nullable
    public ByteBuffer data;
    public List<DetectRect> detectRectList = new ArrayList();
    public int frameFormat;
    public int height;
    public int outputIndex;
    public long presentationTimeUs;
    public long timestamp;
    public int width;

    @Nullable
    public ByteBuffer[] yuvPlanes;

    @Nullable
    public int[] yuvStrides;

    public YUVBuffer() {
    }

    private boolean initForYuvFrame(int width, int height, int yStride, int uvStride, int frameFormat, long pts) {
        this.width = width;
        this.height = height;
        this.frameFormat = frameFormat;
        int i11 = (int) ((((long) height) + 1) / 2);
        if (!isNotSafeToMultiply(yStride, height) && !isNotSafeToMultiply(uvStride, i11)) {
            int i12 = height * yStride;
            int i13 = i11 * uvStride;
            int i14 = (i13 * 2) + i12;
            if (frameFormat == 11) {
                i14 = i12 + i13;
            }
            if (!isNotSafeToMultiply(i13, 2) && i14 >= i12) {
                if (this.yuvPlanes == null) {
                    this.yuvPlanes = new ByteBuffer[3];
                }
                if (this.yuvStrides == null) {
                    this.yuvStrides = new int[3];
                }
                int[] iArr = this.yuvStrides;
                iArr[0] = yStride;
                iArr[1] = uvStride;
                if (frameFormat != 11) {
                    iArr[2] = uvStride;
                } else {
                    iArr[2] = 0;
                }
                this.presentationTimeUs = pts;
                return true;
            }
        }
        return false;
    }

    private boolean initOutputBuffer(int width, int height, int yStride, int uvStride, int colorspace, int frameFormat) {
        this.width = width;
        this.height = height;
        this.colorspace = colorspace;
        this.frameFormat = frameFormat;
        int i11 = (int) ((((long) height) + 1) / 2);
        if (!isNotSafeToMultiply(yStride, height) && !isNotSafeToMultiply(uvStride, i11)) {
            int i12 = height * yStride;
            int i13 = i11 * uvStride;
            int i14 = (i13 * 2) + i12;
            if (frameFormat == 11) {
                i14 = i12 + i13;
            }
            if (!isNotSafeToMultiply(i13, 2) && i14 >= i12) {
                ByteBuffer byteBuffer = this.data;
                if (byteBuffer == null || byteBuffer.capacity() < i14) {
                    this.data = ByteBuffer.allocateDirect(i14);
                } else {
                    this.data.position(0);
                    this.data.limit(i14);
                }
                if (this.yuvPlanes == null) {
                    this.yuvPlanes = new ByteBuffer[3];
                }
                ByteBuffer byteBuffer2 = this.data;
                ByteBuffer[] byteBufferArr = this.yuvPlanes;
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferArr[0] = byteBufferSlice;
                byteBufferSlice.limit(i12);
                byteBuffer2.position(i12);
                ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
                byteBufferArr[1] = byteBufferSlice2;
                byteBufferSlice2.limit(i13);
                byteBuffer2.position(i12 + i13);
                if (frameFormat == 10) {
                    ByteBuffer byteBufferSlice3 = byteBuffer2.slice();
                    byteBufferArr[2] = byteBufferSlice3;
                    byteBufferSlice3.limit(i13);
                }
                if (this.yuvStrides == null) {
                    this.yuvStrides = new int[3];
                }
                int[] iArr = this.yuvStrides;
                iArr[0] = yStride;
                iArr[1] = uvStride;
                if (frameFormat == 10) {
                    iArr[2] = uvStride;
                }
                return true;
            }
        }
        return false;
    }

    private static boolean isNotSafeToMultiply(int a11, int b11) {
        return a11 < 0 || b11 < 0 || (b11 > 0 && a11 >= Integer.MAX_VALUE / b11);
    }

    public boolean initParams(int colorFormat, int stride, int uiWidth, int uiHeight, int cropTop, int cropWidth, int cropHeight, long pts, ByteBuffer byteBuffer) {
        int i11 = colorFormat == 19 ? 10 : 11;
        this.frameFormat = i11;
        this.width = cropWidth;
        this.height = cropHeight;
        int i12 = i11 == 10 ? stride / 2 : stride;
        int i13 = (int) ((((long) cropHeight) + 1) / 2);
        if (!isNotSafeToMultiply(stride, cropHeight) && !isNotSafeToMultiply(i12, i13)) {
            int i14 = this.height * stride;
            int i15 = i13 * i12;
            int i16 = i14 + i15;
            if (this.frameFormat == 10) {
                i16 = (i15 * 2) + i14;
            }
            if (!isNotSafeToMultiply(i15, 2) && i16 >= i14) {
                this.data = byteBuffer;
                if (this.yuvPlanes == null) {
                    this.yuvPlanes = new ByteBuffer[3];
                }
                ByteBuffer[] byteBufferArr = this.yuvPlanes;
                byteBuffer.position(cropTop * stride);
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.limit(i14);
                byteBufferArr[0] = byteBufferSlice;
                int i17 = (cropTop / 2) * i12;
                int i18 = (stride * uiHeight) + i17;
                byteBuffer.position(i18);
                ByteBuffer byteBufferSlice2 = byteBuffer.slice();
                byteBufferSlice2.limit(i15);
                byteBufferArr[1] = byteBufferSlice2;
                if (this.frameFormat == 10) {
                    byteBuffer.position(i17 + i18 + ((i12 * uiHeight) / 2));
                    ByteBuffer byteBufferSlice3 = byteBuffer.slice();
                    byteBufferSlice3.limit(i15);
                    byteBufferArr[2] = byteBufferSlice3;
                }
                if (this.yuvStrides == null) {
                    this.yuvStrides = new int[3];
                }
                int[] iArr = this.yuvStrides;
                iArr[0] = stride;
                iArr[1] = i12;
                if (this.frameFormat != 11) {
                    iArr[2] = i12;
                } else {
                    iArr[2] = 0;
                }
                this.presentationTimeUs = pts;
                return true;
            }
        }
        return false;
    }

    public void release() {
        this.data = null;
        this.yuvPlanes = null;
        this.detectRectList.clear();
    }

    public String toString() {
        return "YUVBuffer@" + Integer.toHexString(hashCode());
    }

    public boolean validate() {
        int[] iArr;
        return this.width > 0 && this.height > 0 && (iArr = this.yuvStrides) != null && iArr[0] > 0 && iArr[1] > 0 && this.presentationTimeUs >= 0;
    }

    public YUVBuffer(int index) {
        this.outputIndex = index;
    }
}
