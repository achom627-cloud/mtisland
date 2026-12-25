package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends x1 {
    public static z1 e;
    public static final k56 f = k56.V;
    public static final k56 g = k56.U;
    public sc7 c;
    public sk6 d;

    @Override // defpackage.x1
    public final int[] f(int i) {
        int iE;
        if (j().length() > 0 && i < j().length()) {
            try {
                sk6 sk6Var = this.d;
                if (sk6Var == null) {
                    oz3.i("node");
                    throw null;
                }
                x16 x16VarG = sk6Var.g();
                int iRound = Math.round(x16VarG.d - x16VarG.b);
                if (i <= 0) {
                    i = 0;
                }
                sc7 sc7Var = this.c;
                if (sc7Var == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                int iD = sc7Var.b.d(i);
                sc7 sc7Var2 = this.c;
                if (sc7Var2 == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                float f2 = sc7Var2.b.f(iD) + iRound;
                sc7 sc7Var3 = this.c;
                if (sc7Var3 == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                vv4 vv4Var = sc7Var3.b;
                float f3 = vv4Var.f(vv4Var.f - 1);
                sc7 sc7Var4 = this.c;
                if (f2 < f3) {
                    if (sc7Var4 == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    iE = sc7Var4.b.e(f2);
                } else {
                    if (sc7Var4 == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    iE = sc7Var4.b.f;
                }
                return i(i, s(iE - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.x1
    public final int[] q(int i) {
        int iE;
        if (j().length() > 0 && i > 0) {
            try {
                sk6 sk6Var = this.d;
                if (sk6Var == null) {
                    oz3.i("node");
                    throw null;
                }
                x16 x16VarG = sk6Var.g();
                int iRound = Math.round(x16VarG.d - x16VarG.b);
                int length = j().length();
                if (length <= i) {
                    i = length;
                }
                sc7 sc7Var = this.c;
                if (sc7Var == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                int iD = sc7Var.b.d(i);
                sc7 sc7Var2 = this.c;
                if (sc7Var2 == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                float f2 = sc7Var2.b.f(iD) - iRound;
                if (f2 > 0.0f) {
                    sc7 sc7Var3 = this.c;
                    if (sc7Var3 == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    iE = sc7Var3.b.e(f2);
                } else {
                    iE = 0;
                }
                if (i == j().length() && iE < iD) {
                    iE++;
                }
                return i(s(iE, f), i);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    public final int s(int i, k56 k56Var) {
        sc7 sc7Var = this.c;
        if (sc7Var == null) {
            oz3.i("layoutResult");
            throw null;
        }
        int iG = sc7Var.g(i);
        sc7 sc7Var2 = this.c;
        if (sc7Var2 == null) {
            oz3.i("layoutResult");
            throw null;
        }
        k56 k56VarH = sc7Var2.h(iG);
        sc7 sc7Var3 = this.c;
        if (k56Var != k56VarH) {
            if (sc7Var3 != null) {
                return sc7Var3.g(i);
            }
            oz3.i("layoutResult");
            throw null;
        }
        if (sc7Var3 != null) {
            return sc7Var3.b.c(i, false) - 1;
        }
        oz3.i("layoutResult");
        throw null;
    }
}
