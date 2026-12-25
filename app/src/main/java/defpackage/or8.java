package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class or8 extends AbstractMap implements Serializable {
    public static final Object d0 = new Object();
    public transient Object U;
    public transient int[] V;
    public transient Object[] W;
    public transient Object[] X;
    public transient int Y = Math.min(Math.max(12, 1), 1073741823);
    public transient int Z;
    public transient ar8 a0;
    public transient ar8 b0;
    public transient kr8 c0;

    public final int[] a() {
        int[] iArr = this.V;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.W;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.X;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.Y += 32;
        Map mapD = d();
        if (mapD != null) {
            this.Y = Math.min(Math.max(size(), 3), 1073741823);
            mapD.clear();
            this.U = null;
            this.Z = 0;
            return;
        }
        Arrays.fill(b(), 0, this.Z, (Object) null);
        Arrays.fill(c(), 0, this.Z, (Object) null);
        Object obj = this.U;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.Z, 0);
        this.Z = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsKey(obj);
        }
        return h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsValue(obj);
        }
        for (int i = 0; i < this.Z; i++) {
            if (u69.d(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.U;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i, int i2) {
        Object obj = this.U;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            objArrC[i] = null;
            iArrA[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrB[i3];
        objArrB[i] = obj2;
        objArrC[i] = objArrC[i3];
        objArrB[i3] = null;
        objArrC[i3] = null;
        iArrA[i] = iArrA[i3];
        iArrA[i3] = 0;
        int iL = r79.l(obj2) & i2;
        int iC = p79.c(iL, obj);
        if (iC == size) {
            p79.e(iL, obj, i4);
            return;
        }
        while (true) {
            int i5 = iC - 1;
            int i6 = iArrA[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArrA[i5] = ((~i2) & i6) | (i4 & i2);
                return;
            }
            iC = i7;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ar8 ar8Var = this.b0;
        if (ar8Var != null) {
            return ar8Var;
        }
        ar8 ar8Var2 = new ar8(this, 0);
        this.b0 = ar8Var2;
        return ar8Var2;
    }

    public final boolean f() {
        return this.U == null;
    }

    public final int g() {
        return (1 << (this.Y & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.get(obj);
        }
        int iH = h(obj);
        if (iH == -1) {
            return null;
        }
        return c()[iH];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int iL = r79.l(obj);
        int iG = g();
        Object obj2 = this.U;
        Objects.requireNonNull(obj2);
        int iC = p79.c(iL & iG, obj2);
        if (iC != 0) {
            int i = ~iG;
            int i2 = iL & i;
            do {
                int i3 = iC - 1;
                int i4 = a()[i3];
                if ((i4 & i) == i2 && u69.d(obj, b()[i3])) {
                    return i3;
                }
                iC = i4 & iG;
            } while (iC != 0);
        }
        return -1;
    }

    public final int i(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object objD = p79.d(i2);
        if (i4 != 0) {
            p79.e(i3 & i5, objD, i4 + 1);
        }
        Object obj = this.U;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i6 = 0; i6 <= i; i6++) {
            int iC = p79.c(i6, obj);
            while (iC != 0) {
                int i7 = iC - 1;
                int i8 = iArrA[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iC2 = p79.c(i10, objD);
                p79.e(i10, objD, iC);
                iArrA[i7] = ((~i5) & i9) | (iC2 & i5);
                iC = i8 & i;
            }
        }
        this.U = objD;
        this.Y = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.Y & (-32));
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int iG = g();
            Object obj2 = this.U;
            Objects.requireNonNull(obj2);
            int iB = p79.b(obj, null, iG, obj2, a(), b(), null);
            if (iB != -1) {
                Object obj3 = c()[iB];
                e(iB, iG);
                this.Z--;
                this.Y += 32;
                return obj3;
            }
        }
        return d0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        ar8 ar8Var = this.a0;
        if (ar8Var != null) {
            return ar8Var;
        }
        ar8 ar8Var2 = new ar8(this, 1);
        this.a0 = ar8Var2;
        return ar8Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 32;
        if (f()) {
            z69.e("Arrays already allocated", f());
            int i3 = this.Y;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.U = p79.d(iMax2);
            this.Y = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.Y & (-32));
            this.V = new int[i3];
            this.W = new Object[i3];
            this.X = new Object[i3];
        }
        Map mapD = d();
        if (mapD != null) {
            return mapD.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i4 = this.Z;
        int i5 = i4 + 1;
        int iL = r79.l(obj);
        int iG = g();
        int i6 = iL & iG;
        Object obj3 = this.U;
        Objects.requireNonNull(obj3);
        int iC = p79.c(i6, obj3);
        if (iC == 0) {
            if (i5 > iG) {
                iG = i(iG, (iG + 1) * (iG < 32 ? 4 : 2), iL, i4);
            } else {
                Object obj4 = this.U;
                Objects.requireNonNull(obj4);
                p79.e(i6, obj4, i5);
            }
            i = 1;
        } else {
            int i7 = ~iG;
            int i8 = iL & i7;
            int i9 = 0;
            while (true) {
                int i10 = iC - 1;
                int i11 = iArrA[i10];
                i = 1;
                int i12 = i11 & i7;
                int i13 = i2;
                if (i12 == i8 && u69.d(obj, objArrB[i10])) {
                    Object obj5 = objArrC[i10];
                    objArrC[i10] = obj2;
                    return obj5;
                }
                int i14 = i11 & iG;
                int i15 = i9 + 1;
                if (i14 == 0) {
                    if (i15 < 9) {
                        if (i5 <= iG) {
                            iArrA[i10] = (i5 & iG) | i12;
                            break;
                        }
                        iG = i(iG, (iG + 1) * (iG < i13 ? 4 : 2), iL, i4);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                    int i16 = isEmpty() ? -1 : 0;
                    while (i16 >= 0) {
                        linkedHashMap.put(b()[i16], c()[i16]);
                        int i17 = i16 + 1;
                        i16 = i17 < this.Z ? i17 : -1;
                    }
                    this.U = linkedHashMap;
                    this.V = null;
                    this.W = null;
                    this.X = null;
                    this.Y += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                i9 = i15;
                iC = i14;
                i2 = i13;
            }
        }
        int length = a().length;
        if (i5 > length) {
            int i18 = i;
            int iMin = Math.min(1073741823, (Math.max(i18, length >>> 1) + length) | i18);
            if (iMin != length) {
                this.V = Arrays.copyOf(a(), iMin);
                this.W = Arrays.copyOf(b(), iMin);
                this.X = Arrays.copyOf(c(), iMin);
            }
        }
        a()[i4] = (~iG) & iL;
        b()[i4] = obj;
        c()[i4] = obj2;
        this.Z = i5;
        this.Y += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.remove(obj);
        }
        Object objJ = j(obj);
        if (objJ == d0) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapD = d();
        return mapD != null ? mapD.size() : this.Z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        kr8 kr8Var = this.c0;
        if (kr8Var != null) {
            return kr8Var;
        }
        kr8 kr8Var2 = new kr8(this);
        this.c0 = kr8Var2;
        return kr8Var2;
    }
}
