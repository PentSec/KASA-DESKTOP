package y5;

import com.mchange.v1.util.c;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

/* JADX INFO: compiled from: DomParseUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: y5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DomParseUtils.java */
    static class C0807a implements NodeList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f93091a;

        C0807a(List list) {
            this.f93091a = list;
        }

        @Override // org.w3c.dom.NodeList
        public int getLength() {
            return this.f93091a.size();
        }

        @Override // org.w3c.dom.NodeList
        public Node item(int i11) {
            return (Node) this.f93091a.get(i11);
        }
    }

    public static String a(Element element, boolean z11) throws DOMException {
        StringBuffer stringBuffer = new StringBuffer();
        NodeList childNodes = element.getChildNodes();
        int length = childNodes.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            Node nodeItem = childNodes.item(i11);
            if (nodeItem instanceof Text) {
                stringBuffer.append(nodeItem.getNodeValue());
            }
        }
        String string = stringBuffer.toString();
        return z11 ? string.trim() : string;
    }

    public static NodeList b(Element element, String str) throws DOMException {
        ArrayList arrayList = new ArrayList();
        for (Node firstChild = element.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if ((firstChild instanceof Element) && ((Element) firstChild).getTagName().equals(str)) {
                arrayList.add(firstChild);
            }
        }
        return new C0807a(arrayList);
    }

    public static NodeList c(Element element, String str) throws DOMException {
        return b(element, str);
    }

    public static Element d(Element element, String str) throws DOMException {
        return e(element, str);
    }

    public static Element e(Element element, String str) throws DOMException {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        int length = elementsByTagName.getLength();
        c.b(length <= 1, "There is more than one (" + length + ") child with tag name: " + str + "!!!");
        if (length == 1) {
            return (Element) elementsByTagName.item(0);
        }
        return null;
    }
}
