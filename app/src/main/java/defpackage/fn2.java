package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fn2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ ln2 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn2(ln2 ln2Var, long j, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = ln2Var;
        this.a0 = j;
        this.b0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((fn2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((fn2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((fn2) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new fn2(this.Z, this.a0, this.b0, rp1Var, 0);
            case 1:
                return new fn2(this.Z, this.a0, this.b0, rp1Var, 1);
            default:
                return new fn2(this.Z, this.a0, this.b0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        ln2 ln2Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                boolean z = ((ru2) ln2Var.i.U.getValue()).a;
                tz6 tz6Var = ln2Var.j;
                if (z) {
                    do {
                        value2 = tz6Var.getValue();
                    } while (!tz6Var.j(value2, nv2.a((nv2) value2, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, 0L, this.a0, false, this.b0, null, null, 1031798783)));
                } else {
                    do {
                        value = tz6Var.getValue();
                    } while (!tz6Var.j(value, nv2.a((nv2) value, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, this.a0, 0L, this.b0, false, null, null, 1052770303)));
                }
                break;
            case 1:
                fy9.e(obj);
                boolean z2 = ((ru2) ln2Var.i.U.getValue()).a;
                tz6 tz6Var2 = ln2Var.j;
                if (z2) {
                    do {
                        value4 = tz6Var2.getValue();
                    } while (!tz6Var2.j(value4, nv2.a((nv2) value4, null, null, null, null, 0L, 0L, this.a0, 0L, false, false, this.b0, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073737471)));
                } else {
                    do {
                        value3 = tz6Var2.getValue();
                    } while (!tz6Var2.j(value3, nv2.a((nv2) value3, null, null, null, null, this.a0, 0L, 0L, 0L, this.b0, false, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073740735)));
                }
                break;
            default:
                fy9.e(obj);
                boolean z3 = ((ru2) ln2Var.i.U.getValue()).a;
                tz6 tz6Var3 = ln2Var.j;
                if (z3) {
                    do {
                        value6 = tz6Var3.getValue();
                    } while (!tz6Var3.j(value6, nv2.a((nv2) value6, null, null, null, null, 0L, 0L, 0L, this.a0, false, false, false, this.b0, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073733119)));
                } else {
                    do {
                        value5 = tz6Var3.getValue();
                    } while (!tz6Var3.j(value5, nv2.a((nv2) value5, null, null, null, null, 0L, this.a0, 0L, 0L, false, this.b0, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, null, 1073739647)));
                }
                break;
        }
        return mm7Var;
    }
}
