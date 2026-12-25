package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jn4 {
    public static final i07 a = new i07(new e04(19));

    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    public static final void a(fg1 fg1Var, gv4 gv4Var, tp6 tp6Var, ck7 ck7Var, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        tp6 tp6Var2;
        tp6 tp6Var3;
        long j;
        boolean zE;
        Object objO;
        ra3Var.c0(904511636);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(fg1Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(gv4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                tp6Var2 = tp6Var;
                int i4 = ra3Var.f(tp6Var2) ? 256 : 128;
                i3 |= i4;
            } else {
                tp6Var2 = tp6Var;
            }
            i3 |= i4;
        } else {
            tp6Var2 = tp6Var;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.f(ck7Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 16384 : 8192;
        }
        int i5 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            ra3Var.W();
            int i6 = i & 1;
            i07 i07Var = a;
            if (i6 == 0 || ra3Var.A()) {
                if ((i2 & 4) != 0) {
                    tp6Var3 = ((hn4) ra3Var.j(i07Var)).c;
                }
                ra3Var.q();
                hn4 hn4Var = new hn4(fg1Var, ck7Var, tp6Var3, gv4Var);
                v76 v76VarA = k76.a(0L, null, 255);
                j = fg1Var.a;
                zE = ra3Var.e(j);
                objO = ra3Var.O();
                if (zE || objO == wk1.a) {
                    objO = new bd7(j, ef1.b(0.4f, j));
                    ra3Var.k0(objO);
                }
                e39.b(new gx5[]{i07Var.a(hn4Var), nu3.a.a(v76VarA), cd7.a.a((bd7) objO)}, i29.c(-1750539308, new in4(ck7Var, ij1Var, i5), ra3Var), ra3Var, 56);
            } else {
                ra3Var.U();
            }
            tp6Var3 = tp6Var2;
            ra3Var.q();
            hn4 hn4Var2 = new hn4(fg1Var, ck7Var, tp6Var3, gv4Var);
            v76 v76VarA2 = k76.a(0L, null, 255);
            j = fg1Var.a;
            zE = ra3Var.e(j);
            objO = ra3Var.O();
            if (zE) {
                objO = new bd7(j, ef1.b(0.4f, j));
                ra3Var.k0(objO);
            } else {
                objO = new bd7(j, ef1.b(0.4f, j));
                ra3Var.k0(objO);
            }
            e39.b(new gx5[]{i07Var.a(hn4Var2), nu3.a.a(v76VarA2), cd7.a.a((bd7) objO)}, i29.c(-1750539308, new in4(ck7Var, ij1Var, i5), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
            tp6Var3 = tp6Var2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rt(fg1Var, gv4Var, tp6Var3, ck7Var, ij1Var, i, i2, 2);
        }
    }

    public static final void b(fg1 fg1Var, tp6 tp6Var, ck7 ck7Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(-449719819);
        int i2 = (ra3Var.f(fg1Var) ? 4 : 2) | i | (ra3Var.f(tp6Var) ? 32 : 16) | (ra3Var.f(ck7Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i3 = i2 & 14;
            int i4 = i2 << 3;
            a(fg1Var, ((hn4) ra3Var.j(a)).d, tp6Var, ck7Var, ij1Var, ra3Var, (i4 & 7168) | i3 | (i4 & 896) | 24576, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(fg1Var, tp6Var, ck7Var, ij1Var, i, 14);
        }
    }
}
