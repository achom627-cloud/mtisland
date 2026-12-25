package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class as implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ es V;

    public /* synthetic */ as(es esVar, int i) {
        this.U = i;
        this.V = esVar;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        es esVar = this.V;
        switch (i) {
            case 0:
                return new sn(new as(esVar, 1));
            default:
                dz6 dz6Var = esVar.c;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                esVar.c = t7a.e(esVar.b, null, null, new bs(esVar, null), 3);
                return mm7.a;
        }
    }
}
