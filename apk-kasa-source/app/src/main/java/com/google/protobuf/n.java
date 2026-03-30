package com.google.protobuf;

import com.google.protobuf.Descriptors;
import com.google.protobuf.GeneratedMessageV3;

/* JADX INFO: compiled from: EmptyProto.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Descriptors.b f9114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final GeneratedMessageV3.e f9115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Descriptors.FileDescriptor f9116c;

    /* JADX INFO: compiled from: EmptyProto.java */
    static class a implements Descriptors.FileDescriptor.a {
        a() {
        }

        @Override // com.google.protobuf.Descriptors.FileDescriptor.a
        public q a(Descriptors.FileDescriptor fileDescriptor) {
            Descriptors.FileDescriptor unused = n.f9116c = fileDescriptor;
            return null;
        }
    }

    static {
        Descriptors.FileDescriptor.r(new String[]{"\n\u001bgoogle/protobuf/empty.proto\u0012\u000fgoogle.protobuf\"\u0007\n\u0005EmptyBv\n\u0013com.google.protobufB\nEmptyProtoP\u0001Z'github.com/golang/protobuf/ptypes/emptyø\u0001\u0001¢\u0002\u0003GPBª\u0002\u001eGoogle.Protobuf.WellKnownTypesb\u0006proto3"}, new Descriptors.FileDescriptor[0], new a());
        Descriptors.b bVar = b().k().get(0);
        f9114a = bVar;
        f9115b = new GeneratedMessageV3.e(bVar, new String[0]);
    }

    public static Descriptors.FileDescriptor b() {
        return f9116c;
    }
}
