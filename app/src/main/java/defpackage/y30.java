package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y30 implements yr, gs7 {
    public int U;
    public int V;
    public Object W;

    public y30(int i, int i2, km2 km2Var) {
        this.U = i;
        this.V = i2;
        this.W = new gh5(new k13(i, i2, km2Var));
    }

    @Override // defpackage.yr
    public void c(int i, Object obj) {
        ((yr) this.W).c(i + (this.V == 0 ? this.U : 0), obj);
    }

    @Override // defpackage.yr
    public void d(Object obj) {
        this.V++;
        ((yr) this.W).d(obj);
    }

    @Override // defpackage.yr
    public void e() {
        ((yr) this.W).e();
    }

    @Override // defpackage.yr
    public void f(int i, Object obj) {
        ((yr) this.W).f(i + (this.V == 0 ? this.U : 0), obj);
    }

    @Override // defpackage.yr
    public void h(int i, int i2, int i3) {
        int i4 = this.V == 0 ? this.U : 0;
        ((yr) this.W).h(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.yr
    public Object i() {
        return ((yr) this.W).i();
    }

    @Override // defpackage.yr
    public void j(int i, int i2) {
        ((yr) this.W).j(i + (this.V == 0 ? this.U : 0), i2);
    }

    @Override // defpackage.gs7
    public int k() {
        return this.V;
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.W).l(j, hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.yr
    public void m(n93 n93Var, Object obj) {
        ((yr) this.W).m(n93Var, obj);
    }

    @Override // defpackage.yr
    public void n() {
        if (this.V <= 0) {
            al1.a("OffsetApplier up called with no corresponding down");
        }
        this.V--;
        ((yr) this.W).n();
    }

    @Override // defpackage.gs7
    public int o() {
        return this.U;
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return ((gh5) this.W).p(j, hmVar, hmVar2, hmVar3);
    }

    public z30 r() {
        z30 z30Var = new z30();
        z30Var.a = this.U;
        z30Var.b = this.V;
        z30Var.c = (String) this.W;
        return z30Var;
    }

    public void s() {
        this.U = 0;
        this.V = 0;
    }

    public fa8 t() {
        return ((rb8) ((List) this.W).get(this.U)).b;
    }

    public y30() {
        this.W = new y30[256];
        this.U = 0;
        this.V = 0;
    }
}
