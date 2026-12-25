package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class id4 implements Iterator, h34 {
    public final String U;
    public int V;
    public int W;
    public int X;
    public int Y;

    public id4(String str) {
        this.U = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.V;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.Y < 0) {
            this.V = 2;
            return false;
        }
        String str = this.U;
        int length = str.length();
        int length2 = str.length();
        for (int i4 = this.W; i4 < length2; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < str.length() && str.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.V = 1;
                this.Y = i;
                this.X = length;
                return true;
            }
        }
        i = -1;
        this.V = 1;
        this.Y = i;
        this.X = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            e83.b();
            return null;
        }
        this.V = 0;
        int i = this.X;
        int i2 = this.W;
        this.W = this.Y + i;
        return this.U.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
