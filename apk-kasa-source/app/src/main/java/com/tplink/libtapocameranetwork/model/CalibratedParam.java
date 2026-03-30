package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*Be\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0015\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003Ju\u0010\"\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R*\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013¨\u0006+"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CalibratedParam;", "", "caliParamsK_0", "Ljava/util/ArrayList;", "", "caliParamsD_0", "caliParamsK_1", "caliParamsD_1", "caliParamsK", "", "caliParamsD", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;[D[D)V", "getCaliParamsD", "()[D", "setCaliParamsD", "([D)V", "getCaliParamsD_0", "()Ljava/util/ArrayList;", "setCaliParamsD_0", "(Ljava/util/ArrayList;)V", "getCaliParamsD_1", "setCaliParamsD_1", "getCaliParamsK", "setCaliParamsK", "getCaliParamsK_0", "setCaliParamsK_0", "getCaliParamsK_1", "setCaliParamsK_1", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CalibratedParam {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private double[] caliParamsD;

    @z3.c("cali_params_d_0")
    private ArrayList<ArrayList<Double>> caliParamsD_0;

    @z3.c("cali_params_d_1")
    private ArrayList<ArrayList<Double>> caliParamsD_1;
    private double[] caliParamsK;

    @z3.c("cali_params_k_0")
    private ArrayList<ArrayList<Double>> caliParamsK_0;

    @z3.c("cali_params_k_1")
    private ArrayList<ArrayList<Double>> caliParamsK_1;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CalibratedParam$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/CalibratedParam;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<CalibratedParam> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ CalibratedParam fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public CalibratedParam fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_CALIBRATED_PARAM.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    CalibratedParam calibratedParam = (CalibratedParam) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), CalibratedParam.class);
                    calibratedParam.setCaliParamsK(new double[9]);
                    calibratedParam.setCaliParamsD(new double[5]);
                    Iterator<ArrayList<Double>> it2 = calibratedParam.getCaliParamsK_0().iterator();
                    int i11 = 0;
                    int i12 = 0;
                    while (it2.hasNext()) {
                        for (Double item : it2.next()) {
                            double[] caliParamsK = calibratedParam.getCaliParamsK();
                            j.g(item, "item");
                            caliParamsK[i12] = item.doubleValue();
                            i12++;
                        }
                    }
                    Iterator<ArrayList<Double>> it3 = calibratedParam.getCaliParamsD_0().iterator();
                    while (it3.hasNext()) {
                        for (Double item2 : it3.next()) {
                            double[] caliParamsD = calibratedParam.getCaliParamsD();
                            j.g(item2, "item");
                            caliParamsD[i11] = item2.doubleValue();
                            i11++;
                        }
                    }
                    return calibratedParam;
                }
            }
            return null;
        }
    }

    public CalibratedParam(ArrayList<ArrayList<Double>> caliParamsK_0, ArrayList<ArrayList<Double>> caliParamsD_0, ArrayList<ArrayList<Double>> caliParamsK_1, ArrayList<ArrayList<Double>> caliParamsD_1, double[] caliParamsK, double[] caliParamsD) {
        j.h(caliParamsK_0, "caliParamsK_0");
        j.h(caliParamsD_0, "caliParamsD_0");
        j.h(caliParamsK_1, "caliParamsK_1");
        j.h(caliParamsD_1, "caliParamsD_1");
        j.h(caliParamsK, "caliParamsK");
        j.h(caliParamsD, "caliParamsD");
        this.caliParamsK_0 = caliParamsK_0;
        this.caliParamsD_0 = caliParamsD_0;
        this.caliParamsK_1 = caliParamsK_1;
        this.caliParamsD_1 = caliParamsD_1;
        this.caliParamsK = caliParamsK;
        this.caliParamsD = caliParamsD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalibratedParam copy$default(CalibratedParam calibratedParam, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, double[] dArr, double[] dArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = calibratedParam.caliParamsK_0;
        }
        if ((i11 & 2) != 0) {
            arrayList2 = calibratedParam.caliParamsD_0;
        }
        ArrayList arrayList5 = arrayList2;
        if ((i11 & 4) != 0) {
            arrayList3 = calibratedParam.caliParamsK_1;
        }
        ArrayList arrayList6 = arrayList3;
        if ((i11 & 8) != 0) {
            arrayList4 = calibratedParam.caliParamsD_1;
        }
        ArrayList arrayList7 = arrayList4;
        if ((i11 & 16) != 0) {
            dArr = calibratedParam.caliParamsK;
        }
        double[] dArr3 = dArr;
        if ((i11 & 32) != 0) {
            dArr2 = calibratedParam.caliParamsD;
        }
        return calibratedParam.copy(arrayList, arrayList5, arrayList6, arrayList7, dArr3, dArr2);
    }

    public final ArrayList<ArrayList<Double>> component1() {
        return this.caliParamsK_0;
    }

    public final ArrayList<ArrayList<Double>> component2() {
        return this.caliParamsD_0;
    }

    public final ArrayList<ArrayList<Double>> component3() {
        return this.caliParamsK_1;
    }

    public final ArrayList<ArrayList<Double>> component4() {
        return this.caliParamsD_1;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double[] getCaliParamsK() {
        return this.caliParamsK;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double[] getCaliParamsD() {
        return this.caliParamsD;
    }

    public final CalibratedParam copy(ArrayList<ArrayList<Double>> caliParamsK_0, ArrayList<ArrayList<Double>> caliParamsD_0, ArrayList<ArrayList<Double>> caliParamsK_1, ArrayList<ArrayList<Double>> caliParamsD_1, double[] caliParamsK, double[] caliParamsD) {
        j.h(caliParamsK_0, "caliParamsK_0");
        j.h(caliParamsD_0, "caliParamsD_0");
        j.h(caliParamsK_1, "caliParamsK_1");
        j.h(caliParamsD_1, "caliParamsD_1");
        j.h(caliParamsK, "caliParamsK");
        j.h(caliParamsD, "caliParamsD");
        return new CalibratedParam(caliParamsK_0, caliParamsD_0, caliParamsK_1, caliParamsD_1, caliParamsK, caliParamsD);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalibratedParam)) {
            return false;
        }
        CalibratedParam calibratedParam = (CalibratedParam) other;
        return j.c(this.caliParamsK_0, calibratedParam.caliParamsK_0) && j.c(this.caliParamsD_0, calibratedParam.caliParamsD_0) && j.c(this.caliParamsK_1, calibratedParam.caliParamsK_1) && j.c(this.caliParamsD_1, calibratedParam.caliParamsD_1) && j.c(this.caliParamsK, calibratedParam.caliParamsK) && j.c(this.caliParamsD, calibratedParam.caliParamsD);
    }

    public final double[] getCaliParamsD() {
        return this.caliParamsD;
    }

    public final ArrayList<ArrayList<Double>> getCaliParamsD_0() {
        return this.caliParamsD_0;
    }

    public final ArrayList<ArrayList<Double>> getCaliParamsD_1() {
        return this.caliParamsD_1;
    }

    public final double[] getCaliParamsK() {
        return this.caliParamsK;
    }

    public final ArrayList<ArrayList<Double>> getCaliParamsK_0() {
        return this.caliParamsK_0;
    }

    public final ArrayList<ArrayList<Double>> getCaliParamsK_1() {
        return this.caliParamsK_1;
    }

    public int hashCode() {
        return (((((((((this.caliParamsK_0.hashCode() * 31) + this.caliParamsD_0.hashCode()) * 31) + this.caliParamsK_1.hashCode()) * 31) + this.caliParamsD_1.hashCode()) * 31) + Arrays.hashCode(this.caliParamsK)) * 31) + Arrays.hashCode(this.caliParamsD);
    }

    public final void setCaliParamsD(double[] dArr) {
        j.h(dArr, "<set-?>");
        this.caliParamsD = dArr;
    }

    public final void setCaliParamsD_0(ArrayList<ArrayList<Double>> arrayList) {
        j.h(arrayList, "<set-?>");
        this.caliParamsD_0 = arrayList;
    }

    public final void setCaliParamsD_1(ArrayList<ArrayList<Double>> arrayList) {
        j.h(arrayList, "<set-?>");
        this.caliParamsD_1 = arrayList;
    }

    public final void setCaliParamsK(double[] dArr) {
        j.h(dArr, "<set-?>");
        this.caliParamsK = dArr;
    }

    public final void setCaliParamsK_0(ArrayList<ArrayList<Double>> arrayList) {
        j.h(arrayList, "<set-?>");
        this.caliParamsK_0 = arrayList;
    }

    public final void setCaliParamsK_1(ArrayList<ArrayList<Double>> arrayList) {
        j.h(arrayList, "<set-?>");
        this.caliParamsK_1 = arrayList;
    }

    public String toString() {
        return "CalibratedParam(caliParamsK_0=" + this.caliParamsK_0 + ", caliParamsD_0=" + this.caliParamsD_0 + ", caliParamsK_1=" + this.caliParamsK_1 + ", caliParamsD_1=" + this.caliParamsD_1 + ", caliParamsK=" + Arrays.toString(this.caliParamsK) + ", caliParamsD=" + Arrays.toString(this.caliParamsD) + ')';
    }
}
