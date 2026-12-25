package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cl5 extends p0 implements Collection, i34 {
    public s0 U;
    public Object[] V;
    public Object[] W;
    public int X;
    public sv4 Y = new sv4(19);
    public Object[] Z;
    public Object[] a0;
    public int b0;

    public cl5(s0 s0Var, Object[] objArr, Object[] objArr2, int i) {
        this.U = s0Var;
        this.V = objArr;
        this.W = objArr2;
        this.X = i;
        this.Z = objArr;
        this.a0 = objArr2;
        this.b0 = s0Var.b();
    }

    public static void h(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final int A(z83 z83Var, Object[] objArr, int i, yx2 yx2Var) {
        Object[] objArrO = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) z83Var.n(obj)).booleanValue()) {
                if (!z) {
                    objArrO = o(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrO[i2] = obj;
                i2++;
            }
        }
        yx2Var.a = objArrO;
        return i2;
    }

    public final int B(z83 z83Var, int i, yx2 yx2Var) {
        int iA = A(z83Var, this.a0, i, yx2Var);
        Object obj = yx2Var.a;
        if (iA == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iA, i, (Object) null);
        this.a0 = objArr;
        this.b0 -= i - iA;
        return iA;
    }

    public final boolean C(z83 z83Var) {
        int i;
        z83 z83Var2 = z83Var;
        int I = I();
        Object[] objArrS = null;
        yx2 yx2Var = new yx2(null);
        boolean z = false;
        if (this.Z != null) {
            m0 m0VarN = n(0);
            int iA = 32;
            while (iA == 32 && m0VarN.hasNext()) {
                iA = A(z83Var2, (Object[]) m0VarN.next(), 32, yx2Var);
            }
            if (iA == 32) {
                int iB = B(z83Var2, I, yx2Var);
                if (iB == 0) {
                    u(this.Z, this.b0, this.X);
                }
                if (iB != I) {
                }
            } else {
                int i2 = (m0VarN.U - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iZ = iA;
                while (m0VarN.hasNext()) {
                    iZ = z(z83Var2, (Object[]) m0VarN.next(), 32, iZ, yx2Var, arrayList2, arrayList);
                    z83Var2 = z83Var;
                }
                int iZ2 = z(z83Var, this.a0, I, iZ, yx2Var, arrayList2, arrayList);
                Object obj = yx2Var.a;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iZ2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrV = this.Z;
                if (zIsEmpty) {
                    objArrV.getClass();
                } else {
                    objArrV = v(objArrV, i2, this.X, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    wr5.a("invalid size");
                }
                if (size == 0) {
                    this.X = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.X;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.X = i - 5;
                        Object[] objArr2 = objArrV[0];
                        objArr2.getClass();
                        objArrV = objArr2;
                    }
                    objArrS = s(objArrV, i3, i);
                }
                this.Z = objArrS;
                this.a0 = objArr;
                this.b0 = size + iZ2;
            }
            z = true;
        } else if (B(z83Var2, I, yx2Var) != I) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] D(Object[] objArr, int i, int i2, yx2 yx2Var) {
        int iC = um8.c(i2, i);
        if (i == 0) {
            Object obj = objArr[iC];
            Object[] objArrO = o(objArr);
            bt.k(iC, iC + 1, 32, objArr, objArrO);
            objArrO[31] = yx2Var.a;
            yx2Var.a = obj;
            return objArrO;
        }
        int iC2 = objArr[31] == null ? um8.c(F() - 1, i) : 31;
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        int i4 = iC + 1;
        if (i4 <= iC2) {
            while (true) {
                Object obj2 = objArrO2[iC2];
                obj2.getClass();
                objArrO2[iC2] = D((Object[]) obj2, i3, 0, yx2Var);
                if (iC2 == i4) {
                    break;
                }
                iC2--;
            }
        }
        Object obj3 = objArrO2[iC];
        obj3.getClass();
        objArrO2[iC] = D((Object[]) obj3, i3, i2, yx2Var);
        return objArrO2;
    }

    public final Object E(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.b0 - i;
        Object[] objArr2 = this.a0;
        if (i4 == 1) {
            Object obj = objArr2[0];
            u(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrO = o(objArr2);
        bt.k(i3, i3 + 1, i4, objArr2, objArrO);
        objArrO[i4 - 1] = null;
        this.Z = objArr;
        this.a0 = objArrO;
        this.b0 = (i + i4) - 1;
        this.X = i2;
        return obj2;
    }

    public final int F() {
        int i = this.b0;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] G(Object[] objArr, int i, int i2, Object obj, yx2 yx2Var) {
        int iC = um8.c(i2, i);
        Object[] objArrO = o(objArr);
        if (i != 0) {
            Object obj2 = objArrO[iC];
            obj2.getClass();
            objArrO[iC] = G((Object[]) obj2, i - 5, i2, obj, yx2Var);
            return objArrO;
        }
        if (objArrO != objArr) {
            ((AbstractList) this).modCount++;
        }
        yx2Var.a = objArrO[iC];
        objArrO[iC] = obj;
        return objArrO;
    }

    public final void H(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrQ;
        if (i3 < 1) {
            wr5.a("requires at least one nullBuffer");
        }
        Object[] objArrO = o(objArr);
        objArr2[0] = objArrO;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            bt.k(size + 1, i4, i2, objArrO, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrQ = objArrO;
            } else {
                objArrQ = q();
                i3--;
                objArr2[i3] = objArrQ;
            }
            int i7 = i2 - i6;
            bt.k(0, i7, i2, objArrO, objArr3);
            bt.k(size + 1, i4, i7, objArrO, objArrQ);
            objArr3 = objArrQ;
        }
        Iterator it = collection.iterator();
        h(objArrO, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrQ2 = q();
            h(objArrQ2, 0, it);
            objArr2[i8] = objArrQ2;
        }
        h(objArr3, 0, it);
    }

    public final int I() {
        int i = this.b0;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        laa.c(i, b());
        if (i == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iF = F();
        if (i >= iF) {
            l(this.Z, i - iF, obj);
            return;
        }
        yx2 yx2Var = new yx2(null);
        Object[] objArr = this.Z;
        objArr.getClass();
        l(k(objArr, this.X, i, obj, yx2Var), 0, yx2Var.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrQ;
        laa.c(i, this.b0);
        if (i == this.b0) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.b0 - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.a0;
            Object[] objArrO = o(objArr);
            bt.k(size2 + 1, i3, I(), objArr, objArrO);
            h(objArrO, i3, collection.iterator());
            this.a0 = objArrO;
            this.b0 = collection.size() + this.b0;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int I = I();
        int size3 = collection.size() + this.b0;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= F()) {
            objArrQ = q();
            collection2 = collection;
            H(collection2, i, this.a0, I, objArr2, size, objArrQ);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.a0;
            if (size3 > I) {
                int i4 = size3 - I;
                Object[] objArrP = p(i4, objArr3);
                j(collection2, i, i4, objArr2, size, objArrP);
                objArr2 = objArr2;
                objArrQ = objArrP;
            } else {
                objArrQ = q();
                int i5 = I - size3;
                bt.k(0, i5, I, objArr3, objArrQ);
                int i6 = 32 - i5;
                Object[] objArrP2 = p(i6, this.a0);
                int i7 = size - 1;
                objArr2[i7] = objArrP2;
                j(collection2, i, i6, objArr2, i7, objArrP2);
                collection2 = collection2;
            }
        }
        this.Z = w(this.Z, i2, objArr2);
        this.a0 = objArrQ;
        this.b0 = collection2.size() + this.b0;
        return true;
    }

    @Override // defpackage.p0
    public final int b() {
        return this.b0;
    }

    @Override // defpackage.p0
    public final Object c(int i) {
        laa.b(i, b());
        ((AbstractList) this).modCount++;
        int iF = F();
        if (i >= iF) {
            return E(this.Z, iF, this.X, i - iF);
        }
        yx2 yx2Var = new yx2(this.a0[0]);
        Object[] objArr = this.Z;
        objArr.getClass();
        E(D(objArr, this.X, i, yx2Var), iF, this.X, 0);
        return yx2Var.a;
    }

    public final s0 e() {
        s0 bl5Var;
        Object[] objArr = this.Z;
        if (objArr == this.V && this.a0 == this.W) {
            bl5Var = this.U;
        } else {
            this.Y = new sv4(19);
            this.V = objArr;
            Object[] objArr2 = this.a0;
            this.W = objArr2;
            if (objArr == null) {
                bl5Var = objArr2.length == 0 ? nv6.V : new nv6(Arrays.copyOf(objArr2, this.b0));
            } else {
                bl5Var = new bl5(objArr, objArr2, this.b0, this.X);
            }
        }
        this.U = bl5Var;
        return bl5Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        laa.b(i, b());
        if (F() <= i) {
            objArr = this.a0;
        } else {
            Object[] objArr2 = this.Z;
            objArr2.getClass();
            for (int i2 = this.X; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[um8.c(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final int i() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.Z == null) {
            ev2.r("root is null");
            return;
        }
        int i4 = i >> 5;
        m0 m0VarN = n(F() >> 5);
        int i5 = i3;
        Object[] objArrP = objArr2;
        while (m0VarN.U - 1 != i4) {
            Object[] objArr3 = (Object[]) m0VarN.previous();
            bt.k(0, 32 - i2, 32, objArr3, objArrP);
            objArrP = p(i2, objArr3);
            i5--;
            objArr[i5] = objArrP;
        }
        Object[] objArr4 = (Object[]) m0VarN.previous();
        int iF = i3 - (((F() >> 5) - 1) - i4);
        if (iF < i3) {
            objArr2 = objArr[iF];
            objArr2.getClass();
        }
        H(collection, i, objArr4, 32, objArr, iF, objArr2);
    }

    public final Object[] k(Object[] objArr, int i, int i2, Object obj, yx2 yx2Var) {
        Object obj2;
        int iC = um8.c(i2, i);
        if (i == 0) {
            yx2Var.a = objArr[31];
            Object[] objArrO = o(objArr);
            bt.k(iC + 1, iC, 31, objArr, objArrO);
            objArrO[iC] = obj;
            return objArrO;
        }
        Object[] objArrO2 = o(objArr);
        int i3 = i - 5;
        Object obj3 = objArrO2[iC];
        obj3.getClass();
        objArrO2[iC] = k((Object[]) obj3, i3, i2, obj, yx2Var);
        while (true) {
            iC++;
            if (iC >= 32 || (obj2 = objArrO2[iC]) == null) {
                break;
            }
            objArrO2[iC] = k((Object[]) obj2, i3, 0, yx2Var.a, yx2Var);
        }
        return objArrO2;
    }

    public final void l(Object[] objArr, int i, Object obj) {
        int I = I();
        Object[] objArrO = o(this.a0);
        Object[] objArr2 = this.a0;
        if (I >= 32) {
            Object obj2 = objArr2[31];
            bt.k(i + 1, i, 31, objArr2, objArrO);
            objArrO[i] = obj;
            x(objArr, objArrO, r(obj2));
            return;
        }
        bt.k(i + 1, i, I, objArr2, objArrO);
        objArrO[i] = obj;
        this.Z = objArr;
        this.a0 = objArrO;
        this.b0++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        laa.c(i, this.b0);
        return new el5(this, i);
    }

    public final boolean m(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.Y;
    }

    public final m0 n(int i) {
        Object[] objArr = this.Z;
        if (objArr == null) {
            ev2.r("Invalid root");
            return null;
        }
        int iF = F() >> 5;
        laa.c(i, iF);
        int i2 = this.X;
        return i2 == 0 ? new e90(i, objArr) : new ti7(objArr, i, iF, i2 / 5);
    }

    public final Object[] o(Object[] objArr) {
        if (objArr == null) {
            return q();
        }
        if (m(objArr)) {
            return objArr;
        }
        Object[] objArrQ = q();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        bt.o(0, length, 6, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] p(int i, Object[] objArr) {
        if (m(objArr)) {
            bt.k(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrQ = q();
        bt.k(i, 0, 32 - i, objArr, objArrQ);
        return objArrQ;
    }

    public final Object[] q() {
        Object[] objArr = new Object[33];
        objArr[32] = this.Y;
        return objArr;
    }

    public final Object[] r(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.Y;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return C(new r0(1, collection));
    }

    public final Object[] s(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            wr5.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iC = um8.c(i, i2);
        Object obj = objArr[iC];
        obj.getClass();
        Object objS = s((Object[]) obj, i, i2 - 5);
        if (iC < 31) {
            int i3 = iC + 1;
            if (objArr[i3] != null) {
                if (m(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrQ = q();
                bt.k(0, 0, i3, objArr, objArrQ);
                objArr = objArrQ;
            }
        }
        if (objS == objArr[iC]) {
            return objArr;
        }
        Object[] objArrO = o(objArr);
        objArrO[iC] = objS;
        return objArrO;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        laa.b(i, b());
        if (F() > i) {
            yx2 yx2Var = new yx2(null);
            Object[] objArr = this.Z;
            objArr.getClass();
            this.Z = G(objArr, this.X, i, obj, yx2Var);
            return yx2Var.a;
        }
        Object[] objArrO = o(this.a0);
        if (objArrO != this.a0) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrO[i2];
        objArrO[i2] = obj;
        this.a0 = objArrO;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, int i2, yx2 yx2Var) {
        Object[] objArrT;
        int iC = um8.c(i2 - 1, i);
        if (i == 5) {
            yx2Var.a = objArr[iC];
            objArrT = null;
        } else {
            Object obj = objArr[iC];
            obj.getClass();
            objArrT = t((Object[]) obj, i - 5, i2, yx2Var);
        }
        if (objArrT == null && iC == 0) {
            return null;
        }
        Object[] objArrO = o(objArr);
        objArrO[iC] = objArrT;
        return objArrO;
    }

    public final void u(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.Z = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.a0 = objArr;
            this.b0 = i;
            this.X = i2;
            return;
        }
        yx2 yx2Var = new yx2(null);
        objArr.getClass();
        Object[] objArrT = t(objArr, i2, i, yx2Var);
        objArrT.getClass();
        Object obj = yx2Var.a;
        obj.getClass();
        this.a0 = (Object[]) obj;
        this.b0 = i;
        if (objArrT[1] == null) {
            this.Z = (Object[]) objArrT[0];
            this.X = i2 - 5;
        } else {
            this.Z = objArrT;
            this.X = i2;
        }
    }

    public final Object[] v(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            wr5.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            wr5.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrO = o(objArr);
        int iC = um8.c(i, i2);
        int i3 = i2 - 5;
        objArrO[iC] = v((Object[]) objArrO[iC], i, i3, it);
        while (true) {
            iC++;
            if (iC >= 32 || !it.hasNext()) {
                break;
            }
            objArrO[iC] = v((Object[]) objArrO[iC], 0, i3, it);
        }
        return objArrO;
    }

    public final Object[] w(Object[] objArr, int i, Object[][] objArr2) {
        i0 i0Var = new i0(objArr2);
        int i2 = i >> 5;
        int i3 = this.X;
        Object[] objArrV = i2 < (1 << i3) ? v(objArr, i, i3, i0Var) : o(objArr);
        while (i0Var.hasNext()) {
            this.X += 5;
            objArrV = r(objArrV);
            int i4 = this.X;
            v(objArrV, 1 << i4, i4, i0Var);
        }
        return objArrV;
    }

    public final void x(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.b0;
        int i2 = i >> 5;
        int i3 = this.X;
        if (i2 > (1 << i3)) {
            this.Z = y(this.X + 5, r(objArr), objArr2);
            this.a0 = objArr3;
            this.X += 5;
            this.b0++;
            return;
        }
        if (objArr == null) {
            this.Z = objArr2;
            this.a0 = objArr3;
            this.b0 = i + 1;
        } else {
            this.Z = y(i3, objArr, objArr2);
            this.a0 = objArr3;
            this.b0++;
        }
    }

    public final Object[] y(int i, Object[] objArr, Object[] objArr2) {
        int iC = um8.c(b() - 1, i);
        Object[] objArrO = o(objArr);
        if (i == 5) {
            objArrO[iC] = objArr2;
            return objArrO;
        }
        objArrO[iC] = y(i - 5, (Object[]) objArrO[iC], objArr2);
        return objArrO;
    }

    public final int z(z83 z83Var, Object[] objArr, int i, int i2, yx2 yx2Var, ArrayList arrayList, ArrayList arrayList2) {
        if (m(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = yx2Var.a;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrQ = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) z83Var.n(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrQ = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : q();
                    i2 = 0;
                }
                objArrQ[i2] = obj2;
                i2++;
            }
        }
        yx2Var.a = objArrQ;
        if (objArr2 != objArrQ) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int I = I();
        if (I < 32) {
            Object[] objArrO = o(this.a0);
            objArrO[I] = obj;
            this.a0 = objArrO;
            this.b0 = b() + 1;
        } else {
            x(this.Z, this.a0, r(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int I = I();
        Iterator it = collection.iterator();
        if (32 - I >= collection.size()) {
            Object[] objArrO = o(this.a0);
            h(objArrO, I, it);
            this.a0 = objArrO;
            this.b0 = collection.size() + this.b0;
            return true;
        }
        int size = ((collection.size() + I) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrO2 = o(this.a0);
        h(objArrO2, I, it);
        objArr[0] = objArrO2;
        for (int i = 1; i < size; i++) {
            Object[] objArrQ = q();
            h(objArrQ, 0, it);
            objArr[i] = objArrQ;
        }
        this.Z = w(this.Z, F(), objArr);
        Object[] objArrQ2 = q();
        h(objArrQ2, 0, it);
        this.a0 = objArrQ2;
        this.b0 = collection.size() + this.b0;
        return true;
    }
}
