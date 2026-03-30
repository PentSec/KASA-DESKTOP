package m;

import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: compiled from: DocumentDataParser.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements j0<DocumentData> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f82177a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final JsonReader.a f82178b = JsonReader.a.a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    private h() {
    }

    @Override // m.j0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DocumentData a(JsonReader jsonReader, float f11) throws IOException {
        DocumentData.Justification justification = DocumentData.Justification.CENTER;
        jsonReader.c();
        DocumentData.Justification justification2 = justification;
        String strM = null;
        String strM2 = null;
        float fJ = 0.0f;
        float fJ2 = 0.0f;
        float fJ3 = 0.0f;
        float fJ4 = 0.0f;
        int iK = 0;
        int iD = 0;
        int iD2 = 0;
        boolean zI = true;
        while (jsonReader.g()) {
            switch (jsonReader.q(f82178b)) {
                case 0:
                    strM = jsonReader.m();
                    break;
                case 1:
                    strM2 = jsonReader.m();
                    break;
                case 2:
                    fJ = (float) jsonReader.j();
                    break;
                case 3:
                    int iK2 = jsonReader.k();
                    justification2 = DocumentData.Justification.CENTER;
                    if (iK2 <= justification2.ordinal() && iK2 >= 0) {
                        justification2 = DocumentData.Justification.values()[iK2];
                    }
                    break;
                case 4:
                    iK = jsonReader.k();
                    break;
                case 5:
                    fJ2 = (float) jsonReader.j();
                    break;
                case 6:
                    fJ3 = (float) jsonReader.j();
                    break;
                case 7:
                    iD = p.d(jsonReader);
                    break;
                case 8:
                    iD2 = p.d(jsonReader);
                    break;
                case 9:
                    fJ4 = (float) jsonReader.j();
                    break;
                case 10:
                    zI = jsonReader.i();
                    break;
                default:
                    jsonReader.r();
                    jsonReader.s();
                    break;
            }
        }
        jsonReader.e();
        return new DocumentData(strM, strM2, fJ, justification2, iK, fJ2, fJ3, iD, iD2, fJ4, zI);
    }
}
