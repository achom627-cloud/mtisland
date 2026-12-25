package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh7 implements w00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oh7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.w00
    public final void b() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ph7) obj).k = true;
                break;
            case 1:
                ((ph7) obj).k = true;
                break;
            case 2:
                ((ph7) obj).k = true;
                break;
            default:
                a10 a10Var = (a10) obj;
                boolean z = a10Var.r.l() == 1.0f;
                if (z != a10Var.x) {
                    a10Var.x = z;
                    a10Var.o.invalidateSelf();
                }
                break;
        }
    }
}
