package org.simpleframework.xml.core;

/* JADX INFO: loaded from: classes8.dex */
class SessionManager {
    private ThreadLocal<Reference> local = new ThreadLocal<>();

    private static class Reference {
        private int count;
        private Session session;

        public Reference(boolean z11) {
            this.session = new Session(z11);
        }

        public int clear() {
            int i11 = this.count - 1;
            this.count = i11;
            return i11;
        }

        public Session get() {
            int i11 = this.count;
            if (i11 >= 0) {
                this.count = i11 + 1;
            }
            return this.session;
        }
    }

    private Session create(boolean z11) throws Exception {
        Reference reference = new Reference(z11);
        this.local.set(reference);
        return reference.get();
    }

    public void close() throws Exception {
        Reference reference = this.local.get();
        if (reference == null) {
            throw new PersistenceException("Session does not exist", new Object[0]);
        }
        if (reference.clear() == 0) {
            this.local.remove();
        }
    }

    public Session open() throws Exception {
        return open(true);
    }

    public Session open(boolean z11) throws Exception {
        Reference reference = this.local.get();
        return reference != null ? reference.get() : create(z11);
    }
}
