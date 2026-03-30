package t20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.net.CameraException;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: RxUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public final class m {
    public static <T> u<Response<T>, T> i() {
        return j(null);
    }

    public static <T> u<Response<T>, T> j(@Nullable final Request request) {
        return new u() { // from class: t20.e
            @Override // ze0.u
            public final t a(q qVar) {
                return m.r(request, qVar);
            }
        };
    }

    public static <T> u<Response<T>, Response<T>> k(@Nullable final Request request) {
        return new u() { // from class: t20.i
            @Override // ze0.u
            public final t a(q qVar) {
                return m.t(request, qVar);
            }
        };
    }

    public static <T> u<Response<T>, Response<T>> l() {
        return m(null);
    }

    public static <T> u<Response<T>, Response<T>> m(@Nullable final Request request) {
        return new u() { // from class: t20.j
            @Override // ze0.u
            public final t a(q qVar) {
                return m.v(request, qVar);
            }
        };
    }

    private static CameraException n(@Nullable Request request, @NonNull Response response) {
        String method = response.getMethod();
        if (TextUtils.isEmpty(method) && request != null) {
            method = request.getMethod();
        }
        StringBuilder sb2 = new StringBuilder();
        if (request != null) {
            sb2.append(request.toString());
        }
        sb2.append(response.toString());
        return new CameraException(response.getErrorCode(), method, sb2.toString());
    }

    public static u<Response, Boolean> o() {
        return p(null);
    }

    public static u<Response, Boolean> p(@Nullable final Request request) {
        return new u() { // from class: t20.f
            @Override // ze0.u
            public final t a(q qVar) {
                return m.x(request, qVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t q(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response.getResult()) : q.L(n(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t r(final Request request, q qVar) {
        return qVar.P(new df0.l() { // from class: t20.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return m.q(request, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t s(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response) : q.L(n(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t t(final Request request, q qVar) {
        return qVar.P(new df0.l() { // from class: t20.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return m.s(request, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t u(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response) : q.L(n(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t v(final Request request, q qVar) {
        return qVar.P(new df0.l() { // from class: t20.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return m.u(request, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t w(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(Boolean.TRUE) : q.L(n(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t x(final Request request, q qVar) {
        return qVar.U0(new df0.l() { // from class: t20.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return m.w(request, (Response) obj);
            }
        });
    }
}
