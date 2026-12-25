package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cr0 implements u13 {
    public final /* synthetic */ k21 U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ oy4 Y;
    public final /* synthetic */ oy4 Z;

    public cr0(k21 k21Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5) {
        this.U = k21Var;
        this.V = oy4Var;
        this.W = oy4Var2;
        this.X = oy4Var3;
        this.Y = oy4Var4;
        this.Z = oy4Var5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.u13
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object b(ps1 ps1Var, rp1 rp1Var) {
        br0 br0Var;
        if (rp1Var instanceof br0) {
            br0Var = (br0) rp1Var;
            int i = br0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                br0Var.Z = i - Integer.MIN_VALUE;
            } else {
                br0Var = new br0(this, rp1Var);
            }
        } else {
            br0Var = new br0(this, rp1Var);
        }
        Object obj = br0Var.X;
        int i2 = br0Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            if (ps1Var != null) {
                this.V.setValue(ps1Var.e());
                this.X.setValue(ps1Var.c(this.U.A, (zn5) this.W.getValue()));
                oy4 oy4Var = this.Y;
                oy4Var.setValue(ps1Var.d((ao5) oy4Var.getValue()));
            }
            long j = (ps1Var != null ? ps1Var.f : null) == null ? 1000L : 0L;
            br0Var.Z = 1;
            Object objB = u99.b(j, br0Var);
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
        vm0.a();
        this.Z.setValue(350);
        return mm7.a;
    }
}
