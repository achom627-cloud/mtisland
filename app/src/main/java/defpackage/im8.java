package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class im8 implements nm8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im8(dk8 dk8Var, Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.nm8
    public final void a(cn8 cn8Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                cn8Var.a.f((ab8) obj);
                break;
            case 1:
                cn8Var.a.j((ob8) obj);
                break;
            default:
                cn8Var.a.h((qb8) obj);
                break;
        }
    }
}
