package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gt2 implements p34 {
    public final Enum[] a;
    public final g77 b;

    public gt2(String str, Enum[] enumArr) {
        enumArr.getClass();
        this.a = enumArr;
        this.b = new g77(new up0(27, this, str));
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        int iB = v82Var.B(c());
        Enum[] enumArr = this.a;
        if (iB >= 0 && iB < enumArr.length) {
            return enumArr[iB];
        }
        throw new xl6(iB + " is not among valid " + c().b() + " enum values, values size is " + enumArr.length);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return (rl6) this.b.getValue();
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.a;
        int iC = bt.C(enumArr, r5);
        if (iC != -1) {
            rl6 rl6VarC = c();
            rl6VarC.getClass();
            e27Var.u(rl6VarC.e(iC));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strB = c().b();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strB);
        sb.append(", must be one of ");
        sb.append(string);
        throw new xl6(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + c().b() + '>';
    }
}
