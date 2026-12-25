package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class js8 {
    public Object[] a;
    public int b;
    public boolean c;

    public js8(int i) {
        switch (i) {
            case 1:
                this.a = new Object[4];
                this.b = 0;
                break;
            default:
                this.a = new Object[4];
                this.b = 0;
                break;
        }
    }

    public static int a(int i, int i2) {
        if (i2 < 0) {
            ev2.o("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int iHighestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = iHighestOneBit + iHighestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    public void b(Object obj) {
        obj.getClass();
        d(this.b + 1);
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public void c(Object obj) {
        obj.getClass();
        int length = this.a.length;
        int iA = a(length, this.b + 1);
        if (iA > length || this.c) {
            this.a = Arrays.copyOf(this.a, iA);
            this.c = false;
        }
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
    }

    public void d(int i) {
        Object[] objArr = this.a;
        int length = objArr.length;
        if (length >= i) {
            if (this.c) {
                this.a = (Object[]) objArr.clone();
                this.c = false;
                return;
            }
            return;
        }
        int i2 = length + (length >> 1) + 1;
        if (i2 < i) {
            int iHighestOneBit = Integer.highestOneBit(i - 1);
            i2 = iHighestOneBit + iHighestOneBit;
        }
        if (i2 < 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.a = Arrays.copyOf(objArr, i2);
        this.c = false;
    }

    public vu8 e() {
        this.c = true;
        Object[] objArr = this.a;
        int i = this.b;
        ns8 ns8Var = us8.V;
        return i == 0 ? vu8.Y : new vu8(i, objArr);
    }
}
