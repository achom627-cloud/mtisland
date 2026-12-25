package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vu9 {
    public static final /* synthetic */ int a = 0;

    public static final void a(final mo6 mo6Var, final long j, final long j2, final int i, ra3 ra3Var, final int i2) {
        ra3Var.c0(-397527074);
        int i3 = i2 | (ra3Var.f(mo6Var) ? 4 : 2) | (ra3Var.e(j) ? 32 : 16) | (ra3Var.e(j2) ? 256 : 128) | (ra3Var.d(i) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = st6.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = r48.d(nt6.i(iu4Var, 48.0f), j, mo6Var);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            uq3.b(r89.b(i, ra3Var, (i3 >> 9) & 14), null, nt6.i(iu4Var, 22.0f), j2, ra3Var, 440 | ((i3 << 3) & 7168), 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(j, j2, i, i2) { // from class: nj7
                public final /* synthetic */ long V;
                public final /* synthetic */ long W;
                public final /* synthetic */ int X;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    vu9.a(this.U, this.V, this.W, this.X, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final q08 b(long j) {
        return new q08((int) j, (int) (j >> 32));
    }

    public static final void c(long j, long j2, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-49892915);
        int i2 = i | (ra3Var2.e(j) ? 4 : 2) | (ra3Var2.e(j2) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            qz6 qz6VarB = at6.b(j, null, "twoPreviewFg", ra3Var2, (i2 & 14) | 384, 10);
            qz6 qz6VarB2 = at6.b(j2, null, "twoPreviewBg", ra3Var, ((i2 >> 3) & 14) | 384, 10);
            lu4 lu4VarK = ze9.k(nt6.c, 16.0f, 0.0f, 2);
            f96 f96VarA = e96.a(new ls(8.0f, true, new ev2(2)), ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            a(t86.a, ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB.getValue()).a, R.drawable.ic_plus, ra3Var, 0);
            z09 z09Var = en4.a;
            a(n58.g(z09.l(), ra3Var), ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB.getValue()).a, R.drawable.ic_big_check, ra3Var, 0);
            k74 k74Var = new k74(1.0f, true);
            int i3 = st6.a;
            lu4 lu4VarD2 = r48.d(nt6.e(k74Var, 48.0f), ((ef1) qz6VarB2.getValue()).a, t86.a(100));
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            nc7.b(p6a.c(R.string.dialog_confirm, ra3Var), ze9.k(iu4.b, 12.0f, 0.0f, 2), ((ef1) qz6VarB.getValue()).a, null, 0L, null, null, 0L, new z87(3), 0L, 2, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.m, ra3Var, 48, 24960, 109560);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ju1(i, j, j2);
        }
    }
}
