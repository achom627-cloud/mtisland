package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zc1 implements u13 {
    public final /* synthetic */ boolean U;
    public final /* synthetic */ f26 V;
    public final /* synthetic */ zh4 W;
    public final /* synthetic */ ji4 X;
    public final /* synthetic */ float Y;

    public zc1(boolean z, f26 f26Var, zh4 zh4Var, ji4 ji4Var, float f) {
        this.U = z;
        this.V = f26Var;
        this.W = zh4Var;
        this.X = ji4Var;
        this.Y = f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j, rp1 rp1Var) {
        yc1 yc1Var;
        if (rp1Var instanceof yc1) {
            yc1Var = (yc1) rp1Var;
            int i = yc1Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yc1Var.Z = i - Integer.MIN_VALUE;
            } else {
                yc1Var = new yc1(this, rp1Var);
            }
        } else {
            yc1Var = new yc1(this, rp1Var);
        }
        yc1 yc1Var2 = yc1Var;
        Object obj = yc1Var2.X;
        int i2 = yc1Var2.Z;
        f26 f26Var = this.V;
        gi4 gi4Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            if (this.U) {
                gi4Var = f26Var.U ? new gi4(new Integer(360), new Integer(420)) : new gi4(new Integer(12), new Integer(72));
            }
            gi4 gi4Var2 = gi4Var;
            yc1Var2.Z = 1;
            Object objA = i18.a(this.W, this.X, this.Y, gi4Var2, 0.0f, null, yc1Var2, 1998);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        f26Var.U = !f26Var.U;
        return mm7.a;
    }

    @Override // defpackage.u13
    public final /* bridge */ /* synthetic */ Object b(Object obj, rp1 rp1Var) {
        return a(((Number) obj).longValue(), rp1Var);
    }
}
