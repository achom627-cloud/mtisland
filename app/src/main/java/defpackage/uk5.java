package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class uk5 extends sk5 {
    public final tk5 X;
    public Object Y;
    public boolean Z;
    public int a0;

    public uk5(tk5 tk5Var, vi7[] vi7VarArr) {
        super(tk5Var.W, vi7VarArr);
        this.X = tk5Var;
        this.a0 = tk5Var.Y;
    }

    public final void c(int i, ui7 ui7Var, Object obj, int i2) {
        int i3 = i2 * 5;
        vi7[] vi7VarArr = this.U;
        if (i3 <= 30) {
            int iE = 1 << t48.e(i, i3);
            if (ui7Var.h(iE)) {
                vi7VarArr[i2].a(ui7Var.d, Integer.bitCount(ui7Var.a) * 2, ui7Var.f(iE));
                this.V = i2;
                return;
            } else {
                int iT = ui7Var.t(iE);
                ui7 ui7VarS = ui7Var.s(iT);
                vi7VarArr[i2].a(ui7Var.d, Integer.bitCount(ui7Var.a) * 2, iT);
                c(i, ui7VarS, obj, i2 + 1);
                return;
            }
        }
        vi7 vi7Var = vi7VarArr[i2];
        Object[] objArr = ui7Var.d;
        vi7Var.a(objArr, objArr.length, 0);
        while (true) {
            vi7 vi7Var2 = vi7VarArr[i2];
            if (oz3.d(vi7Var2.U[vi7Var2.W], obj)) {
                this.V = i2;
                return;
            } else {
                vi7VarArr[i2].W += 2;
            }
        }
    }

    @Override // defpackage.sk5, java.util.Iterator
    public final Object next() {
        if (this.X.Y != this.a0) {
            ev2.b();
            return null;
        }
        if (!this.W) {
            e83.b();
            return null;
        }
        vi7 vi7Var = this.U[this.V];
        this.Y = vi7Var.U[vi7Var.W];
        this.Z = true;
        return super.next();
    }

    @Override // defpackage.sk5, java.util.Iterator
    public final void remove() {
        if (!this.Z) {
            throw new IllegalStateException();
        }
        boolean z = this.W;
        tk5 tk5Var = this.X;
        if (!z) {
            qj7.e(tk5Var).remove(this.Y);
        } else {
            if (!z) {
                e83.b();
                return;
            }
            vi7 vi7Var = this.U[this.V];
            Object obj = vi7Var.U[vi7Var.W];
            qj7.e(tk5Var).remove(this.Y);
            c(obj != null ? obj.hashCode() : 0, tk5Var.W, obj, 0);
        }
        this.Y = null;
        this.Z = false;
        this.a0 = tk5Var.Y;
    }
}
