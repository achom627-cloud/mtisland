package defpackage;

import android.os.Build;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ks4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u10 V;

    public /* synthetic */ ks4(u10 u10Var, int i) {
        this.U = i;
        this.V = u10Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long j;
        dm1 dm1Var;
        dm1 dm1Var2;
        Object value;
        Object value2;
        n31 n31Var;
        Integer num;
        Object value3;
        int i = this.U;
        char c = 1;
        int i2 = 0;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.V;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj;
                k21Var.getClass();
                u10Var.getClass();
                boolean z = Build.VERSION.SDK_INT >= 33;
                qz5 qz5Var = rz5.U;
                List list = zk2.a;
                k21 k21VarG = hg9.g(k21Var, zk2.a(z, qz5Var));
                if (k21Var.c == x31.b0) {
                    j = 0;
                } else {
                    List listF = ym1.f(k21Var);
                    j = (listF == null || (dm1Var = (dm1) df1.X(listF, qz5Var)) == null) ? k21Var.J0 : dm1Var.a;
                }
                long j2 = j;
                List listG = ym1.g(k21Var);
                return k21.a(k21VarG, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, j2, (listG == null || (dm1Var2 = (dm1) df1.X(listG, qz5Var)) == null) ? k21Var.K0 : dm1Var2.a, null, null, null, null, null, -1, -1, -25166849, 32767);
            case 1:
                k21 k21Var2 = (k21) obj;
                k21Var2.getClass();
                u10Var.getClass();
                xq7.I(u10Var, new i10(u10Var, k21Var2, rp1Var, c == true ? 1 : 0));
                return mm7Var;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                tz6 tz6Var = u10Var.k;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, n31.a((n31) value, false, false, false, 0, iIntValue, null, 8191)));
                return mm7Var;
            case 3:
                Integer num2 = (Integer) obj;
                int iIntValue2 = num2.intValue();
                tz6 tz6Var2 = u10Var.k;
                do {
                    value2 = tz6Var2.getValue();
                    n31Var = (n31) value2;
                    num = n31Var.i;
                } while (!tz6Var2.j(value2, n31.a(n31Var, false, false, false, 0, 0, (num != null && num.intValue() == iIntValue2) ? null : num2, 16383)));
                return mm7Var;
            case 4:
                ff1 ff1Var = (ff1) obj;
                ff1Var.getClass();
                u10Var.getClass();
                xq7.I(u10Var, new o(u10Var, ff1Var, rp1Var, 15));
                return mm7Var;
            case 5:
                int iIntValue3 = ((Integer) obj).intValue();
                tz6 tz6Var3 = u10Var.k;
                do {
                    value3 = tz6Var3.getValue();
                } while (!tz6Var3.j(value3, n31.a((n31) value3, false, false, false, iIntValue3, 0, null, 12287)));
                return mm7Var;
            default:
                int iIntValue4 = ((Integer) obj).intValue();
                u10Var.getClass();
                xq7.I(u10Var, new j10(u10Var, iIntValue4, rp1Var, i2));
                return mm7Var;
        }
    }
}
