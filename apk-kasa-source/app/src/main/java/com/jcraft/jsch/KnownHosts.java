package com.jcraft.jsch;

import com.tplinkra.iot.events.EventConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class KnownHosts implements HostKeyRepository {
    private static final String _known_hosts = "known_hosts";
    private MAC hmacsha1;
    private JSch jsch;
    private String known_hosts = null;
    private Vector pool;
    private static final byte[] space = {32};

    /* JADX INFO: renamed from: cr, reason: collision with root package name */
    private static final byte[] f9684cr = Util.str2byte("\n");

    class HashedHostKey extends HostKey {
        private static final String HASH_DELIM = "|";
        private static final String HASH_MAGIC = "|1|";
        byte[] hash;
        private boolean hashed;
        byte[] salt;

        HashedHostKey(KnownHosts knownHosts, String str, byte[] bArr) throws JSchException {
            this(knownHosts, str, 0, bArr);
        }

        void hash() {
            if (this.hashed) {
                return;
            }
            MAC hmacsha1 = KnownHosts.this.getHMACSHA1();
            if (this.salt == null) {
                Random random = Session.random;
                synchronized (random) {
                    byte[] bArr = new byte[hmacsha1.getBlockSize()];
                    this.salt = bArr;
                    random.fill(bArr, 0, bArr.length);
                }
            }
            try {
                synchronized (hmacsha1) {
                    hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(this.host);
                    hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr2 = new byte[hmacsha1.getBlockSize()];
                    this.hash = bArr2;
                    hmacsha1.doFinal(bArr2, 0);
                }
            } catch (Exception unused) {
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(HASH_MAGIC);
            byte[] bArr3 = this.salt;
            sb2.append(Util.byte2str(Util.toBase64(bArr3, 0, bArr3.length)));
            sb2.append(HASH_DELIM);
            byte[] bArr4 = this.hash;
            sb2.append(Util.byte2str(Util.toBase64(bArr4, 0, bArr4.length)));
            this.host = sb2.toString();
            this.hashed = true;
        }

        boolean isHashed() {
            return this.hashed;
        }

        @Override // com.jcraft.jsch.HostKey
        boolean isMatched(String str) {
            boolean zArray_equals;
            if (!this.hashed) {
                return super.isMatched(str);
            }
            MAC hmacsha1 = KnownHosts.this.getHMACSHA1();
            try {
                synchronized (hmacsha1) {
                    hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(str);
                    hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr = new byte[hmacsha1.getBlockSize()];
                    hmacsha1.doFinal(bArr, 0);
                    zArray_equals = Util.array_equals(this.hash, bArr);
                }
                return zArray_equals;
            } catch (Exception e11) {
                System.out.println(e11);
                return false;
            }
        }

        HashedHostKey(KnownHosts knownHosts, String str, int i11, byte[] bArr) throws JSchException {
            this("", str, i11, bArr, null);
        }

        HashedHostKey(String str, String str2, int i11, byte[] bArr, String str3) throws JSchException {
            super(str, str2, i11, bArr, str3);
            this.hashed = false;
            this.salt = null;
            this.hash = null;
            if (!this.host.startsWith(HASH_MAGIC) || this.host.substring(3).indexOf(HASH_DELIM) <= 0) {
                return;
            }
            String strSubstring = this.host.substring(3);
            String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf(HASH_DELIM));
            String strSubstring3 = strSubstring.substring(strSubstring.indexOf(HASH_DELIM) + 1);
            this.salt = Util.fromBase64(Util.str2byte(strSubstring2), 0, strSubstring2.length());
            byte[] bArrFromBase64 = Util.fromBase64(Util.str2byte(strSubstring3), 0, strSubstring3.length());
            this.hash = bArrFromBase64;
            if (this.salt.length == 20 && bArrFromBase64.length == 20) {
                this.hashed = true;
            } else {
                this.salt = null;
                this.hash = null;
            }
        }
    }

    KnownHosts(JSch jSch) {
        this.pool = null;
        this.hmacsha1 = null;
        this.jsch = jSch;
        this.hmacsha1 = getHMACSHA1();
        this.pool = new Vector();
    }

    private void addInvalidLine(String str) throws JSchException {
        this.pool.addElement(new HostKey(str, 6, null));
    }

    private String deleteSubString(String str, String str2) {
        int length = str2.length();
        int length2 = str.length();
        int i11 = 0;
        while (i11 < length2) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                break;
            }
            if (str2.equals(str.substring(i11, iIndexOf))) {
                return str.substring(0, i11) + str.substring(iIndexOf + 1);
            }
            i11 = iIndexOf + 1;
        }
        if (str.endsWith(str2) && length2 - i11 == length) {
            return str.substring(0, length == length2 ? 0 : (length2 - length) - 1);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MAC getHMACSHA1() {
        if (this.hmacsha1 == null) {
            try {
                this.hmacsha1 = (MAC) Class.forName(JSch.getConfig("hmac-sha1")).newInstance();
            } catch (Exception e11) {
                System.err.println("hmacsha1: " + e11);
            }
        }
        return this.hmacsha1;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void add(HostKey hostKey, UserInfo userInfo) {
        boolean z11;
        int i11 = hostKey.type;
        String host = hostKey.getHost();
        synchronized (this.pool) {
            z11 = false;
            for (int i12 = 0; i12 < this.pool.size(); i12++) {
                ((HostKey) this.pool.elementAt(i12)).isMatched(host);
            }
        }
        this.pool.addElement(hostKey);
        String knownHostsRepositoryID = getKnownHostsRepositoryID();
        if (knownHostsRepositoryID != null) {
            File file = new File(Util.checkTilde(knownHostsRepositoryID));
            if (file.exists()) {
                z11 = true;
            } else if (userInfo != null) {
                boolean zPromptYesNo = userInfo.promptYesNo(knownHostsRepositoryID + " does not exist.\nAre you sure you want to create it?");
                File parentFile = file.getParentFile();
                if (zPromptYesNo && parentFile != null && !parentFile.exists()) {
                    zPromptYesNo = userInfo.promptYesNo("The parent directory " + parentFile + " does not exist.\nAre you sure you want to create it?");
                    if (zPromptYesNo) {
                        if (parentFile.mkdirs()) {
                            userInfo.showMessage(parentFile + " has been succesfully created.\nPlease check its access permission.");
                        } else {
                            userInfo.showMessage(parentFile + " has not been created.");
                            zPromptYesNo = false;
                        }
                    }
                }
                if (parentFile != null) {
                    z11 = zPromptYesNo;
                }
            }
            if (z11) {
                try {
                    sync(knownHostsRepositoryID);
                } catch (Exception e11) {
                    System.err.println("sync known_hosts: " + e11);
                }
            }
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public int check(String str, byte[] bArr) {
        if (str == null) {
            return 1;
        }
        try {
            HostKey hostKey = new HostKey(str, 0, bArr);
            synchronized (this.pool) {
                int i11 = 1;
                for (int i12 = 0; i12 < this.pool.size(); i12++) {
                    HostKey hostKey2 = (HostKey) this.pool.elementAt(i12);
                    if (hostKey2.isMatched(str) && hostKey2.type == hostKey.type) {
                        if (Util.array_equals(hostKey2.key, bArr)) {
                            return 0;
                        }
                        i11 = 2;
                    }
                }
                return (i11 == 1 && str.startsWith("[") && str.indexOf("]:") > 1) ? check(str.substring(1, str.indexOf("]:")), bArr) : i11;
            }
        } catch (JSchException unused) {
            return 1;
        }
    }

    HostKey createHashedHostKey(String str, byte[] bArr) throws JSchException {
        HashedHostKey hashedHostKey = new HashedHostKey(this, str, bArr);
        hashedHostKey.hash();
        return hashedHostKey;
    }

    void dump(OutputStream outputStream) throws IOException {
        try {
            synchronized (this.pool) {
                for (int i11 = 0; i11 < this.pool.size(); i11++) {
                    HostKey hostKey = (HostKey) this.pool.elementAt(i11);
                    String marker = hostKey.getMarker();
                    String host = hostKey.getHost();
                    String type = hostKey.getType();
                    String comment = hostKey.getComment();
                    if (type.equals(EventConstants.Device.NAME_UNKNOWN)) {
                        outputStream.write(Util.str2byte(host));
                        outputStream.write(f9684cr);
                    } else {
                        if (marker.length() != 0) {
                            outputStream.write(Util.str2byte(marker));
                            outputStream.write(space);
                        }
                        outputStream.write(Util.str2byte(host));
                        byte[] bArr = space;
                        outputStream.write(bArr);
                        outputStream.write(Util.str2byte(type));
                        outputStream.write(bArr);
                        outputStream.write(Util.str2byte(hostKey.getKey()));
                        if (comment != null) {
                            outputStream.write(bArr);
                            outputStream.write(Util.str2byte(comment));
                        }
                        outputStream.write(f9684cr);
                    }
                }
            }
        } catch (Exception e11) {
            System.err.println(e11);
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey() {
        return getHostKey(null, null);
    }

    String getKnownHostsFile() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public String getKnownHostsRepositoryID() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2) {
        remove(str, str2, null);
    }

    void setKnownHosts(String str) throws JSchException {
        try {
            this.known_hosts = str;
            setKnownHosts(new FileInputStream(Util.checkTilde(str)));
        } catch (FileNotFoundException unused) {
        }
    }

    protected void sync() throws IOException {
        String str = this.known_hosts;
        if (str != null) {
            sync(str);
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey(String str, String str2) {
        HostKey[] hostKeyArr;
        synchronized (this.pool) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.pool.size(); i11++) {
                HostKey hostKey = (HostKey) this.pool.elementAt(i11);
                if (hostKey.type != 6 && (str == null || (hostKey.isMatched(str) && (str2 == null || hostKey.getType().equals(str2))))) {
                    arrayList.add(hostKey);
                }
            }
            int size = arrayList.size();
            hostKeyArr = new HostKey[size];
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                hostKeyArr[i12] = (HostKey) arrayList.get(i12);
            }
            if (str != null && str.startsWith("[") && str.indexOf("]:") > 1) {
                HostKey[] hostKey2 = getHostKey(str.substring(1, str.indexOf("]:")), str2);
                if (hostKey2.length > 0) {
                    HostKey[] hostKeyArr2 = new HostKey[hostKey2.length + size];
                    System.arraycopy(hostKeyArr, 0, hostKeyArr2, 0, size);
                    System.arraycopy(hostKey2, 0, hostKeyArr2, size, hostKey2.length);
                    hostKeyArr = hostKeyArr2;
                }
            }
        }
        return hostKeyArr;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2, byte[] bArr) {
        boolean z11;
        synchronized (this.pool) {
            z11 = false;
            for (int i11 = 0; i11 < this.pool.size(); i11++) {
                HostKey hostKey = (HostKey) this.pool.elementAt(i11);
                if (str == null || (hostKey.isMatched(str) && (str2 == null || (hostKey.getType().equals(str2) && (bArr == null || Util.array_equals(bArr, hostKey.key)))))) {
                    String host = hostKey.getHost();
                    if (host.equals(str) || ((hostKey instanceof HashedHostKey) && ((HashedHostKey) hostKey).isHashed())) {
                        this.pool.removeElement(hostKey);
                    } else {
                        hostKey.host = deleteSubString(host, str);
                    }
                    z11 = true;
                }
            }
        }
        if (z11) {
            try {
                sync();
            } catch (Exception unused) {
            }
        }
    }

    protected synchronized void sync(String str) throws IOException {
        if (str == null) {
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(Util.checkTilde(str));
        dump(fileOutputStream);
        fileOutputStream.close();
    }

    void setKnownHosts(InputStream inputStream) throws JSchException {
        int iName2type;
        String string;
        String string2;
        this.pool.removeAllElements();
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    byte[] bArr2 = bArr;
                    int i11 = 0;
                    while (true) {
                        int i12 = inputStream.read();
                        iName2type = -1;
                        if (i12 == -1) {
                            if (i11 == 0) {
                                try {
                                    inputStream.close();
                                    return;
                                } catch (IOException e11) {
                                    throw new JSchException(e11.toString(), e11);
                                }
                            }
                        } else if (i12 != 13) {
                            if (i12 == 10) {
                                break;
                            }
                            if (bArr2.length <= i11) {
                                if (i11 > 10240) {
                                    break;
                                }
                                byte[] bArr3 = new byte[bArr2.length * 2];
                                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                bArr2 = bArr3;
                            }
                            int i13 = i11 + 1;
                            bArr2[i11] = (byte) i12;
                            i11 = i13;
                        }
                    }
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i11) {
                            break;
                        }
                        byte b11 = bArr2[i14];
                        if (b11 != 32 && b11 != 9) {
                            if (b11 == 35) {
                                addInvalidLine(Util.byte2str(bArr2, 0, i11));
                            }
                        }
                        i14++;
                    }
                    if (i14 >= i11) {
                        addInvalidLine(Util.byte2str(bArr2, 0, i11));
                    } else {
                        stringBuffer.setLength(0);
                        while (i14 < i11) {
                            int i15 = i14 + 1;
                            byte b12 = bArr2[i14];
                            if (b12 != 32 && b12 != 9) {
                                stringBuffer.append((char) b12);
                                i14 = i15;
                            }
                            i14 = i15;
                            break;
                        }
                        String string3 = stringBuffer.toString();
                        if (i14 < i11 && string3.length() != 0) {
                            while (i14 < i11) {
                                byte b13 = bArr2[i14];
                                if (b13 != 32 && b13 != 9) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                            if (string3.charAt(0) == '@') {
                                stringBuffer.setLength(0);
                                while (i14 < i11) {
                                    int i16 = i14 + 1;
                                    byte b14 = bArr2[i14];
                                    if (b14 != 32 && b14 != 9) {
                                        stringBuffer.append((char) b14);
                                        i14 = i16;
                                    }
                                    i14 = i16;
                                    break;
                                }
                                string = stringBuffer.toString();
                                if (i14 < i11 && string.length() != 0) {
                                    while (i14 < i11) {
                                        byte b15 = bArr2[i14];
                                        if (b15 != 32 && b15 != 9) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    }
                                }
                                addInvalidLine(Util.byte2str(bArr2, 0, i11));
                            } else {
                                string = string3;
                                string3 = "";
                            }
                            stringBuffer.setLength(0);
                            while (i14 < i11) {
                                int i17 = i14 + 1;
                                byte b16 = bArr2[i14];
                                if (b16 != 32 && b16 != 9) {
                                    stringBuffer.append((char) b16);
                                    i14 = i17;
                                }
                                i14 = i17;
                                break;
                            }
                            String string4 = stringBuffer.toString();
                            if (HostKey.name2type(string4) != 6) {
                                iName2type = HostKey.name2type(string4);
                            } else {
                                i14 = i11;
                            }
                            int i18 = iName2type;
                            if (i14 >= i11) {
                                addInvalidLine(Util.byte2str(bArr2, 0, i11));
                            } else {
                                while (i14 < i11) {
                                    byte b17 = bArr2[i14];
                                    if (b17 != 32 && b17 != 9) {
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                                stringBuffer.setLength(0);
                                while (i14 < i11) {
                                    int i19 = i14 + 1;
                                    byte b18 = bArr2[i14];
                                    if (b18 != 13) {
                                        if (b18 != 10 && b18 != 32 && b18 != 9) {
                                            stringBuffer.append((char) b18);
                                        }
                                        i14 = i19;
                                        break;
                                    }
                                    i14 = i19;
                                }
                                String string5 = stringBuffer.toString();
                                if (string5.length() == 0) {
                                    addInvalidLine(Util.byte2str(bArr2, 0, i11));
                                } else {
                                    while (i14 < i11) {
                                        byte b19 = bArr2[i14];
                                        if (b19 != 32 && b19 != 9) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    }
                                    if (i14 < i11) {
                                        stringBuffer.setLength(0);
                                        while (i14 < i11) {
                                            int i21 = i14 + 1;
                                            byte b21 = bArr2[i14];
                                            if (b21 != 13) {
                                                if (b21 == 10) {
                                                    break;
                                                } else {
                                                    stringBuffer.append((char) b21);
                                                }
                                            }
                                            i14 = i21;
                                        }
                                        string2 = stringBuffer.toString();
                                    } else {
                                        string2 = null;
                                    }
                                    this.pool.addElement(new HashedHostKey(string3, string, i18, Util.fromBase64(Util.str2byte(string5), 0, string5.length()), string2));
                                }
                            }
                        } else {
                            addInvalidLine(Util.byte2str(bArr2, 0, i11));
                        }
                    }
                    bArr = bArr2;
                }
            } catch (Exception e12) {
                if (!(e12 instanceof JSchException)) {
                    throw new JSchException(e12.toString(), e12);
                }
                throw ((JSchException) e12);
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
                throw th2;
            } catch (IOException e13) {
                throw new JSchException(e13.toString(), e13);
            }
        }
    }
}
