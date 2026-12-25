package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sk5 implements Iterator, h34 {
    public final vi7[] U;
    public int V;
    public boolean W = true;

    public sk5(ui7 ui7Var, vi7[] vi7VarArr) {
        this.U = vi7VarArr;
        vi7VarArr[0].a(ui7Var.d, Integer.bitCount(ui7Var.a) * 2, 0);
        this.V = 0;
        a();
    }

    public final void a() {
        int i = this.V;
        vi7[] vi7VarArr = this.U;
        vi7 vi7Var = vi7VarArr[i];
        if (vi7Var.W < vi7Var.V) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                vi7 vi7Var2 = vi7VarArr[i];
                int i2 = vi7Var2.W;
                Object[] objArr = vi7Var2.U;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    vi7Var2.W = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.V = iB;
                return;
            }
            if (i > 0) {
                vi7 vi7Var3 = vi7VarArr[i - 1];
                int i3 = vi7Var3.W;
                int length2 = vi7Var3.U.length;
                vi7Var3.W = i3 + 1;
            }
            vi7VarArr[i].a(ui7.e.d, 0, 0);
            i--;
        }
        this.W = false;
    }

    public final int b(int i) {
        vi7[] vi7VarArr = this.U;
        vi7 vi7Var = vi7VarArr[i];
        int i2 = vi7Var.W;
        if (i2 < vi7Var.V) {
            return i;
        }
        Object[] objArr = vi7Var.U;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        ui7 ui7Var = (ui7) obj;
        if (i == 6) {
            vi7 vi7Var2 = vi7VarArr[i + 1];
            Object[] objArr2 = ui7Var.d;
            vi7Var2.a(objArr2, objArr2.length, 0);
        } else {
            vi7VarArr[i + 1].a(ui7Var.d, Integer.bitCount(ui7Var.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.W;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.W) {
            e83.b();
            return null;
        }
        Object next = this.U[this.V].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
