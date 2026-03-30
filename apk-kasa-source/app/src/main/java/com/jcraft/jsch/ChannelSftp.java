package com.jcraft.jsch;

import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.jcraft.jsch.Channel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.util.Hashtable;
import java.util.Vector;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes2.dex */
public class ChannelSftp extends ChannelSession {
    public static final int APPEND = 2;
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 32768;
    private static final int LOCAL_WINDOW_SIZE_MAX = 2097152;
    private static final int MAX_MSG_LENGTH = 262144;
    public static final int OVERWRITE = 0;
    public static final int RESUME = 1;
    private static final int SSH_FILEXFER_ATTR_ACMODTIME = 8;
    private static final int SSH_FILEXFER_ATTR_EXTENDED = Integer.MIN_VALUE;
    private static final int SSH_FILEXFER_ATTR_PERMISSIONS = 4;
    private static final int SSH_FILEXFER_ATTR_SIZE = 1;
    private static final int SSH_FILEXFER_ATTR_UIDGID = 2;
    private static final int SSH_FXF_APPEND = 4;
    private static final int SSH_FXF_CREAT = 8;
    private static final int SSH_FXF_EXCL = 32;
    private static final int SSH_FXF_READ = 1;
    private static final int SSH_FXF_TRUNC = 16;
    private static final int SSH_FXF_WRITE = 2;
    private static final byte SSH_FXP_ATTRS = 105;
    private static final byte SSH_FXP_CLOSE = 4;
    private static final byte SSH_FXP_DATA = 103;
    private static final byte SSH_FXP_EXTENDED = -56;
    private static final byte SSH_FXP_EXTENDED_REPLY = -55;
    private static final byte SSH_FXP_FSETSTAT = 10;
    private static final byte SSH_FXP_FSTAT = 8;
    private static final byte SSH_FXP_HANDLE = 102;
    private static final byte SSH_FXP_INIT = 1;
    private static final byte SSH_FXP_LSTAT = 7;
    private static final byte SSH_FXP_MKDIR = 14;
    private static final byte SSH_FXP_NAME = 104;
    private static final byte SSH_FXP_OPEN = 3;
    private static final byte SSH_FXP_OPENDIR = 11;
    private static final byte SSH_FXP_READ = 5;
    private static final byte SSH_FXP_READDIR = 12;
    private static final byte SSH_FXP_READLINK = 19;
    private static final byte SSH_FXP_REALPATH = 16;
    private static final byte SSH_FXP_REMOVE = 13;
    private static final byte SSH_FXP_RENAME = 18;
    private static final byte SSH_FXP_RMDIR = 15;
    private static final byte SSH_FXP_SETSTAT = 9;
    private static final byte SSH_FXP_STAT = 17;
    private static final byte SSH_FXP_STATUS = 101;
    private static final byte SSH_FXP_SYMLINK = 20;
    private static final byte SSH_FXP_VERSION = 2;
    private static final byte SSH_FXP_WRITE = 6;
    public static final int SSH_FX_BAD_MESSAGE = 5;
    public static final int SSH_FX_CONNECTION_LOST = 7;
    public static final int SSH_FX_EOF = 1;
    public static final int SSH_FX_FAILURE = 4;
    public static final int SSH_FX_NO_CONNECTION = 6;
    public static final int SSH_FX_NO_SUCH_FILE = 2;
    public static final int SSH_FX_OK = 0;
    public static final int SSH_FX_OP_UNSUPPORTED = 8;
    public static final int SSH_FX_PERMISSION_DENIED = 3;
    private static final String UTF8 = "UTF-8";
    private static final String file_separator = File.separator;
    private static final char file_separatorc;
    private static boolean fs_is_bs;
    private Buffer buf;
    private String cwd;
    private String home;
    private String lcwd;
    private Buffer obuf;
    private Packet opacket;
    private Packet packet;
    private boolean interactive = false;
    private int seq = 1;
    private int[] ackid = new int[1];
    private int client_version = 3;
    private int server_version = 3;
    private String version = String.valueOf(3);
    private Hashtable extensions = null;
    private InputStream io_in = null;
    private boolean extension_posix_rename = false;
    private boolean extension_statvfs = false;
    private boolean extension_hardlink = false;
    private String fEncoding = UTF8;
    private boolean fEncoding_is_utf8 = true;

    /* JADX INFO: renamed from: rq, reason: collision with root package name */
    private RequestQueue f9665rq = new RequestQueue(16);

    class Header {
        int length;
        int rid;
        int type;

        Header() {
        }
    }

    public class LsEntry implements Comparable {
        private SftpATTRS attrs;
        private String filename;
        private String longname;

        LsEntry(String str, String str2, SftpATTRS sftpATTRS) {
            setFilename(str);
            setLongname(str2);
            setAttrs(sftpATTRS);
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) throws ClassCastException {
            if (obj instanceof LsEntry) {
                return this.filename.compareTo(((LsEntry) obj).getFilename());
            }
            throw new ClassCastException("a decendent of LsEntry must be given.");
        }

        public SftpATTRS getAttrs() {
            return this.attrs;
        }

        public String getFilename() {
            return this.filename;
        }

        public String getLongname() {
            return this.longname;
        }

        void setAttrs(SftpATTRS sftpATTRS) {
            this.attrs = sftpATTRS;
        }

        void setFilename(String str) {
            this.filename = str;
        }

        void setLongname(String str) {
            this.longname = str;
        }

        public String toString() {
            return this.longname;
        }
    }

    public interface LsEntrySelector {
        public static final int BREAK = 1;
        public static final int CONTINUE = 0;

        int select(LsEntry lsEntry);
    }

    private class RequestQueue {
        int count;
        int head;
        Request[] rrq;

        class OutOfOrderException extends Exception {
            long offset;

            OutOfOrderException(long j11) {
                this.offset = j11;
            }
        }

        class Request {

            /* JADX INFO: renamed from: id, reason: collision with root package name */
            int f9666id;
            long length;
            long offset;

            Request() {
            }
        }

        RequestQueue(int i11) {
            this.rrq = null;
            this.rrq = new Request[i11];
            int i12 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i12 >= requestArr.length) {
                    init();
                    return;
                } else {
                    requestArr[i12] = new Request();
                    i12++;
                }
            }
        }

        void add(int i11, long j11, int i12) {
            int i13 = this.count;
            if (i13 == 0) {
                this.head = 0;
            }
            int length = this.head + i13;
            Request[] requestArr = this.rrq;
            if (length >= requestArr.length) {
                length -= requestArr.length;
            }
            Request request = requestArr[length];
            request.f9666id = i11;
            request.offset = j11;
            request.length = i12;
            this.count = i13 + 1;
        }

        void cancel(Header header, Buffer buffer) throws IOException {
            int i11 = this.count;
            for (int i12 = 0; i12 < i11; i12++) {
                header = ChannelSftp.this.header(buffer, header);
                int i13 = header.length;
                int i14 = 0;
                while (true) {
                    Request[] requestArr = this.rrq;
                    if (i14 < requestArr.length) {
                        Request request = requestArr[i14];
                        if (request.f9666id == header.rid) {
                            request.f9666id = 0;
                            break;
                        }
                        i14++;
                    }
                }
                ChannelSftp.this.skip(i13);
            }
            init();
        }

        int count() {
            return this.count;
        }

        Request get(int i11) throws OutOfOrderException, SftpException {
            boolean z11 = true;
            this.count--;
            int i12 = this.head;
            int i13 = i12 + 1;
            this.head = i13;
            Request[] requestArr = this.rrq;
            if (i13 == requestArr.length) {
                this.head = 0;
            }
            Request request = requestArr[i12];
            if (request.f9666id == i11) {
                request.f9666id = 0;
                return request;
            }
            long offset = getOffset();
            int i14 = 0;
            while (true) {
                Request[] requestArr2 = this.rrq;
                if (i14 >= requestArr2.length) {
                    z11 = false;
                    break;
                }
                Request request2 = requestArr2[i14];
                if (request2.f9666id == i11) {
                    request2.f9666id = 0;
                    break;
                }
                i14++;
            }
            if (z11) {
                throw new OutOfOrderException(offset);
            }
            throw new SftpException(4, "RequestQueue: unknown request id " + i11);
        }

        long getOffset() {
            long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
            int i11 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i11 >= requestArr.length) {
                    return j11;
                }
                Request request = requestArr[i11];
                if (request.f9666id != 0) {
                    long j12 = request.offset;
                    if (j11 > j12) {
                        j11 = j12;
                    }
                }
                i11++;
            }
        }

        void init() {
            this.count = 0;
            this.head = 0;
        }

        int size() {
            return this.rrq.length;
        }
    }

    static {
        char c11 = File.separatorChar;
        file_separatorc = c11;
        fs_is_bs = ((byte) c11) == 92;
    }

    public ChannelSftp() {
        setLocalWindowSizeMax(2097152);
        setLocalWindowSize(2097152);
        setLocalPacketSize(32768);
    }

    private void _get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i11, long j11) throws SftpException {
        Header header;
        RequestQueue.Request request;
        Header header2;
        try {
            sendOPENR(Util.str2byte(str, this.fEncoding));
            Header header3 = header(this.buf, new Header());
            int i12 = header3.length;
            int i13 = header3.type;
            fill(this.buf, i12);
            int i14 = 101;
            if (i13 != 101 && i13 != 102) {
                throw new SftpException(4, "");
            }
            if (i13 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            int i15 = 1;
            long j12 = i11 == 1 ? j11 + 0 : 0L;
            this.f9665rq.init();
            int length = this.buf.buffer.length - 13;
            if (this.server_version == 0) {
                length = 1024;
            }
            long j13 = j12;
            int i16 = length;
            int i17 = 1;
            loop0: while (true) {
                if (this.f9665rq.count() < i17) {
                    int i18 = i16;
                    sendREAD(string, j13, i16, this.f9665rq);
                    j13 += (long) i18;
                    i16 = i18;
                    i17 = i17;
                } else {
                    int i19 = i17;
                    int i21 = i16;
                    header = header(this.buf, header3);
                    int i22 = header.length;
                    int i23 = header.type;
                    try {
                        request = this.f9665rq.get(header.rid);
                        if (i23 == i14) {
                            fill(this.buf, i22);
                            int i24 = this.buf.getInt();
                            if (i24 == i15) {
                                break;
                            } else {
                                throwStatusError(this.buf, i24);
                            }
                        }
                    } catch (RequestQueue.OutOfOrderException e11) {
                        j13 = e11.offset;
                        skip(header.length);
                        this.f9665rq.cancel(header, this.buf);
                        i16 = i21;
                        header3 = header;
                        i17 = i19;
                    }
                    if (i23 != 103) {
                        break;
                    }
                    this.buf.rewind();
                    fill(this.buf.buffer, 0, 4);
                    int i25 = this.buf.getInt();
                    int i26 = (i22 - 4) - i25;
                    int i27 = i25;
                    while (i27 > 0) {
                        byte[] bArr = this.buf.buffer;
                        int i28 = this.io_in.read(bArr, 0, i27 > bArr.length ? bArr.length : i27);
                        if (i28 < 0) {
                            break loop0;
                        }
                        outputStream.write(this.buf.buffer, 0, i28);
                        int i29 = i21;
                        long j14 = i28;
                        i27 -= i28;
                        if (sftpProgressMonitor == null || sftpProgressMonitor.count(j14)) {
                            i21 = i29;
                        } else {
                            skip(i27);
                            if (i26 > 0) {
                                skip(i26);
                            }
                        }
                    }
                    int i31 = i21;
                    if (i26 > 0) {
                        skip(i26);
                    }
                    long j15 = i25;
                    if (j15 < request.length) {
                        this.f9665rq.cancel(header, this.buf);
                        sendREAD(string, request.offset + j15, (int) (request.length - j15), this.f9665rq);
                        header2 = header;
                        j13 = request.offset + request.length;
                    } else {
                        header2 = header;
                    }
                    i17 = i19 < this.f9665rq.size() ? i19 + 1 : i19;
                    i16 = i31;
                    header3 = header2;
                    i14 = 101;
                    i15 = 1;
                }
            }
            outputStream.flush();
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            this.f9665rq.cancel(header, this.buf);
            _sendCLOSE(string, header);
        } catch (Exception e12) {
            if (!(e12 instanceof SftpException)) {
                throw new SftpException(4, "", e12);
            }
            throw ((SftpException) e12);
        }
    }

    private SftpATTRS _lstat(String str) throws SftpException {
        try {
            sendLSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i12 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    private byte[] _realpath(String str) throws Exception {
        sendREALPATH(Util.str2byte(str, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i11 = header.length;
        int i12 = header.type;
        fill(this.buf, i11);
        if (i12 != 101 && i12 != 104) {
            throw new SftpException(4, "");
        }
        if (i12 == 101) {
            throwStatusError(this.buf, this.buf.getInt());
        }
        int i13 = this.buf.getInt();
        byte[] string = null;
        while (true) {
            int i14 = i13 - 1;
            if (i13 <= 0) {
                return string;
            }
            string = this.buf.getString();
            if (this.server_version <= 3) {
                this.buf.getString();
            }
            SftpATTRS.getATTR(this.buf);
            i13 = i14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean _sendCLOSE(byte[] bArr, Header header) throws Exception {
        sendCLOSE(bArr);
        return checkStatus(null, header);
    }

    private void _setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            sendSETSTAT(Util.str2byte(str, this.fEncoding), sftpATTRS);
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 101) {
                throw new SftpException(4, "");
            }
            int i13 = this.buf.getInt();
            if (i13 != 0) {
                throwStatusError(this.buf, i13);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    private SftpATTRS _stat(byte[] bArr) throws SftpException {
        try {
            sendSTAT(bArr);
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i12 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    private SftpStatVFS _statVFS(byte[] bArr) throws SftpException {
        if (!this.extension_statvfs) {
            throw new SftpException(8, "statvfs@openssh.com is not supported");
        }
        try {
            sendSTATVFS(bArr);
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 == 201) {
                return SftpStatVFS.getStatVFS(this.buf);
            }
            if (i12 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkStatus(int[] iArr, Header header) throws SftpException, IOException {
        Header header2 = header(this.buf, header);
        int i11 = header2.length;
        int i12 = header2.type;
        if (iArr != null) {
            iArr[0] = header2.rid;
        }
        fill(this.buf, i11);
        if (i12 != 101) {
            throw new SftpException(4, "");
        }
        int i13 = this.buf.getInt();
        if (i13 == 0) {
            return true;
        }
        throwStatusError(this.buf, i13);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fill(Buffer buffer, int i11) throws IOException {
        buffer.reset();
        fill(buffer.buffer, 0, i11);
        buffer.skip(i11);
    }

    private String getCwd() throws SftpException {
        if (this.cwd == null) {
            this.cwd = getHome();
        }
        return this.cwd;
    }

    private Vector glob_local(String str) throws Exception {
        byte[] bArr;
        Vector vector = new Vector();
        byte[] bArrStr2byte = Util.str2byte(str, UTF8);
        int length = bArrStr2byte.length - 1;
        while (length >= 0) {
            byte b11 = bArrStr2byte[length];
            if (b11 == 42 || b11 == 63) {
                if (fs_is_bs || length <= 0 || bArrStr2byte[length - 1] != 92 || length - 1 <= 0 || bArrStr2byte[length - 1] != 92) {
                    break;
                }
                length--;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        while (length >= 0) {
            byte b12 = bArrStr2byte[length];
            if (b12 == file_separatorc || (fs_is_bs && b12 == 47)) {
                break;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        if (length == 0) {
            bArr = new byte[]{(byte) file_separatorc};
        } else {
            bArr = new byte[length];
            System.arraycopy(bArrStr2byte, 0, bArr, 0, length);
        }
        int length2 = (bArrStr2byte.length - length) - 1;
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArrStr2byte, length + 1, bArr2, 0, length2);
        try {
            String[] list = new File(Util.byte2str(bArr, UTF8)).list();
            String str2 = Util.byte2str(bArr) + file_separator;
            for (int i11 = 0; i11 < list.length; i11++) {
                if (Util.glob(bArr2, Util.str2byte(list[i11], UTF8))) {
                    vector.addElement(str2 + list[i11]);
                }
            }
        } catch (Exception unused) {
        }
        return vector;
    }

    private Vector glob_remote(String str) throws Exception {
        byte[] bArrStr2byte;
        String strByte2str;
        Vector vector = new Vector();
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            vector.addElement(Util.unquote(str));
            return vector;
        }
        int i11 = 0;
        String strSubstring = str.substring(0, iLastIndexOf == 0 ? 1 : iLastIndexOf);
        String strSubstring2 = str.substring(iLastIndexOf + 1);
        String strUnquote = Util.unquote(strSubstring);
        byte[][] bArr = new byte[1][];
        if (!isPattern(strSubstring2, bArr)) {
            if (!strUnquote.equals(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                strUnquote = strUnquote + MqttTopic.TOPIC_LEVEL_SEPARATOR;
            }
            vector.addElement(strUnquote + Util.unquote(strSubstring2));
            return vector;
        }
        byte[] bArr2 = bArr[0];
        sendOPENDIR(Util.str2byte(strUnquote, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i12 = header.length;
        int i13 = header.type;
        fill(this.buf, i12);
        int i14 = 4;
        int i15 = 101;
        if (i13 != 101 && i13 != 102) {
            throw new SftpException(4, "");
        }
        if (i13 == 101) {
            throwStatusError(this.buf, this.buf.getInt());
        }
        byte[] string = this.buf.getString();
        String str2 = null;
        while (true) {
            sendREADDIR(string);
            header = header(this.buf, header);
            int i16 = header.length;
            int i17 = header.type;
            if (i17 != i15 && i17 != 104) {
                throw new SftpException(i14, "");
            }
            if (i17 == i15) {
                fill(this.buf, i16);
                if (_sendCLOSE(string, header)) {
                    return vector;
                }
                return null;
            }
            this.buf.rewind();
            fill(this.buf.buffer, i11, i14);
            int i18 = i16 - 4;
            this.buf.reset();
            for (int i19 = this.buf.getInt(); i19 > 0; i19--) {
                if (i18 > 0) {
                    this.buf.shift();
                    Buffer buffer = this.buf;
                    byte[] bArr3 = buffer.buffer;
                    int length = bArr3.length;
                    int i21 = buffer.index;
                    int i22 = this.io_in.read(bArr3, i21, length > i21 + i18 ? i18 : bArr3.length - i21);
                    if (i22 <= 0) {
                        break;
                    }
                    this.buf.index += i22;
                    i18 -= i22;
                }
                byte[] string2 = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
                if (this.fEncoding_is_utf8) {
                    bArrStr2byte = string2;
                    strByte2str = null;
                } else {
                    strByte2str = Util.byte2str(string2, this.fEncoding);
                    bArrStr2byte = Util.str2byte(strByte2str, UTF8);
                }
                if (Util.glob(bArr2, bArrStr2byte)) {
                    if (strByte2str == null) {
                        strByte2str = Util.byte2str(string2, this.fEncoding);
                    }
                    if (str2 == null) {
                        str2 = strUnquote.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR) ? strUnquote : strUnquote + MqttTopic.TOPIC_LEVEL_SEPARATOR;
                    }
                    vector.addElement(str2 + strByte2str);
                }
            }
            i11 = 0;
            i14 = 4;
            i15 = 101;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Header header(Buffer buffer, Header header) throws IOException {
        buffer.rewind();
        fill(buffer.buffer, 0, 9);
        header.length = buffer.getInt() - 5;
        header.type = buffer.getByte() & 255;
        header.rid = buffer.getInt();
        return header;
    }

    private static boolean isLocalAbsolutePath(String str) {
        return new File(str).isAbsolute();
    }

    private boolean isPattern(byte[] bArr) {
        int i11;
        int length = bArr.length;
        int i12 = 0;
        while (i12 < length) {
            byte b11 = bArr[i12];
            if (b11 == 42 || b11 == 63) {
                return true;
            }
            if (b11 == 92 && (i11 = i12 + 1) < length) {
                i12 = i11;
            }
            i12++;
        }
        return false;
    }

    private boolean isRemoteDir(String str) {
        try {
            sendSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 105) {
                return false;
            }
            return SftpATTRS.getATTR(this.buf).isDir();
        } catch (Exception unused) {
            return false;
        }
    }

    private String isUnique(String str) throws Exception {
        Vector vectorGlob_remote = glob_remote(str);
        if (vectorGlob_remote.size() == 1) {
            return (String) vectorGlob_remote.elementAt(0);
        }
        throw new SftpException(4, str + " is not unique: " + vectorGlob_remote.toString());
    }

    private String localAbsolutePath(String str) {
        if (isLocalAbsolutePath(str)) {
            return str;
        }
        String str2 = this.lcwd;
        String str3 = file_separator;
        if (str2.endsWith(str3)) {
            return this.lcwd + str;
        }
        return this.lcwd + str3 + str;
    }

    private void putHEAD(Buffer buffer, byte b11, int i11) throws Exception {
        buffer.putByte((byte) 94);
        buffer.putInt(this.recipient);
        buffer.putInt(i11 + 4);
        buffer.putInt(i11);
        buffer.putByte(b11);
    }

    private void read(byte[] bArr, int i11, int i12) throws SftpException, IOException {
        while (i12 > 0) {
            int i13 = this.io_in.read(bArr, i11, i12);
            if (i13 <= 0) {
                throw new SftpException(4, "");
            }
            i11 += i13;
            i12 -= i13;
        }
    }

    private String remoteAbsolutePath(String str) throws SftpException {
        if (str.charAt(0) == '/') {
            return str;
        }
        String cwd = getCwd();
        if (cwd.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
            return cwd + str;
        }
        return cwd + MqttTopic.TOPIC_LEVEL_SEPARATOR + str;
    }

    private void sendCLOSE(byte[] bArr) throws Exception {
        sendPacketPath((byte) 4, bArr);
    }

    private void sendFSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 8, bArr);
    }

    private void sendHARDLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 0, bArr, bArr2, "hardlink@openssh.com");
    }

    private void sendINIT() throws Exception {
        this.packet.reset();
        putHEAD((byte) 1, 5);
        this.buf.putInt(3);
        getSession().write(this.packet, this, 9);
    }

    private void sendLSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 7, bArr);
    }

    private void sendMKDIR(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD((byte) 14, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4));
        Buffer buffer = this.buf;
        int i11 = this.seq;
        this.seq = i11 + 1;
        buffer.putInt(i11);
        this.buf.putString(bArr);
        if (sftpATTRS != null) {
            sftpATTRS.dump(this.buf);
        } else {
            this.buf.putInt(0);
        }
        getSession().write(this.packet, this, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4) + 4);
    }

    private void sendOPEN(byte[] bArr, int i11) throws Exception {
        this.packet.reset();
        putHEAD((byte) 3, bArr.length + 17);
        Buffer buffer = this.buf;
        int i12 = this.seq;
        this.seq = i12 + 1;
        buffer.putInt(i12);
        this.buf.putString(bArr);
        this.buf.putInt(i11);
        this.buf.putInt(0);
        getSession().write(this.packet, this, bArr.length + 17 + 4);
    }

    private void sendOPENA(byte[] bArr) throws Exception {
        sendOPEN(bArr, 10);
    }

    private void sendOPENDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 11, bArr);
    }

    private void sendOPENR(byte[] bArr) throws Exception {
        sendOPEN(bArr, 1);
    }

    private void sendOPENW(byte[] bArr) throws Exception {
        sendOPEN(bArr, 26);
    }

    private void sendPacketPath(byte b11, byte[] bArr) throws Exception {
        sendPacketPath(b11, bArr, (String) null);
    }

    private void sendREAD(byte[] bArr, long j11, int i11) throws Exception {
        sendREAD(bArr, j11, i11, null);
    }

    private void sendREADDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 12, bArr);
    }

    private void sendREADLINK(byte[] bArr) throws Exception {
        sendPacketPath((byte) 19, bArr);
    }

    private void sendREALPATH(byte[] bArr) throws Exception {
        sendPacketPath((byte) 16, bArr);
    }

    private void sendREMOVE(byte[] bArr) throws Exception {
        sendPacketPath((byte) 13, bArr);
    }

    private void sendRENAME(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 18, bArr, bArr2, this.extension_posix_rename ? "posix-rename@openssh.com" : null);
    }

    private void sendRMDIR(byte[] bArr) throws Exception {
        sendPacketPath((byte) 15, bArr);
    }

    private void sendSETSTAT(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD((byte) 9, bArr.length + 9 + sftpATTRS.length());
        Buffer buffer = this.buf;
        int i11 = this.seq;
        this.seq = i11 + 1;
        buffer.putInt(i11);
        this.buf.putString(bArr);
        sftpATTRS.dump(this.buf);
        getSession().write(this.packet, this, bArr.length + 9 + sftpATTRS.length() + 4);
    }

    private void sendSTAT(byte[] bArr) throws Exception {
        sendPacketPath((byte) 17, bArr);
    }

    private void sendSTATVFS(byte[] bArr) throws Exception {
        sendPacketPath((byte) 0, bArr, "statvfs@openssh.com");
    }

    private void sendSYMLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 20, bArr, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int sendWRITE(byte[] bArr, long j11, byte[] bArr2, int i11, int i12) throws Exception {
        this.opacket.reset();
        Buffer buffer = this.obuf;
        byte[] bArr3 = buffer.buffer;
        int length = bArr3.length;
        int i13 = buffer.index;
        if (length < i13 + 13 + 21 + bArr.length + i12 + 128) {
            i12 = bArr3.length - ((((i13 + 13) + 21) + bArr.length) + 128);
        }
        putHEAD(buffer, (byte) 6, bArr.length + 21 + i12);
        Buffer buffer2 = this.obuf;
        int i14 = this.seq;
        this.seq = i14 + 1;
        buffer2.putInt(i14);
        this.obuf.putString(bArr);
        this.obuf.putLong(j11);
        Buffer buffer3 = this.obuf;
        if (buffer3.buffer != bArr2) {
            buffer3.putString(bArr2, i11, i12);
        } else {
            buffer3.putInt(i12);
            this.obuf.skip(i12);
        }
        getSession().write(this.opacket, this, bArr.length + 21 + i12 + 4);
        return i12;
    }

    private void setCwd(String str) {
        this.cwd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skip(long j11) throws IOException {
        while (j11 > 0) {
            long jSkip = this.io_in.skip(j11);
            if (jSkip <= 0) {
                return;
            } else {
                j11 -= jSkip;
            }
        }
    }

    private void throwStatusError(Buffer buffer, int i11) throws SftpException {
        if (this.server_version >= 3 && buffer.getLength() >= 4) {
            throw new SftpException(i11, Util.byte2str(buffer.getString(), UTF8));
        }
        throw new SftpException(i11, "Failure");
    }

    public void _put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i11) throws SftpException {
        long size;
        int i12;
        InputStream inputStream2 = inputStream;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            byte[] bArrStr2byte = Util.str2byte(str, this.fEncoding);
            int i13 = 1;
            if (i11 == 1 || i11 == 2) {
                try {
                    size = _stat(bArrStr2byte).getSize();
                } catch (Exception unused) {
                    size = 0;
                }
            } else {
                size = 0;
            }
            if (i11 == 1 && size > 0 && inputStream2.skip(size) < size) {
                throw new SftpException(4, "failed to resume for " + str);
            }
            if (i11 == 0) {
                sendOPENW(bArrStr2byte);
            } else {
                sendOPENA(bArrStr2byte);
            }
            Header header = header(this.buf, new Header());
            int i14 = header.length;
            int i15 = header.type;
            fill(this.buf, i14);
            if (i15 != 101 && i15 != 102) {
                throw new SftpException(4, "invalid type=" + i15);
            }
            if (i15 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            long j11 = (i11 == 1 || i11 == 2) ? 0 + size : 0L;
            int i16 = this.seq;
            byte[] bArr = this.obuf.buffer;
            int length = string.length + 39;
            int length2 = (bArr.length - length) - 128;
            int size2 = this.f9665rq.size();
            long j12 = j11;
            int i17 = 0;
            while (true) {
                int i18 = length2;
                int i19 = length;
                int i21 = 0;
                do {
                    i12 = inputStream2.read(bArr, i19, i18);
                    if (i12 > 0) {
                        i19 += i12;
                        i18 -= i12;
                        i21 += i12;
                    }
                    if (i18 <= 0) {
                        break;
                    }
                } while (i12 > 0);
                if (i21 > 0) {
                    int length3 = length2;
                    int iSendWRITE = i21;
                    int i22 = i17;
                    byte[] bArr2 = bArr;
                    int i23 = i22;
                    while (iSendWRITE > 0) {
                        int i24 = this.seq;
                        if (i24 - 1 == i16 || (i24 - i16) - i23 >= size2) {
                            while ((this.seq - i16) - i23 >= size2 && checkStatus(this.ackid, header)) {
                                int i25 = this.ackid[0];
                                if (i16 > i25 || i25 > this.seq - i13) {
                                    if (i25 != this.seq) {
                                        throw new SftpException(4, "ack error: startid=" + i16 + " seq=" + this.seq + " _ackid=" + i25);
                                    }
                                    System.err.println("ack error: startid=" + i16 + " seq=" + this.seq + " _ackid=" + i25);
                                }
                                i23++;
                                i13 = 1;
                            }
                        }
                        int i26 = i23;
                        byte[] bArr3 = bArr2;
                        int i27 = i21;
                        int i28 = size2;
                        iSendWRITE -= sendWRITE(string, j12, bArr3, 0, iSendWRITE);
                        bArr2 = this.obuf.buffer;
                        if (bArr3 != bArr2) {
                            length3 = (bArr2.length - length) - 128;
                            i23 = i26;
                            i21 = i27;
                            size2 = i28;
                        } else {
                            i23 = i26;
                            i21 = i27;
                            size2 = i28;
                            bArr2 = bArr3;
                        }
                        i13 = 1;
                    }
                    byte[] bArr4 = bArr2;
                    int i29 = size2;
                    long j13 = i21;
                    j12 += j13;
                    if (sftpProgressMonitor != null && !sftpProgressMonitor.count(j13)) {
                        i17 = i23;
                        break;
                    }
                    inputStream2 = inputStream;
                    i17 = i23;
                    size2 = i29;
                    bArr = bArr4;
                    length2 = length3;
                    i13 = 1;
                } else {
                    break;
                }
            }
            int i31 = this.seq - i16;
            while (i31 > i17 && checkStatus(null, header)) {
                i17++;
            }
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            _sendCLOSE(string, header);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, e11.toString(), e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void cd(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArr_realpath = _realpath(strIsUnique);
            SftpATTRS sftpATTRS_stat = _stat(bArr_realpath);
            if ((sftpATTRS_stat.getFlags() & 4) == 0) {
                throw new SftpException(4, "Can't change directory: " + strIsUnique);
            }
            if (sftpATTRS_stat.isDir()) {
                setCwd(Util.byte2str(bArr_realpath, this.fEncoding));
                return;
            }
            throw new SftpException(4, "Can't change directory: " + strIsUnique);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void chgrp(int i11, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i12 = 0; i12 < size; i12++) {
                String str2 = (String) vectorGlob_remote.elementAt(i12);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(sftpATTRS_stat.uid, i11);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void chmod(int i11, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i12 = 0; i12 < size; i12++) {
                String str2 = (String) vectorGlob_remote.elementAt(i12);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setPERMISSIONS(i11);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void chown(int i11, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i12 = 0; i12 < size; i12++) {
                String str2 = (String) vectorGlob_remote.elementAt(i12);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(i11, sftpATTRS_stat.gid);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    @Override // com.jcraft.jsch.Channel
    public void disconnect() {
        super.disconnect();
    }

    public void exit() {
        disconnect();
    }

    public void get(String str, String str2) throws Throwable {
        get(str, str2, null, 0);
    }

    public int getBulkRequests() {
        return this.f9665rq.size();
    }

    public String getExtension(String str) {
        Hashtable hashtable = this.extensions;
        if (hashtable == null) {
            return null;
        }
        return (String) hashtable.get(str);
    }

    public String getHome() throws SftpException {
        if (this.home == null) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                this.home = Util.byte2str(_realpath(""), this.fEncoding);
            } catch (Exception e11) {
                if (e11 instanceof SftpException) {
                    throw ((SftpException) e11);
                }
                throw new SftpException(4, "", e11);
            }
        }
        return this.home;
    }

    public int getServerVersion() throws SftpException {
        if (isConnected()) {
            return this.server_version;
        }
        throw new SftpException(4, "The channel is not connected.");
    }

    public void hardlink(String str, String str2) throws SftpException {
        if (!this.extension_hardlink) {
            throw new SftpException(8, "hardlink@openssh.com is not supported");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            int i11 = 0;
            if (str.charAt(0) != '/') {
                String cwd = getCwd();
                int length = cwd.length();
                if (!cwd.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                    i11 = 1;
                }
                strIsUnique = strIsUnique.substring(length + i11);
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendHARDLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i12 = header.length;
            int i13 = header.type;
            fill(this.buf, i12);
            if (i13 != 101) {
                throw new SftpException(4, "");
            }
            int i14 = this.buf.getInt();
            if (i14 == 0) {
                return;
            }
            throwStatusError(this.buf, i14);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void lcd(String str) throws SftpException {
        String strLocalAbsolutePath = localAbsolutePath(str);
        if (!new File(strLocalAbsolutePath).isDirectory()) {
            throw new SftpException(2, "No such directory");
        }
        try {
            strLocalAbsolutePath = new File(strLocalAbsolutePath).getCanonicalPath();
        } catch (Exception unused) {
        }
        this.lcwd = strLocalAbsolutePath;
    }

    public String lpwd() {
        return this.lcwd;
    }

    public Vector ls(String str) throws SftpException {
        final Vector vector = new Vector();
        ls(str, new LsEntrySelector() { // from class: com.jcraft.jsch.ChannelSftp.3
            @Override // com.jcraft.jsch.ChannelSftp.LsEntrySelector
            public int select(LsEntry lsEntry) {
                vector.addElement(lsEntry);
                return 0;
            }
        });
        return vector;
    }

    public SftpATTRS lstat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _lstat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    public void mkdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendMKDIR(Util.str2byte(remoteAbsolutePath(str), this.fEncoding), null);
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 101) {
                throw new SftpException(4, "");
            }
            int i13 = this.buf.getInt();
            if (i13 == 0) {
                return;
            }
            throwStatusError(this.buf, i13);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void put(String str, String str2) throws Throwable {
        put(str, str2, (SftpProgressMonitor) null, 0);
    }

    public String pwd() throws SftpException {
        return getCwd();
    }

    public void quit() {
        disconnect();
    }

    public String readlink(String str) throws SftpException {
        try {
            if (this.server_version < 3) {
                throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
            }
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendREADLINK(Util.str2byte(isUnique(remoteAbsolutePath(str)), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 101 && i12 != 104) {
                throw new SftpException(4, "");
            }
            byte[] string = null;
            if (i12 != 104) {
                throwStatusError(this.buf, this.buf.getInt());
                return null;
            }
            int i13 = this.buf.getInt();
            for (int i14 = 0; i14 < i13; i14++) {
                string = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
            }
            return Util.byte2str(string, this.fEncoding);
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    public String realpath(String str) throws SftpException {
        try {
            return Util.byte2str(_realpath(remoteAbsolutePath(str)), this.fEncoding);
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    public void rename(String str, String str2) throws SftpException {
        String strUnquote;
        if (this.server_version < 2) {
            throw new SftpException(8, "The remote sshd is too old to support rename operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath2);
            int size = vectorGlob_remote.size();
            if (size >= 2) {
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            if (size == 1) {
                strUnquote = (String) vectorGlob_remote.elementAt(0);
            } else {
                if (isPattern(strRemoteAbsolutePath2)) {
                    throw new SftpException(4, strRemoteAbsolutePath2);
                }
                strUnquote = Util.unquote(strRemoteAbsolutePath2);
            }
            sendRENAME(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(strUnquote, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 101) {
                throw new SftpException(4, "");
            }
            int i13 = this.buf.getInt();
            if (i13 == 0) {
                return;
            }
            throwStatusError(this.buf, i13);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void rm(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i11 = 0; i11 < size; i11++) {
                sendREMOVE(Util.str2byte((String) vectorGlob_remote.elementAt(i11), this.fEncoding));
                header = header(this.buf, header);
                int i12 = header.length;
                int i13 = header.type;
                fill(this.buf, i12);
                if (i13 != 101) {
                    throw new SftpException(4, "");
                }
                int i14 = this.buf.getInt();
                if (i14 != 0) {
                    throwStatusError(this.buf, i14);
                }
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public void rmdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i11 = 0; i11 < size; i11++) {
                sendRMDIR(Util.str2byte((String) vectorGlob_remote.elementAt(i11), this.fEncoding));
                header = header(this.buf, header);
                int i12 = header.length;
                int i13 = header.type;
                fill(this.buf, i12);
                if (i13 != 101) {
                    throw new SftpException(4, "");
                }
                int i14 = this.buf.getInt();
                if (i14 != 0) {
                    throwStatusError(this.buf, i14);
                }
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession, com.jcraft.jsch.Channel, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setAgentForwarding(boolean z11) {
        super.setAgentForwarding(z11);
    }

    public void setBulkRequests(int i11) throws JSchException {
        if (i11 > 0) {
            this.f9665rq = new RequestQueue(i11);
            return;
        }
        throw new JSchException("setBulkRequests: " + i11 + " must be greater than 0.");
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(String str, String str2) {
        super.setEnv(str, str2);
    }

    public void setFilenameEncoding(String str) throws SftpException {
        int serverVersion = getServerVersion();
        if (3 <= serverVersion && serverVersion <= 5 && !str.equals(UTF8)) {
            throw new SftpException(4, "The encoding can not be changed for this sftp server.");
        }
        if (str.equals(UTF8)) {
            str = UTF8;
        }
        this.fEncoding = str;
        this.fEncoding_is_utf8 = str.equals(UTF8);
    }

    public void setMtime(String str, int i11) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i12 = 0; i12 < size; i12++) {
                String str2 = (String) vectorGlob_remote.elementAt(i12);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setACMODTIME(sftpATTRS_stat.getATime(), i11);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPty(boolean z11) {
        super.setPty(z11);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtySize(int i11, int i12, int i13, int i14) {
        super.setPtySize(i11, i12, i13, i14);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str) {
        super.setPtyType(str);
    }

    public void setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i11 = 0; i11 < size; i11++) {
                _setStat((String) vectorGlob_remote.elementAt(i11), sftpATTRS);
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setTerminalMode(byte[] bArr) {
        super.setTerminalMode(bArr);
    }

    @Override // com.jcraft.jsch.ChannelSession, com.jcraft.jsch.Channel
    public /* bridge */ /* synthetic */ void setXForwarding(boolean z11) {
        super.setXForwarding(z11);
    }

    @Override // com.jcraft.jsch.Channel
    public void start() throws JSchException {
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream();
            this.f9663io.setOutputStream(pipedOutputStream);
            this.f9663io.setInputStream(new Channel.MyPipedInputStream(pipedOutputStream, this.rmpsize));
            InputStream inputStream = this.f9663io.f9680in;
            this.io_in = inputStream;
            if (inputStream == null) {
                throw new JSchException("channel is down");
            }
            new RequestSftp().request(getSession(), this);
            this.buf = new Buffer(this.lmpsize);
            this.packet = new Packet(this.buf);
            this.obuf = new Buffer(this.rmpsize);
            this.opacket = new Packet(this.obuf);
            sendINIT();
            Header header = header(this.buf, new Header());
            int length = header.length;
            if (length > 262144) {
                throw new SftpException(4, "Received message is too long: " + length);
            }
            this.server_version = header.rid;
            this.extensions = new Hashtable();
            if (length > 0) {
                fill(this.buf, length);
                while (length > 0) {
                    byte[] string = this.buf.getString();
                    int length2 = length - (string.length + 4);
                    byte[] string2 = this.buf.getString();
                    length = length2 - (string2.length + 4);
                    this.extensions.put(Util.byte2str(string), Util.byte2str(string2));
                }
            }
            if (this.extensions.get("posix-rename@openssh.com") != null && this.extensions.get("posix-rename@openssh.com").equals("1")) {
                this.extension_posix_rename = true;
            }
            if (this.extensions.get("statvfs@openssh.com") != null && this.extensions.get("statvfs@openssh.com").equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                this.extension_statvfs = true;
            }
            if (this.extensions.get("hardlink@openssh.com") != null && this.extensions.get("hardlink@openssh.com").equals("1")) {
                this.extension_hardlink = true;
            }
            this.lcwd = new File(".").getCanonicalPath();
        } catch (Exception e11) {
            if (!(e11 instanceof JSchException)) {
                throw new JSchException(e11.toString(), e11);
            }
            throw ((JSchException) e11);
        }
    }

    public SftpATTRS stat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _stat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    public SftpStatVFS statVFS(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _statVFS(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e11) {
            if (e11 instanceof SftpException) {
                throw ((SftpException) e11);
            }
            throw new SftpException(4, "", e11);
        }
    }

    public void symlink(String str, String str2) throws SftpException {
        if (this.server_version < 3) {
            throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            int i11 = 0;
            if (str.charAt(0) != '/') {
                String cwd = getCwd();
                int length = cwd.length();
                if (!cwd.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                    i11 = 1;
                }
                strIsUnique = strIsUnique.substring(length + i11);
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendSYMLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i12 = header.length;
            int i13 = header.type;
            fill(this.buf, i12);
            if (i13 != 101) {
                throw new SftpException(4, "");
            }
            int i14 = this.buf.getInt();
            if (i14 == 0) {
                return;
            }
            throwStatusError(this.buf, i14);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public String version() {
        return this.version;
    }

    private void sendPacketPath(byte b11, byte[] bArr, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 9;
        if (str == null) {
            putHEAD(b11, length);
            Buffer buffer = this.buf;
            int i11 = this.seq;
            this.seq = i11 + 1;
            buffer.putInt(i11);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i12 = this.seq;
            this.seq = i12 + 1;
            buffer2.putInt(i12);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        getSession().write(this.packet, this, length + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendREAD(byte[] bArr, long j11, int i11, RequestQueue requestQueue) throws Exception {
        this.packet.reset();
        putHEAD((byte) 5, bArr.length + 21);
        Buffer buffer = this.buf;
        int i12 = this.seq;
        this.seq = i12 + 1;
        buffer.putInt(i12);
        this.buf.putString(bArr);
        this.buf.putLong(j11);
        this.buf.putInt(i11);
        getSession().write(this.packet, this, bArr.length + 21 + 4);
        if (requestQueue != null) {
            requestQueue.add(this.seq - 1, j11, i11);
        }
    }

    public void get(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws Throwable {
        get(str, str2, sftpProgressMonitor, 0);
    }

    public void put(String str, String str2, int i11) throws Throwable {
        put(str, str2, (SftpProgressMonitor) null, i11);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(Hashtable hashtable) {
        super.setEnv(hashtable);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str, int i11, int i12, int i13, int i14) {
        super.setPtyType(str, i11, i12, i13, i14);
    }

    private boolean isPattern(String str, byte[][] bArr) {
        byte[] bArrStr2byte = Util.str2byte(str, UTF8);
        if (bArr != null) {
            bArr[0] = bArrStr2byte;
        }
        return isPattern(bArrStr2byte);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0194 A[Catch: Exception -> 0x0198, TryCatch #3 {Exception -> 0x0198, blocks: (B:40:0x00f8, B:42:0x0100, B:46:0x010f, B:47:0x0126, B:49:0x0129, B:51:0x0141, B:53:0x0150, B:59:0x017f, B:65:0x0194, B:66:0x0197), top: B:104:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void get(java.lang.String r26, java.lang.String r27, com.jcraft.jsch.SftpProgressMonitor r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.get(java.lang.String, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws Throwable {
        put(str, str2, sftpProgressMonitor, 0);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(byte[] bArr, byte[] bArr2) {
        super.setEnv(bArr, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fill(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = i11;
        while (i12 > 0) {
            int i14 = this.io_in.read(bArr, i13, i12);
            if (i14 <= 0) {
                throw new IOException("inputstream is closed");
            }
            i13 += i14;
            i12 -= i14;
        }
        return i13 - i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ls(java.lang.String r18, com.jcraft.jsch.ChannelSftp.LsEntrySelector r19) throws com.jcraft.jsch.SftpException {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.ls(java.lang.String, com.jcraft.jsch.ChannelSftp$LsEntrySelector):void");
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor, int i11) throws Throwable {
        String str3;
        StringBuffer stringBuffer;
        String str4;
        String str5;
        int i12;
        String str6;
        StringBuffer stringBuffer2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        int iLastIndexOf;
        int i13 = 4;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strLocalAbsolutePath = localAbsolutePath(str);
            String strRemoteAbsolutePath = remoteAbsolutePath(str2);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String str7 = (String) vectorGlob_remote.elementAt(0);
            boolean zIsRemoteDir = isRemoteDir(str7);
            Vector vectorGlob_local = glob_local(strLocalAbsolutePath);
            int size2 = vectorGlob_local.size();
            if (zIsRemoteDir) {
                if (!str7.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                    str7 = str7 + MqttTopic.TOPIC_LEVEL_SEPARATOR;
                }
                stringBuffer = new StringBuffer(str7);
                str3 = str7;
            } else {
                if (size2 > 1) {
                    throw new SftpException(4, "Copying multiple files, but the destination is missing or a file.");
                }
                str3 = str7;
                stringBuffer = null;
            }
            int i14 = 0;
            while (i14 < size2) {
                String str8 = (String) vectorGlob_local.elementAt(i14);
                if (zIsRemoteDir) {
                    int iLastIndexOf2 = str8.lastIndexOf(file_separatorc);
                    if (fs_is_bs && (iLastIndexOf = str8.lastIndexOf(47)) != -1 && iLastIndexOf > iLastIndexOf2) {
                        iLastIndexOf2 = iLastIndexOf;
                    }
                    if (iLastIndexOf2 == -1) {
                        stringBuffer.append(str8);
                    } else {
                        stringBuffer.append(str8.substring(iLastIndexOf2 + 1));
                    }
                    String string = stringBuffer.toString();
                    stringBuffer.delete(str3.length(), string.length());
                    str4 = string;
                } else {
                    str4 = str3;
                }
                long size3 = 0;
                if (i11 == 1) {
                    try {
                        size3 = _stat(str4).getSize();
                    } catch (Exception unused) {
                    }
                    long length = new File(str8).length();
                    if (length < size3) {
                        throw new SftpException(i13, "failed to resume for " + str4);
                    }
                    if (length == size3) {
                        return;
                    }
                }
                long j11 = size3;
                if (sftpProgressMonitor != null) {
                    stringBuffer2 = stringBuffer;
                    str5 = str4;
                    i12 = i14;
                    str6 = str8;
                    sftpProgressMonitor.init(0, str8, str4, new File(str8).length());
                    if (i11 == 1) {
                        sftpProgressMonitor.count(j11);
                    }
                } else {
                    str5 = str4;
                    i12 = i14;
                    str6 = str8;
                    stringBuffer2 = stringBuffer;
                }
                try {
                    fileInputStream2 = new FileInputStream(str6);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
                try {
                    _put(fileInputStream2, str5, sftpProgressMonitor, i11);
                    fileInputStream2.close();
                    i14 = i12 + 1;
                    stringBuffer = stringBuffer2;
                    i13 = 4;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            }
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, e11.toString(), e11);
            }
            throw ((SftpException) e11);
        }
    }

    private boolean isPattern(String str) {
        return isPattern(str, null);
    }

    private void putHEAD(byte b11, int i11) throws Exception {
        putHEAD(this.buf, b11, i11);
    }

    private void sendPacketPath(byte b11, byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath(b11, bArr, bArr2, null);
    }

    private void sendPacketPath(byte b11, byte[] bArr, byte[] bArr2, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 13 + bArr2.length;
        if (str == null) {
            putHEAD(b11, length);
            Buffer buffer = this.buf;
            int i11 = this.seq;
            this.seq = i11 + 1;
            buffer.putInt(i11);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i12 = this.seq;
            this.seq = i12 + 1;
            buffer2.putInt(i12);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        this.buf.putString(bArr2);
        getSession().write(this.packet, this, length + 4);
    }

    private SftpATTRS _stat(String str) throws SftpException {
        return _stat(Util.str2byte(str, this.fEncoding));
    }

    private SftpStatVFS _statVFS(String str) throws SftpException {
        return _statVFS(Util.str2byte(str, this.fEncoding));
    }

    @Override // com.jcraft.jsch.Channel
    void init() {
    }

    public void put(InputStream inputStream, String str) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, 0);
    }

    public void put(InputStream inputStream, String str, int i11) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, i11);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(inputStream, str, sftpProgressMonitor, 0);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i11) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String str2 = (String) vectorGlob_remote.elementAt(0);
            if (sftpProgressMonitor != null) {
                try {
                    sftpProgressMonitor.init(0, "-", str2, -1L);
                } catch (Exception e11) {
                    e = e11;
                    str = str2;
                    if (e instanceof SftpException) {
                        SftpException sftpException = (SftpException) e;
                        if (sftpException.f9691id == 4 && isRemoteDir(str)) {
                            throw new SftpException(4, str + " is a directory");
                        }
                        throw sftpException;
                    }
                    throw new SftpException(4, e.toString(), e);
                }
            }
            _put(inputStream, str2, sftpProgressMonitor, i11);
        } catch (Exception e12) {
            e = e12;
        }
    }

    public void get(String str, OutputStream outputStream) throws SftpException {
        get(str, outputStream, null, 0, 0L);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, outputStream, sftpProgressMonitor, 0, 0L);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i11, long j11) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", _stat(strIsUnique).getSize());
                if (i11 == 1) {
                    sftpProgressMonitor.count(j11);
                }
            }
            _get(strIsUnique, outputStream, sftpProgressMonitor, i11, j11);
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public InputStream get(String str) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        return get(str, sftpProgressMonitor, 0L);
    }

    public InputStream get(String str, int i11) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    public OutputStream put(String str) throws SftpException {
        return put(str, (SftpProgressMonitor) null, 0);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, int i11) throws SftpException {
        return get(str, sftpProgressMonitor, 0L);
    }

    public OutputStream put(String str, int i11) throws SftpException {
        return put(str, (SftpProgressMonitor) null, i11);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, long j11) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
            SftpATTRS sftpATTRS_stat = _stat(bArrStr2byte);
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", sftpATTRS_stat.getSize());
            }
            sendOPENR(bArrStr2byte);
            Header header = header(this.buf, new Header());
            int i11 = header.length;
            int i12 = header.type;
            fill(this.buf, i11);
            if (i12 != 101 && i12 != 102) {
                throw new SftpException(4, "");
            }
            if (i12 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            this.f9665rq.init();
            return new InputStream(j11, sftpProgressMonitor, string) { // from class: com.jcraft.jsch.ChannelSftp.2
                Header header;
                long offset;
                long request_offset;
                final /* synthetic */ byte[] val$handle;
                final /* synthetic */ SftpProgressMonitor val$monitor;
                final /* synthetic */ long val$skip;
                boolean closed = false;
                int rest_length = 0;
                byte[] _data = new byte[1];
                byte[] rest_byte = new byte[1024];
                int request_max = 1;

                {
                    this.val$skip = j11;
                    this.val$monitor = sftpProgressMonitor;
                    this.val$handle = string;
                    this.offset = j11;
                    this.header = ChannelSftp.this.new Header();
                    this.request_offset = this.offset;
                }

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                    if (sftpProgressMonitor2 != null) {
                        sftpProgressMonitor2.end();
                    }
                    ChannelSftp.this.f9665rq.cancel(this.header, ChannelSftp.this.buf);
                    try {
                        ChannelSftp.this._sendCLOSE(this.val$handle, this.header);
                    } catch (Exception unused) {
                        throw new IOException("error");
                    }
                }

                @Override // java.io.InputStream
                public int read() throws IOException {
                    if (this.closed || read(this._data, 0, 1) == -1) {
                        return -1;
                    }
                    return this._data[0] & 255;
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr) throws IOException {
                    if (this.closed) {
                        return -1;
                    }
                    return read(bArr, 0, bArr.length);
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i13, int i14) throws IOException {
                    int length = i14;
                    if (this.closed) {
                        return -1;
                    }
                    bArr.getClass();
                    if (i13 < 0 || length < 0 || i13 + length > bArr.length) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i15 = 0;
                    if (length == 0) {
                        return 0;
                    }
                    int i16 = this.rest_length;
                    if (i16 <= 0) {
                        if (ChannelSftp.this.buf.buffer.length - 13 < length) {
                            length = ChannelSftp.this.buf.buffer.length - 13;
                        }
                        if (ChannelSftp.this.server_version == 0 && length > 1024) {
                            length = 1024;
                        }
                        ChannelSftp.this.f9665rq.count();
                        int length2 = ChannelSftp.this.server_version != 0 ? ChannelSftp.this.buf.buffer.length - 13 : 1024;
                        while (ChannelSftp.this.f9665rq.count() < this.request_max) {
                            try {
                                ChannelSftp channelSftp = ChannelSftp.this;
                                channelSftp.sendREAD(this.val$handle, this.request_offset, length2, channelSftp.f9665rq);
                                this.request_offset += (long) length2;
                            } catch (Exception unused) {
                                throw new IOException("error");
                            }
                        }
                        ChannelSftp channelSftp2 = ChannelSftp.this;
                        Header header2 = channelSftp2.header(channelSftp2.buf, this.header);
                        this.header = header2;
                        this.rest_length = header2.length;
                        int i17 = header2.type;
                        int i18 = header2.rid;
                        try {
                            RequestQueue.Request request = ChannelSftp.this.f9665rq.get(this.header.rid);
                            if (i17 != 101 && i17 != 103) {
                                throw new IOException("error");
                            }
                            if (i17 != 101) {
                                ChannelSftp.this.buf.rewind();
                                ChannelSftp channelSftp3 = ChannelSftp.this;
                                channelSftp3.fill(channelSftp3.buf.buffer, 0, 4);
                                int i19 = ChannelSftp.this.buf.getInt();
                                int i21 = this.rest_length - 4;
                                this.rest_length = i21;
                                int i22 = i21 - i19;
                                long j12 = i19;
                                this.offset += j12;
                                if (i19 <= 0) {
                                    return 0;
                                }
                                if (i19 <= length) {
                                    length = i19;
                                }
                                int i23 = ChannelSftp.this.io_in.read(bArr, i13, length);
                                if (i23 < 0) {
                                    return -1;
                                }
                                int i24 = i19 - i23;
                                this.rest_length = i24;
                                if (i24 > 0) {
                                    if (this.rest_byte.length < i24) {
                                        this.rest_byte = new byte[i24];
                                    }
                                    while (i24 > 0) {
                                        int i25 = ChannelSftp.this.io_in.read(this.rest_byte, i15, i24);
                                        if (i25 <= 0) {
                                            break;
                                        }
                                        i15 += i25;
                                        i24 -= i25;
                                    }
                                }
                                if (i22 > 0) {
                                    ChannelSftp.this.io_in.skip(i22);
                                }
                                if (j12 < request.length) {
                                    ChannelSftp.this.f9665rq.cancel(this.header, ChannelSftp.this.buf);
                                    try {
                                        ChannelSftp channelSftp4 = ChannelSftp.this;
                                        channelSftp4.sendREAD(this.val$handle, request.offset + j12, (int) (request.length - j12), channelSftp4.f9665rq);
                                        this.request_offset = request.offset + request.length;
                                    } catch (Exception unused2) {
                                        throw new IOException("error");
                                    }
                                }
                                if (this.request_max < ChannelSftp.this.f9665rq.size()) {
                                    this.request_max++;
                                }
                                SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                                if (sftpProgressMonitor2 == null || sftpProgressMonitor2.count(i23)) {
                                    return i23;
                                }
                                close();
                                return -1;
                            }
                            ChannelSftp channelSftp5 = ChannelSftp.this;
                            channelSftp5.fill(channelSftp5.buf, this.rest_length);
                            int i26 = ChannelSftp.this.buf.getInt();
                            this.rest_length = 0;
                            if (i26 == 1) {
                                close();
                                return -1;
                            }
                            throw new IOException("error");
                        } catch (RequestQueue.OutOfOrderException e11) {
                            this.request_offset = e11.offset;
                            skip(this.header.length);
                            ChannelSftp.this.f9665rq.cancel(this.header, ChannelSftp.this.buf);
                            return 0;
                        } catch (SftpException e12) {
                            throw new IOException("error: " + e12.toString());
                        }
                    }
                    if (i16 <= length) {
                        length = i16;
                    }
                    System.arraycopy(this.rest_byte, 0, bArr, i13, length);
                    int i27 = this.rest_length;
                    if (length != i27) {
                        byte[] bArr2 = this.rest_byte;
                        System.arraycopy(bArr2, length, bArr2, 0, i27 - length);
                    }
                    SftpProgressMonitor sftpProgressMonitor3 = this.val$monitor;
                    if (sftpProgressMonitor3 != null && !sftpProgressMonitor3.count(length)) {
                        close();
                        return -1;
                    }
                    this.rest_length -= length;
                    return length;
                }
            };
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }

    public OutputStream put(String str, SftpProgressMonitor sftpProgressMonitor, int i11) throws SftpException {
        return put(str, sftpProgressMonitor, i11, 0L);
    }

    public OutputStream put(String str, final SftpProgressMonitor sftpProgressMonitor, int i11, long j11) throws SftpException {
        long size;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (!isRemoteDir(strIsUnique)) {
                byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
                if (i11 == 1 || i11 == 2) {
                    try {
                        size = _stat(bArrStr2byte).getSize();
                    } catch (Exception unused) {
                        size = 0;
                    }
                } else {
                    size = 0;
                }
                long j12 = size;
                if (sftpProgressMonitor != null) {
                    sftpProgressMonitor.init(0, "-", strIsUnique, -1L);
                }
                if (i11 == 0) {
                    sendOPENW(bArrStr2byte);
                } else {
                    sendOPENA(bArrStr2byte);
                }
                Header header = header(this.buf, new Header());
                int i12 = header.length;
                int i13 = header.type;
                fill(this.buf, i12);
                if (i13 != 101 && i13 != 102) {
                    throw new SftpException(4, "");
                }
                if (i13 == 101) {
                    throwStatusError(this.buf, this.buf.getInt());
                }
                final byte[] string = this.buf.getString();
                final long[] jArr = {(i11 == 1 || i11 == 2) ? j11 + j12 : j11};
                return new OutputStream() { // from class: com.jcraft.jsch.ChannelSftp.1
                    private Header header;
                    private boolean init = true;
                    private boolean isClosed = false;
                    private int[] ackid = new int[1];
                    private int startid = 0;
                    private int _ackid = 0;
                    private int ackcount = 0;
                    private int writecount = 0;
                    byte[] _data = new byte[1];

                    {
                        this.header = ChannelSftp.this.new Header();
                    }

                    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        if (this.isClosed) {
                            return;
                        }
                        flush();
                        SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                        if (sftpProgressMonitor2 != null) {
                            sftpProgressMonitor2.end();
                        }
                        try {
                            ChannelSftp.this._sendCLOSE(string, this.header);
                            this.isClosed = true;
                        } catch (IOException e11) {
                            throw e11;
                        } catch (Exception e12) {
                            throw new IOException(e12.toString());
                        }
                    }

                    @Override // java.io.OutputStream, java.io.Flushable
                    public void flush() throws IOException {
                        if (this.isClosed) {
                            throw new IOException("stream already closed");
                        }
                        if (this.init) {
                            return;
                        }
                        while (this.writecount > this.ackcount && ChannelSftp.this.checkStatus(null, this.header)) {
                            try {
                                this.ackcount++;
                            } catch (SftpException e11) {
                                throw new IOException(e11.toString());
                            }
                        }
                    }

                    @Override // java.io.OutputStream
                    public void write(byte[] bArr) throws IOException {
                        write(bArr, 0, bArr.length);
                    }

                    @Override // java.io.OutputStream
                    public void write(byte[] bArr, int i14, int i15) throws IOException {
                        if (this.init) {
                            this.startid = ChannelSftp.this.seq;
                            this._ackid = ChannelSftp.this.seq;
                            this.init = false;
                        }
                        if (this.isClosed) {
                            throw new IOException("stream already closed");
                        }
                        int i16 = i15;
                        while (i16 > 0) {
                            try {
                                int iSendWRITE = ChannelSftp.this.sendWRITE(string, jArr[0], bArr, i14, i16);
                                this.writecount++;
                                long[] jArr2 = jArr;
                                jArr2[0] = jArr2[0] + ((long) iSendWRITE);
                                i14 += iSendWRITE;
                                i16 -= iSendWRITE;
                                if (ChannelSftp.this.seq - 1 == this.startid || ChannelSftp.this.io_in.available() >= 1024) {
                                    while (ChannelSftp.this.io_in.available() > 0 && ChannelSftp.this.checkStatus(this.ackid, this.header)) {
                                        int i17 = this.ackid[0];
                                        this._ackid = i17;
                                        if (this.startid > i17 || i17 > ChannelSftp.this.seq - 1) {
                                            throw new SftpException(4, "");
                                        }
                                        this.ackcount++;
                                    }
                                }
                            } catch (IOException e11) {
                                throw e11;
                            } catch (Exception e12) {
                                throw new IOException(e12.toString());
                            }
                        }
                        SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                        if (sftpProgressMonitor2 != null && !sftpProgressMonitor2.count(i15)) {
                            close();
                            throw new IOException("canceled");
                        }
                    }

                    @Override // java.io.OutputStream
                    public void write(int i14) throws IOException {
                        byte[] bArr = this._data;
                        bArr[0] = (byte) i14;
                        write(bArr, 0, 1);
                    }
                };
            }
            throw new SftpException(4, strIsUnique + " is a directory");
        } catch (Exception e11) {
            if (!(e11 instanceof SftpException)) {
                throw new SftpException(4, "", e11);
            }
            throw ((SftpException) e11);
        }
    }
}
