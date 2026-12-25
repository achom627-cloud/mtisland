package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zs6 extends p00 {
    public Object c;
    public Object d;
    public iy4 e;
    public iy4 f;
    public il6 g;
    public final wv5 h;
    public final tq1 i;

    public zs6() {
        super(6);
        this.h = new wv5(27, this);
        aw4 aw4Var = new aw4(15, this);
        iw6.e(iw6.a);
        synchronized (iw6.c) {
            iw6.h = df1.V(iw6.h, aw4Var);
        }
        this.i = new tq1(13, aw4Var);
    }

    @Override // defpackage.p00
    public final z83 A(il6 il6Var) {
        il6 il6Var2 = this.g;
        if (il6Var2 != null && !il6Var2.equals(il6Var)) {
            wr5.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.g = il6Var;
        return this.h;
    }

    @Override // defpackage.p00
    public final void B(q81 q81Var) {
        this.g = null;
        this.d = null;
        this.f = null;
        m();
    }

    @Override // defpackage.p00
    public final void l(il6 il6Var) {
        this.d = null;
        this.f = null;
    }

    @Override // defpackage.p00
    public final void m() {
        synchronized (this.b) {
            try {
                this.c = this.d;
                if (this.f == null) {
                    this.e = null;
                } else {
                    if (this.e == null) {
                        iy4 iy4Var = sb6.a;
                        this.e = new iy4();
                    }
                    iy4 iy4Var2 = this.e;
                    this.e = this.f;
                    this.f = iy4Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p00
    public final void p() {
        this.i.h();
        this.d = null;
        this.f = null;
        synchronized (this.b) {
            this.g = null;
            this.c = null;
            this.e = null;
        }
    }
}
