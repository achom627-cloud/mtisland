package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final ic0 a;
    public static final ic0 b;
    public static final ic0 c;
    public static final ic0 d;
    public static final ic0 e;

    static {
        ic0 ic0Var = ic0.X;
        a = cn2.u("/");
        b = cn2.u("\\");
        c = cn2.u("/\\");
        d = cn2.u(".");
        e = cn2.u("..");
    }

    public static final int a(aj5 aj5Var) {
        ic0 ic0Var = aj5Var.U;
        if (ic0Var.d() != 0) {
            if (ic0Var.i(0) != 47) {
                if (ic0Var.i(0) == 92) {
                    if (ic0Var.d() > 2 && ic0Var.i(1) == 92) {
                        ic0 ic0Var2 = b;
                        ic0Var2.getClass();
                        int iF = ic0Var.f(2, ic0Var2.h());
                        return iF == -1 ? ic0Var.d() : iF;
                    }
                } else if (ic0Var.d() > 2 && ic0Var.i(1) == 58 && ic0Var.i(2) == 92) {
                    char cI = (char) ic0Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final aj5 b(aj5 aj5Var, aj5 aj5Var2, boolean z) {
        aj5Var2.getClass();
        if (a(aj5Var2) != -1 || aj5Var2.f() != null) {
            return aj5Var2;
        }
        ic0 ic0VarC = c(aj5Var);
        if (ic0VarC == null && (ic0VarC = c(aj5Var2)) == null) {
            ic0VarC = f(aj5.V);
        }
        c90 c90Var = new c90();
        c90Var.V(aj5Var.U);
        if (c90Var.V > 0) {
            c90Var.V(ic0VarC);
        }
        c90Var.V(aj5Var2.U);
        return d(c90Var, z);
    }

    public static final ic0 c(aj5 aj5Var) {
        ic0 ic0Var = aj5Var.U;
        ic0 ic0Var2 = a;
        if (ic0.g(ic0Var, ic0Var2) != -1) {
            return ic0Var2;
        }
        ic0 ic0Var3 = aj5Var.U;
        ic0 ic0Var4 = b;
        if (ic0.g(ic0Var3, ic0Var4) != -1) {
            return ic0Var4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:0x013c  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e A[EDGE_INSN: B:98:0x011e->B:81:0x011e BREAK  A[LOOP:1: B:53:0x00b9->B:112:0x00b9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x010c A[SYNTHETIC] */
    public static final aj5 d(c90 c90Var, boolean z) throws EOFException {
        ic0 ic0Var;
        long j;
        char cR;
        boolean z2;
        ArrayList arrayList;
        boolean zJ;
        ic0 ic0Var2;
        int size;
        int i;
        long jY;
        ic0 ic0VarU;
        ic0 ic0Var3;
        c90 c90Var2 = new c90();
        ic0 ic0VarE = null;
        int i2 = 0;
        while (true) {
            ic0 ic0Var4 = a;
            ic0Var4.getClass();
            if (!c90Var.E(0L, ic0Var4, ic0Var4.d())) {
                ic0Var = b;
                ic0Var.getClass();
                if (!c90Var.E(0L, ic0Var, ic0Var.d())) {
                    break;
                }
            }
            byte b2 = c90Var.readByte();
            if (ic0VarE == null) {
                ic0VarE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && oz3.d(ic0VarE, ic0Var);
        ic0 ic0Var5 = c;
        if (z3) {
            ic0VarE.getClass();
            c90Var2.V(ic0VarE);
            c90Var2.V(ic0VarE);
        } else {
            if (i2 <= 0) {
                long jY2 = c90Var.y(ic0Var5);
                if (ic0VarE == null) {
                    ic0VarE = jY2 == -1 ? f(aj5.V) : e(c90Var.r(jY2));
                }
                if (oz3.d(ic0VarE, ic0Var) && c90Var.V >= 2) {
                    j = -1;
                    if (c90Var.r(1L) == 58 && (('a' <= (cR = (char) c90Var.r(0L)) && cR < '{') || ('A' <= cR && cR < '['))) {
                        if (jY2 == 2) {
                            c90Var2.a0(3L, c90Var);
                        } else {
                            c90Var2.a0(2L, c90Var);
                        }
                    }
                }
                if (c90Var2.V > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zJ = c90Var.J();
                    ic0Var2 = d;
                    if (!zJ) {
                        break;
                    }
                    jY = c90Var.y(ic0Var5);
                    if (jY == j) {
                        ic0VarU = c90Var.u(c90Var.V);
                    } else {
                        ic0VarU = c90Var.u(jY);
                        c90Var.readByte();
                    }
                    ic0Var3 = e;
                    if (oz3.d(ic0VarU, ic0Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || oz3.d(df1.P(arrayList), ic0Var3)))) {
                                arrayList.add(ic0VarU);
                            } else if (!z3 || arrayList.size() != 1) {
                                df1.b0(arrayList);
                            }
                        }
                    } else if (oz3.d(ic0VarU, ic0Var2) && !oz3.d(ic0VarU, ic0.X)) {
                        arrayList.add(ic0VarU);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        c90Var2.V(ic0VarE);
                    }
                    c90Var2.V((ic0) arrayList.get(i));
                }
                if (c90Var2.V == 0) {
                    c90Var2.V(ic0Var2);
                }
                return new aj5(c90Var2.u(c90Var2.V));
            }
            ic0VarE.getClass();
            c90Var2.V(ic0VarE);
        }
        j = -1;
        if (c90Var2.V > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zJ = c90Var.J();
            ic0Var2 = d;
            if (!zJ) {
                break;
                break;
            }
            jY = c90Var.y(ic0Var5);
            if (jY == j) {
                ic0VarU = c90Var.u(c90Var.V);
            } else {
                ic0VarU = c90Var.u(jY);
                c90Var.readByte();
            }
            ic0Var3 = e;
            if (oz3.d(ic0VarU, ic0Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(ic0VarU);
            } else if (oz3.d(ic0VarU, ic0Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                c90Var2.V(ic0VarE);
            }
            c90Var2.V((ic0) arrayList.get(i));
        }
        if (c90Var2.V == 0) {
            c90Var2.V(ic0Var2);
        }
        return new aj5(c90Var2.u(c90Var2.V));
    }

    public static final ic0 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        ev2.o(kq5.n("not a directory separator: ", b2));
        return null;
    }

    public static final ic0 f(String str) {
        if (oz3.d(str, "/")) {
            return a;
        }
        if (oz3.d(str, "\\")) {
            return b;
        }
        ev2.o(hi0.k("not a directory separator: ", str));
        return null;
    }
}
