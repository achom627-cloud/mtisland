package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j45 {
    public final wf6 a;
    public final n93 b;
    public dc2 c;
    public boolean d;
    public final ds1 e = new ds1(2);

    public j45(wf6 wf6Var, n93 n93Var, dc2 dc2Var) {
        this.a = wf6Var;
        this.b = n93Var;
        this.c = dc2Var;
    }

    public static void a(dq5 dq5Var) {
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((lq5) list.get(i)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(n93 n93Var, sp1 sp1Var) {
        i45 i45Var;
        if (sp1Var instanceof i45) {
            i45Var = (i45) sp1Var;
            int i = i45Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                i45Var.Z = i - Integer.MIN_VALUE;
            } else {
                i45Var = new i45(this, sp1Var);
            }
        } else {
            i45Var = new i45(this, sp1Var);
        }
        Object obj = i45Var.X;
        int i2 = i45Var.Z;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            this.d = true;
            hn3 hn3Var = new hn3(this, n93Var, rp1Var, 15);
            i45Var.Z = 1;
            x37 x37Var = new x37(i45Var, i45Var.i());
            Object objB = f58.B(x37Var, true, x37Var, hn3Var);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        this.d = false;
        return mm7.a;
    }
}
