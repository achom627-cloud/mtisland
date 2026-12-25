package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jh5 {
    public static final float a = (dj6.k / 2.0f) + 16.0f;

    public static final void a(long j, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1954347021);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i | (ra3Var.f(lu4Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            int i3 = st6.a;
            o70.a(r48.d(ln8.e(nt6.e(nt6.n(lu4Var, 2.0f), 38.4f), t86.a(50)), j, ej9.a), ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new pd(j, lu4Var, i);
        }
    }

    public static final long b(ra3 ra3Var) {
        Context context = (Context) ra3Var.j(id.b);
        Object obj = (Configuration) ra3Var.j(id.a);
        boolean zF = ra3Var.f(obj) | ra3Var.f(context);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = j33.b(ef1.b(0.4f, sh9.a(context).A), ra3Var);
        }
        return ((ef1) objO).a;
    }

    public static final boolean c(z83 z83Var, List list, int i) {
        list.getClass();
        z83Var.getClass();
        return i > 0 && z83Var.n(list.get(i)) != z83Var.n(list.get(i - 1));
    }
}
