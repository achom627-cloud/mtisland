package defpackage;

import java.nio.charset.Charset;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ro1 extends e67 implements q93 {
    public int Y;
    public /* synthetic */ k92 Z;
    public /* synthetic */ ob0 a0;
    public /* synthetic */ pj7 b0;
    public final /* synthetic */ Set c0;
    public final /* synthetic */ List d0;
    public final /* synthetic */ hc1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro1(hc1 hc1Var, rp1 rp1Var, List list, Set set) {
        super(5, rp1Var);
        this.c0 = set;
        this.d0 = list;
        this.e0 = hc1Var;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        List list = this.d0;
        ro1 ro1Var = new ro1(this.e0, (rp1) obj5, list, this.c0);
        ro1Var.Z = (k92) obj2;
        ro1Var.a0 = (ob0) obj3;
        ro1Var.b0 = (pj7) obj4;
        return ro1Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws hz {
        gp1 gp1VarA;
        k92 k92Var = this.Z;
        ob0 ob0Var = this.a0;
        pj7 pj7Var = this.b0;
        int i = this.Y;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        k92Var.getClass();
        String strE = k92Var.a().e("Content-Type");
        if (strE != null) {
            gp1 gp1Var = gp1.e;
            gp1VarA = g59.a(strE);
        } else {
            gp1VarA = null;
        }
        if (gp1VarA == null) {
            return null;
        }
        Charset charsetA = jp1.a(gp1VarA);
        if (charsetA == null) {
            charsetA = fa1.a;
        }
        Charset charset = charsetA;
        no7 no7VarT = k92Var.y().c().T();
        this.Z = null;
        this.a0 = null;
        this.b0 = null;
        this.Y = 1;
        Object objB = uo1.b(this.c0, this.d0, no7VarT, pj7Var, ob0Var, gp1VarA, charset, this);
        hr1 hr1Var = hr1.U;
        return objB == hr1Var ? hr1Var : objB;
    }
}
