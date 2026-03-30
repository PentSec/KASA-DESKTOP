package com.jcraft.jsch;

import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public interface IdentityRepository {
    public static final int NOTRUNNING = 1;
    public static final int RUNNING = 2;
    public static final int UNAVAILABLE = 0;

    public static class Wrapper implements IdentityRepository {
        private Vector cache;

        /* JADX INFO: renamed from: ir, reason: collision with root package name */
        private IdentityRepository f9681ir;
        private boolean keep_in_cache;

        Wrapper(IdentityRepository identityRepository) {
            this(identityRepository, false);
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public boolean add(byte[] bArr) {
            return this.f9681ir.add(bArr);
        }

        void check() {
            if (this.cache.size() > 0) {
                for (Object obj : this.cache.toArray()) {
                    Identity identity = (Identity) obj;
                    this.cache.removeElement(identity);
                    add(identity);
                }
            }
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public Vector getIdentities() {
            Vector vector = new Vector();
            for (int i11 = 0; i11 < this.cache.size(); i11++) {
                vector.add((Identity) this.cache.elementAt(i11));
            }
            Vector identities = this.f9681ir.getIdentities();
            for (int i12 = 0; i12 < identities.size(); i12++) {
                vector.add(identities.elementAt(i12));
            }
            return vector;
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public String getName() {
            return this.f9681ir.getName();
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public int getStatus() {
            return this.f9681ir.getStatus();
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public boolean remove(byte[] bArr) {
            return this.f9681ir.remove(bArr);
        }

        @Override // com.jcraft.jsch.IdentityRepository
        public void removeAll() {
            this.cache.removeAllElements();
            this.f9681ir.removeAll();
        }

        Wrapper(IdentityRepository identityRepository, boolean z11) {
            this.cache = new Vector();
            this.f9681ir = identityRepository;
            this.keep_in_cache = z11;
        }

        void add(Identity identity) {
            if (this.keep_in_cache || identity.isEncrypted() || !(identity instanceof IdentityFile)) {
                this.cache.addElement(identity);
            } else {
                try {
                    this.f9681ir.add(((IdentityFile) identity).getKeyPair().forSSHAgent());
                } catch (JSchException unused) {
                }
            }
        }
    }

    boolean add(byte[] bArr);

    Vector getIdentities();

    String getName();

    int getStatus();

    boolean remove(byte[] bArr);

    void removeAll();
}
