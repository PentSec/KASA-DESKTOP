package okhttp3;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public interface Authenticator {
    public static final Authenticator NONE = new Authenticator() { // from class: okhttp3.a
        @Override // okhttp3.Authenticator
        public final Request authenticate(Route route, Response response) {
            return Authenticator.lambda$static$0(route, response);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Request lambda$static$0(Route route, Response response) throws IOException {
        return null;
    }

    Request authenticate(Route route, Response response) throws IOException;
}
