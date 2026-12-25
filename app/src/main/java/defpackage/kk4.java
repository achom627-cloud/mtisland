package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kk4 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ b46 V;
    public final /* synthetic */ dt7 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ al4 Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ List b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ q05 d0;
    public final /* synthetic */ List e0;
    public final /* synthetic */ List f0;
    public final /* synthetic */ qz6 g0;

    public kk4(List list, b46 b46Var, dt7 dt7Var, oy4 oy4Var, al4 al4Var, oy4 oy4Var2, oy4 oy4Var3, List list2, boolean z, q05 q05Var, List list3, List list4, qz6 qz6Var) {
        this.U = list;
        this.V = b46Var;
        this.W = dt7Var;
        this.X = oy4Var;
        this.Y = al4Var;
        this.Z = oy4Var2;
        this.a0 = oy4Var3;
        this.b0 = list2;
        this.c0 = z;
        this.d0 = q05Var;
        this.e0 = list3;
        this.f0 = list4;
        this.g0 = qz6Var;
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
            nk4 nk4Var = (nk4) this.U.get(iIntValue);
            ra3Var.a0(671307985);
            ix9.a(q74Var, this.V, nk4Var.U, null, false, null, i29.c(-602614205, new ik4(this.W, this.X, this.Y, this.Z, this.a0, nk4Var, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0), ra3Var), ra3Var, (i & 14) | 1572864);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
