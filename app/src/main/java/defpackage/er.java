package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ qx0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er(boolean z, qx0 qx0Var, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = z;
        this.b0 = qx0Var;
        this.Z = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((er) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((er) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((er) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new er(this.a0, this.b0, this.Z, rp1Var);
            case 1:
                return new er(this.Z, this.a0, this.b0, rp1Var, 1);
            default:
                return new er(this.Z, this.a0, this.b0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        qx0 qx0Var = this.b0;
        boolean z = this.a0;
        oy4 oy4Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                if (!z) {
                    s86 s86Var = or.a;
                    if (((Boolean) oy4Var.getValue()).booleanValue()) {
                        oy4Var.setValue(Boolean.FALSE);
                        if (qx0Var.I.U.getValue() instanceof xz0) {
                            qx0Var.o();
                        }
                    }
                } else {
                    s86 s86Var2 = or.a;
                    oy4Var.setValue(Boolean.TRUE);
                }
                break;
            case 1:
                fy9.e(obj);
                if (oy4Var.getValue() == null && !z) {
                    qx0Var.o();
                }
                break;
            default:
                fy9.e(obj);
                if (oy4Var.getValue() == null && !z) {
                    qx0Var.o();
                }
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er(oy4 oy4Var, boolean z, qx0 qx0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = oy4Var;
        this.a0 = z;
        this.b0 = qx0Var;
    }
}
