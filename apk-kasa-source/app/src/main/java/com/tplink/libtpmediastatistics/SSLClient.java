package com.tplink.libtpmediastatistics;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: loaded from: classes6.dex */
public class SSLClient {
    public static final String ACCEPT = "Accept";
    public static final String ACCEPT_CHARSET = "Accept-Charset";
    public static final String ACCEPT_ENCODING = "Accept-Encoding";
    public static final String ACCEPT_LANGUAGE = "Accept-Language";
    public static final String ACCEPT_RANGES = "Accept-Ranges";
    public static final String AUTHORIZATION = "Authorization";
    public static final String CACHE_CONTROL = "Cache-Control";
    public static final String CHUNKED = "chunked";
    public static final String COLON = ":";
    public static final String COMMA = ",";
    public static final String CONNECTION = "Connection";
    public static final String CONTENT_LENGTH = "Content-Length";
    public static final String CONTENT_M5 = "Content-MD5";
    public static final String CONTENT_RANGE = "Content-Range";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CONTENT_TYPE_APPLICATION_JSON = "application/json; charset=utf-8";
    public static final String COOKIE = "Cookie";
    public static final String DOUBLE_QUOTATION = "\"";
    public static final String EQUALS = "=";
    public static final String ESCAPE = "\\";
    public static final String FROM = "From";
    public static final String HTTPS_PREFIX = "https://";
    public static final String HTTP_GET = "GET";
    public static final String HTTP_HOST = "Host";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_PREFIX = "http://";
    public static final String HTTP_PUT = "PUT";
    public static final String HTTP_VERSION_1_1 = "HTTP/1.1";
    public static final String KEEP_ALIVE = "keep-alive";
    public static final String KEEP_RELAY = "Keep-Relay";
    public static final String KEY_EXCHANGE = "Key-Exchange";
    public static final String LOCATION = "Location";
    public static final String NEW_LINE = "\r\n";
    public static final String PRAGMA = "Pragma";
    public static final String RANGE = "Range";
    public static final int READ_BUFFER_SIZE = 524288;
    public static final int READ_SNAP_BUFFER_SIZE = 1024;
    public static final String REFERER = "Referer";
    public static final String SERVER_NAME = "/stat";
    public static final String THE_END = "\r\n\r\n";
    public static final String TRANSFER_ENCODING = "Transfer-Encoding";
    public static final String USER_AGENT = "User-Agent";
    public static final String WHITE_SPACE = " ";
    public static final int WRITE_STRING_BUFFER_SIZE = 1024;
    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";
    public static final String X_AUTHORIZATION = "X-Authorization";
    public static final String X_CLIENT_ID = "X-Client-Id";
    public static final String X_CLIENT_MODEL = "X-Client-Model";
    public static final String X_CLIENT_SESSION_ID = "X-Client-SessionID";
    public static final String X_CLIENT_UUID = "X-Client-UUID";
    public static final String X_DATA_RECEIVED = "X-Data-Received";
    public static final String X_DATA_SEQUENCE = "X-Data-Sequence";
    public static final String X_DATA_WINDOW_SIZE = "X-Data-Window-Size";
    public static final String X_DEBUG_INFO = "X-Debug-Info";
    public static final String X_IF_ENCRYPT = "X-If-Encrypt";
    public static final String X_NEED_RESPONSE = "X-Need-Response";
    public static final String X_SESSION_ID = "X-Session-Id";
    public static final String X_TOKEN = "X-Token";
    private String clientType;
    private String host;
    private InputStream inputStream;
    private String loginToken;
    private BufferedOutputStream outputStream;
    private int port;
    public int respondCode;
    private SSLSocket sslSocket = (SSLSocket) createSocketFactory().createSocket();
    private StringBuilder requestBuffer = new StringBuilder();
    private Map<String, String> contentHeaders = new HashMap();
    private String method = HTTP_POST;
    private byte[] readBuffer = new byte[1024];
    private byte[] respondRawBuffer = new byte[524288];
    private int respondRawLength = 0;

    public SSLClient(String host, int port) throws IOException {
        this.host = host;
        this.port = port;
    }

    private void addProperty(Map<String, String> property) {
        this.requestBuffer.append(getPropertyContent(property));
    }

    private void addRequestContent(String content) {
        this.requestBuffer.append(content);
    }

    private AssertionError assertionError(String message, Exception e11) {
        AssertionError assertionError = new AssertionError(message);
        try {
            assertionError.initCause(e11);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    private Map<String, String> getContentHeaders() throws IOException {
        HashMap map = new HashMap();
        if (!this.sslSocket.isClosed() && !this.sslSocket.isInputShutdown() && this.inputStream != null) {
            DataInputStream dataInputStream = new DataInputStream(this.inputStream);
            while (true) {
                String line = dataInputStream.readLine();
                if ("".equals(line) || line == null) {
                    break;
                }
                String[] strArrSplit = line.split(COLON, 2);
                if (strArrSplit.length >= 2) {
                    map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                }
            }
        }
        return map;
    }

    private int getHexValue(String s11) {
        try {
            return Integer.valueOf(s11, 16).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getIntegerValue(String s11) {
        try {
            return Integer.parseInt(s11.trim());
        } catch (Exception unused) {
            return 0;
        }
    }

    private String getPropertyContent(Map<String, String> property) {
        if (property == null || property.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : property.keySet()) {
            String str2 = property.get(str);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                sb2.append(str);
                sb2.append(COLON);
                sb2.append(WHITE_SPACE);
                sb2.append(str2);
                sb2.append(NEW_LINE);
            }
        }
        return sb2.toString();
    }

    private int handleMessageTitle(String message) {
        String[] strArrSplit = message.split(WHITE_SPACE, 3);
        if (strArrSplit == null || strArrSplit.length < 2) {
            return -1;
        }
        return getIntegerValue(strArrSplit[1]);
    }

    private KeyStore newEmptyKeyStore(char[] password) throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, password);
            return keyStore;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    private int parseRespondCode() throws IOException {
        return parseRespondCode(readTitleLine());
    }

    private String parseStreamRequestTitle(String ip2, int port) {
        return this.method.concat(" /stat HTTP/1.1\r\n").concat("Host: ").concat(ip2).concat(COLON).concat(String.valueOf(port)).concat(NEW_LINE);
    }

    private void preparePayload(String payload) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", "P2P-Midware/" + this.clientType);
        linkedHashMap.put("Connection", "keep-alive");
        linkedHashMap.put("Content-Type", CONTENT_TYPE_APPLICATION_JSON);
        linkedHashMap.put(X_TOKEN, this.loginToken);
        linkedHashMap.put("Content-Length", "" + String.valueOf(payload.getBytes("UTF-8").length));
        addRequestContent(parseStreamRequestTitle(this.host, this.port));
        addProperty(linkedHashMap);
        this.requestBuffer.append(NEW_LINE);
        StringBuilder sb2 = this.requestBuffer;
        sb2.append(payload);
        sb2.append(NEW_LINE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r8 <= 1024) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r3 = 1024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r8 <= 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r3 = r0.read(r7.readBuffer, 0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r3 >= 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        java.lang.System.arraycopy(r7.readBuffer, 0, r7.respondRawBuffer, r7.respondRawLength, r3);
        r7.respondRawLength += r3;
        r8 = r8 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if (r8 > 1024) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002b, code lost:
    
        r3 = 1024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0045 -> B:14:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void readContentRawData(int r8) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 524288(0x80000, float:7.34684E-40)
            if (r8 > r0) goto L49
            javax.net.ssl.SSLSocket r0 = r7.sslSocket
            if (r0 == 0) goto L48
            boolean r0 = r0.isClosed()
            if (r0 != 0) goto L48
            javax.net.ssl.SSLSocket r0 = r7.sslSocket
            boolean r0 = r0.isInputShutdown()
            if (r0 != 0) goto L48
            java.io.InputStream r0 = r7.inputStream
            if (r0 == 0) goto L48
            java.io.DataInputStream r0 = new java.io.DataInputStream
            java.io.InputStream r1 = r7.inputStream
            r0.<init>(r1)
            r1 = 0
            r7.respondRawLength = r1
            r2 = 1024(0x400, float:1.435E-42)
            if (r8 > r2) goto L2a
        L28:
            r3 = r8
            goto L2b
        L2a:
            r3 = r2
        L2b:
            if (r8 <= 0) goto L48
            byte[] r4 = r7.readBuffer
            int r3 = r0.read(r4, r1, r3)
            if (r3 >= 0) goto L36
            goto L48
        L36:
            byte[] r4 = r7.readBuffer
            byte[] r5 = r7.respondRawBuffer
            int r6 = r7.respondRawLength
            java.lang.System.arraycopy(r4, r1, r5, r6, r3)
            int r4 = r7.respondRawLength
            int r4 = r4 + r3
            r7.respondRawLength = r4
            int r8 = r8 - r3
            if (r8 > r2) goto L2a
            goto L28
        L48:
            return
        L49:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "respondRawBuffer length is not enough, contentLength: "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpmediastatistics.SSLClient.readContentRawData(int):void");
    }

    private String readTitleLine() throws IOException {
        SSLSocket sSLSocket = this.sslSocket;
        return (sSLSocket == null || sSLSocket.isClosed() || this.sslSocket.isInputShutdown() || this.inputStream == null) ? "" : new DataInputStream(this.inputStream).readLine();
    }

    private void request(String request) throws IOException {
        SSLSocket sSLSocket = this.sslSocket;
        if (sSLSocket == null || this.outputStream == null || sSLSocket.isInputShutdown() || this.sslSocket.isClosed()) {
            return;
        }
        this.outputStream.write(request.getBytes());
        this.outputStream.flush();
    }

    private SSLSocketFactory systemDefaultSslSocketFactory(X509TrustManager trustManager) {
        try {
            SSLContext sSLContext = Platform.get().getSSLContext();
            sSLContext.init(null, new TrustManager[]{trustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw assertionError("No System TLS", e11);
        }
    }

    private X509TrustManager systemDefaultTrustManager() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e11) {
            throw assertionError("No System TLS", e11);
        }
    }

    private X509TrustManager trustManagerForCertificates(InputStream... certificateFiles) throws GeneralSecurityException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        char[] charArray = "password".toCharArray();
        KeyStore keyStoreNewEmptyKeyStore = newEmptyKeyStore(charArray);
        for (InputStream inputStream : certificateFiles) {
            Collection<? extends Certificate> collectionGenerateCertificates = certificateFactory.generateCertificates(inputStream);
            if (collectionGenerateCertificates.isEmpty()) {
                throw new IllegalArgumentException("expected non-empty set of trusted certificates");
            }
            Iterator<? extends Certificate> it = collectionGenerateCertificates.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                keyStoreNewEmptyKeyStore.setCertificateEntry(Integer.toString(i11), it.next());
                i11++;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).init(keyStoreNewEmptyKeyStore, charArray);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStoreNewEmptyKeyStore);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
    }

    public SSLClient connect() throws IOException {
        SSLSocket sSLSocket = this.sslSocket;
        if (sSLSocket == null) {
            return this;
        }
        if (!sSLSocket.isConnected()) {
            this.sslSocket.connect(new InetSocketAddress(this.host, this.port), 15000);
            this.sslSocket.setSoTimeout(15000);
        }
        if (this.outputStream == null && !this.sslSocket.isOutputShutdown()) {
            this.outputStream = new BufferedOutputStream(this.sslSocket.getOutputStream());
        }
        if (this.inputStream == null && !this.sslSocket.isInputShutdown()) {
            this.inputStream = this.sslSocket.getInputStream();
        }
        return this;
    }

    public SSLSocketFactory createSocketFactory() {
        return defaultCertificates();
    }

    public SSLSocketFactory defaultCertificates() {
        return systemDefaultSslSocketFactory(systemDefaultTrustManager());
    }

    public HostnameVerifier defaultHostnameVerifier() {
        return OkHostnameVerifier.INSTANCE;
    }

    public void disconnect() {
        BufferedOutputStream bufferedOutputStream = this.outputStream;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
                this.outputStream = null;
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
                this.inputStream = null;
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        SSLSocket sSLSocket = this.sslSocket;
        if (sSLSocket != null) {
            try {
                sSLSocket.close();
                this.sslSocket = null;
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    public byte[] getRaw() {
        int i11 = this.respondRawLength;
        byte[] bArr = new byte[i11];
        System.arraycopy(this.respondRawBuffer, 0, bArr, 0, i11);
        this.respondRawLength = 0;
        return bArr;
    }

    public int getRespondCode() {
        return this.respondCode;
    }

    public Map<String, String> getRespondHeader() {
        return this.contentHeaders;
    }

    public boolean isSocketAvailable() {
        SSLSocket sSLSocket = this.sslSocket;
        return (sSLSocket == null || sSLSocket.isClosed()) ? false : true;
    }

    public void renewSocket() throws IOException {
        this.sslSocket = (SSLSocket) createSocketFactory().createSocket();
        BufferedOutputStream bufferedOutputStream = this.outputStream;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.close();
            this.outputStream = null;
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            inputStream.close();
            this.inputStream = null;
        }
    }

    public void sendPayload(String payload) throws IOException {
        int integerValue;
        if (TextUtils.isEmpty(payload)) {
            return;
        }
        preparePayload(payload);
        request(this.requestBuffer.toString());
        this.respondCode = parseRespondCode();
        this.contentHeaders.clear();
        if (this.respondCode != 0) {
            Map<String, String> contentHeaders = getContentHeaders();
            this.contentHeaders = contentHeaders;
            if (!(contentHeaders.containsKey("Transfer-Encoding") && "chunked".equals(this.contentHeaders.get("Transfer-Encoding"))) && this.contentHeaders.containsKey("Content-Length") && (integerValue = getIntegerValue(this.contentHeaders.get("Content-Length"))) > 0) {
                readContentRawData(integerValue);
            }
        }
    }

    public SSLSocketFactory setCertificates(InputStream... certificates) {
        if (certificates == null) {
            return null;
        }
        try {
            X509TrustManager x509TrustManagerTrustManagerForCertificates = trustManagerForCertificates(certificates);
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            sSLContext.init(null, new TrustManager[]{x509TrustManagerTrustManagerForCertificates}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw new RuntimeException(e11);
        }
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public HostnameVerifier setHostnameVerifier(final String verifier) {
        return new HostnameVerifier() { // from class: com.tplink.libtpmediastatistics.SSLClient.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String hostname, SSLSession session) {
                String peerHost = session.getPeerHost();
                try {
                    for (X509Certificate x509Certificate : (X509Certificate[]) session.getPeerCertificates()) {
                        for (String str : x509Certificate.getSubjectX500Principal().getName().split(SSLClient.COMMA)) {
                            if (str.startsWith("CN") && peerHost.equals(hostname) && str.contains(verifier)) {
                                return true;
                            }
                        }
                    }
                } catch (SSLPeerUnverifiedException e11) {
                    e11.printStackTrace();
                }
                return false;
            }
        };
    }

    public void setLoginToken(String loginToken) {
        this.loginToken = loginToken;
    }

    private int parseRespondCode(String message) throws IOException {
        if (message == null || message.equals("")) {
            return 0;
        }
        return handleMessageTitle(message);
    }
}
