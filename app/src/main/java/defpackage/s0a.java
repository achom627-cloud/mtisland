package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0a {
    public static final /* synthetic */ int a = 0;

    public static final r53 a(m56... m56VarArr) {
        List listAsList = Arrays.asList(m56VarArr);
        listAsList.getClass();
        return new r53(listAsList);
    }

    public static final void b(sk6 sk6Var, int i, me6 me6Var) {
        ty4 ty4Var = new ty4(new sk6[16]);
        List listI = sk6Var.i(false, false);
        while (true) {
            ty4Var.g(ty4Var.W, listI);
            while (true) {
                int i2 = ty4Var.W;
                if (i2 == 0) {
                    return;
                }
                sk6 sk6Var2 = (sk6) ty4Var.n(i2 - 1);
                boolean zG = wr9.g(sk6Var2);
                nk6 nk6Var = sk6Var2.d;
                hy4 hy4Var = nk6Var.U;
                if (!zG && !hy4Var.c(wk6.j)) {
                    z35 z35VarD = sk6Var2.d();
                    if (z35VarD == null) {
                        throw uq1.f("Expected semantics node to have a coordinator.");
                    }
                    px3 px3VarD = j6a.d(g8a.b(z35VarD, true));
                    if (px3VarD.a < px3VarD.c && px3VarD.b < px3VarD.d) {
                        Object objG = nk6Var.U.g(mk6.e);
                        if (objG == null) {
                            objG = null;
                        }
                        n93 n93Var = (n93) objG;
                        Object objG2 = hy4Var.g(wk6.w);
                        le6 le6Var = (le6) (objG2 != null ? objG2 : null);
                        if (n93Var == null || le6Var == null || ((Number) le6Var.b.c()).floatValue() <= 0.0f) {
                            listI = sk6Var2.i(false, false);
                        } else {
                            int i3 = 1 + i;
                            me6Var.n(new ne6(sk6Var2, i3, px3VarD, z35VarD));
                            b(sk6Var2, i3, me6Var);
                        }
                    }
                }
            }
        }
    }
}
