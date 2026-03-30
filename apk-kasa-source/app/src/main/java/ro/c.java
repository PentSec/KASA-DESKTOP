package ro;

import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CloudVideoCacheItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\"\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000eR$\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006!"}, d2 = {"Lro/c;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "dateList", "b", "J", "c", "()J", "g", "(J)V", "searchTimeStamp", "d", "h", "updateTimeStamp", "", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "deviceTimeZone", "e", "getUtcTime", "i", "utcTime", "getDeviceLocalTime", "deviceLocalTime", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @z3.c("dataList")
    private final ArrayList<Long> dateList = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @z3.c("searchTimeStamp")
    private long searchTimeStamp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @z3.c("updateTimeStamp")
    private long updateTimeStamp;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @z3.c("deviceTimeZone")
    private String deviceTimeZone;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @z3.c("utcTime")
    private long utcTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @z3.c("deviceLocalTime")
    private String deviceLocalTime;

    public c() {
        String id2 = TimeZone.getDefault().getID();
        j.g(id2, "getDefault().id");
        this.deviceTimeZone = id2;
        this.deviceLocalTime = "null";
    }

    public final ArrayList<Long> a() {
        return this.dateList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeviceTimeZone() {
        return this.deviceTimeZone;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getSearchTimeStamp() {
        return this.searchTimeStamp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getUpdateTimeStamp() {
        return this.updateTimeStamp;
    }

    public final void e(String str) {
        this.deviceLocalTime = str;
    }

    public final void f(String str) {
        j.h(str, "<set-?>");
        this.deviceTimeZone = str;
    }

    public final void g(long j11) {
        this.searchTimeStamp = j11;
    }

    public final void h(long j11) {
        this.updateTimeStamp = j11;
    }

    public final void i(long j11) {
        this.utcTime = j11;
    }
}
