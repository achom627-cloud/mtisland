package defpackage;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 extends e67 implements o93 {
    public /* synthetic */ no3 Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ Charset b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(String str, Charset charset, rp1 rp1Var) {
        super(3, rp1Var);
        this.a0 = str;
        this.b0 = charset;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        eo3 eo3Var = new eo3(this.a0, this.b0, (rp1) obj3);
        eo3Var.Y = (no3) obj;
        eo3Var.Z = obj2;
        return eo3Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Charset charsetA;
        no3 no3Var = this.Y;
        Object obj2 = this.Z;
        fy9.e(obj);
        eg4 eg4Var = fo3.a;
        String str = this.a0;
        if (str != null && no3Var.c.s("Accept-Charset") == null) {
            eg4 eg4Var2 = fo3.a;
            if (dba.a(eg4Var2)) {
                StringBuilder sbN = uq1.n("Adding Accept-Charset=", str, " to ");
                sbN.append(no3Var.a);
                eg4Var2.f(sbN.toString());
            }
            ij3 ij3Var = no3Var.c;
            ij3Var.getClass();
            ij3Var.G(str);
            List listQ = ij3Var.q("Accept-Charset");
            listQ.clear();
            listQ.add(str);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        gp1 gp1VarB = k4a.b(no3Var);
        if (gp1VarB != null && !oz3.d(gp1VarB.c, fp1.a.c)) {
            return null;
        }
        String str2 = (String) obj2;
        gp1 gp1Var = gp1VarB == null ? fp1.a : gp1VarB;
        if (gp1VarB == null || (charsetA = jp1.a(gp1VarB)) == null) {
            charsetA = this.b0;
        }
        eg4 eg4Var3 = fo3.a;
        if (dba.a(eg4Var3)) {
            eg4Var3.f("Sending request body to " + no3Var.a + " as text/plain with charset " + charsetA);
        }
        int i = jp1.a;
        gp1Var.getClass();
        charsetA.getClass();
        String strName = charsetA.name();
        strName.getClass();
        return new m97(str2, gp1Var.c(strName));
    }
}
