package u1;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes.dex */
@Encodable
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProtobufEncoder f90380a = ProtobufEncoder.builder().configureWith(a.f90313a).build();

    private l() {
    }

    public static byte[] a(Object obj) {
        return f90380a.encode(obj);
    }

    public abstract y1.a b();
}
