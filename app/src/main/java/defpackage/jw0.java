package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jw0 extends e67 implements p93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ List Z;
    public /* synthetic */ ls6 a0;
    public /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jw0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 4;
        List list = (List) obj;
        ls6 ls6Var = (ls6) obj2;
        Number number = (Number) obj3;
        switch (i) {
            case 0:
                int iIntValue = number.intValue();
                jw0 jw0Var = new jw0(i2, 0, (rp1) obj4);
                jw0Var.Z = list;
                jw0Var.a0 = ls6Var;
                jw0Var.b0 = iIntValue;
                return jw0Var.x(mm7Var);
            default:
                int iIntValue2 = number.intValue();
                jw0 jw0Var2 = new jw0(i2, 1, (rp1) obj4);
                jw0Var2.Z = list;
                jw0Var2.a0 = ls6Var;
                jw0Var2.b0 = iIntValue2;
                return jw0Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                List list = this.Z;
                ls6 ls6Var = this.a0;
                int i = this.b0;
                fy9.e(obj);
                if (ls6Var != ls6.X || list.isEmpty()) {
                    return new zr6(false, false);
                }
                return new zr6(i > 0, i < list.size());
            default:
                List list2 = this.Z;
                ls6 ls6Var2 = this.a0;
                int i2 = this.b0;
                fy9.e(obj);
                return ls6Var2 != ls6.W ? kr2.U : df1.h0(list2, xu9.c(i2, 1, 2));
        }
    }
}
