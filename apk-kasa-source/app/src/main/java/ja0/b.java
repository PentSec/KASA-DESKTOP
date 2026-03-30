package ja0;

import java.net.InetAddress;

/* JADX INFO: compiled from: Destination.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f79921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InetAddress f79922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f79923c;

    public b(InetAddress address, int port) {
        this.f79922b = address;
        this.f79921a = port;
    }

    public InetAddress a() {
        return this.f79922b;
    }

    public int b() {
        return this.f79921a;
    }

    public long c() {
        return this.f79923c;
    }

    public void d(long socketID) {
        this.f79923c = socketID;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        InetAddress inetAddress = this.f79922b;
        if (inetAddress == null) {
            if (bVar.f79922b != null) {
                return false;
            }
        } else if (!inetAddress.equals(bVar.f79922b)) {
            return false;
        }
        return this.f79921a == bVar.f79921a && this.f79923c == bVar.f79923c;
    }

    public int hashCode() {
        InetAddress inetAddress = this.f79922b;
        int iHashCode = ((((inetAddress == null ? 0 : inetAddress.hashCode()) + 31) * 31) + this.f79921a) * 31;
        long j11 = this.f79923c;
        return iHashCode + ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "Destination [" + this.f79922b.getHostName() + " port=" + this.f79921a + " socketID=" + this.f79923c + "]";
    }
}
