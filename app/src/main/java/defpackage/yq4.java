package defpackage;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yq4 implements wb6 {
    public static final int[] n = new int[0];
    public static final Unsafe o = tn7.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final n0 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final l35 j;
    public final rd4 k;
    public final xm7 l;
    public final sl4 m;

    public yq4(int[] iArr, Object[] objArr, int i, int i2, n0 n0Var, int[] iArr2, int i3, int i4, l35 l35Var, rd4 rd4Var, xm7 xm7Var, qx2 qx2Var, sl4 sl4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = n0Var instanceof hb3;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = l35Var;
        this.k = rd4Var;
        this.l = xm7Var;
        this.e = n0Var;
        this.m = sl4Var;
    }

    public static long A(int i) {
        return i & 1048575;
    }

    public static int B(long j, Object obj) {
        return ((Integer) tn7.c.i(j, obj)).intValue();
    }

    public static long C(long j, Object obj) {
        return ((Long) tn7.c.i(j, obj)).longValue();
    }

    public static Field L(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbN = uq1.n("Field ", str, " for ");
            sbN.append(cls.getName());
            sbN.append(" not found. Known fields are ");
            sbN.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbN.toString(), e);
        }
    }

    public static int R(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (s(obj)) {
            return;
        }
        e83.y(obj, "Mutating immutable message: ");
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof hb3) {
            return ((hb3) obj).k();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0269  */
    /* JADX WARN: Code duplicated, block: B:124:0x026c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0329  */
    /* JADX WARN: Code duplicated, block: B:176:0x037c  */
    public static yq4 z(tz5 tz5Var, l35 l35Var, rd4 rd4Var, xm7 xm7Var, qx2 qx2Var, sl4 sl4Var) {
        int i;
        int iCharAt;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        int i10;
        char cCharAt2;
        int i11;
        char cCharAt3;
        int i12;
        char cCharAt4;
        int i13;
        char cCharAt5;
        int i14;
        char cCharAt6;
        int i15;
        char cCharAt7;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        Field fieldL;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldL2;
        int i28;
        Object obj2;
        Field fieldL3;
        int i29;
        char cCharAt9;
        int i30;
        char cCharAt10;
        int i31;
        char cCharAt11;
        int i32;
        char cCharAt12;
        String str = tz5Var.b;
        int length = str.length();
        int i33 = 55296;
        if (str.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (str.charAt(i34) < 55296) {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i36 = iCharAt2 & 8191;
            int i37 = 13;
            while (true) {
                i32 = i35 + 1;
                cCharAt12 = str.charAt(i35);
                if (cCharAt12 < 55296) {
                    break;
                }
                i36 |= (cCharAt12 & 8191) << i37;
                i37 += 13;
                i35 = i32;
            }
            iCharAt2 = i36 | (cCharAt12 << i37);
            i35 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i38 = i35 + 1;
            int iCharAt3 = str.charAt(i35);
            if (iCharAt3 >= 55296) {
                int i39 = iCharAt3 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                iCharAt3 = i39 | (cCharAt7 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int iCharAt4 = str.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt5 = str.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt6 = str.charAt(i44);
            if (iCharAt6 >= 55296) {
                int i48 = iCharAt6 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt6 = i48 | (cCharAt4 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            iCharAt = str.charAt(i47);
            if (iCharAt >= 55296) {
                int i51 = iCharAt & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt = i51 | (cCharAt3 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int iCharAt7 = str.charAt(i50);
            if (iCharAt7 >= 55296) {
                int i54 = iCharAt7 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt7 = i54 | (cCharAt2 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            if (str.charAt(i53) >= 55296) {
                while (true) {
                    i9 = i56 + 1;
                    if (str.charAt(i56) < 55296) {
                        break;
                    }
                    i56 = i9;
                }
                i56 = i9;
            }
            int i57 = i56 + 1;
            int iCharAt8 = str.charAt(i56);
            if (iCharAt8 >= 55296) {
                int i58 = iCharAt8 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt8 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i60 = (iCharAt3 * 2) + iCharAt4;
            int i61 = iCharAt7;
            i2 = iCharAt5;
            i3 = i61;
            i4 = iCharAt3;
            i35 = i57;
            i5 = iCharAt6;
            i6 = i60;
            i7 = iCharAt8;
        }
        Unsafe unsafe = o;
        Object[] objArr = tz5Var.c;
        Class<?> cls = tz5Var.a.getClass();
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i62 = i7 + i3;
        int i63 = i62;
        int i64 = i7;
        int i65 = 0;
        int i66 = 0;
        while (i35 < length) {
            int i67 = i35 + 1;
            int iCharAt9 = str.charAt(i35);
            if (iCharAt9 >= i33) {
                int i68 = iCharAt9 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i31 = i69 + 1;
                    cCharAt11 = str.charAt(i69);
                    i16 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i31;
                    length = i16;
                }
                iCharAt9 = i68 | (cCharAt11 << i70);
                i17 = i31;
            } else {
                i16 = length;
                i17 = i67;
            }
            int i71 = i17 + 1;
            int iCharAt10 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt10 >= 55296) {
                int i72 = iCharAt10 & 8191;
                int i73 = 13;
                while (true) {
                    i30 = i71 + 1;
                    cCharAt10 = str.charAt(i71);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i72 |= (cCharAt10 & 8191) << i73;
                    i73 += 13;
                    i71 = i30;
                    c = 55296;
                }
                iCharAt10 = i72 | (cCharAt10 << i73);
                i71 = i30;
            }
            int i74 = iCharAt10 & 255;
            int i75 = iCharAt9;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int[] iArr3 = iArr2;
            if (i74 >= 51) {
                int i76 = i71 + 1;
                int iCharAt11 = str.charAt(i71);
                char c2 = 55296;
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = 13;
                    while (true) {
                        i29 = i76 + 1;
                        cCharAt9 = str.charAt(i76);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i77 |= (cCharAt9 & 8191) << i78;
                        i78 += 13;
                        i76 = i29;
                        c2 = 55296;
                    }
                    iCharAt11 = i77 | (cCharAt9 << i78);
                    i76 = i29;
                }
                int i79 = i74 - 51;
                i22 = i76;
                if (i79 == 9 || i79 == 17) {
                    i26 = i6 + 1;
                    objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i79 == 12 && (uq1.a(tz5Var.a(), 1) || (iCharAt10 & 2048) != 0)) {
                        i26 = i6 + 1;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i27 = iCharAt11 * 2;
                    obj = objArr3[i27];
                    if (obj instanceof Field) {
                        fieldL2 = (Field) obj;
                    } else {
                        fieldL2 = L(cls, (String) obj);
                        objArr3[i27] = fieldL2;
                        iArr[i63] = i66;
                        i63++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldL2);
                    i28 = i27 + 1;
                    obj2 = objArr3[i28];
                    if (obj2 instanceof Field) {
                        fieldL3 = (Field) obj2;
                    } else {
                        fieldL3 = L(cls, (String) obj2);
                        objArr3[i28] = fieldL3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL3);
                    i20 = i6;
                    i21 = iObjectFieldOffset3;
                    i23 = 0;
                    i18 = i4;
                    cls = cls;
                }
                i6 = i26;
                i27 = iCharAt11 * 2;
                obj = objArr3[i27];
                if (obj instanceof Field) {
                    fieldL2 = (Field) obj;
                } else {
                    fieldL2 = L(cls, (String) obj);
                    objArr3[i27] = fieldL2;
                    iArr[i63] = i66;
                    i63++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldL2);
                i28 = i27 + 1;
                obj2 = objArr3[i28];
                if (obj2 instanceof Field) {
                    fieldL3 = (Field) obj2;
                } else {
                    fieldL3 = L(cls, (String) obj2);
                    objArr3[i28] = fieldL3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL3);
                i20 = i6;
                i21 = iObjectFieldOffset4;
                i23 = 0;
                i18 = i4;
                cls = cls;
            } else {
                int i80 = i6 + 1;
                Field fieldL4 = L(cls, (String) objArr3[i6]);
                if (i74 == 9 || i74 == 17) {
                    i18 = i4;
                    objArr2[((i66 / 3) * 2) + 1] = fieldL4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i18 = i4;
                        i25 = i6 + 2;
                        objArr2[((i66 / 3) * 2) + 1] = objArr3[i80];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        i18 = i4;
                        if (tz5Var.a() == 1 || (iCharAt10 & 2048) != 0) {
                            i25 = i6 + 2;
                            objArr2[((i66 / 3) * 2) + 1] = objArr3[i80];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                        if ((iCharAt10 & 4096) != 0 || i74 > 17) {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        } else {
                            int i81 = i71 + 1;
                            int iCharAt12 = str.charAt(i71);
                            if (iCharAt12 >= 55296) {
                                int i82 = iCharAt12 & 8191;
                                int i83 = 13;
                                while (true) {
                                    i24 = i81 + 1;
                                    cCharAt8 = str.charAt(i81);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i82 |= (cCharAt8 & 8191) << i83;
                                    i83 += 13;
                                    i81 = i24;
                                }
                                iCharAt12 = i82 | (cCharAt8 << i83);
                                i81 = i24;
                            }
                            int i84 = (iCharAt12 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i84];
                            if (obj3 instanceof Field) {
                                fieldL = (Field) obj3;
                            } else {
                                fieldL = L(cls, (String) obj3);
                                objArr3[i84] = fieldL;
                            }
                            i20 = i19;
                            i23 = iCharAt12 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldL);
                            i21 = iObjectFieldOffset;
                            i22 = i81;
                        }
                    } else {
                        if (i74 == 50) {
                            int i85 = i64 + 1;
                            iArr[i64] = i66;
                            int i86 = (i66 / 3) * 2;
                            int i87 = i6 + 2;
                            objArr2[i86] = objArr3[i80];
                            if ((iCharAt10 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i86 + 1] = objArr3[i87];
                                i18 = i4;
                                i64 = i85;
                            } else {
                                i19 = i87;
                                i64 = i85;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                        if ((iCharAt10 & 4096) != 0) {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        } else {
                            i20 = i19;
                            iObjectFieldOffset2 = 1048575;
                            i21 = iObjectFieldOffset;
                            i22 = i71;
                            i23 = 0;
                        }
                    }
                    i19 = i25;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                    if ((iCharAt10 & 4096) != 0) {
                        i20 = i19;
                        iObjectFieldOffset2 = 1048575;
                        i21 = iObjectFieldOffset;
                        i22 = i71;
                        i23 = 0;
                    } else {
                        i20 = i19;
                        iObjectFieldOffset2 = 1048575;
                        i21 = iObjectFieldOffset;
                        i22 = i71;
                        i23 = 0;
                    }
                }
                i19 = i80;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldL4);
                if ((iCharAt10 & 4096) != 0) {
                    i20 = i19;
                    iObjectFieldOffset2 = 1048575;
                    i21 = iObjectFieldOffset;
                    i22 = i71;
                    i23 = 0;
                } else {
                    i20 = i19;
                    iObjectFieldOffset2 = 1048575;
                    i21 = iObjectFieldOffset;
                    i22 = i71;
                    i23 = 0;
                }
            }
            int i88 = i66 + 1;
            iArr3[i66] = i75;
            int i89 = i66 + 2;
            iArr3[i88] = ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i21;
            i66 += 3;
            iArr3[i89] = (i23 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            length = i16;
            i4 = i18;
            i6 = i20;
            iArr2 = iArr3;
            str = str;
            i35 = i22;
            i33 = 55296;
        }
        return new yq4(iArr2, objArr2, i2, i5, tz5Var.a, iArr, i7, i62, l35Var, rd4Var, xm7Var, qx2Var, sl4Var);
    }

    public final void D(int i, long j, Object obj) {
        Unsafe unsafe = o;
        Object objO = o(i);
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((ql4) object).U) {
            ql4 ql4VarC = ql4.V.c();
            sl4.a(ql4VarC, object);
            unsafe.putObject(obj, j, ql4VarC);
        }
        kq5.z(objO);
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12821. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int E(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, defpackage.qs r35) {
        /*
            Method dump skipped, instruction units count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq4.E(java.lang.Object, byte[], int, int, int, qs):int");
    }

    public final int F(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, qs qsVar) throws yz3 {
        int i9;
        Unsafe unsafe = o;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(k3a.c(i, bArr))));
                int i10 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(k3a.b(i, bArr))));
                int i11 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iJ = k3a.j(bArr, i, qsVar);
                unsafe.putObject(obj, j, Long.valueOf(qsVar.b));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iH = k3a.h(bArr, i, qsVar);
                unsafe.putObject(obj, j, Integer.valueOf(qsVar.a));
                unsafe.putInt(obj, j2, i4);
                return iH;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(k3a.c(i, bArr)));
                int i12 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(k3a.b(i, bArr)));
                int i13 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iJ2 = k3a.j(bArr, i, qsVar);
                unsafe.putObject(obj, j, Boolean.valueOf(qsVar.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iH2 = k3a.h(bArr, i, qsVar);
                int i14 = qsVar.a;
                if (i14 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!nq7.a.e(bArr, iH2, iH2 + i14)) {
                            throw yz3.b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iH2, i14, StandardCharsets.UTF_8));
                    iH2 += i14;
                }
                unsafe.putInt(obj, j2, i4);
                return iH2;
            case 60:
                i9 = i;
                if (i5 == 2) {
                    Object objY = y(i4, obj, i8);
                    int iN = k3a.n(objY, p(i8), bArr, i9, i2, qsVar);
                    Q(i4, obj, objY, i8);
                    return iN;
                }
                return i9;
            case 61:
                i9 = i;
                if (i5 == 2) {
                    int iA = k3a.a(bArr, i9, qsVar);
                    unsafe.putObject(obj, j, qsVar.c);
                    unsafe.putInt(obj, j2, i4);
                    return iA;
                }
                return i9;
            case 63:
                i9 = i;
                if (i5 == 0) {
                    int iH3 = k3a.h(bArr, i9, qsVar);
                    int i15 = qsVar.a;
                    n(i8);
                    unsafe.putObject(obj, j, Integer.valueOf(i15));
                    unsafe.putInt(obj, j2, i4);
                    return iH3;
                }
                return i9;
            case 66:
                i9 = i;
                if (i5 == 0) {
                    int iH4 = k3a.h(bArr, i9, qsVar);
                    unsafe.putObject(obj, j, Integer.valueOf(oe1.b(qsVar.a)));
                    unsafe.putInt(obj, j2, i4);
                    return iH4;
                }
                return i9;
            case 67:
                i9 = i;
                if (i5 == 0) {
                    int iJ3 = k3a.j(bArr, i9, qsVar);
                    unsafe.putObject(obj, j, Long.valueOf(oe1.c(qsVar.b)));
                    unsafe.putInt(obj, j2, i4);
                    return iJ3;
                }
                return i9;
            case 68:
                if (i5 == 3) {
                    Object objY2 = y(i4, obj, i8);
                    int iM = k3a.m(objY2, p(i8), bArr, i, i2, (i3 & (-8)) | 4, qsVar);
                    Q(i4, obj, objY2, i8);
                    return iM;
                }
            default:
                return i;
        }
    }

    public final int G(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, long j, int i6, long j2, qs qsVar) throws yz3 {
        int i7;
        int i8;
        Unsafe unsafe = o;
        vy3 vy3VarD = (vy3) unsafe.getObject(obj, j2);
        if (!((u0) vy3VarD).U) {
            vy3VarD = vy3VarD.d(vy3VarD.size() * 2);
            unsafe.putObject(obj, j2, vy3VarD);
        }
        vy3 vy3Var = vy3VarD;
        switch (i6) {
            case 18:
            case 35:
                if (i4 != 2) {
                    if (i4 != 1) {
                        return i;
                    }
                    lg2 lg2Var = (lg2) vy3Var;
                    lg2Var.c(Double.longBitsToDouble(k3a.c(i, bArr)));
                    int i9 = i + 8;
                    while (i9 < i2) {
                        int iH = k3a.h(bArr, i9, qsVar);
                        if (i3 != qsVar.a) {
                            return i9;
                        }
                        lg2Var.c(Double.longBitsToDouble(k3a.c(iH, bArr)));
                        i9 = iH + 8;
                    }
                    return i9;
                }
                lg2 lg2Var2 = (lg2) vy3Var;
                int iH2 = k3a.h(bArr, i, qsVar);
                int i10 = qsVar.a;
                int i11 = iH2 + i10;
                if (i11 > bArr.length) {
                    throw yz3.g();
                }
                int i12 = (i10 / 8) + 0;
                double[] dArr = lg2Var2.V;
                if (i12 > dArr.length) {
                    if (dArr.length == 0) {
                        lg2Var2.V = new double[Math.max(i12, 10)];
                    } else {
                        int length = dArr.length;
                        while (length < i12) {
                            length = kq5.e(length, 3, 2, 1, 10);
                        }
                        lg2Var2.V = Arrays.copyOf(lg2Var2.V, length);
                    }
                }
                while (iH2 < i11) {
                    lg2Var2.c(Double.longBitsToDouble(k3a.c(iH2, bArr)));
                    iH2 += 8;
                }
                if (iH2 == i11) {
                    return iH2;
                }
                throw yz3.g();
            case 19:
            case 36:
                if (i4 != 2) {
                    if (i4 != 5) {
                        return i;
                    }
                    c13 c13Var = (c13) vy3Var;
                    c13Var.c(Float.intBitsToFloat(k3a.b(i, bArr)));
                    int i13 = i + 4;
                    while (i13 < i2) {
                        int iH3 = k3a.h(bArr, i13, qsVar);
                        if (i3 != qsVar.a) {
                            return i13;
                        }
                        c13Var.c(Float.intBitsToFloat(k3a.b(iH3, bArr)));
                        i13 = iH3 + 4;
                    }
                    return i13;
                }
                c13 c13Var2 = (c13) vy3Var;
                int iH4 = k3a.h(bArr, i, qsVar);
                int i14 = qsVar.a;
                int i15 = iH4 + i14;
                if (i15 > bArr.length) {
                    throw yz3.g();
                }
                int i16 = (i14 / 4) + 0;
                float[] fArr = c13Var2.V;
                if (i16 > fArr.length) {
                    if (fArr.length == 0) {
                        c13Var2.V = new float[Math.max(i16, 10)];
                    } else {
                        int length2 = fArr.length;
                        while (length2 < i16) {
                            length2 = kq5.e(length2, 3, 2, 1, 10);
                        }
                        c13Var2.V = Arrays.copyOf(c13Var2.V, length2);
                    }
                }
                while (iH4 < i15) {
                    c13Var2.c(Float.intBitsToFloat(k3a.b(iH4, bArr)));
                    iH4 += 4;
                }
                if (iH4 == i15) {
                    return iH4;
                }
                throw yz3.g();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i4 == 2) {
                    ig4 ig4Var = (ig4) vy3Var;
                    int iH5 = k3a.h(bArr, i, qsVar);
                    int i17 = qsVar.a + iH5;
                    while (iH5 < i17) {
                        iH5 = k3a.j(bArr, iH5, qsVar);
                        ig4Var.c(qsVar.b);
                    }
                    if (iH5 == i17) {
                        return iH5;
                    }
                    throw yz3.g();
                }
                if (i4 != 0) {
                    return i;
                }
                ig4 ig4Var2 = (ig4) vy3Var;
                int iJ = k3a.j(bArr, i, qsVar);
                ig4Var2.c(qsVar.b);
                while (iJ < i2) {
                    int iH6 = k3a.h(bArr, iJ, qsVar);
                    if (i3 != qsVar.a) {
                        return iJ;
                    }
                    iJ = k3a.j(bArr, iH6, qsVar);
                    ig4Var2.c(qsVar.b);
                }
                return iJ;
            case 22:
            case 29:
            case 39:
            case 43:
                i7 = i;
                if (i4 == 2) {
                    ex3 ex3Var = (ex3) vy3Var;
                    int iH7 = k3a.h(bArr, i7, qsVar);
                    int i18 = qsVar.a + iH7;
                    while (iH7 < i18) {
                        iH7 = k3a.h(bArr, iH7, qsVar);
                        ex3Var.c(qsVar.a);
                    }
                    if (iH7 == i18) {
                        return iH7;
                    }
                    throw yz3.g();
                }
                if (i4 == 0) {
                    return k3a.i(i3, bArr, i7, i2, vy3Var, qsVar);
                }
                break;
            case 23:
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
            case 40:
            case 46:
                i7 = i;
                if (i4 == 2) {
                    ig4 ig4Var3 = (ig4) vy3Var;
                    int iH8 = k3a.h(bArr, i7, qsVar);
                    int i19 = qsVar.a;
                    int i20 = iH8 + i19;
                    if (i20 > bArr.length) {
                        throw yz3.g();
                    }
                    int i21 = (i19 / 8) + 0;
                    long[] jArr = ig4Var3.V;
                    if (i21 > jArr.length) {
                        if (jArr.length == 0) {
                            ig4Var3.V = new long[Math.max(i21, 10)];
                        } else {
                            int length3 = jArr.length;
                            while (length3 < i21) {
                                length3 = kq5.e(length3, 3, 2, 1, 10);
                            }
                            ig4Var3.V = Arrays.copyOf(ig4Var3.V, length3);
                        }
                    }
                    while (iH8 < i20) {
                        ig4Var3.c(k3a.c(iH8, bArr));
                        iH8 += 8;
                    }
                    if (iH8 == i20) {
                        return iH8;
                    }
                    throw yz3.g();
                }
                if (i4 == 1) {
                    ig4 ig4Var4 = (ig4) vy3Var;
                    ig4Var4.c(k3a.c(i7, bArr));
                    int i22 = i7 + 8;
                    while (i22 < i2) {
                        int iH9 = k3a.h(bArr, i22, qsVar);
                        if (i3 != qsVar.a) {
                            return i22;
                        }
                        ig4Var4.c(k3a.c(iH9, bArr));
                        i22 = iH9 + 8;
                    }
                    return i22;
                }
                break;
            case 24:
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
            case 41:
            case 45:
                i7 = i;
                if (i4 == 2) {
                    ex3 ex3Var2 = (ex3) vy3Var;
                    int iH10 = k3a.h(bArr, i7, qsVar);
                    int i23 = qsVar.a;
                    int i24 = iH10 + i23;
                    if (i24 > bArr.length) {
                        throw yz3.g();
                    }
                    int i25 = (i23 / 4) + 0;
                    int[] iArr = ex3Var2.V;
                    if (i25 > iArr.length) {
                        if (iArr.length == 0) {
                            ex3Var2.V = new int[Math.max(i25, 10)];
                        } else {
                            int length4 = iArr.length;
                            while (length4 < i25) {
                                length4 = kq5.e(length4, 3, 2, 1, 10);
                            }
                            ex3Var2.V = Arrays.copyOf(ex3Var2.V, length4);
                        }
                    }
                    while (iH10 < i24) {
                        ex3Var2.c(k3a.b(iH10, bArr));
                        iH10 += 4;
                    }
                    if (iH10 == i24) {
                        return iH10;
                    }
                    throw yz3.g();
                }
                if (i4 == 5) {
                    ex3 ex3Var3 = (ex3) vy3Var;
                    ex3Var3.c(k3a.b(i7, bArr));
                    int i26 = i7 + 4;
                    while (i26 < i2) {
                        int iH11 = k3a.h(bArr, i26, qsVar);
                        if (i3 != qsVar.a) {
                            return i26;
                        }
                        ex3Var3.c(k3a.b(iH11, bArr));
                        i26 = iH11 + 4;
                    }
                    return i26;
                }
                break;
            case 25:
            case 42:
                i7 = i;
                if (i4 == 2) {
                    n50 n50Var = (n50) vy3Var;
                    int iH12 = k3a.h(bArr, i7, qsVar);
                    int i27 = qsVar.a + iH12;
                    while (iH12 < i27) {
                        iH12 = k3a.j(bArr, iH12, qsVar);
                        n50Var.c(qsVar.b != 0);
                    }
                    if (iH12 == i27) {
                        return iH12;
                    }
                    throw yz3.g();
                }
                if (i4 == 0) {
                    n50 n50Var2 = (n50) vy3Var;
                    int iJ2 = k3a.j(bArr, i7, qsVar);
                    n50Var2.c(qsVar.b != 0);
                    while (iJ2 < i2) {
                        int iH13 = k3a.h(bArr, iJ2, qsVar);
                        if (i3 != qsVar.a) {
                            return iJ2;
                        }
                        iJ2 = k3a.j(bArr, iH13, qsVar);
                        n50Var2.c(qsVar.b != 0);
                    }
                    return iJ2;
                }
                break;
            case 26:
                i7 = i;
                if (i4 == 2) {
                    if ((j & 536870912) == 0) {
                        int iH14 = k3a.h(bArr, i7, qsVar);
                        int i28 = qsVar.a;
                        if (i28 < 0) {
                            throw yz3.e();
                        }
                        if (i28 == 0) {
                            vy3Var.add("");
                        } else {
                            vy3Var.add(new String(bArr, iH14, i28, StandardCharsets.UTF_8));
                            iH14 += i28;
                        }
                        while (iH14 < i2) {
                            int iH15 = k3a.h(bArr, iH14, qsVar);
                            if (i3 != qsVar.a) {
                                return iH14;
                            }
                            iH14 = k3a.h(bArr, iH15, qsVar);
                            int i29 = qsVar.a;
                            if (i29 < 0) {
                                throw yz3.e();
                            }
                            if (i29 == 0) {
                                vy3Var.add("");
                            } else {
                                vy3Var.add(new String(bArr, iH14, i29, StandardCharsets.UTF_8));
                                iH14 += i29;
                            }
                        }
                        return iH14;
                    }
                    int iH16 = k3a.h(bArr, i7, qsVar);
                    int i30 = qsVar.a;
                    if (i30 < 0) {
                        throw yz3.e();
                    }
                    if (i30 == 0) {
                        vy3Var.add("");
                    } else {
                        int i31 = iH16 + i30;
                        if (!nq7.a.e(bArr, iH16, i31)) {
                            throw yz3.b();
                        }
                        vy3Var.add(new String(bArr, iH16, i30, StandardCharsets.UTF_8));
                        iH16 = i31;
                    }
                    while (iH16 < i2) {
                        int iH17 = k3a.h(bArr, iH16, qsVar);
                        if (i3 != qsVar.a) {
                            return iH16;
                        }
                        iH16 = k3a.h(bArr, iH17, qsVar);
                        int i32 = qsVar.a;
                        if (i32 < 0) {
                            throw yz3.e();
                        }
                        if (i32 == 0) {
                            vy3Var.add("");
                        } else {
                            int i33 = iH16 + i32;
                            if (!nq7.a.e(bArr, iH16, i33)) {
                                throw yz3.b();
                            }
                            vy3Var.add(new String(bArr, iH16, i32, StandardCharsets.UTF_8));
                            iH16 = i33;
                        }
                    }
                    return iH16;
                }
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return i4 == 2 ? k3a.e(p(i5), i3, bArr, i, i2, vy3Var, qsVar) : i;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                if (i4 != 2) {
                    return i;
                }
                int iH18 = k3a.h(bArr, i, qsVar);
                int i34 = qsVar.a;
                if (i34 < 0) {
                    throw yz3.e();
                }
                if (i34 > bArr.length - iH18) {
                    throw yz3.g();
                }
                if (i34 == 0) {
                    vy3Var.add(ec0.V);
                } else {
                    vy3Var.add(ec0.e(bArr, iH18, i34));
                    iH18 += i34;
                }
                while (iH18 < i2) {
                    int iH19 = k3a.h(bArr, iH18, qsVar);
                    if (i3 != qsVar.a) {
                        return iH18;
                    }
                    iH18 = k3a.h(bArr, iH19, qsVar);
                    int i35 = qsVar.a;
                    if (i35 < 0) {
                        throw yz3.e();
                    }
                    if (i35 > bArr.length - iH18) {
                        throw yz3.g();
                    }
                    if (i35 == 0) {
                        vy3Var.add(ec0.V);
                    } else {
                        vy3Var.add(ec0.e(bArr, iH18, i35));
                        iH18 += i35;
                    }
                }
                return iH18;
            case 30:
            case 44:
                if (i4 == 2) {
                    ex3 ex3Var4 = (ex3) vy3Var;
                    i8 = k3a.h(bArr, i, qsVar);
                    int i36 = qsVar.a + i8;
                    while (i8 < i36) {
                        i8 = k3a.h(bArr, i8, qsVar);
                        ex3Var4.c(qsVar.a);
                    }
                    if (i8 != i36) {
                        throw yz3.g();
                    }
                } else {
                    if (i4 != 0) {
                        return i;
                    }
                    i8 = k3a.i(i3, bArr, i, i2, vy3Var, qsVar);
                }
                n(i5);
                Class cls = ac6.a;
                return i8;
            case 33:
            case 47:
                if (i4 == 2) {
                    ex3 ex3Var5 = (ex3) vy3Var;
                    int iH20 = k3a.h(bArr, i, qsVar);
                    int i37 = qsVar.a + iH20;
                    while (iH20 < i37) {
                        iH20 = k3a.h(bArr, iH20, qsVar);
                        ex3Var5.c(oe1.b(qsVar.a));
                    }
                    if (iH20 == i37) {
                        return iH20;
                    }
                    throw yz3.g();
                }
                if (i4 != 0) {
                    return i;
                }
                ex3 ex3Var6 = (ex3) vy3Var;
                int iH21 = k3a.h(bArr, i, qsVar);
                ex3Var6.c(oe1.b(qsVar.a));
                while (iH21 < i2) {
                    int iH22 = k3a.h(bArr, iH21, qsVar);
                    if (i3 != qsVar.a) {
                        return iH21;
                    }
                    iH21 = k3a.h(bArr, iH22, qsVar);
                    ex3Var6.c(oe1.b(qsVar.a));
                }
                return iH21;
            case 34:
            case 48:
                if (i4 == 2) {
                    ig4 ig4Var5 = (ig4) vy3Var;
                    int iH23 = k3a.h(bArr, i, qsVar);
                    int i38 = qsVar.a + iH23;
                    while (iH23 < i38) {
                        iH23 = k3a.j(bArr, iH23, qsVar);
                        ig4Var5.c(oe1.c(qsVar.b));
                    }
                    if (iH23 == i38) {
                        return iH23;
                    }
                    throw yz3.g();
                }
                if (i4 != 0) {
                    return i;
                }
                ig4 ig4Var6 = (ig4) vy3Var;
                int iJ3 = k3a.j(bArr, i, qsVar);
                ig4Var6.c(oe1.c(qsVar.b));
                while (iJ3 < i2) {
                    int iH24 = k3a.h(bArr, iJ3, qsVar);
                    if (i3 != qsVar.a) {
                        return iJ3;
                    }
                    iJ3 = k3a.j(bArr, iH24, qsVar);
                    ig4Var6.c(oe1.c(qsVar.b));
                }
                return iJ3;
            case 49:
                if (i4 == 3) {
                    wb6 wb6VarP = p(i5);
                    int i39 = (i3 & (-8)) | 4;
                    int iD = k3a.d(wb6VarP, bArr, i, i2, i39, qsVar);
                    vy3Var.add(qsVar.c);
                    while (iD < i2) {
                        int iH25 = k3a.h(bArr, iD, qsVar);
                        if (i3 != qsVar.a) {
                            return iD;
                        }
                        iD = k3a.d(wb6VarP, bArr, iH25, i2, i39, qsVar);
                        vy3Var.add(qsVar.c);
                    }
                    return iD;
                }
            default:
                return i;
        }
        return i7;
    }

    public final void H(Object obj, long j, vz vzVar, wb6 wb6Var, nx2 nx2Var) throws wz3 {
        int iY;
        this.k.getClass();
        vy3 vy3VarA = rd4.a(j, obj);
        oe1 oe1Var = (oe1) vzVar.e;
        int i = vzVar.b;
        if ((i & 7) != 3) {
            throw yz3.c();
        }
        do {
            hb3 hb3VarD = wb6Var.d();
            vzVar.h(hb3VarD, wb6Var, nx2Var);
            wb6Var.b(hb3VarD);
            vy3VarA.add(hb3VarD);
            if (oe1Var.e() || vzVar.d != 0) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == i);
        vzVar.d = iY;
    }

    public final void I(Object obj, int i, vz vzVar, wb6 wb6Var, nx2 nx2Var) throws yz3 {
        int iY;
        this.k.getClass();
        vy3 vy3VarA = rd4.a(i & 1048575, obj);
        oe1 oe1Var = (oe1) vzVar.e;
        int i2 = vzVar.b;
        if ((i2 & 7) != 2) {
            throw yz3.c();
        }
        do {
            hb3 hb3VarD = wb6Var.d();
            vzVar.j(hb3VarD, wb6Var, nx2Var);
            wb6Var.b(hb3VarD);
            vy3VarA.add(hb3VarD);
            if (oe1Var.e() || vzVar.d != 0) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == i2);
        vzVar.d = iY;
    }

    public final void J(int i, vz vzVar, Object obj) throws xz3, wz3 {
        oe1 oe1Var = (oe1) vzVar.e;
        if ((536870912 & i) != 0) {
            vzVar.V(2);
            tn7.p(i & 1048575, obj, oe1Var.x());
        } else if (!this.f) {
            tn7.p(i & 1048575, obj, vzVar.n());
        } else {
            vzVar.V(2);
            tn7.p(i & 1048575, obj, oe1Var.w());
        }
    }

    public final void K(int i, vz vzVar, Object obj) throws xz3, wz3 {
        boolean z = (536870912 & i) != 0;
        rd4 rd4Var = this.k;
        if (z) {
            rd4Var.getClass();
            vzVar.O(rd4.a(i & 1048575, obj), true);
        } else {
            rd4Var.getClass();
            vzVar.O(rd4.a(i & 1048575, obj), false);
        }
    }

    public final void M(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        tn7.n((1 << (i2 >>> 20)) | tn7.c.g(j, obj), j, obj);
    }

    public final void N(int i, Object obj, int i2) {
        tn7.n(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final int O(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void P(int i, Object obj, Object obj2) {
        o.putObject(obj, S(i) & 1048575, obj2);
        M(i, obj);
    }

    public final void Q(int i, Object obj, Object obj2, int i2) {
        o.putObject(obj, S(i2) & 1048575, obj2);
        N(i, obj, i2);
    }

    public final int S(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public final void T(Object obj, i86 i86Var) {
        char c;
        int i;
        boolean z;
        yq4 yq4Var = this;
        se1 se1Var = (se1) i86Var.V;
        int[] iArr = yq4Var.a;
        int length = iArr.length;
        Unsafe unsafe = o;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int iS = yq4Var.S(i4);
            int i6 = iArr[i4];
            int iR = R(iS);
            if (iR <= 17) {
                int i7 = iArr[i4 + 2];
                c = 1;
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = i8 == i2 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                c = 1;
                i = 0;
            }
            long j = iS & i2;
            switch (iR) {
                case 0:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        double dE = tn7.c.e(j, obj);
                        se1Var.getClass();
                        se1Var.l(i6, Double.doubleToRawLongBits(dE));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        float f = tn7.c.f(j, obj);
                        se1Var.getClass();
                        se1Var.j(i6, Float.floatToRawIntBits(f));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.u(i6, unsafe.getLong(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.u(i6, unsafe.getLong(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.n(i6, unsafe.getInt(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.l(i6, unsafe.getLong(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.j(i6, unsafe.getInt(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.h(i6, tn7.c.c(j, obj));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            se1Var.q((String) object, i6);
                        } else {
                            se1Var.i(i6, (ec0) object);
                        }
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        i86Var.v(i6, unsafe.getObject(obj, j), yq4Var.p(i4));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.i(i6, (ec0) unsafe.getObject(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.s(i6, unsafe.getInt(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.n(i6, unsafe.getInt(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.j(i6, unsafe.getInt(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        se1Var.l(i6, unsafe.getLong(obj, j));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        int i9 = unsafe.getInt(obj, j);
                        se1Var.s(i6, (i9 >> 31) ^ (i9 << 1));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        se1Var.u(i6, (j2 >> 63) ^ (j2 << 1));
                    }
                    yq4Var = this;
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if (yq4Var.r(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        se1Var.r(i6, 3);
                        yq4Var.p(i4).e((n0) object2, i86Var);
                        se1Var.r(i6, 4);
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    ac6.n(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    ac6.r(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    ac6.t(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    ac6.z(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    ac6.s(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    ac6.q(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    ac6.p(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    ac6.m(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    int i10 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = ac6.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            se1Var.q((String) list.get(i11), i10);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    int i12 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    wb6 wb6VarP = yq4Var.p(i4);
                    Class cls2 = ac6.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i13 = 0; i13 < list2.size(); i13++) {
                            i86Var.v(i12, list2.get(i13), wb6VarP);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    int i14 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = ac6.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i15 = 0; i15 < list3.size(); i15++) {
                            se1Var.i(i14, (ec0) list3.get(i15));
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 29:
                    z = false;
                    ac6.y(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 30:
                    z = false;
                    ac6.o(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    z = false;
                    ac6.u(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    z = false;
                    ac6.v(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 33:
                    z = false;
                    ac6.w(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 34:
                    z = false;
                    ac6.x(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, false);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 35:
                    ac6.n(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 36:
                    ac6.r(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 37:
                    ac6.t(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 38:
                    ac6.z(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 39:
                    ac6.s(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 40:
                    ac6.q(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 41:
                    ac6.p(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 42:
                    ac6.m(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 43:
                    ac6.y(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 44:
                    ac6.o(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 45:
                    ac6.u(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 46:
                    ac6.v(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 47:
                    ac6.w(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 48:
                    ac6.x(iArr[i4], (List) unsafe.getObject(obj, j), i86Var, c);
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 49:
                    int i16 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    wb6 wb6VarP2 = yq4Var.p(i4);
                    Class cls4 = ac6.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i17 = 0; i17 < list4.size(); i17++) {
                            n0 n0Var = (n0) list4.get(i17);
                            se1Var.r(i16, 3);
                            wb6VarP2.e(n0Var, i86Var);
                            se1Var.r(i16, 4);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object objO = yq4Var.o(i4);
                        yq4Var.m.getClass();
                        kq5.z(objO);
                        throw null;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 51:
                    if (yq4Var.t(i6, obj, i4)) {
                        double dDoubleValue = ((Double) tn7.c.i(j, obj)).doubleValue();
                        se1Var.getClass();
                        se1Var.l(i6, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 52:
                    if (yq4Var.t(i6, obj, i4)) {
                        float fFloatValue = ((Float) tn7.c.i(j, obj)).floatValue();
                        se1Var.getClass();
                        se1Var.j(i6, Float.floatToRawIntBits(fFloatValue));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 53:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.u(i6, C(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 54:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.u(i6, C(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 55:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.n(i6, B(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 56:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.l(i6, C(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 57:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.j(i6, B(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 58:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.h(i6, ((Boolean) tn7.c.i(j, obj)).booleanValue());
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 59:
                    if (yq4Var.t(i6, obj, i4)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            se1Var.q((String) object3, i6);
                        } else {
                            se1Var.i(i6, (ec0) object3);
                        }
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 60:
                    if (yq4Var.t(i6, obj, i4)) {
                        i86Var.v(i6, unsafe.getObject(obj, j), yq4Var.p(i4));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 61:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.i(i6, (ec0) unsafe.getObject(obj, j));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 62:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.s(i6, B(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 63:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.n(i6, B(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 64:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.j(i6, B(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 65:
                    if (yq4Var.t(i6, obj, i4)) {
                        se1Var.l(i6, C(j, obj));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 66:
                    if (yq4Var.t(i6, obj, i4)) {
                        int iB = B(j, obj);
                        se1Var.s(i6, (iB >> 31) ^ (iB << 1));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 67:
                    if (yq4Var.t(i6, obj, i4)) {
                        long jC = C(j, obj);
                        se1Var.u(i6, (jC >> 63) ^ (jC << c));
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                case 68:
                    if (yq4Var.t(i6, obj, i4)) {
                        Object object4 = unsafe.getObject(obj, j);
                        se1Var.r(i6, 3);
                        yq4Var.p(i4).e((n0) object4, i86Var);
                        se1Var.r(i6, 4);
                    }
                    i4 += 3;
                    i2 = 1048575;
                    break;
                default:
                    i4 += 3;
                    i2 = 1048575;
                    break;
            }
        }
        yq4Var.l.getClass();
        ((hb3) obj).unknownFields.e(i86Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.wb6
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        byte[] bArr = xy3.a;
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                ac6.k(this.l, obj, obj2);
                return;
            }
            int iS = S(i);
            long j = 1048575 & iS;
            int i2 = iArr[i];
            switch (R(iS)) {
                case 0:
                    if (!q(i, obj2)) {
                        obj3 = obj;
                    } else {
                        rn7 rn7Var = tn7.c;
                        obj3 = obj;
                        rn7Var.m(obj3, j, rn7Var.e(j, obj2));
                        M(i, obj3);
                    }
                    break;
                case 1:
                    if (q(i, obj2)) {
                        rn7 rn7Var2 = tn7.c;
                        rn7Var2.n(obj, j, rn7Var2.f(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (q(i, obj2)) {
                        tn7.o(obj, j, tn7.c.h(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (q(i, obj2)) {
                        tn7.o(obj, j, tn7.c.h(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (q(i, obj2)) {
                        tn7.o(obj, j, tn7.c.h(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (q(i, obj2)) {
                        rn7 rn7Var3 = tn7.c;
                        rn7Var3.k(obj, j, rn7Var3.c(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (q(i, obj2)) {
                        tn7.p(j, obj, tn7.c.i(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (q(i, obj2)) {
                        tn7.p(j, obj, tn7.c.i(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (q(i, obj2)) {
                        tn7.o(obj, j, tn7.c.h(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (q(i, obj2)) {
                        tn7.n(tn7.c.g(j, obj2), j, obj);
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (q(i, obj2)) {
                        tn7.o(obj, j, tn7.c.h(j, obj2));
                        M(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                case 29:
                case 30:
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.getClass();
                    rn7 rn7Var4 = tn7.c;
                    vy3 vy3VarD = (vy3) rn7Var4.i(j, obj);
                    vy3 vy3Var = (vy3) rn7Var4.i(j, obj2);
                    int size = vy3VarD.size();
                    int size2 = vy3Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((u0) vy3VarD).U) {
                            vy3VarD = vy3VarD.d(size2 + size);
                        }
                        vy3VarD.addAll(vy3Var);
                    }
                    if (size > 0) {
                        vy3Var = vy3VarD;
                    }
                    tn7.p(j, obj, vy3Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = ac6.a;
                    rn7 rn7Var5 = tn7.c;
                    Object objI = rn7Var5.i(j, obj);
                    Object objI2 = rn7Var5.i(j, obj2);
                    this.m.getClass();
                    tn7.p(j, obj, sl4.a(objI, objI2));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (t(i2, obj2, i)) {
                        tn7.p(j, obj, tn7.c.i(j, obj2));
                        N(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i2, obj2, i)) {
                        tn7.p(j, obj, tn7.c.i(j, obj2));
                        N(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    w(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // defpackage.wb6
    public final void b(Object obj) {
        if (s(obj)) {
            if (obj instanceof hb3) {
                hb3 hb3Var = (hb3) obj;
                hb3Var.q(Integer.MAX_VALUE);
                hb3Var.memoizedHashCode = 0;
                hb3Var.l();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iS = S(i);
                long j = 1048575 & iS;
                int iR = R(iS);
                if (iR != 9) {
                    if (iR != 60 && iR != 68) {
                        switch (iR) {
                            case 17:
                                if (q(i, obj)) {
                                    p(i).b(o.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                            case 29:
                            case 30:
                            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.k.getClass();
                                u0 u0Var = (u0) ((vy3) tn7.c.i(j, obj));
                                if (u0Var.U) {
                                    u0Var.U = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((ql4) object).U = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (t(iArr[i], obj, i)) {
                        p(i).b(o.getObject(obj, j));
                    }
                } else if (q(i, obj)) {
                    p(i).b(o.getObject(obj, j));
                }
            }
            this.l.getClass();
            vm7 vm7Var = ((hb3) obj).unknownFields;
            if (vm7Var.e) {
                vm7Var.e = false;
            }
        }
    }

    @Override // defpackage.wb6
    public final boolean c(Object obj) {
        int i;
        int i2;
        yq4 yq4Var;
        Object obj2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int iS = this.S(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i3) {
                if (i8 != 1048575) {
                    i5 = o.getInt(obj, i8);
                }
                i2 = i5;
                i = i8;
            } else {
                i = i3;
                i2 = i5;
            }
            if ((268435456 & iS) != 0) {
                yq4Var = this;
                obj2 = obj;
                if (!yq4Var.r(obj2, i6, i, i2, i9)) {
                }
                return false;
            }
            yq4Var = this;
            obj2 = obj;
            int iR = R(iS);
            if (iR == 9 || iR == 17) {
                if (yq4Var.r(obj2, i6, i, i2, i9)) {
                    if (!yq4Var.p(i6).c(tn7.c.i(iS & 1048575, obj2))) {
                        return false;
                    }
                } else {
                    continue;
                }
                i4++;
                this = yq4Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            } else {
                if (iR != 27) {
                    if (iR == 60 || iR == 68) {
                        if (yq4Var.t(iArr[i6], obj2, i6)) {
                            if (!yq4Var.p(i6).c(tn7.c.i(iS & 1048575, obj2))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (iR != 49) {
                        if (iR != 50) {
                            continue;
                        } else {
                            Object objI = tn7.c.i(iS & 1048575, obj2);
                            yq4Var.m.getClass();
                            if (!((ql4) objI).isEmpty()) {
                                kq5.z(yq4Var.o(i6));
                                throw null;
                            }
                        }
                    }
                    i4++;
                    this = yq4Var;
                    obj = obj2;
                    i3 = i;
                    i5 = i2;
                }
                List list = (List) tn7.c.i(iS & 1048575, obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    wb6 wb6VarP = yq4Var.p(i6);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!wb6VarP.c(list.get(i10))) {
                            return false;
                        }
                    }
                }
                i4++;
                this = yq4Var;
                obj = obj2;
                i3 = i;
                i5 = i2;
            }
        }
        return true;
    }

    @Override // defpackage.wb6
    public final hb3 d() {
        this.j.getClass();
        return ((hb3) this.e).m();
    }

    @Override // defpackage.wb6
    public final void e(Object obj, i86 i86Var) {
        T(obj, i86Var);
    }

    @Override // defpackage.wb6
    public final int f(hb3 hb3Var) {
        int i;
        int iA;
        int length = this.a.length;
        int iHashCode = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iS = S(i2);
            int iR = R(iS);
            if (iR <= 50 || iR >= 69) {
                long j = 1048575 & iS;
                int iHashCode2 = 37;
                switch (iR) {
                    case 0:
                        i = iHashCode * 53;
                        iA = xy3.a(Double.doubleToLongBits(tn7.c.e(j, hb3Var)));
                        iHashCode = i + iA;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iA = Float.floatToIntBits(tn7.c.f(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        iA = xy3.a(tn7.c.h(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        iA = xy3.a(tn7.c.h(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        iA = xy3.a(tn7.c.h(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zC = tn7.c.c(j, hb3Var);
                        byte[] bArr = xy3.a;
                        iA = zC ? 1231 : 1237;
                        iHashCode = i + iA;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iA = ((String) tn7.c.i(j, hb3Var)).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 9:
                        Object objI = tn7.c.i(j, hb3Var);
                        if (objI != null) {
                            iHashCode2 = objI.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iA = tn7.c.i(j, hb3Var).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        iA = xy3.a(tn7.c.h(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iA = tn7.c.g(j, hb3Var);
                        iHashCode = i + iA;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        iA = xy3.a(tn7.c.h(j, hb3Var));
                        iHashCode = i + iA;
                        break;
                    case 17:
                        Object objI2 = tn7.c.i(j, hb3Var);
                        if (objI2 != null) {
                            iHashCode2 = objI2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    case 29:
                    case 30:
                    case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iA = tn7.c.i(j, hb3Var).hashCode();
                        iHashCode = i + iA;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iA = tn7.c.i(j, hb3Var).hashCode();
                        iHashCode = i + iA;
                        break;
                }
            }
        }
        int i3 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i3 >= iArr.length) {
                this.l.getClass();
                return hb3Var.unknownFields.hashCode() + (iHashCode * 53);
            }
            int i4 = iArr[i3];
            if (!t(0, hb3Var, i4)) {
                iHashCode = tn7.c.i(S(i4) & 1048575, hb3Var).hashCode() + (iHashCode * 53);
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0376  */
    @Override // defpackage.wb6
    public final int g(hb3 hb3Var) {
        int i;
        int iD;
        int iD2;
        int iD3;
        int iF;
        int iD4;
        int iF2;
        int iD5;
        int iD6;
        int iD7;
        int iB;
        int iE;
        int iA;
        int iD8;
        int iB2;
        int iC;
        int iD9;
        int size;
        int i2;
        int iD10;
        int iA2;
        int iE2;
        int iD11;
        int size2;
        int iD12;
        int iE3;
        int iB3;
        int iD13;
        int iD14;
        int iF3;
        int iD15;
        int iF4;
        int i3;
        yq4 yq4Var = this;
        hb3 hb3Var2 = hb3Var;
        Unsafe unsafe = o;
        int i4 = 0;
        int i5 = 0;
        int iE4 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = yq4Var.a;
            if (i4 >= iArr.length) {
                yq4Var.l.getClass();
                return hb3Var2.unknownFields.b() + iE4;
            }
            int iS = yq4Var.S(i4);
            int iR = R(iS);
            int i7 = iArr[i4];
            int i8 = iArr[i4 + 2];
            int i9 = i8 & 1048575;
            if (iR <= 17) {
                if (i9 != i6) {
                    i5 = i9 == 1048575 ? 0 : unsafe.getInt(hb3Var2, i9);
                    i6 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iS & 1048575;
            if (iR >= fz2.V.U) {
                int i10 = fz2.W.U;
            }
            switch (iR) {
                case 0:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD = se1.d(i7);
                        iC = iD + 8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 1:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD2 = se1.d(i7);
                        iD6 = iD2 + 4;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 2:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        long j2 = unsafe.getLong(hb3Var2, j);
                        iD3 = se1.d(i7);
                        iF = se1.f(j2);
                        iE4 += iF + iD3;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 3:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        long j3 = unsafe.getLong(hb3Var2, j);
                        iD3 = se1.d(i7);
                        iF = se1.f(j3);
                        iE4 += iF + iD3;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 4:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        int i11 = unsafe.getInt(hb3Var2, j);
                        iD4 = se1.d(i7);
                        iF2 = se1.f(i11);
                        iA = iF2 + iD4;
                        iE4 += iA;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 5:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD5 = se1.d(i7);
                        iD6 = iD5 + 8;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 6:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD2 = se1.d(i7);
                        iD6 = iD2 + 4;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 7:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD6 = se1.d(i7) + 1;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 8:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        Object object = unsafe.getObject(hb3Var2, j);
                        if (object instanceof ec0) {
                            iE4 = se1.a(i7, (ec0) object) + iE4;
                        } else {
                            int iD16 = se1.d(i7);
                            int iA3 = nq7.a((String) object);
                            iE4 = se1.e(iA3) + iA3 + iD16 + iE4;
                        }
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 9:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        Object object2 = unsafe.getObject(hb3Var2, j);
                        wb6 wb6VarP = yq4Var.p(i4);
                        Class cls = ac6.a;
                        iD7 = se1.d(i7);
                        iB = ((n0) object2).b(wb6VarP);
                        iE = se1.e(iB);
                        i3 = iE + iB + iD7;
                        iE4 += i3;
                    }
                    i4 += 3;
                    break;
                case 10:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iA = se1.a(i7, (ec0) unsafe.getObject(hb3Var2, j));
                        iE4 += iA;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 11:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        int i12 = unsafe.getInt(hb3Var2, j);
                        iD4 = se1.d(i7);
                        iF2 = se1.e(i12);
                        iA = iF2 + iD4;
                        iE4 += iA;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 12:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        int i13 = unsafe.getInt(hb3Var2, j);
                        iD4 = se1.d(i7);
                        iF2 = se1.f(i13);
                        iA = iF2 + iD4;
                        iE4 += iA;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 13:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD2 = se1.d(i7);
                        iD6 = iD2 + 4;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 14:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        iD5 = se1.d(i7);
                        iD6 = iD5 + 8;
                        iE4 += iD6;
                    }
                    yq4Var = this;
                    hb3Var2 = hb3Var;
                    i4 += 3;
                    break;
                case 15:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        int i14 = unsafe.getInt(hb3Var2, j);
                        iD4 = se1.d(i7);
                        iF2 = se1.b(i14);
                        iA = iF2 + iD4;
                        iE4 += iA;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 16:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        long j4 = unsafe.getLong(hb3Var2, j);
                        iD3 = se1.d(i7);
                        iF = se1.c(j4);
                        iE4 += iF + iD3;
                    }
                    yq4Var = this;
                    i4 += 3;
                    break;
                case 17:
                    if (yq4Var.r(hb3Var2, i4, i6, i5, i)) {
                        n0 n0Var = (n0) unsafe.getObject(hb3Var2, j);
                        wb6 wb6VarP2 = yq4Var.p(i4);
                        Class cls2 = ac6.a;
                        iD8 = se1.d(i7) * 2;
                        iB2 = n0Var.b(wb6VarP2);
                        iC = iB2 + iD8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 18:
                    iC = ac6.c(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case 19:
                    iC = ac6.b(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(hb3Var2, j);
                    Class cls3 = ac6.a;
                    if (list.size() == 0) {
                        iD9 = 0;
                    } else {
                        iD9 = (se1.d(i7) * list.size()) + ac6.e(list);
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls4 = ac6.a;
                    size = list2.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.i(list2);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls5 = ac6.a;
                    size = list3.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.d(list3);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 23:
                    iC = ac6.c(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case 24:
                    iC = ac6.b(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls6 = ac6.a;
                    int size3 = list4.size();
                    iE4 += size3 == 0 ? 0 : (se1.d(i7) + 1) * size3;
                    i4 += 3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls7 = ac6.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iD9 = 0;
                    } else {
                        iD9 = se1.d(i7) * size4;
                        for (int i15 = 0; i15 < size4; i15++) {
                            Object obj = list5.get(i15);
                            if (obj instanceof ec0) {
                                iA2 = ((ec0) obj).size();
                                iE2 = se1.e(iA2);
                            } else {
                                iA2 = nq7.a((String) obj);
                                iE2 = se1.e(iA2);
                            }
                            iD9 = iE2 + iA2 + iD9;
                        }
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(hb3Var2, j);
                    wb6 wb6VarP3 = yq4Var.p(i4);
                    Class cls8 = ac6.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iD11 = 0;
                    } else {
                        iD11 = se1.d(i7) * size5;
                        for (int i16 = 0; i16 < size5; i16++) {
                            int iB4 = ((n0) list6.get(i16)).b(wb6VarP3);
                            iD11 += se1.e(iB4) + iB4;
                        }
                    }
                    iE4 += iD11;
                    i4 += 3;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls9 = ac6.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iD9 = 0;
                    } else {
                        iD9 = se1.d(i7) * size6;
                        for (int i17 = 0; i17 < list7.size(); i17++) {
                            int size7 = ((ec0) list7.get(i17)).size();
                            iD9 += se1.e(size7) + size7;
                        }
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls10 = ac6.a;
                    size = list8.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.h(list8);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls11 = ac6.a;
                    size = list9.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.a(list9);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    iC = ac6.b(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    iC = ac6.c(i7, (List) unsafe.getObject(hb3Var2, j));
                    iE4 += iC;
                    i4 += 3;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls12 = ac6.a;
                    size = list10.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.f(list10);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls13 = ac6.a;
                    size = list11.size();
                    if (size == 0) {
                        iD9 = 0;
                    } else {
                        i2 = ac6.g(list11);
                        iD10 = se1.d(i7);
                        iD9 = (iD10 * size) + i2;
                    }
                    iE4 += iD9;
                    i4 += 3;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls14 = ac6.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls15 = ac6.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 37:
                    size2 = ac6.e((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 38:
                    size2 = ac6.i((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 39:
                    size2 = ac6.d((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls16 = ac6.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls17 = ac6.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls18 = ac6.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 43:
                    size2 = ac6.h((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 44:
                    size2 = ac6.a((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls19 = ac6.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(hb3Var2, j);
                    Class cls20 = ac6.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 47:
                    size2 = ac6.f((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 48:
                    size2 = ac6.g((List) unsafe.getObject(hb3Var2, j));
                    if (size2 > 0) {
                        iD12 = se1.d(i7);
                        iE3 = se1.e(size2);
                        iE4 += iE3 + iD12 + size2;
                    }
                    i4 += 3;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(hb3Var2, j);
                    wb6 wb6VarP4 = yq4Var.p(i4);
                    Class cls21 = ac6.a;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iB3 = 0;
                    } else {
                        iB3 = 0;
                        for (int i18 = 0; i18 < size8; i18++) {
                            iB3 += ((n0) list19.get(i18)).b(wb6VarP4) + (se1.d(i7) * 2);
                        }
                    }
                    iE4 += iB3;
                    i4 += 3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(hb3Var2, j);
                    Object objO = yq4Var.o(i4);
                    yq4Var.m.getClass();
                    ql4 ql4Var = (ql4) object3;
                    if (objO != null) {
                        e83.s();
                        return 0;
                    }
                    if (ql4Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = ql4Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i4 += 3;
                    break;
                case 51:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD = se1.d(i7);
                        iC = iD + 8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 52:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD13 = se1.d(i7);
                        iC = iD13 + 4;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 53:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        long jC = C(j, hb3Var2);
                        iD14 = se1.d(i7);
                        iF3 = se1.f(jC);
                        i3 = iF3 + iD14;
                        iE4 += i3;
                    }
                    i4 += 3;
                    break;
                case 54:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        long jC2 = C(j, hb3Var2);
                        iD14 = se1.d(i7);
                        iF3 = se1.f(jC2);
                        i3 = iF3 + iD14;
                        iE4 += i3;
                    }
                    i4 += 3;
                    break;
                case 55:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        int iB5 = B(j, hb3Var2);
                        iD15 = se1.d(i7);
                        iF4 = se1.f(iB5);
                        iC = iF4 + iD15;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 56:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD = se1.d(i7);
                        iC = iD + 8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 57:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD13 = se1.d(i7);
                        iC = iD13 + 4;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 58:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iC = se1.d(i7) + 1;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 59:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        Object object4 = unsafe.getObject(hb3Var2, j);
                        if (object4 instanceof ec0) {
                            iE4 = se1.a(i7, (ec0) object4) + iE4;
                        } else {
                            int iD17 = se1.d(i7);
                            int iA4 = nq7.a((String) object4);
                            iE4 = se1.e(iA4) + iA4 + iD17 + iE4;
                        }
                    }
                    i4 += 3;
                    break;
                case 60:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        Object object5 = unsafe.getObject(hb3Var2, j);
                        wb6 wb6VarP5 = yq4Var.p(i4);
                        Class cls22 = ac6.a;
                        iD7 = se1.d(i7);
                        iB = ((n0) object5).b(wb6VarP5);
                        iE = se1.e(iB);
                        i3 = iE + iB + iD7;
                        iE4 += i3;
                    }
                    i4 += 3;
                    break;
                case 61:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iC = se1.a(i7, (ec0) unsafe.getObject(hb3Var2, j));
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 62:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        int iB6 = B(j, hb3Var2);
                        iD15 = se1.d(i7);
                        iF4 = se1.e(iB6);
                        iC = iF4 + iD15;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 63:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        int iB7 = B(j, hb3Var2);
                        iD15 = se1.d(i7);
                        iF4 = se1.f(iB7);
                        iC = iF4 + iD15;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 64:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD13 = se1.d(i7);
                        iC = iD13 + 4;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 65:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        iD = se1.d(i7);
                        iC = iD + 8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 66:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        int iB8 = B(j, hb3Var2);
                        iD15 = se1.d(i7);
                        iF4 = se1.b(iB8);
                        iC = iF4 + iD15;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                case 67:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        long jC3 = C(j, hb3Var2);
                        iD14 = se1.d(i7);
                        iF3 = se1.c(jC3);
                        i3 = iF3 + iD14;
                        iE4 += i3;
                    }
                    i4 += 3;
                    break;
                case 68:
                    if (yq4Var.t(i7, hb3Var2, i4)) {
                        n0 n0Var2 = (n0) unsafe.getObject(hb3Var2, j);
                        wb6 wb6VarP6 = yq4Var.p(i4);
                        Class cls23 = ac6.a;
                        iD8 = se1.d(i7) * 2;
                        iB2 = n0Var2.b(wb6VarP6);
                        iC = iB2 + iD8;
                        iE4 += iC;
                    }
                    i4 += 3;
                    break;
                default:
                    i4 += 3;
                    break;
            }
        }
    }

    @Override // defpackage.wb6
    public final void h(Object obj, byte[] bArr, int i, int i2, qs qsVar) {
        E(obj, bArr, i, i2, 0, qsVar);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0717 A[Catch: all -> 0x0464, TryCatch #1 {all -> 0x0464, blocks: (B:148:0x0712, B:150:0x0717, B:151:0x071c, B:110:0x045f, B:113:0x0467, B:114:0x047c, B:115:0x0491, B:116:0x04a6, B:117:0x04bb, B:118:0x04d0, B:119:0x04e5, B:120:0x04fa, B:121:0x050f, B:122:0x0529, B:123:0x0545, B:124:0x0562, B:125:0x057f, B:126:0x059c, B:127:0x05bc, B:128:0x05d9, B:129:0x05ee, B:130:0x0609, B:131:0x0616, B:132:0x0635, B:133:0x0652, B:134:0x066f, B:135:0x068c, B:136:0x06a9, B:137:0x06c6, B:138:0x06e4, B:142:0x0702), top: B:170:0x0712 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0727 A[LOOP:2: B:154:0x0725->B:155:0x0727, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x0740 A[LOOP:3: B:161:0x073e->B:162:0x0740, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x074a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0723 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.wb6
    public final void i(Object obj, vz vzVar, nx2 nx2Var) throws Throwable {
        int i;
        int i2;
        vz vzVar2;
        int i3;
        yq4 yq4Var = this;
        Object obj2 = obj;
        vz vzVar3 = vzVar;
        nx2 nx2Var2 = nx2Var;
        byte[] bArr = xy3.a;
        nx2Var2.getClass();
        l(obj2);
        xm7 xm7Var = yq4Var.l;
        int[] iArr = yq4Var.g;
        int i4 = yq4Var.i;
        int i5 = yq4Var.h;
        vm7 vm7VarA = null;
        while (true) {
            try {
                int iD = vzVar3.d();
                int iO = (iD < yq4Var.c || iD > yq4Var.d) ? -1 : yq4Var.O(iD, 0);
                if (iO >= 0) {
                    int iS = yq4Var.S(iO);
                    try {
                        int iR = R(iS);
                        rd4 rd4Var = yq4Var.k;
                        switch (iR) {
                            case 0:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA = A(iS);
                                vzVar2.V(1);
                                Object obj3 = obj2;
                                try {
                                    tn7.c.m(obj3, jA, ((oe1) vzVar2.e).l());
                                    obj2 = obj3;
                                    yq4Var.M(iO, obj2);
                                } catch (wz3 unused) {
                                    obj2 = obj3;
                                    try {
                                        xm7Var.getClass();
                                        if (vm7VarA == null) {
                                            vm7VarA = xm7.a(obj2);
                                        }
                                        if (!xm7.b(0, vzVar2, vm7VarA)) {
                                            for (i3 = i; i3 < i4; i3++) {
                                                yq4Var.m(iArr[i3], obj2, vm7VarA);
                                            }
                                            if (vm7VarA == null) {
                                                return;
                                            }
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        for (i2 = i; i2 < i4; i2++) {
                                            yq4Var.m(iArr[i2], obj2, vm7VarA);
                                        }
                                        if (vm7VarA != null) {
                                            xm7Var.getClass();
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj2 = obj3;
                                    while (i2 < i4) {
                                        yq4Var.m(iArr[i2], obj2, vm7VarA);
                                    }
                                    if (vm7VarA != null) {
                                        xm7Var.getClass();
                                        ((hb3) obj2).unknownFields = vm7VarA;
                                    }
                                    throw th;
                                }
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 1:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA2 = A(iS);
                                vzVar2.V(5);
                                tn7.c.n(obj2, jA2, ((oe1) vzVar2.e).p());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 2:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA3 = A(iS);
                                vzVar2.V(0);
                                tn7.o(obj2, jA3, ((oe1) vzVar2.e).r());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 3:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA4 = A(iS);
                                vzVar2.V(0);
                                tn7.o(obj2, jA4, ((oe1) vzVar2.e).A());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 4:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA5 = A(iS);
                                vzVar2.V(0);
                                tn7.n(((oe1) vzVar2.e).q(), jA5, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 5:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA6 = A(iS);
                                vzVar2.V(1);
                                tn7.o(obj2, jA6, ((oe1) vzVar2.e).o());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 6:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA7 = A(iS);
                                vzVar2.V(5);
                                tn7.n(((oe1) vzVar2.e).n(), jA7, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 7:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA8 = A(iS);
                                vzVar2.V(0);
                                tn7.c.k(obj2, jA8, ((oe1) vzVar2.e).i());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 8:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                yq4Var.J(iS, vzVar2, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 9:
                                nx2 nx2Var3 = nx2Var2;
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                n0 n0Var = (n0) yq4Var.x(iO, obj2);
                                wb6 wb6VarP = yq4Var.p(iO);
                                vzVar2.V(2);
                                vzVar2.j(n0Var, wb6VarP, nx2Var3);
                                yq4Var.P(iO, obj2, n0Var);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 10:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                tn7.p(A(iS), obj2, vzVar2.n());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 11:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA9 = A(iS);
                                vzVar2.V(0);
                                tn7.n(((oe1) vzVar2.e).z(), jA9, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 12:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                vzVar2.V(0);
                                int iM = ((oe1) vzVar2.e).m();
                                yq4Var.n(iO);
                                tn7.n(iM, A(iS), obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 13:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA10 = A(iS);
                                vzVar2.V(5);
                                tn7.n(((oe1) vzVar2.e).s(), jA10, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 14:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA11 = A(iS);
                                vzVar2.V(1);
                                tn7.o(obj2, jA11, ((oe1) vzVar2.e).t());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 15:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA12 = A(iS);
                                vzVar2.V(0);
                                tn7.n(((oe1) vzVar2.e).u(), jA12, obj2);
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 16:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA13 = A(iS);
                                vzVar2.V(0);
                                tn7.o(obj2, jA13, ((oe1) vzVar2.e).v());
                                yq4Var.M(iO, obj2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 17:
                                nx2 nx2Var4 = nx2Var2;
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                n0 n0Var2 = (n0) yq4Var.x(iO, obj2);
                                wb6 wb6VarP2 = yq4Var.p(iO);
                                vzVar2.V(3);
                                vzVar2.h(n0Var2, wb6VarP2, nx2Var4);
                                yq4Var.P(iO, obj2, n0Var2);
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 18:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA14 = A(iS);
                                rd4Var.getClass();
                                vzVar2.r(rd4.a(jA14, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 19:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA15 = A(iS);
                                rd4Var.getClass();
                                vzVar2.A(rd4.a(jA15, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 20:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA16 = A(iS);
                                rd4Var.getClass();
                                vzVar2.E(rd4.a(jA16, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 21:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA17 = A(iS);
                                rd4Var.getClass();
                                vzVar2.S(rd4.a(jA17, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 22:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA18 = A(iS);
                                rd4Var.getClass();
                                vzVar2.C(rd4.a(jA18, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 23:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA19 = A(iS);
                                rd4Var.getClass();
                                vzVar2.y(rd4.a(jA19, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 24:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA20 = A(iS);
                                rd4Var.getClass();
                                vzVar2.w(rd4.a(jA20, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 25:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                long jA21 = A(iS);
                                rd4Var.getClass();
                                vzVar2.l(rd4.a(jA21, obj2));
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 26:
                                i = i5;
                                yq4Var = yq4Var;
                                vzVar2 = vzVar3;
                                try {
                                    yq4Var.K(iS, vzVar2, obj2);
                                } catch (wz3 unused2) {
                                    xm7Var.getClass();
                                    if (vm7VarA == null) {
                                        vm7VarA = xm7.a(obj2);
                                    }
                                    if (!xm7.b(0, vzVar2, vm7VarA)) {
                                        while (i3 < i4) {
                                            yq4Var.m(iArr[i3], obj2, vm7VarA);
                                        }
                                        if (vm7VarA == null) {
                                            return;
                                        }
                                        ((hb3) obj2).unknownFields = vm7VarA;
                                    }
                                }
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                                i = i5;
                                try {
                                    try {
                                        yq4Var.I(obj2, iS, vzVar3, yq4Var.p(iO), nx2Var);
                                        vzVar2 = vzVar3;
                                        yq4Var = yq4Var;
                                    } catch (wz3 unused3) {
                                        vzVar2 = vzVar3;
                                        yq4Var = yq4Var;
                                        xm7Var.getClass();
                                        if (vm7VarA == null) {
                                            vm7VarA = xm7.a(obj2);
                                        }
                                        if (!xm7.b(0, vzVar2, vm7VarA)) {
                                            while (i3 < i4) {
                                                yq4Var.m(iArr[i3], obj2, vm7VarA);
                                            }
                                            if (vm7VarA == null) {
                                                return;
                                            }
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                    }
                                } catch (wz3 unused4) {
                                    vzVar2 = vzVar3;
                                    xm7Var.getClass();
                                    if (vm7VarA == null) {
                                        vm7VarA = xm7.a(obj2);
                                    }
                                    if (!xm7.b(0, vzVar2, vm7VarA)) {
                                        while (i3 < i4) {
                                            yq4Var.m(iArr[i3], obj2, vm7VarA);
                                        }
                                        if (vm7VarA == null) {
                                            return;
                                        }
                                        ((hb3) obj2).unknownFields = vm7VarA;
                                    }
                                }
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                                i = i5;
                                long jA22 = A(iS);
                                rd4Var.getClass();
                                vzVar3.p(rd4.a(jA22, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 29:
                                i = i5;
                                long jA23 = A(iS);
                                rd4Var.getClass();
                                vzVar3.Q(rd4.a(jA23, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 30:
                                i = i5;
                                long jA24 = A(iS);
                                rd4Var.getClass();
                                vy3 vy3VarA = rd4.a(jA24, obj2);
                                vzVar3.t(vy3VarA);
                                yq4Var.n(iO);
                                ac6.j(obj2, iD, vy3VarA, vm7VarA, xm7Var);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                                i = i5;
                                long jA25 = A(iS);
                                rd4Var.getClass();
                                vzVar3.G(rd4.a(jA25, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                                i = i5;
                                long jA26 = A(iS);
                                rd4Var.getClass();
                                vzVar3.I(rd4.a(jA26, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 33:
                                i = i5;
                                long jA27 = A(iS);
                                rd4Var.getClass();
                                vzVar3.K(rd4.a(jA27, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 34:
                                i = i5;
                                long jA28 = A(iS);
                                rd4Var.getClass();
                                vzVar3.M(rd4.a(jA28, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 35:
                                i = i5;
                                long jA29 = A(iS);
                                rd4Var.getClass();
                                vzVar3.r(rd4.a(jA29, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 36:
                                i = i5;
                                long jA30 = A(iS);
                                rd4Var.getClass();
                                vzVar3.A(rd4.a(jA30, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 37:
                                i = i5;
                                long jA31 = A(iS);
                                rd4Var.getClass();
                                vzVar3.E(rd4.a(jA31, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 38:
                                i = i5;
                                long jA32 = A(iS);
                                rd4Var.getClass();
                                vzVar3.S(rd4.a(jA32, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 39:
                                i = i5;
                                long jA33 = A(iS);
                                rd4Var.getClass();
                                vzVar3.C(rd4.a(jA33, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 40:
                                i = i5;
                                long jA34 = A(iS);
                                rd4Var.getClass();
                                vzVar3.y(rd4.a(jA34, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 41:
                                i = i5;
                                long jA35 = A(iS);
                                rd4Var.getClass();
                                vzVar3.w(rd4.a(jA35, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 42:
                                i = i5;
                                long jA36 = A(iS);
                                rd4Var.getClass();
                                vzVar3.l(rd4.a(jA36, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 43:
                                i = i5;
                                long jA37 = A(iS);
                                rd4Var.getClass();
                                vzVar3.Q(rd4.a(jA37, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 44:
                                i = i5;
                                long jA38 = A(iS);
                                rd4Var.getClass();
                                vy3 vy3VarA2 = rd4.a(jA38, obj2);
                                vzVar3.t(vy3VarA2);
                                yq4Var.n(iO);
                                ac6.j(obj2, iD, vy3VarA2, vm7VarA, xm7Var);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 45:
                                i = i5;
                                long jA39 = A(iS);
                                rd4Var.getClass();
                                vzVar3.G(rd4.a(jA39, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 46:
                                i = i5;
                                long jA40 = A(iS);
                                rd4Var.getClass();
                                vzVar3.I(rd4.a(jA40, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 47:
                                i = i5;
                                long jA41 = A(iS);
                                rd4Var.getClass();
                                vzVar3.K(rd4.a(jA41, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 48:
                                i = i5;
                                long jA42 = A(iS);
                                rd4Var.getClass();
                                vzVar3.M(rd4.a(jA42, obj2));
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 49:
                                i = i5;
                                try {
                                    try {
                                        yq4Var.H(obj2, A(iS), vzVar, yq4Var.p(iO), nx2Var);
                                        vzVar3 = vzVar;
                                        vzVar2 = vzVar3;
                                    } catch (wz3 unused5) {
                                        yq4Var = yq4Var;
                                        vzVar2 = vzVar;
                                        xm7Var.getClass();
                                        if (vm7VarA == null) {
                                            vm7VarA = xm7.a(obj2);
                                        }
                                        if (!xm7.b(0, vzVar2, vm7VarA)) {
                                            while (i3 < i4) {
                                                yq4Var.m(iArr[i3], obj2, vm7VarA);
                                            }
                                            if (vm7VarA == null) {
                                                return;
                                            }
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                    }
                                } catch (wz3 unused6) {
                                    vzVar2 = vzVar;
                                    yq4Var = yq4Var;
                                    xm7Var.getClass();
                                    if (vm7VarA == null) {
                                        vm7VarA = xm7.a(obj2);
                                    }
                                    if (!xm7.b(0, vzVar2, vm7VarA)) {
                                        while (i3 < i4) {
                                            yq4Var.m(iArr[i3], obj2, vm7VarA);
                                        }
                                        if (vm7VarA == null) {
                                            return;
                                        }
                                        ((hb3) obj2).unknownFields = vm7VarA;
                                    }
                                    yq4Var = yq4Var;
                                    vzVar3 = vzVar2;
                                    i5 = i;
                                    nx2Var2 = nx2Var;
                                    break;
                                }
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 50:
                                i = i5;
                                yq4Var.u(iO, obj2, yq4Var.o(iO));
                                throw null;
                            case 51:
                                i = i5;
                                long jA43 = A(iS);
                                vzVar3.V(1);
                                tn7.p(jA43, obj2, Double.valueOf(((oe1) vzVar3.e).l()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 52:
                                i = i5;
                                long jA44 = A(iS);
                                vzVar3.V(5);
                                tn7.p(jA44, obj2, Float.valueOf(((oe1) vzVar3.e).p()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 53:
                                i = i5;
                                long jA45 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA45, obj2, Long.valueOf(((oe1) vzVar3.e).r()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 54:
                                i = i5;
                                long jA46 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA46, obj2, Long.valueOf(((oe1) vzVar3.e).A()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 55:
                                i = i5;
                                long jA47 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA47, obj2, Integer.valueOf(((oe1) vzVar3.e).q()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 56:
                                i = i5;
                                long jA48 = A(iS);
                                vzVar3.V(1);
                                tn7.p(jA48, obj2, Long.valueOf(((oe1) vzVar3.e).o()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 57:
                                i = i5;
                                long jA49 = A(iS);
                                vzVar3.V(5);
                                tn7.p(jA49, obj2, Integer.valueOf(((oe1) vzVar3.e).n()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 58:
                                i = i5;
                                long jA50 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA50, obj2, Boolean.valueOf(((oe1) vzVar3.e).i()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 59:
                                i = i5;
                                yq4Var.J(iS, vzVar3, obj2);
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 60:
                                i = i5;
                                n0 n0Var3 = (n0) yq4Var.y(iD, obj2, iO);
                                wb6 wb6VarP3 = yq4Var.p(iO);
                                vzVar3.V(2);
                                vzVar3.j(n0Var3, wb6VarP3, nx2Var2);
                                yq4Var.Q(iD, obj2, n0Var3, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 61:
                                i = i5;
                                tn7.p(A(iS), obj2, vzVar3.n());
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 62:
                                i = i5;
                                long jA51 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA51, obj2, Integer.valueOf(((oe1) vzVar3.e).z()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 63:
                                i = i5;
                                vzVar3.V(0);
                                int iM2 = ((oe1) vzVar3.e).m();
                                yq4Var.n(iO);
                                tn7.p(A(iS), obj2, Integer.valueOf(iM2));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 64:
                                i = i5;
                                long jA52 = A(iS);
                                vzVar3.V(5);
                                tn7.p(jA52, obj2, Integer.valueOf(((oe1) vzVar3.e).s()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 65:
                                i = i5;
                                long jA53 = A(iS);
                                vzVar3.V(1);
                                tn7.p(jA53, obj2, Long.valueOf(((oe1) vzVar3.e).t()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 66:
                                i = i5;
                                long jA54 = A(iS);
                                vzVar3.V(0);
                                tn7.p(jA54, obj2, Integer.valueOf(((oe1) vzVar3.e).u()));
                                yq4Var.N(iD, obj2, iO);
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            case 67:
                                i = i5;
                                try {
                                    try {
                                        long jA55 = A(iS);
                                        vzVar3.V(0);
                                        tn7.p(jA55, obj2, Long.valueOf(((oe1) vzVar3.e).v()));
                                        yq4Var.N(iD, obj2, iO);
                                        vzVar2 = vzVar3;
                                    } catch (wz3 unused7) {
                                        vzVar2 = vzVar3;
                                        xm7Var.getClass();
                                        if (vm7VarA == null) {
                                            vm7VarA = xm7.a(obj2);
                                        }
                                        if (!xm7.b(0, vzVar2, vm7VarA)) {
                                            while (i3 < i4) {
                                                yq4Var.m(iArr[i3], obj2, vm7VarA);
                                            }
                                            if (vm7VarA == null) {
                                                return;
                                            }
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                    }
                                    yq4Var = yq4Var;
                                    vzVar3 = vzVar2;
                                    i5 = i;
                                    nx2Var2 = nx2Var;
                                } catch (Throwable th3) {
                                    th = th3;
                                    yq4Var = yq4Var;
                                    while (i2 < i4) {
                                        yq4Var.m(iArr[i2], obj2, vm7VarA);
                                    }
                                    if (vm7VarA != null) {
                                        xm7Var.getClass();
                                        ((hb3) obj2).unknownFields = vm7VarA;
                                    }
                                    throw th;
                                }
                                break;
                            case 68:
                                n0 n0Var4 = (n0) yq4Var.y(iD, obj2, iO);
                                wb6 wb6VarP4 = yq4Var.p(iO);
                                vzVar3.V(3);
                                vzVar3.h(n0Var4, wb6VarP4, nx2Var2);
                                yq4Var.Q(iD, obj2, n0Var4, iO);
                                i = i5;
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                            default:
                                if (vm7VarA == null) {
                                    try {
                                        xm7Var.getClass();
                                        vm7VarA = xm7.a(obj2);
                                    } catch (wz3 unused8) {
                                        i = i5;
                                        vzVar2 = vzVar3;
                                        xm7Var.getClass();
                                        if (vm7VarA == null) {
                                            vm7VarA = xm7.a(obj2);
                                        }
                                        if (!xm7.b(0, vzVar2, vm7VarA)) {
                                            while (i3 < i4) {
                                                yq4Var.m(iArr[i3], obj2, vm7VarA);
                                            }
                                            if (vm7VarA == null) {
                                                return;
                                            }
                                            ((hb3) obj2).unknownFields = vm7VarA;
                                        }
                                    }
                                }
                                xm7Var.getClass();
                                if (!xm7.b(0, vzVar3, vm7VarA)) {
                                    while (i5 < i4) {
                                        yq4Var.m(iArr[i5], obj2, vm7VarA);
                                        i5++;
                                    }
                                    if (vm7VarA == null) {
                                        return;
                                    }
                                }
                                i = i5;
                                vzVar2 = vzVar3;
                                yq4Var = yq4Var;
                                vzVar3 = vzVar2;
                                i5 = i;
                                nx2Var2 = nx2Var;
                                break;
                        }
                    } catch (wz3 unused9) {
                        i = i5;
                    }
                } else if (iD == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        yq4Var.m(iArr[i5], obj2, vm7VarA);
                        i5++;
                    }
                    if (vm7VarA == null) {
                        return;
                    } else {
                        xm7Var.getClass();
                    }
                } else {
                    xm7Var.getClass();
                    if (vm7VarA == null) {
                        vm7VarA = xm7.a(obj2);
                    }
                    if (!xm7.b(0, vzVar3, vm7VarA)) {
                        while (i5 < i4) {
                            yq4Var.m(iArr[i5], obj2, vm7VarA);
                            i5++;
                        }
                        if (vm7VarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                yq4Var = yq4Var;
                i = i5;
            }
        }
        ((hb3) obj2).unknownFields = vm7VarA;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    @Override // defpackage.wb6
    public final boolean j(hb3 hb3Var, hb3 hb3Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iS = S(i);
                int iR = R(iS);
                if (iR <= 50 || iR >= 69) {
                    long j = iS & 1048575;
                    switch (iR) {
                        case 0:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var = tn7.c;
                                if (Double.doubleToLongBits(rn7Var.e(j, hb3Var)) != Double.doubleToLongBits(rn7Var.e(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 1:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var2 = tn7.c;
                                if (Float.floatToIntBits(rn7Var2.f(j, hb3Var)) != Float.floatToIntBits(rn7Var2.f(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 2:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var3 = tn7.c;
                                if (rn7Var3.h(j, hb3Var) != rn7Var3.h(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 3:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var4 = tn7.c;
                                if (rn7Var4.h(j, hb3Var) != rn7Var4.h(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 4:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var5 = tn7.c;
                                if (rn7Var5.g(j, hb3Var) != rn7Var5.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 5:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var6 = tn7.c;
                                if (rn7Var6.h(j, hb3Var) != rn7Var6.h(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 6:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var7 = tn7.c;
                                if (rn7Var7.g(j, hb3Var) != rn7Var7.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 7:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var8 = tn7.c;
                                if (rn7Var8.c(j, hb3Var) != rn7Var8.c(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 8:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var9 = tn7.c;
                                if (!ac6.l(rn7Var9.i(j, hb3Var), rn7Var9.i(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 9:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var10 = tn7.c;
                                if (!ac6.l(rn7Var10.i(j, hb3Var), rn7Var10.i(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 10:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var11 = tn7.c;
                                if (!ac6.l(rn7Var11.i(j, hb3Var), rn7Var11.i(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 11:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var12 = tn7.c;
                                if (rn7Var12.g(j, hb3Var) != rn7Var12.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 12:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var13 = tn7.c;
                                if (rn7Var13.g(j, hb3Var) != rn7Var13.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 13:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var14 = tn7.c;
                                if (rn7Var14.g(j, hb3Var) != rn7Var14.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 14:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var15 = tn7.c;
                                if (rn7Var15.h(j, hb3Var) != rn7Var15.h(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 15:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var16 = tn7.c;
                                if (rn7Var16.g(j, hb3Var) != rn7Var16.g(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 16:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var17 = tn7.c;
                                if (rn7Var17.h(j, hb3Var) != rn7Var17.h(j, hb3Var2)) {
                                    zL = false;
                                }
                            }
                            break;
                        case 17:
                            if (!k(hb3Var, hb3Var2, i)) {
                                zL = false;
                            } else {
                                rn7 rn7Var18 = tn7.c;
                                if (!ac6.l(rn7Var18.i(j, hb3Var), rn7Var18.i(j, hb3Var2))) {
                                    zL = false;
                                }
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                        case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                        case 29:
                        case 30:
                        case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                        case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            rn7 rn7Var19 = tn7.c;
                            zL = ac6.l(rn7Var19.i(j, hb3Var), rn7Var19.i(j, hb3Var2));
                            break;
                        case 50:
                            rn7 rn7Var20 = tn7.c;
                            zL = ac6.l(rn7Var20.i(j, hb3Var), rn7Var20.i(j, hb3Var2));
                            break;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                            long j2 = 1048575 & iArr[i + 2];
                            rn7 rn7Var21 = tn7.c;
                            if (rn7Var21.g(j2, hb3Var) != rn7Var21.g(j2, hb3Var2) || !ac6.l(rn7Var21.i(j, hb3Var), rn7Var21.i(j, hb3Var2))) {
                                zL = false;
                            }
                            break;
                    }
                    if (!zL) {
                    }
                }
                i += 3;
            } else {
                int i2 = this.i;
                while (true) {
                    int[] iArr2 = this.g;
                    if (i2 < iArr2.length) {
                        int i3 = iArr2[i2];
                        long j3 = iArr[i3 + 2] & 1048575;
                        rn7 rn7Var22 = tn7.c;
                        if (rn7Var22.g(j3, hb3Var) != rn7Var22.g(j3, hb3Var2)) {
                            return false;
                        }
                        if (!t(0, hb3Var, i3)) {
                            long jS = S(i3) & 1048575;
                            if (!ac6.l(rn7Var22.i(jS, hb3Var), rn7Var22.i(jS, hb3Var2))) {
                            }
                        }
                        i2++;
                    } else {
                        this.l.getClass();
                        if (hb3Var.unknownFields.equals(hb3Var2.unknownFields)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean k(hb3 hb3Var, hb3 hb3Var2, int i) {
        return q(i, hb3Var) == q(i, hb3Var2);
    }

    public final void m(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (tn7.c.i(S(i) & 1048575, obj) == null) {
            return;
        }
        n(i);
    }

    public final void n(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        e83.s();
    }

    public final Object o(int i) {
        return this.b[(i / 3) * 2];
    }

    public final wb6 p(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        wb6 wb6Var = (wb6) objArr[i2];
        if (wb6Var != null) {
            return wb6Var;
        }
        wb6 wb6VarA = ww5.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = wb6VarA;
        return wb6VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & tn7.c.g(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iS = S(i);
        long j2 = iS & 1048575;
        switch (R(iS)) {
            case 0:
                if (Double.doubleToRawLongBits(tn7.c.e(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(tn7.c.f(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (tn7.c.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (tn7.c.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (tn7.c.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return tn7.c.c(j2, obj);
            case 8:
                Object objI = tn7.c.i(j2, obj);
                if (objI instanceof String) {
                    return !((String) objI).isEmpty();
                }
                if (objI instanceof ec0) {
                    return !ec0.V.equals(objI);
                }
                b66.j();
                return false;
            case 9:
                if (tn7.c.i(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !ec0.V.equals(tn7.c.i(j2, obj));
            case 11:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (tn7.c.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (tn7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (tn7.c.h(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (tn7.c.i(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                b66.j();
                return false;
        }
    }

    public final boolean r(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return q(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean t(int i, Object obj, int i2) {
        return tn7.c.g((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void u(int i, Object obj, Object obj2) {
        long jS = S(i) & 1048575;
        Object objI = tn7.c.i(jS, obj);
        sl4 sl4Var = this.m;
        if (objI != null) {
            sl4Var.getClass();
            if (!((ql4) objI).U) {
                ql4 ql4VarC = ql4.V.c();
                sl4.a(ql4VarC, objI);
                tn7.p(jS, obj, ql4VarC);
                objI = ql4VarC;
            }
        } else {
            sl4Var.getClass();
            objI = ql4.V.c();
            tn7.p(jS, obj, objI);
        }
        sl4Var.getClass();
        kq5.z(obj2);
        throw null;
    }

    public final void v(int i, Object obj, Object obj2) {
        if (q(i, obj2)) {
            long jS = S(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                e83.d(this.a[i], obj2);
                return;
            }
            wb6 wb6VarP = p(i);
            if (!q(i, obj)) {
                if (s(object)) {
                    hb3 hb3VarD = wb6VarP.d();
                    wb6VarP.a(hb3VarD, object);
                    unsafe.putObject(obj, jS, hb3VarD);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                M(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!s(object2)) {
                hb3 hb3VarD2 = wb6VarP.d();
                wb6VarP.a(hb3VarD2, object2);
                unsafe.putObject(obj, jS, hb3VarD2);
                object2 = hb3VarD2;
            }
            wb6VarP.a(object2, object);
        }
    }

    public final void w(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (t(i2, obj2, i)) {
            long jS = S(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                e83.d(iArr[i], obj2);
                return;
            }
            wb6 wb6VarP = p(i);
            if (!t(i2, obj, i)) {
                if (s(object)) {
                    hb3 hb3VarD = wb6VarP.d();
                    wb6VarP.a(hb3VarD, object);
                    unsafe.putObject(obj, jS, hb3VarD);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                N(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!s(object2)) {
                hb3 hb3VarD2 = wb6VarP.d();
                wb6VarP.a(hb3VarD2, object2);
                unsafe.putObject(obj, jS, hb3VarD2);
                object2 = hb3VarD2;
            }
            wb6VarP.a(object2, object);
        }
    }

    public final Object x(int i, Object obj) {
        wb6 wb6VarP = p(i);
        long jS = S(i) & 1048575;
        if (!q(i, obj)) {
            return wb6VarP.d();
        }
        Object object = o.getObject(obj, jS);
        if (s(object)) {
            return object;
        }
        hb3 hb3VarD = wb6VarP.d();
        if (object != null) {
            wb6VarP.a(hb3VarD, object);
        }
        return hb3VarD;
    }

    public final Object y(int i, Object obj, int i2) {
        wb6 wb6VarP = p(i2);
        if (!t(i, obj, i2)) {
            return wb6VarP.d();
        }
        Object object = o.getObject(obj, S(i2) & 1048575);
        if (s(object)) {
            return object;
        }
        hb3 hb3VarD = wb6VarP.d();
        if (object != null) {
            wb6VarP.a(hb3VarD, object);
        }
        return hb3VarD;
    }
}
