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
public final class b69 implements e79 {
    public static final int[] i = new int[0];
    public static final Unsafe j = t99.e();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final hy8 e;
    public final int[] f;
    public final int g;
    public final int h;

    public b69(int[] iArr, Object[] objArr, int i2, int i3, hy8 hy8Var, int[] iArr2, int i4, int i5, hu4 hu4Var, wd1 wd1Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.f = iArr2;
        this.g = i4;
        this.h = i5;
        this.e = hy8Var;
    }

    public static Field E(Class cls, String str) {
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
            StringBuilder sbO = uq1.o("Field ", str, " for ", name, " not found. Known fields are ");
            sbO.append(string);
            throw new RuntimeException(sbO.toString(), e);
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof n29) {
            return ((n29) obj).h();
        }
        return true;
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
    public static b69 u(a79 a79Var, hu4 hu4Var, wd1 wd1Var) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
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
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        int i21;
        int iCharAt3;
        int i22;
        Object obj;
        Field fieldE;
        int i23;
        int i24;
        int i25;
        char cCharAt8;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj2;
        Field fieldE2;
        int i31;
        Object obj3;
        Field fieldE3;
        int i32;
        char cCharAt9;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        Unsafe unsafe = j;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(a79Var instanceof a79)) {
            e83.s();
            return null;
        }
        String str = a79Var.b;
        int length = str.length();
        int i36 = 0;
        char c = 55296;
        if (str.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i2 = i37 + 1;
                if (str.charAt(i37) < 55296) {
                    break;
                }
                i37 = i2;
            }
        } else {
            i2 = 1;
        }
        int i38 = i2 + 1;
        int iCharAt4 = str.charAt(i2);
        if (iCharAt4 >= 55296) {
            int i39 = iCharAt4 & 8191;
            int i40 = 13;
            while (true) {
                i35 = i38 + 1;
                cCharAt12 = str.charAt(i38);
                if (cCharAt12 < 55296) {
                    break;
                }
                i39 |= (cCharAt12 & 8191) << i40;
                i40 += 13;
                i38 = i35;
            }
            iCharAt4 = i39 | (cCharAt12 << i40);
            i38 = i35;
        }
        if (iCharAt4 == 0) {
            iArr = i;
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt5 = str.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    cCharAt7 = str.charAt(i41);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt7 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                iCharAt5 = i42 | (cCharAt7 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            int iCharAt6 = str.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    cCharAt6 = str.charAt(i44);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt6 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                iCharAt6 = i45 | (cCharAt6 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int iCharAt7 = str.charAt(i44);
            if (iCharAt7 >= 55296) {
                int i48 = iCharAt7 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    cCharAt5 = str.charAt(i47);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt5 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                iCharAt7 = i48 | (cCharAt5 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            int iCharAt8 = str.charAt(i47);
            if (iCharAt8 >= 55296) {
                int i51 = iCharAt8 & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    cCharAt4 = str.charAt(i50);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt4 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                iCharAt8 = i51 | (cCharAt4 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            iCharAt = str.charAt(i50);
            if (iCharAt >= 55296) {
                int i54 = iCharAt & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    cCharAt3 = str.charAt(i53);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt3 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                iCharAt = i54 | (cCharAt3 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            iCharAt2 = str.charAt(i53);
            if (iCharAt2 >= 55296) {
                int i57 = iCharAt2 & 8191;
                int i58 = 13;
                while (true) {
                    i9 = i56 + 1;
                    cCharAt2 = str.charAt(i56);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt2 & 8191) << i58;
                    i58 += 13;
                    i56 = i9;
                }
                iCharAt2 = i57 | (cCharAt2 << i58);
                i56 = i9;
            }
            int i59 = i56 + 1;
            if (str.charAt(i56) >= 55296) {
                while (true) {
                    i8 = i59 + 1;
                    if (str.charAt(i59) < 55296) {
                        break;
                    }
                    i59 = i8;
                }
                i59 = i8;
            }
            int i60 = i59 + 1;
            int iCharAt9 = str.charAt(i59);
            if (iCharAt9 >= 55296) {
                int i61 = iCharAt9 & 8191;
                int i62 = 13;
                while (true) {
                    i7 = i60 + 1;
                    cCharAt = str.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i7;
                }
                iCharAt9 = i61 | (cCharAt << i62);
                i60 = i7;
            }
            i3 = iCharAt5 + iCharAt5 + iCharAt6;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt5];
            i36 = iCharAt5;
            i4 = iCharAt7;
            i5 = iCharAt8;
            i38 = i60;
            i6 = iCharAt9;
        }
        int[] iArr2 = iArr;
        Object[] objArr = a79Var.c;
        Class<?> cls = a79Var.a.getClass();
        int i63 = i6 + iCharAt2;
        int i64 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i64];
        int i65 = i6;
        int i66 = i63;
        int i67 = 0;
        int i68 = 0;
        while (i38 < length) {
            int i69 = i38 + 1;
            int iCharAt10 = str.charAt(i38);
            if (iCharAt10 >= c) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i34 = i71 + 1;
                    cCharAt11 = str.charAt(i71);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i70 |= (cCharAt11 & 8191) << i72;
                    i72 += 13;
                    i71 = i34;
                }
                iCharAt10 = i70 | (cCharAt11 << i72);
                i15 = i34;
            } else {
                i15 = i69;
            }
            int i73 = i15 + 1;
            int iCharAt11 = str.charAt(i15);
            if (iCharAt11 >= c) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i33 = i75 + 1;
                    cCharAt10 = str.charAt(i75);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i74 |= (cCharAt10 & 8191) << i76;
                    i76 += 13;
                    i75 = i33;
                }
                iCharAt11 = i74 | (cCharAt10 << i76);
                i16 = i33;
            } else {
                i16 = i73;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr2[i67] = i68;
                i67++;
            }
            int i77 = iCharAt11 & 255;
            int i78 = length;
            int i79 = iCharAt11 & 2048;
            if (i77 >= 51) {
                int i80 = i16 + 1;
                int iCharAt12 = str.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i32 = i82 + 1;
                        cCharAt9 = str.charAt(i82);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i81 |= (cCharAt9 & 8191) << i83;
                        i83 += 13;
                        i82 = i32;
                        c2 = 55296;
                    }
                    iCharAt12 = i81 | (cCharAt9 << i83);
                    i27 = i32;
                } else {
                    i27 = i80;
                }
                int i84 = i27;
                int i85 = i77 - 51;
                i17 = i36;
                if (i85 == 9 || i85 == 17) {
                    i28 = i3 + 1;
                    int i86 = i68 / 3;
                    objArr2[i86 + i86 + 1] = objArr[i3];
                } else {
                    if (i85 != 12) {
                        i29 = i79;
                    } else if (a79Var.a() == 1 || i79 != 0) {
                        i28 = i3 + 1;
                        int i87 = i68 / 3;
                        objArr2[i87 + i87 + 1] = objArr[i3];
                    } else {
                        i29 = 0;
                    }
                    i30 = iCharAt12 + iCharAt12;
                    obj2 = objArr[i30];
                    int i88 = i29;
                    if (obj2 instanceof Field) {
                        fieldE2 = (Field) obj2;
                    } else {
                        fieldE2 = E(cls, (String) obj2);
                        objArr[i30] = fieldE2;
                        iArr2[i66] = i68;
                        i66++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                    i31 = i30 + 1;
                    obj3 = objArr[i31];
                    if (obj3 instanceof Field) {
                        fieldE3 = (Field) obj3;
                    } else {
                        fieldE3 = E(cls, (String) obj3);
                        objArr[i31] = fieldE3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                    i18 = i88;
                    i16 = i84;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                    iCharAt10 = iCharAt10;
                    i19 = i77;
                }
                i3 = i28;
                i29 = i79;
                i30 = iCharAt12 + iCharAt12;
                obj2 = objArr[i30];
                int i89 = i29;
                if (obj2 instanceof Field) {
                    fieldE2 = (Field) obj2;
                } else {
                    fieldE2 = E(cls, (String) obj2);
                    objArr[i30] = fieldE2;
                    iArr2[i66] = i68;
                    i66++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE2);
                i31 = i30 + 1;
                obj3 = objArr[i31];
                if (obj3 instanceof Field) {
                    fieldE3 = (Field) obj3;
                } else {
                    fieldE3 = E(cls, (String) obj3);
                    objArr[i31] = fieldE3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                i18 = i89;
                i16 = i84;
                iObjectFieldOffset = iObjectFieldOffset4;
                i20 = 0;
                iCharAt10 = iCharAt10;
                i19 = i77;
            } else {
                i17 = i36;
                int i90 = i3 + 1;
                Field fieldE4 = E(cls, (String) objArr[i3]);
                if (i77 == 9 || i77 == 17) {
                    int i91 = i68 / 3;
                    objArr2[i91 + i91 + 1] = fieldE4.getType();
                } else {
                    if (i77 != 27) {
                        if (i77 == 49) {
                            i3 += 2;
                            i26 = 1;
                        } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                            iCharAt10 = iCharAt10;
                            if (a79Var.a() == 1 || i79 != 0) {
                                i3 += 2;
                                int i92 = i68 / 3;
                                objArr2[i92 + i92 + 1] = objArr[i90];
                                i77 = i77;
                                i18 = i79;
                            } else {
                                i77 = i77;
                                i3 = i90;
                                i18 = 0;
                            }
                        } else if (i77 == 50) {
                            int i93 = i3 + 2;
                            i65++;
                            iArr2[i65] = i68;
                            int i94 = i68 / 3;
                            int i95 = i94 + i94;
                            objArr2[i95] = objArr[i90];
                            if (i79 != 0) {
                                i3 += 3;
                                objArr2[i95 + 1] = objArr[i93];
                                i18 = i79;
                            } else {
                                i3 = i93;
                                i18 = 0;
                            }
                            iCharAt10 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                        if ((iCharAt11 & 4096) != 0) {
                            i19 = i77;
                            if (i19 <= 17) {
                                i21 = i16 + 1;
                                iCharAt3 = str.charAt(i16);
                                int i96 = i18;
                                if (iCharAt3 >= 55296) {
                                    i23 = iCharAt3 & 8191;
                                    i24 = 13;
                                    while (true) {
                                        i25 = i21 + 1;
                                        cCharAt8 = str.charAt(i21);
                                        if (cCharAt8 < 55296) {
                                            break;
                                        }
                                        i23 |= (cCharAt8 & 8191) << i24;
                                        i24 += 13;
                                        i21 = i25;
                                    }
                                    iCharAt3 = i23 | (cCharAt8 << i24);
                                    i21 = i25;
                                }
                                i22 = (iCharAt3 / 32) + i17 + i17;
                                obj = objArr[i22];
                                str = str;
                                if (obj instanceof Field) {
                                    fieldE = (Field) obj;
                                } else {
                                    fieldE = E(cls, (String) obj);
                                    objArr[i22] = fieldE;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                                i20 = iCharAt3 % 32;
                                i18 = i96;
                                i16 = i21;
                            }
                        } else {
                            i19 = i77;
                        }
                        i20 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i26 = 1;
                        i3 += 2;
                    }
                    int i97 = i68 / 3;
                    objArr2[i97 + i97 + i26] = objArr[i90];
                    i77 = i77;
                    i18 = i79;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                    if ((iCharAt11 & 4096) != 0) {
                        i19 = i77;
                        if (i19 <= 17) {
                            i21 = i16 + 1;
                            iCharAt3 = str.charAt(i16);
                            int i98 = i18;
                            if (iCharAt3 >= 55296) {
                                i23 = iCharAt3 & 8191;
                                i24 = 13;
                                while (true) {
                                    i25 = i21 + 1;
                                    cCharAt8 = str.charAt(i21);
                                    if (cCharAt8 < 55296) {
                                        break;
                                        break;
                                    }
                                    i23 |= (cCharAt8 & 8191) << i24;
                                    i24 += 13;
                                    i21 = i25;
                                }
                                iCharAt3 = i23 | (cCharAt8 << i24);
                                i21 = i25;
                            }
                            i22 = (iCharAt3 / 32) + i17 + i17;
                            obj = objArr[i22];
                            str = str;
                            if (obj instanceof Field) {
                                fieldE = (Field) obj;
                            } else {
                                fieldE = E(cls, (String) obj);
                                objArr[i22] = fieldE;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                            i20 = iCharAt3 % 32;
                            i18 = i98;
                            i16 = i21;
                        }
                    } else {
                        i19 = i77;
                    }
                    i20 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                i77 = i77;
                i18 = i79;
                i3 = i90;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i77;
                    if (i19 <= 17) {
                        i21 = i16 + 1;
                        iCharAt3 = str.charAt(i16);
                        int i99 = i18;
                        if (iCharAt3 >= 55296) {
                            i23 = iCharAt3 & 8191;
                            i24 = 13;
                            while (true) {
                                i25 = i21 + 1;
                                cCharAt8 = str.charAt(i21);
                                if (cCharAt8 < 55296) {
                                    break;
                                    break;
                                }
                                i23 |= (cCharAt8 & 8191) << i24;
                                i24 += 13;
                                i21 = i25;
                            }
                            iCharAt3 = i23 | (cCharAt8 << i24);
                            i21 = i25;
                        }
                        i22 = (iCharAt3 / 32) + i17 + i17;
                        obj = objArr[i22];
                        str = str;
                        if (obj instanceof Field) {
                            fieldE = (Field) obj;
                        } else {
                            fieldE = E(cls, (String) obj);
                            objArr[i22] = fieldE;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                        i20 = iCharAt3 % 32;
                        i18 = i99;
                        i16 = i21;
                    }
                } else {
                    i19 = i77;
                }
                i20 = 0;
                iObjectFieldOffset2 = 1048575;
            }
            int i100 = i68 + 1;
            iArr3[i68] = iCharAt10;
            int i101 = i68 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i100] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i18 != 0 ? Integer.MIN_VALUE : 0) | (i19 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr3[i101] = (i20 << 20) | iObjectFieldOffset2;
            i38 = i16;
            length = i78;
            unsafe = unsafe2;
            str = str;
            i36 = i17;
            c = 55296;
        }
        return new b69(iArr3, objArr2, i4, i5, a79Var.a, iArr2, i6, i63, hu4Var, wd1Var);
    }

    public static int v(long j2, Object obj) {
        return ((Integer) t99.d(j2, obj)).intValue();
    }

    public static int x(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long z(long j2, Object obj) {
        return ((Long) t99.d(j2, obj)).longValue();
    }

    public final xx8 A(int i2) {
        int i3 = i2 / 3;
        return (xx8) this.b[i3 + i3 + 1];
    }

    public final e79 B(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        Object[] objArr = this.b;
        e79 e79Var = (e79) objArr[i4];
        if (e79Var != null) {
            return e79Var;
        }
        e79 e79VarA = p69.b.a((Class) objArr[i4 + 1]);
        objArr[i4] = e79VarA;
        return e79VarA;
    }

    public final Object C(int i2, Object obj) {
        e79 e79VarB = B(i2);
        int iY = y(i2) & 1048575;
        if (!p(i2, obj)) {
            return e79VarB.d();
        }
        Object object = j.getObject(obj, iY);
        if (r(object)) {
            return object;
        }
        n29 n29VarD = e79VarB.d();
        if (object != null) {
            e79VarB.b(n29VarD, object);
        }
        return n29VarD;
    }

    public final Object D(int i2, Object obj, int i3) {
        e79 e79VarB = B(i3);
        if (!s(i2, obj, i3)) {
            return e79VarB.d();
        }
        Object object = j.getObject(obj, y(i3) & 1048575);
        if (r(object)) {
            return object;
        }
        n29 n29VarD = e79VarB.d();
        if (object != null) {
            e79VarB.b(n29VarD, object);
        }
        return n29VarD;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // defpackage.e79
    public final void a(Object obj) {
        if (!r(obj)) {
            return;
        }
        if (obj instanceof n29) {
            n29 n29Var = (n29) obj;
            n29Var.g();
            n29Var.zza = 0;
            n29Var.e();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                z89 z89Var = ((n29) obj).zzc;
                if (z89Var.e) {
                    z89Var.e = false;
                    return;
                }
                return;
            }
            int iY = y(i2);
            int i3 = 1048575 & iY;
            int iX = x(iY);
            long j2 = i3;
            if (iX != 9) {
                if (iX != 60 && iX != 68) {
                    switch (iX) {
                        case 17:
                            if (p(i2, obj)) {
                                B(i2).a(j.getObject(obj, j2));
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
                            jy8 jy8Var = (jy8) ((c39) t99.d(j2, obj));
                            if (jy8Var.U) {
                                jy8Var.U = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = j;
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((e59) object).U = false;
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (s(iArr[i2], obj, i2)) {
                    B(i2).a(j.getObject(obj, j2));
                }
            } else if (p(i2, obj)) {
                B(i2).a(j.getObject(obj, j2));
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.e79
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!r(obj)) {
            ev2.o("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                i79.o(obj, obj2);
                return;
            }
            int iY = y(i2);
            int i3 = iY & 1048575;
            int iX = x(iY);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (iX) {
                case 0:
                    if (!p(i2, obj2)) {
                        obj3 = obj;
                    } else {
                        o88 o88Var = t99.c;
                        obj3 = obj;
                        o88Var.g(obj3, j2, o88Var.a(j2, obj2));
                        l(i2, obj3);
                    }
                    break;
                case 1:
                    if (p(i2, obj2)) {
                        o88 o88Var2 = t99.c;
                        o88Var2.j(obj, j2, o88Var2.c(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (p(i2, obj2)) {
                        t99.i(obj, j2, t99.b(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (p(i2, obj2)) {
                        t99.i(obj, j2, t99.b(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (p(i2, obj2)) {
                        t99.i(obj, j2, t99.b(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (p(i2, obj2)) {
                        o88 o88Var3 = t99.c;
                        o88Var3.f(obj, j2, o88Var3.l(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (p(i2, obj2)) {
                        t99.j(j2, obj, t99.d(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    j(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (p(i2, obj2)) {
                        t99.j(j2, obj, t99.d(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (p(i2, obj2)) {
                        t99.i(obj, j2, t99.b(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (p(i2, obj2)) {
                        t99.h(t99.a(j2, obj2), j2, obj);
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (p(i2, obj2)) {
                        t99.i(obj, j2, t99.b(j2, obj2));
                        l(i2, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    j(i2, obj, obj2);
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
                    c39 c39VarA = (c39) t99.d(j2, obj);
                    c39 c39Var = (c39) t99.d(j2, obj2);
                    int size = c39VarA.size();
                    int size2 = c39Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((jy8) c39VarA).U) {
                            c39VarA = c39VarA.a(size2 + size);
                        }
                        c39VarA.addAll(c39Var);
                    }
                    if (size > 0) {
                        c39Var = c39VarA;
                    }
                    t99.j(j2, obj, c39Var);
                    obj3 = obj;
                    break;
                case 50:
                    hu4 hu4Var = i79.a;
                    t99.j(j2, obj, d99.b(t99.d(j2, obj), t99.d(j2, obj2)));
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
                    if (s(i4, obj2, i2)) {
                        t99.j(j2, obj, t99.d(j2, obj2));
                        t99.h(i4, iArr[i2 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    k(i2, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i4, obj2, i2)) {
                        t99.j(j2, obj, t99.d(j2, obj2));
                        t99.h(i4, iArr[i2 + 2] & 1048575, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    k(i2, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i2 += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.e79
    public final void c(Object obj, zw7 zw7Var) throws ae1 {
        int i2;
        vp vpVar = (vp) zw7Var.V;
        Unsafe unsafe = j;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                ((n29) obj).zzc.d(zw7Var);
                return;
            }
            int iY = y(i5);
            int iX = x(iY);
            int i7 = iArr[i5];
            if (iX <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iY & i3;
            switch (iX) {
                case 0:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.C(i7, Double.doubleToRawLongBits(t99.c.a(j2, obj)));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.A(i7, Float.floatToRawIntBits(t99.c.c(j2, obj)));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.P(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.P(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.E(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.C(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.A(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (q(obj, i5, i4, i6, i2)) {
                        boolean zL = t99.c.l(j2, obj);
                        vpVar.N(i7 << 3);
                        vpVar.s(zL ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (q(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            String str = (String) object;
                            vpVar.N((i7 << 3) | 2);
                            byte[] bArr = (byte[]) vpVar.e;
                            int i10 = vpVar.c;
                            try {
                                int iT = vp.T(str.length() * 3);
                                int iT2 = vp.T(str.length());
                                if (iT2 == iT) {
                                    int i11 = i10 + iT2;
                                    vpVar.c = i11;
                                    int iA = qa9.a(str, bArr, i11, bArr.length - i11);
                                    vpVar.c = i10;
                                    vpVar.N((iA - i10) - iT2);
                                    vpVar.c = iA;
                                } else {
                                    int i12 = qa9.a;
                                    vpVar.N(l99.c(str));
                                    int i13 = vpVar.c;
                                    vpVar.c = qa9.a(str, bArr, i13, bArr.length - i13);
                                }
                            } catch (IndexOutOfBoundsException e) {
                                throw new ae1("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
                            }
                        } else {
                            kz8 kz8Var = (kz8) object;
                            vpVar.N((i7 << 3) | 2);
                            vpVar.N(kz8Var.e());
                            kz8Var.j(vpVar);
                        }
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (q(obj, i5, i4, i6, i2)) {
                        zw7Var.l(i7, unsafe.getObject(obj, j2), B(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (q(obj, i5, i4, i6, i2)) {
                        kz8 kz8Var2 = (kz8) unsafe.getObject(obj, j2);
                        vpVar.N((i7 << 3) | 2);
                        vpVar.N(kz8Var2.e());
                        kz8Var2.j(vpVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.L(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.E(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.A(i7, unsafe.getInt(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (q(obj, i5, i4, i6, i2)) {
                        vpVar.C(i7, unsafe.getLong(obj, j2));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (q(obj, i5, i4, i6, i2)) {
                        int i14 = unsafe.getInt(obj, j2);
                        vpVar.L(i7, (i14 >> 31) ^ (i14 + i14));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (q(obj, i5, i4, i6, i2)) {
                        long j3 = unsafe.getLong(obj, j2);
                        vpVar.P(i7, (j3 >> 63) ^ (j3 + j3));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (q(obj, i5, i4, i6, i2)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        vpVar.K(i7, 3);
                        B(i5).c((hy8) object2, zw7Var);
                        vpVar.K(i7, 4);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    i79.q(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 19:
                    i79.u(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    i79.w(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    i79.d(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    i79.v(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    i79.t(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 24:
                    i79.s(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    i79.p(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 26:
                    int i15 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j2);
                    hu4 hu4Var = i79.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i16 = 0; i16 < list.size(); i16++) {
                            String str2 = (String) list.get(i16);
                            vpVar.N((i15 << 3) | 2);
                            byte[] bArr2 = (byte[]) vpVar.e;
                            int i17 = vpVar.c;
                            try {
                                int iT3 = vp.T(str2.length() * 3);
                                int iT4 = vp.T(str2.length());
                                if (iT4 == iT3) {
                                    int i18 = i17 + iT4;
                                    vpVar.c = i18;
                                    int iA2 = qa9.a(str2, bArr2, i18, bArr2.length - i18);
                                    vpVar.c = i17;
                                    vpVar.N((iA2 - i17) - iT4);
                                    vpVar.c = iA2;
                                } else {
                                    int i19 = qa9.a;
                                    vpVar.N(l99.c(str2));
                                    int i20 = vpVar.c;
                                    vpVar.c = qa9.a(str2, bArr2, i20, bArr2.length - i20);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                throw new ae1("CodedOutputStream was writing to a flat byte array and ran out of space.", e2);
                            }
                        }
                    }
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    int i21 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    e79 e79VarB = B(i5);
                    hu4 hu4Var2 = i79.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            zw7Var.l(i21, list2.get(i22), e79VarB);
                        }
                    }
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    int i23 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    hu4 hu4Var3 = i79.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i24 = 0; i24 < list3.size(); i24++) {
                            kz8 kz8Var3 = (kz8) list3.get(i24);
                            vpVar.N((i23 << 3) | 2);
                            vpVar.N(kz8Var3.e());
                            kz8Var3.j(vpVar);
                        }
                    }
                    break;
                case 29:
                    i79.c(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    i79.r(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    i79.x(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    i79.y(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    i79.a(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    i79.b(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    i79.q(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 36:
                    i79.u(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 37:
                    i79.w(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 38:
                    i79.d(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 39:
                    i79.v(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 40:
                    i79.t(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 41:
                    i79.s(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 42:
                    i79.p(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 43:
                    i79.c(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 44:
                    i79.r(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 45:
                    i79.x(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 46:
                    i79.y(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 47:
                    i79.a(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 48:
                    i79.b(iArr[i5], (List) unsafe.getObject(obj, j2), zw7Var, true);
                    break;
                case 49:
                    int i25 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    e79 e79VarB2 = B(i5);
                    hu4 hu4Var4 = i79.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            hy8 hy8Var = (hy8) list4.get(i26);
                            vpVar.K(i25, 3);
                            e79VarB2.c(hy8Var, zw7Var);
                            vpVar.K(i25, 4);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        int i27 = i5 / 3;
                        throw uq1.g(this.b[i27 + i27]);
                    }
                    break;
                case 51:
                    if (s(i7, obj, i5)) {
                        vpVar.C(i7, Double.doubleToRawLongBits(((Double) t99.d(j2, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (s(i7, obj, i5)) {
                        vpVar.A(i7, Float.floatToRawIntBits(((Float) t99.d(j2, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (s(i7, obj, i5)) {
                        vpVar.P(i7, z(j2, obj));
                    }
                    break;
                case 54:
                    if (s(i7, obj, i5)) {
                        vpVar.P(i7, z(j2, obj));
                    }
                    break;
                case 55:
                    if (s(i7, obj, i5)) {
                        vpVar.E(i7, v(j2, obj));
                    }
                    break;
                case 56:
                    if (s(i7, obj, i5)) {
                        vpVar.C(i7, z(j2, obj));
                    }
                    break;
                case 57:
                    if (s(i7, obj, i5)) {
                        vpVar.A(i7, v(j2, obj));
                    }
                    break;
                case 58:
                    if (s(i7, obj, i5)) {
                        boolean zBooleanValue = ((Boolean) t99.d(j2, obj)).booleanValue();
                        vpVar.N(i7 << 3);
                        vpVar.s(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (s(i7, obj, i5)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (!(object3 instanceof String)) {
                            kz8 kz8Var4 = (kz8) object3;
                            vpVar.N((i7 << 3) | 2);
                            vpVar.N(kz8Var4.e());
                            kz8Var4.j(vpVar);
                        } else {
                            String str3 = (String) object3;
                            vpVar.N((i7 << 3) | 2);
                            byte[] bArr3 = (byte[]) vpVar.e;
                            int i28 = vpVar.c;
                            try {
                                int iT5 = vp.T(str3.length() * 3);
                                int iT6 = vp.T(str3.length());
                                if (iT6 == iT5) {
                                    int i29 = i28 + iT6;
                                    vpVar.c = i29;
                                    int iA3 = qa9.a(str3, bArr3, i29, bArr3.length - i29);
                                    vpVar.c = i28;
                                    vpVar.N((iA3 - i28) - iT6);
                                    vpVar.c = iA3;
                                } else {
                                    int i30 = qa9.a;
                                    vpVar.N(l99.c(str3));
                                    int i31 = vpVar.c;
                                    vpVar.c = qa9.a(str3, bArr3, i31, bArr3.length - i31);
                                }
                            } catch (IndexOutOfBoundsException e3) {
                                throw new ae1("CodedOutputStream was writing to a flat byte array and ran out of space.", e3);
                            }
                        }
                    }
                    break;
                case 60:
                    if (s(i7, obj, i5)) {
                        zw7Var.l(i7, unsafe.getObject(obj, j2), B(i5));
                    }
                    break;
                case 61:
                    if (s(i7, obj, i5)) {
                        kz8 kz8Var5 = (kz8) unsafe.getObject(obj, j2);
                        vpVar.N((i7 << 3) | 2);
                        vpVar.N(kz8Var5.e());
                        kz8Var5.j(vpVar);
                    }
                    break;
                case 62:
                    if (s(i7, obj, i5)) {
                        vpVar.L(i7, v(j2, obj));
                    }
                    break;
                case 63:
                    if (s(i7, obj, i5)) {
                        vpVar.E(i7, v(j2, obj));
                    }
                    break;
                case 64:
                    if (s(i7, obj, i5)) {
                        vpVar.A(i7, v(j2, obj));
                    }
                    break;
                case 65:
                    if (s(i7, obj, i5)) {
                        vpVar.C(i7, z(j2, obj));
                    }
                    break;
                case 66:
                    if (s(i7, obj, i5)) {
                        int iV = v(j2, obj);
                        vpVar.L(i7, (iV >> 31) ^ (iV + iV));
                    }
                    break;
                case 67:
                    if (s(i7, obj, i5)) {
                        long jZ = z(j2, obj);
                        vpVar.P(i7, (jZ >> 63) ^ (jZ + jZ));
                    }
                    break;
                case 68:
                    if (s(i7, obj, i5)) {
                        Object object4 = unsafe.getObject(obj, j2);
                        vpVar.K(i7, 3);
                        B(i5).c((hy8) object4, zw7Var);
                        vpVar.K(i7, 4);
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
    }

    @Override // defpackage.e79
    public final n29 d() {
        return (n29) ((n29) this.e).j(4);
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.e79
    public final boolean e(n29 n29Var, n29 n29Var2) {
        boolean zE;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int iY = y(i2);
                int iX = x(iY);
                if (iX <= 50 || iX >= 69) {
                    long j2 = iY & 1048575;
                    switch (iX) {
                        case 0:
                            if (o(n29Var, n29Var2, i2)) {
                                o88 o88Var = t99.c;
                                if (Double.doubleToLongBits(o88Var.a(j2, n29Var)) != Double.doubleToLongBits(o88Var.a(j2, n29Var2))) {
                                }
                            }
                            break;
                        case 1:
                            if (o(n29Var, n29Var2, i2)) {
                                o88 o88Var2 = t99.c;
                                if (Float.floatToIntBits(o88Var2.c(j2, n29Var)) != Float.floatToIntBits(o88Var2.c(j2, n29Var2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!o(n29Var, n29Var2, i2) || t99.b(j2, n29Var) != t99.b(j2, n29Var2)) {
                            }
                            break;
                        case 3:
                            if (!o(n29Var, n29Var2, i2) || t99.b(j2, n29Var) != t99.b(j2, n29Var2)) {
                            }
                            break;
                        case 4:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 5:
                            if (!o(n29Var, n29Var2, i2) || t99.b(j2, n29Var) != t99.b(j2, n29Var2)) {
                            }
                            break;
                        case 6:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 7:
                            if (o(n29Var, n29Var2, i2)) {
                                o88 o88Var3 = t99.c;
                                if (o88Var3.l(j2, n29Var) != o88Var3.l(j2, n29Var2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!o(n29Var, n29Var2, i2) || !i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2))) {
                            }
                            break;
                        case 9:
                            if (!o(n29Var, n29Var2, i2) || !i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2))) {
                            }
                            break;
                        case 10:
                            if (!o(n29Var, n29Var2, i2) || !i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2))) {
                            }
                            break;
                        case 11:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 12:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 13:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 14:
                            if (!o(n29Var, n29Var2, i2) || t99.b(j2, n29Var) != t99.b(j2, n29Var2)) {
                            }
                            break;
                        case 15:
                            if (!o(n29Var, n29Var2, i2) || t99.a(j2, n29Var) != t99.a(j2, n29Var2)) {
                            }
                            break;
                        case 16:
                            if (!o(n29Var, n29Var2, i2) || t99.b(j2, n29Var) != t99.b(j2, n29Var2)) {
                            }
                            break;
                        case 17:
                            if (!o(n29Var, n29Var2, i2) || !i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2))) {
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
                            zE = i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2));
                            if (zE) {
                            }
                            break;
                        case 50:
                            zE = i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2));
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
                            long j3 = iArr[i2 + 2] & 1048575;
                            if (t99.a(j3, n29Var) == t99.a(j3, n29Var2) && i79.e(t99.d(j2, n29Var), t99.d(j2, n29Var2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i2 += 3;
            } else {
                int i3 = this.h;
                while (true) {
                    int[] iArr2 = this.f;
                    if (i3 < iArr2.length) {
                        int i4 = iArr2[i3];
                        long j4 = iArr[i4 + 2] & 1048575;
                        if (t99.a(j4, n29Var) != t99.a(j4, n29Var2)) {
                            return false;
                        }
                        if (!s(0, n29Var, i4)) {
                            long jY = y(i4) & 1048575;
                            if (!i79.e(t99.d(jY, n29Var), t99.d(jY, n29Var2))) {
                            }
                        }
                        i3++;
                    } else if (n29Var.zzc.equals(n29Var2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.e79
    public final int f(n29 n29Var) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int i4;
        int i5;
        int iHashCode = 0;
        for (int i6 = 0; i6 < this.a.length; i6 += 3) {
            int iY = y(i6);
            int iX = x(iY);
            if (iX <= 50 || iX >= 69) {
                long j2 = iY & 1048575;
                int iHashCode2 = 37;
                switch (iX) {
                    case 0:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(t99.c.a(j2, n29Var));
                        byte[] bArr = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 1:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(t99.c.c(j2, n29Var));
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 2:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = t99.b(j2, n29Var);
                        byte[] bArr2 = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 3:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = t99.b(j2, n29Var);
                        byte[] bArr3 = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 4:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 5:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = t99.b(j2, n29Var);
                        byte[] bArr4 = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 6:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 7:
                        i2 = iHashCode * 53;
                        boolean zL = t99.c.l(j2, n29Var);
                        byte[] bArr5 = g39.a;
                        i4 = zL ? 1231 : 1237;
                        iHashCode = i2 + i4;
                        break;
                    case 8:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = ((String) t99.d(j2, n29Var)).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 9:
                        i5 = iHashCode * 53;
                        Object objD = t99.d(j2, n29Var);
                        if (objD != null) {
                            iHashCode2 = objD.hashCode();
                        }
                        iHashCode = i5 + iHashCode2;
                        break;
                    case 10:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.d(j2, n29Var).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 11:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 12:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 13:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 14:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = t99.b(j2, n29Var);
                        byte[] bArr6 = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 15:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.a(j2, n29Var);
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 16:
                        i2 = iHashCode * 53;
                        jDoubleToLongBits = t99.b(j2, n29Var);
                        byte[] bArr7 = g39.a;
                        i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i2 + i4;
                        break;
                    case 17:
                        i5 = iHashCode * 53;
                        Object objD2 = t99.d(j2, n29Var);
                        if (objD2 != null) {
                            iHashCode2 = objD2.hashCode();
                        }
                        iHashCode = i5 + iHashCode2;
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
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.d(j2, n29Var).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                    case 50:
                        i3 = iHashCode * 53;
                        iFloatToIntBits = t99.d(j2, n29Var).hashCode();
                        iHashCode = i3 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i7 = this.h;
        while (true) {
            int[] iArr = this.f;
            if (i7 >= iArr.length) {
                return n29Var.zzc.hashCode() + (iHashCode * 53);
            }
            int i8 = iArr[i7];
            if (!s(0, n29Var, i8)) {
                iHashCode = t99.d(y(i8) & 1048575, n29Var).hashCode() + (iHashCode * 53);
            }
            i7++;
        }
    }

    @Override // defpackage.e79
    public final boolean g(Object obj) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.g) {
            int i7 = this.f[i4];
            int iY = this.y(i7);
            int[] iArr = this.a;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i5 = j.getInt(obj, i9);
                }
                i3 = i5;
                i2 = i9;
            } else {
                i2 = i6;
                i3 = i5;
            }
            b69 b69Var = this;
            Object obj2 = obj;
            if ((268435456 & iY) == 0 || b69Var.q(obj2, i7, i2, i3, i10)) {
                int iX = x(iY);
                if (iX != 9 && iX != 17) {
                    if (iX != 27) {
                        if (iX == 60 || iX == 68) {
                            if (!b69Var.s(iArr[i7], obj2, i7) || b69Var.B(i7).g(t99.d(iY & 1048575, obj2))) {
                            }
                        } else if (iX != 49) {
                            if (iX == 50 && !((e59) t99.d(iY & 1048575, obj2)).isEmpty()) {
                                int i11 = i7 / 3;
                                throw uq1.g(b69Var.b[i11 + i11]);
                            }
                        }
                        i4++;
                        this = b69Var;
                        obj = obj2;
                        i6 = i2;
                        i5 = i3;
                    }
                    List list = (List) t99.d(iY & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        e79 e79VarB = b69Var.B(i7);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (e79VarB.g(list.get(i12))) {
                            }
                        }
                    }
                    i4++;
                    this = b69Var;
                    obj = obj2;
                    i6 = i2;
                    i5 = i3;
                } else if (!b69Var.q(obj2, i7, i2, i3, i10) || b69Var.B(i7).g(t99.d(iY & 1048575, obj2))) {
                    i4++;
                    this = b69Var;
                    obj = obj2;
                    i6 = i2;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0364  */
    /* JADX WARN: Code duplicated, block: B:191:0x0488  */
    /* JADX WARN: Code duplicated, block: B:223:0x0579  */
    /* JADX WARN: Code duplicated, block: B:226:0x0587  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    @Override // defpackage.e79
    public final int h(hy8 hy8Var) {
        int i2;
        int iT;
        int iU;
        int iT2;
        int iC;
        int iT3;
        int iC2;
        int i3;
        int iT4;
        int iH;
        int i4;
        int iC3;
        int iT5;
        int size;
        int iN;
        int iT6;
        int iT7;
        int iC4;
        int iT8;
        int size2;
        int iT9;
        int iC5;
        int iT10;
        int iU2;
        int iV;
        int iT11;
        Unsafe unsafe = j;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int iD = 0;
        while (true) {
            int[] iArr = this.a;
            if (i7 >= iArr.length) {
                return ((n29) hy8Var).zzc.a() + iD;
            }
            int iY = y(i7);
            int iX = x(iY);
            int i9 = iArr[i7];
            int i10 = iArr[i7 + 2];
            int i11 = i10 & i5;
            if (iX <= 17) {
                if (i11 != i6) {
                    i8 = i11 == i5 ? 0 : unsafe.getInt(hy8Var, i11);
                    i6 = i11;
                }
                i2 = 1 << (i10 >>> 20);
            } else {
                i2 = 0;
            }
            int i12 = iY & i5;
            if (iX >= t19.V.U) {
                t19.W.getClass();
            }
            long j2 = i12;
            switch (iX) {
                case 0:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 1:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 2:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        long j3 = unsafe.getLong(hy8Var, j2);
                        iT = vp.T(i9 << 3);
                        iU = vp.U(j3);
                        iH = iU + iT;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 3:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        long j4 = unsafe.getLong(hy8Var, j2);
                        iT = vp.T(i9 << 3);
                        iU = vp.U(j4);
                        iH = iU + iT;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 4:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        long j5 = unsafe.getInt(hy8Var, j2);
                        iT = vp.T(i9 << 3);
                        iU = vp.U(j5);
                        iH = iU + iT;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 5:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 6:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 7:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 1, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 8:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        int i13 = i9 << 3;
                        Object object = unsafe.getObject(hy8Var, j2);
                        if (object instanceof kz8) {
                            iT2 = vp.T(i13);
                            iC = ((kz8) object).e();
                        } else {
                            iT2 = vp.T(i13);
                            int i14 = qa9.a;
                            iC = l99.c((String) object);
                        }
                        iD = zi8.e(iC, iC, iT2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 9:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        Object object2 = unsafe.getObject(hy8Var, j2);
                        e79 e79VarB = B(i7);
                        hu4 hu4Var = i79.a;
                        iT3 = vp.T(i9 << 3);
                        iC2 = ((hy8) object2).c(e79VarB);
                        iD = zi8.e(iC2, iC2, iT3, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 10:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        kz8 kz8Var = (kz8) unsafe.getObject(hy8Var, j2);
                        iT2 = vp.T(i9 << 3);
                        iC = kz8Var.e();
                        iD = zi8.e(iC, iC, iT2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 11:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        i3 = unsafe.getInt(hy8Var, j2);
                        iT4 = vp.T(i9 << 3);
                        iD = zi8.d(i3, iT4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 12:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        long j6 = unsafe.getInt(hy8Var, j2);
                        iT = vp.T(i9 << 3);
                        iU = vp.U(j6);
                        iH = iU + iT;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 13:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 14:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 15:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        int i15 = unsafe.getInt(hy8Var, j2);
                        iT4 = vp.T(i9 << 3);
                        i3 = (i15 >> 31) ^ (i15 + i15);
                        iD = zi8.d(i3, iT4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 16:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        long j7 = unsafe.getLong(hy8Var, j2);
                        iT = vp.T(i9 << 3);
                        iU = vp.U((j7 >> 63) ^ (j7 + j7));
                        iH = iU + iT;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 17:
                    if (q(hy8Var, i7, i6, i8, i2)) {
                        hy8 hy8Var2 = (hy8) unsafe.getObject(hy8Var, j2);
                        e79 e79VarB2 = B(i7);
                        hu4 hu4Var2 = i79.a;
                        int iT12 = vp.T(i9 << 3);
                        i4 = iT12 + iT12;
                        iC3 = hy8Var2.c(e79VarB2);
                        iH = iC3 + i4;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 18:
                    iH = i79.h(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 19:
                    iH = i79.g(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var3 = i79.a;
                    if (list.size() == 0) {
                        iT5 = 0;
                    } else {
                        iT5 = (vp.T(i9 << 3) * list.size()) + i79.j(list);
                    }
                    iD += iT5;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var4 = i79.a;
                    size = list2.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.n(list2);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var5 = i79.a;
                    size = list3.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.i(list3);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 23:
                    iH = i79.h(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 24:
                    iH = i79.g(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var6 = i79.a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iT5 = 0;
                    } else {
                        iT5 = (vp.T(i9 << 3) + 1) * size3;
                    }
                    iD += iT5;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var7 = i79.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iT7 = 0;
                    } else {
                        iT7 = vp.T(i9 << 3) * size4;
                        for (int i16 = 0; i16 < size4; i16++) {
                            Object obj = list5.get(i16);
                            if (obj instanceof kz8) {
                                iC4 = ((kz8) obj).e();
                            } else {
                                int i17 = qa9.a;
                                iC4 = l99.c((String) obj);
                            }
                            iT7 = zi8.d(iC4, iC4, iT7);
                        }
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(hy8Var, j2);
                    e79 e79VarB3 = B(i7);
                    hu4 hu4Var8 = i79.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iT8 = 0;
                    } else {
                        iT8 = vp.T(i9 << 3) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int iC6 = ((hy8) list6.get(i18)).c(e79VarB3);
                            iT8 = zi8.d(iC6, iC6, iT8);
                        }
                    }
                    iD += iT8;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var9 = i79.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iT7 = 0;
                    } else {
                        iT7 = vp.T(i9 << 3) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int iE = ((kz8) list7.get(i19)).e();
                            iT7 = zi8.d(iE, iE, iT7);
                        }
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var10 = i79.a;
                    size = list8.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.m(list8);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var11 = i79.a;
                    size = list9.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.f(list9);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    iH = i79.g(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    iH = i79.h(i9, (List) unsafe.getObject(hy8Var, j2));
                    iD += iH;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var12 = i79.a;
                    size = list10.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.k(list10);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var13 = i79.a;
                    size = list11.size();
                    if (size == 0) {
                        iT7 = 0;
                    } else {
                        iN = i79.l(list11);
                        iT6 = vp.T(i9 << 3);
                        iT7 = (iT6 * size) + iN;
                    }
                    iD += iT7;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var14 = i79.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var15 = i79.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 37:
                    size2 = i79.j((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 38:
                    size2 = i79.n((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 39:
                    size2 = i79.i((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var16 = i79.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var17 = i79.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var18 = i79.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 43:
                    size2 = i79.m((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 44:
                    size2 = i79.f((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var19 = i79.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(hy8Var, j2);
                    hu4 hu4Var20 = i79.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 47:
                    size2 = i79.k((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 48:
                    size2 = i79.l((List) unsafe.getObject(hy8Var, j2));
                    if (size2 > 0) {
                        iT9 = vp.T(i9 << 3);
                        iD = zi8.e(size2, iT9, size2, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(hy8Var, j2);
                    e79 e79VarB4 = B(i7);
                    hu4 hu4Var21 = i79.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iC5 = 0;
                    } else {
                        iC5 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            hy8 hy8Var3 = (hy8) list19.get(i20);
                            int iT13 = vp.T(i9 << 3);
                            iC5 += hy8Var3.c(e79VarB4) + iT13 + iT13;
                        }
                    }
                    iD += iC5;
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 50:
                    int i21 = i7 / 3;
                    e59 e59Var = (e59) unsafe.getObject(hy8Var, j2);
                    if (this.b[i21 + i21] != null) {
                        e83.s();
                        return 0;
                    }
                    if (e59Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = e59Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 51:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 52:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 53:
                    if (s(i9, hy8Var, i7)) {
                        long jZ = z(j2, hy8Var);
                        iT10 = vp.T(i9 << 3);
                        iU2 = vp.U(jZ);
                        iD += iU2 + iT10;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 54:
                    if (s(i9, hy8Var, i7)) {
                        long jZ2 = z(j2, hy8Var);
                        iT10 = vp.T(i9 << 3);
                        iU2 = vp.U(jZ2);
                        iD += iU2 + iT10;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 55:
                    if (s(i9, hy8Var, i7)) {
                        long jV = v(j2, hy8Var);
                        iT10 = vp.T(i9 << 3);
                        iU2 = vp.U(jV);
                        iD += iU2 + iT10;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 56:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 57:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 58:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 1, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 59:
                    if (s(i9, hy8Var, i7)) {
                        int i22 = i9 << 3;
                        Object object3 = unsafe.getObject(hy8Var, j2);
                        if (object3 instanceof kz8) {
                            iT3 = vp.T(i22);
                            iC2 = ((kz8) object3).e();
                        } else {
                            iT3 = vp.T(i22);
                            int i23 = qa9.a;
                            iC2 = l99.c((String) object3);
                        }
                        iD = zi8.e(iC2, iC2, iT3, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 60:
                    if (s(i9, hy8Var, i7)) {
                        Object object4 = unsafe.getObject(hy8Var, j2);
                        e79 e79VarB5 = B(i7);
                        hu4 hu4Var22 = i79.a;
                        iT3 = vp.T(i9 << 3);
                        iC2 = ((hy8) object4).c(e79VarB5);
                        iD = zi8.e(iC2, iC2, iT3, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 61:
                    if (s(i9, hy8Var, i7)) {
                        kz8 kz8Var2 = (kz8) unsafe.getObject(hy8Var, j2);
                        iT3 = vp.T(i9 << 3);
                        iC2 = kz8Var2.e();
                        iD = zi8.e(iC2, iC2, iT3, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 62:
                    if (s(i9, hy8Var, i7)) {
                        iV = v(j2, hy8Var);
                        iT11 = vp.T(i9 << 3);
                        iD = zi8.d(iV, iT11, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 63:
                    if (s(i9, hy8Var, i7)) {
                        long jV2 = v(j2, hy8Var);
                        iT10 = vp.T(i9 << 3);
                        iU2 = vp.U(jV2);
                        iD += iU2 + iT10;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 64:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 4, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 65:
                    if (s(i9, hy8Var, i7)) {
                        iD = zi8.d(i9 << 3, 8, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 66:
                    if (s(i9, hy8Var, i7)) {
                        int iV2 = v(j2, hy8Var);
                        iT11 = vp.T(i9 << 3);
                        iV = (iV2 >> 31) ^ (iV2 + iV2);
                        iD = zi8.d(iV, iT11, iD);
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 67:
                    if (s(i9, hy8Var, i7)) {
                        long jZ3 = z(j2, hy8Var);
                        iT10 = vp.T(i9 << 3);
                        iU2 = vp.U((jZ3 >> 63) ^ (jZ3 + jZ3));
                        iD += iU2 + iT10;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                case 68:
                    if (s(i9, hy8Var, i7)) {
                        hy8 hy8Var4 = (hy8) unsafe.getObject(hy8Var, j2);
                        e79 e79VarB6 = B(i7);
                        hu4 hu4Var23 = i79.a;
                        int iT14 = vp.T(i9 << 3);
                        i4 = iT14 + iT14;
                        iC3 = hy8Var4.c(e79VarB6);
                        iH = iC3 + i4;
                        iD += iH;
                    }
                    i7 += 3;
                    i5 = 1048575;
                    break;
                default:
                    i7 += 3;
                    i5 = 1048575;
                    break;
            }
        }
    }

    @Override // defpackage.e79
    public final void i(Object obj, byte[] bArr, int i2, int i3, qs qsVar) {
        t(obj, bArr, i2, i3, 0, qsVar);
    }

    public final void j(int i2, Object obj, Object obj2) {
        if (p(i2, obj2)) {
            int iY = y(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iY;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i2] + " is present but null: " + obj2.toString());
            }
            e79 e79VarB = B(i2);
            if (!p(i2, obj)) {
                if (r(object)) {
                    n29 n29VarD = e79VarB.d();
                    e79VarB.b(n29VarD, object);
                    unsafe.putObject(obj, j2, n29VarD);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                l(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!r(object2)) {
                n29 n29VarD2 = e79VarB.d();
                e79VarB.b(n29VarD2, object2);
                unsafe.putObject(obj, j2, n29VarD2);
                object2 = n29VarD2;
            }
            e79VarB.b(object2, object);
        }
    }

    public final void k(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (s(i3, obj2, i2)) {
            int iY = y(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iY;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i2] + " is present but null: " + obj2.toString());
            }
            e79 e79VarB = B(i2);
            if (!s(i3, obj, i2)) {
                if (r(object)) {
                    n29 n29VarD = e79VarB.d();
                    e79VarB.b(n29VarD, object);
                    unsafe.putObject(obj, j2, n29VarD);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                t99.h(i3, iArr[i2 + 2] & 1048575, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!r(object2)) {
                n29 n29VarD2 = e79VarB.d();
                e79VarB.b(n29VarD2, object2);
                unsafe.putObject(obj, j2, n29VarD2);
                object2 = n29VarD2;
            }
            e79VarB.b(object2, object);
        }
    }

    public final void l(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = 1048575 & i3;
        if (j2 == 1048575) {
            return;
        }
        t99.h((1 << (i3 >>> 20)) | t99.a(j2, obj), j2, obj);
    }

    public final void m(int i2, Object obj, Object obj2) {
        j.putObject(obj, y(i2) & 1048575, obj2);
        l(i2, obj);
    }

    public final void n(int i2, Object obj, Object obj2, int i3) {
        j.putObject(obj, y(i3) & 1048575, obj2);
        t99.h(i2, this.a[i3 + 2] & 1048575, obj);
    }

    public final boolean o(n29 n29Var, n29 n29Var2, int i2) {
        return p(i2, n29Var) == p(i2, n29Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean p(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = i3 & 1048575;
        if (j2 != 1048575) {
            if (((1 << (i3 >>> 20)) & t99.a(j2, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iY = y(i2);
        long j3 = iY & 1048575;
        switch (x(iY)) {
            case 0:
                if (Double.doubleToRawLongBits(t99.c.a(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(t99.c.c(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (t99.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (t99.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (t99.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return t99.c.l(j3, obj);
            case 8:
                Object objD = t99.d(j3, obj);
                if (objD instanceof String) {
                    if (((String) objD).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objD instanceof kz8)) {
                    b66.j();
                    return false;
                }
                if (kz8.V.equals(objD)) {
                    return false;
                }
                return true;
            case 9:
                if (t99.d(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (kz8.V.equals(t99.d(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (t99.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (t99.a(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (t99.b(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (t99.d(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                b66.j();
                return false;
        }
    }

    public final boolean q(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return p(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final boolean s(int i2, Object obj, int i3) {
        return t99.a((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d8 A[PHI: r3
      0x02d8: PHI (r3v56 byte) = (r3v33 byte), (r3v65 byte) binds: [B:118:0x02d3, B:120:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x02dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x02de  */
    /* JADX WARN: Code duplicated, block: B:125:0x02df A[PHI: r3
      0x02df: PHI (r3v57 byte) = (r3v56 byte), (r3v64 byte) binds: [B:122:0x02da, B:124:0x02de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:133:0x030a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0310  */
    /* JADX WARN: Code duplicated, block: B:137:0x0322  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:456:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:556:0x0d33 A[PHI: r1 r4 r8 r10 r11 r28
      0x0d33: PHI (r1v181 byte[]) = 
      (r1v157 byte[])
      (r1v158 byte[])
      (r1v159 byte[])
      (r1v160 byte[])
      (r1v161 byte[])
      (r1v162 byte[])
      (r1v163 byte[])
      (r1v164 byte[])
      (r1v165 byte[])
      (r1v171 byte[])
      (r1v172 byte[])
      (r1v182 byte[])
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]
      0x0d33: PHI (r4v178 qs) = 
      (r4v150 qs)
      (r4v151 qs)
      (r4v152 qs)
      (r4v153 qs)
      (r4v154 qs)
      (r4v155 qs)
      (r4v156 qs)
      (r4v157 qs)
      (r4v159 qs)
      (r4v165 qs)
      (r4v167 qs)
      (r42v0 qs A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]
      0x0d33: PHI (r8v78 int) = 
      (r8v56 int)
      (r8v57 int)
      (r8v58 int)
      (r8v59 int)
      (r8v60 int)
      (r8v61 int)
      (r8v62 int)
      (r8v63 int)
      (r8v64 int)
      (r8v68 int)
      (r8v69 int)
      (r28v35 int)
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]
      0x0d33: PHI (r10v53 int) = 
      (r10v31 int)
      (r10v32 int)
      (r10v33 int)
      (r10v34 int)
      (r10v35 int)
      (r10v36 int)
      (r10v37 int)
      (r10v38 int)
      (r10v39 int)
      (r10v43 int)
      (r10v44 int)
      (r10v54 int)
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]
      0x0d33: PHI (r11v55 z89) = 
      (r11v32 z89)
      (r11v33 z89)
      (r11v34 z89)
      (r11v35 z89)
      (r11v36 z89)
      (r11v37 z89)
      (r11v38 z89)
      (r11v39 z89)
      (r11v40 z89)
      (r11v47 z89)
      (r11v48 z89)
      (r31v30 z89)
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]
      0x0d33: PHI (r28v59 int) = 
      (r28v36 int)
      (r28v37 int)
      (r28v38 int)
      (r28v39 int)
      (r28v40 int)
      (r28v41 int)
      (r28v42 int)
      (r28v43 int)
      (r28v44 int)
      (r28v49 int)
      (r28v50 int)
      (r10v30 int)
     binds: [B:554:0x0d1c, B:551:0x0cf9, B:548:0x0cda, B:545:0x0cbb, B:542:0x0c9c, B:539:0x0c7c, B:532:0x0c53, B:518:0x0c11, B:516:0x0bfc, B:495:0x0b64, B:491:0x0b40, B:479:0x0ad5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:561:0x0d54 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:566:0x0d66  */
    /* JADX WARN: Code duplicated, block: B:603:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x02fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0a42 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:0x0d36 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x0d4b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x025e  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int t(Object obj, byte[] bArr, int i2, int i3, int i4, qs qsVar) {
        int i5;
        int[] iArr;
        Object[] objArr;
        Object obj2;
        int iW;
        z89 z89Var;
        int i6;
        int i7;
        byte[] bArr2;
        n29 n29Var;
        z89 z89VarB;
        Unsafe unsafe;
        Object obj3;
        int i8;
        byte[] bArr3;
        qs qsVar2;
        int i9;
        int i10;
        int iH;
        int i11;
        int i12;
        int i13;
        byte b;
        int i14;
        byte b2;
        int i15;
        byte b3;
        int i16;
        byte b4;
        int i17;
        byte b5;
        byte[] bArr4;
        Unsafe unsafe2;
        qs qsVar3;
        Object obj4;
        Unsafe unsafe3;
        byte[] bArr5;
        qs qsVar4;
        int i18;
        int i19;
        z89 z89Var2;
        int i20;
        int i21;
        int i22;
        int i23;
        int iF;
        String str;
        int i24;
        int i25;
        int i26;
        z89 z89Var3;
        int iH2;
        int i27;
        int i28;
        int i29;
        int iF2;
        int i30;
        z89 z89Var4;
        z89 z89VarB2;
        int i31;
        e59 e59Var;
        int i32;
        int iK;
        qs qsVar5;
        int i33;
        int iC;
        int iH3;
        b69 b69Var = this;
        Object obj5 = obj;
        byte[] bArr6 = bArr;
        i3 = i3;
        qsVar = qsVar;
        if (!r(obj5)) {
            ev2.o("Mutating immutable message: ".concat(String.valueOf(obj5)));
            return 0;
        }
        Unsafe unsafe4 = j;
        int iH4 = i2;
        int i34 = -1;
        int i35 = 0;
        int i36 = 1048575;
        int i37 = 0;
        int i38 = 0;
        while (true) {
            int i39 = 1048575;
            while (true) {
                Object[] objArr2 = b69Var.b;
                int[] iArr2 = b69Var.a;
                if (iH4 < i3) {
                    int i40 = iH4 + 1;
                    int i41 = bArr6[iH4];
                    if (i41 < 0) {
                        i40 = r89.i(i41, bArr6, i40, qsVar);
                        i41 = qsVar.a;
                    }
                    int i42 = i40;
                    i38 = i41;
                    int i43 = (i38 == true ? 1 : 0) >>> 3;
                    int i44 = b69Var.d;
                    int i45 = b69Var.c;
                    if (i43 > i34) {
                        int i46 = i35 / 3;
                        if (i43 < i45 || i43 > i44) {
                            iW = -1;
                        } else {
                            iW = b69Var.w(i43, i46);
                        }
                    } else if (i43 < i45 || i43 > i44) {
                        iW = -1;
                    } else {
                        iW = b69Var.w(i43, 0);
                    }
                    z89 z89Var5 = z89.f;
                    if (iW == -1) {
                        z89Var = z89Var5;
                        i6 = i43;
                        qsVar = qsVar;
                        i5 = i36;
                        iArr = iArr2;
                        objArr = objArr2;
                        i7 = i42;
                        i35 = 0;
                        unsafe4 = unsafe4;
                        obj2 = obj5;
                    } else {
                        boolean z = (i38 == true ? 1 : 0) & 7;
                        int i47 = iArr2[iW + 1];
                        int iX = x(i47);
                        iArr = iArr2;
                        objArr = objArr2;
                        long j2 = i47 & i39;
                        if (iX <= 17) {
                            int i48 = iArr[iW + 2];
                            int i49 = 1 << (i48 >>> 20);
                            int i50 = i48 & i39;
                            if (i50 != i36) {
                                int i51 = i39;
                                if (i36 != i51) {
                                    unsafe4.putInt(obj5, i36, i37);
                                }
                                i37 = i50 == i51 ? 0 : unsafe4.getInt(obj5, i50);
                            } else {
                                i50 = i36;
                            }
                            switch (iX) {
                                case 0:
                                    bArr4 = bArr;
                                    unsafe2 = unsafe4;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar;
                                    if (z == 1) {
                                        i37 = i8 | i49;
                                        t99.c.g(obj5, j2, Double.longBitsToDouble(r89.n(i7, bArr4)));
                                        iH4 = i7 + 8;
                                        unsafe4 = unsafe2;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        bArr6 = bArr4;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                    }
                                    obj4 = obj5;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4 || i4 == 0) {
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i52 = i38;
                                        int iG = r89.g(i52 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i52 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG;
                                        bArr6 = bArr;
                                    } else {
                                        i3 = i3;
                                        iH4 = i7;
                                    }
                                    break;
                                case 1:
                                    bArr4 = bArr;
                                    unsafe2 = unsafe4;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar;
                                    if (z == 5) {
                                        iH4 = i7 + 4;
                                        i37 = i8 | i49;
                                        t99.c.j(obj5, j2, Float.intBitsToFloat(r89.d(i7, bArr4)));
                                        unsafe4 = unsafe2;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        bArr6 = bArr4;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                    }
                                    obj4 = obj5;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i53 = i38;
                                    int iG2 = r89.g(i53 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i53 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG2;
                                    bArr6 = bArr;
                                    break;
                                case 2:
                                case 3:
                                    bArr4 = bArr;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar;
                                    if (z == 0) {
                                        i37 = i8 | i49;
                                        int iK2 = r89.k(bArr4, i7, qsVar3);
                                        unsafe4.putLong(obj5, j2, qsVar3.b);
                                        i3 = i3;
                                        iH4 = iK2;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        bArr6 = bArr4;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                    }
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i54 = i38;
                                    int iG3 = r89.g(i54 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i54 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG3;
                                    bArr6 = bArr;
                                    break;
                                case 4:
                                case 11:
                                    bArr4 = bArr;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar;
                                    if (z == 0) {
                                        i37 = i8 | i49;
                                        iH4 = r89.h(bArr4, i7, qsVar3);
                                        unsafe4.putInt(obj5, j2, qsVar3.a);
                                        i3 = i3;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        bArr6 = bArr4;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                    }
                                    unsafe2 = unsafe4;
                                    obj4 = obj5;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i55 = i38;
                                    int iG4 = r89.g(i55 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i55 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG4;
                                    bArr6 = bArr;
                                    break;
                                case 5:
                                case 14:
                                    Unsafe unsafe5 = unsafe4;
                                    Object obj6 = obj5;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    i9 = i38 == true ? 1 : 0;
                                    if (z == 1) {
                                        bArr4 = bArr;
                                        unsafe4 = unsafe5;
                                        qsVar3 = qsVar;
                                        obj5 = obj6;
                                        unsafe4.putLong(obj5, j2, r89.n(i7, bArr));
                                        i3 = i3;
                                        iH4 = i7 + 8;
                                        i37 = i8 | i49;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        bArr6 = bArr4;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                    } else {
                                        bArr4 = bArr;
                                        qsVar3 = qsVar;
                                        unsafe2 = unsafe5;
                                        obj4 = obj6;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i56 = i38;
                                        int iG5 = r89.g(i56 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i56 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG5;
                                        bArr6 = bArr;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    unsafe = unsafe4;
                                    obj3 = obj5;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    bArr3 = bArr;
                                    qsVar2 = qsVar;
                                    i9 = i38 == true ? 1 : 0;
                                    if (z == 5) {
                                        iH4 = i7 + 4;
                                        i10 = i8 | i49;
                                        unsafe.putInt(obj3, j2, r89.d(i7, bArr3));
                                        bArr6 = bArr3;
                                        qsVar = qsVar2;
                                        i37 = i10;
                                        obj5 = obj3;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        unsafe4 = unsafe;
                                        i38 = i9;
                                        i39 = 1048575;
                                        i3 = i3;
                                    } else {
                                        Unsafe unsafe6 = unsafe;
                                        bArr4 = bArr3;
                                        obj4 = obj3;
                                        unsafe2 = unsafe6;
                                        qsVar3 = qsVar2;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i57 = i38;
                                        int iG6 = r89.g(i57 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i57 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG6;
                                        bArr6 = bArr;
                                    }
                                    break;
                                case 7:
                                    unsafe = unsafe4;
                                    obj3 = obj5;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    bArr3 = bArr;
                                    qsVar2 = qsVar;
                                    i9 = i38 == true ? 1 : 0;
                                    if (z == 0) {
                                        int i58 = i8 | i49;
                                        int iK3 = r89.k(bArr3, i7, qsVar2);
                                        t99.c.f(obj3, j2, qsVar2.b != 0);
                                        i3 = i3;
                                        qsVar = qsVar2;
                                        i37 = i58;
                                        obj5 = obj3;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        i38 = i9 == true ? 1 : 0;
                                        i39 = 1048575;
                                        iH4 = iK3;
                                        bArr6 = bArr3;
                                        unsafe4 = unsafe;
                                    } else {
                                        Unsafe unsafe7 = unsafe;
                                        bArr4 = bArr3;
                                        obj4 = obj3;
                                        unsafe2 = unsafe7;
                                        qsVar3 = qsVar2;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i59 = i38;
                                        int iG7 = r89.g(i59 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i59 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG7;
                                        bArr6 = bArr;
                                    }
                                    break;
                                case 8:
                                    unsafe = unsafe4;
                                    obj3 = obj5;
                                    i35 = iW;
                                    i8 = i37;
                                    i7 = i42;
                                    bArr3 = bArr;
                                    qsVar2 = qsVar;
                                    i9 = i38 == true ? 1 : 0;
                                    if (z == 2) {
                                        if ((i47 & 536870912) != 0) {
                                            int i60 = i8 | i49;
                                            iH = r89.h(bArr3, i7, qsVar2);
                                            int i61 = qsVar2.a;
                                            if (i61 < 0) {
                                                b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            if (i61 == 0) {
                                                qsVar2.c = "";
                                                i11 = i60;
                                            } else {
                                                int i62 = qa9.a;
                                                int length = bArr3.length;
                                                if ((((length - iH) - i61) | iH | i61) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iH), Integer.valueOf(i61)));
                                                }
                                                int i63 = iH + i61;
                                                char[] cArr = new char[i61];
                                                int i64 = 0;
                                                while (iH < i63) {
                                                    byte b6 = bArr3[iH];
                                                    if (b6 >= 0) {
                                                        iH++;
                                                        cArr[i64] = (char) b6;
                                                        i64++;
                                                    } else {
                                                        while (iH < i63) {
                                                            i12 = iH + 1;
                                                            i13 = iH;
                                                            b = bArr3[i13];
                                                            if (b >= 0) {
                                                                i14 = i64 + 1;
                                                                cArr[i64] = (char) b;
                                                                iH = i12;
                                                                while (true) {
                                                                    i64 = i14;
                                                                    if (iH >= i63 || (b2 = bArr3[iH]) < 0) {
                                                                    }
                                                                    iH++;
                                                                    i14 = i64 + 1;
                                                                    cArr[i64] = (char) b2;
                                                                    break;
                                                                }
                                                            } else {
                                                                i60 = i60;
                                                                if (b >= -32) {
                                                                    if (b < -16) {
                                                                        i15 = i63;
                                                                        if (i12 < i15 - 2) {
                                                                            b66.q("Protocol message had invalid UTF-8.");
                                                                            return 0;
                                                                        }
                                                                        b3 = bArr3[i12];
                                                                        int i65 = i13 + 3;
                                                                        byte b7 = bArr3[i13 + 2];
                                                                        int i66 = i13 + 4;
                                                                        byte b8 = bArr3[i65];
                                                                        if (!j99.e(b3)) {
                                                                            if ((((b3 + 112) + (b << 28)) >> 30) != 0 && !j99.e(b7) && !j99.e(b8)) {
                                                                                int i67 = ((b & 7) << 18) | ((b3 & 63) << 12) | ((b7 & 63) << 6) | (b8 & 63);
                                                                                cArr[i64] = (char) ((i67 >>> 10) + 55232);
                                                                                cArr[i64 + 1] = (char) ((i67 & 1023) + 56320);
                                                                                i64 += 2;
                                                                                iH = i66;
                                                                            }
                                                                        }
                                                                        b66.q("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    if (i12 < i63 - 1) {
                                                                        b66.q("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    i16 = i64 + 1;
                                                                    int i68 = i13 + 2;
                                                                    b4 = bArr3[i12];
                                                                    i17 = i13 + 3;
                                                                    b5 = bArr3[i68];
                                                                    if (!j99.e(b4)) {
                                                                        i15 = i63;
                                                                        if (b != -32) {
                                                                            if (b != -19) {
                                                                                if (!j99.e(b5)) {
                                                                                    cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                    iH = i17;
                                                                                    i64 = i16;
                                                                                }
                                                                            } else if (b4 < -96) {
                                                                                b = -19;
                                                                                if (!j99.e(b5)) {
                                                                                    cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                    iH = i17;
                                                                                    i64 = i16;
                                                                                }
                                                                            }
                                                                        } else if (b4 >= -96) {
                                                                            b = -32;
                                                                            if (b != -19) {
                                                                                if (!j99.e(b5)) {
                                                                                    cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                    iH = i17;
                                                                                    i64 = i16;
                                                                                }
                                                                            } else if (b4 < -96) {
                                                                                b = -19;
                                                                                if (!j99.e(b5)) {
                                                                                    cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                                    iH = i17;
                                                                                    i64 = i16;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    b66.q("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                    i63 = i15;
                                                                } else {
                                                                    if (i12 < i63) {
                                                                        b66.q("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    int i69 = i64 + 1;
                                                                    int i70 = i13 + 2;
                                                                    byte b9 = bArr3[i12];
                                                                    if (b >= -62 || j99.e(b9)) {
                                                                        b66.q("Protocol message had invalid UTF-8.");
                                                                        return 0;
                                                                    }
                                                                    cArr[i64] = (char) (((b & 31) << 6) | (b9 & 63));
                                                                    i60 = i60;
                                                                    iH = i70;
                                                                    i64 = i69;
                                                                }
                                                            }
                                                        }
                                                        i11 = i60;
                                                        qsVar2.c = new String(cArr, 0, i64);
                                                        iH = i63;
                                                    }
                                                }
                                                while (iH < i63) {
                                                    i12 = iH + 1;
                                                    i13 = iH;
                                                    b = bArr3[i13];
                                                    if (b >= 0) {
                                                        i14 = i64 + 1;
                                                        cArr[i64] = (char) b;
                                                        iH = i12;
                                                        while (true) {
                                                            i64 = i14;
                                                            if (iH >= i63) {
                                                            }
                                                            break;
                                                            iH++;
                                                            i14 = i64 + 1;
                                                            cArr[i64] = (char) b2;
                                                        }
                                                    } else {
                                                        i60 = i60;
                                                        if (b >= -32) {
                                                            if (i12 < i63) {
                                                                b66.q("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            int i610 = i64 + 1;
                                                            int i71 = i13 + 2;
                                                            byte b10 = bArr3[i12];
                                                            if (b >= -62) {
                                                            }
                                                            b66.q("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        if (b < -16) {
                                                            i15 = i63;
                                                            if (i12 < i15 - 2) {
                                                                b66.q("Protocol message had invalid UTF-8.");
                                                                return 0;
                                                            }
                                                            b3 = bArr3[i12];
                                                            int i611 = i13 + 3;
                                                            byte b11 = bArr3[i13 + 2];
                                                            int i612 = i13 + 4;
                                                            byte b12 = bArr3[i611];
                                                            if (!j99.e(b3)) {
                                                                if ((((b3 + 112) + (b << 28)) >> 30) != 0) {
                                                                }
                                                            }
                                                            b66.q("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        if (i12 < i63 - 1) {
                                                            b66.q("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        i16 = i64 + 1;
                                                        int i613 = i13 + 2;
                                                        b4 = bArr3[i12];
                                                        i17 = i13 + 3;
                                                        b5 = bArr3[i613];
                                                        if (!j99.e(b4)) {
                                                            i15 = i63;
                                                            if (b != -32) {
                                                                if (b != -19) {
                                                                    if (!j99.e(b5)) {
                                                                        cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        iH = i17;
                                                                        i64 = i16;
                                                                    }
                                                                } else if (b4 < -96) {
                                                                    b = -19;
                                                                    if (!j99.e(b5)) {
                                                                        cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        iH = i17;
                                                                        i64 = i16;
                                                                    }
                                                                }
                                                            } else if (b4 >= -96) {
                                                                b = -32;
                                                                if (b != -19) {
                                                                    if (!j99.e(b5)) {
                                                                        cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        iH = i17;
                                                                        i64 = i16;
                                                                    }
                                                                } else if (b4 < -96) {
                                                                    b = -19;
                                                                    if (!j99.e(b5)) {
                                                                        cArr[i64] = (char) (((b & 15) << 12) | ((b4 & 63) << 6) | (b5 & 63));
                                                                        iH = i17;
                                                                        i64 = i16;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b66.q("Protocol message had invalid UTF-8.");
                                                        return 0;
                                                        i63 = i15;
                                                    }
                                                }
                                                i11 = i60;
                                                qsVar2.c = new String(cArr, 0, i64);
                                                iH = i63;
                                            }
                                            i10 = i11;
                                        } else {
                                            iH = r89.h(bArr3, i7, qsVar2);
                                            int i72 = qsVar2.a;
                                            if (i72 < 0) {
                                                b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                return 0;
                                            }
                                            i10 = i8 | i49;
                                            if (i72 == 0) {
                                                qsVar2.c = "";
                                            } else {
                                                qsVar2.c = new String(bArr3, iH, i72, StandardCharsets.UTF_8);
                                                iH += i72;
                                            }
                                        }
                                        iH4 = iH;
                                        unsafe.putObject(obj3, j2, qsVar2.c);
                                        bArr6 = bArr3;
                                        qsVar = qsVar2;
                                        i37 = i10;
                                        obj5 = obj3;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        unsafe4 = unsafe;
                                        i38 = i9;
                                        i39 = 1048575;
                                        i3 = i3;
                                    } else {
                                        Unsafe unsafe8 = unsafe;
                                        bArr4 = bArr3;
                                        obj4 = obj3;
                                        unsafe2 = unsafe8;
                                        qsVar3 = qsVar2;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i510 = i38;
                                        int iG8 = r89.g(i510 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i510 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG8;
                                        bArr6 = bArr;
                                    }
                                    break;
                                case 9:
                                    Object obj7 = obj5;
                                    Unsafe unsafe9 = unsafe4;
                                    i35 = iW;
                                    i7 = i42;
                                    if (z == 2) {
                                        i37 |= i49;
                                        Object objC = b69Var.C(i35, obj7);
                                        qsVar = qsVar;
                                        i3 = i3;
                                        iH4 = r89.m(objC, b69Var.B(i35), bArr, i7, i3, qsVar);
                                        b69Var.m(i35, obj7, objC);
                                        bArr6 = bArr;
                                        obj5 = obj7;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        unsafe4 = unsafe9;
                                    } else {
                                        qsVar2 = qsVar;
                                        bArr4 = bArr;
                                        obj4 = obj7;
                                        unsafe2 = unsafe9;
                                        i8 = i37;
                                        i9 = i38 == true ? 1 : 0;
                                        qsVar3 = qsVar2;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i511 = i38;
                                        int iG9 = r89.g(i511 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i511 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG9;
                                        bArr6 = bArr;
                                    }
                                    break;
                                case 10:
                                    Object obj8 = obj5;
                                    unsafe3 = unsafe4;
                                    obj4 = obj8;
                                    bArr5 = bArr;
                                    qsVar4 = qsVar;
                                    i35 = iW;
                                    i7 = i42;
                                    if (z == 2) {
                                        i37 |= i49;
                                        iH4 = r89.c(bArr5, i7, qsVar4);
                                        unsafe3.putObject(obj4, j2, qsVar4.c);
                                        Unsafe unsafe10 = unsafe3;
                                        obj5 = obj4;
                                        unsafe4 = unsafe10;
                                        bArr6 = bArr5;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        qsVar = qsVar4;
                                    }
                                    i8 = i37;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar4;
                                    bArr4 = bArr5;
                                    unsafe2 = unsafe3;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i512 = i38;
                                    int iG10 = r89.g(i512 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i512 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG10;
                                    bArr6 = bArr;
                                    break;
                                case 12:
                                    Object obj9 = obj5;
                                    unsafe3 = unsafe4;
                                    obj4 = obj9;
                                    bArr5 = bArr;
                                    qsVar4 = qsVar;
                                    i35 = iW;
                                    i7 = i42;
                                    if (z == 0) {
                                        int iH5 = r89.h(bArr5, i7, qsVar4);
                                        int i73 = qsVar4.a;
                                        xx8 xx8VarA = b69Var.A(i35);
                                        if ((i47 & Integer.MIN_VALUE) == 0 || xx8VarA == null || xx8VarA.a(i73)) {
                                            i37 |= i49;
                                            unsafe3.putInt(obj4, j2, i73);
                                        } else {
                                            n29 n29Var2 = (n29) obj4;
                                            z89 z89VarB3 = n29Var2.zzc;
                                            if (z89VarB3 == z89Var5) {
                                                z89VarB3 = z89.b();
                                                n29Var2.zzc = z89VarB3;
                                            }
                                            z89VarB3.c(i38 == true ? 1 : 0, Long.valueOf(i73));
                                        }
                                        obj5 = obj4;
                                        unsafe4 = unsafe3;
                                        iH4 = iH5;
                                        bArr6 = bArr5;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        qsVar = qsVar4;
                                    }
                                    i8 = i37;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar4;
                                    bArr4 = bArr5;
                                    unsafe2 = unsafe3;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i513 = i38;
                                    int iG11 = r89.g(i513 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i513 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG11;
                                    bArr6 = bArr;
                                    break;
                                case 15:
                                    Object obj10 = obj5;
                                    unsafe3 = unsafe4;
                                    obj4 = obj10;
                                    bArr5 = bArr;
                                    qsVar4 = qsVar;
                                    i35 = iW;
                                    i7 = i42;
                                    if (z == 0) {
                                        i37 |= i49;
                                        iH4 = r89.h(bArr5, i7, qsVar4);
                                        unsafe3.putInt(obj4, j2, l81.e(qsVar4.a));
                                        Unsafe unsafe11 = unsafe3;
                                        obj5 = obj4;
                                        unsafe4 = unsafe11;
                                        bArr6 = bArr5;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        qsVar = qsVar4;
                                    }
                                    i8 = i37;
                                    i9 = i38 == true ? 1 : 0;
                                    qsVar3 = qsVar4;
                                    bArr4 = bArr5;
                                    unsafe2 = unsafe3;
                                    z89Var = z89Var5;
                                    i6 = i43;
                                    i4 = i4;
                                    i5 = i50;
                                    qsVar = qsVar3;
                                    i38 = i9;
                                    i37 = i8;
                                    unsafe4 = unsafe2;
                                    obj2 = obj4;
                                    bArr2 = bArr4;
                                    if (i38 == i4) {
                                    }
                                    n29Var = (n29) obj2;
                                    z89VarB = n29Var.zzc;
                                    if (z89VarB == z89Var) {
                                        z89VarB = z89.b();
                                        n29Var.zzc = z89VarB;
                                    }
                                    int i514 = i38;
                                    int iG12 = r89.g(i514 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                    b69Var = this;
                                    qsVar = qsVar;
                                    i38 = i514 == true ? 1 : 0;
                                    i3 = i3;
                                    i34 = i6;
                                    obj5 = obj2;
                                    i35 = i35;
                                    unsafe4 = unsafe4;
                                    i36 = i5;
                                    i39 = 1048575;
                                    iH4 = iG12;
                                    bArr6 = bArr;
                                    break;
                                case 16:
                                    bArr5 = bArr;
                                    qsVar4 = qsVar;
                                    i35 = iW;
                                    i7 = i42;
                                    if (z == 0) {
                                        i37 |= i49;
                                        int iK4 = r89.k(bArr5, i7, qsVar4);
                                        long j3 = qsVar4.b;
                                        unsafe4.putLong(obj5, j2, (-(j3 & 1)) ^ (j3 >>> 1));
                                        obj5 = obj5;
                                        unsafe4 = unsafe4;
                                        iH4 = iK4;
                                        bArr6 = bArr5;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        qsVar = qsVar4;
                                    } else {
                                        Object obj11 = obj5;
                                        unsafe3 = unsafe4;
                                        obj4 = obj11;
                                        i8 = i37;
                                        i9 = i38 == true ? 1 : 0;
                                        qsVar3 = qsVar4;
                                        bArr4 = bArr5;
                                        unsafe2 = unsafe3;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i515 = i38;
                                        int iG13 = r89.g(i515 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i515 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG13;
                                        bArr6 = bArr;
                                    }
                                    break;
                                default:
                                    if (z == 3) {
                                        i37 |= i49;
                                        Object objC2 = b69Var.C(iW, obj5);
                                        i35 = iW;
                                        iH4 = r89.l(objC2, b69Var.B(iW), bArr, i42, i3, (i43 << 3) | 4, qsVar);
                                        qsVar4 = qsVar;
                                        bArr5 = bArr;
                                        b69Var.m(i35, obj5, objC2);
                                        bArr6 = bArr5;
                                        i35 = i35;
                                        i34 = i43;
                                        i36 = i50;
                                        qsVar = qsVar4;
                                    } else {
                                        i35 = iW;
                                        bArr4 = bArr;
                                        unsafe2 = unsafe4;
                                        obj4 = obj5;
                                        i8 = i37;
                                        i7 = i42;
                                        i9 = i38 == true ? 1 : 0;
                                        qsVar3 = qsVar;
                                        z89Var = z89Var5;
                                        i6 = i43;
                                        i4 = i4;
                                        i5 = i50;
                                        qsVar = qsVar3;
                                        i38 = i9;
                                        i37 = i8;
                                        unsafe4 = unsafe2;
                                        obj2 = obj4;
                                        bArr2 = bArr4;
                                        if (i38 == i4) {
                                        }
                                        n29Var = (n29) obj2;
                                        z89VarB = n29Var.zzc;
                                        if (z89VarB == z89Var) {
                                            z89VarB = z89.b();
                                            n29Var.zzc = z89VarB;
                                        }
                                        int i516 = i38;
                                        int iG14 = r89.g(i516 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                                        b69Var = this;
                                        qsVar = qsVar;
                                        i38 = i516 == true ? 1 : 0;
                                        i3 = i3;
                                        i34 = i6;
                                        obj5 = obj2;
                                        i35 = i35;
                                        unsafe4 = unsafe4;
                                        i36 = i5;
                                        i39 = 1048575;
                                        iH4 = iG14;
                                        bArr6 = bArr;
                                    }
                                    break;
                            }
                        } else {
                            unsafe4 = unsafe4;
                            Object obj12 = obj5;
                            i35 = iW;
                            i5 = i36;
                            if (iX != 27) {
                                i38 = i38 == true ? 1 : 0;
                                if (iX <= 49) {
                                    int i74 = i37;
                                    long j4 = i47;
                                    c39 c39VarA = (c39) unsafe4.getObject(obj12, j2);
                                    if (!((jy8) c39VarA).U) {
                                        int size = c39VarA.size();
                                        c39VarA = c39VarA.a(size + size);
                                        unsafe4.putObject(obj12, j2, c39VarA);
                                    }
                                    String str2 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                    switch (iX) {
                                        case 18:
                                        case 35:
                                            z89Var2 = z89Var5;
                                            i20 = i42;
                                            i21 = i43;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 1) {
                                                e83.s();
                                                return 0;
                                            }
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        case 19:
                                        case 36:
                                            z89Var2 = z89Var5;
                                            i20 = i42;
                                            i21 = i43;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 5) {
                                                e83.s();
                                                return 0;
                                            }
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            z89Var2 = z89Var5;
                                            i20 = i42;
                                            i21 = i43;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 0) {
                                                e83.s();
                                                return 0;
                                            }
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            z89Var2 = z89Var5;
                                            i22 = i38 == true ? 1 : 0;
                                            c39 c39Var = c39VarA;
                                            i23 = i42;
                                            i21 = i43;
                                            if (z != 2) {
                                                if (z == 0) {
                                                    int iJ = r89.j(i22 == true ? 1 : 0, bArr, i23, i3, c39Var, qsVar);
                                                    i38 = i22 == true ? 1 : 0;
                                                    i20 = i23;
                                                    iH4 = iJ;
                                                }
                                                i38 = i22;
                                                i20 = i23;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                iF = r89.f(bArr, i23, c39Var, qsVar);
                                                int i75 = i23;
                                                iH4 = iF;
                                                i20 = i75;
                                                i38 = i22;
                                            }
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                        case 23:
                                        case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                                        case 40:
                                        case 46:
                                            z89Var2 = z89Var5;
                                            i22 = i38 == true ? 1 : 0;
                                            i23 = i42;
                                            i21 = i43;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 1) {
                                                e83.s();
                                                return 0;
                                            }
                                            i38 = i22;
                                            i20 = i23;
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        case 24:
                                        case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                                        case 41:
                                        case 45:
                                            c39 c39Var2 = c39VarA;
                                            i23 = i42;
                                            i21 = i43;
                                            z89 z89Var6 = z89Var5;
                                            i22 = i38 == true ? 1 : 0;
                                            if (z != 2) {
                                                z89Var2 = z89Var6;
                                                if (z == 5) {
                                                    iF = i23 + 4;
                                                    q29 q29Var = (q29) c39Var2;
                                                    q29Var.h(r89.d(i23, bArr));
                                                    while (iF < i3) {
                                                        int iH6 = r89.h(bArr, iF, qsVar);
                                                        if (i22 == qsVar.a) {
                                                            q29Var.h(r89.d(iH6, bArr));
                                                            iF = iH6 + 4;
                                                        } else {
                                                            int i76 = i23;
                                                            iH4 = iF;
                                                            i20 = i76;
                                                            i38 = i22;
                                                        }
                                                    }
                                                    int i77 = i23;
                                                    iH4 = iF;
                                                    i20 = i77;
                                                    i38 = i22;
                                                }
                                                i38 = i22;
                                                i20 = i23;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                q29 q29Var2 = (q29) c39Var2;
                                                int iH7 = r89.h(bArr, i23, qsVar);
                                                int i78 = qsVar.a;
                                                if (i78 < 0) {
                                                    b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i78 > bArr.length - iH7) {
                                                    b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                int i79 = iH7 + i78;
                                                int i80 = q29Var2.W + (i78 >> 2);
                                                int length2 = q29Var2.V.length;
                                                if (i80 <= length2) {
                                                    str = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                                    i24 = iH7;
                                                    z89Var2 = z89Var6;
                                                } else if (length2 != 0) {
                                                    while (length2 < i80) {
                                                        length2 = kq5.e(length2, 3, 2, 1, 10);
                                                        str2 = str2;
                                                        iH7 = iH7;
                                                        z89Var6 = z89Var6;
                                                    }
                                                    str = str2;
                                                    i24 = iH7;
                                                    z89Var2 = z89Var6;
                                                    q29Var2.V = Arrays.copyOf(q29Var2.V, length2);
                                                } else {
                                                    str = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.";
                                                    i24 = iH7;
                                                    z89Var2 = z89Var6;
                                                    q29Var2.V = new int[Math.max(i80, 10)];
                                                }
                                                int i81 = i24;
                                                while (i81 < i79) {
                                                    q29Var2.h(r89.d(i81, bArr));
                                                    i81 += 4;
                                                }
                                                if (i81 != i79) {
                                                    b66.q(str);
                                                    return 0;
                                                }
                                                i38 = i22 == true ? 1 : 0;
                                                i20 = i23;
                                                iH4 = i81;
                                            }
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            i25 = i38 == true ? 1 : 0;
                                            i26 = i42;
                                            i21 = i43;
                                            z89Var3 = z89Var5;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 0) {
                                                e83.s();
                                                return 0;
                                            }
                                            i38 = i25;
                                            i20 = i26;
                                            z89Var2 = z89Var3;
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        case 26:
                                            c39 c39Var3 = c39VarA;
                                            i26 = i42;
                                            i21 = i43;
                                            z89Var3 = z89Var5;
                                            i25 = i38 == true ? 1 : 0;
                                            if (z == 2) {
                                                if ((j4 & 536870912) == 0) {
                                                    iH2 = r89.h(bArr, i26, qsVar);
                                                    int i82 = qsVar.a;
                                                    if (i82 < 0) {
                                                        b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i82 == 0) {
                                                        c39Var3.add("");
                                                    } else {
                                                        c39Var3.add(new String(bArr, iH2, i82, StandardCharsets.UTF_8));
                                                        iH2 += i82;
                                                    }
                                                    while (iH2 < i3) {
                                                        int iH8 = r89.h(bArr, iH2, qsVar);
                                                        if (i25 == qsVar.a) {
                                                            iH2 = r89.h(bArr, iH8, qsVar);
                                                            int i83 = qsVar.a;
                                                            if (i83 < 0) {
                                                                b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i83 == 0) {
                                                                c39Var3.add("");
                                                            } else {
                                                                c39Var3.add(new String(bArr, iH2, i83, StandardCharsets.UTF_8));
                                                                iH2 += i83;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iH2 = r89.h(bArr, i26, qsVar);
                                                    int i84 = qsVar.a;
                                                    if (i84 < 0) {
                                                        b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        return 0;
                                                    }
                                                    if (i84 == 0) {
                                                        c39Var3.add("");
                                                    } else {
                                                        int i85 = iH2 + i84;
                                                        if (!qa9.b(bArr, iH2, i85)) {
                                                            b66.q("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        c39Var3.add(new String(bArr, iH2, i84, StandardCharsets.UTF_8));
                                                        iH2 = i85;
                                                    }
                                                    while (iH2 < i3) {
                                                        int iH9 = r89.h(bArr, iH2, qsVar);
                                                        if (i25 == qsVar.a) {
                                                            iH2 = r89.h(bArr, iH9, qsVar);
                                                            int i86 = qsVar.a;
                                                            if (i86 < 0) {
                                                                b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                                return 0;
                                                            }
                                                            if (i86 == 0) {
                                                                c39Var3.add("");
                                                            } else {
                                                                int i87 = iH2 + i86;
                                                                if (!qa9.b(bArr, iH2, i87)) {
                                                                    b66.q("Protocol message had invalid UTF-8.");
                                                                    return 0;
                                                                }
                                                                c39Var3.add(new String(bArr, iH2, i86, StandardCharsets.UTF_8));
                                                                iH2 = i87;
                                                            }
                                                        }
                                                    }
                                                }
                                                iH4 = iH2;
                                                i20 = i26;
                                                i38 = i25 == true ? 1 : 0;
                                                z89Var2 = z89Var3;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                i38 = i25;
                                                i20 = i26;
                                                z89Var2 = z89Var3;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            }
                                            break;
                                        case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                                            c39 c39Var4 = c39VarA;
                                            i27 = i38 == true ? 1 : 0;
                                            i28 = i42;
                                            i21 = i43;
                                            z89Var3 = z89Var5;
                                            if (z == 2) {
                                                iH4 = r89.e(b69Var.B(i35), i27 == true ? 1 : 0, bArr, i28, i3, c39Var4, qsVar);
                                                i20 = i28;
                                                i38 = i27 == true ? 1 : 0;
                                                z89Var2 = z89Var3;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                i38 = i27;
                                                i20 = i28;
                                                z89Var2 = z89Var3;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            }
                                            break;
                                        case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                                            c39 c39Var5 = c39VarA;
                                            i27 = i38 == true ? 1 : 0;
                                            i28 = i42;
                                            i21 = i43;
                                            z89Var3 = z89Var5;
                                            if (z == 2) {
                                                int iH10 = r89.h(bArr, i28, qsVar);
                                                int i88 = qsVar.a;
                                                if (i88 < 0) {
                                                    b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i88 > bArr.length - iH10) {
                                                    b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                if (i88 == 0) {
                                                    c39Var5.add(kz8.V);
                                                } else {
                                                    c39Var5.add(kz8.m(bArr, iH10, i88));
                                                    iH10 += i88;
                                                }
                                                while (iH10 < i3) {
                                                    int iH11 = r89.h(bArr, iH10, qsVar);
                                                    if (i27 != qsVar.a) {
                                                        i38 = i27 == true ? 1 : 0;
                                                        i20 = i28;
                                                        iH4 = iH10;
                                                        z89Var2 = z89Var3;
                                                        if (iH4 != i20) {
                                                            obj5 = obj;
                                                            bArr6 = bArr;
                                                            i3 = i3;
                                                            i37 = i74;
                                                            i34 = i21;
                                                            i36 = i5;
                                                        } else {
                                                            obj2 = obj;
                                                            bArr2 = bArr;
                                                            i4 = i4;
                                                            i7 = iH4;
                                                            i37 = i74;
                                                            i6 = i21;
                                                            z89Var = z89Var2;
                                                            qsVar = qsVar;
                                                        }
                                                        break;
                                                    } else {
                                                        iH10 = r89.h(bArr, iH11, qsVar);
                                                        int i89 = qsVar.a;
                                                        if (i89 < 0) {
                                                            b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            return 0;
                                                        }
                                                        if (i89 > bArr.length - iH10) {
                                                            b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                            return 0;
                                                        }
                                                        if (i89 == 0) {
                                                            c39Var5.add(kz8.V);
                                                        } else {
                                                            c39Var5.add(kz8.m(bArr, iH10, i89));
                                                            iH10 += i89;
                                                        }
                                                    }
                                                }
                                                i38 = i27 == true ? 1 : 0;
                                                i20 = i28;
                                                iH4 = iH10;
                                                z89Var2 = z89Var3;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            }
                                            i38 = i27;
                                            i20 = i28;
                                            z89Var2 = z89Var3;
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            c39 c39Var6 = c39VarA;
                                            int i90 = i42;
                                            if (z == 2) {
                                                iF2 = r89.f(bArr, i90, c39Var6, qsVar);
                                                i29 = i38 == true ? 1 : 0;
                                            } else if (z != 0) {
                                                i21 = i43;
                                                i20 = i90;
                                                z89Var2 = z89Var5;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                int iJ2 = r89.j(i38 == true ? 1 : 0, bArr, i90, i3, c39Var6, qsVar);
                                                i90 = i90;
                                                i29 = i38 == true ? 1 : 0;
                                                iF2 = iJ2;
                                            }
                                            xx8 xx8VarA2 = b69Var.A(i35);
                                            hu4 hu4Var = i79.a;
                                            if (xx8VarA2 != null) {
                                                int size2 = c39Var6.size();
                                                i30 = iF2;
                                                z89 z89Var7 = null;
                                                int i91 = 0;
                                                int i92 = 0;
                                                while (i91 < size2) {
                                                    int i93 = i43;
                                                    Integer num = (Integer) c39Var6.get(i91);
                                                    int iIntValue = num.intValue();
                                                    if (xx8VarA2.a(iIntValue)) {
                                                        if (i91 != i92) {
                                                            c39Var6.set(i92, num);
                                                        }
                                                        i92++;
                                                        i91 = i91;
                                                        z89Var5 = z89Var5;
                                                        z89VarB2 = z89Var7;
                                                        xx8VarA2 = xx8VarA2;
                                                    } else {
                                                        if (z89Var7 == null) {
                                                            n29 n29Var3 = (n29) obj;
                                                            z89VarB2 = n29Var3.zzc;
                                                            if (z89VarB2 == z89Var5) {
                                                                z89VarB2 = z89.b();
                                                                n29Var3.zzc = z89VarB2;
                                                            }
                                                        } else {
                                                            z89VarB2 = z89Var7;
                                                        }
                                                        z89VarB2.c(i93 << 3, Long.valueOf(iIntValue));
                                                    }
                                                    xx8 xx8Var = xx8VarA2;
                                                    z89Var7 = z89VarB2;
                                                    i91++;
                                                    xx8VarA2 = xx8Var;
                                                    z89Var5 = z89Var5;
                                                    i43 = i93;
                                                }
                                                i21 = i43;
                                                z89Var4 = z89Var5;
                                                if (i92 != size2) {
                                                    c39Var6.subList(i92, size2).clear();
                                                }
                                            } else {
                                                i30 = iF2;
                                                i21 = i43;
                                                z89Var4 = z89Var5;
                                            }
                                            i38 = i29;
                                            i20 = i90;
                                            z89Var2 = z89Var4;
                                            iH4 = i30;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            c39 c39Var7 = c39VarA;
                                            i31 = i42;
                                            if (z == 2) {
                                                q29 q29Var3 = (q29) c39Var7;
                                                int iH12 = r89.h(bArr, i31, qsVar);
                                                int i94 = qsVar.a;
                                                if (i94 < 0) {
                                                    b66.q("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    return 0;
                                                }
                                                if (i94 > bArr.length - iH12) {
                                                    b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                int i95 = i94 + iH12;
                                                while (iH12 < i95) {
                                                    iH12 = r89.h(bArr, iH12, qsVar);
                                                    q29Var3.h(l81.e(qsVar.a));
                                                }
                                                if (iH12 != i95) {
                                                    b66.q("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    return 0;
                                                }
                                                i20 = i31;
                                                iH4 = iH12;
                                                z89Var2 = z89Var5;
                                                i21 = i43;
                                            } else if (z == 0) {
                                                q29 q29Var4 = (q29) c39Var7;
                                                int iH13 = r89.h(bArr, i31, qsVar);
                                                q29Var4.h(l81.e(qsVar.a));
                                                while (iH13 < i3) {
                                                    int iH14 = r89.h(bArr, iH13, qsVar);
                                                    if (i38 == qsVar.a) {
                                                        iH13 = r89.h(bArr, iH14, qsVar);
                                                        q29Var4.h(l81.e(qsVar.a));
                                                    } else {
                                                        i20 = i31;
                                                        z89Var2 = z89Var5;
                                                        i21 = i43;
                                                        iH4 = iH13;
                                                    }
                                                }
                                                i20 = i31;
                                                z89Var2 = z89Var5;
                                                i21 = i43;
                                                iH4 = iH13;
                                            } else {
                                                i20 = i31;
                                                z89Var2 = z89Var5;
                                                i21 = i43;
                                                iH4 = i20;
                                            }
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            i31 = i42;
                                            if (z == 2) {
                                                e83.s();
                                                return 0;
                                            }
                                            if (z == 0) {
                                                e83.s();
                                                return 0;
                                            }
                                            i20 = i31;
                                            z89Var2 = z89Var5;
                                            i21 = i43;
                                            iH4 = i20;
                                            if (iH4 != i20) {
                                                obj5 = obj;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                i37 = i74;
                                                i34 = i21;
                                                i36 = i5;
                                            } else {
                                                obj2 = obj;
                                                bArr2 = bArr;
                                                i4 = i4;
                                                i7 = iH4;
                                                i37 = i74;
                                                i6 = i21;
                                                z89Var = z89Var2;
                                                qsVar = qsVar;
                                            }
                                            break;
                                            break;
                                        default:
                                            if (z == 3) {
                                                int i96 = ((i38 == true ? 1 : 0) & (-8)) | 4;
                                                e79 e79VarB = b69Var.B(i35);
                                                n29 n29VarD = e79VarB.d();
                                                c39 c39Var8 = c39VarA;
                                                int i97 = i42;
                                                int iL = r89.l(n29VarD, e79VarB, bArr, i97, i3, i96, qsVar);
                                                int i98 = i96;
                                                qs qsVar6 = qsVar;
                                                e79VarB.a(n29VarD);
                                                qsVar6.c = n29VarD;
                                                c39Var8.add(n29VarD);
                                                while (iL < i3) {
                                                    int i99 = i97;
                                                    int iH15 = r89.h(bArr, iL, qsVar6);
                                                    if (i38 != qsVar6.a) {
                                                        i97 = i99;
                                                        i20 = i97;
                                                        z89Var2 = z89Var5;
                                                        i21 = i43;
                                                        iH4 = iL;
                                                        if (iH4 != i20) {
                                                            obj5 = obj;
                                                            bArr6 = bArr;
                                                            i3 = i3;
                                                            i37 = i74;
                                                            i34 = i21;
                                                            i36 = i5;
                                                        } else {
                                                            obj2 = obj;
                                                            bArr2 = bArr;
                                                            i4 = i4;
                                                            i7 = iH4;
                                                            i37 = i74;
                                                            i6 = i21;
                                                            z89Var = z89Var2;
                                                            qsVar = qsVar;
                                                        }
                                                    } else {
                                                        int i100 = i98;
                                                        n29 n29VarD2 = e79VarB.d();
                                                        iL = r89.l(n29VarD2, e79VarB, bArr, iH15, i3, i100, qsVar);
                                                        i98 = i100;
                                                        qsVar6 = qsVar;
                                                        e79VarB.a(n29VarD2);
                                                        qsVar6.c = n29VarD2;
                                                        c39Var8.add(n29VarD2);
                                                        i97 = i99;
                                                    }
                                                    break;
                                                }
                                                i20 = i97;
                                                z89Var2 = z89Var5;
                                                i21 = i43;
                                                iH4 = iL;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            } else {
                                                z89Var2 = z89Var5;
                                                i20 = i42;
                                                i21 = i43;
                                                iH4 = i20;
                                                if (iH4 != i20) {
                                                    obj5 = obj;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    i37 = i74;
                                                    i34 = i21;
                                                    i36 = i5;
                                                } else {
                                                    obj2 = obj;
                                                    bArr2 = bArr;
                                                    i4 = i4;
                                                    i7 = iH4;
                                                    i37 = i74;
                                                    i6 = i21;
                                                    z89Var = z89Var2;
                                                    qsVar = qsVar;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    z89Var = z89Var5;
                                    i19 = i37;
                                    i18 = i42;
                                    i6 = i43;
                                    if (iX != 50) {
                                        obj2 = obj;
                                        long j5 = iArr[i35 + 2] & 1048575;
                                        switch (iX) {
                                            case 51:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 1) {
                                                    iK = i32 + 8;
                                                    unsafe4.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(r89.n(i32, bArr2))));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 52:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 5) {
                                                    iK = i32 + 4;
                                                    unsafe4.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(r89.d(i32, bArr2))));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 0) {
                                                    iK = r89.k(bArr2, i32, qsVar);
                                                    unsafe4.putObject(obj2, j2, Long.valueOf(qsVar.b));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 0) {
                                                    iK = r89.h(bArr2, i32, qsVar);
                                                    unsafe4.putObject(obj2, j2, Integer.valueOf(qsVar.a));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 1) {
                                                    iK = i32 + 8;
                                                    unsafe4.putObject(obj2, j2, Long.valueOf(r89.n(i32, bArr2)));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 5) {
                                                    iK = i32 + 4;
                                                    unsafe4.putObject(obj2, j2, Integer.valueOf(r89.d(i32, bArr2)));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 58:
                                                qsVar = qsVar;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 0) {
                                                    iK = r89.k(bArr2, i32, qsVar);
                                                    unsafe4.putObject(obj2, j2, Boolean.valueOf(qsVar.b != 0));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 59:
                                                i6 = i6;
                                                z89Var = z89Var;
                                                qsVar = qsVar;
                                                i35 = i35;
                                                i32 = i18;
                                                bArr2 = bArr;
                                                if (z == 2) {
                                                    int iH16 = r89.h(bArr2, i32, qsVar);
                                                    int i101 = qsVar.a;
                                                    if (i101 == 0) {
                                                        unsafe4.putObject(obj2, j2, "");
                                                    } else {
                                                        int i102 = iH16 + i101;
                                                        if ((i47 & 536870912) != 0 && !qa9.b(bArr2, iH16, i102)) {
                                                            b66.q("Protocol message had invalid UTF-8.");
                                                            return 0;
                                                        }
                                                        unsafe4.putObject(obj2, j2, new String(bArr2, iH16, i101, StandardCharsets.UTF_8));
                                                        iH16 = i102;
                                                    }
                                                    unsafe4.putInt(obj2, j5, i6);
                                                    iK = iH16;
                                                } else {
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 60:
                                                i6 = i6;
                                                z89Var = z89Var;
                                                bArr2 = bArr;
                                                if (z == 2) {
                                                    Object objD = b69Var.D(i6, obj2, i35);
                                                    int iM = r89.m(objD, b69Var.B(i35), bArr, i18, i3, qsVar);
                                                    bArr2 = bArr;
                                                    b69Var.n(i6, obj2, objD, i35);
                                                    iK = iM;
                                                    i35 = i35;
                                                    i32 = i18;
                                                    qsVar = qsVar;
                                                } else {
                                                    i35 = i35;
                                                    i32 = i18;
                                                    qsVar = qsVar;
                                                    iK = i32;
                                                }
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 61:
                                                qsVar5 = qsVar;
                                                i33 = i18;
                                                i6 = i6;
                                                z89Var = z89Var;
                                                bArr2 = bArr;
                                                if (z == 2) {
                                                    iC = r89.c(bArr2, i33, qsVar5);
                                                    unsafe4.putObject(obj2, j2, qsVar5.c);
                                                    unsafe4.putInt(obj2, j5, i6);
                                                    iK = iC;
                                                    i35 = i35;
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    i35 = i35;
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    iK = i32;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                }
                                                break;
                                            case 63:
                                                qsVar5 = qsVar;
                                                i33 = i18;
                                                i6 = i6;
                                                bArr2 = bArr;
                                                i35 = i35;
                                                if (z == 0) {
                                                    iC = r89.h(bArr2, i33, qsVar5);
                                                    int i103 = qsVar5.a;
                                                    i35 = i35;
                                                    xx8 xx8VarA3 = b69Var.A(i35);
                                                    if (xx8VarA3 == null || xx8VarA3.a(i103)) {
                                                        z89Var = z89Var;
                                                        unsafe4.putObject(obj2, j2, Integer.valueOf(i103));
                                                        unsafe4.putInt(obj2, j5, i6);
                                                    } else {
                                                        n29 n29Var4 = (n29) obj2;
                                                        z89 z89VarB4 = n29Var4.zzc;
                                                        z89Var = z89Var;
                                                        if (z89VarB4 == z89Var) {
                                                            z89VarB4 = z89.b();
                                                            n29Var4.zzc = z89VarB4;
                                                        }
                                                        z89VarB4.c(i38 == true ? 1 : 0, Long.valueOf(i103));
                                                    }
                                                    iK = iC;
                                                    i35 = i35;
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                }
                                                z89Var = z89Var;
                                                i32 = i33;
                                                qsVar = qsVar5;
                                                iK = i32;
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                            case 66:
                                                qsVar5 = qsVar;
                                                i33 = i18;
                                                i6 = i6;
                                                bArr2 = bArr;
                                                i35 = i35;
                                                if (z == 0) {
                                                    iH3 = r89.h(bArr2, i33, qsVar5);
                                                    unsafe4.putObject(obj2, j2, Integer.valueOf(l81.e(qsVar5.a)));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                    i32 = i33;
                                                    iK = iH3;
                                                    qsVar = qsVar5;
                                                    z89Var = z89Var;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    z89Var = z89Var;
                                                    iK = i32;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                }
                                                break;
                                            case 67:
                                                qsVar5 = qsVar;
                                                i33 = i18;
                                                i6 = i6;
                                                bArr2 = bArr;
                                                if (z == 0) {
                                                    iH3 = r89.k(bArr2, i33, qsVar5);
                                                    i35 = i35;
                                                    long j6 = qsVar5.b;
                                                    unsafe4.putObject(obj2, j2, Long.valueOf((j6 >>> 1) ^ (-(j6 & 1))));
                                                    unsafe4.putInt(obj2, j5, i6);
                                                    i32 = i33;
                                                    iK = iH3;
                                                    qsVar = qsVar5;
                                                    z89Var = z89Var;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    i35 = i35;
                                                    z89Var = z89Var;
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    iK = i32;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (z == 3) {
                                                    int i104 = ((i38 == true ? 1 : 0) & (-8)) | 4;
                                                    i33 = i18;
                                                    i6 = i6;
                                                    Object objD2 = b69Var.D(i6, obj2, i35);
                                                    int iL2 = r89.l(objD2, b69Var.B(i35), bArr, i33, i3, i104, qsVar);
                                                    bArr2 = bArr;
                                                    qsVar5 = qsVar;
                                                    b69Var.n(i6, obj2, objD2, i35);
                                                    iK = iL2;
                                                    i35 = i35;
                                                    z89Var = z89Var;
                                                    i32 = i33;
                                                    qsVar = qsVar5;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                } else {
                                                    i32 = i18;
                                                    bArr2 = bArr;
                                                    iK = i32;
                                                    if (iK != i32) {
                                                        i3 = i3;
                                                        bArr6 = bArr2;
                                                        qsVar = qsVar;
                                                        i34 = i6;
                                                        obj5 = obj2;
                                                        unsafe4 = unsafe4;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i36 = i5;
                                                        i39 = 1048575;
                                                        iH4 = iK;
                                                        b69Var = this;
                                                    } else {
                                                        i7 = iK;
                                                        i37 = i19;
                                                        i35 = i35;
                                                        i4 = i4;
                                                    }
                                                }
                                                break;
                                            default:
                                                i32 = i18;
                                                bArr2 = bArr;
                                                iK = i32;
                                                if (iK != i32) {
                                                    i3 = i3;
                                                    bArr6 = bArr2;
                                                    qsVar = qsVar;
                                                    i34 = i6;
                                                    obj5 = obj2;
                                                    unsafe4 = unsafe4;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i36 = i5;
                                                    i39 = 1048575;
                                                    iH4 = iK;
                                                    b69Var = this;
                                                } else {
                                                    i7 = iK;
                                                    i37 = i19;
                                                    i35 = i35;
                                                    i4 = i4;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (z == 2) {
                                            int i105 = i35 / 3;
                                            Object obj13 = objArr[i105 + i105];
                                            Object object = unsafe4.getObject(obj, j2);
                                            if (!((e59) object).U) {
                                                e59 e59Var2 = e59.V;
                                                if (e59Var2.isEmpty()) {
                                                    e59Var = new e59();
                                                } else {
                                                    e59 e59Var3 = new e59(e59Var2);
                                                    e59Var3.U = true;
                                                    e59Var = e59Var3;
                                                }
                                                d99.b(e59Var, object);
                                                unsafe4.putObject(obj, j2, e59Var);
                                            }
                                            throw uq1.g(obj13);
                                        }
                                        obj2 = obj;
                                        qsVar = qsVar;
                                        i7 = i18;
                                        i37 = i19;
                                        i6 = i6;
                                        z89Var = z89Var;
                                    }
                                }
                            } else if (z == 2) {
                                c39 c39VarA2 = (c39) unsafe4.getObject(obj12, j2);
                                if (!((jy8) c39VarA2).U) {
                                    int size3 = c39VarA2.size();
                                    c39VarA2 = c39VarA2.a(size3 == 0 ? 10 : size3 + size3);
                                    unsafe4.putObject(obj12, j2, c39VarA2);
                                }
                                bArr6 = bArr;
                                i3 = i3;
                                iH4 = r89.e(b69Var.B(i35), i38 == true ? 1 : 0, bArr6, i42, i3, c39VarA2, qsVar);
                                i38 = i38 == true ? 1 : 0;
                                obj5 = obj;
                                i34 = i43;
                                i36 = i5;
                            } else {
                                obj2 = obj12;
                                z89Var = z89Var5;
                                i38 = i38 == true ? 1 : 0;
                                i18 = i42;
                                i6 = i43;
                                i19 = i37;
                                qsVar = qsVar;
                                i7 = i18;
                                i37 = i19;
                                i6 = i6;
                                z89Var = z89Var;
                            }
                            if (i38 == i4) {
                            }
                            n29Var = (n29) obj2;
                            z89VarB = n29Var.zzc;
                            if (z89VarB == z89Var) {
                                z89VarB = z89.b();
                                n29Var.zzc = z89VarB;
                            }
                            int i517 = i38;
                            int iG15 = r89.g(i517 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                            b69Var = this;
                            qsVar = qsVar;
                            i38 = i517 == true ? 1 : 0;
                            i3 = i3;
                            i34 = i6;
                            obj5 = obj2;
                            i35 = i35;
                            unsafe4 = unsafe4;
                            i36 = i5;
                            i39 = 1048575;
                            iH4 = iG15;
                            bArr6 = bArr;
                        }
                    }
                    bArr2 = bArr;
                    if (i38 == i4) {
                    }
                    n29Var = (n29) obj2;
                    z89VarB = n29Var.zzc;
                    if (z89VarB == z89Var) {
                        z89VarB = z89.b();
                        n29Var.zzc = z89VarB;
                    }
                    int i518 = i38;
                    int iG16 = r89.g(i518 == true ? 1 : 0, bArr2, i7, i3, z89VarB, qsVar);
                    b69Var = this;
                    qsVar = qsVar;
                    i38 = i518 == true ? 1 : 0;
                    i3 = i3;
                    i34 = i6;
                    obj5 = obj2;
                    i35 = i35;
                    unsafe4 = unsafe4;
                    i36 = i5;
                    i39 = 1048575;
                    iH4 = iG16;
                    bArr6 = bArr;
                } else {
                    i4 = i4;
                    i5 = i36;
                    iArr = iArr2;
                    objArr = objArr2;
                    unsafe4 = unsafe4;
                    obj2 = obj5;
                }
            }
        }
        int i106 = i5;
        if (i106 != 1048575) {
            unsafe4.putInt(obj2, i106, i37);
        }
        for (int i107 = this.g; i107 < this.h; i107++) {
            int i108 = this.f[i107];
            int i109 = iArr[i108];
            Object objD3 = t99.d(y(i108) & 1048575, obj2);
            if (objD3 != null && A(i108) != null) {
                int i110 = i108 / 3;
                throw uq1.g(objArr[i110 + i110]);
            }
        }
        if (i4 == 0) {
            if (iH4 != i3) {
                b66.q("Failed to parse the message.");
                return 0;
            }
        } else if (iH4 > i3 || i38 != i4) {
            b66.q("Failed to parse the message.");
            return 0;
        }
        return iH4;
    }

    public final int w(int i2, int i3) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    public final int y(int i2) {
        return this.a[i2 + 1];
    }
}
