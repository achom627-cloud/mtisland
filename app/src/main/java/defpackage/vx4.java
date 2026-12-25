package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vx4 implements ListIterator, h34 {
    public final /* synthetic */ int U;
    public final List V;
    public int W;

    public vx4(List list, int i, int i2) {
        this.U = i2;
        switch (i2) {
            case 1:
                this.V = list;
                this.W = i;
                break;
            default:
                this.V = list;
                this.W = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                int i2 = this.W + 1;
                this.W = i2;
                list.add(i2, obj);
                break;
            default:
                list.add(this.W, obj);
                this.W++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                return this.W < list.size() - 1;
            default:
                return this.W < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.U) {
            case 0:
                return this.W >= 0;
            default:
                return this.W > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                int i2 = this.W + 1;
                this.W = i2;
                return list.get(i2);
            default:
                int i3 = this.W;
                this.W = i3 + 1;
                return list.get(i3);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.U) {
            case 0:
                return this.W + 1;
            default:
                return this.W;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                int i2 = this.W;
                this.W = i2 - 1;
                return list.get(i2);
            default:
                int i3 = this.W - 1;
                this.W = i3;
                return list.get(i3);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.U) {
            case 0:
                return this.W;
            default:
                return this.W - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                list.remove(this.W);
                this.W--;
                break;
            default:
                int i2 = this.W - 1;
                this.W = i2;
                list.remove(i2);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                list.set(this.W, obj);
                break;
            default:
                list.set(this.W, obj);
                break;
        }
    }
}
