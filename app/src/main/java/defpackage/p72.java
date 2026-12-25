package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p72 {
    public final Context a;
    public final yc2 b;
    public final ty1 c;

    public p72(Context context, yc2 yc2Var, ty1 ty1Var) {
        this.a = context;
        this.b = yc2Var;
        this.c = ty1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sp1 sp1Var) {
        o72 o72Var;
        ov1 ov1VarA;
        if (sp1Var instanceof o72) {
            o72Var = (o72) sp1Var;
            int i = o72Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                o72Var.a0 = i - Integer.MIN_VALUE;
            } else {
                o72Var = new o72(this, sp1Var);
            }
        } else {
            o72Var = new o72(this, sp1Var);
        }
        Object objK = o72Var.Y;
        int i2 = o72Var.a0;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objK);
            ov1VarA = q72.a(this.a);
            t13 t13VarV = ((ov1) ((zm4) ov1VarA).U).v();
            o72Var.X = ov1VarA;
            o72Var.a0 = 1;
            objK = pz9.k(t13VarV, o72Var);
            if (objK != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(objK);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ov1VarA = o72Var.X;
        fy9.e(objK);
        if (((dy4) objK).a().isEmpty()) {
            bb1 bb1Var = new bb1(this, rp1Var, 7);
            o72Var.X = null;
            o72Var.a0 = 2;
            if (ij9.a(ov1VarA, bb1Var, o72Var) == hr1Var) {
                return hr1Var;
            }
        }
        return mm7Var;
    }
}
