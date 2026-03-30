package com.tplink.iot.devicefeature.matter.utils;

import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageFileUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/utils/g;", "", "Ljava/io/File;", "a", "Ljava/io/File;", "()Ljava/io/File;", "b", "(Ljava/io/File;)V", "file", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private File file;

    public g(File file) {
        this.file = file;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    public final void b(File file) {
        this.file = file;
    }

    public /* synthetic */ g(File file, int i11, kotlin.jvm.internal.f fVar) {
        this((i11 & 1) != 0 ? null : file);
    }
}
