package org.eclipse.paho.client.mqttv3.internal.websocket;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class WebSocketFrame {
    public static final int frameLengthOverhead = 6;
    private boolean closeFlag;
    private boolean fin;
    private byte opcode;
    private byte[] payload;

    public WebSocketFrame(byte b11, boolean z11, byte[] bArr) {
        this.closeFlag = false;
        this.opcode = b11;
        this.fin = z11;
        if (bArr != null) {
            this.payload = (byte[]) bArr.clone();
        }
    }

    public static void appendFinAndOpCode(ByteBuffer byteBuffer, byte b11, boolean z11) {
        byteBuffer.put((byte) ((b11 & BinaryMemcacheOpcodes.PREPEND) | (z11 ? (byte) 128 : (byte) 0)));
    }

    private static void appendLength(ByteBuffer byteBuffer, int i11, boolean z11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        int i12 = z11 ? -128 : 0;
        if (i11 <= 65535) {
            if (i11 < 126) {
                byteBuffer.put((byte) (i11 | i12));
                return;
            }
            byteBuffer.put((byte) (i12 | BR.liveTagLiveData));
            byteBuffer.put((byte) (i11 >> 8));
            byteBuffer.put((byte) (i11 & 255));
            return;
        }
        byteBuffer.put((byte) (i12 | BR.liveTagVisible));
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) ((i11 >> 24) & 255));
        byteBuffer.put((byte) ((i11 >> 16) & 255));
        byteBuffer.put((byte) ((i11 >> 8) & 255));
        byteBuffer.put((byte) (i11 & 255));
    }

    public static void appendLengthAndMask(ByteBuffer byteBuffer, int i11, byte[] bArr) {
        if (bArr == null) {
            appendLength(byteBuffer, i11, false);
        } else {
            appendLength(byteBuffer, i11, true);
            byteBuffer.put(bArr);
        }
    }

    public static byte[] generateMaskingKey() {
        SecureRandom secureRandom = new SecureRandom();
        return new byte[]{(byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255)};
    }

    private void setFinAndOpCode(byte b11) {
        this.fin = (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
        this.opcode = (byte) (b11 & BinaryMemcacheOpcodes.PREPEND);
    }

    public byte[] encodeFrame() {
        byte[] bArr = this.payload;
        int length = bArr.length + 6;
        if (bArr.length > 65535) {
            length += 8;
        } else if (bArr.length >= 126) {
            length += 2;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        appendFinAndOpCode(byteBufferAllocate, this.opcode, this.fin);
        byte[] bArrGenerateMaskingKey = generateMaskingKey();
        appendLengthAndMask(byteBufferAllocate, this.payload.length, bArrGenerateMaskingKey);
        int i11 = 0;
        while (true) {
            byte[] bArr2 = this.payload;
            if (i11 >= bArr2.length) {
                byteBufferAllocate.flip();
                return byteBufferAllocate.array();
            }
            byte b11 = (byte) (bArr2[i11] ^ bArrGenerateMaskingKey[i11 % 4]);
            bArr2[i11] = b11;
            byteBufferAllocate.put(b11);
            i11++;
        }
    }

    public byte getOpcode() {
        return this.opcode;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public boolean isCloseFlag() {
        return this.closeFlag;
    }

    public boolean isFin() {
        return this.fin;
    }

    public WebSocketFrame(byte[] bArr) {
        byte[] bArr2;
        int i11 = 0;
        this.closeFlag = false;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setFinAndOpCode(byteBufferWrap.get());
        byte b11 = byteBufferWrap.get();
        boolean z11 = (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
        int i12 = (byte) (b11 & 127);
        int i13 = i12 == 127 ? 8 : i12 == 126 ? 2 : 0;
        while (true) {
            i13--;
            if (i13 <= 0) {
                break;
            } else {
                i12 |= (byteBufferWrap.get() & 255) << (i13 * 8);
            }
        }
        if (z11) {
            bArr2 = new byte[4];
            byteBufferWrap.get(bArr2, 0, 4);
        } else {
            bArr2 = null;
        }
        byte[] bArr3 = new byte[i12];
        this.payload = bArr3;
        byteBufferWrap.get(bArr3, 0, i12);
        if (!z11) {
            return;
        }
        while (true) {
            byte[] bArr4 = this.payload;
            if (i11 >= bArr4.length) {
                return;
            }
            bArr4[i11] = (byte) (bArr4[i11] ^ bArr2[i11 % 4]);
            i11++;
        }
    }

    public WebSocketFrame(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i11 = 0;
        this.closeFlag = false;
        setFinAndOpCode((byte) inputStream.read());
        byte b11 = this.opcode;
        if (b11 != 2) {
            if (b11 == 8) {
                this.closeFlag = true;
                return;
            } else {
                throw new IOException("Invalid Frame: Opcode: " + ((int) this.opcode));
            }
        }
        byte b12 = (byte) inputStream.read();
        boolean z11 = (b12 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0;
        int i12 = (byte) (b12 & 127);
        int i13 = i12 != 127 ? i12 == 126 ? 2 : 0 : 8;
        i12 = i13 > 0 ? 0 : i12;
        while (true) {
            i13--;
            if (i13 < 0) {
                break;
            } else {
                i12 |= (((byte) inputStream.read()) & 255) << (i13 * 8);
            }
        }
        if (z11) {
            bArr = new byte[4];
            inputStream.read(bArr, 0, 4);
        } else {
            bArr = null;
        }
        byte[] bArr2 = bArr;
        this.payload = new byte[i12];
        int i14 = 0;
        int i15 = i12;
        while (i14 != i12) {
            int i16 = inputStream.read(this.payload, i14, i15);
            i14 += i16;
            i15 -= i16;
        }
        if (!z11) {
            return;
        }
        while (true) {
            byte[] bArr3 = this.payload;
            if (i11 >= bArr3.length) {
                return;
            }
            bArr3[i11] = (byte) (bArr3[i11] ^ bArr2[i11 % 4]);
            i11++;
        }
    }
}
