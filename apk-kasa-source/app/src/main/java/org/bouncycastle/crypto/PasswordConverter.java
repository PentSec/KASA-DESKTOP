package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public enum PasswordConverter implements d {
    ASCII { // from class: org.bouncycastle.crypto.PasswordConverter.1
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public byte[] convert(char[] cArr) {
            return k.b(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public String getType() {
            return "ASCII";
        }
    },
    UTF8 { // from class: org.bouncycastle.crypto.PasswordConverter.2
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public byte[] convert(char[] cArr) {
            return k.c(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 { // from class: org.bouncycastle.crypto.PasswordConverter.3
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public byte[] convert(char[] cArr) {
            return k.a(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.d
        public String getType() {
            return "PKCS12";
        }
    };

    @Override // org.bouncycastle.crypto.d
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.bouncycastle.crypto.d
    public abstract /* synthetic */ String getType();
}
