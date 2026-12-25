package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nv6 extends s0 {
    public static final nv6 V = new nv6(new Object[0]);
    public final Object[] U;

    public nv6(Object[] objArr) {
        this.U = objArr;
    }

    @Override // defpackage.y
    public final int b() {
        return this.U.length;
    }

    @Override // defpackage.s0
    public final s0 c(int i, Object obj) {
        Object[] objArr = this.U;
        laa.c(i, objArr.length);
        if (i == objArr.length) {
            return e(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            bt.o(0, i, 6, objArr, objArr2);
            bt.k(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new nv6(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        bt.k(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new bl5(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // defpackage.s0
    public final s0 e(Object obj) {
        Object[] objArr = this.U;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new nv6(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new bl5(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr = this.U;
        laa.b(i, objArr.length);
        return objArr[i];
    }

    @Override // defpackage.s0
    public final s0 h(Collection collection) {
        Object[] objArr = this.U;
        if (collection.size() + objArr.length > 32) {
            cl5 cl5VarI = i();
            cl5VarI.addAll(collection);
            return cl5VarI.e();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new nv6(objArrCopyOf);
    }

    @Override // defpackage.s0
    public final cl5 i() {
        return new cl5(this, null, this.U, 0);
    }

    @Override // defpackage.l0, java.util.List
    public final int indexOf(Object obj) {
        return bt.C(this.U, obj);
    }

    @Override // defpackage.s0
    public final s0 j(r0 r0Var) {
        Object[] objArr = this.U;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) r0Var.n(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? V : new nv6(bt.r(objArrCopyOf, 0, length));
    }

    @Override // defpackage.s0
    public final s0 k(int i) {
        Object[] objArr = this.U;
        laa.b(i, objArr.length);
        if (objArr.length == 1) {
            return V;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        bt.k(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new nv6(objArrCopyOf);
    }

    @Override // defpackage.s0
    public final s0 l(int i, Object obj) {
        Object[] objArr = this.U;
        laa.b(i, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new nv6(objArrCopyOf);
    }

    @Override // defpackage.l0, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.U;
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i >= 0) {
                        length = i;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.U;
        laa.c(i, objArr.length);
        return new e90(objArr, i, objArr.length);
    }
}
