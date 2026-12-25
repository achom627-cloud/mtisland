package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aj5 implements Comparable {
    public static final String V;
    public final ic0 U;

    static {
        String str = File.separator;
        str.getClass();
        V = str;
    }

    public aj5(ic0 ic0Var) {
        ic0Var.getClass();
        this.U = ic0Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = c.a(this);
        ic0 ic0Var = this.U;
        if (iA == -1) {
            iA = 0;
        } else if (iA < ic0Var.d() && ic0Var.i(iA) == 92) {
            iA++;
        }
        int iD = ic0Var.d();
        int i = iA;
        while (iA < iD) {
            if (ic0Var.i(iA) == 47 || ic0Var.i(iA) == 92) {
                arrayList.add(ic0Var.o(i, iA));
                i = iA + 1;
            }
            iA++;
        }
        if (i < ic0Var.d()) {
            arrayList.add(ic0Var.o(i, ic0Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        ic0 ic0Var = c.a;
        ic0 ic0VarP = this.U;
        int iK = ic0.k(ic0VarP, ic0Var);
        if (iK == -1) {
            iK = ic0.k(ic0VarP, c.b);
        }
        if (iK != -1) {
            ic0VarP = ic0.p(ic0VarP, iK + 1, 0, 2);
        } else if (f() != null && ic0VarP.d() == 2) {
            ic0VarP = ic0.X;
        }
        return ic0VarP.s();
    }

    public final aj5 c() {
        ic0 ic0Var = c.d;
        ic0 ic0Var2 = this.U;
        if (oz3.d(ic0Var2, ic0Var)) {
            return null;
        }
        ic0 ic0Var3 = c.a;
        if (oz3.d(ic0Var2, ic0Var3)) {
            return null;
        }
        ic0 ic0Var4 = c.b;
        if (oz3.d(ic0Var2, ic0Var4)) {
            return null;
        }
        ic0 ic0Var5 = c.e;
        ic0Var2.getClass();
        ic0Var5.getClass();
        int iD = ic0Var2.d();
        byte[] bArr = ic0Var5.U;
        if (ic0Var2.l(iD - bArr.length, ic0Var5, bArr.length) && (ic0Var2.d() == 2 || ic0Var2.l(ic0Var2.d() - 3, ic0Var3, 1) || ic0Var2.l(ic0Var2.d() - 3, ic0Var4, 1))) {
            return null;
        }
        int iK = ic0.k(ic0Var2, ic0Var3);
        if (iK == -1) {
            iK = ic0.k(ic0Var2, ic0Var4);
        }
        if (iK == 2 && f() != null) {
            if (ic0Var2.d() == 3) {
                return null;
            }
            return new aj5(ic0.p(ic0Var2, 0, 3, 1));
        }
        if (iK == 1) {
            ic0Var4.getClass();
            if (ic0Var2.l(0, ic0Var4, ic0Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new aj5(ic0Var);
            }
            return iK == 0 ? new aj5(ic0.p(ic0Var2, 0, 1, 1)) : new aj5(ic0.p(ic0Var2, 0, iK, 1));
        }
        if (ic0Var2.d() == 2) {
            return null;
        }
        return new aj5(ic0.p(ic0Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        aj5 aj5Var = (aj5) obj;
        aj5Var.getClass();
        return this.U.compareTo(aj5Var.U);
    }

    public final aj5 d(aj5 aj5Var) {
        aj5Var.getClass();
        ic0 ic0Var = aj5Var.U;
        int iA = c.a(this);
        ic0 ic0Var2 = this.U;
        aj5 aj5Var2 = iA == -1 ? null : new aj5(ic0Var2.o(0, iA));
        int iA2 = c.a(aj5Var);
        if (!oz3.d(aj5Var2, iA2 == -1 ? null : new aj5(ic0Var.o(0, iA2)))) {
            e83.u("Paths of different roots cannot be relative to each other: ", this, " and ", aj5Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = aj5Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && oz3.d(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && ic0Var2.d() == ic0Var.d()) {
            return sv4.l(".", false);
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(c.e) != -1) {
            e83.u("Impossible relative path to resolve: ", this, " and ", aj5Var);
            return null;
        }
        if (oz3.d(ic0Var, c.d)) {
            return this;
        }
        c90 c90Var = new c90();
        ic0 ic0VarC = c.c(aj5Var);
        if (ic0VarC == null && (ic0VarC = c.c(this)) == null) {
            ic0VarC = c.f(V);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            c90Var.V(c.e);
            c90Var.V(ic0VarC);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            c90Var.V((ic0) arrayListA.get(i));
            c90Var.V(ic0VarC);
            i++;
        }
        return c.d(c90Var, false);
    }

    public final aj5 e(String str) {
        str.getClass();
        c90 c90Var = new c90();
        c90Var.u0(str);
        return c.b(this, c.d(c90Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof aj5) && oz3.d(((aj5) obj).U, this.U);
    }

    public final Character f() {
        ic0 ic0Var = c.a;
        ic0 ic0Var2 = this.U;
        if (ic0.g(ic0Var2, ic0Var) != -1 || ic0Var2.d() < 2 || ic0Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) ic0Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final File toFile() {
        return new File(this.U.s());
    }

    public final String toString() {
        return this.U.s();
    }
}
