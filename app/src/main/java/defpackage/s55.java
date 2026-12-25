package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s55 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q65 V;

    public /* synthetic */ s55(q65 q65Var, int i) {
        this.U = i;
        this.V = q65Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q65 q65Var = this.V;
        switch (i) {
            case 0:
                dz6 dz6Var = q65Var.m;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                q65Var.m = null;
                q65Var.k.k(null);
                break;
            default:
                tz6 tz6Var = q65Var.f;
                int iOrdinal = ((g65) tz6Var.getValue()).ordinal() + 1;
                ft2 ft2Var = g65.a0;
                g65 g65Var = (g65) ft2Var.get(iOrdinal % ft2Var.b());
                tz6Var.k(g65Var);
                q65Var.e.edit().putInt("view_mode", g65Var.U).apply();
                break;
        }
        return mm7Var;
    }
}
