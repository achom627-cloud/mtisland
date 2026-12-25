package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class no3 implements xn3 {
    public final al7 a = new al7();
    public yn3 b = yn3.b;
    public final ij3 c = new ij3(0);
    public Object d = fr2.a;
    public y37 e = e7a.a();
    public final wl1 f = new wl1();

    @Override // defpackage.xn3
    public final ij3 a() {
        return this.c;
    }

    public final void b(pj7 pj7Var) {
        wl1 wl1Var = this.f;
        if (pj7Var != null) {
            wl1Var.e(q46.a, pj7Var);
            return;
        }
        pu puVar = q46.a;
        wl1Var.getClass();
        puVar.getClass();
        wl1Var.c().remove(puVar);
    }

    public final void c(no3 no3Var) {
        no3Var.getClass();
        this.b = no3Var.b;
        this.d = no3Var.d;
        wl1 wl1Var = no3Var.f;
        b((pj7) wl1Var.d(q46.a));
        al7 al7Var = no3Var.a;
        al7 al7Var2 = this.a;
        d58.f(al7Var2, al7Var);
        al7Var2.e(al7Var2.h);
        q6a.a(this.c, no3Var.c);
        wl1 wl1Var2 = this.f;
        wl1Var2.getClass();
        wl1Var.getClass();
        for (pu puVar : df1.m0(wl1Var.c().keySet())) {
            puVar.getClass();
            wl1Var2.e(puVar, wl1Var.b(puVar));
        }
    }
}
