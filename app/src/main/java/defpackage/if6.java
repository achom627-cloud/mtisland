package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class if6 implements y15 {
    public final wf6 U;
    public boolean V;

    public if6(wf6 wf6Var, boolean z) {
        this.U = wf6Var;
        this.V = z;
    }

    @Override // defpackage.y15
    public final long S(int i, long j, long j2) {
        if (!this.V) {
            return 0L;
        }
        wf6 wf6Var = this.U;
        if (wf6Var.a.b()) {
            return 0L;
        }
        return wf6Var.i(wf6Var.e(wf6Var.a.e(wf6Var.e(wf6Var.h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y15
    public final Object l0(long j, long j2, rp1 rp1Var) throws Throwable {
        hf6 hf6Var;
        long jD;
        if (rp1Var instanceof hf6) {
            hf6Var = (hf6) rp1Var;
            int i = hf6Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hf6Var.a0 = i - Integer.MIN_VALUE;
            } else {
                hf6Var = new hf6(this, (sp1) rp1Var);
            }
        } else {
            hf6Var = new hf6(this, (sp1) rp1Var);
        }
        Object objA = hf6Var.Y;
        int i2 = hf6Var.a0;
        if (i2 == 0) {
            fy9.e(objA);
            jD = 0;
            if (this.V) {
                wf6 wf6Var = this.U;
                if (!wf6Var.i) {
                    hf6Var.X = j2;
                    hf6Var.a0 = 1;
                    objA = wf6Var.a(j2, hf6Var);
                    hr1 hr1Var = hr1.U;
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                }
                jD = ns7.d(j2, jD);
            }
            return new ns7(jD);
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = hf6Var.X;
        fy9.e(objA);
        jD = ((ns7) objA).a;
        jD = ns7.d(j2, jD);
        return new ns7(jD);
    }
}
