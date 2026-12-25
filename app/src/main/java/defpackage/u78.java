package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u78 implements z78 {
    public static final int[] k = new int[0];
    public static final Unsafe l = p88.h();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final h68 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;

    public u78(int[] iArr, Object[] objArr, int i, int i2, h68 h68Var, int[] iArr2, int i3, int i4, g68 g68Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = h68Var instanceof f78;
        boolean z = false;
        if (g68Var != null && (h68Var instanceof b78)) {
            z = true;
        }
        this.f = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.e = h68Var;
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof f78) {
            return ((f78) obj).j();
        }
        return true;
    }

    public static int j(long j, Object obj) {
        return ((Integer) p88.f(j, obj)).intValue();
    }

    public static long k(long j, Object obj) {
        return ((Long) p88.f(j, obj)).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0259  */
    /* JADX WARN: Code duplicated, block: B:129:0x025c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0278  */
    /* JADX WARN: Code duplicated, block: B:133:0x027b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0348  */
    /* JADX WARN: Code duplicated, block: B:175:0x034e  */
    /* JADX WARN: Code duplicated, block: B:177:0x035b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0367 A[LOOP:6: B:178:0x035f->B:180:0x0367, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0384  */
    /* JADX WARN: Code duplicated, block: B:185:0x0387  */
    /* JADX WARN: Code duplicated, block: B:187:0x039d  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:216:0x0371 A[EDGE_INSN: B:216:0x0371->B:181:0x0371 BREAK  A[LOOP:6: B:178:0x035f->B:180:0x0367], SYNTHETIC] */
    public static u78 r(y78 y78Var, g68 g68Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        int i15;
        int i16;
        int i17;
        int iObjectFieldOffset;
        int i18;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        int iCharAt3;
        int i21;
        Object obj;
        Field fieldS;
        int i22;
        int i23;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj2;
        Field fieldS2;
        int i30;
        Object obj3;
        Field fieldS3;
        int i31;
        char cCharAt9;
        int i32;
        char cCharAt10;
        int i33;
        char cCharAt11;
        int i34;
        char cCharAt12;
        Unsafe unsafe = l;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(y78Var instanceof y78)) {
            e83.s();
            return null;
        }
        String str = y78Var.b;
        int length = str.length();
        int i35 = 0;
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i = i36 + 1;
                if (str.charAt(i36) < 55296) {
                    break;
                }
                i36 = i;
            }
        } else {
            i = 1;
        }
        int i37 = i + 1;
        int iCharAt4 = str.charAt(i);
        if (iCharAt4 >= 55296) {
            int i38 = iCharAt4 & 8191;
            int i39 = 13;
            while (true) {
                i34 = i37 + 1;
                cCharAt12 = str.charAt(i37);
                if (cCharAt12 < 55296) {
                    break;
                }
                i38 |= (cCharAt12 & 8191) << i39;
                i39 += 13;
                i37 = i34;
            }
            iCharAt4 = i38 | (cCharAt12 << i39);
            i37 = i34;
        }
        if (iCharAt4 == 0) {
            iArr = k;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt5 = str.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = str.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = str.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            int iCharAt8 = str.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt8 = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt = str.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            iCharAt2 = str.charAt(i52);
            if (iCharAt2 >= 55296) {
                int i56 = iCharAt2 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt2 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            if (str.charAt(i55) >= 55296) {
                while (true) {
                    i7 = i58 + 1;
                    if (str.charAt(i58) < 55296) {
                        break;
                    }
                    i58 = i7;
                }
                i58 = i7;
            }
            int i59 = i58 + 1;
            int iCharAt9 = str.charAt(i58);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i6 = i59 + 1;
                    cCharAt = str.charAt(i59);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i60 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i59 = i6;
                }
                iCharAt9 = i60 | (cCharAt << i61);
                i59 = i6;
            }
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt5];
            i35 = iCharAt5;
            i3 = iCharAt7;
            i4 = iCharAt8;
            i37 = i59;
            i5 = iCharAt9;
        }
        int[] iArr2 = iArr;
        Object[] objArr = y78Var.c;
        Class<?> cls = y78Var.a.getClass();
        int i62 = i5 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i63];
        int i64 = i5;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i37 < length) {
            int i68 = i37 + 1;
            int iCharAt10 = str.charAt(i37);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                iCharAt10 = i69 | (cCharAt11 << i71);
                i14 = i33;
            } else {
                i14 = i68;
            }
            int i72 = i14 + 1;
            int iCharAt11 = str.charAt(i14);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    cCharAt10 = str.charAt(i74);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i73 |= (cCharAt10 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                }
                iCharAt11 = i73 | (cCharAt10 << i75);
                i15 = i32;
            } else {
                i15 = i72;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr2[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            if (i76 >= 51) {
                int i79 = i15 + 1;
                int iCharAt12 = str.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i31 = i81 + 1;
                        cCharAt9 = str.charAt(i81);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i80 |= (cCharAt9 & 8191) << i82;
                        i82 += 13;
                        i81 = i31;
                        c2 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt9 << i82);
                    i26 = i31;
                } else {
                    i26 = i79;
                }
                int i83 = i26;
                int i84 = i76 - 51;
                i16 = i35;
                if (i84 == 9 || i84 == 17) {
                    i27 = i2 + 1;
                    int i85 = i67 / 3;
                    objArr2[i85 + i85 + 1] = objArr[i2];
                } else {
                    if (i84 != 12) {
                        i28 = i78;
                    } else if (y78Var.a() == 1 || i78 != 0) {
                        i27 = i2 + 1;
                        int i86 = i67 / 3;
                        objArr2[i86 + i86 + 1] = objArr[i2];
                    } else {
                        i28 = 0;
                    }
                    i29 = iCharAt12 + iCharAt12;
                    obj2 = objArr[i29];
                    int i87 = i28;
                    if (obj2 instanceof Field) {
                        fieldS2 = (Field) obj2;
                    } else {
                        fieldS2 = s(cls, (String) obj2);
                        objArr[i29] = fieldS2;
                        iArr2[i65] = i67;
                        i65++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldS2);
                    i30 = i29 + 1;
                    obj3 = objArr[i30];
                    if (obj3 instanceof Field) {
                        fieldS3 = (Field) obj3;
                    } else {
                        fieldS3 = s(cls, (String) obj3);
                        objArr[i30] = fieldS3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS3);
                    i17 = i87;
                    i15 = i83;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i19 = 0;
                    iCharAt10 = iCharAt10;
                    i18 = i76;
                }
                i2 = i27;
                i28 = i78;
                i29 = iCharAt12 + iCharAt12;
                obj2 = objArr[i29];
                int i88 = i28;
                if (obj2 instanceof Field) {
                    fieldS2 = (Field) obj2;
                } else {
                    fieldS2 = s(cls, (String) obj2);
                    objArr[i29] = fieldS2;
                    iArr2[i65] = i67;
                    i65++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldS2);
                i30 = i29 + 1;
                obj3 = objArr[i30];
                if (obj3 instanceof Field) {
                    fieldS3 = (Field) obj3;
                } else {
                    fieldS3 = s(cls, (String) obj3);
                    objArr[i30] = fieldS3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS3);
                i17 = i88;
                i15 = i83;
                iObjectFieldOffset = iObjectFieldOffset4;
                i19 = 0;
                iCharAt10 = iCharAt10;
                i18 = i76;
            } else {
                i16 = i35;
                int i89 = i2 + 1;
                Field fieldS4 = s(cls, (String) objArr[i2]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr2[i90 + i90 + 1] = fieldS4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i2 += 2;
                            i25 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            iCharAt10 = iCharAt10;
                            if (y78Var.a() == 1 || i78 != 0) {
                                i2 += 2;
                                int i91 = i67 / 3;
                                objArr2[i91 + i91 + 1] = objArr[i89];
                                i76 = i76;
                                i17 = i78;
                            } else {
                                i76 = i76;
                                i2 = i89;
                                i17 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i2 + 2;
                            i64++;
                            iArr2[i64] = i67;
                            int i93 = i67 / 3;
                            int i94 = i93 + i93;
                            objArr2[i94] = objArr[i89];
                            if (i78 != 0) {
                                i2 += 3;
                                objArr2[i94 + 1] = objArr[i92];
                                i17 = i78;
                            } else {
                                i2 = i92;
                                i17 = 0;
                            }
                            iCharAt10 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS4);
                        if ((iCharAt11 & 4096) != 0) {
                            i18 = i76;
                            if (i18 <= 17) {
                                i20 = i15 + 1;
                                iCharAt3 = str.charAt(i15);
                                int i95 = i17;
                                if (iCharAt3 >= 55296) {
                                    i22 = iCharAt3 & 8191;
                                    i23 = 13;
                                    while (true) {
                                        i24 = i20 + 1;
                                        cCharAt8 = str.charAt(i20);
                                        if (cCharAt8 < 55296) {
                                            break;
                                        }
                                        i22 |= (cCharAt8 & 8191) << i23;
                                        i23 += 13;
                                        i20 = i24;
                                    }
                                    iCharAt3 = i22 | (cCharAt8 << i23);
                                    i20 = i24;
                                }
                                i21 = (iCharAt3 / 32) + i16 + i16;
                                obj = objArr[i21];
                                str = str;
                                if (obj instanceof Field) {
                                    fieldS = (Field) obj;
                                } else {
                                    fieldS = s(cls, (String) obj);
                                    objArr[i21] = fieldS;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS);
                                i19 = iCharAt3 % 32;
                                i17 = i95;
                                i15 = i20;
                            }
                        } else {
                            i18 = i76;
                        }
                        i19 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i25 = 1;
                        i2 += 2;
                    }
                    int i96 = i67 / 3;
                    objArr2[i96 + i96 + i25] = objArr[i89];
                    i76 = i76;
                    i17 = i78;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS4);
                    if ((iCharAt11 & 4096) != 0) {
                        i18 = i76;
                        if (i18 <= 17) {
                            i20 = i15 + 1;
                            iCharAt3 = str.charAt(i15);
                            int i97 = i17;
                            if (iCharAt3 >= 55296) {
                                i22 = iCharAt3 & 8191;
                                i23 = 13;
                                while (true) {
                                    i24 = i20 + 1;
                                    cCharAt8 = str.charAt(i20);
                                    if (cCharAt8 < 55296) {
                                        break;
                                        break;
                                    }
                                    i22 |= (cCharAt8 & 8191) << i23;
                                    i23 += 13;
                                    i20 = i24;
                                }
                                iCharAt3 = i22 | (cCharAt8 << i23);
                                i20 = i24;
                            }
                            i21 = (iCharAt3 / 32) + i16 + i16;
                            obj = objArr[i21];
                            str = str;
                            if (obj instanceof Field) {
                                fieldS = (Field) obj;
                            } else {
                                fieldS = s(cls, (String) obj);
                                objArr[i21] = fieldS;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS);
                            i19 = iCharAt3 % 32;
                            i17 = i97;
                            i15 = i20;
                        }
                    } else {
                        i18 = i76;
                    }
                    i19 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                i76 = i76;
                i17 = i78;
                i2 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS4);
                if ((iCharAt11 & 4096) != 0) {
                    i18 = i76;
                    if (i18 <= 17) {
                        i20 = i15 + 1;
                        iCharAt3 = str.charAt(i15);
                        int i98 = i17;
                        if (iCharAt3 >= 55296) {
                            i22 = iCharAt3 & 8191;
                            i23 = 13;
                            while (true) {
                                i24 = i20 + 1;
                                cCharAt8 = str.charAt(i20);
                                if (cCharAt8 < 55296) {
                                    break;
                                    break;
                                }
                                i22 |= (cCharAt8 & 8191) << i23;
                                i23 += 13;
                                i20 = i24;
                            }
                            iCharAt3 = i22 | (cCharAt8 << i23);
                            i20 = i24;
                        }
                        i21 = (iCharAt3 / 32) + i16 + i16;
                        obj = objArr[i21];
                        str = str;
                        if (obj instanceof Field) {
                            fieldS = (Field) obj;
                        } else {
                            fieldS = s(cls, (String) obj);
                            objArr[i21] = fieldS;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS);
                        i19 = iCharAt3 % 32;
                        i17 = i98;
                        i15 = i20;
                    }
                } else {
                    i18 = i76;
                }
                i19 = 0;
                iObjectFieldOffset2 = 1048575;
            }
            int i99 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i100 = i67 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i99] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i17 != 0 ? Integer.MIN_VALUE : 0) | (i18 << 20) | iObjectFieldOffset;
            i67 += 3;
            iArr3[i100] = (i19 << 20) | iObjectFieldOffset2;
            i37 = i15;
            length = i77;
            unsafe = unsafe2;
            str = str;
            i35 = i16;
            c = 55296;
        }
        return new u78(iArr3, objArr2, i3, i4, y78Var.a, iArr2, i5, i62, g68Var);
    }

    public static Field s(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            hi0.w(sb, "Field ", str, " for ", name);
            e83.p(kq5.q(sb, " not found. Known fields are ", string), e);
            return null;
        }
    }

    public final void A(Object obj, int i, int i2, h68 h68Var) {
        l.putObject(obj, D(i2) & 1048575, h68Var);
        q(i, obj, i2);
    }

    public final Object B(int i, Object obj, Object obj2, Object obj3) {
        h48 h48VarW;
        int i2 = this.a[i];
        Object objF = p88.f(D(i) & 1048575, obj);
        if (objF == null || (h48VarW = w(i)) == null) {
            return obj2;
        }
        int i3 = i / 3;
        gh5 gh5Var = ((n78) this.b[i3 + i3]).a;
        s88 s88Var = (s88) gh5Var.X;
        s88 s88Var2 = (s88) gh5Var.V;
        Iterator it = ((o78) objF).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!h48VarW.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = cn2.A(obj3);
                }
                int iE = v68.e(s88Var, 2, entry.getValue()) + v68.e(s88Var2, 1, entry.getKey());
                m68 m68Var = l68.V;
                byte[] bArr = new byte[iE];
                vp vpVar = new vp(bArr, 0, iE);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    v68.d(vpVar, s88Var2, 1, key);
                    v68.d(vpVar, s88Var, 2, value);
                    vpVar.q();
                    ((f88) obj2).c((i2 << 3) | 2, new m68(bArr));
                    it.remove();
                } catch (IOException e) {
                    e83.r(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final void C(int i, vz vzVar, Object obj) {
        s68 s68Var = (s68) vzVar.e;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            vzVar.q0(2);
            p88.g(j, obj, s68Var.s());
        } else if (!this.g) {
            p88.g(j, obj, vzVar.y0());
        } else {
            vzVar.q0(2);
            p88.g(j, obj, s68Var.r());
        }
    }

    public final int D(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.z78
    public final boolean a(f78 f78Var, f78 f78Var2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iD = D(i);
                int i2 = (iD >>> 20) & 255;
                if (i2 <= 50 || i2 >= 69) {
                    long j = iD & 1048575;
                    switch (i2) {
                        case 0:
                            if (l(f78Var, f78Var2, i)) {
                                o88 o88Var = p88.c;
                                if (Double.doubleToLongBits(o88Var.i(j, f78Var)) != Double.doubleToLongBits(o88Var.i(j, f78Var2))) {
                                }
                            }
                            break;
                        case 1:
                            if (l(f78Var, f78Var2, i)) {
                                o88 o88Var2 = p88.c;
                                if (Float.floatToIntBits(o88Var2.e(j, f78Var)) != Float.floatToIntBits(o88Var2.e(j, f78Var2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!l(f78Var, f78Var2, i) || p88.d(j, f78Var) != p88.d(j, f78Var2)) {
                            }
                            break;
                        case 3:
                            if (!l(f78Var, f78Var2, i) || p88.d(j, f78Var) != p88.d(j, f78Var2)) {
                            }
                            break;
                        case 4:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 5:
                            if (!l(f78Var, f78Var2, i) || p88.d(j, f78Var) != p88.d(j, f78Var2)) {
                            }
                            break;
                        case 6:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 7:
                            if (l(f78Var, f78Var2, i)) {
                                o88 o88Var3 = p88.c;
                                if (o88Var3.b(j, f78Var) != o88Var3.b(j, f78Var2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!l(f78Var, f78Var2, i) || !kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2))) {
                            }
                            break;
                        case 9:
                            if (!l(f78Var, f78Var2, i) || !kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2))) {
                            }
                            break;
                        case 10:
                            if (!l(f78Var, f78Var2, i) || !kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2))) {
                            }
                            break;
                        case 11:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 12:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 13:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 14:
                            if (!l(f78Var, f78Var2, i) || p88.d(j, f78Var) != p88.d(j, f78Var2)) {
                            }
                            break;
                        case 15:
                            if (!l(f78Var, f78Var2, i) || p88.b(j, f78Var) != p88.b(j, f78Var2)) {
                            }
                            break;
                        case 16:
                            if (!l(f78Var, f78Var2, i) || p88.d(j, f78Var) != p88.d(j, f78Var2)) {
                            }
                            break;
                        case 17:
                            if (!l(f78Var, f78Var2, i) || !kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2))) {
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
                            zE = kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2));
                            if (zE) {
                            }
                            break;
                        case 50:
                            zE = kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2));
                            if (zE) {
                            }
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
                            if (p88.b(j2, f78Var) == p88.b(j2, f78Var2) && kx9.E(p88.f(j, f78Var), p88.f(j, f78Var2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i += 3;
            } else {
                int i3 = this.j;
                while (true) {
                    int[] iArr2 = this.h;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j3 = iArr[i4 + 2] & 1048575;
                        if (p88.b(j3, f78Var) != p88.b(j3, f78Var2)) {
                            return false;
                        }
                        if (!p(0, f78Var, i4)) {
                            long jD = D(i4) & 1048575;
                            if (!kx9.E(p88.f(jD, f78Var), p88.f(jD, f78Var2))) {
                            }
                        }
                        i3++;
                    } else if (f78Var.zzc.equals(f78Var2.zzc)) {
                        if (this.f) {
                            return ((b78) f78Var).zzb.equals(((b78) f78Var2).zzb);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.z78
    public final int b(f78 f78Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int iHashCode = 0;
        for (int i5 = 0; i5 < this.a.length; i5 += 3) {
            int iD = D(i5);
            int i6 = (iD >>> 20) & 255;
            if (i6 <= 50 || i6 >= 69) {
                long j = iD & 1048575;
                int iHashCode2 = 37;
                switch (i6) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(p88.c.i(j, f78Var));
                        byte[] bArr = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 1:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(p88.c.e(j, f78Var));
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = p88.d(j, f78Var);
                        byte[] bArr2 = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = p88.d(j, f78Var);
                        byte[] bArr3 = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 4:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = p88.d(j, f78Var);
                        byte[] bArr4 = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 6:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        boolean zB = p88.c.b(j, f78Var);
                        byte[] bArr5 = i78.a;
                        i3 = zB ? 1231 : 1237;
                        iHashCode = i + i3;
                        break;
                    case 8:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = ((String) p88.f(j, f78Var)).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 9:
                        i4 = iHashCode * 53;
                        Object objF = p88.f(j, f78Var);
                        if (objF != null) {
                            iHashCode2 = objF.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
                        break;
                    case 10:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.f(j, f78Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 11:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 12:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 13:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = p88.d(j, f78Var);
                        byte[] bArr6 = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 15:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.b(j, f78Var);
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = p88.d(j, f78Var);
                        byte[] bArr7 = i78.a;
                        i3 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + i3;
                        break;
                    case 17:
                        i4 = iHashCode * 53;
                        Object objF2 = p88.f(j, f78Var);
                        if (objF2 != null) {
                            iHashCode2 = objF2.hashCode();
                        }
                        iHashCode = i4 + iHashCode2;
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
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.f(j, f78Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                    case 50:
                        i2 = iHashCode * 53;
                        iFloatToIntBits = p88.f(j, f78Var).hashCode();
                        iHashCode = i2 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.j;
        while (true) {
            int[] iArr = this.h;
            if (i7 >= iArr.length) {
                int iHashCode3 = f78Var.zzc.hashCode() + (iHashCode * 53);
                if (this.f) {
                    return ((b78) f78Var).zzb.a.hashCode() + (iHashCode3 * 53);
                }
                return iHashCode3;
            }
            int i8 = iArr[i7];
            if (!p(0, f78Var, i8)) {
                iHashCode = p88.f(D(i8) & 1048575, f78Var).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
    }

    @Override // defpackage.z78
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            z78 z78VarA = null;
            if (i5 >= this.i) {
                if (this.f) {
                    c88 c88Var = ((b78) obj).zzb.a;
                    c88Var.c();
                    if (c88Var.V > 0) {
                        c88Var.a();
                        throw null;
                    }
                }
                return true;
            }
            int i7 = this.h[i5];
            int iD = D(i7);
            int[] iArr = this.a;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i4 = l.getInt(obj, i9);
                }
                i = i4;
                i6 = i9;
            } else {
                i = i4;
            }
            if ((268435456 & iD) != 0) {
                i2 = i7;
                i3 = i6;
                if (m(obj, i2, i3, i, i10)) {
                }
                return false;
            }
            i2 = i7;
            i3 = i6;
            int i11 = (iD >>> 20) & 255;
            if (i11 == 9 || i11 == 17) {
                if (m(obj, i2, i3, i, i10) && !v(i2).c(p88.f(iD & 1048575, obj))) {
                    return false;
                }
                i5++;
                i6 = i3;
                i4 = i;
            } else {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (p(iArr[i2], obj, i2) && !v(i2).c(p88.f(iD & 1048575, obj))) {
                            return false;
                        }
                        i5++;
                        i6 = i3;
                        i4 = i;
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            o78 o78Var = (o78) p88.f(iD & 1048575, obj);
                            if (o78Var.isEmpty()) {
                                continue;
                            } else {
                                int i12 = i2 / 3;
                                if (((s88) ((n78) this.b[i12 + i12]).a.X).U == t88.c0) {
                                    for (Object obj2 : o78Var.values()) {
                                        if (z78VarA == null) {
                                            z78VarA = w78.b.a(((f78) obj2).getClass());
                                        }
                                        if (!z78VarA.c(obj2)) {
                                            return false;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        i5++;
                        i6 = i3;
                        i4 = i;
                    }
                }
                List list = (List) p88.f(iD & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    z78 z78VarV = v(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!z78VarV.c(list.get(i13))) {
                            return false;
                        }
                    }
                }
                i5++;
                i6 = i3;
                i4 = i;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    @Override // defpackage.z78
    public final void d(Object obj, Object obj2) {
        Object obj3;
        if (!i(obj)) {
            ev2.o("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                Object obj4 = obj;
                kx9.d(obj4, obj2);
                if (this.f) {
                    kx9.c(obj4, obj2);
                    return;
                }
                return;
            }
            int iD = D(i);
            int i2 = iArr[i];
            long j = 1048575 & iD;
            switch ((iD >>> 20) & 255) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        o88 o88Var = p88.c;
                        obj3 = obj;
                        o88Var.k(obj3, j, o88Var.i(j, obj2));
                        o(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        o88 o88Var2 = p88.c;
                        o88Var2.h(obj, j, o88Var2.e(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        p88.e(obj, j, p88.d(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        p88.e(obj, j, p88.d(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        p88.e(obj, j, p88.d(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        o88 o88Var3 = p88.c;
                        o88Var3.d(obj, j, o88Var3.b(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        p88.g(j, obj, p88.f(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        p88.g(j, obj, p88.f(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        p88.e(obj, j, p88.d(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        p88.c(p88.b(j, obj2), j, obj);
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        p88.e(obj, j, p88.d(j, obj2));
                        o(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    t(i, obj, obj2);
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
                    h78 h78VarF = (h78) p88.f(j, obj);
                    h78 h78Var = (h78) p88.f(j, obj2);
                    int size = h78VarF.size();
                    int size2 = h78Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((i68) h78VarF).U) {
                            h78VarF = h78VarF.f(size2 + size);
                        }
                        h78VarF.addAll(h78Var);
                    }
                    if (size > 0) {
                        h78Var = h78VarF;
                    }
                    p88.g(j, obj, h78Var);
                    obj3 = obj;
                    break;
                case 50:
                    p88.g(j, obj, i69.d(p88.f(j, obj), p88.f(j, obj2)));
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
                    if (p(i2, obj2, i)) {
                        p88.g(j, obj, p88.f(j, obj2));
                        q(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    u(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (p(i2, obj2, i)) {
                        p88.g(j, obj, p88.f(j, obj2));
                        q(i2, obj, i);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    u(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:149:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:152:0x05b5 A[LOOP:6: B:151:0x05b3->B:152:0x05b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.z78
    public final void e(Object obj, vz vzVar, u68 u68Var) {
        int i;
        s68 s68Var = (s68) vzVar.e;
        int[] iArr = this.h;
        int i2 = this.j;
        int i3 = this.i;
        u68Var.getClass();
        if (!i(obj)) {
            ev2.o("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        Object objB = null;
        while (true) {
            try {
                int iW0 = vzVar.w0();
                if (iW0 < this.c || iW0 > this.d) {
                    i = -1;
                } else {
                    int[] iArr2 = this.a;
                    int length = (iArr2.length / 3) - 1;
                    int i4 = 0;
                    while (true) {
                        if (i4 > length) {
                            i = -1;
                        } else {
                            int i5 = (length + i4) >>> 1;
                            int i6 = i5 * 3;
                            int i7 = iArr2[i6];
                            if (iW0 == i7) {
                                i = i6;
                            } else if (iW0 < i7) {
                                length = i5 - 1;
                            } else {
                                i4 = i5 + 1;
                            }
                        }
                    }
                }
                if (i >= 0) {
                    int iD = D(i);
                    switch ((iD >>> 20) & 255) {
                        case 0:
                            vzVar.q0(1);
                            p88.c.k(obj, iD & 1048575, s68Var.j());
                            o(i, obj);
                            continue;
                        case 1:
                            vzVar.q0(5);
                            p88.c.h(obj, iD & 1048575, s68Var.k());
                            o(i, obj);
                            continue;
                        case 2:
                            vzVar.q0(0);
                            p88.e(obj, iD & 1048575, s68Var.m());
                            o(i, obj);
                            continue;
                        case 3:
                            vzVar.q0(0);
                            p88.e(obj, iD & 1048575, s68Var.l());
                            o(i, obj);
                            continue;
                        case 4:
                            vzVar.q0(0);
                            p88.c(s68Var.n(), iD & 1048575, obj);
                            o(i, obj);
                            continue;
                        case 5:
                            vzVar.q0(1);
                            p88.e(obj, iD & 1048575, s68Var.o());
                            o(i, obj);
                            continue;
                        case 6:
                            vzVar.q0(5);
                            p88.c(s68Var.p(), iD & 1048575, obj);
                            o(i, obj);
                            continue;
                        case 7:
                            vzVar.q0(0);
                            p88.c.d(obj, iD & 1048575, s68Var.q());
                            o(i, obj);
                            continue;
                        case 8:
                            C(iD, vzVar, obj);
                            o(i, obj);
                            continue;
                        case 9:
                            h68 h68Var = (h68) x(i, obj);
                            z78 z78VarV = v(i);
                            vzVar.q0(2);
                            vzVar.r0(h68Var, z78VarV, u68Var);
                            y(obj, i, h68Var);
                            continue;
                        case 10:
                            p88.g(iD & 1048575, obj, vzVar.y0());
                            o(i, obj);
                            continue;
                        case 11:
                            vzVar.q0(0);
                            p88.c(s68Var.u(), iD & 1048575, obj);
                            o(i, obj);
                            continue;
                        case 12:
                            vzVar.q0(0);
                            int iV = s68Var.v();
                            h48 h48VarW = w(i);
                            if (h48VarW == null || h48VarW.a(iV)) {
                                p88.c(iV, iD & 1048575, obj);
                                o(i, obj);
                                continue;
                            } else {
                                objB = kx9.f(iW0, obj, objB, iV);
                            }
                            break;
                        case 13:
                            vzVar.q0(5);
                            p88.c(s68Var.w(), iD & 1048575, obj);
                            o(i, obj);
                            continue;
                        case 14:
                            vzVar.q0(1);
                            p88.e(obj, iD & 1048575, s68Var.x());
                            o(i, obj);
                            continue;
                        case 15:
                            vzVar.q0(0);
                            p88.c(s68Var.y(), iD & 1048575, obj);
                            o(i, obj);
                            continue;
                        case 16:
                            vzVar.q0(0);
                            p88.e(obj, iD & 1048575, s68Var.z());
                            o(i, obj);
                            continue;
                        case 17:
                            h68 h68Var2 = (h68) x(i, obj);
                            z78 z78VarV2 = v(i);
                            vzVar.q0(3);
                            vzVar.s0(h68Var2, z78VarV2, u68Var);
                            y(obj, i, h68Var2);
                            continue;
                        case 18:
                            vzVar.z0(g69.g(iD & 1048575, obj));
                            continue;
                        case 19:
                            vzVar.A0(g69.g(iD & 1048575, obj));
                            continue;
                        case 20:
                            vzVar.a0(g69.g(iD & 1048575, obj));
                            continue;
                        case 21:
                            vzVar.Z(g69.g(iD & 1048575, obj));
                            continue;
                        case 22:
                            vzVar.b0(g69.g(iD & 1048575, obj));
                            continue;
                        case 23:
                            vzVar.c0(g69.g(iD & 1048575, obj));
                            continue;
                        case 24:
                            vzVar.d0(g69.g(iD & 1048575, obj));
                            continue;
                        case 25:
                            vzVar.e0(g69.g(iD & 1048575, obj));
                            continue;
                        case 26:
                            if ((536870912 & iD) != 0) {
                                vzVar.f0(g69.g(iD & 1048575, obj), true);
                            } else {
                                vzVar.f0(g69.g(iD & 1048575, obj), false);
                                continue;
                            }
                            break;
                        case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                            vzVar.g0(g69.g(iD & 1048575, obj), v(i), u68Var);
                            continue;
                        case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                            vzVar.i0(g69.g(iD & 1048575, obj));
                            continue;
                        case 29:
                            vzVar.j0(g69.g(iD & 1048575, obj));
                            continue;
                        case 30:
                            h78 h78VarG = g69.g(iD & 1048575, obj);
                            vzVar.k0(h78VarG);
                            objB = kx9.e(obj, iW0, h78VarG, w(i), objB);
                            continue;
                        case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                            vzVar.l0(g69.g(iD & 1048575, obj));
                            continue;
                        case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                            vzVar.m0(g69.g(iD & 1048575, obj));
                            continue;
                        case 33:
                            vzVar.n0(g69.g(iD & 1048575, obj));
                            continue;
                        case 34:
                            vzVar.o0(g69.g(iD & 1048575, obj));
                            continue;
                        case 35:
                            vzVar.z0(g69.g(iD & 1048575, obj));
                            continue;
                        case 36:
                            vzVar.A0(g69.g(iD & 1048575, obj));
                            continue;
                        case 37:
                            vzVar.a0(g69.g(iD & 1048575, obj));
                            continue;
                        case 38:
                            vzVar.Z(g69.g(iD & 1048575, obj));
                            continue;
                        case 39:
                            vzVar.b0(g69.g(iD & 1048575, obj));
                            continue;
                        case 40:
                            vzVar.c0(g69.g(iD & 1048575, obj));
                            continue;
                        case 41:
                            vzVar.d0(g69.g(iD & 1048575, obj));
                            continue;
                        case 42:
                            vzVar.e0(g69.g(iD & 1048575, obj));
                            continue;
                        case 43:
                            vzVar.j0(g69.g(iD & 1048575, obj));
                            continue;
                        case 44:
                            h78 h78VarG2 = g69.g(iD & 1048575, obj);
                            vzVar.k0(h78VarG2);
                            objB = kx9.e(obj, iW0, h78VarG2, w(i), objB);
                            continue;
                        case 45:
                            vzVar.l0(g69.g(iD & 1048575, obj));
                            continue;
                        case 46:
                            vzVar.m0(g69.g(iD & 1048575, obj));
                            continue;
                        case 47:
                            vzVar.n0(g69.g(iD & 1048575, obj));
                            continue;
                        case 48:
                            vzVar.o0(g69.g(iD & 1048575, obj));
                            continue;
                        case 49:
                            vzVar.h0(g69.g(iD & 1048575, obj), v(i), u68Var);
                            continue;
                        case 50:
                            int i8 = i / 3;
                            Object obj2 = this.b[i8 + i8];
                            long jD = D(i) & 1048575;
                            Object objF = p88.f(jD, obj);
                            if (objF == null) {
                                objF = o78.V.a();
                                p88.g(jD, obj, objF);
                            } else if (!((o78) objF).b()) {
                                Object objA = o78.V.a();
                                i69.d(objA, objF);
                                p88.g(jD, obj, objA);
                                objF = objA;
                            }
                            vzVar.p0((o78) objF, ((n78) obj2).a(), u68Var);
                            continue;
                        case 51:
                            vzVar.q0(1);
                            p88.g(iD & 1048575, obj, Double.valueOf(s68Var.j()));
                            q(iW0, obj, i);
                            continue;
                        case 52:
                            vzVar.q0(5);
                            p88.g(iD & 1048575, obj, Float.valueOf(s68Var.k()));
                            q(iW0, obj, i);
                            continue;
                        case 53:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Long.valueOf(s68Var.m()));
                            q(iW0, obj, i);
                            continue;
                        case 54:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Long.valueOf(s68Var.l()));
                            q(iW0, obj, i);
                            continue;
                        case 55:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Integer.valueOf(s68Var.n()));
                            q(iW0, obj, i);
                            continue;
                        case 56:
                            vzVar.q0(1);
                            p88.g(iD & 1048575, obj, Long.valueOf(s68Var.o()));
                            q(iW0, obj, i);
                            continue;
                        case 57:
                            vzVar.q0(5);
                            p88.g(iD & 1048575, obj, Integer.valueOf(s68Var.p()));
                            q(iW0, obj, i);
                            continue;
                        case 58:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Boolean.valueOf(s68Var.q()));
                            q(iW0, obj, i);
                            continue;
                        case 59:
                            C(iD, vzVar, obj);
                            q(iW0, obj, i);
                            continue;
                        case 60:
                            h68 h68Var3 = (h68) z(iW0, obj, i);
                            z78 z78VarV3 = v(i);
                            vzVar.q0(2);
                            vzVar.r0(h68Var3, z78VarV3, u68Var);
                            A(obj, iW0, i, h68Var3);
                            continue;
                        case 61:
                            p88.g(iD & 1048575, obj, vzVar.y0());
                            q(iW0, obj, i);
                            continue;
                        case 62:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Integer.valueOf(s68Var.u()));
                            q(iW0, obj, i);
                            continue;
                        case 63:
                            vzVar.q0(0);
                            int iV2 = s68Var.v();
                            h48 h48VarW2 = w(i);
                            if (h48VarW2 == null || h48VarW2.a(iV2)) {
                                p88.g(iD & 1048575, obj, Integer.valueOf(iV2));
                                q(iW0, obj, i);
                                continue;
                            } else {
                                objB = kx9.f(iW0, obj, objB, iV2);
                            }
                            break;
                        case 64:
                            vzVar.q0(5);
                            p88.g(iD & 1048575, obj, Integer.valueOf(s68Var.w()));
                            q(iW0, obj, i);
                            continue;
                        case 65:
                            vzVar.q0(1);
                            p88.g(iD & 1048575, obj, Long.valueOf(s68Var.x()));
                            q(iW0, obj, i);
                            continue;
                        case 66:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Integer.valueOf(s68Var.y()));
                            q(iW0, obj, i);
                            continue;
                        case 67:
                            vzVar.q0(0);
                            p88.g(iD & 1048575, obj, Long.valueOf(s68Var.z()));
                            q(iW0, obj, i);
                            continue;
                        case 68:
                            h68 h68Var4 = (h68) z(iW0, obj, i);
                            z78 z78VarV4 = v(i);
                            vzVar.q0(3);
                            vzVar.s0(h68Var4, z78VarV4, u68Var);
                            A(obj, iW0, i, h68Var4);
                            continue;
                        default:
                            if (objB == null) {
                                try {
                                    objB = cn2.A(obj);
                                } catch (k78 unused) {
                                    if (objB == null) {
                                        objB = cn2.A(obj);
                                    }
                                    if (!cn2.z(0, vzVar, objB)) {
                                        while (i3 < i2) {
                                            objB = B(iArr[i3], obj, objB, obj);
                                            i3++;
                                        }
                                        if (objB != null) {
                                            ((f78) obj).zzc = (f88) objB;
                                        }
                                    }
                                }
                            }
                            if (!cn2.z(0, vzVar, objB)) {
                                while (i3 < i2) {
                                    objB = B(iArr[i3], obj, objB, obj);
                                    i3++;
                                }
                            }
                            break;
                    }
                    while (i3 < i2) {
                        objB = B(iArr[i3], obj, objB, obj);
                        i3++;
                    }
                    if (objB != null) {
                        ((f78) obj).zzc = (f88) objB;
                    }
                    throw th;
                }
                if (iW0 == Integer.MAX_VALUE) {
                    while (i3 < i2) {
                        objB = B(iArr[i3], obj, objB, obj);
                        i3++;
                    }
                } else {
                    if (this.f) {
                        if (u68Var.a.get(new t68(this.e, iW0)) != null) {
                            throw new ClassCastException();
                        }
                    }
                    if (objB == null) {
                        objB = cn2.A(obj);
                    }
                    if (!cn2.z(0, vzVar, objB)) {
                        while (i3 < i2) {
                            objB = B(iArr[i3], obj, objB, obj);
                            i3++;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i3 < i2) {
                    objB = B(iArr[i3], obj, objB, obj);
                    i3++;
                }
                if (objB != null) {
                    ((f78) obj).zzc = (f88) objB;
                }
                throw th;
            }
        }
        if (objB != null) {
            ((f78) obj).zzc = (f88) objB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087 A[SYNTHETIC] */
    @Override // defpackage.z78
    public final void f(Object obj) {
        if (!i(obj)) {
            return;
        }
        if (obj instanceof f78) {
            f78 f78Var = (f78) obj;
            f78Var.m(Integer.MAX_VALUE);
            f78Var.zza = 0;
            f78Var.k();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                f88 f88Var = ((f78) obj).zzc;
                if (f88Var.e) {
                    f88Var.e = false;
                }
                if (this.f) {
                    ((b78) obj).zzb.a();
                    return;
                }
                return;
            }
            int iD = D(i);
            int i2 = 1048575 & iD;
            int i3 = (iD >>> 20) & 255;
            long j = i2;
            if (i3 != 9) {
                if (i3 != 60 && i3 != 68) {
                    switch (i3) {
                        case 17:
                            if (n(i, obj)) {
                                v(i).f(l.getObject(obj, j));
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
                            i68 i68Var = (i68) ((h78) p88.f(j, obj));
                            if (i68Var.U) {
                                i68Var.U = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = l;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((o78) object).U = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (p(iArr[i], obj, i)) {
                    v(i).f(l.getObject(obj, j));
                }
            } else if (n(i, obj)) {
                v(i).f(l.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0443 A[PHI: r18
      0x0443: PHI (r18v19 int) = (r18v3 int), (r18v4 int), (r18v7 int), (r18v10 int), (r18v11 int), (r18v12 int), (r18v16 int), (r18v20 int) binds: [B:200:0x05e9, B:196:0x05d1, B:190:0x0592, B:165:0x04c4, B:161:0x04ae, B:157:0x0498, B:150:0x0466, B:144:0x0441] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x06c8, code lost:
    
        if (r0.m(r1, r2, r3, r4, r5) != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x06ca, code lost:
    
        r0 = r12 << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x07aa, code lost:
    
        if (r0.m(r1, r2, r3, r4, r5) != false) goto L232;
     */
    @Override // defpackage.z78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(defpackage.f78 r20) {
        /*
            Method dump skipped, instruction units count: 2268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u78.g(f78):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.z78
    public final void h(Object obj, th7 th7Var) throws ae1 {
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        u78 u78Var = this;
        vp vpVar = (vp) th7Var.V;
        Map.Entry entry = null;
        if (u78Var.f) {
            v68 v68Var = ((b78) obj).zzb;
            if (!v68Var.a.isEmpty()) {
                entry = (Map.Entry) v68Var.c().next();
            }
        }
        Map.Entry entry2 = entry;
        Unsafe unsafe = l;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = u78Var.a;
            if (i6 >= iArr.length) {
                if (entry2 == null) {
                    ((f78) obj).zzc.a(th7Var);
                    return;
                } else {
                    entry2.getKey().getClass();
                    e83.s();
                    return;
                }
            }
            int iD = u78Var.D(i6);
            int i8 = iArr[i6];
            int i9 = (iD >>> 20) & 255;
            if (i9 <= 17) {
                int i10 = iArr[i6 + 2];
                z = true;
                int i11 = i10 & i4;
                if (i11 != i5) {
                    i7 = i11 == i4 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                z = true;
                i = 0;
            }
            if (entry2 != null) {
                entry2.getKey().getClass();
                e83.s();
                return;
            }
            long j = iD & i4;
            switch (i9) {
                case 0:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.z(i8, Double.doubleToRawLongBits(p88.c.i(j, obj)));
                    }
                    break;
                case 1:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.x(i8, Float.floatToRawIntBits(p88.c.e(j, obj)));
                    }
                    break;
                case 2:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.y(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.y(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.u(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.z(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.x(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        boolean zB = p88.c.b(j, obj);
                        vpVar.I(i8 << 3);
                        vpVar.G(zB ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            vpVar.I((i8 << 3) | 2);
                            vpVar.S((String) object);
                        } else {
                            l68 l68Var = (l68) object;
                            vpVar.I((i8 << 3) | 2);
                            vpVar.I(l68Var.b());
                            l68Var.h(vpVar);
                        }
                    }
                    break;
                case 9:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        th7Var.m(i8, unsafe.getObject(obj, j), u78Var.v(i6));
                    }
                    break;
                case 10:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        l68 l68Var2 = (l68) unsafe.getObject(obj, j);
                        vpVar.I((i8 << 3) | 2);
                        vpVar.I(l68Var2.b());
                        l68Var2.h(vpVar);
                    }
                    break;
                case 11:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.w(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.u(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.x(i8, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        vpVar.z(i8, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        int i12 = unsafe.getInt(obj, j);
                        vpVar.w(i8, (i12 >> 31) ^ (i12 + i12));
                    }
                    break;
                case 16:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        vpVar.y(i8, (j2 >> 63) ^ (j2 + j2));
                    }
                    break;
                case 17:
                    if (u78Var.m(obj, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        vpVar.t(i8, 3);
                        u78Var.v(i6).h((h68) object2, th7Var);
                        vpVar.t(i8, 4);
                    }
                    break;
                case 18:
                    i5 = i5;
                    i7 = i7;
                    kx9.g(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 19:
                    i5 = i5;
                    i7 = i7;
                    kx9.h(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 20:
                    i5 = i5;
                    i7 = i7;
                    kx9.i(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 21:
                    i5 = i5;
                    i7 = i7;
                    kx9.j(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 22:
                    i5 = i5;
                    i7 = i7;
                    kx9.n(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 23:
                    i5 = i5;
                    i7 = i7;
                    kx9.l(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 24:
                    i5 = i5;
                    i7 = i7;
                    kx9.q(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 25:
                    i5 = i5;
                    i7 = i7;
                    kx9.t(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 26:
                    i2 = i5;
                    i3 = i7;
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    if (list != null && !list.isEmpty()) {
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            String str = (String) list.get(i14);
                            vpVar.I((i13 << 3) | 2);
                            vpVar.S(str);
                        }
                    }
                    i5 = i2;
                    i7 = i3;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    i2 = i5;
                    i3 = i7;
                    int i15 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    z78 z78VarV = u78Var.v(i6);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            th7Var.m(i15, list2.get(i16), z78VarV);
                        }
                    }
                    i5 = i2;
                    i7 = i3;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    i2 = i5;
                    i3 = i7;
                    int i17 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            l68 l68Var3 = (l68) list3.get(i18);
                            vpVar.I((i17 << 3) | 2);
                            vpVar.I(l68Var3.b());
                            l68Var3.h(vpVar);
                        }
                    }
                    i5 = i2;
                    i7 = i3;
                    break;
                case 29:
                    z2 = false;
                    kx9.o(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 30:
                    z2 = false;
                    kx9.s(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    z2 = false;
                    kx9.r(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    z2 = false;
                    kx9.m(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 33:
                    z2 = false;
                    kx9.p(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 34:
                    z2 = false;
                    kx9.k(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, false);
                    i5 = i5;
                    i7 = i7;
                    break;
                case 35:
                    i2 = i5;
                    i3 = i7;
                    kx9.g(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 36:
                    i2 = i5;
                    i3 = i7;
                    kx9.h(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 37:
                    i2 = i5;
                    i3 = i7;
                    kx9.i(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 38:
                    i2 = i5;
                    i3 = i7;
                    kx9.j(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 39:
                    i2 = i5;
                    i3 = i7;
                    kx9.n(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 40:
                    i2 = i5;
                    i3 = i7;
                    kx9.l(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 41:
                    i2 = i5;
                    i3 = i7;
                    kx9.q(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 42:
                    i2 = i5;
                    i3 = i7;
                    kx9.t(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 43:
                    i2 = i5;
                    i3 = i7;
                    kx9.o(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 44:
                    i2 = i5;
                    i3 = i7;
                    kx9.s(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 45:
                    i2 = i5;
                    i3 = i7;
                    kx9.r(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 46:
                    i2 = i5;
                    i3 = i7;
                    kx9.m(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 47:
                    i2 = i5;
                    i3 = i7;
                    kx9.p(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, z);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 48:
                    i2 = i5;
                    i3 = i7;
                    kx9.k(iArr[i6], (List) unsafe.getObject(obj, j), th7Var, true);
                    i5 = i2;
                    i7 = i3;
                    break;
                case 49:
                    i2 = i5;
                    i3 = i7;
                    int i19 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    z78 z78VarV2 = u78Var.v(i6);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            h68 h68Var = (h68) list4.get(i20);
                            vpVar.t(i19, 3);
                            z78VarV2.h(h68Var, th7Var);
                            vpVar.t(i19, 4);
                        }
                    }
                    i5 = i2;
                    i7 = i3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        int i21 = i6 / 3;
                        gh5 gh5Var = ((n78) u78Var.b[i21 + i21]).a;
                        s88 s88Var = (s88) gh5Var.X;
                        s88 s88Var2 = (s88) gh5Var.V;
                        for (Map.Entry entry3 : ((o78) object3).entrySet()) {
                            vpVar.t(i8, 2);
                            int i22 = i5;
                            int i23 = i7;
                            boolean z3 = z;
                            vpVar.I(v68.e(s88Var, 2, entry3.getValue()) + v68.e(s88Var2, z3 ? 1 : 0, entry3.getKey()));
                            Object key = entry3.getKey();
                            Object value = entry3.getValue();
                            v68.d(vpVar, s88Var2, z3 ? 1 : 0, key);
                            v68.d(vpVar, s88Var, 2, value);
                            i5 = i22;
                            i7 = i23;
                            z = true;
                        }
                    }
                    break;
                case 51:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.z(i8, Double.doubleToRawLongBits(((Double) p88.f(j, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.x(i8, Float.floatToRawIntBits(((Float) p88.f(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.y(i8, k(j, obj));
                    }
                    break;
                case 54:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.y(i8, k(j, obj));
                    }
                    break;
                case 55:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.u(i8, j(j, obj));
                    }
                    break;
                case 56:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.z(i8, k(j, obj));
                    }
                    break;
                case 57:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.x(i8, j(j, obj));
                    }
                    break;
                case 58:
                    if (u78Var.p(i8, obj, i6)) {
                        boolean zBooleanValue = ((Boolean) p88.f(j, obj)).booleanValue();
                        vpVar.I(i8 << 3);
                        vpVar.G(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (u78Var.p(i8, obj, i6)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            vpVar.I((i8 << 3) | 2);
                            vpVar.S((String) object4);
                        } else {
                            l68 l68Var4 = (l68) object4;
                            vpVar.I((i8 << 3) | 2);
                            vpVar.I(l68Var4.b());
                            l68Var4.h(vpVar);
                        }
                    }
                    break;
                case 60:
                    if (u78Var.p(i8, obj, i6)) {
                        th7Var.m(i8, unsafe.getObject(obj, j), u78Var.v(i6));
                    }
                    break;
                case 61:
                    if (u78Var.p(i8, obj, i6)) {
                        l68 l68Var5 = (l68) unsafe.getObject(obj, j);
                        vpVar.I((i8 << 3) | 2);
                        vpVar.I(l68Var5.b());
                        l68Var5.h(vpVar);
                    }
                    break;
                case 62:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.w(i8, j(j, obj));
                    }
                    break;
                case 63:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.u(i8, j(j, obj));
                    }
                    break;
                case 64:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.x(i8, j(j, obj));
                    }
                    break;
                case 65:
                    if (u78Var.p(i8, obj, i6)) {
                        vpVar.z(i8, k(j, obj));
                    }
                    break;
                case 66:
                    if (u78Var.p(i8, obj, i6)) {
                        int iJ = j(j, obj);
                        vpVar.w(i8, (iJ >> 31) ^ (iJ + iJ));
                    }
                    break;
                case 67:
                    if (u78Var.p(i8, obj, i6)) {
                        long jK = k(j, obj);
                        vpVar.y(i8, (jK >> 63) ^ (jK + jK));
                    }
                    break;
                case 68:
                    if (u78Var.p(i8, obj, i6)) {
                        Object object5 = unsafe.getObject(obj, j);
                        vpVar.t(i8, 3);
                        u78Var.v(i6).h((h68) object5, th7Var);
                        vpVar.t(i8, 4);
                    }
                    break;
                default:
                    break;
            }
            i6 += 3;
            i4 = 1048575;
            u78Var = this;
        }
    }

    public final boolean l(f78 f78Var, f78 f78Var2, int i) {
        return n(i, f78Var) == n(i, f78Var2);
    }

    public final boolean m(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & p88.b(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iD = D(i);
        long j2 = iD & 1048575;
        switch ((iD >>> 20) & 255) {
            case 0:
                if (Double.doubleToRawLongBits(p88.c.i(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(p88.c.e(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (p88.d(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (p88.d(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (p88.d(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return p88.c.b(j2, obj);
            case 8:
                Object objF = p88.f(j2, obj);
                if (objF instanceof String) {
                    if (((String) objF).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objF instanceof l68)) {
                    b66.j();
                    return false;
                }
                if (l68.V.equals(objF)) {
                    return false;
                }
                return true;
            case 9:
                if (p88.f(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (l68.V.equals(p88.f(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (p88.d(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (p88.b(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (p88.d(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (p88.f(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                b66.j();
                return false;
        }
    }

    public final void o(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        p88.c((1 << (i2 >>> 20)) | p88.b(j, obj), j, obj);
    }

    public final boolean p(int i, Object obj, int i2) {
        return p88.b((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void q(int i, Object obj, int i2) {
        p88.c(i, this.a[i2 + 2] & 1048575, obj);
    }

    public final void t(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            int iD = D(i) & 1048575;
            Unsafe unsafe = l;
            long j = iD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.a[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            z78 z78VarV = v(i);
            if (!n(i, obj)) {
                if (i(object)) {
                    Object objZza = z78VarV.zza();
                    z78VarV.d(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                o(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!i(object2)) {
                Object objZza2 = z78VarV.zza();
                z78VarV.d(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            z78VarV.d(object2, object);
        }
    }

    public final void u(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (p(i2, obj2, i)) {
            int iD = D(i) & 1048575;
            Unsafe unsafe = l;
            long j = iD;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            z78 z78VarV = v(i);
            if (!p(i2, obj, i)) {
                if (i(object)) {
                    Object objZza = z78VarV.zza();
                    z78VarV.d(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                q(i2, obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!i(object2)) {
                Object objZza2 = z78VarV.zza();
                z78VarV.d(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            z78VarV.d(object2, object);
        }
    }

    public final z78 v(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        z78 z78Var = (z78) objArr[i3];
        if (z78Var != null) {
            return z78Var;
        }
        z78 z78VarA = w78.b.a((Class) objArr[i3 + 1]);
        objArr[i3] = z78VarA;
        return z78VarA;
    }

    public final h48 w(int i) {
        int i2 = i / 3;
        return (h48) this.b[i2 + i2 + 1];
    }

    public final Object x(int i, Object obj) {
        z78 z78VarV = v(i);
        int iD = D(i) & 1048575;
        if (!n(i, obj)) {
            return z78VarV.zza();
        }
        Object object = l.getObject(obj, iD);
        if (i(object)) {
            return object;
        }
        Object objZza = z78VarV.zza();
        if (object != null) {
            z78VarV.d(objZza, object);
        }
        return objZza;
    }

    public final void y(Object obj, int i, h68 h68Var) {
        l.putObject(obj, D(i) & 1048575, h68Var);
        o(i, obj);
    }

    public final Object z(int i, Object obj, int i2) {
        z78 z78VarV = v(i2);
        if (!p(i, obj, i2)) {
            return z78VarV.zza();
        }
        Object object = l.getObject(obj, D(i2) & 1048575);
        if (i(object)) {
            return object;
        }
        Object objZza = z78VarV.zza();
        if (object != null) {
            z78VarV.d(objZza, object);
        }
        return objZza;
    }

    @Override // defpackage.z78
    public final Object zza() {
        return (f78) ((f78) this.e).h(4, null);
    }
}
