package z70;

/* JADX INFO: compiled from: ConnectionTypeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static String a(int i11) {
        return i11 == 256 ? "Local" : i11 == 16 ? "P2P" : i11 == 17 ? "Upnp" : i11 == 0 ? "Relay" : "";
    }
}
