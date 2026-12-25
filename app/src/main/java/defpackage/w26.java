package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w26 implements Map, Serializable {
    public static final w26 b0;
    public static final w26 c0;
    public final /* synthetic */ int U;
    public final transient Object V;
    public final transient Object[] W;
    public final transient int X;
    public transient AbstractCollection Y;
    public transient AbstractCollection Z;
    public transient AbstractCollection a0;

    static {
        int i = 0;
        Object obj = null;
        b0 = new w26(i, 0, obj, new Object[0]);
        c0 = new w26(i, 1, obj, new Object[0]);
    }

    public /* synthetic */ w26(int i, int i2, Object obj, Object[] objArr) {
        this.U = i2;
        this.V = obj;
        this.W = objArr;
        this.X = i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[PHI: r4 r16 r17
      0x00b4: PHI (r4v6 ??) = (r4v2 ??), (r4v4 short[]), (r4v8 ??) binds: [B:67:0x0177, B:50:0x0115, B:32:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r16v1 boolean) = (r16v0 boolean), (r16v0 boolean), (r16v3 boolean) binds: [B:67:0x0177, B:50:0x0115, B:32:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r17v1 char) = (r17v0 char), (r17v0 char), (r17v3 char) binds: [B:67:0x0177, B:50:0x0115, B:32:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static w26 a(int i, Object[] objArr, cf cfVar) {
        boolean z;
        char c;
        short[] sArr;
        boolean z2;
        ?? r6;
        boolean z3;
        ?? r16;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return c0;
        }
        zq8 zq8Var = null;
        ?? r3 = 0;
        zq8 zq8Var2 = null;
        zq8 zq8Var3 = null;
        boolean z4 = false;
        int i3 = 1;
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new w26(i3, i3, zq8Var, objArrCopyOf);
        }
        f79.m(i2, objArrCopyOf.length >> 1);
        int iK = fr8.k(i2);
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            r16 = 0;
            i2 = 1;
            c = 2;
        } else {
            int i4 = iK - 1;
            byte b = -1;
            if (iK <= 128) {
                byte[] bArr = new byte[iK];
                Arrays.fill(bArr, (byte) -1);
                int i5 = 0;
                int i6 = 0;
                while (i5 < i2) {
                    int i7 = i6 + i6;
                    int i8 = i5 + i5;
                    Object obj = objArrCopyOf[i8];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i8 ^ 1];
                    Objects.requireNonNull(obj2);
                    int iH = l79.h(obj.hashCode());
                    while (true) {
                        int i9 = iH & i4;
                        z3 = z4;
                        int i10 = bArr[i9] & 255;
                        if (i10 == 255) {
                            bArr[i9] = (byte) i7;
                            if (i6 < i5) {
                                objArrCopyOf[i7] = obj;
                                objArrCopyOf[i7 ^ 1] = obj2;
                            }
                            i6++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i10 == true ? 1 : 0])) {
                            int i11 = ~i10;
                            Object obj3 = objArrCopyOf[i11 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            zq8 zq8Var4 = new zq8(obj, obj2, obj3);
                            objArrCopyOf[i11 == true ? 1 : 0] = obj2;
                            zq8Var2 = zq8Var4;
                            break;
                        }
                        iH = i9 + 1;
                        z4 = z3;
                    }
                    i5++;
                    z4 = z3;
                }
                z = z4;
                c = 2;
                r6 = bArr;
                z2 = z;
                if (i6 == i2) {
                    r3 = r6;
                    r16 = z2;
                } else {
                    sArr = new Object[3];
                    sArr[z ? 1 : 0] = bArr;
                    sArr[1] = Integer.valueOf(i6);
                    sArr[2] = zq8Var2;
                    r3 = sArr;
                    r16 = z;
                }
            } else {
                z = false;
                c = 2;
                if (iK <= 32768) {
                    sArr = new short[iK];
                    Arrays.fill(sArr, (short) -1);
                    int i12 = 0;
                    for (int i13 = 0; i13 < i2; i13++) {
                        int i14 = i12 + i12;
                        int i15 = i13 + i13;
                        Object obj4 = objArrCopyOf[i15];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i15 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iH2 = l79.h(obj4.hashCode());
                        while (true) {
                            int i16 = iH2 & i4;
                            char c2 = (char) sArr[i16];
                            if (c2 == 65535) {
                                sArr[i16] = (short) i14;
                                if (i12 < i13) {
                                    objArrCopyOf[i14] = obj4;
                                    objArrCopyOf[i14 ^ 1] = obj5;
                                }
                                i12++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c2])) {
                                int i17 = c2 ^ 1;
                                Object obj6 = objArrCopyOf[i17 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                zq8 zq8Var5 = new zq8(obj4, obj5, obj6);
                                objArrCopyOf[i17 == true ? 1 : 0] = obj5;
                                zq8Var3 = zq8Var5;
                                break;
                            }
                            iH2 = i16 + 1;
                        }
                    }
                    if (i12 == i2) {
                        r3 = sArr;
                        r16 = z;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i12), zq8Var3};
                        z2 = z;
                        r3 = r6;
                        r16 = z2;
                    }
                } else {
                    sArr = new int[iK];
                    Arrays.fill((int[]) sArr, -1);
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < i2) {
                        int i20 = i19 + i19;
                        int i21 = i18 + i18;
                        Object obj7 = objArrCopyOf[i21];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i21 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iH3 = l79.h(obj7.hashCode());
                        while (true) {
                            int i22 = iH3 & i4;
                            ?? r15 = sArr[i22];
                            if (r15 == b) {
                                sArr[i22] = i20;
                                if (i19 < i18) {
                                    objArrCopyOf[i20] = obj7;
                                    objArrCopyOf[i20 ^ 1] = obj8;
                                }
                                i19++;
                                break;
                            }
                            if (obj7.equals(objArrCopyOf[r15])) {
                                int i23 = r15 ^ 1;
                                Object obj9 = objArrCopyOf[i23 == true ? 1 : 0];
                                Objects.requireNonNull(obj9);
                                zq8 zq8Var6 = new zq8(obj7, obj8, obj9);
                                objArrCopyOf[i23 == true ? 1 : 0] = obj8;
                                zq8Var = zq8Var6;
                                break;
                            }
                            iH3 = i22 + 1;
                            b = -1;
                        }
                        i18++;
                        b = -1;
                    }
                    if (i19 == i2) {
                        r3 = sArr;
                        r16 = z;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i19), zq8Var};
                        z2 = z;
                        r3 = r6;
                        r16 = z2;
                    }
                }
            }
        }
        boolean z5 = r3 instanceof Object[];
        ?? r4 = r3;
        if (z5) {
            Object[] objArr2 = (Object[]) r3;
            zq8 zq8Var7 = (zq8) objArr2[c];
            if (cfVar == null) {
                throw zq8Var7.a();
            }
            cfVar.X = zq8Var7;
            Object obj10 = objArr2[r16];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r4 = obj10;
            i2 = iIntValue;
        }
        return new w26(i2, i3, r4, objArrCopyOf);
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.U) {
            case 0:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.U) {
            case 0:
                v26 v26Var = (v26) this.a0;
                if (v26Var == null) {
                    v26Var = new v26(this.W, 1, this.X);
                    this.a0 = v26Var;
                }
                return v26Var.contains(obj);
            default:
                fs8 fs8Var = (fs8) this.a0;
                if (fs8Var == null) {
                    fs8Var = new fs8(this.W, 1, this.X);
                    this.a0 = fs8Var;
                }
                return fs8Var.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.U) {
            case 0:
                t26 t26Var = (t26) this.Y;
                if (t26Var != null) {
                    return t26Var;
                }
                t26 t26Var2 = new t26(this, this.W, this.X);
                this.Y = t26Var2;
                return t26Var2;
            default:
                yr8 yr8Var = (yr8) this.Y;
                if (yr8Var != null) {
                    return yr8Var;
                }
                yr8 yr8Var2 = new yr8(this, this.W, this.X);
                this.Y = yr8Var2;
                return yr8Var2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.U) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Map)) {
                    return false;
                }
                return ((bu3) entrySet()).equals(((Map) obj).entrySet());
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:5:0x0016  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        int i = this.U;
        Object obj4 = this.V;
        Object[] objArr = this.W;
        int i2 = this.X;
        switch (i) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else if (i2 == 1) {
                    Object obj5 = objArr[0];
                    Objects.requireNonNull(obj5);
                    if (obj5.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                    } else {
                        obj2 = null;
                    }
                } else if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iE = a3a.e(obj.hashCode());
                    while (true) {
                        int i3 = iE & length;
                        int i4 = bArr[i3] & 255;
                        if (i4 != 255) {
                            if (obj.equals(objArr[i4])) {
                                obj2 = objArr[i4 ^ 1];
                            } else {
                                iE = i3 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iE2 = a3a.e(obj.hashCode());
                    while (true) {
                        int i5 = iE2 & length2;
                        int i6 = sArr[i5] & 65535;
                        if (i6 != 65535) {
                            if (obj.equals(objArr[i6])) {
                                obj2 = objArr[i6 ^ 1];
                            } else {
                                iE2 = i5 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iE3 = a3a.e(obj.hashCode());
                    while (true) {
                        int i7 = iE3 & length3;
                        int i8 = iArr[i7];
                        if (i8 != -1) {
                            if (obj.equals(objArr[i8])) {
                                obj2 = objArr[i8 ^ 1];
                            } else {
                                iE3 = i7 + 1;
                            }
                        }
                    }
                    obj2 = null;
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            default:
                if (obj == null) {
                    obj3 = null;
                } else if (i2 == 1) {
                    Object obj6 = objArr[0];
                    Objects.requireNonNull(obj6);
                    if (obj6.equals(obj)) {
                        obj3 = objArr[1];
                        Objects.requireNonNull(obj3);
                    } else {
                        obj3 = null;
                    }
                } else if (obj4 == null) {
                    obj3 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj4;
                    int length4 = bArr2.length - 1;
                    int iH = l79.h(obj.hashCode());
                    while (true) {
                        int i9 = iH & length4;
                        int i10 = bArr2[i9] & 255;
                        if (i10 != 255) {
                            if (obj.equals(objArr[i10])) {
                                obj3 = objArr[i10 ^ 1];
                            } else {
                                iH = i9 + 1;
                            }
                        }
                    }
                    obj3 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr2 = (short[]) obj4;
                    int length5 = sArr2.length - 1;
                    int iH2 = l79.h(obj.hashCode());
                    while (true) {
                        int i11 = iH2 & length5;
                        char c = (char) sArr2[i11];
                        if (c != 65535) {
                            if (obj.equals(objArr[c])) {
                                obj3 = objArr[c ^ 1];
                            } else {
                                iH2 = i11 + 1;
                            }
                        }
                    }
                    obj3 = null;
                } else {
                    int[] iArr2 = (int[]) obj4;
                    int length6 = iArr2.length - 1;
                    int iH3 = l79.h(obj.hashCode());
                    while (true) {
                        int i12 = iH3 & length6;
                        int i13 = iArr2[i12];
                        if (i13 != -1) {
                            if (obj.equals(objArr[i13])) {
                                obj3 = objArr[i13 ^ 1];
                            } else {
                                iH3 = i12 + 1;
                            }
                        }
                    }
                    obj3 = null;
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.U) {
            case 0:
                t26 t26Var = (t26) this.Y;
                if (t26Var == null) {
                    t26Var = new t26(this, this.W, this.X);
                    this.Y = t26Var;
                }
                Iterator it = t26Var.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i = ~(~(i + (next != null ? next.hashCode() : 0)));
                }
                return i;
            default:
                yr8 yr8Var = (yr8) this.Y;
                if (yr8Var == null) {
                    yr8Var = new yr8(this, this.W, this.X);
                    this.Y = yr8Var;
                }
                Iterator it2 = yr8Var.iterator();
                int iHashCode = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.U) {
            case 0:
                return size() == 0;
            default:
                return size() == 0;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.U) {
            case 0:
                u26 u26Var = (u26) this.Z;
                if (u26Var != null) {
                    return u26Var;
                }
                u26 u26Var2 = new u26(this, new v26(this.W, 0, this.X));
                this.Z = u26Var2;
                return u26Var2;
            default:
                as8 as8Var = (as8) this.Z;
                if (as8Var != null) {
                    return as8Var;
                }
                as8 as8Var2 = new as8(this, new fs8(this.W, 0, this.X));
                this.Z = as8Var2;
                return as8Var2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.X;
    }

    public final String toString() {
        boolean z = true;
        switch (this.U) {
            case 0:
                int i = this.X;
                if (i < 0) {
                    ev2.o(kq5.n("size cannot be negative but was: ", i));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
                sb.append('{');
                for (Map.Entry entry : (t26) entrySet()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                int i2 = this.X;
                if (i2 < 0) {
                    ev2.o(kq5.n("size cannot be negative but was: ", i2));
                    return null;
                }
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i2) * 8, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry2 : (yr8) entrySet()) {
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.U) {
            case 0:
                v26 v26Var = (v26) this.a0;
                if (v26Var != null) {
                    return v26Var;
                }
                v26 v26Var2 = new v26(this.W, 1, this.X);
                this.a0 = v26Var2;
                return v26Var2;
            default:
                fs8 fs8Var = (fs8) this.a0;
                if (fs8Var != null) {
                    return fs8Var;
                }
                fs8 fs8Var2 = new fs8(this.W, 1, this.X);
                this.a0 = fs8Var2;
                return fs8Var2;
        }
    }
}
