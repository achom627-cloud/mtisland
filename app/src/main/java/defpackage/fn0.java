package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fn0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;

    public /* synthetic */ fn0(int i, long j, long j2) {
        this.U = i;
        this.V = j;
        this.W = j2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = 17;
        switch (this.U) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    nc7.b("12:30", ze9.m(iu4.b, 0.0f, 0.0f, un0.d, 0.0f, 11), this.V, null, this.W, n63.c0, null, jaa.f(0), null, 0L, 0, false, 1, 0, hd7.a((hd7) ra3Var.j(nc7.a), 0L, 0L, null, null, 0L, 0L, new om5(), new bd4(yc4.b, 17, 0), 0, 15204351), ra3Var, 102260790, 24576, 114344);
                } else {
                    ra3Var.U();
                }
                return mm7.a;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ((lu4) obj).getClass();
                ra3Var2.a0(1846201708);
                Object objO = ra3Var2.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        vl2.g();
                        objO = vl2.b((String) ok7.l.getValue());
                    } else {
                        objO = null;
                    }
                    ra3Var2.k0(objO);
                }
                RuntimeShader runtimeShaderA = vl2.a(objO);
                boolean zH = ra3Var2.h(runtimeShaderA) | ra3Var2.c(1.0f) | ra3Var2.c(0.7f) | ra3Var2.c(16.0f);
                long j = this.V;
                boolean zE = zH | ra3Var2.e(j);
                long j2 = this.W;
                boolean zE2 = ra3Var2.e(j2) | zE;
                Object objO2 = ra3Var2.O();
                if (zE2 || objO2 == lo8Var) {
                    vf2 vf2Var = new vf2(runtimeShaderA, j, j2, 0);
                    ra3Var2.k0(vf2Var);
                    objO2 = vf2Var;
                }
                lu4 lu4VarB = j89.b(iu4.b, (z83) objO2);
                boolean zE3 = ra3Var2.e(j);
                Object objO3 = ra3Var2.O();
                if (zE3 || objO3 == lo8Var) {
                    objO3 = new v5(i, j);
                    ra3Var2.k0(objO3);
                }
                lu4 lu4VarC = d79.c(lu4VarB, (z83) objO3);
                ra3Var2.p(false);
                return lu4VarC;
            default:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                vn4Var.getClass();
                nn4Var.getClass();
                int iN = (vn4Var.N(this.W) * 9) + vn4Var.N(this.V) + vn4Var.W(49.0f);
                long j3 = ((in1) obj3).a;
                tl5 tl5VarE = nn4Var.e(in1.a(j3, 0, 0, 0, Math.min(in1.g(j3), iN), 7));
                return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 10));
        }
    }
}
