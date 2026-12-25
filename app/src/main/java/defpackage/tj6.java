package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tj6 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ dt7 X;
    public final /* synthetic */ n93 Y;
    public final /* synthetic */ z83 Z;
    public final /* synthetic */ z83 a0;

    public tj6(List list, long j, boolean z, dt7 dt7Var, n93 n93Var, z83 z83Var, z83 z83Var2) {
        this.U = list;
        this.V = j;
        this.W = z;
        this.X = dt7Var;
        this.Y = n93Var;
        this.Z = z83Var;
        this.a0 = z83Var2;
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
            if1 if1Var = (if1) this.U.get(iIntValue);
            ra3Var.a0(24368077);
            boolean z = if1Var.a == this.V && !this.W;
            lu4 lu4VarM = ze9.m(iu4.b, 16.0f, 0.0f, 0.0f, 0.0f, 14);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = px.h0;
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            dt7 dt7Var = this.X;
            boolean zH = ra3Var.h(dt7Var);
            n93 n93Var = this.Y;
            boolean zF = zH | ra3Var.f(n93Var) | ra3Var.h(if1Var);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                objO2 = new sj6(dt7Var, n93Var, if1Var, 1);
                ra3Var.k0(objO2);
            }
            long j = if1Var.a;
            mf9.b(lu4VarM, if1Var, z, x83Var, (x83) objO2, u89.b(new j61(this.Z, j, 2), new j61(this.a0, j, 3)), ra3Var, 3136, 0);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
