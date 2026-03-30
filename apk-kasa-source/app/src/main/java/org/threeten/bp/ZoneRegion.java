package org.threeten.bp;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.util.regex.Pattern;
import org.threeten.bp.zone.ZoneRules;
import org.threeten.bp.zone.ZoneRulesException;
import org.threeten.bp.zone.a;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
final class ZoneRegion extends ZoneId {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f85903b = Pattern.compile("[A-Za-z][A-Za-z0-9~/._+-]+");
    private static final long serialVersionUID = 8386373296231747096L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ZoneRules f85904a;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f85905id;

    ZoneRegion(String str, ZoneRules zoneRules) {
        this.f85905id = str;
        this.f85904a = zoneRules;
    }

    private static ZoneRegion a(String str) {
        if (str.equals("Z") || str.startsWith("+") || str.startsWith("-")) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        if (str.equals("UTC") || str.equals("GMT") || str.equals("UT")) {
            return new ZoneRegion(str, ZoneOffset.UTC.getRules());
        }
        if (str.startsWith("UTC+") || str.startsWith("GMT+") || str.startsWith("UTC-") || str.startsWith("GMT-")) {
            ZoneOffset zoneOffsetOf = ZoneOffset.of(str.substring(3));
            if (zoneOffsetOf.getTotalSeconds() == 0) {
                return new ZoneRegion(str.substring(0, 3), zoneOffsetOf.getRules());
            }
            return new ZoneRegion(str.substring(0, 3) + zoneOffsetOf.getId(), zoneOffsetOf.getRules());
        }
        if (!str.startsWith("UT+") && !str.startsWith("UT-")) {
            return ofId(str, false);
        }
        ZoneOffset zoneOffsetOf2 = ZoneOffset.of(str.substring(2));
        if (zoneOffsetOf2.getTotalSeconds() == 0) {
            return new ZoneRegion("UT", zoneOffsetOf2.getRules());
        }
        return new ZoneRegion("UT" + zoneOffsetOf2.getId(), zoneOffsetOf2.getRules());
    }

    static ZoneRegion ofId(String str, boolean z11) {
        ZoneRules rules;
        d.h(str, "zoneId");
        if (str.length() < 2 || !f85903b.matcher(str).matches()) {
            throw new DateTimeException("Invalid ID for region-based ZoneId, invalid format: " + str);
        }
        try {
            rules = a.c(str, true);
        } catch (ZoneRulesException e11) {
            if (str.equals("GMT0")) {
                rules = ZoneOffset.UTC.getRules();
            } else {
                if (z11) {
                    throw e11;
                }
                rules = null;
            }
        }
        return new ZoneRegion(str, rules);
    }

    static ZoneId readExternal(DataInput dataInput) throws IOException {
        return a(dataInput.readUTF());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    @Override // org.threeten.bp.ZoneId
    public String getId() {
        return this.f85905id;
    }

    @Override // org.threeten.bp.ZoneId
    public ZoneRules getRules() {
        ZoneRules zoneRules = this.f85904a;
        return zoneRules != null ? zoneRules : a.c(this.f85905id, false);
    }

    @Override // org.threeten.bp.ZoneId
    void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        writeExternal(dataOutput);
    }

    void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.f85905id);
    }
}
