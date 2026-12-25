package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@r15("navigation")
public class p05 extends s15 {
    public final t15 c;

    public p05(t15 t15Var) {
        t15Var.getClass();
        this.c = t15Var;
    }

    @Override // defpackage.s15
    public final void d(List list, y05 y05Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uz4 uz4Var = (uz4) it.next();
            j05 j05Var = uz4Var.V;
            j05Var.getClass();
            m05 m05Var = (m05) j05Var;
            xn xnVar = m05Var.V;
            j26 j26Var = new j26();
            j26Var.U = uz4Var.b0.a();
            p01 p01Var = m05Var.Z;
            int i = p01Var.c;
            String str = (String) p01Var.f;
            if (i == 0 && str == null) {
                xnVar.getClass();
                String strValueOf = String.valueOf(xnVar.a);
                strValueOf.getClass();
                if (((m05) p01Var.b).V.a == 0) {
                    strValueOf = "the root navigation";
                }
                e83.f("no start destination defined via app:startDestination for ".concat(strValueOf));
                return;
            }
            j05 j05VarI = str != null ? p01Var.i(str, false) : (j05) ((hy6) p01Var.d).b(i);
            if (j05VarI == null) {
                if (((String) p01Var.e) == null) {
                    String strValueOf2 = (String) p01Var.f;
                    if (strValueOf2 == null) {
                        strValueOf2 = String.valueOf(p01Var.c);
                    }
                    p01Var.e = strValueOf2;
                }
                String str2 = (String) p01Var.e;
                str2.getClass();
                ev2.o(kq5.o("navigation destination ", str2, " is not a direct child of this NavGraph"));
                return;
            }
            xn xnVar2 = j05VarI.V;
            if (str != null) {
                if (!str.equals((String) xnVar2.e)) {
                    i05 i05VarE = xnVar2.e(str);
                    Bundle bundle = i05VarE != null ? i05VarE.V : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                        bundleA.putAll(bundle);
                        Bundle bundle2 = (Bundle) j26Var.U;
                        if (bundle2 != null) {
                            bundleA.putAll(bundle2);
                        }
                        j26Var.U = bundleA;
                    }
                }
                if (j05VarI.c().isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListC = o19.c(j05VarI.c(), new hc(9, j26Var));
                    if (!arrayListC.isEmpty()) {
                        e83.n("Cannot navigate to startDestination ", j05VarI, ". Missing required arguments [", arrayListC, 93);
                        return;
                    }
                }
            }
            this.c.b(j05VarI.U).d(qz8.k(b().b(j05VarI, j05VarI.b((Bundle) j26Var.U))), y05Var);
        }
    }

    @Override // defpackage.s15
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public m05 a() {
        return new m05(this);
    }
}
