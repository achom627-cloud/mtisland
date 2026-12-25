package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jg3 {
    public final ez4 a = new ez4();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(sp1 sp1Var) {
        ig3 ig3Var;
        ez4 ez4Var;
        if (sp1Var instanceof ig3) {
            ig3Var = (ig3) sp1Var;
            int i = ig3Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ig3Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ig3Var = new ig3(this, sp1Var);
            }
        } else {
            ig3Var = new ig3(this, sp1Var);
        }
        Object obj = ig3Var.Y;
        int i2 = ig3Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            ez4Var = this.a;
            ig3Var.X = ez4Var;
            ig3Var.a0 = 1;
            Object objH = ez4Var.h(ig3Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez4Var = ig3Var.X;
            fy9.e(obj);
        }
        return new fz4(ez4Var);
    }
}
