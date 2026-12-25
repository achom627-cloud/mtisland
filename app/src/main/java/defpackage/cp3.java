package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cp3 implements jl6 {
    public final int a;
    public final cn3 b;
    public int c;
    public en3 d;

    public cp3(int i, cn3 cn3Var) {
        cn3Var.getClass();
        this.a = i;
        this.b = cn3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jl6
    public final Object a(no3 no3Var, sp1 sp1Var) {
        bp3 bp3Var;
        if (sp1Var instanceof bp3) {
            bp3Var = (bp3) sp1Var;
            int i = bp3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bp3Var.Z = i - Integer.MIN_VALUE;
            } else {
                bp3Var = new bp3(this, sp1Var);
            }
        } else {
            bp3Var = new bp3(this, sp1Var);
        }
        Object objA = bp3Var.X;
        int i2 = bp3Var.Z;
        if (i2 == 0) {
            fy9.e(objA);
            en3 en3Var = this.d;
            if (en3Var != null) {
                l69.c(en3Var, null);
            }
            int i3 = this.c;
            int i4 = this.a;
            if (i3 >= i4) {
                throw new cc1(j33.m(i4, "Max send count ", " exceeded. Consider increasing the property maxSendCount if more is required."), 6);
            }
            this.c = i3 + 1;
            ho3 ho3Var = this.b.Z;
            Object obj = no3Var.d;
            bp3Var.Z = 1;
            objA = ho3Var.a(no3Var, obj, bp3Var);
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
        en3 en3Var2 = objA instanceof en3 ? (en3) objA : null;
        if (en3Var2 != null) {
            this.d = en3Var2;
            return en3Var2;
        }
        ev2.i(objA, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
        return null;
    }
}
