package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nd4 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;

    public /* synthetic */ nd4(int i, long j) {
        this.U = i;
        this.V = j;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        long j = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                ((Integer) obj3).getClass();
                ((lu4) obj).getClass();
                ra3Var.a0(1965176271);
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = Build.VERSION.SDK_INT >= 33 ? new yc0((String) ok7.e.getValue()) : null;
                    ra3Var.k0(objO);
                }
                yc0 yc0Var = (yc0) objO;
                boolean zC = ra3Var.c(0.9f) | ra3Var.h(yc0Var) | ra3Var.e(j);
                Object objO2 = ra3Var.O();
                if (zC || objO2 == lo8Var) {
                    objO2 = new l41(16, j, yc0Var);
                    ra3Var.k0(objO2);
                }
                lu4 lu4VarB = j89.b(iu4Var, (z83) objO2);
                boolean zC2 = ra3Var.c(0.9f) | ra3Var.e(j);
                Object objO3 = ra3Var.O();
                if (zC2 || objO3 == lo8Var) {
                    objO3 = new v5(20, j);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarC = d79.c(lu4VarB, (z83) objO3);
                ra3Var.p(false);
                return lu4VarC;
            case 1:
                q74 q74Var = (q74) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var2.f(q74Var) ? 4 : 2;
                }
                if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    jh5.a(j, ze9.m(q74.a(q74Var, iu4Var), jh5.a, 0.0f, 0.0f, 0.0f, 14), ra3Var2, 0);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    jh5.a(j, ze9.m(iu4.b, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            default:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    jh5.a(j, ze9.m(iu4.b, 16.0f, 0.0f, 0.0f, 0.0f, 14), ra3Var4, 0);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
        }
    }
}
