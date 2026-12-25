package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z36 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ v94 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z36(v94 v94Var, int i) {
        super(0);
        this.V = i;
        this.W = v94Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        long jI;
        int i = this.V;
        v94 v94Var = this.W;
        switch (i) {
            case 0:
                o94 o94VarJ = v94Var.j();
                int iOrdinal = o94VarJ.p.ordinal();
                if (iOrdinal == 0) {
                    jI = o94VarJ.i() & 4294967295L;
                } else {
                    if (iOrdinal != 1) {
                        ev2.m();
                        return null;
                    }
                    jI = o94VarJ.i() >> 32;
                }
                return Float.valueOf(((int) jI) * 0.05f);
            default:
                return v94Var.j().p;
        }
    }
}
