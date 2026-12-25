package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zq4 implements xb6 {
    public static final int[] n = new int[0];
    public static final Unsafe o = un7.i();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final o0 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final m35 j;
    public final sd4 k;
    public final ym7 l;
    public final tl4 m;

    public zq4(int[] iArr, Object[] objArr, int i, int i2, o0 o0Var, int[] iArr2, int i3, int i4, m35 m35Var, sd4 sd4Var, ym7 ym7Var, rx2 rx2Var, tl4 tl4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = o0Var instanceof ib3;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = m35Var;
        this.k = sd4Var;
        this.l = ym7Var;
        this.e = o0Var;
        this.m = tl4Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(sbN.toString());
        }
    }

    public static int K(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ib3) {
            return ((ib3) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    public static zq4 w(uz5 uz5Var, m35 m35Var, sd4 sd4Var, ym7 ym7Var, rx2 rx2Var, tl4 tl4Var) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldF;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldF2;
        int i27;
        Object obj2;
        Field fieldF3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        String str = uz5Var.b;
        int length = str.length();
        int i32 = 55296;
        if (str.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (str.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i31;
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
            int i37 = i34 + 1;
            int iCharAt3 = str.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = str.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = str.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = str.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i61 = (iCharAt3 * 2) + iCharAt4;
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt3;
            i34 = i58;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i61;
            i7 = iCharAt9;
        }
        Unsafe unsafe = o;
        Object[] objArr = uz5Var.c;
        Class<?> cls = uz5Var.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i63 = i7 + i3;
        int i64 = i63;
        int i65 = i7;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = str.charAt(i34);
            if (iCharAt10 >= i32) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i30 = i70 + 1;
                    cCharAt12 = str.charAt(i70);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i30;
                    length = i16;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i17 = i30;
            } else {
                i16 = length;
                i17 = i68;
            }
            int i72 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            Object[] objArr3 = objArr;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i73 = iCharAt11 & 8191;
                int i74 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i72 = i29;
                    c = 55296;
                }
                iCharAt11 = i73 | (cCharAt11 << i74);
                i72 = i29;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int[] iArr4 = iArr3;
            if (i75 >= 51) {
                int i77 = i72 + 1;
                int iCharAt12 = str.charAt(i72);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = 13;
                    while (true) {
                        i28 = i77 + 1;
                        cCharAt10 = str.charAt(i77);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i77 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i79);
                    i77 = i28;
                }
                int i80 = i75 - 51;
                int i81 = i77;
                if (i80 == 9 || i80 == 17) {
                    i25 = i6 + 1;
                    objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                } else {
                    if (i80 == 12 && (uq1.a(uz5Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i25 = i6 + 1;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i6];
                    }
                    i26 = iCharAt12 * 2;
                    obj = objArr3[i26];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F(cls, (String) obj);
                        objArr3[i26] = fieldF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                    i27 = i26 + 1;
                    obj2 = objArr3[i27];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F(cls, (String) obj2);
                        objArr3[i27] = fieldF3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                    int i82 = i4;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i23 = iObjectFieldOffset3;
                    i18 = i82;
                    i22 = i6;
                    i20 = i81;
                    i21 = 0;
                    cls = cls;
                }
                i6 = i25;
                i26 = iCharAt12 * 2;
                obj = objArr3[i26];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr3[i26] = fieldF2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldF2);
                i27 = i26 + 1;
                obj2 = objArr3[i27];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr3[i27] = fieldF3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldF3);
                int i83 = i4;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i23 = iObjectFieldOffset5;
                i18 = i83;
                i22 = i6;
                i20 = i81;
                i21 = 0;
                cls = cls;
            } else {
                int i84 = i6 + 1;
                Field fieldF4 = F(cls, (String) objArr3[i6]);
                if (i75 == 9 || i75 == 17) {
                    i18 = i4;
                    objArr2[((i67 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        i18 = i4;
                        i24 = i6 + 2;
                        objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i18 = i4;
                        if (uz5Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i24 = i6 + 2;
                            objArr2[((i67 / 3) * 2) + 1] = objArr3[i84];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            int i85 = i72 + 1;
                            int iCharAt13 = str.charAt(i72);
                            if (iCharAt13 >= 55296) {
                                int i86 = iCharAt13 & 8191;
                                int i87 = 13;
                                while (true) {
                                    i20 = i85 + 1;
                                    cCharAt9 = str.charAt(i85);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i86 |= (cCharAt9 & 8191) << i87;
                                    i87 += 13;
                                    i85 = i20;
                                }
                                iCharAt13 = i86 | (cCharAt9 << i87);
                            } else {
                                i20 = i85;
                            }
                            int i88 = (iCharAt13 / 32) + (i18 * 2);
                            Object obj3 = objArr3[i88];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = F(cls, (String) obj3);
                                objArr3[i88] = fieldF;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i21 = iCharAt13 % 32;
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            iArr[i64] = iObjectFieldOffset;
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                            i64++;
                        }
                    } else {
                        if (i75 == 50) {
                            int i89 = i65 + 1;
                            iArr[i65] = i67;
                            int i90 = (i67 / 3) * 2;
                            int i91 = i6 + 2;
                            objArr2[i90] = objArr3[i84];
                            if ((iCharAt11 & 2048) != 0) {
                                i19 = i6 + 3;
                                objArr2[i90 + 1] = objArr3[i91];
                                i18 = i4;
                                i65 = i89;
                            } else {
                                i19 = i91;
                                i65 = i89;
                                i18 = i4;
                            }
                        } else {
                            i18 = i4;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i20 = i72;
                            i21 = 0;
                        }
                        if (i75 >= 18) {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        } else {
                            i22 = i19;
                            i23 = iObjectFieldOffset;
                        }
                    }
                    i19 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i20 = i72;
                        i21 = 0;
                    }
                    if (i75 >= 18) {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    } else {
                        i22 = i19;
                        i23 = iObjectFieldOffset;
                    }
                }
                i19 = i84;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i20 = i72;
                    i21 = 0;
                }
                if (i75 >= 18) {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                } else {
                    i22 = i19;
                    i23 = iObjectFieldOffset;
                }
            }
            int i92 = i67 + 1;
            iArr4[i67] = i76;
            int i93 = i67 + 2;
            String str2 = str;
            iArr4[i92] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i23;
            i67 += 3;
            iArr4[i93] = (i21 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i16;
            i4 = i18;
            i34 = i20;
            i32 = 55296;
            i6 = i22;
            iArr3 = iArr4;
        }
        return new zq4(iArr3, objArr2, i2, i5, uz5Var.a, iArr, i7, i63, m35Var, sd4Var, ym7Var, rx2Var, tl4Var);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) un7.c.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) un7.c.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, vz vzVar, xb6 xb6Var, ox2 ox2Var) throws xz3 {
        int iY;
        this.k.getClass();
        wy3 wy3VarA = sd4.a(j, obj);
        oe1 oe1Var = (oe1) vzVar.e;
        int i = vzVar.b;
        if ((i & 7) != 3) {
            throw zz3.b();
        }
        do {
            ib3 ib3VarD = xb6Var.d();
            vzVar.i(ib3VarD, xb6Var, ox2Var);
            xb6Var.b(ib3VarD);
            ((zw5) wy3VarA).add(ib3VarD);
            if (oe1Var.e() || vzVar.d != 0) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == i);
        vzVar.d = iY;
    }

    public final void C(Object obj, int i, vz vzVar, xb6 xb6Var, ox2 ox2Var) throws zz3 {
        int iY;
        this.k.getClass();
        wy3 wy3VarA = sd4.a(i & 1048575, obj);
        oe1 oe1Var = (oe1) vzVar.e;
        int i2 = vzVar.b;
        if ((i2 & 7) != 2) {
            throw zz3.b();
        }
        do {
            ib3 ib3VarD = xb6Var.d();
            vzVar.k(ib3VarD, xb6Var, ox2Var);
            xb6Var.b(ib3VarD);
            ((zw5) wy3VarA).add(ib3VarD);
            if (oe1Var.e() || vzVar.d != 0) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == i2);
        vzVar.d = iY;
    }

    public final void D(int i, vz vzVar, Object obj) throws xz3, wz3 {
        if ((536870912 & i) != 0) {
            vzVar.V(2);
            un7.o(i & 1048575, obj, ((oe1) vzVar.e).x());
        } else if (!this.f) {
            un7.o(i & 1048575, obj, vzVar.o());
        } else {
            vzVar.V(2);
            un7.o(i & 1048575, obj, ((oe1) vzVar.e).w());
        }
    }

    public final void E(int i, vz vzVar, Object obj) throws xz3, wz3 {
        boolean z = (536870912 & i) != 0;
        sd4 sd4Var = this.k;
        if (z) {
            sd4Var.getClass();
            vzVar.P(sd4.a(i & 1048575, obj), true);
        } else {
            sd4Var.getClass();
            vzVar.P(sd4.a(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        un7.m((1 << (i2 >>> 20)) | un7.c.f(j, obj), j, obj);
    }

    public final void H(int i, Object obj, int i2) {
        un7.m(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final void I(Object obj, int i, o0 o0Var) {
        o.putObject(obj, L(i) & 1048575, o0Var);
        G(i, obj);
    }

    public final void J(Object obj, int i, int i2, o0 o0Var) {
        o.putObject(obj, L(i2) & 1048575, o0Var);
        H(i, obj, i2);
    }

    public final int L(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M(Object obj, i36 i36Var) throws IOException {
        int i;
        int i2;
        boolean z;
        zq4 zq4Var = this;
        int[] iArr = zq4Var.a;
        int length = iArr.length;
        Unsafe unsafe = o;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iL = zq4Var.L(i5);
            int i7 = iArr[i5];
            int iK = K(iL);
            if (iK <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            long j = iL & i3;
            switch (iK) {
                case 0:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        double d = un7.c.d(j, obj);
                        re1 re1Var = (re1) i36Var.V;
                        re1Var.getClass();
                        re1Var.t(i7, Double.doubleToRawLongBits(d));
                    }
                    break;
                case 1:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        float fE = un7.c.e(j, obj);
                        re1 re1Var2 = (re1) i36Var.V;
                        re1Var2.getClass();
                        re1Var2.r(i7, Float.floatToRawIntBits(fE));
                    }
                    zq4Var = this;
                    break;
                case 2:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).E(i7, unsafe.getLong(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 3:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).E(i7, unsafe.getLong(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 4:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).v(i7, unsafe.getInt(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 5:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).t(i7, unsafe.getLong(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 6:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).r(i7, unsafe.getInt(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 7:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).o(i7, un7.c.c(j, obj));
                    }
                    zq4Var = this;
                    break;
                case 8:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((re1) i36Var.V).z((String) object, i7);
                        } else {
                            ((re1) i36Var.V).p(i7, (gc0) object);
                        }
                    }
                    zq4Var = this;
                    break;
                case 9:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).y(i7, (o0) unsafe.getObject(obj, j), zq4Var.m(i5));
                    }
                    break;
                case 10:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).p(i7, (gc0) unsafe.getObject(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 11:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).C(i7, unsafe.getInt(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 12:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).v(i7, unsafe.getInt(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 13:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).r(i7, unsafe.getInt(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 14:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        ((re1) i36Var.V).t(i7, unsafe.getLong(obj, j));
                    }
                    zq4Var = this;
                    break;
                case 15:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        int i10 = unsafe.getInt(obj, j);
                        ((re1) i36Var.V).C(i7, (i10 >> 31) ^ (i10 << 1));
                    }
                    zq4Var = this;
                    break;
                case 16:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((re1) i36Var.V).E(i7, (j2 >> 63) ^ (j2 << 1));
                    }
                    zq4Var = this;
                    break;
                case 17:
                    if (zq4Var.o(obj, i5, i4, i6, i)) {
                        i36Var.V(i7, unsafe.getObject(obj, j), zq4Var.m(i5));
                    }
                    break;
                case 18:
                    i4 = i4;
                    bc6.n(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 19:
                    i4 = i4;
                    bc6.r(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 20:
                    i4 = i4;
                    bc6.t(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 21:
                    i4 = i4;
                    bc6.z(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 22:
                    i4 = i4;
                    bc6.s(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 23:
                    i4 = i4;
                    bc6.q(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 24:
                    i4 = i4;
                    bc6.p(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 25:
                    i4 = i4;
                    bc6.m(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 26:
                    i2 = i4;
                    int i11 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = bc6.a;
                    if (list != null && !list.isEmpty()) {
                        i36Var.getClass();
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            ((re1) i36Var.V).z((String) list.get(i12), i11);
                        }
                    }
                    i4 = i2;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    i2 = i4;
                    int i13 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    xb6 xb6VarM = zq4Var.m(i5);
                    Class cls2 = bc6.a;
                    if (list2 != null && !list2.isEmpty()) {
                        i36Var.getClass();
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((re1) i36Var.V).y(i13, (o0) list2.get(i14), xb6VarM);
                        }
                    }
                    i4 = i2;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    i2 = i4;
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = bc6.a;
                    if (list3 != null && !list3.isEmpty()) {
                        i36Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((re1) i36Var.V).p(i15, (gc0) list3.get(i16));
                        }
                    }
                    i4 = i2;
                    break;
                case 29:
                    z = false;
                    bc6.y(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 30:
                    z = false;
                    bc6.o(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    z = false;
                    bc6.u(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    z = false;
                    bc6.v(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 33:
                    z = false;
                    bc6.w(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 34:
                    z = false;
                    bc6.x(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, false);
                    i4 = i4;
                    break;
                case 35:
                    i2 = i4;
                    bc6.n(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 36:
                    i2 = i4;
                    bc6.r(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 37:
                    i2 = i4;
                    bc6.t(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 38:
                    i2 = i4;
                    bc6.z(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 39:
                    i2 = i4;
                    bc6.s(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 40:
                    i2 = i4;
                    bc6.q(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 41:
                    i2 = i4;
                    bc6.p(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 42:
                    i2 = i4;
                    bc6.m(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 43:
                    i2 = i4;
                    bc6.y(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 44:
                    i2 = i4;
                    bc6.o(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 45:
                    i2 = i4;
                    bc6.u(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 46:
                    i2 = i4;
                    bc6.v(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 47:
                    i2 = i4;
                    bc6.w(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 48:
                    i2 = i4;
                    bc6.x(iArr[i5], (List) unsafe.getObject(obj, j), i36Var, true);
                    i4 = i2;
                    break;
                case 49:
                    i2 = i4;
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    xb6 xb6VarM2 = zq4Var.m(i5);
                    Class cls4 = bc6.a;
                    if (list4 != null && !list4.isEmpty()) {
                        i36Var.getClass();
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            i36Var.V(i17, list4.get(i18), xb6VarM2);
                        }
                    }
                    i4 = i2;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i19 = 2;
                        Object obj2 = zq4Var.b[(i5 / 3) * 2];
                        zq4Var.m.getClass();
                        ic1 ic1Var = ((nl4) obj2).a;
                        re1 re1Var3 = (re1) i36Var.V;
                        re1Var3.getClass();
                        for (Map.Entry entry : ((rl4) object2).entrySet()) {
                            re1Var3.B(i7, i19);
                            re1Var3.D(nl4.a(ic1Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            ez2.b(re1Var3, (yz7) ic1Var.V, 1, key);
                            i19 = 2;
                            ez2.b(re1Var3, (yz7) ic1Var.W, 2, value);
                            i4 = i4;
                        }
                    }
                    i2 = i4;
                    i4 = i2;
                    break;
                case 51:
                    if (zq4Var.q(i7, obj, i5)) {
                        double dDoubleValue = ((Double) un7.c.h(j, obj)).doubleValue();
                        re1 re1Var4 = (re1) i36Var.V;
                        re1Var4.getClass();
                        re1Var4.t(i7, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    break;
                case 52:
                    if (zq4Var.q(i7, obj, i5)) {
                        float fFloatValue = ((Float) un7.c.h(j, obj)).floatValue();
                        re1 re1Var5 = (re1) i36Var.V;
                        re1Var5.getClass();
                        re1Var5.r(i7, Float.floatToRawIntBits(fFloatValue));
                    }
                    break;
                case 53:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).E(i7, z(j, obj));
                    }
                    break;
                case 54:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).E(i7, z(j, obj));
                    }
                    break;
                case 55:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).v(i7, y(j, obj));
                    }
                    break;
                case 56:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).t(i7, z(j, obj));
                    }
                    break;
                case 57:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).r(i7, y(j, obj));
                    }
                    break;
                case 58:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).o(i7, ((Boolean) un7.c.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (zq4Var.q(i7, obj, i5)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((re1) i36Var.V).z((String) object3, i7);
                        } else {
                            ((re1) i36Var.V).p(i7, (gc0) object3);
                        }
                    }
                    break;
                case 60:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).y(i7, (o0) unsafe.getObject(obj, j), zq4Var.m(i5));
                    }
                    break;
                case 61:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).p(i7, (gc0) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).C(i7, y(j, obj));
                    }
                    break;
                case 63:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).v(i7, y(j, obj));
                    }
                    break;
                case 64:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).r(i7, y(j, obj));
                    }
                    break;
                case 65:
                    if (zq4Var.q(i7, obj, i5)) {
                        ((re1) i36Var.V).t(i7, z(j, obj));
                    }
                    break;
                case 66:
                    if (zq4Var.q(i7, obj, i5)) {
                        int iY = y(j, obj);
                        ((re1) i36Var.V).C(i7, (iY >> 31) ^ (iY << 1));
                    }
                    break;
                case 67:
                    if (zq4Var.q(i7, obj, i5)) {
                        long jZ = z(j, obj);
                        ((re1) i36Var.V).E(i7, (jZ << 1) ^ (jZ >> 63));
                    }
                    break;
                case 68:
                    if (zq4Var.q(i7, obj, i5)) {
                        i36Var.V(i7, unsafe.getObject(obj, j), zq4Var.m(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        zq4Var.l.getClass();
        ((ib3) obj).unknownFields.d(i36Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // defpackage.xb6
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            e83.y(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                bc6.k(this.l, obj, obj2);
                return;
            }
            int iL = L(i);
            long j = 1048575 & iL;
            int i2 = iArr[i];
            switch (K(iL)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        sn7 sn7Var = un7.c;
                        obj3 = obj;
                        sn7Var.l(obj3, j, sn7Var.d(j, obj2));
                        G(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        sn7 sn7Var2 = un7.c;
                        sn7Var2.m(obj, j, sn7Var2.e(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        un7.n(obj, j, un7.c.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        un7.n(obj, j, un7.c.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        un7.n(obj, j, un7.c.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        sn7 sn7Var3 = un7.c;
                        sn7Var3.j(obj, j, sn7Var3.c(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        un7.o(j, obj, un7.c.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        un7.o(j, obj, un7.c.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        un7.n(obj, j, un7.c.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        un7.m(un7.c.f(j, obj2), j, obj);
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        un7.n(obj, j, un7.c.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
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
                    sn7 sn7Var4 = un7.c;
                    wy3 wy3VarE = (wy3) sn7Var4.h(j, obj);
                    wy3 wy3Var = (wy3) sn7Var4.h(j, obj2);
                    int i3 = ((zw5) wy3VarE).W;
                    int i4 = ((zw5) wy3Var).W;
                    if (i3 > 0 && i4 > 0) {
                        if (!((zw5) wy3VarE).U) {
                            wy3VarE = ((zw5) wy3VarE).e(i4 + i3);
                        }
                        ((zw5) wy3VarE).addAll(wy3Var);
                    }
                    if (i3 > 0) {
                        wy3Var = wy3VarE;
                    }
                    un7.o(j, obj, wy3Var);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = bc6.a;
                    sn7 sn7Var5 = un7.c;
                    Object objH = sn7Var5.h(j, obj);
                    Object objH2 = sn7Var5.h(j, obj2);
                    this.m.getClass();
                    un7.o(j, obj, tl4.a(objH, objH2));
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
                    if (q(i2, obj2, i)) {
                        un7.o(j, obj, un7.c.h(j, obj2));
                        H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, obj2, i)) {
                        un7.o(j, obj, un7.c.h(j, obj2));
                        H(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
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
    @Override // defpackage.xb6
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof ib3) {
                ib3 ib3Var = (ib3) obj;
                ib3Var.k(Integer.MAX_VALUE);
                ib3Var.memoizedHashCode = 0;
                ib3Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iL = L(i);
                long j = 1048575 & iL;
                int iK = K(iL);
                if (iK != 9) {
                    if (iK != 60 && iK != 68) {
                        switch (iK) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).b(o.getObject(obj, j));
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
                                zw5 zw5Var = (zw5) ((wy3) un7.c.h(j, obj));
                                if (zw5Var.U) {
                                    zw5Var.U = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((rl4) object).U = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], obj, i)) {
                        m(i).b(o.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).b(o.getObject(obj, j));
                }
            }
            this.l.getClass();
            wm7 wm7Var = ((ib3) obj).unknownFields;
            if (wm7Var.e) {
                wm7Var.e = false;
            }
        }
    }

    @Override // defpackage.xb6
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iL = L(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iL) == 0 || o(obj, i6, i, i2, i10)) {
                int iK = K(iL);
                if (iK == 9 || iK == 17) {
                    if (o(obj, i6, i, i2, i10)) {
                        if (!m(i6).c(un7.c.h(iL & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else {
                    if (iK != 27) {
                        if (iK == 60 || iK == 68) {
                            if (q(i7, obj, i6)) {
                                if (!m(i6).c(un7.c.h(iL & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        } else if (iK != 49) {
                            if (iK != 50) {
                                continue;
                            } else {
                                Object objH = un7.c.h(iL & 1048575, obj);
                                this.m.getClass();
                                rl4 rl4Var = (rl4) objH;
                                if (rl4Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((yz7) ((nl4) this.b[(i6 / 3) * 2]).a.W).U != zz7.c0) {
                                        continue;
                                    } else {
                                        xb6 xb6VarA = null;
                                        for (Object obj2 : rl4Var.values()) {
                                            if (xb6VarA == null) {
                                                xb6VarA = xw5.c.a(obj2.getClass());
                                            }
                                            if (!xb6VarA.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) un7.c.h(iL & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        xb6 xb6VarM = m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (xb6VarM.c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.xb6
    public final ib3 d() {
        this.j.getClass();
        return ((ib3) this.e).i();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.xb6
    public final int e(ib3 ib3Var) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iL = L(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iL;
            int i6 = 1237;
            int iHashCode = 37;
            switch (K(iL)) {
                case 0:
                    i = i3 * 53;
                    iB = yy3.b(Double.doubleToLongBits(un7.c.d(j, ib3Var)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(un7.c.e(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = yy3.b(un7.c.g(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = yy3.b(un7.c.g(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = yy3.b(un7.c.g(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zC = un7.c.c(j, ib3Var);
                    Charset charset = yy3.a;
                    if (zC) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) un7.c.h(j, ib3Var)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objH = un7.c.h(j, ib3Var);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = un7.c.h(j, ib3Var).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = yy3.b(un7.c.g(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = un7.c.f(j, ib3Var);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = yy3.b(un7.c.g(j, ib3Var));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = un7.c.h(j, ib3Var);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iB = un7.c.h(j, ib3Var).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = un7.c.h(j, ib3Var).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(Double.doubleToLongBits(((Double) un7.c.h(j, ib3Var)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) un7.c.h(j, ib3Var)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(z(j, ib3Var));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(z(j, ib3Var));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 56:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(z(j, ib3Var));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (q(i5, ib3Var, i4)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) un7.c.h(j, ib3Var)).booleanValue();
                        Charset charset2 = yy3.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = ((String) un7.c.h(j, ib3Var)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 60:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = un7.c.h(j, ib3Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = un7.c.h(j, ib3Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(z(j, ib3Var));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = y(j, ib3Var);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = yy3.b(z(j, ib3Var));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (q(i5, ib3Var, i4)) {
                        i = i3 * 53;
                        iB = un7.c.h(j, ib3Var).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        this.l.getClass();
        return ib3Var.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x038c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    @Override // defpackage.xb6
    public final int f(ib3 ib3Var) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iF;
        int iH7;
        int iA;
        int iC;
        int iH8;
        int size;
        int i2;
        int iH9;
        int iH10;
        int size2;
        int iH11;
        int i3;
        int iJ3;
        int iA2;
        int iH12;
        int i4;
        zq4 zq4Var = this;
        ib3 ib3Var2 = ib3Var;
        Unsafe unsafe = o;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iF2 = 0;
        while (true) {
            int[] iArr = zq4Var.a;
            if (i6 >= iArr.length) {
                zq4Var.l.getClass();
                return ib3Var2.unknownFields.b() + iF2;
            }
            int iL = zq4Var.L(i6);
            int iK = K(iL);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & 1048575;
            if (iK <= 17) {
                if (i10 != i5) {
                    i7 = i10 == 1048575 ? 0 : unsafe.getInt(ib3Var2, i10);
                    i5 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = iL & 1048575;
            if (iK >= gz2.V.U) {
                int i11 = gz2.W.U;
            }
            switch (iK) {
                case 0:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH = re1.h(i8);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 1:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH2 = re1.h(i8);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 2:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        long j2 = unsafe.getLong(ib3Var2, j);
                        iH3 = re1.h(i8);
                        iJ = re1.j(j2);
                        iF2 += iJ + iH3;
                    }
                    zq4Var = this;
                    break;
                case 3:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        long j3 = unsafe.getLong(ib3Var2, j);
                        iH3 = re1.h(i8);
                        iJ = re1.j(j3);
                        iF2 += iJ + iH3;
                    }
                    zq4Var = this;
                    break;
                case 4:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        int i12 = unsafe.getInt(ib3Var2, j);
                        iH4 = re1.h(i8);
                        iJ2 = re1.j(i12);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    zq4Var = this;
                    break;
                case 5:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH5 = re1.h(i8);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 6:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH2 = re1.h(i8);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 7:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH6 = re1.h(i8) + 1;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 8:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        Object object = unsafe.getObject(ib3Var2, j);
                        iF2 = (object instanceof gc0 ? re1.f(i8, (gc0) object) : re1.g((String) object) + re1.h(i8)) + iF2;
                    }
                    zq4Var = this;
                    break;
                case 9:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(ib3Var2, j);
                        xb6 xb6VarM = zq4Var.m(i6);
                        Class cls = bc6.a;
                        int iH13 = re1.h(i8);
                        int iA3 = ((o0) object2).a(xb6VarM);
                        iF2 += re1.i(iA3) + iA3 + iH13;
                    }
                    break;
                case 10:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iF = re1.f(i8, (gc0) unsafe.getObject(ib3Var2, j));
                        iF2 += iF;
                    }
                    zq4Var = this;
                    break;
                case 11:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        int i13 = unsafe.getInt(ib3Var2, j);
                        iH4 = re1.h(i8);
                        iJ2 = re1.i(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    zq4Var = this;
                    break;
                case 12:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        int i14 = unsafe.getInt(ib3Var2, j);
                        iH4 = re1.h(i8);
                        iJ2 = re1.j(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    zq4Var = this;
                    break;
                case 13:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH2 = re1.h(i8);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 14:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        iH5 = re1.h(i8);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    zq4Var = this;
                    ib3Var2 = ib3Var;
                    break;
                case 15:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        int i15 = unsafe.getInt(ib3Var2, j);
                        iH4 = re1.h(i8);
                        iJ2 = re1.i((i15 >> 31) ^ (i15 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    zq4Var = this;
                    break;
                case 16:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        long j4 = unsafe.getLong(ib3Var2, j);
                        iH3 = re1.h(i8);
                        iJ = re1.j((j4 << 1) ^ (j4 >> 63));
                        iF2 += iJ + iH3;
                    }
                    zq4Var = this;
                    break;
                case 17:
                    if (zq4Var.o(ib3Var2, i6, i5, i7, i)) {
                        o0 o0Var = (o0) unsafe.getObject(ib3Var2, j);
                        xb6 xb6VarM2 = zq4Var.m(i6);
                        iH7 = re1.h(i8) * 2;
                        iA = o0Var.a(xb6VarM2);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 18:
                    iC = bc6.c(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case 19:
                    iC = bc6.b(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(ib3Var2, j);
                    Class cls2 = bc6.a;
                    if (list.size() == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = (re1.h(i8) * list.size()) + bc6.e(list);
                    }
                    iF2 += iH8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls3 = bc6.a;
                    size = list2.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.i(list2);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls4 = bc6.a;
                    size = list3.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.d(list3);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case 23:
                    iC = bc6.c(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case 24:
                    iC = bc6.b(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls5 = bc6.a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (re1.h(i8) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls6 = bc6.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = re1.h(i8) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof gc0) {
                                int size5 = ((gc0) obj).size();
                                iH8 = re1.i(size5) + size5 + iH8;
                            } else {
                                iH8 = re1.g((String) obj) + iH8;
                            }
                        }
                    }
                    iF2 += iH8;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(ib3Var2, j);
                    xb6 xb6VarM3 = zq4Var.m(i6);
                    Class cls7 = bc6.a;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iH10 = 0;
                    } else {
                        iH10 = re1.h(i8) * size6;
                        for (int i17 = 0; i17 < size6; i17++) {
                            int iA4 = ((o0) list6.get(i17)).a(xb6VarM3);
                            iH10 += re1.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH10;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls8 = bc6.a;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iH8 = 0;
                    } else {
                        iH8 = re1.h(i8) * size7;
                        for (int i18 = 0; i18 < list7.size(); i18++) {
                            int size8 = ((gc0) list7.get(i18)).size();
                            iH8 += re1.i(size8) + size8;
                        }
                    }
                    iF2 += iH8;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls9 = bc6.a;
                    size = list8.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.h(list8);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls10 = bc6.a;
                    size = list9.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.a(list9);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    iC = bc6.b(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    iC = bc6.c(i8, (List) unsafe.getObject(ib3Var2, j));
                    iF2 += iC;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls11 = bc6.a;
                    size = list10.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.f(list10);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls12 = bc6.a;
                    size = list11.size();
                    if (size == 0) {
                        iH8 = 0;
                    } else {
                        i2 = bc6.g(list11);
                        iH9 = re1.h(i8);
                        iH8 = (iH9 * size) + i2;
                    }
                    iF2 += iH8;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls13 = bc6.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls14 = bc6.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 37:
                    size2 = bc6.e((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 38:
                    size2 = bc6.i((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 39:
                    size2 = bc6.d((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls15 = bc6.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls16 = bc6.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls17 = bc6.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 43:
                    size2 = bc6.h((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 44:
                    size2 = bc6.a((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls18 = bc6.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(ib3Var2, j);
                    Class cls19 = bc6.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 47:
                    size2 = bc6.f((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 48:
                    size2 = bc6.g((List) unsafe.getObject(ib3Var2, j));
                    if (size2 > 0) {
                        iH11 = re1.h(i8);
                        i3 = re1.i(size2);
                        iJ3 = i3 + iH11;
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(ib3Var2, j);
                    xb6 xb6VarM4 = zq4Var.m(i6);
                    Class cls20 = bc6.a;
                    int size9 = list19.size();
                    if (size9 == 0) {
                        iA2 = 0;
                    } else {
                        iA2 = 0;
                        for (int i19 = 0; i19 < size9; i19++) {
                            iA2 += ((o0) list19.get(i19)).a(xb6VarM4) + (re1.h(i8) * 2);
                        }
                    }
                    iF2 += iA2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(ib3Var2, j);
                    Object obj2 = zq4Var.b[(i6 / 3) * 2];
                    zq4Var.m.getClass();
                    rl4 rl4Var = (rl4) object3;
                    nl4 nl4Var = (nl4) obj2;
                    if (rl4Var.isEmpty()) {
                        iH10 = 0;
                    } else {
                        iH10 = 0;
                        for (Map.Entry entry : rl4Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            nl4Var.getClass();
                            int iH14 = re1.h(i8);
                            int iA5 = nl4.a(nl4Var.a, key, value);
                            iH10 += re1.i(iA5) + iA5 + iH14;
                        }
                    }
                    iF2 += iH10;
                    break;
                case 51:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH = re1.h(i8);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 52:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH12 = re1.h(i8);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 53:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        long jZ = z(j, ib3Var2);
                        size2 = re1.h(i8);
                        iJ3 = re1.j(jZ);
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 54:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        long jZ2 = z(j, ib3Var2);
                        size2 = re1.h(i8);
                        iJ3 = re1.j(jZ2);
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 55:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        int iY = y(j, ib3Var2);
                        iH7 = re1.h(i8);
                        iA = re1.j(iY);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 56:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH = re1.h(i8);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 57:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH12 = re1.h(i8);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 58:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iC = re1.h(i8) + 1;
                        iF2 += iC;
                    }
                    break;
                case 59:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        Object object4 = unsafe.getObject(ib3Var2, j);
                        iF2 = (object4 instanceof gc0 ? re1.f(i8, (gc0) object4) : re1.g((String) object4) + re1.h(i8)) + iF2;
                    }
                    break;
                case 60:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        Object object5 = unsafe.getObject(ib3Var2, j);
                        xb6 xb6VarM5 = zq4Var.m(i6);
                        Class cls21 = bc6.a;
                        int iH15 = re1.h(i8);
                        int iA6 = ((o0) object5).a(xb6VarM5);
                        i4 = re1.i(iA6) + iA6 + iH15;
                        iF2 += i4;
                    }
                    break;
                case 61:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iC = re1.f(i8, (gc0) unsafe.getObject(ib3Var2, j));
                        iF2 += iC;
                    }
                    break;
                case 62:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        int iY2 = y(j, ib3Var2);
                        iH7 = re1.h(i8);
                        iA = re1.i(iY2);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 63:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        int iY3 = y(j, ib3Var2);
                        iH7 = re1.h(i8);
                        iA = re1.j(iY3);
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 64:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH12 = re1.h(i8);
                        iC = iH12 + 4;
                        iF2 += iC;
                    }
                    break;
                case 65:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iH = re1.h(i8);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 66:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        int iY4 = y(j, ib3Var2);
                        iH7 = re1.h(i8);
                        iA = re1.i((iY4 >> 31) ^ (iY4 << 1));
                        iC = iA + iH7;
                        iF2 += iC;
                    }
                    break;
                case 67:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        long jZ3 = z(j, ib3Var2);
                        size2 = re1.h(i8);
                        iJ3 = re1.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i4 = iJ3 + size2;
                        iF2 += i4;
                    }
                    break;
                case 68:
                    if (zq4Var.q(i8, ib3Var2, i6)) {
                        iC = ((o0) unsafe.getObject(ib3Var2, j)).a(zq4Var.m(i6)) + (re1.h(i8) * 2);
                        iF2 += iC;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.xb6
    public final void g(java.lang.Object r19, defpackage.vz r20, defpackage.ox2 r21) {
        /*
            Method dump skipped, instruction units count: 1922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq4.g(java.lang.Object, vz, ox2):void");
    }

    @Override // defpackage.xb6
    public final void h(Object obj, i36 i36Var) throws IOException {
        i36Var.getClass();
        M(obj, i36Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // defpackage.xb6
    public final boolean i(ib3 ib3Var, ib3 ib3Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iL = L(i);
                long j = iL & 1048575;
                switch (K(iL)) {
                    case 0:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var = un7.c;
                            if (Double.doubleToLongBits(sn7Var.d(j, ib3Var)) != Double.doubleToLongBits(sn7Var.d(j, ib3Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var2 = un7.c;
                            if (Float.floatToIntBits(sn7Var2.e(j, ib3Var)) != Float.floatToIntBits(sn7Var2.e(j, ib3Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var3 = un7.c;
                            if (sn7Var3.g(j, ib3Var) != sn7Var3.g(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var4 = un7.c;
                            if (sn7Var4.g(j, ib3Var) != sn7Var4.g(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var5 = un7.c;
                            if (sn7Var5.f(j, ib3Var) != sn7Var5.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var6 = un7.c;
                            if (sn7Var6.g(j, ib3Var) != sn7Var6.g(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var7 = un7.c;
                            if (sn7Var7.f(j, ib3Var) != sn7Var7.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var8 = un7.c;
                            if (sn7Var8.c(j, ib3Var) != sn7Var8.c(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var9 = un7.c;
                            if (!bc6.l(sn7Var9.h(j, ib3Var), sn7Var9.h(j, ib3Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var10 = un7.c;
                            if (!bc6.l(sn7Var10.h(j, ib3Var), sn7Var10.h(j, ib3Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var11 = un7.c;
                            if (!bc6.l(sn7Var11.h(j, ib3Var), sn7Var11.h(j, ib3Var2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var12 = un7.c;
                            if (sn7Var12.f(j, ib3Var) != sn7Var12.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var13 = un7.c;
                            if (sn7Var13.f(j, ib3Var) != sn7Var13.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var14 = un7.c;
                            if (sn7Var14.f(j, ib3Var) != sn7Var14.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var15 = un7.c;
                            if (sn7Var15.g(j, ib3Var) != sn7Var15.g(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var16 = un7.c;
                            if (sn7Var16.f(j, ib3Var) != sn7Var16.f(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var17 = un7.c;
                            if (sn7Var17.g(j, ib3Var) != sn7Var17.g(j, ib3Var2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(ib3Var, ib3Var2, i)) {
                            zL = false;
                        } else {
                            sn7 sn7Var18 = un7.c;
                            if (!bc6.l(sn7Var18.h(j, ib3Var), sn7Var18.h(j, ib3Var2))) {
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
                        sn7 sn7Var19 = un7.c;
                        zL = bc6.l(sn7Var19.h(j, ib3Var), sn7Var19.h(j, ib3Var2));
                        break;
                    case 50:
                        sn7 sn7Var20 = un7.c;
                        zL = bc6.l(sn7Var20.h(j, ib3Var), sn7Var20.h(j, ib3Var2));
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
                        long j2 = iArr[i + 2] & 1048575;
                        sn7 sn7Var21 = un7.c;
                        if (sn7Var21.f(j2, ib3Var) != sn7Var21.f(j2, ib3Var2) || !bc6.l(sn7Var21.h(j, ib3Var), sn7Var21.h(j, ib3Var2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                this.l.getClass();
                if (ib3Var.unknownFields.equals(ib3Var2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j(ib3 ib3Var, ib3 ib3Var2, int i) {
        return n(i, ib3Var) == n(i, ib3Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (un7.c.h(L(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        e83.s();
    }

    public final xb6 m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        xb6 xb6Var = (xb6) objArr[i2];
        if (xb6Var != null) {
            return xb6Var;
        }
        xb6 xb6VarA = xw5.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = xb6VarA;
        return xb6VarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0111 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & un7.c.f(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iL = L(i);
        long j2 = iL & 1048575;
        switch (K(iL)) {
            case 0:
                if (Double.doubleToRawLongBits(un7.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(un7.c.e(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (un7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (un7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (un7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return un7.c.c(j2, obj);
            case 8:
                Object objH = un7.c.h(j2, obj);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof gc0) {
                    return !gc0.W.equals(objH);
                }
                b66.j();
                return false;
            case 9:
                if (un7.c.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                return !gc0.W.equals(un7.c.h(j2, obj));
            case 11:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (un7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (un7.c.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (un7.c.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (un7.c.h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                b66.j();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, Object obj, int i2) {
        return un7.c.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void r(Object obj, int i, Object obj2, ox2 ox2Var, vz vzVar) throws xz3, wz3 {
        long jL = L(i) & 1048575;
        Object objH = un7.c.h(jL, obj);
        tl4 tl4Var = this.m;
        if (objH == null) {
            tl4Var.getClass();
            objH = rl4.V.b();
            un7.o(jL, obj, objH);
        } else {
            tl4Var.getClass();
            if (!((rl4) objH).U) {
                rl4 rl4VarB = rl4.V.b();
                tl4.a(rl4VarB, objH);
                un7.o(jL, obj, rl4VarB);
                objH = rl4VarB;
            }
        }
        tl4Var.getClass();
        rl4 rl4Var = (rl4) objH;
        ic1 ic1Var = ((nl4) obj2).a;
        vzVar.V(2);
        oe1 oe1Var = (oe1) vzVar.e;
        int iH = oe1Var.h(oe1Var.z());
        Object obj3 = ic1Var.X;
        Object objV = "";
        Object objV2 = obj3;
        while (true) {
            try {
                int iD = vzVar.d();
                if (iD == Integer.MAX_VALUE || oe1Var.e()) {
                    break;
                }
                if (iD == 1) {
                    objV = vzVar.v((yz7) ic1Var.V, null, null);
                } else if (iD != 2) {
                    try {
                        if (!vzVar.W()) {
                            throw new zz3("Unable to parse map entry.");
                        }
                    } catch (xz3 unused) {
                        if (!vzVar.W()) {
                            throw new zz3("Unable to parse map entry.");
                        }
                    }
                } else {
                    objV2 = vzVar.v((yz7) ic1Var.W, obj3.getClass(), ox2Var);
                }
            } catch (Throwable th) {
                oe1Var.g(iH);
                throw th;
            }
        }
        rl4Var.put(objV, objV2);
        oe1Var.g(iH);
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long jL = L(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                e83.d(this.a[i], obj2);
                return;
            }
            xb6 xb6VarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    ib3 ib3VarD = xb6VarM.d();
                    xb6VarM.a(ib3VarD, object);
                    unsafe.putObject(obj, jL, ib3VarD);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                ib3 ib3VarD2 = xb6VarM.d();
                xb6VarM.a(ib3VarD2, object2);
                unsafe.putObject(obj, jL, ib3VarD2);
                object2 = ib3VarD2;
            }
            xb6VarM.a(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, obj2, i)) {
            long jL = L(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                e83.d(iArr[i], obj2);
                return;
            }
            xb6 xb6VarM = m(i);
            if (!q(i2, obj, i)) {
                if (p(object)) {
                    ib3 ib3VarD = xb6VarM.d();
                    xb6VarM.a(ib3VarD, object);
                    unsafe.putObject(obj, jL, ib3VarD);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                H(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                ib3 ib3VarD2 = xb6VarM.d();
                xb6VarM.a(ib3VarD2, object2);
                unsafe.putObject(obj, jL, ib3VarD2);
                object2 = ib3VarD2;
            }
            xb6VarM.a(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        xb6 xb6VarM = m(i);
        long jL = L(i) & 1048575;
        if (!n(i, obj)) {
            return xb6VarM.d();
        }
        Object object = o.getObject(obj, jL);
        if (p(object)) {
            return object;
        }
        ib3 ib3VarD = xb6VarM.d();
        if (object != null) {
            xb6VarM.a(ib3VarD, object);
        }
        return ib3VarD;
    }

    public final Object v(int i, Object obj, int i2) {
        xb6 xb6VarM = m(i2);
        if (!q(i, obj, i2)) {
            return xb6VarM.d();
        }
        Object object = o.getObject(obj, L(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        ib3 ib3VarD = xb6VarM.d();
        if (object != null) {
            xb6VarM.a(ib3VarD, object);
        }
        return ib3VarD;
    }
}
