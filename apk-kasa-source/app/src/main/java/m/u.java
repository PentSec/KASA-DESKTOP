package m;

import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: MaskParser.java */
/* JADX INFO: loaded from: classes.dex */
class u {
    static Mask a(JsonReader jsonReader, com.airbnb.lottie.e eVar) throws IOException {
        String strL;
        jsonReader.c();
        Mask.MaskMode maskMode = null;
        j.h hVarK = null;
        j.d dVarH = null;
        boolean zI = false;
        while (jsonReader.g()) {
            strL = jsonReader.l();
            strL.hashCode();
            switch (strL) {
                case "o":
                    dVarH = d.h(jsonReader, eVar);
                    break;
                case "pt":
                    hVarK = d.k(jsonReader, eVar);
                    break;
                case "inv":
                    zI = jsonReader.i();
                    break;
                case "mode":
                    String strM = jsonReader.m();
                    strM.hashCode();
                    switch (strM) {
                        case "a":
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case "i":
                            eVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case "s":
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            n.f.c("Unknown mask mode " + strL + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.s();
                    break;
            }
        }
        jsonReader.e();
        return new Mask(maskMode, hVarK, dVarH, zI);
    }
}
