package com.jcraft.jsch;

import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
class ChannelSession extends Channel {
    private static byte[] _session = Util.str2byte("session");
    protected boolean agent_forwarding = false;
    protected boolean xforwading = false;
    protected Hashtable env = null;
    protected boolean pty = false;
    protected String ttype = "vt100";
    protected int tcol = 80;
    protected int trow = 24;
    protected int twp = 640;
    protected int thp = 480;
    protected byte[] terminal_mode = null;

    ChannelSession() {
        this.type = _session;
        this.f9663io = new IO();
    }

    private Hashtable getEnv() {
        if (this.env == null) {
            this.env = new Hashtable();
        }
        return this.env;
    }

    private byte[] toByteArray(Object obj) {
        return obj instanceof String ? Util.str2byte((String) obj) : (byte[]) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        eof();
     */
    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r6 = this;
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            int r1 = r6.rmpsize
            r0.<init>(r1)
            com.jcraft.jsch.Packet r1 = new com.jcraft.jsch.Packet
            r1.<init>(r0)
        Lc:
            boolean r2 = r6.isConnected()     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L54
            java.lang.Thread r2 = r6.thread     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L54
            com.jcraft.jsch.IO r2 = r6.f9663io     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L54
            java.io.InputStream r2 = r2.f9680in     // Catch: java.lang.Exception -> L54
            if (r2 == 0) goto L54
            byte[] r3 = r0.buffer     // Catch: java.lang.Exception -> L54
            int r4 = r3.length     // Catch: java.lang.Exception -> L54
            r5 = 14
            int r4 = r4 - r5
            int r4 = r4 + (-128)
            int r2 = r2.read(r3, r5, r4)     // Catch: java.lang.Exception -> L54
            if (r2 != 0) goto L2d
            goto Lc
        L2d:
            r3 = -1
            if (r2 != r3) goto L34
            r6.eof()     // Catch: java.lang.Exception -> L54
            goto L54
        L34:
            boolean r3 = r6.close     // Catch: java.lang.Exception -> L54
            if (r3 == 0) goto L39
            goto L54
        L39:
            r1.reset()     // Catch: java.lang.Exception -> L54
            r3 = 94
            r0.putByte(r3)     // Catch: java.lang.Exception -> L54
            int r3 = r6.recipient     // Catch: java.lang.Exception -> L54
            r0.putInt(r3)     // Catch: java.lang.Exception -> L54
            r0.putInt(r2)     // Catch: java.lang.Exception -> L54
            r0.skip(r2)     // Catch: java.lang.Exception -> L54
            com.jcraft.jsch.Session r3 = r6.getSession()     // Catch: java.lang.Exception -> L54
            r3.write(r1, r6, r2)     // Catch: java.lang.Exception -> L54
            goto Lc
        L54:
            java.lang.Thread r0 = r6.thread
            if (r0 == 0) goto L61
            monitor-enter(r0)
            r0.notifyAll()     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            goto L61
        L5e:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5e
            throw r1
        L61:
            r0 = 0
            r6.thread = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSession.run():void");
    }

    protected void sendRequests() throws Exception {
        Session session = getSession();
        if (this.agent_forwarding) {
            new RequestAgentForwarding().request(session, this);
        }
        if (this.xforwading) {
            new RequestX11().request(session, this);
        }
        if (this.pty) {
            RequestPtyReq requestPtyReq = new RequestPtyReq();
            requestPtyReq.setTType(this.ttype);
            requestPtyReq.setTSize(this.tcol, this.trow, this.twp, this.thp);
            byte[] bArr = this.terminal_mode;
            if (bArr != null) {
                requestPtyReq.setTerminalMode(bArr);
            }
            requestPtyReq.request(session, this);
        }
        Hashtable hashtable = this.env;
        if (hashtable != null) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                Object objNextElement = enumerationKeys.nextElement();
                Object obj = this.env.get(objNextElement);
                RequestEnv requestEnv = new RequestEnv();
                requestEnv.setEnv(toByteArray(objNextElement), toByteArray(obj));
                requestEnv.request(session, this);
            }
        }
    }

    public void setAgentForwarding(boolean z11) {
        this.agent_forwarding = z11;
    }

    public void setEnv(Hashtable hashtable) {
        synchronized (this) {
            this.env = hashtable;
        }
    }

    public void setPty(boolean z11) {
        this.pty = z11;
    }

    public void setPtySize(int i11, int i12, int i13, int i14) {
        setPtyType(this.ttype, i11, i12, i13, i14);
        if (this.pty && isConnected()) {
            try {
                RequestWindowChange requestWindowChange = new RequestWindowChange();
                requestWindowChange.setSize(i11, i12, i13, i14);
                requestWindowChange.request(getSession(), this);
            } catch (Exception unused) {
            }
        }
    }

    public void setPtyType(String str) {
        setPtyType(str, 80, 24, 640, 480);
    }

    public void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }

    @Override // com.jcraft.jsch.Channel
    public void setXForwarding(boolean z11) {
        this.xforwading = z11;
    }

    public void setPtyType(String str, int i11, int i12, int i13, int i14) {
        this.ttype = str;
        this.tcol = i11;
        this.trow = i12;
        this.twp = i13;
        this.thp = i14;
    }

    public void setEnv(String str, String str2) {
        setEnv(Util.str2byte(str), Util.str2byte(str2));
    }

    public void setEnv(byte[] bArr, byte[] bArr2) {
        synchronized (this) {
            getEnv().put(bArr, bArr2);
        }
    }
}
