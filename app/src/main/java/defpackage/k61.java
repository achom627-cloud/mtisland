package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k61 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ k61(long j, ArrayList arrayList, int i, String str) {
        this.V = j;
        this.X = arrayList;
        this.W = i;
        this.Y = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                d86.a((lu4) obj4, this.W, this.V, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                ArrayList arrayList = (ArrayList) obj4;
                String str = (String) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var, 10.0f, 0.0f, 20.0f, 0.0f, 10);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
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
                    lu4 lu4VarI = nt6.i(iu4Var, d55.c);
                    final long j = this.V;
                    lu4 lu4VarD2 = r48.d(lu4VarI, ef1.b(0.18f, j), t86.a);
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
                    ln4.b(df1.H(arrayList), null, null, null, "notesButtonGesture", null, r29.a, ra3Var, 1597440, 46);
                    ra3Var.p(true);
                    h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                    k74 k74Var = new k74(1.0f, false);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD4 = x29.d(ra3Var, k74Var);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD4);
                    nc7.b(p6a.c(this.W, ra3Var), w48.j(), 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7.a(((hn4) ra3Var.j(jn4.a)).b.m, 0L, jaa.e(15.5d), null, null, 0L, 0L, new om5(), null, 0, 16252925), ra3Var, 48, 24576, 114684);
                    ln4.b(str, null, null, null, "notesButtonGestureText", null, i29.c(-1635818706, new p93() { // from class: c55
                        @Override // defpackage.p93
                        public final Object s(Object obj5, Object obj6, Object obj7, Object obj8) {
                            String str2 = (String) obj6;
                            ra3 ra3Var2 = (ra3) obj7;
                            int iIntValue2 = ((Integer) obj8).intValue();
                            ((lk) obj5).getClass();
                            str2.getClass();
                            if ((iIntValue2 & 48) == 0) {
                                iIntValue2 |= ra3Var2.f(str2) ? 32 : 16;
                            }
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                nc7.b(str2, iu4.b, ef1.b(0.8f, j), null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, hd7.a(((hn4) ra3Var2.j(jn4.a)).b.l, 0L, 0L, null, null, 0L, 0L, new om5(), null, 0, 16252927), ra3Var2, ((iIntValue2 >> 3) & 14) | 48, 24960, 110584);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1597440, 46);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ k61(lu4 lu4Var, int i, long j, z83 z83Var, int i2) {
        this.X = lu4Var;
        this.W = i;
        this.V = j;
        this.Y = z83Var;
    }
}
