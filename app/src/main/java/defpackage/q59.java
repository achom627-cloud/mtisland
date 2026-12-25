package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q59 {
    public static final ij1 a = new ij1(-1443310343, false, new yj1(15));

    public static final void a(rb7 rb7Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(2080741862);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(rb7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            u19.a(rb7Var, ij1Var, ra3Var, i2 & 126);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ai1(rb7Var, ij1Var, i, i3);
        }
    }

    public static final void b(int i, ra3 ra3Var, q05 q05Var, m85 m85Var) {
        m85 m85Var2;
        int i2;
        m85 m85Var3;
        q05Var.getClass();
        ra3Var.c0(1163372535);
        int i3 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-113);
                    m85Var3 = (m85) fz8.c(m26.a(m85.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-113);
                m85Var3 = m85Var;
            }
            ra3Var.q();
            xl4.b(m85Var3.i, q05Var, ra3Var, (i2 << 3) & 112);
            m85Var2 = m85Var3;
            g69.b(i29.c(1816274495, new z65(q05Var, m85Var2, (List) a5a.b(m85Var3.s, kr2.U, null, ra3Var, 112, 2).getValue(), (Context) ra3Var.j(id.b), a5a.c(m85Var3.q, ra3Var), 0), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            m85Var2 = m85Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new us4(q05Var, m85Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0056 -> B:26:0x007b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006b -> B:25:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x00a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.ob0 r17, java.io.OutputStream r18, long r19, defpackage.sp1 r21) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q59.c(ob0, java.io.OutputStream, long, sp1):java.lang.Object");
    }
}
