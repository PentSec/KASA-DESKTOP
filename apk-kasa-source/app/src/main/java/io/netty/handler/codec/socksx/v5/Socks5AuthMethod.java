package io.netty.handler.codec.socksx.v5;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplinkra.iot.events.EventConstants;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes7.dex */
public class Socks5AuthMethod implements Comparable<Socks5AuthMethod> {
    private final byte byteValue;
    private final String name;
    private String text;
    public static final Socks5AuthMethod NO_AUTH = new Socks5AuthMethod(0, "NO_AUTH");
    public static final Socks5AuthMethod GSSAPI = new Socks5AuthMethod(1, "GSSAPI");
    public static final Socks5AuthMethod PASSWORD = new Socks5AuthMethod(2, "PASSWORD");
    public static final Socks5AuthMethod UNACCEPTED = new Socks5AuthMethod(255, "UNACCEPTED");

    public Socks5AuthMethod(int i11) {
        this(i11, EventConstants.Device.NAME_UNKNOWN);
    }

    public static Socks5AuthMethod valueOf(byte b11) {
        return b11 != -1 ? b11 != 0 ? b11 != 1 ? b11 != 2 ? new Socks5AuthMethod(b11) : PASSWORD : GSSAPI : NO_AUTH : UNACCEPTED;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Socks5AuthMethod) && this.byteValue == ((Socks5AuthMethod) obj).byteValue;
    }

    public int hashCode() {
        return this.byteValue;
    }

    public String toString() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        String str2 = this.name + '(' + (this.byteValue & 255) + ')';
        this.text = str2;
        return str2;
    }

    public Socks5AuthMethod(int i11, String str) {
        this.name = (String) ObjectUtil.checkNotNull(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.byteValue = (byte) i11;
    }

    @Override // java.lang.Comparable
    public int compareTo(Socks5AuthMethod socks5AuthMethod) {
        return this.byteValue - socks5AuthMethod.byteValue;
    }
}
