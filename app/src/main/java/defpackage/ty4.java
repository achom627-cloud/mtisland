package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ty4 implements RandomAccess {
    public Object[] U;
    public wx4 V;
    public int W = 0;

    public ty4(Object[] objArr) {
        this.U = objArr;
    }

    public final void b(int i, Object obj) {
        int i2 = this.W + 1;
        if (this.U.length < i2) {
            p(i2);
        }
        Object[] objArr = this.U;
        int i3 = this.W;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.W++;
    }

    public final void c(Object obj) {
        int i = this.W + 1;
        if (this.U.length < i) {
            p(i);
        }
        Object[] objArr = this.U;
        int i2 = this.W;
        objArr[i2] = obj;
        this.W = i2 + 1;
    }

    public final void e(int i, ty4 ty4Var) {
        int i2 = ty4Var.W;
        if (i2 == 0) {
            return;
        }
        int i3 = this.W + i2;
        if (this.U.length < i3) {
            p(i3);
        }
        Object[] objArr = this.U;
        int i4 = this.W;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(ty4Var.U, 0, objArr, i, i2);
        this.W += i2;
    }

    public final void g(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.W + size;
        if (this.U.length < i2) {
            p(i2);
        }
        Object[] objArr = this.U;
        int i3 = this.W;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.W += size;
    }

    public final boolean h(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.W + size;
        if (this.U.length < i3) {
            p(i3);
        }
        Object[] objArr = this.U;
        int i4 = this.W;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                qz8.q();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.W += size;
        return true;
    }

    public final List i() {
        wx4 wx4Var = this.V;
        if (wx4Var != null) {
            return wx4Var;
        }
        wx4 wx4Var2 = new wx4(1, this);
        this.V = wx4Var2;
        return wx4Var2;
    }

    public final void j() {
        Object[] objArr = this.U;
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.W = 0;
    }

    public final boolean k(Object obj) {
        int i = this.W - 1;
        if (i >= 0) {
            for (int i2 = 0; !oz3.d(this.U[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int l(Object obj) {
        Object[] objArr = this.U;
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            if (oz3.d(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean m(Object obj) {
        int iL = l(obj);
        if (iL < 0) {
            return false;
        }
        n(iL);
        return true;
    }

    public final Object n(int i) {
        Object[] objArr = this.U;
        Object obj = objArr[i];
        int i2 = this.W;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.W - 1;
        this.W = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void o(int i, int i2) {
        if (i2 > i) {
            int i3 = this.W;
            if (i2 < i3) {
                Object[] objArr = this.U;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.W;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.U[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.W = i5;
        }
    }

    public final void p(int i) {
        Object[] objArr = this.U;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.U = objArr2;
    }
}
