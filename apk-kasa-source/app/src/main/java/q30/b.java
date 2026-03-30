package q30;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResult;
import com.tplink.iot.cloud.bean.thing.result.SubThingSettingResultListResult;
import com.tplink.libbasenetwork.bean.sub.common.ChildResponseData;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import df0.l;
import df0.n;
import java.util.ArrayList;
import java.util.List;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: RxUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: RxUtils.java */
    class a<T> implements u<TPIoTResponse, IoTResult<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f86976a;

        /* JADX INFO: renamed from: q30.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RxUtils.java */
        class C0687a implements l<TPIoTResponse, IoTResult<T>> {
            C0687a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTResult<T> apply(TPIoTResponse tPIoTResponse) throws Exception {
                IoTResult<T> ioTResult = (IoTResult) xc0.b.b(tPIoTResponse.getResult(), new de0.a(IoTResult.class, new Class[]{a.this.f86976a}, null));
                if (ioTResult == null) {
                    ioTResult = new IoTResult<>();
                }
                if (ioTResult.getErrCode() == 0) {
                    return ioTResult;
                }
                throw new IoTException(ioTResult.getErrCode(), ioTResult.getMsg());
            }
        }

        /* JADX INFO: renamed from: q30.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RxUtils.java */
        class C0688b implements n<TPIoTResponse> {
            C0688b() {
            }

            @Override // df0.n
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean test(TPIoTResponse tPIoTResponse) throws Exception {
                if (tPIoTResponse.getErrorCode() == 0) {
                    return true;
                }
                throw new TPGeneralNetworkException(tPIoTResponse.getErrorCode(), tPIoTResponse.getErrorMsg());
            }
        }

        a(Class cls) {
            this.f86976a = cls;
        }

        @Override // ze0.u
        public t<IoTResult<T>> a(q<TPIoTResponse> qVar) {
            return qVar.N(new C0688b()).i0(new C0687a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: q30.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RxUtils.java */
    class C0689b<T> implements u<h, IoTSubResponse<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f86980b;

        /* JADX INFO: renamed from: q30.b$b$a */
        /* JADX INFO: compiled from: RxUtils.java */
        class a implements l<h, IoTSubResponse<T>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IoTSubResponse<T> apply(h hVar) throws Exception {
                try {
                    j jVarF = hVar.f().s("responseData").f();
                    if (jVarF == null) {
                        throw new IoTException(1200, null);
                    }
                    for (h hVar2 : jVarF.f().s("result").f().s("responses").e()) {
                        if (TextUtils.equals(hVar2.f().s(FirebaseAnalytics.Param.METHOD).j(), C0689b.this.f86979a)) {
                            int iC = hVar2.f().s("error_code").c();
                            if (iC == 0) {
                                return new IoTSubResponse<>(iC, C0689b.this.f86979a, xc0.b.b(hVar2.f().s("result") != null ? hVar2.f().s("result").toString() : null, C0689b.this.f86980b));
                            }
                            throw new IoTException(iC, null);
                        }
                    }
                    throw new IoTException(-1, null);
                } catch (Exception e11) {
                    if (e11 instanceof IoTException) {
                        throw e11;
                    }
                    throw new IoTException(-1, null);
                }
            }
        }

        C0689b(String str, Class cls) {
            this.f86979a = str;
            this.f86980b = cls;
        }

        @Override // ze0.u
        public t<IoTSubResponse<T>> a(q<h> qVar) {
            return qVar == null ? q.L(new IoTTransportException(1200)) : qVar.i0(new a());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: RxUtils.java */
    class c<T> implements u<h, List<ChildResponseData<IoTSubResponse<T>>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f86982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f86983b;

        /* JADX INFO: compiled from: RxUtils.java */
        class a implements l<h, List<ChildResponseData<IoTSubResponse<T>>>> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ChildResponseData<IoTSubResponse<T>>> apply(h hVar) throws Exception {
                try {
                    com.google.gson.e eVarE = hVar.f().s("responses").e();
                    if (eVarE == null) {
                        throw new IoTException(1200, null);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (h hVar2 : eVarE) {
                        String strJ = hVar2.f().s("device_id").j();
                        j jVarF = hVar2.f().s("responseData").f();
                        if (c.this.f86982a.equals(jVarF.f().s(FirebaseAnalytics.Param.METHOD).j())) {
                            int iC = jVarF.f().s("error_code").c();
                            if (iC != 0) {
                                throw new IoTException(iC, null);
                            }
                            arrayList.add(new ChildResponseData(new IoTSubResponse(iC, c.this.f86982a, xc0.b.b(jVarF.f().s("result") != null ? jVarF.f().s("result").toString() : null, c.this.f86983b)), strJ));
                        }
                    }
                    return arrayList;
                } catch (Exception e11) {
                    if (e11 instanceof IoTException) {
                        throw e11;
                    }
                    throw new IoTException(-1, null);
                }
            }
        }

        c(String str, Class cls) {
            this.f86982a = str;
            this.f86983b = cls;
        }

        @Override // ze0.u
        public t<List<ChildResponseData<IoTSubResponse<T>>>> a(q<h> qVar) {
            return qVar == null ? q.L(new IoTTransportException(1200)) : qVar.i0(new a());
        }
    }

    /* JADX INFO: compiled from: RxUtils.java */
    class d extends com.google.gson.reflect.a<ChildResponseData<IoTSubResponse<h>>> {
        d() {
        }
    }

    @NonNull
    public static <T> IoTSubResponse<T> a(@Nullable SubThingSettingResultListResult subThingSettingResultListResult, int i11, Class<T> cls) throws Exception {
        if (subThingSettingResultListResult == null) {
            throw new IoTTransportException(1200);
        }
        List<SubThingSettingResult> resultList = subThingSettingResultListResult.getResultList();
        if (!(resultList != null && i11 >= 0 && i11 < resultList.size())) {
            throw new IoTException(-1, "ResultList doesn't contain the result of index " + i11 + ".");
        }
        try {
            ChildResponseData childResponseData = (ChildResponseData) xc0.b.a(resultList.get(i11).getResult(), new d().getType());
            if (childResponseData == null || childResponseData.getResponseData() == null) {
                throw new IoTException(-1, "Null ChildResponseData.");
            }
            IoTSubResponse ioTSubResponse = (IoTSubResponse) childResponseData.getResponseData();
            int errorCode = ioTSubResponse.getErrorCode();
            if (errorCode == 0) {
                return new IoTSubResponse<>(errorCode, null, xc0.b.a((h) ioTSubResponse.getResult(), cls));
            }
            throw new IoTException(errorCode, null);
        } catch (Exception unused) {
            throw new IoTException(-1, "Parse ChildResponseData Error.");
        }
    }

    public static <T> u<h, List<ChildResponseData<IoTSubResponse<T>>>> b(String str, Class<T> cls) {
        return new c(str, cls);
    }

    public static <T> u<TPIoTResponse, IoTResult<T>> c(Class<T> cls) {
        return new a(cls);
    }

    public static <T> u<h, IoTSubResponse<T>> d(String str, Class<T> cls) {
        return new C0689b(str, cls);
    }
}
