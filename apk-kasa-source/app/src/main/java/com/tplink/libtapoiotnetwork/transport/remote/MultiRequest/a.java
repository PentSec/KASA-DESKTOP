package com.tplink.libtapoiotnetwork.transport.remote.MultiRequest;

import android.text.TextUtils;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.transport.remote.MultiRequest.RequestMethod;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ze0.g;

/* JADX INFO: compiled from: MultiRequestQueue.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile CopyOnWriteArrayList<TPIoTRequest> f67997a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile ArrayList<TPIoTRequest> f67998b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<TPIoTRequest, List<g<TPIoTResponse>>> f67999c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.tplink.libtapoiotnetwork.transport.remote.MultiRequest.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MultiRequestQueue.java */
    static /* synthetic */ class C0412a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f68000a;

        static {
            int[] iArr = new int[RequestMethod.RequestMethodType.values().length];
            f68000a = iArr;
            try {
                iArr[RequestMethod.RequestMethodType.REPLACE_DIRECT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68000a[RequestMethod.RequestMethodType.REPLACE_COMBINE_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68000a[RequestMethod.RequestMethodType.NOT_REPLACE_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private TPIoTRequest c() {
        TPIoTRequest tPIoTRequest = new TPIoTRequest();
        MultiRequestBean multiRequestBean = new MultiRequestBean();
        tPIoTRequest.setMethod("multipleRequest");
        ArrayList arrayList = new ArrayList();
        this.f67998b.clear();
        if (!this.f67997a.isEmpty()) {
            if (!RequestMethod.b(this.f67997a.get(0).getMethod())) {
                TPIoTRequest tPIoTRequest2 = this.f67997a.get(0);
                this.f67998b.add(this.f67997a.remove(0));
                return tPIoTRequest2;
            }
            Iterator<TPIoTRequest> it = this.f67997a.iterator();
            while (it.hasNext() && arrayList.size() <= 3) {
                TPIoTRequest next = it.next();
                if (RequestMethod.b(next.getMethod()) && !j(arrayList, next)) {
                    q(arrayList, next);
                    this.f67997a.remove(0);
                }
            }
        }
        this.f67998b.addAll(arrayList);
        multiRequestBean.setRequests(arrayList);
        tPIoTRequest.setParams(multiRequestBean);
        return tPIoTRequest;
    }

    private boolean d(TPIoTRequest tPIoTRequest, TPIoTRequest tPIoTRequest2) {
        if (this.f67999c.isEmpty()) {
            return false;
        }
        List<g<TPIoTResponse>> list = this.f67999c.get(tPIoTRequest);
        List<g<TPIoTResponse>> list2 = this.f67999c.get(tPIoTRequest2);
        if (list == null) {
            return false;
        }
        list.addAll(list2);
        this.f67999c.remove(tPIoTRequest2);
        return true;
    }

    private Object e(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return obj;
        }
        Class<?> cls = obj.getClass();
        Class<?> cls2 = obj2.getClass();
        Field[] declaredFields = cls.getDeclaredFields();
        Field[] declaredFields2 = cls2.getDeclaredFields();
        for (int i11 = 0; i11 < declaredFields.length; i11++) {
            Field field = declaredFields[i11];
            Field field2 = declaredFields2[i11];
            field.setAccessible(true);
            field2.setAccessible(true);
            try {
                if (field.get(obj) != null) {
                    field2.set(obj2, field.get(obj));
                }
            } catch (IllegalAccessException | IllegalArgumentException e11) {
                e11.printStackTrace();
            }
        }
        return obj2;
    }

    private void f(Throwable th2, TPIoTRequest tPIoTRequest) {
        List<g<TPIoTResponse>> list = this.f67999c.get(tPIoTRequest);
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<g<TPIoTResponse>> it = list.iterator();
        while (it.hasNext()) {
            it.next().onError(th2);
        }
    }

    private void g(TPIoTResponse tPIoTResponse, TPIoTRequest tPIoTRequest) {
        List<g<TPIoTResponse>> list = this.f67999c.get(tPIoTRequest);
        if (list == null || list.size() == 0) {
            return;
        }
        for (g<TPIoTResponse> gVar : list) {
            gVar.onNext(tPIoTResponse);
            gVar.onComplete();
        }
    }

    private boolean j(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        return TextUtils.equals(RequestMethod.a(tPIoTRequest.getMethod()).toString(), RequestMethod.RequestMethodType.NOT_REPLACE_TYPE.toString()) && k(list, tPIoTRequest);
    }

    private boolean k(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list != null && !list.isEmpty()) {
            Iterator<TPIoTRequest> it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getMethod(), tPIoTRequest.getMethod())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void o(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list.isEmpty()) {
            list.add(tPIoTRequest);
            return;
        }
        Iterator<TPIoTRequest> it = list.iterator();
        while (it.hasNext()) {
            TPIoTRequest next = it.next();
            if (TextUtils.equals(next.getMethod(), tPIoTRequest.getMethod())) {
                it.remove();
                tPIoTRequest.setParams(e(tPIoTRequest.getParams(), next.getParams()));
                d(tPIoTRequest, next);
            }
        }
        list.add(tPIoTRequest);
    }

    private void p(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        if (list.isEmpty()) {
            list.add(tPIoTRequest);
            return;
        }
        for (TPIoTRequest tPIoTRequest2 : list) {
            if (TextUtils.equals(tPIoTRequest2.getMethod(), tPIoTRequest.getMethod()) && d(tPIoTRequest2, tPIoTRequest)) {
                return;
            }
        }
        list.add(tPIoTRequest);
    }

    private void q(List<TPIoTRequest> list, TPIoTRequest tPIoTRequest) {
        int i11 = C0412a.f68000a[RequestMethod.a(tPIoTRequest.getMethod()).ordinal()];
        if (i11 == 1) {
            p(list, tPIoTRequest);
            return;
        }
        if (i11 == 2) {
            o(list, tPIoTRequest);
        } else if (i11 != 3) {
            list.add(tPIoTRequest);
        } else {
            list.add(tPIoTRequest);
        }
    }

    public void a(TPIoTRequest tPIoTRequest) {
        this.f67997a.add(tPIoTRequest);
    }

    public void b(TPIoTRequest tPIoTRequest, List<g<TPIoTResponse>> list) {
        this.f67999c.put(tPIoTRequest, list);
    }

    public synchronized TPIoTRequest h() {
        return c();
    }

    public boolean i() {
        return this.f67997a.isEmpty();
    }

    public boolean l() {
        Iterator<TPIoTRequest> it = this.f67998b.iterator();
        while (it.hasNext()) {
            if (!RequestMethod.b(it.next().getMethod())) {
                return false;
            }
        }
        return true;
    }

    public void m(Throwable th2) {
        if (this.f67998b.isEmpty() || this.f67999c.isEmpty()) {
            return;
        }
        Iterator<TPIoTRequest> it = this.f67998b.iterator();
        while (it.hasNext()) {
            TPIoTRequest next = it.next();
            f(th2, next);
            it.remove();
            this.f67999c.remove(next);
        }
    }

    public void n(TPIoTResponse tPIoTResponse) {
        if (this.f67998b.isEmpty() || this.f67999c.isEmpty()) {
            return;
        }
        g(tPIoTResponse, this.f67998b.get(0));
        this.f67999c.remove(this.f67998b.remove(0));
    }
}
