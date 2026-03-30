package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.io.IOException;

/* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f3910a = new b();

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class a implements ObjectEncoder<com.google.android.datatransport.cct.internal.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f3911a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3912b = FieldDescriptor.of("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f3913c = FieldDescriptor.of("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f3914d = FieldDescriptor.of("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f3915e = FieldDescriptor.of("device");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f3916f = FieldDescriptor.of("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f3917g = FieldDescriptor.of("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f3918h = FieldDescriptor.of(Device.MANUFACTURER);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f3919i = FieldDescriptor.of("fingerprint");

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f3920j = FieldDescriptor.of(AuthenticationConstants.FACET_LOCALE);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f3921k = FieldDescriptor.of(AuthenticationConstants.FACET_COUNTRY);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f3922l = FieldDescriptor.of("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f3923m = FieldDescriptor.of("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(com.google.android.datatransport.cct.internal.a aVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3912b, aVar.m());
            objectEncoderContext.add(f3913c, aVar.j());
            objectEncoderContext.add(f3914d, aVar.f());
            objectEncoderContext.add(f3915e, aVar.d());
            objectEncoderContext.add(f3916f, aVar.l());
            objectEncoderContext.add(f3917g, aVar.k());
            objectEncoderContext.add(f3918h, aVar.h());
            objectEncoderContext.add(f3919i, aVar.e());
            objectEncoderContext.add(f3920j, aVar.g());
            objectEncoderContext.add(f3921k, aVar.c());
            objectEncoderContext.add(f3922l, aVar.i());
            objectEncoderContext.add(f3923m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class C0070b implements ObjectEncoder<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0070b f3924a = new C0070b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3925b = FieldDescriptor.of("logRequest");

        private C0070b() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(i iVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3925b, iVar.c());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class c implements ObjectEncoder<ClientInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f3926a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3927b = FieldDescriptor.of("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f3928c = FieldDescriptor.of("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ClientInfo clientInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3927b, clientInfo.c());
            objectEncoderContext.add(f3928c, clientInfo.b());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class d implements ObjectEncoder<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f3929a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3930b = FieldDescriptor.of("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f3931c = FieldDescriptor.of("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f3932d = FieldDescriptor.of("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f3933e = FieldDescriptor.of("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f3934f = FieldDescriptor.of("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f3935g = FieldDescriptor.of("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f3936h = FieldDescriptor.of("networkConnectionInfo");

        private d() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(j jVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3930b, jVar.c());
            objectEncoderContext.add(f3931c, jVar.b());
            objectEncoderContext.add(f3932d, jVar.d());
            objectEncoderContext.add(f3933e, jVar.f());
            objectEncoderContext.add(f3934f, jVar.g());
            objectEncoderContext.add(f3935g, jVar.h());
            objectEncoderContext.add(f3936h, jVar.e());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class e implements ObjectEncoder<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f3937a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3938b = FieldDescriptor.of("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f3939c = FieldDescriptor.of("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f3940d = FieldDescriptor.of("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f3941e = FieldDescriptor.of("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f3942f = FieldDescriptor.of("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f3943g = FieldDescriptor.of("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f3944h = FieldDescriptor.of("qosTier");

        private e() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(k kVar, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3938b, kVar.g());
            objectEncoderContext.add(f3939c, kVar.h());
            objectEncoderContext.add(f3940d, kVar.b());
            objectEncoderContext.add(f3941e, kVar.d());
            objectEncoderContext.add(f3942f, kVar.e());
            objectEncoderContext.add(f3943g, kVar.c());
            objectEncoderContext.add(f3944h, kVar.f());
        }
    }

    /* JADX INFO: compiled from: AutoBatchedLogRequestEncoder.java */
    private static final class f implements ObjectEncoder<NetworkConnectionInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f3945a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f3946b = FieldDescriptor.of(Device.NETWORK_TYPE);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f3947c = FieldDescriptor.of("mobileSubtype");

        private f() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(NetworkConnectionInfo networkConnectionInfo, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(f3946b, networkConnectionInfo.c());
            objectEncoderContext.add(f3947c, networkConnectionInfo.b());
        }
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> encoderConfig) {
        C0070b c0070b = C0070b.f3924a;
        encoderConfig.registerEncoder(i.class, c0070b);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.d.class, c0070b);
        e eVar = e.f3937a;
        encoderConfig.registerEncoder(k.class, eVar);
        encoderConfig.registerEncoder(g.class, eVar);
        c cVar = c.f3926a;
        encoderConfig.registerEncoder(ClientInfo.class, cVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.e.class, cVar);
        a aVar = a.f3911a;
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.a.class, aVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.c.class, aVar);
        d dVar = d.f3929a;
        encoderConfig.registerEncoder(j.class, dVar);
        encoderConfig.registerEncoder(com.google.android.datatransport.cct.internal.f.class, dVar);
        f fVar = f.f3945a;
        encoderConfig.registerEncoder(NetworkConnectionInfo.class, fVar);
        encoderConfig.registerEncoder(h.class, fVar);
    }
}
