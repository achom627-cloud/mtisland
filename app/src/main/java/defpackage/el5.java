package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class el5 extends m0 {
    public final cl5 W;
    public int X;
    public ti7 Y;
    public int Z;

    public el5(cl5 cl5Var, int i) {
        super(i, cl5Var.b0);
        this.W = cl5Var;
        this.X = cl5Var.i();
        this.Z = -1;
        b();
    }

    public final void a() {
        if (this.X == this.W.i()) {
            return;
        }
        ev2.b();
    }

    @Override // defpackage.m0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.U;
        cl5 cl5Var = this.W;
        cl5Var.add(i, obj);
        this.U++;
        this.V = cl5Var.b();
        this.X = cl5Var.i();
        this.Z = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        cl5 cl5Var = this.W;
        Object[] objArr = cl5Var.Z;
        if (objArr == null) {
            this.Y = null;
            return;
        }
        int i = (cl5Var.b0 - 1) & (-32);
        int i2 = this.U;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (cl5Var.X / 5) + 1;
        ti7 ti7Var = this.Y;
        if (ti7Var == null) {
            this.Y = new ti7(objArr, i2, i, i3);
            return;
        }
        ti7Var.U = i2;
        ti7Var.V = i;
        ti7Var.W = i3;
        if (ti7Var.X.length < i3) {
            ti7Var.X = new Object[i3];
        }
        ti7Var.X[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        ti7Var.Y = r0;
        ti7Var.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            e83.b();
            return null;
        }
        int i = this.U;
        this.Z = i;
        ti7 ti7Var = this.Y;
        cl5 cl5Var = this.W;
        if (ti7Var == null) {
            Object[] objArr = cl5Var.a0;
            this.U = i + 1;
            return objArr[i];
        }
        if (ti7Var.hasNext()) {
            this.U++;
            return ti7Var.next();
        }
        Object[] objArr2 = cl5Var.a0;
        int i2 = this.U;
        this.U = i2 + 1;
        return objArr2[i2 - ti7Var.V];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            e83.b();
            return null;
        }
        int i = this.U;
        this.Z = i - 1;
        ti7 ti7Var = this.Y;
        cl5 cl5Var = this.W;
        if (ti7Var == null) {
            Object[] objArr = cl5Var.a0;
            int i2 = i - 1;
            this.U = i2;
            return objArr[i2];
        }
        int i3 = ti7Var.V;
        if (i <= i3) {
            this.U = i - 1;
            return ti7Var.previous();
        }
        Object[] objArr2 = cl5Var.a0;
        int i4 = i - 1;
        this.U = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.m0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.Z;
        if (i == -1) {
            throw new IllegalStateException();
        }
        cl5 cl5Var = this.W;
        cl5Var.c(i);
        int i2 = this.Z;
        if (i2 < this.U) {
            this.U = i2;
        }
        this.V = cl5Var.b();
        this.X = cl5Var.i();
        this.Z = -1;
        b();
    }

    @Override // defpackage.m0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.Z;
        if (i == -1) {
            throw new IllegalStateException();
        }
        cl5 cl5Var = this.W;
        cl5Var.set(i, obj);
        this.X = cl5Var.i();
        b();
    }
}
