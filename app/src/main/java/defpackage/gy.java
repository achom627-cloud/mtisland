package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gy extends za5 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy(wd wdVar) {
        super(true);
        this.d = 3;
        this.e = wdVar;
    }

    @Override // defpackage.za5
    public void a() {
        switch (this.d) {
            case 0:
                ((x1) this.e).l();
                break;
        }
    }

    @Override // defpackage.za5
    public final void b() {
        int i = this.d;
        Object obj = this.e;
        switch (i) {
            case 0:
                ((x1) obj).m();
                break;
            case 1:
                r73 r73Var = (r73) obj;
                r73Var.y(true);
                if (!r73Var.h.b) {
                    r73Var.g.b().a();
                } else {
                    r73Var.M();
                }
                break;
            case 2:
                ((q05) obj).d();
                break;
            default:
                ((wd) obj).n(this);
                break;
        }
    }

    @Override // defpackage.za5
    public void c(dy dyVar) {
        switch (this.d) {
            case 0:
                ((x1) this.e).n(dyVar);
                break;
        }
    }

    @Override // defpackage.za5
    public void d(dy dyVar) {
        switch (this.d) {
            case 0:
                ((x1) this.e).o();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gy(int i, Object obj) {
        super(false);
        this.d = i;
        this.e = obj;
    }
}
