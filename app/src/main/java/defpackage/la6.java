package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class la6 implements ka6 {
    public final z83 U;
    public final hy4 V;
    public hy4 W;

    public la6(Map map, z83 z83Var) {
        hy4 hy4Var;
        this.U = z83Var;
        if (map == null || map.isEmpty()) {
            hy4Var = null;
        } else {
            hy4Var = new hy4(map.size());
            for (Map.Entry entry : map.entrySet()) {
                hy4Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.V = hy4Var;
    }

    @Override // defpackage.ka6
    public final ja6 a(String str, x83 x83Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!n58.d(str.charAt(i))) {
                hy4 hy4Var = this.W;
                if (hy4Var == null) {
                    long[] jArr = rb6.a;
                    hy4Var = new hy4();
                    this.W = hy4Var;
                }
                Object objG = hy4Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    hy4Var.m(str, objG);
                }
                ((List) objG).add(x83Var);
                return new uu4(8, hy4Var, str, x83Var);
            }
        }
        ev2.o("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.ka6
    public final boolean d(Object obj) {
        return ((Boolean) this.U.n(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // defpackage.ka6
    public final Map e() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        hy4 hy4Var = this.V;
        if (hy4Var == null && this.W == null) {
            return lr2.U;
        }
        int i3 = 0;
        int i4 = hy4Var != null ? hy4Var.e : 0;
        hy4 hy4Var2 = this.W;
        HashMap map = new HashMap(i4 + (hy4Var2 != null ? hy4Var2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (hy4Var != null) {
            Object[] objArr = hy4Var.b;
            Object[] objArr2 = hy4Var.c;
            long[] jArr3 = hy4Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        hy4 hy4Var3 = this.W;
        if (hy4Var3 != null) {
            Object[] objArr3 = hy4Var3.b;
            Object[] objArr4 = hy4Var3.c;
            long[] jArr4 = hy4Var3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objC = ((x83) list.get(i3)).c();
                                    if (objC != null) {
                                        if (!d(objC)) {
                                            e83.f(iw9.b(objC));
                                            return null;
                                        }
                                        map.put(str, qz8.d(objC));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objC2 = ((x83) list.get(i3)).c();
                                        if (objC2 != null && !d(objC2)) {
                                            e83.f(iw9.b(objC2));
                                            return null;
                                        }
                                        arrayList.add(objC2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // defpackage.ka6
    public final Object f(String str) {
        hy4 hy4Var = this.V;
        List list = hy4Var != null ? (List) hy4Var.k(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && hy4Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = hy4Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = hy4Var.c;
            Object obj = objArr[iF];
            hy4Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
