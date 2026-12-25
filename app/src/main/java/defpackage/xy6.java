package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xy6 implements d03 {
    public final float a;
    public final float b;
    public final Object c;

    public /* synthetic */ xy6(int i, Object obj) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }

    @Override // defpackage.yl
    public final es7 a(oj7 oj7Var) {
        im th7Var;
        Object obj = this.c;
        hm hmVar = obj == null ? null : (hm) oj7Var.a.n(obj);
        int[] iArr = fs7.a;
        float f = this.a;
        float f2 = this.b;
        if (hmVar == null && f == 1.0f && f2 == 1500.0f) {
            th7Var = na2.U;
        } else if (hmVar != null) {
            th7Var = new th7(hmVar, f, f2);
        } else {
            zm4 zm4Var = new zm4();
            zm4Var.U = new j13(f, f2);
            th7Var = zm4Var;
        }
        zm4 zm4Var2 = new zm4();
        zm4Var2.U = new gh5(th7Var);
        return zm4Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xy6) {
            xy6 xy6Var = (xy6) obj;
            if (xy6Var.a == this.a && xy6Var.b == this.b && oz3.d(xy6Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + kq5.d(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public xy6(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }
}
