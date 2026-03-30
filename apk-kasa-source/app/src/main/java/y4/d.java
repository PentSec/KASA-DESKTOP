package y4;

import com.jayway.jsonpath.InvalidPathException;
import com.jayway.jsonpath.internal.filter.LogicalOperator;
import com.jayway.jsonpath.internal.filter.RelationalOperator;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import w4.e;
import y4.g;

/* JADX INFO: compiled from: FilterCompiler.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f93040b = LoggerFactory.getLogger((Class<?>) d.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x4.a f93041a;

    /* JADX INFO: compiled from: FilterCompiler.java */
    private static final class b extends w4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w4.e f93042a;

        @Override // w4.e
        public boolean a(e.a aVar) {
            return this.f93042a.a(aVar);
        }

        public String toString() {
            String string = this.f93042a.toString();
            if (string.startsWith("(")) {
                return "[?" + string + "]";
            }
            return "[?(" + string + ")]";
        }

        private b(w4.e eVar) {
            this.f93042a = eVar;
        }
    }

    private d(String str) {
        String strTrim = str.trim();
        if (!strTrim.startsWith("[") || !strTrim.endsWith("]")) {
            throw new InvalidPathException("Filter must start with '[' and end with ']'. " + strTrim);
        }
        String strTrim2 = strTrim.substring(1, strTrim.length() - 1).trim();
        if (!strTrim2.startsWith("?")) {
            throw new InvalidPathException("Filter must start with '[?' and end with ']'. " + strTrim2);
        }
        String strTrim3 = strTrim2.substring(1).trim();
        if (strTrim3.startsWith("(") && strTrim3.endsWith(")")) {
            this.f93041a = new x4.a(strTrim3);
            return;
        }
        throw new InvalidPathException("Filter must start with '[?(' and end with ')]'. " + strTrim3);
    }

    public static w4.c a(String str) {
        return new b(new d(str).b());
    }

    private boolean c(int i11) {
        int iM;
        if (this.f93041a.b() == ')' && (iM = this.f93041a.m()) != -1 && this.f93041a.a(iM) == '(') {
            for (int i12 = iM - 1; this.f93041a.g(i12) && i12 > i11; i12--) {
                if (this.f93041a.a(i12) == '.') {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(char c11) {
        return c11 == '<' || c11 == '>' || c11 == '=' || c11 == '~' || c11 == '!';
    }

    private g.b e() {
        int iZ = this.f93041a.z();
        int iZ2 = this.f93041a.b() == 't' ? this.f93041a.z() + 3 : this.f93041a.z() + 4;
        if (!this.f93041a.g(iZ2)) {
            throw new InvalidPathException("Expected boolean literal");
        }
        CharSequence charSequenceG = this.f93041a.G(iZ, iZ2 + 1);
        if (!charSequenceG.equals("true") && !charSequenceG.equals("false")) {
            throw new InvalidPathException("Expected boolean literal");
        }
        this.f93041a.h(charSequenceG.length());
        f93040b.trace("BooleanLiteral from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(iZ2), charSequenceG);
        return g.k(charSequenceG);
    }

    private f f() {
        g gVarR = r();
        try {
            return new f(gVarR, p(), r());
        } catch (InvalidPathException unused) {
            this.f93041a.E(this.f93041a.z());
            g.C0806g c0806gF = gVarR.f();
            g.C0806g c0806gI = c0806gF.I(c0806gF.M());
            return new f(c0806gI, RelationalOperator.EXISTS, c0806gI.f().M() ? g.f93050b : g.f93051c);
        }
    }

    private g.d g() {
        int iZ = this.f93041a.z();
        char cB = this.f93041a.b();
        char c11 = cB == '[' ? ']' : '}';
        x4.a aVar = this.f93041a;
        int iJ = aVar.j(aVar.z(), cB, c11, true, false);
        if (iJ == -1) {
            throw new InvalidPathException("String not closed. Expected ' in " + this.f93041a);
        }
        this.f93041a.E(iJ + 1);
        x4.a aVar2 = this.f93041a;
        CharSequence charSequenceG = aVar2.G(iZ, aVar2.z());
        f93040b.trace("JsonLiteral from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z()), charSequenceG);
        return g.m(charSequenceG);
    }

    private g h() {
        char cB = this.f93041a.F().b();
        return cB != '\"' ? cB != '\'' ? cB != '-' ? cB != '/' ? cB != '[' ? cB != 'f' ? cB != 'n' ? cB != 't' ? cB != '{' ? m() : g() : e() : l() : e() : g() : o() : m() : q('\'') : q(StringUtil.DOUBLE_QUOTE);
    }

    private c i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(j());
        while (true) {
            int iZ = this.f93041a.z();
            try {
                this.f93041a.D(LogicalOperator.AND.getOperatorString());
                arrayList.add(j());
            } catch (InvalidPathException unused) {
                this.f93041a.E(iZ);
                return 1 == arrayList.size() ? (c) arrayList.get(0) : e.b(arrayList);
            }
        }
    }

    private c j() {
        if (!this.f93041a.F().c('(')) {
            return f();
        }
        this.f93041a.C('(');
        c cVarK = k();
        this.f93041a.C(')');
        return cVarK;
    }

    private c k() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(i());
        while (true) {
            int iZ = this.f93041a.z();
            try {
                this.f93041a.D(LogicalOperator.OR.getOperatorString());
                arrayList.add(i());
            } catch (InvalidPathException unused) {
                this.f93041a.E(iZ);
                return 1 == arrayList.size() ? (c) arrayList.get(0) : e.c(arrayList);
            }
        }
    }

    private g.e l() {
        int iZ = this.f93041a.z();
        if (this.f93041a.b() == 'n') {
            x4.a aVar = this.f93041a;
            if (aVar.g(aVar.z() + 3)) {
                x4.a aVar2 = this.f93041a;
                CharSequence charSequenceG = aVar2.G(aVar2.z(), this.f93041a.z() + 4);
                if ("null".equals(charSequenceG.toString())) {
                    f93040b.trace("NullLiteral from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z() + 3), charSequenceG);
                    this.f93041a.h(charSequenceG.length());
                    return g.o();
                }
            }
        }
        throw new InvalidPathException("Expected <null> value");
    }

    private g.f m() {
        int iZ = this.f93041a.z();
        while (this.f93041a.f()) {
            x4.a aVar = this.f93041a;
            if (!aVar.o(aVar.z())) {
                break;
            }
            this.f93041a.h(1);
        }
        x4.a aVar2 = this.f93041a;
        CharSequence charSequenceG = aVar2.G(iZ, aVar2.z());
        f93040b.trace("NumberLiteral from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z()), charSequenceG);
        return g.p(charSequenceG);
    }

    private g.C0806g n() {
        char cA = this.f93041a.A();
        int iZ = this.f93041a.z();
        this.f93041a.h(1);
        while (this.f93041a.f()) {
            if (this.f93041a.b() == '[') {
                x4.a aVar = this.f93041a;
                int iJ = aVar.j(aVar.z(), '[', ']', true, false);
                if (iJ == -1) {
                    throw new InvalidPathException("Square brackets does not match in filter " + this.f93041a);
                }
                this.f93041a.E(iJ + 1);
            }
            boolean z11 = this.f93041a.b() == ')' && !(this.f93041a.b() == ')' && c(iZ));
            if (!this.f93041a.f() || d(this.f93041a.b()) || this.f93041a.b() == ' ' || z11) {
                break;
            }
            this.f93041a.h(1);
        }
        boolean z12 = cA != '!';
        x4.a aVar2 = this.f93041a;
        return g.q(aVar2.G(iZ, aVar2.z()), false, z12);
    }

    private g.h o() {
        int iZ = this.f93041a.z();
        int iT = this.f93041a.t('/');
        if (iT == -1) {
            throw new InvalidPathException("Pattern not closed. Expected / in " + this.f93041a);
        }
        int i11 = iT + 1;
        if (this.f93041a.g(i11) && this.f93041a.a(i11) == 'i') {
            iT = i11;
        }
        this.f93041a.E(iT + 1);
        x4.a aVar = this.f93041a;
        CharSequence charSequenceG = aVar.G(iZ, aVar.z());
        f93040b.trace("PatternNode from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z()), charSequenceG);
        return g.r(charSequenceG);
    }

    private RelationalOperator p() {
        int iZ = this.f93041a.F().z();
        if (d(this.f93041a.b())) {
            while (this.f93041a.f() && d(this.f93041a.b())) {
                this.f93041a.h(1);
            }
        } else {
            while (this.f93041a.f() && this.f93041a.b() != ' ') {
                this.f93041a.h(1);
            }
        }
        x4.a aVar = this.f93041a;
        CharSequence charSequenceG = aVar.G(iZ, aVar.z());
        f93040b.trace("Operator from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z() - 1), charSequenceG);
        return RelationalOperator.fromString(charSequenceG.toString());
    }

    private g.j q(char c11) {
        int iZ = this.f93041a.z();
        int iT = this.f93041a.t(c11);
        if (iT != -1) {
            this.f93041a.E(iT + 1);
            x4.a aVar = this.f93041a;
            CharSequence charSequenceG = aVar.G(iZ, aVar.z());
            f93040b.trace("StringLiteral from {} to {} -> [{}]", Integer.valueOf(iZ), Integer.valueOf(this.f93041a.z()), charSequenceG);
            return g.t(charSequenceG, true);
        }
        throw new InvalidPathException("String literal does not have matching quotes. Expected " + c11 + " in " + this.f93041a);
    }

    private g r() {
        char cB = this.f93041a.F().b();
        if (cB != '!') {
            return cB != '$' ? cB != '@' ? h() : n() : n();
        }
        this.f93041a.h(1);
        char cB2 = this.f93041a.F().b();
        if (cB2 == '$') {
            return n();
        }
        if (cB2 == '@') {
            return n();
        }
        throw new InvalidPathException(String.format("Unexpected character: %c", '!'));
    }

    public w4.e b() {
        try {
            c cVarK = k();
            this.f93041a.F();
            if (!this.f93041a.f()) {
                return cVarK;
            }
            x4.a aVar = this.f93041a;
            throw new InvalidPathException(String.format("Expected end of filter expression instead of: %s", aVar.G(aVar.z(), this.f93041a.q())));
        } catch (InvalidPathException e11) {
            throw e11;
        } catch (Exception unused) {
            throw new InvalidPathException("Failed to parse filter: " + this.f93041a + ", error on position: " + this.f93041a.z() + ", char: " + this.f93041a.b());
        }
    }
}
