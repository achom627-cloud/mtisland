package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cb {
    public Object a;
    public Object b;
    public float c = Float.NaN;
    public final /* synthetic */ gb d;

    public cb(gb gbVar) {
        this.d = gbVar;
    }

    public final void a(float f, float f2) {
        gb gbVar = this.d;
        fi5 fi5Var = (fi5) gbVar.i;
        float fI = fi5Var.i();
        fi5Var.k(f);
        ((fi5) gbVar.j).k(f2);
        if (Float.isNaN(fI)) {
            return;
        }
        boolean z = f >= fI;
        c92 c92VarG = gbVar.g();
        ji5 ji5Var = (ji5) gbVar.d;
        if (fi5Var.i() == c92VarG.f(ji5Var.getValue())) {
            Object objB = gbVar.g().b(fi5Var.i() + (z ? 1.0f : -1.0f), z);
            if (objB == null) {
                objB = ji5Var.getValue();
            }
            if (z) {
                this.a = ji5Var.getValue();
                this.b = objB;
            } else {
                this.a = objB;
                this.b = ji5Var.getValue();
            }
        } else {
            Object objB2 = gbVar.g().b(fi5Var.i(), false);
            if (objB2 == null) {
                objB2 = ji5Var.getValue();
            }
            Object objB3 = gbVar.g().b(fi5Var.i(), true);
            if (objB3 == null) {
                objB3 = ji5Var.getValue();
            }
            this.a = objB2;
            this.b = objB3;
        }
        c92 c92VarG2 = gbVar.g();
        Object obj = this.a;
        obj.getClass();
        float f3 = c92VarG2.f(obj);
        c92 c92VarG3 = gbVar.g();
        Object obj2 = this.b;
        obj2.getClass();
        this.c = Math.abs(f3 - c92VarG3.f(obj2));
        if (Math.abs(fi5Var.i() - gbVar.g().f(ji5Var.getValue())) >= this.c / 2.0f) {
            Object value = z ? this.b : this.a;
            if (value == null) {
                value = ji5Var.getValue();
            }
            if (((Boolean) ((z83) gbVar.b).n(value)).booleanValue()) {
                gbVar.o(value);
            }
        }
    }
}
