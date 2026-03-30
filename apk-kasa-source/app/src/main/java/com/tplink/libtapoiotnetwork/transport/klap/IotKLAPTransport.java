package com.tplink.libtapoiotnetwork.transport.klap;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: IotKLAPTransport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 f2\u00020\u0001:\u0002g;B\u000f\u0012\u0006\u0010=\u001a\u00020.¢\u0006\u0004\bd\u0010eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J0\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n\"\u0004\b\u0000\u0010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002J \u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J(\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0010\u0010!\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\u0018\u0010&\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\rH\u0002J\b\u0010'\u001a\u00020\u0002H\u0002J\u001e\u0010*\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010)\u001a\u00020(H\u0002J&\u0010-\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(H\u0002J\u000e\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.J$\u00102\u001a\b\u0012\u0004\u0012\u0002010\n\"\u0004\b\u0000\u0010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0016J\u0010\u0010\u0007\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ&\u00106\u001a\u0004\u0018\u00010\u00162\b\u00103\u001a\u0004\u0018\u00010\u00162\b\u00104\u001a\u0004\u0018\u00010\u00162\b\u00105\u001a\u0004\u0018\u00010\u0016J&\u00107\u001a\u0004\u0018\u00010\u00162\b\u00103\u001a\u0004\u0018\u00010\u00162\b\u00104\u001a\u0004\u0018\u00010\u00162\b\u00105\u001a\u0004\u0018\u00010\u0016J\u001a\u00108\u001a\u0004\u0018\u00010\u001f2\b\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\rJ\u000e\u0010:\u001a\u00020\u00162\u0006\u00109\u001a\u00020(R\u0016\u0010=\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR.\u0010L\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020( J*\n\u0012\u0004\u0012\u00020(\u0018\u00010I0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010KR\u0016\u0010N\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\u0005R\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010[R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010[R\u0016\u0010c\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010[¨\u0006h"}, d2 = {"Lcom/tplink/libtapoiotnetwork/transport/klap/IotKLAPTransport;", "Lh30/a;", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "Z", "t0", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapoiotnetwork/TPIoTRequest;", StreamControlType.REQUEST, "Lze0/q;", "Lkotlin/Pair;", "Lokhttp3/ResponseBody;", "Lcom/tplink/libtapoiotnetwork/transport/klap/IotKLAPTransport$b;", "g0", "", "t", "", "f0", "d0", "throwable", "e0", "", "byte1", "byte2", "j0", "byte3", "k0", "byte4", "l0", "bytes", "", "Y", "X", "x0", "m0", FirebaseAnalytics.Param.CONTENT, "sessionInfo", "Q", "s0", "", RtspHeaders.Values.SEQ, "q0", "Lcom/tplink/libtapoiotnetwork/transport/klap/KLAPRequestResponse;", StreamControlType.RESPONSE, "r0", "Lj30/c;", "newHttpTransportParams", "y0", "Lcom/tplink/libtapoiotnetwork/TPIoTResponse;", "f", "sSrc", "sKey", "cKey", "U", "R", ExifInterface.LATITUDE_SOUTH, "n", "c0", "b", "Lj30/c;", "httpParams", "Ln30/a;", "c", "Ln30/a;", "asyncIoTHttpApi", "d", "syncIoTHttpApi", "Lo30/a;", "e", "Lo30/a;", "cookieStore", "Lio/reactivex/subjects/c;", "Lcom/tplink/libtapoiotnetwork/bean/common/IoTDataWrapper;", "kotlin.jvm.PlatformType", "Lio/reactivex/subjects/c;", "subject", "g", "isHandShakeExecuted", "", "h", "Ljava/lang/Object;", "lockObject", "i", "Lcom/tplink/libtapoiotnetwork/transport/klap/IotKLAPTransport$b;", "mSessionInfo", "Ljava/util/concurrent/atomic/AtomicInteger;", "j", "Ljava/util/concurrent/atomic/AtomicInteger;", "mSeq", "k", "[B", "mLMK", "l", "mAppNonce", "m", "mDevNonce", "mDevConfirm", "o", "mAppConfirm", "<init>", "(Lj30/c;)V", "p", "a", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IotKLAPTransport extends h30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private j30.c httpParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private n30.a asyncIoTHttpApi;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private n30.a syncIoTHttpApi;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final o30.a cookieStore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.subjects.c<IoTDataWrapper<Integer>> subject;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private volatile boolean isHandShakeExecuted;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Object lockObject;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SessionInfo mSessionInfo;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private AtomicInteger mSeq;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private byte[] mLMK;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private byte[] mAppNonce;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private byte[] mDevNonce;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private byte[] mDevConfirm;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private byte[] mAppConfirm;

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$b, reason: from toString */
    /* JADX INFO: compiled from: IotKLAPTransport.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004\u0012\b\b\u0002\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0014\u0010\u000fR\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/libtapoiotnetwork/transport/klap/IotKLAPTransport$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "[B", "c", "()[B", "h", "([B)V", "lsk", "b", "g", "ldk", "f", "ivb", "d", "I", "e", "()I", "j", "(I)V", RtspHeaders.Values.SEQ, "Z", "()Z", "i", "(Z)V", "needUpdate", "<init>", "([B[B[BIZ)V", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class SessionInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private byte[] lsk;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private byte[] ldk;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private byte[] ivb;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private int seq;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean needUpdate;

        public SessionInfo() {
            this(null, null, null, 0, false, 31, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final byte[] getIvb() {
            return this.ivb;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final byte[] getLdk() {
            return this.ldk;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final byte[] getLsk() {
            return this.lsk;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getNeedUpdate() {
            return this.needUpdate;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getSeq() {
            return this.seq;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionInfo)) {
                return false;
            }
            SessionInfo sessionInfo = (SessionInfo) other;
            return kotlin.jvm.internal.j.c(this.lsk, sessionInfo.lsk) && kotlin.jvm.internal.j.c(this.ldk, sessionInfo.ldk) && kotlin.jvm.internal.j.c(this.ivb, sessionInfo.ivb) && this.seq == sessionInfo.seq && this.needUpdate == sessionInfo.needUpdate;
        }

        public final void f(byte[] bArr) {
            kotlin.jvm.internal.j.h(bArr, "<set-?>");
            this.ivb = bArr;
        }

        public final void g(byte[] bArr) {
            kotlin.jvm.internal.j.h(bArr, "<set-?>");
            this.ldk = bArr;
        }

        public final void h(byte[] bArr) {
            kotlin.jvm.internal.j.h(bArr, "<set-?>");
            this.lsk = bArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        public int hashCode() {
            int iHashCode = ((((((Arrays.hashCode(this.lsk) * 31) + Arrays.hashCode(this.ldk)) * 31) + Arrays.hashCode(this.ivb)) * 31) + Integer.hashCode(this.seq)) * 31;
            boolean z11 = this.needUpdate;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public final void i(boolean z11) {
            this.needUpdate = z11;
        }

        public final void j(int i11) {
            this.seq = i11;
        }

        public String toString() {
            return "SessionInfo(lsk=" + Arrays.toString(this.lsk) + ", ldk=" + Arrays.toString(this.ldk) + ", ivb=" + Arrays.toString(this.ivb) + ", seq=" + this.seq + ", needUpdate=" + this.needUpdate + ')';
        }

        public SessionInfo(byte[] lsk, byte[] ldk, byte[] ivb, int i11, boolean z11) {
            kotlin.jvm.internal.j.h(lsk, "lsk");
            kotlin.jvm.internal.j.h(ldk, "ldk");
            kotlin.jvm.internal.j.h(ivb, "ivb");
            this.lsk = lsk;
            this.ldk = ldk;
            this.ivb = ivb;
            this.seq = i11;
            this.needUpdate = z11;
        }

        public /* synthetic */ SessionInfo(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, boolean z11, int i12, kotlin.jvm.internal.f fVar) {
            this((i12 & 1) != 0 ? new byte[16] : bArr, (i12 & 2) != 0 ? new byte[28] : bArr2, (i12 & 4) != 0 ? new byte[16] : bArr3, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? true : z11);
        }
    }

    public IotKLAPTransport(j30.c httpParams) {
        kotlin.jvm.internal.j.h(httpParams, "httpParams");
        this.httpParams = httpParams;
        o30.a aVar = new o30.a();
        this.cookieStore = aVar;
        io.reactivex.subjects.c cVarV1 = io.reactivex.subjects.a.x1().v1();
        kotlin.jvm.internal.j.g(cVarV1, "create<IoTDataWrapper<Int>>().toSerialized()");
        this.subject = cVarV1;
        this.lockObject = new Object();
        this.mSessionInfo = new SessionInfo(null, null, null, 0, false, 31, null);
        this.mSeq = new AtomicInteger(0);
        this.mLMK = new byte[0];
        this.mAppNonce = new byte[16];
        this.mDevNonce = new byte[0];
        this.mDevConfirm = new byte[0];
        this.mAppConfirm = new byte[0];
        Object objA = new m(null, aVar).a(this.httpParams.f(), n30.a.class, null, true);
        kotlin.jvm.internal.j.g(objA, "KLAPRetrofitFactory(null…ll,\n                true)");
        this.asyncIoTHttpApi = (n30.a) objA;
        Object objA2 = new m(null, aVar).a(this.httpParams.f(), n30.a.class, null, false);
        kotlin.jvm.internal.j.g(objA2, "KLAPRetrofitFactory(null…      false\n            )");
        this.syncIoTHttpApi = (n30.a) objA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] Q(String content, SessionInfo sessionInfo) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrC0 = c0(sessionInfo.getSeq());
        byte[] bArrJ0 = j0(kotlin.collections.m.F(sessionInfo.getIvb(), eg0.g.i(0, sessionInfo.getIvb().length - 4)), bArrC0);
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.j.g(UTF_8, "UTF_8");
        byte[] bytes = content.getBytes(UTF_8);
        kotlin.jvm.internal.j.g(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrU = U(bytes, sessionInfo.getLsk(), bArrJ0);
        if (bArrU == null) {
            bArrU = new byte[0];
        }
        byte[] mMac = n.b(Y(k0(sessionInfo.getLdk(), bArrC0, bArrU)));
        kotlin.jvm.internal.j.g(mMac, "mMac");
        return j0(mMac, bArrU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        String strG = TextUtils.isEmpty(this.httpParams.g()) ? "test@tp-link.net" : this.httpParams.g();
        String strE = TextUtils.isEmpty(this.httpParams.e()) ? PlaySelectAudioParams.TYPE_TEST : this.httpParams.e();
        byte[] bArrB = n.b(ac0.a.i(strG));
        kotlin.jvm.internal.j.g(bArrB, "decodeHex(CodecUtils.getSHA1String(userName))");
        byte[] bArrB2 = n.b(ac0.a.i(strE));
        kotlin.jvm.internal.j.g(bArrB2, "decodeHex(CodecUtils.getSHA1String(password))");
        this.mLMK = X(j0(bArrB, bArrB2));
    }

    private final void W() {
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.j.g(UTF_8, "UTF_8");
        byte[] bytes = "lsk".getBytes(UTF_8);
        kotlin.jvm.internal.j.g(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrB = n.b(Y(l0(bytes, this.mAppNonce, this.mDevNonce, this.mLMK)));
        kotlin.jvm.internal.j.g(bArrB, "decodeHex(lsk)");
        byte[] bArrF = kotlin.collections.m.F(bArrB, eg0.g.i(0, 16));
        Charset UTF_82 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.j.g(UTF_82, "UTF_8");
        byte[] bytes2 = "ldk".getBytes(UTF_82);
        kotlin.jvm.internal.j.g(bytes2, "this as java.lang.String).getBytes(charset)");
        byte[] bArrB2 = n.b(Y(l0(bytes2, this.mAppNonce, this.mDevNonce, this.mLMK)));
        kotlin.jvm.internal.j.g(bArrB2, "decodeHex(ldk)");
        byte[] bArrF2 = kotlin.collections.m.F(bArrB2, eg0.g.i(0, 28));
        Charset UTF_83 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.j.g(UTF_83, "UTF_8");
        byte[] bytes3 = "iv".getBytes(UTF_83);
        kotlin.jvm.internal.j.g(bytes3, "this as java.lang.String).getBytes(charset)");
        String strY = Y(l0(bytes3, this.mAppNonce, this.mDevNonce, this.mLMK));
        byte[] bArrB3 = n.b(strY);
        kotlin.jvm.internal.j.g(bArrB3, "decodeHex(ivb)");
        byte[] bArrF3 = kotlin.collections.m.F(bArrB3, eg0.g.i(0, 16));
        byte[] seqBytes = n.b(strY);
        kotlin.jvm.internal.j.g(seqBytes, "seqBytes");
        int iA = n.a(kotlin.collections.m.F(seqBytes, eg0.g.i(seqBytes.length - 4, seqBytes.length))) & Integer.MAX_VALUE;
        SessionInfo sessionInfo = this.mSessionInfo;
        sessionInfo.h(bArrF);
        sessionInfo.g(bArrF2);
        sessionInfo.f(bArrF3);
        sessionInfo.j(iA);
        sessionInfo.i(false);
        this.mSeq.set(iA);
        qb0.a.d("IotKLAPTransport", "init seq: " + iA);
    }

    private final byte[] X(byte[] bytes) throws NoSuchAlgorithmException {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        kotlin.jvm.internal.j.g(bArrDigest, "md.digest(bytes)");
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Y(byte[] bytes) {
        return x0(X(bytes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z() {
        ze0.a aVarL = this.syncIoTHttpApi.c(RequestBody.create(MediaType.parse(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE), this.mAppConfirm)).l(new df0.a() { // from class: com.tplink.libtapoiotnetwork.transport.klap.i
            @Override // df0.a
            public final void run() throws IoTTransportException {
                IotKLAPTransport.a0(this.f67986a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$handshake2$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.isHandShakeExecuted = false;
                this.this$0.s0();
                this.this$0.subject.onNext(new IoTDataWrapper(th2));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.j
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.b0(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(IotKLAPTransport this$0) throws IoTTransportException {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isHandShakeExecuted = false;
        try {
            this$0.W();
            this$0.subject.onNext(new IoTDataWrapper<>(0));
        } catch (Exception e11) {
            throw new IoTTransportException(1300, "generateSessionInfo failed", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean d0(Throwable t11) {
        return (t11 instanceof IoTTransportException) && ((IoTTransportException) t11).getErrCode() == -1501;
    }

    private final boolean e0(Throwable throwable) {
        return (throwable instanceof SocketException) && kotlin.jvm.internal.j.c("Connection reset", throwable.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f0(java.lang.Throwable r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.net.ProtocolException
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof java.net.UnknownHostException
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof java.net.ConnectException
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof java.net.SocketException
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof retrofit2.HttpException
            if (r0 == 0) goto L2b
            r0 = r4
            retrofit2.HttpException r0 = (retrofit2.HttpException) r0
            int r1 = r0.code()
            r2 = 300(0x12c, float:4.2E-43)
            if (r1 < r2) goto L2b
            int r0 = r0.code()
            r1 = 403(0x193, float:5.65E-43)
            if (r0 != r1) goto L3c
        L2b:
            boolean r0 = r4 instanceof java.util.concurrent.TimeoutException
            if (r0 != 0) goto L3c
            boolean r0 = r3.d0(r4)
            if (r0 != 0) goto L3c
            boolean r4 = r4 instanceof java.io.IOException
            if (r4 == 0) goto L3a
            goto L3c
        L3a:
            r4 = 0
            goto L3d
        L3c:
            r4 = 1
        L3d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport.f0(java.lang.Throwable):boolean");
    }

    private final <T> q<Pair<ResponseBody, SessionInfo>> g0(TPIoTRequest<T> request) {
        q<IoTDataWrapper<Integer>> qVarW0 = this.subject.W0(1L);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$klapRequest$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                if (!this.this$0.m0()) {
                    this.this$0.subject.onNext(new IoTDataWrapper(0));
                    return;
                }
                Object obj = this.this$0.lockObject;
                IotKLAPTransport iotKLAPTransport = this.this$0;
                synchronized (obj) {
                    if (!iotKLAPTransport.isHandShakeExecuted && iotKLAPTransport.m0()) {
                        qb0.a.d("IotKLAPTransport", "handshake start");
                        iotKLAPTransport.t0();
                        qb0.a.d("IotKLAPTransport", "handshake end");
                    } else if (!iotKLAPTransport.m0()) {
                        iotKLAPTransport.subject.onNext(new IoTDataWrapper(0));
                    }
                    pf0.j jVar = pf0.j.f86523a;
                }
            }
        };
        q<IoTDataWrapper<Integer>> qVarH = qVarW0.H(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.d
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.h0(lVar, obj);
            }
        });
        final IotKLAPTransport$klapRequest$2 iotKLAPTransport$klapRequest$2 = new IotKLAPTransport$klapRequest$2(this, request);
        q qVarP = qVarH.P(new df0.l() { // from class: com.tplink.libtapoiotnetwork.transport.klap.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return IotKLAPTransport.i0(iotKLAPTransport$klapRequest$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "private fun <T : Any?> k…        }\n        }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    private final byte[] j0(byte[] byte1, byte[] byte2) {
        byte[] bArr = new byte[byte1.length + byte2.length];
        System.arraycopy(byte1, 0, bArr, 0, byte1.length);
        System.arraycopy(byte2, 0, bArr, byte1.length, byte2.length);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] k0(byte[] byte1, byte[] byte2, byte[] byte3) {
        byte[] bArr = new byte[byte1.length + byte2.length + byte3.length];
        System.arraycopy(byte1, 0, bArr, 0, byte1.length);
        System.arraycopy(byte2, 0, bArr, byte1.length, byte2.length);
        System.arraycopy(byte3, 0, bArr, byte1.length + byte2.length, byte3.length);
        return bArr;
    }

    private final byte[] l0(byte[] byte1, byte[] byte2, byte[] byte3, byte[] byte4) {
        byte[] bArr = new byte[byte1.length + byte2.length + byte3.length + byte4.length];
        System.arraycopy(byte1, 0, bArr, 0, byte1.length);
        System.arraycopy(byte2, 0, bArr, byte1.length, byte2.length);
        System.arraycopy(byte3, 0, bArr, byte1.length + byte2.length, byte3.length);
        System.arraycopy(byte4, 0, bArr, byte1.length + byte2.length + byte3.length, byte4.length);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m0() {
        SessionInfo sessionInfo = this.mSessionInfo;
        return sessionInfo.getNeedUpdate() || sessionInfo.getSeq() == 0 || Arrays.equals(sessionInfo.getLsk(), new byte[16]) || Arrays.equals(sessionInfo.getLdk(), new byte[28]) || Arrays.equals(sessionInfo.getIvb(), new byte[16]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TPIoTResponse n0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (TPIoTResponse) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o0(IotKLAPTransport this$0, Throwable it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        if (!(it instanceof HttpException)) {
            if (!this$0.e0(it)) {
                return false;
            }
            this$0.s0();
            return true;
        }
        if (((HttpException) it).code() != 403 || this$0.isHandShakeExecuted) {
            return false;
        }
        this$0.s0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(TPIoTRequest<?> tPIoTRequest, int i11) {
        int iHashCode = tPIoTRequest != null ? tPIoTRequest.hashCode() : 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Url: [");
        sb2.append(this.httpParams.f());
        sb2.append("]\n");
        sb2.append("DeviceIdMD5: [");
        sb2.append(this.httpParams.b());
        sb2.append("]\n");
        sb2.append("Request@[");
        sb2.append(iHashCode);
        sb2.append("], seq: [" + i11 + ']');
        sb2.append("\n");
        sb2.append(xc0.b.k(tPIoTRequest));
        sb2.append("\n");
        qb0.a.d("IotKLAPTransport", sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(TPIoTRequest<?> tPIoTRequest, KLAPRequestResponse kLAPRequestResponse, int i11) {
        int iHashCode = tPIoTRequest != null ? tPIoTRequest.hashCode() : 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Url: " + this.httpParams.f());
        sb2.append("\n");
        sb2.append("DeviceIdMD5: [");
        sb2.append(this.httpParams.b());
        sb2.append("]\n");
        sb2.append("Response of Request@[");
        sb2.append(iHashCode);
        sb2.append("], seq: [" + i11 + ']');
        sb2.append("{\n");
        sb2.append("    method=");
        sb2.append(tPIoTRequest != null ? tPIoTRequest.getMethod() : null);
        sb2.append("\n}\n");
        sb2.append("Response Start ====>\n");
        try {
            sb2.append(xc0.b.k(kLAPRequestResponse));
            sb2.append("\n");
        } catch (Exception unused) {
            sb2.append(kLAPRequestResponse.getResult());
            sb2.append("\n");
        }
        sb2.append("<=============== END\n");
        qb0.a.d("IotKLAPTransport", sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        this.mSessionInfo.i(true);
        this.cookieStore.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0() {
        q<ResponseBody> qVarB = this.syncIoTHttpApi.b(RequestBody.create(MediaType.parse(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE), this.mAppNonce));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$startHandshake$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) throws IoTTransportException {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) throws IoTTransportException {
                try {
                    this.this$0.V();
                    new Random().nextBytes(this.this$0.mAppNonce);
                    this.this$0.isHandShakeExecuted = true;
                } catch (Exception e11) {
                    throw new IoTTransportException(1300, "generateLMK failed", e11);
                }
            }
        };
        q<ResponseBody> qVarH = qVarB.H(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.f
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.u0(lVar, obj);
            }
        });
        final yf0.l<ResponseBody, pf0.j> lVar2 = new yf0.l<ResponseBody, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$startHandshake$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ResponseBody responseBody) throws IoTTransportException {
                invoke2(responseBody);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ResponseBody responseBody) throws IoTTransportException {
                try {
                    byte[] content = responseBody.bytes();
                    IotKLAPTransport iotKLAPTransport = this.this$0;
                    kotlin.jvm.internal.j.g(content, "content");
                    iotKLAPTransport.mDevNonce = kotlin.collections.m.F(content, eg0.g.i(0, 16));
                    this.this$0.mDevConfirm = kotlin.collections.m.F(content, eg0.g.i(16, content.length));
                    IotKLAPTransport iotKLAPTransport2 = this.this$0;
                    if (!TextUtils.equals(iotKLAPTransport2.Y(iotKLAPTransport2.k0(iotKLAPTransport2.mAppNonce, this.this$0.mDevNonce, this.this$0.mLMK)), n.g(this.this$0.mDevConfirm))) {
                        this.this$0.isHandShakeExecuted = false;
                        this.this$0.s0();
                        this.this$0.subject.onNext(new IoTDataWrapper(-1));
                    } else {
                        IotKLAPTransport iotKLAPTransport3 = this.this$0;
                        byte[] bArrB = n.b(iotKLAPTransport3.Y(iotKLAPTransport3.k0(iotKLAPTransport3.mDevNonce, this.this$0.mAppNonce, this.this$0.mLMK)));
                        kotlin.jvm.internal.j.g(bArrB, "decodeHex(getSHA256Strin…Nonce, mAppNonce, mLMK)))");
                        iotKLAPTransport3.mAppConfirm = bArrB;
                        this.this$0.Z();
                    }
                } catch (Exception e11) {
                    throw new IoTTransportException(1300, "resolve handshake1 response failed", e11);
                }
            }
        };
        q<ResponseBody> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.g
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.v0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$startHandshake$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.isHandShakeExecuted = false;
                this.this$0.s0();
                this.this$0.subject.onNext(new IoTDataWrapper(th2));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.h
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.w0(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String x0(byte[] bytes) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bytes) {
            String hexString = Integer.toHexString(b11 & 255);
            kotlin.jvm.internal.j.g(hexString, "toHexString((bytes[n].toInt() and 0xff))");
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.g(string, "hs.toString()");
        return string;
    }

    public final byte[] R(byte[] sSrc, byte[] sKey, byte[] cKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (sKey == null) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(sKey, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(cKey));
        return cipher.doFinal(sSrc);
    }

    public final String S(byte[] content, SessionInfo sessionInfo) {
        kotlin.jvm.internal.j.h(sessionInfo, "sessionInfo");
        if (content == null) {
            return null;
        }
        byte[] bArrC0 = c0(sessionInfo.getSeq());
        String strG = n.g(kotlin.collections.m.F(content, eg0.g.i(0, 32)));
        byte[] bArrF = kotlin.collections.m.F(content, eg0.g.i(32, content.length));
        if (TextUtils.equals(strG, Y(k0(sessionInfo.getLdk(), bArrC0, bArrF)))) {
            return n.g(R(bArrF, sessionInfo.getLsk(), j0(kotlin.collections.m.F(sessionInfo.getIvb(), eg0.g.i(0, sessionInfo.getIvb().length - 4)), bArrC0)));
        }
        qb0.a.f("IotKLAPTransport", "mac of seq(" + sessionInfo.getSeq() + ") check failed");
        return null;
    }

    public final void T(Throwable th2) {
        if (f0(th2)) {
            g(false);
            s0();
        }
    }

    public final byte[] U(byte[] sSrc, byte[] sKey, byte[] cKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (sKey == null) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(sKey, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(cKey));
        return cipher.doFinal(sSrc);
    }

    public final byte[] c0(int n11) {
        return new byte[]{(byte) ((n11 >> 24) & 255), (byte) ((n11 >> 16) & 255), (byte) ((n11 >> 8) & 255), (byte) (n11 & 255)};
    }

    @Override // h30.a
    public <T> q<TPIoTResponse> f(final TPIoTRequest<T> request) throws IoTTransportException {
        if (!d()) {
            throw new IoTTransportException(1002);
        }
        q<Pair<ResponseBody, SessionInfo>> qVarA0 = g0(request).A0(1L, new df0.n() { // from class: com.tplink.libtapoiotnetwork.transport.klap.a
            @Override // df0.n
            public final boolean test(Object obj) {
                return IotKLAPTransport.o0(this.f67978a, (Throwable) obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$postRequest$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.s0();
                if (this.this$0.f0(th2)) {
                    this.this$0.g(false);
                }
                if ((th2 instanceof HttpException) && ((HttpException) th2).code() == 403) {
                    Object obj = request;
                    qb0.a.f("IotKLAPTransport", "forbidden: request@[" + (obj != null ? obj.hashCode() : 0) + ']');
                }
            }
        };
        q<Pair<ResponseBody, SessionInfo>> qVarE = qVarA0.E(new df0.g() { // from class: com.tplink.libtapoiotnetwork.transport.klap.b
            @Override // df0.g
            public final void accept(Object obj) {
                IotKLAPTransport.p0(lVar, obj);
            }
        });
        final yf0.l<Pair<? extends ResponseBody, ? extends SessionInfo>, TPIoTResponse> lVar2 = new yf0.l<Pair<? extends ResponseBody, ? extends SessionInfo>, TPIoTResponse>() { // from class: com.tplink.libtapoiotnetwork.transport.klap.IotKLAPTransport$postRequest$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ TPIoTResponse invoke(Pair<? extends ResponseBody, ? extends IotKLAPTransport.SessionInfo> pair) {
                return invoke2((Pair<? extends ResponseBody, IotKLAPTransport.SessionInfo>) pair);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final TPIoTResponse invoke2(Pair<? extends ResponseBody, IotKLAPTransport.SessionInfo> responsePair) throws IoTTransportException {
                kotlin.jvm.internal.j.h(responsePair, "responsePair");
                TPIoTResponse tPIoTResponse = new TPIoTResponse();
                String str = null;
                try {
                    String strS = this.this$0.S(responsePair.getFirst().bytes(), responsePair.getSecond());
                    if (strS != null) {
                        byte[] bArrB = n.b(strS);
                        kotlin.jvm.internal.j.g(bArrB, "decodeHex(decryptContent)");
                        str = new String(bArrB, kotlin.text.d.UTF_8);
                    }
                    KLAPRequestResponse klapRes = (KLAPRequestResponse) xc0.b.b(str, KLAPRequestResponse.class);
                    IoTResult ioTResult = new IoTResult();
                    ioTResult.setErrCode(klapRes.getErrorCode());
                    ioTResult.setMsg(klapRes.getErrMsg());
                    ioTResult.setResult(klapRes.getResult());
                    tPIoTResponse.setErrorCode(klapRes.getErrorCode());
                    tPIoTResponse.setErrorMsg(klapRes.getErrMsg());
                    tPIoTResponse.setResult(xc0.b.g(ioTResult));
                    IotKLAPTransport iotKLAPTransport = this.this$0;
                    TPIoTRequest<T> tPIoTRequest = request;
                    kotlin.jvm.internal.j.g(klapRes, "klapRes");
                    iotKLAPTransport.r0(tPIoTRequest, klapRes, responsePair.getSecond().getSeq());
                    return tPIoTResponse;
                } catch (Exception unused) {
                    throw new IoTTransportException(1300, "failed to decode TPIotResponse : " + str);
                }
            }
        };
        q qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapoiotnetwork.transport.klap.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return IotKLAPTransport.n0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "override fun <T : Any?> … res\n            }\n\n    }");
        return qVarI0;
    }

    public final void y0(j30.c newHttpTransportParams) {
        kotlin.jvm.internal.j.h(newHttpTransportParams, "newHttpTransportParams");
        if (!TextUtils.equals(this.httpParams.f(), newHttpTransportParams.f())) {
            Object objA = new m(null, this.cookieStore).a(newHttpTransportParams.f(), n30.a.class, null, true);
            kotlin.jvm.internal.j.g(objA, "KLAPRetrofitFactory(null…                    true)");
            this.asyncIoTHttpApi = (n30.a) objA;
            Object objA2 = new m(null, this.cookieStore).a(newHttpTransportParams.f(), n30.a.class, null, false);
            kotlin.jvm.internal.j.g(objA2, "KLAPRetrofitFactory(null…  false\n                )");
            this.syncIoTHttpApi = (n30.a) objA2;
        }
        this.httpParams = newHttpTransportParams;
    }
}
