package com.google.firebase.crashlytics.ndk;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
final class SessionFiles {
    public final File app;
    public final File binaryImages;
    public final File device;
    public final File metadata;
    public final File minidump;

    /* JADX INFO: renamed from: os, reason: collision with root package name */
    public final File f8043os;
    public final File session;

    static final class Builder {
        private File app;
        private File binaryImages;
        private File device;
        private File metadata;
        private File minidump;

        /* JADX INFO: renamed from: os, reason: collision with root package name */
        private File f8044os;
        private File session;

        Builder() {
        }

        Builder appFile(File file) {
            this.app = file;
            return this;
        }

        Builder binaryImagesFile(File file) {
            this.binaryImages = file;
            return this;
        }

        SessionFiles build() {
            return new SessionFiles(this);
        }

        Builder deviceFile(File file) {
            this.device = file;
            return this;
        }

        Builder metadataFile(File file) {
            this.metadata = file;
            return this;
        }

        Builder minidumpFile(File file) {
            this.minidump = file;
            return this;
        }

        Builder osFile(File file) {
            this.f8044os = file;
            return this;
        }

        Builder sessionFile(File file) {
            this.session = file;
            return this;
        }
    }

    private SessionFiles(Builder builder) {
        this.minidump = builder.minidump;
        this.binaryImages = builder.binaryImages;
        this.metadata = builder.metadata;
        this.session = builder.session;
        this.app = builder.app;
        this.device = builder.device;
        this.f8043os = builder.f8044os;
    }
}
