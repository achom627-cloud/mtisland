package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ec8 implements Map, Serializable {
    public static final ec8 Y;
    public static final ec8 Z;
    public final /* synthetic */ int U;
    public final transient Object V;
    public final transient Object[] W;
    public final transient int X;

    static {
        int i = 0;
        Object obj = null;
        Y = new ec8(i, 0, obj, new Object[0]);
        Z = new ec8(i, 1, obj, new Object[0]);
    }

    public /* synthetic */ ec8(int i, int i2, Object obj, Object[] objArr) {
        this.U = i2;
        this.V = obj;
        this.W = objArr;
        this.X = i;
    }

    public static ec8 a(Set set) {
        int size;
        Object[] objArr;
        int length;
        int size2;
        boolean z = set instanceof Collection;
        int size3 = z ? set.size() : 4;
        cf cfVar = new cf(17, false);
        cfVar.W = new Object[size3 + size3];
        cfVar.V = 0;
        if (z && (size2 = (size = set.size()) + size) > (length = (objArr = (Object[]) cfVar.W).length)) {
            cfVar.W = Arrays.copyOf(objArr, js8.a(length, size2));
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i = cfVar.V + 1;
            Object[] objArr2 = (Object[]) cfVar.W;
            int length2 = objArr2.length;
            int i2 = i + i;
            if (i2 > length2) {
                cfVar.W = Arrays.copyOf(objArr2, js8.a(length2, i2));
            }
            if (key == null) {
                b66.d("null key in entry: null=".concat(String.valueOf(value)));
                return null;
            }
            if (value == null) {
                String string = key.toString();
                b66.d(kq5.r(new StringBuilder(string.length() + 26), "null value in entry: ", string, "=null"));
                return null;
            }
            Object[] objArr3 = (Object[]) cfVar.W;
            int i3 = cfVar.V;
            int i4 = i3 + i3;
            objArr3[i4] = key;
            objArr3[i4 + 1] = value;
            cfVar.V = i3 + 1;
        }
        pw8 pw8Var = (pw8) cfVar.X;
        if (pw8Var != null) {
            throw pw8Var.a();
        }
        ec8 ec8VarC = c(cfVar.V, (Object[]) cfVar.W, cfVar);
        pw8 pw8Var2 = (pw8) cfVar.X;
        if (pw8Var2 == null) {
            return ec8VarC;
        }
        throw pw8Var2.a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[PHI: r5 r16 r17
      0x00d6: PHI (r5v6 ??) = (r5v2 ??), (r5v4 short[]), (r5v8 ??) binds: [B:75:0x019a, B:57:0x0137, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r16v1 int) = (r16v0 int), (r16v0 int), (r16v2 int) binds: [B:75:0x019a, B:57:0x0137, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x00d6: PHI (r17v1 char) = (r17v0 char), (r17v0 char), (r17v2 char) binds: [B:75:0x019a, B:57:0x0137, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static ec8 b(int i, Object[] objArr, cf cfVar) {
        int iHighestOneBit;
        int i2;
        char c;
        short[] sArr;
        ?? r6;
        int i3;
        char c2;
        int i4 = i;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return Y;
        }
        h58 h58Var = null;
        ?? r3 = 0;
        h58 h58Var2 = null;
        h58 h58Var3 = null;
        int i5 = 0;
        int i6 = 1;
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new ec8(i6, i5, h58Var, objArrCopyOf);
        }
        p99.g(i4, objArrCopyOf.length >> 1);
        char c3 = 2;
        int iMax = Math.max(i4, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                ev2.o("collection too large");
                return null;
            }
        }
        if (i4 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            i4 = 1;
            i2 = 1;
            c = 2;
        } else {
            int i7 = iHighestOneBit - 1;
            byte b = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i8 = 0;
                int i9 = 0;
                while (i8 < i4) {
                    int i10 = i9 + i9;
                    int i11 = i8 + i8;
                    Object obj = objArrCopyOf[i11];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i11 ^ i6];
                    Objects.requireNonNull(obj2);
                    int iJ = x99.j(obj.hashCode());
                    while (true) {
                        int i12 = iJ & i7;
                        i3 = i6;
                        c2 = c3;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            bArr[i12] = (byte) i10;
                            if (i9 < i8) {
                                objArrCopyOf[i10] = obj;
                                objArrCopyOf[i10 ^ 1] = obj2;
                            }
                            i9++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i13 == true ? 1 : 0])) {
                            int i14 = ~i13;
                            Object obj3 = objArrCopyOf[i14 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            h58 h58Var4 = new h58(obj, obj2, obj3);
                            objArrCopyOf[i14 == true ? 1 : 0] = obj2;
                            h58Var2 = h58Var4;
                            break;
                        }
                        iJ = i12 + 1;
                        i6 = i3;
                        c3 = c2;
                    }
                    i8++;
                    i6 = i3;
                    c3 = c2;
                }
                i2 = i6;
                c = c3;
                if (i9 == i4) {
                    r3 = bArr;
                } else {
                    sArr = new Object[3];
                    sArr[0] = bArr;
                    sArr[i2] = Integer.valueOf(i9);
                    sArr[c] = h58Var2;
                    r3 = sArr;
                }
            } else {
                i2 = 1;
                c = 2;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i4; i16++) {
                        int i17 = i15 + i15;
                        int i18 = i16 + i16;
                        Object obj4 = objArrCopyOf[i18];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i18 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iJ2 = x99.j(obj4.hashCode());
                        while (true) {
                            int i19 = iJ2 & i7;
                            char c4 = (char) sArr[i19];
                            if (c4 == 65535) {
                                sArr[i19] = (short) i17;
                                if (i15 < i16) {
                                    objArrCopyOf[i17] = obj4;
                                    objArrCopyOf[i17 ^ 1] = obj5;
                                }
                                i15++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c4])) {
                                int i20 = c4 ^ 1;
                                Object obj6 = objArrCopyOf[i20 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                h58 h58Var5 = new h58(obj4, obj5, obj6);
                                objArrCopyOf[i20 == true ? 1 : 0] = obj5;
                                h58Var3 = h58Var5;
                                break;
                            }
                            iJ2 = i19 + 1;
                        }
                    }
                    if (i15 == i4) {
                        r3 = sArr;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i15), h58Var3};
                        r3 = r6;
                    }
                } else {
                    sArr = new int[iHighestOneBit];
                    Arrays.fill((int[]) sArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i4) {
                        int i23 = i22 + i22;
                        int i24 = i21 + i21;
                        Object obj7 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i24 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iJ3 = x99.j(obj7.hashCode());
                        while (true) {
                            int i25 = iJ3 & i7;
                            ?? r15 = sArr[i25];
                            if (r15 == b) {
                                sArr[i25] = i23;
                                if (i22 < i21) {
                                    objArrCopyOf[i23] = obj7;
                                    objArrCopyOf[i23 ^ 1] = obj8;
                                }
                                i22++;
                                break;
                            }
                            if (obj7.equals(objArrCopyOf[r15])) {
                                int i26 = r15 ^ 1;
                                Object obj9 = objArrCopyOf[i26 == true ? 1 : 0];
                                Objects.requireNonNull(obj9);
                                h58 h58Var6 = new h58(obj7, obj8, obj9);
                                objArrCopyOf[i26 == true ? 1 : 0] = obj8;
                                h58Var = h58Var6;
                                break;
                            }
                            iJ3 = i25 + 1;
                            b = -1;
                        }
                        i21++;
                        b = -1;
                    }
                    if (i22 == i4) {
                        r3 = sArr;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i22), h58Var};
                        r3 = r6;
                    }
                }
            }
        }
        boolean z = r3 instanceof Object[];
        ?? r4 = r3;
        if (z) {
            Object[] objArr2 = (Object[]) r3;
            h58 h58Var7 = (h58) objArr2[c];
            if (cfVar == null) {
                throw h58Var7.a();
            }
            cfVar.X = h58Var7;
            Object obj10 = objArr2[0];
            int iIntValue = ((Integer) objArr2[i2]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r4 = obj10;
            i4 = iIntValue;
        }
        return new ec8(i4, i5, r4, objArrCopyOf);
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
    public static ec8 c(int i, Object[] objArr, cf cfVar) {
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
            return Z;
        }
        pw8 pw8Var = null;
        ?? r3 = 0;
        pw8 pw8Var2 = null;
        pw8 pw8Var3 = null;
        boolean z4 = false;
        int i3 = 1;
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new ec8(i3, i3, pw8Var, objArrCopyOf);
        }
        c89.p(i2, objArrCopyOf.length >> 1);
        int iP = xw8.p(i2);
        if (i2 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            r16 = 0;
            i2 = 1;
            c = 2;
        } else {
            int i4 = iP - 1;
            byte b = -1;
            if (iP <= 128) {
                byte[] bArr = new byte[iP];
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
                    int iE = j89.e(obj.hashCode());
                    while (true) {
                        int i9 = iE & i4;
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
                            pw8 pw8Var4 = new pw8(obj, obj2, obj3);
                            objArrCopyOf[i11 == true ? 1 : 0] = obj2;
                            pw8Var2 = pw8Var4;
                            break;
                        }
                        iE = i9 + 1;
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
                    sArr[2] = pw8Var2;
                    r3 = sArr;
                    r16 = z;
                }
            } else {
                z = false;
                c = 2;
                if (iP <= 32768) {
                    sArr = new short[iP];
                    Arrays.fill(sArr, (short) -1);
                    int i12 = 0;
                    for (int i13 = 0; i13 < i2; i13++) {
                        int i14 = i12 + i12;
                        int i15 = i13 + i13;
                        Object obj4 = objArrCopyOf[i15];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i15 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iE2 = j89.e(obj4.hashCode());
                        while (true) {
                            int i16 = iE2 & i4;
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
                                pw8 pw8Var5 = new pw8(obj4, obj5, obj6);
                                objArrCopyOf[i17 == true ? 1 : 0] = obj5;
                                pw8Var3 = pw8Var5;
                                break;
                            }
                            iE2 = i16 + 1;
                        }
                    }
                    if (i12 == i2) {
                        r3 = sArr;
                        r16 = z;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i12), pw8Var3};
                        z2 = z;
                        r3 = r6;
                        r16 = z2;
                    }
                } else {
                    sArr = new int[iP];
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
                        int iE3 = j89.e(obj7.hashCode());
                        while (true) {
                            int i22 = iE3 & i4;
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
                                pw8 pw8Var6 = new pw8(obj7, obj8, obj9);
                                objArrCopyOf[i23 == true ? 1 : 0] = obj8;
                                pw8Var = pw8Var6;
                                break;
                            }
                            iE3 = i22 + 1;
                            b = -1;
                        }
                        i18++;
                        b = -1;
                    }
                    if (i19 == i2) {
                        r3 = sArr;
                        r16 = z;
                    } else {
                        r6 = new Object[]{sArr, Integer.valueOf(i19), pw8Var};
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
            pw8 pw8Var7 = (pw8) objArr2[c];
            if (cfVar == null) {
                throw pw8Var7.a();
            }
            cfVar.X = pw8Var7;
            Object obj10 = objArr2[r16];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r4 = obj10;
            i2 = iIntValue;
        }
        return new ec8(i2, i3, r4, objArrCopyOf);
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
                return new hb8(this.W, 1, this.X).contains(obj);
            default:
                return new rx8(this.W, 1, this.X).contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        int i = this.U;
        Object[] objArr = this.W;
        int i2 = this.X;
        switch (i) {
            case 0:
                return new t98(this, objArr, i2);
            default:
                return new mx8(this, objArr, i2);
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.U) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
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
                    int iJ = x99.j(obj.hashCode());
                    while (true) {
                        int i3 = iJ & length;
                        int i4 = bArr[i3] & 255;
                        if (i4 != 255) {
                            if (obj.equals(objArr[i4])) {
                                obj2 = objArr[i4 ^ 1];
                            } else {
                                iJ = i3 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iJ2 = x99.j(obj.hashCode());
                    while (true) {
                        int i5 = iJ2 & length2;
                        char c = (char) sArr[i5];
                        if (c != 65535) {
                            if (obj.equals(objArr[c])) {
                                obj2 = objArr[c ^ 1];
                            } else {
                                iJ2 = i5 + 1;
                            }
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iJ3 = x99.j(obj.hashCode());
                    while (true) {
                        int i6 = iJ3 & length3;
                        int i7 = iArr[i6];
                        if (i7 != -1) {
                            if (obj.equals(objArr[i7])) {
                                obj2 = objArr[i7 ^ 1];
                            } else {
                                iJ3 = i6 + 1;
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
                    int iE = j89.e(obj.hashCode());
                    while (true) {
                        int i8 = iE & length4;
                        int i9 = bArr2[i8] & 255;
                        if (i9 != 255) {
                            if (obj.equals(objArr[i9])) {
                                obj3 = objArr[i9 ^ 1];
                            } else {
                                iE = i8 + 1;
                            }
                        }
                    }
                    obj3 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr2 = (short[]) obj4;
                    int length5 = sArr2.length - 1;
                    int iE2 = j89.e(obj.hashCode());
                    while (true) {
                        int i10 = iE2 & length5;
                        char c2 = (char) sArr2[i10];
                        if (c2 != 65535) {
                            if (obj.equals(objArr[c2])) {
                                obj3 = objArr[c2 ^ 1];
                            } else {
                                iE2 = i10 + 1;
                            }
                        }
                    }
                    obj3 = null;
                } else {
                    int[] iArr2 = (int[]) obj4;
                    int length6 = iArr2.length - 1;
                    int iE3 = j89.e(obj.hashCode());
                    while (true) {
                        int i11 = iE3 & length6;
                        int i12 = iArr2[i11];
                        if (i12 != -1) {
                            if (obj.equals(objArr[i12])) {
                                obj3 = objArr[i12 ^ 1];
                            } else {
                                iE3 = i11 + 1;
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
                Iterator it = new t98(this, this.W, this.X).iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
            default:
                Iterator it2 = new mx8(this, this.W, this.X).iterator();
                int iHashCode2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode2 += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode2;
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
        int i = this.U;
        Object[] objArr = this.W;
        int i2 = this.X;
        switch (i) {
            case 0:
                return new ka8(this, new hb8(objArr, 0, i2));
            default:
                return new qx8(this, new rx8(objArr, 0, i2));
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
                int size = size();
                if (size < 0) {
                    ev2.o(kq5.l(size, "size cannot be negative but was: ", new StringBuilder(String.valueOf(size).length() + 33)));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
                sb.append('{');
                for (Map.Entry entry : entrySet()) {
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
                int size2 = size();
                if (size2 < 0) {
                    ev2.o(kq5.l(size2, "size cannot be negative but was: ", new StringBuilder(String.valueOf(size2).length() + 33)));
                    return null;
                }
                StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size2) * 8, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry2 : entrySet()) {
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
        int i = this.U;
        Object[] objArr = this.W;
        int i2 = this.X;
        switch (i) {
            case 0:
                return new hb8(objArr, 1, i2);
            default:
                return new rx8(objArr, 1, i2);
        }
    }
}
