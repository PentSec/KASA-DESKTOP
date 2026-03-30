package qz;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lqz/b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", NotificationMsgParam.MessageQueryDirection.DESC, "<init>", "(Ljava/lang/String;)V", "b", "c", "d", "e", "f", "g", "Lqz/b$a;", "Lqz/b$b;", "Lqz/b$c;", "Lqz/b$d;", "Lqz/b$e;", "Lqz/b$f;", "Lqz/b$g;", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String desc;

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lqz/b$a;", "Lqz/b;", "", "b", "I", "()I", "errCode", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int errCode;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrCode() {
            return this.errCode;
        }
    }

    /* JADX INFO: renamed from: qz.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lqz/b$b;", "Lqz/b;", "", NotificationMsgParam.MessageQueryDirection.DESC, "<init>", "(Ljava/lang/String;)V", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0694b extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0694b(String desc) {
            super(desc, null);
            j.h(desc, "desc");
        }
    }

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lqz/b$c;", "Lqz/b;", "", "b", "I", "()I", "errCode", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int errCode;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrCode() {
            return this.errCode;
        }
    }

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lqz/b$d;", "Lqz/b;", "", "b", "I", "()I", "errCode", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int errCode;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrCode() {
            return this.errCode;
        }
    }

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lqz/b$e;", "Lqz/b;", "", "b", "I", "()I", "errCode", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int errCode;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrCode() {
            return this.errCode;
        }
    }

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lqz/b$f;", "Lqz/b;", "", "b", "I", "()I", "errCode", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int errCode;

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getErrCode() {
            return this.errCode;
        }
    }

    /* JADX INFO: compiled from: DeviceStateRefreshUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqz/b$g;", "Lqz/b;", "<init>", "()V", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f87393b = new g();

        private g() {
            super("未知错误", null);
        }
    }

    public /* synthetic */ b(String str, kotlin.jvm.internal.f fVar) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    private b(String str) {
        this.desc = str;
    }
}
