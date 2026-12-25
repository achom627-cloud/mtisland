package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nb5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ nb5(oy4 oy4Var, oy4 oy4Var2, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = oy4Var2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = 1;
        oy4 oy4Var = this.W;
        oy4 oy4Var2 = this.V;
        switch (i) {
            case 0:
                ((kf2) obj).getClass();
                ic4 ic4VarI = ((fc4) oy4Var2.getValue()).i();
                zz4 zz4Var = new zz4(i2, oy4Var);
                ic4VarI.a(zz4Var);
                return new my(7, ic4VarI, zz4Var);
            case 1:
                Long l = (Long) obj;
                l.longValue();
                oy4Var2.setValue(Boolean.TRUE);
                oy4Var.setValue(l);
                return mm7Var;
            default:
                fh7 fh7Var = (fh7) obj;
                fh7Var.getClass();
                int iOrdinal = fh7Var.ordinal();
                if (iOrdinal == 0) {
                    oy4Var2.setValue(Boolean.TRUE);
                    return mm7Var;
                }
                if (iOrdinal == 1) {
                    oy4Var.setValue(Boolean.TRUE);
                    return mm7Var;
                }
                ev2.m();
                return null;
        }
    }
}
