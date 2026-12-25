package defpackage;

import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t25 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ t25(a01 a01Var, Resources resources, x25 x25Var, ht0 ht0Var, long j) {
        this.W = a01Var;
        this.X = resources;
        this.Y = x25Var;
        this.Z = ht0Var;
        this.V = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        double d;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                a01 a01Var = (a01) obj6;
                Resources resources = (Resources) obj5;
                x25 x25Var = (x25) obj4;
                ht0 ht0Var = (ht0) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                    return mm7Var;
                }
                int iOrdinal = a01Var.a.ordinal();
                long j = this.V;
                lo8 lo8Var = wk1.a;
                if (iOrdinal != 8) {
                    if (iOrdinal != 50) {
                        if (iOrdinal != 51) {
                            ra3Var.a0(2024274337);
                            ra3Var.p(false);
                            return mm7Var;
                        }
                        ra3Var.a0(2024271490);
                        x39.c(ht0Var.f, a01Var, j, x25Var, ra3Var, 0);
                        ra3Var.p(false);
                        return mm7Var;
                    }
                    ra3Var.a0(-1672726175);
                    boolean zF = ra3Var.f(resources) | ra3Var.d(x25Var.ordinal());
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        objO = q39.i(resources, x25Var);
                        ra3Var.k0(objO);
                    }
                    w25 w25VarJ = q39.j(j, x25Var, true);
                    resources.getClass();
                    f9a.c(ht0Var, false, a01Var, hi0.l(w25VarJ.a, " ", resources.getString(w25VarJ.b)), (String) objO, null, null, null, false, ra3Var, 48, 480);
                    ra3Var.p(false);
                    return mm7Var;
                }
                ra3Var.a0(-1672425568);
                x25Var.getClass();
                int iOrdinal2 = x25Var.ordinal();
                if (iOrdinal2 == 0) {
                    d = j * 8.0d;
                } else {
                    if (iOrdinal2 != 1) {
                        ev2.m();
                        return null;
                    }
                    d = j;
                }
                int iC = xu9.c((int) (d / 1000000.0d), 0, 999);
                Object objO2 = ra3Var.O();
                int[] iArr = objO2;
                if (objO2 == lo8Var) {
                    int[] iArr2 = {iC};
                    ra3Var.k0(iArr2);
                    iArr = iArr2;
                }
                int[] iArr3 = iArr;
                boolean zD = ra3Var.d(iC);
                Object objO3 = ra3Var.O();
                if (zD || objO3 == lo8Var) {
                    objO3 = iC < iArr3[0] ? d.V : d.U;
                    iArr3[0] = iC;
                    ra3Var.k0(objO3);
                }
                s69.b(new v85(iC, null, (d) objO3), ht0Var.f, a01Var, null, ra3Var, 0, 8);
                ra3Var.p(false);
                return mm7Var;
            default:
                ((Integer) obj2).getClass();
                xj9.a((String) obj6, (lu4) obj5, (x83) obj4, (x83) obj3, this.V, (ra3) obj, hv9.j(1));
                return mm7Var;
        }
    }

    public /* synthetic */ t25(String str, lu4 lu4Var, x83 x83Var, x83 x83Var2, long j, int i) {
        this.W = str;
        this.X = lu4Var;
        this.Y = x83Var;
        this.Z = x83Var2;
        this.V = j;
    }
}
