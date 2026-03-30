package x2;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: EventMessageEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f92436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f92437b;

    public b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f92436a = byteArrayOutputStream;
        this.f92437b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String value) throws IOException {
        dataOutputStream.writeBytes(value);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(EventMessage eventMessage) {
        this.f92436a.reset();
        try {
            b(this.f92437b, eventMessage.f4895a);
            String str = eventMessage.f4896b;
            if (str == null) {
                str = "";
            }
            b(this.f92437b, str);
            this.f92437b.writeLong(eventMessage.f4897c);
            this.f92437b.writeLong(eventMessage.f4898d);
            this.f92437b.write(eventMessage.f4899e);
            this.f92437b.flush();
            return this.f92436a.toByteArray();
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }
}
