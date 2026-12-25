package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface zl1 {
    static td5 A(zl1 zl1Var, zl1 zl1Var2) {
        if (zl1Var == null && zl1Var2 == null) {
            return td5.W;
        }
        zx4 zx4VarG = zl1Var2 != null ? zx4.g(zl1Var2) : zx4.e();
        if (zl1Var != null) {
            Iterator it = zl1Var.f().iterator();
            while (it.hasNext()) {
                x(zx4VarG, zl1Var2, zl1Var, (fw) it.next());
            }
        }
        return td5.d(zx4VarG);
    }

    static void x(zx4 zx4Var, zl1 zl1Var, zl1 zl1Var2, fw fwVar) {
        if (!Objects.equals(fwVar, os3.v)) {
            zx4Var.q(fwVar, zl1Var2.b(fwVar), zl1Var2.h(fwVar));
            return;
        }
        e56 e56Var = (e56) zl1Var2.c(fwVar, null);
        e56 e56Var2 = (e56) zl1Var.c(fwVar, null);
        yl1 yl1VarB = zl1Var2.b(fwVar);
        if (e56Var == null) {
            e56Var = e56Var2;
        } else if (e56Var2 != null) {
            hu4 hu4Var = e56Var2.a;
            f56 f56Var = e56Var2.b;
            hu4 hu4Var2 = e56Var.a;
            if (hu4Var2 != null) {
                hu4Var = hu4Var2;
            }
            f56 f56Var2 = e56Var.b;
            if (f56Var2 != null) {
                f56Var = f56Var2;
            }
            e56Var = new e56(hu4Var, f56Var);
        }
        zx4Var.q(fwVar, yl1VarB, e56Var);
    }

    boolean a(fw fwVar);

    yl1 b(fw fwVar);

    Object c(fw fwVar, Object obj);

    Set f();

    Object h(fw fwVar);

    Set i(fw fwVar);

    Object j(fw fwVar, yl1 yl1Var);

    void k(d11 d11Var);
}
