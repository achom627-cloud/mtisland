package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ne3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ ne3(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long j;
        switch (this.U) {
            case 0:
                hw6 hw6Var = (hw6) obj;
                synchronized (iw6.c) {
                    j = iw6.e;
                    iw6.e = 1 + j;
                }
                return new f06(j, hw6Var, this.V);
            default:
                return this.V.n(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
