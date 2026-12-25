package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lj6 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ q05 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ gr1 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ dt7 d0;
    public final /* synthetic */ z83 e0;
    public final /* synthetic */ List f0;

    public lj6(List list, List list2, long j, long j2, q05 q05Var, boolean z, oy4 oy4Var, gr1 gr1Var, Context context, dt7 dt7Var, z83 z83Var, List list3) {
        this.U = list;
        this.V = list2;
        this.W = j;
        this.X = j2;
        this.Y = q05Var;
        this.Z = z;
        this.a0 = oy4Var;
        this.b0 = gr1Var;
        this.c0 = context;
        this.d0 = dt7Var;
        this.e0 = z83Var;
        this.f0 = list3;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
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
            int i2 = i & 126;
            ra3Var.a0(-340915142);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarA = q74.a(q74Var, iu4Var);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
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
            ih5 ih5Var = (ih5) df1.I(iIntValue, this.V);
            if (ih5Var == null || !ih5Var.b || iIntValue <= 0) {
                ra3Var.a0(-346732182);
            } else {
                ra3Var.a0(1235738600);
                jh5.a(this.W, ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var, 0);
            }
            ra3Var.p(false);
            h1a.d(this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, Integer.valueOf(iIntValue), ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var, (i2 >> 3) & 14, 0);
            ra3Var.p(true);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
