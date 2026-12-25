package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e81 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ pg1 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ dt7 a0;
    public final /* synthetic */ n93 b0;

    public e81(List list, long j, boolean z, pg1 pg1Var, qz6 qz6Var, boolean z2, dt7 dt7Var, n93 n93Var) {
        this.U = list;
        this.V = j;
        this.W = z;
        this.X = pg1Var;
        this.Y = qz6Var;
        this.Z = z2;
        this.a0 = dt7Var;
        this.b0 = n93Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        iu4 iu4Var;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            ff1 ff1Var = (ff1) this.U.get(iIntValue);
            ra3Var.a0(316308463);
            boolean z = ff1Var.a == this.V && this.W;
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            List list = this.X.g;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = mg.Z;
                ra3Var.k0(objO);
            }
            if (jh5.c((z83) objO, list, iIntValue)) {
                ra3Var.a0(-943782711);
                iu4Var = iu4Var2;
                jh5.a(((ef1) this.Y.getValue()).a, ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var, 0);
            } else {
                iu4Var = iu4Var2;
                ra3Var.a0(807591601);
            }
            ra3Var.p(false);
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = px.X;
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            dt7 dt7Var = this.a0;
            boolean zH = ra3Var.h(dt7Var);
            n93 n93Var = this.b0;
            boolean zF = zH | ra3Var.f(n93Var) | ra3Var.h(ff1Var);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new c81(dt7Var, n93Var, ff1Var, 0);
                ra3Var.k0(objO3);
            }
            jf9.a(lu4VarM, ff1Var, false, this.Z, z, x83Var, (x83) objO3, null, ra3Var, 197056, 128);
            ra3Var.p(true);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
