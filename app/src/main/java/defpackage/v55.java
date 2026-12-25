package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v55 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ String V;
    public final /* synthetic */ fg1 W;
    public final /* synthetic */ hd7 X;

    public /* synthetic */ v55(String str, fg1 fg1Var, hd7 hd7Var) {
        this.V = str;
        this.W = fg1Var;
        this.X = hd7Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        ra3 ra3Var;
        ra3 ra3Var2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = u64.M0;
        iu4 iu4Var = iu4.b;
        fg1 fg1Var = this.W;
        String str = this.V;
        switch (i) {
            case 0:
                n93 n93Var = (n93) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                n93Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var3.h(n93Var) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(x83Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, sn4VarD);
                    t58.e(m7a.Z, ra3Var3, qk5VarL);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD);
                    if (str.length() == 0) {
                        ra3Var3.a0(-819890404);
                        nc7.b(p6a.c(R.string.quick_note_title_hint, ra3Var3), null, ef1.b(0.6f, fg1Var.s), null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, rc9.u(this.X), ra3Var3, 0, 0, 131066);
                        ra3 ra3Var4 = ra3Var3;
                        ra3Var4.p(false);
                        ra3Var = ra3Var4;
                    } else {
                        ra3 ra3Var5 = ra3Var3;
                        ra3Var5.a0(-819727995);
                        ra3Var5.p(false);
                        ra3Var = ra3Var5;
                    }
                    n93Var.k(ra3Var, Integer.valueOf(iIntValue & 14));
                    ra3Var.p(true);
                }
                break;
            default:
                n93 n93Var2 = (n93) obj;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                n93Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var6.h(n93Var2) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (!ra3Var6.R(i2 & 1, (i2 & 19) != 18)) {
                    ra3Var6.U();
                } else {
                    sn4 sn4VarD2 = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL2 = ra3Var6.l();
                    lu4 lu4VarD2 = x29.d(ra3Var6, iu4Var);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(x83Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(m7a.a0, ra3Var6, sn4VarD2);
                    t58.e(m7a.Z, ra3Var6, qk5VarL2);
                    t58.e(m7a.b0, ra3Var6, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var6);
                    t58.e(m7a.Y, ra3Var6, lu4VarD2);
                    if (str.length() == 0) {
                        ra3Var6.a0(60556407);
                        ra3 ra3Var7 = ra3Var6;
                        nc7.b(p6a.c(R.string.quick_note_title_hint, ra3Var7), null, ef1.b(0.6f, fg1Var.s), null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, this.X, ra3Var7, 0, 0, 131066);
                        ra3Var7.p(false);
                        ra3Var2 = ra3Var7;
                    } else {
                        ra3 ra3Var8 = ra3Var6;
                        ra3Var8.a0(60702479);
                        ra3Var8.p(false);
                        ra3Var2 = ra3Var8;
                    }
                    n93Var2.k(ra3Var2, Integer.valueOf(i2 & 14));
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ v55(String str, hd7 hd7Var, fg1 fg1Var) {
        this.V = str;
        this.X = hd7Var;
        this.W = fg1Var;
    }
}
