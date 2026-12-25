package defpackage;

import android.util.Log;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h17 implements wo7 {
    public final l03 a;
    public final cq7 b;
    public final ez4 c;
    public bp7 d;
    public final LinkedList e;

    public h17(l03 l03Var, cq7 cq7Var) {
        l03Var.getClass();
        cq7Var.getClass();
        this.a = l03Var;
        this.b = cq7Var;
        this.c = new ez4();
        this.e = new LinkedList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(h17 h17Var, f17 f17Var, bp7 bp7Var, sp1 sp1Var) {
        g17 g17Var;
        h17Var.getClass();
        if (sp1Var instanceof g17) {
            g17Var = (g17) sp1Var;
            int i = g17Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g17Var.Z = i - Integer.MIN_VALUE;
            } else {
                g17Var = new g17(h17Var, sp1Var);
            }
        } else {
            g17Var = new g17(h17Var, sp1Var);
        }
        Object objA = g17Var.X;
        int i2 = g17Var.Z;
        if (i2 == 0) {
            fy9.e(objA);
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "StillCaptureRequestControl: submitting " + f17Var + " at " + bp7Var);
            }
            l03 l03Var = h17Var.a;
            g17Var.Z = 1;
            objA = l03Var.a(g17Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objA);
        }
        ((Number) objA).intValue();
        if (!cba.f("CXCP", 3)) {
            throw null;
        }
        Log.d("CXCP", "StillCaptureRequestControl: Issuing single capture");
        throw null;
    }

    @Override // defpackage.wo7
    public final void b(bp7 bp7Var) {
        this.d = bp7Var;
        t7a.e(this.b.e, null, null, new vj(this, null), 3);
    }

    @Override // defpackage.wo7
    public final void reset() {
        t7a.e(this.b.e, null, null, new zx5(this, (rp1) null, 14), 3);
    }
}
