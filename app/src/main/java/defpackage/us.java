package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class us implements Iterator, h34 {
    public int U;
    public int V;
    public boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public us(ys ysVar, int i) {
        this(ysVar.W);
        this.X = i;
        switch (i) {
            case 1:
                this.Y = ysVar;
                this(ysVar.W);
                break;
            default:
                this.Y = ysVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V < this.U;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            e83.b();
            return null;
        }
        int i = this.V;
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                objE = ((ys) obj).e(i);
                break;
            case 1:
                objE = ((ys) obj).h(i);
                break;
            default:
                objE = ((at) obj).V[i];
                break;
        }
        this.V++;
        this.W = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.W) {
            ev2.r("Call next() before removing an element.");
            return;
        }
        int i = this.V - 1;
        this.V = i;
        int i2 = this.X;
        Object obj = this.Y;
        switch (i2) {
            case 0:
                ((ys) obj).f(i);
                break;
            case 1:
                ((ys) obj).f(i);
                break;
            default:
                ((at) obj).b(i);
                break;
        }
        this.U--;
        this.W = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public us(at atVar) {
        this(atVar.W);
        this.X = 2;
        this.Y = atVar;
    }

    public us(int i) {
        this.U = i;
    }
}
