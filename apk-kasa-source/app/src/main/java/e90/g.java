package e90;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.h;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import df0.l;
import java.lang.reflect.Type;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: RobotRxUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Gson f75011a = new Gson();

    public static <T> u<Response<T>, T> g() {
        return h(null);
    }

    public static <T> u<Response<T>, T> h(@Nullable final Request request) {
        return new u() { // from class: e90.a
            @Override // ze0.u
            public final t a(q qVar) {
                return g.r(request, qVar);
            }
        };
    }

    public static <T> u<Response<T>, Response<T>> i(@Nullable final Request request) {
        return new u() { // from class: e90.c
            @Override // ze0.u
            public final t a(q qVar) {
                return g.t(request, qVar);
            }
        };
    }

    public static <T> u<Response<T>, Response<T>> j() {
        return k(null);
    }

    public static <T> u<Response<T>, Response<T>> k(@Nullable final Request request) {
        return new u() { // from class: e90.b
            @Override // ze0.u
            public final t a(q qVar) {
                return g.v(request, qVar);
            }
        };
    }

    private static RobotException l(@Nullable Request request, @NonNull Response response) {
        String method = response.getMethod();
        if (TextUtils.isEmpty(method) && request != null) {
            method = request.getMethod();
        }
        StringBuilder sb2 = new StringBuilder();
        if (request != null) {
            sb2.append(request.toString());
        }
        sb2.append(response.toString());
        return new RobotException(response.getErrorCode(), method, sb2.toString());
    }

    public static <T> T m(h hVar, Class<T> cls) {
        return (T) f75011a.g(hVar, cls);
    }

    public static <T> T n(h hVar, Type type) {
        return (T) f75011a.h(hVar, type);
    }

    public static <T> T o(Object obj, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        Gson gson = f75011a;
        return (T) gson.l(gson.u(obj), cls);
    }

    @Nullable
    public static <T> T p(Object obj, Class<T> cls) {
        try {
            return (T) o(obj, cls);
        } catch (JsonParseException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t q(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response.getResult()) : q.L(l(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t r(final Request request, q qVar) {
        return qVar.P(new l() { // from class: e90.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return g.q(request, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t s(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response) : q.L(l(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t t(final Request request, q qVar) {
        return qVar.P(new l() { // from class: e90.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return g.s(request, (Response) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t u(Request request, Response response) throws Exception {
        return response.isSuccess() ? q.h0(response) : q.L(l(request, response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t v(final Request request, q qVar) {
        return qVar.P(new l() { // from class: e90.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return g.u(request, (Response) obj);
            }
        });
    }
}
