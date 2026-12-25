package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fy3 {
    public final yx3 a;
    public final dy3 b;
    public final n72 c;

    public fy3(yx3 yx3Var, dy3 dy3Var, n72 n72Var) {
        this.a = yx3Var;
        this.b = dy3Var;
        this.c = n72Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[Catch: Exception -> 0x0138, PHI: r13 r14
      0x00b4: PHI (r13v5 boolean) = (r13v2 boolean), (r13v6 boolean) binds: [B:45:0x00b0, B:25:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r14v9 java.lang.Object) = (r14v7 java.lang.Object), (r14v1 java.lang.Object) binds: [B:45:0x00b0, B:25:0x0055] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0138, blocks: (B:13:0x002f, B:64:0x011f, B:16:0x0036, B:58:0x00fd, B:60:0x0104, B:66:0x012b, B:19:0x0041, B:55:0x00e1, B:22:0x004e, B:51:0x00c7, B:25:0x0055, B:47:0x00b4, B:44:0x00a7), top: B:71:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd A[Catch: Exception -> 0x0138, PHI: r12 r14
      0x00fd: PHI (r12v9 boolean) = (r12v7 boolean), (r12v14 boolean) binds: [B:56:0x00fa, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r14v20 java.lang.Object) = (r14v17 java.lang.Object), (r14v1 java.lang.Object) binds: [B:56:0x00fa, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0138, blocks: (B:13:0x002f, B:64:0x011f, B:16:0x0036, B:58:0x00fd, B:60:0x0104, B:66:0x012b, B:19:0x0041, B:55:0x00e1, B:22:0x004e, B:51:0x00c7, B:25:0x0055, B:47:0x00b4, B:44:0x00a7), top: B:71:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0104 A[Catch: Exception -> 0x0138, TryCatch #0 {Exception -> 0x0138, blocks: (B:13:0x002f, B:64:0x011f, B:16:0x0036, B:58:0x00fd, B:60:0x0104, B:66:0x012b, B:19:0x0041, B:55:0x00e1, B:22:0x004e, B:51:0x00c7, B:25:0x0055, B:47:0x00b4, B:44:0x00a7), top: B:71:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[Catch: Exception -> 0x0138, TRY_LEAVE, TryCatch #0 {Exception -> 0x0138, blocks: (B:13:0x002f, B:64:0x011f, B:16:0x0036, B:58:0x00fd, B:60:0x0104, B:66:0x012b, B:19:0x0041, B:55:0x00e1, B:22:0x004e, B:51:0x00c7, B:25:0x0055, B:47:0x00b4, B:44:0x00a7), top: B:71:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, sp1 sp1Var) {
        ey3 ey3Var;
        by3 by3Var;
        Boolean bool;
        String str;
        Object objA;
        String str2;
        m45 m45Var;
        Serializable serializableA;
        Object obj;
        boolean z2;
        m45 m45Var2;
        my3 my3Var;
        Boolean bool2;
        boolean zBooleanValue;
        Long l;
        Long l2;
        my3 my3Var2;
        if (sp1Var instanceof ey3) {
            ey3Var = (ey3) sp1Var;
            int i = ey3Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ey3Var.d0 = i - Integer.MIN_VALUE;
            } else {
                ey3Var = new ey3(this, sp1Var);
            }
        } else {
            ey3Var = new ey3(this, sp1Var);
        }
        Object objB = ey3Var.b0;
        int i2 = ey3Var.d0;
        yx3 yx3Var = this.a;
        n72 n72Var = this.c;
        hr1 hr1Var = hr1.U;
        try {
            switch (i2) {
                case 0:
                    fy9.e(objB);
                    ey3Var.X = z;
                    ey3Var.d0 = 1;
                    objB = n72Var.b(ey3Var);
                    if (objB != hr1Var) {
                        by3Var = (by3) objB;
                        if (!z && oz3.d(by3Var.a, Boolean.FALSE)) {
                            return new g66(new Exception());
                        }
                        bool = by3Var.a;
                        Long l3 = by3Var.c;
                        if (!oz3.d(bool, Boolean.TRUE) && l3 != null && System.currentTimeMillis() < l3.longValue()) {
                            return new gy3(true);
                        }
                        ey3Var.X = z;
                        ey3Var.d0 = 2;
                        objB = n72Var.a(ey3Var);
                        if (objB == hr1Var) {
                            str = (String) objB;
                            ey3Var.Y = str;
                            ey3Var.X = z;
                            ey3Var.d0 = 3;
                            objA = yx3Var.a(str, ey3Var);
                            if (objA != hr1Var) {
                                str2 = str;
                                objB = objA;
                                m45Var = (m45) objB;
                                dy3 dy3Var = this.b;
                                String str3 = m45Var.a;
                                ey3Var.Y = str2;
                                ey3Var.Z = m45Var;
                                ey3Var.X = z;
                                ey3Var.d0 = 4;
                                serializableA = dy3Var.a(str3, ey3Var);
                                if (serializableA == hr1Var) {
                                    obj = serializableA;
                                    z2 = z;
                                    m45Var2 = m45Var;
                                    fy9.e(obj);
                                    jy3 jy3Var = new jy3(str2, m45Var2.a, (String) obj);
                                    ey3Var.Y = null;
                                    ey3Var.Z = null;
                                    ey3Var.X = z2;
                                    ey3Var.d0 = 5;
                                    objB = yx3Var.b(jy3Var, ey3Var);
                                    if (objB != hr1Var) {
                                        my3Var = (my3) objB;
                                        bool2 = my3Var.a;
                                        if (bool2 != null) {
                                            return new g66(new Exception("no integrity status"));
                                        }
                                        zBooleanValue = bool2.booleanValue();
                                        l = my3Var.b;
                                        l2 = my3Var.c;
                                        ey3Var.Y = null;
                                        ey3Var.Z = null;
                                        ey3Var.a0 = my3Var;
                                        ey3Var.X = z2;
                                        ey3Var.d0 = 6;
                                        if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                                            my3Var2 = my3Var;
                                            return new gy3(my3Var2.a.booleanValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return hr1Var;
                case 1:
                    z = ey3Var.X;
                    fy9.e(objB);
                    by3Var = (by3) objB;
                    if (!z) {
                        break;
                    }
                    bool = by3Var.a;
                    Long l4 = by3Var.c;
                    if (!oz3.d(bool, Boolean.TRUE)) {
                    }
                    ey3Var.X = z;
                    ey3Var.d0 = 2;
                    objB = n72Var.a(ey3Var);
                    if (objB == hr1Var) {
                        str = (String) objB;
                        ey3Var.Y = str;
                        ey3Var.X = z;
                        ey3Var.d0 = 3;
                        objA = yx3Var.a(str, ey3Var);
                        if (objA != hr1Var) {
                            str2 = str;
                            objB = objA;
                            m45Var = (m45) objB;
                            dy3 dy3Var2 = this.b;
                            String str4 = m45Var.a;
                            ey3Var.Y = str2;
                            ey3Var.Z = m45Var;
                            ey3Var.X = z;
                            ey3Var.d0 = 4;
                            serializableA = dy3Var2.a(str4, ey3Var);
                            if (serializableA == hr1Var) {
                                obj = serializableA;
                                z2 = z;
                                m45Var2 = m45Var;
                                fy9.e(obj);
                                jy3 jy3Var2 = new jy3(str2, m45Var2.a, (String) obj);
                                ey3Var.Y = null;
                                ey3Var.Z = null;
                                ey3Var.X = z2;
                                ey3Var.d0 = 5;
                                objB = yx3Var.b(jy3Var2, ey3Var);
                                if (objB != hr1Var) {
                                    my3Var = (my3) objB;
                                    bool2 = my3Var.a;
                                    if (bool2 != null) {
                                        return new g66(new Exception("no integrity status"));
                                    }
                                    zBooleanValue = bool2.booleanValue();
                                    l = my3Var.b;
                                    l2 = my3Var.c;
                                    ey3Var.Y = null;
                                    ey3Var.Z = null;
                                    ey3Var.a0 = my3Var;
                                    ey3Var.X = z2;
                                    ey3Var.d0 = 6;
                                    if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                                        my3Var2 = my3Var;
                                        return new gy3(my3Var2.a.booleanValue());
                                    }
                                }
                            }
                        }
                    }
                    return hr1Var;
                case 2:
                    z = ey3Var.X;
                    fy9.e(objB);
                    str = (String) objB;
                    ey3Var.Y = str;
                    ey3Var.X = z;
                    ey3Var.d0 = 3;
                    objA = yx3Var.a(str, ey3Var);
                    if (objA != hr1Var) {
                        str2 = str;
                        objB = objA;
                        m45Var = (m45) objB;
                        dy3 dy3Var3 = this.b;
                        String str5 = m45Var.a;
                        ey3Var.Y = str2;
                        ey3Var.Z = m45Var;
                        ey3Var.X = z;
                        ey3Var.d0 = 4;
                        serializableA = dy3Var3.a(str5, ey3Var);
                        if (serializableA == hr1Var) {
                            obj = serializableA;
                            z2 = z;
                            m45Var2 = m45Var;
                            fy9.e(obj);
                            jy3 jy3Var3 = new jy3(str2, m45Var2.a, (String) obj);
                            ey3Var.Y = null;
                            ey3Var.Z = null;
                            ey3Var.X = z2;
                            ey3Var.d0 = 5;
                            objB = yx3Var.b(jy3Var3, ey3Var);
                            if (objB != hr1Var) {
                                my3Var = (my3) objB;
                                bool2 = my3Var.a;
                                if (bool2 != null) {
                                    return new g66(new Exception("no integrity status"));
                                }
                                zBooleanValue = bool2.booleanValue();
                                l = my3Var.b;
                                l2 = my3Var.c;
                                ey3Var.Y = null;
                                ey3Var.Z = null;
                                ey3Var.a0 = my3Var;
                                ey3Var.X = z2;
                                ey3Var.d0 = 6;
                                if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                                    my3Var2 = my3Var;
                                    return new gy3(my3Var2.a.booleanValue());
                                }
                            }
                        }
                    }
                    return hr1Var;
                case 3:
                    z = ey3Var.X;
                    str2 = ey3Var.Y;
                    fy9.e(objB);
                    m45Var = (m45) objB;
                    dy3 dy3Var4 = this.b;
                    String str6 = m45Var.a;
                    ey3Var.Y = str2;
                    ey3Var.Z = m45Var;
                    ey3Var.X = z;
                    ey3Var.d0 = 4;
                    serializableA = dy3Var4.a(str6, ey3Var);
                    if (serializableA == hr1Var) {
                        obj = serializableA;
                        z2 = z;
                        m45Var2 = m45Var;
                        fy9.e(obj);
                        jy3 jy3Var4 = new jy3(str2, m45Var2.a, (String) obj);
                        ey3Var.Y = null;
                        ey3Var.Z = null;
                        ey3Var.X = z2;
                        ey3Var.d0 = 5;
                        objB = yx3Var.b(jy3Var4, ey3Var);
                        if (objB != hr1Var) {
                            my3Var = (my3) objB;
                            bool2 = my3Var.a;
                            if (bool2 != null) {
                                return new g66(new Exception("no integrity status"));
                            }
                            zBooleanValue = bool2.booleanValue();
                            l = my3Var.b;
                            l2 = my3Var.c;
                            ey3Var.Y = null;
                            ey3Var.Z = null;
                            ey3Var.a0 = my3Var;
                            ey3Var.X = z2;
                            ey3Var.d0 = 6;
                            if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                                my3Var2 = my3Var;
                                return new gy3(my3Var2.a.booleanValue());
                            }
                        }
                    }
                    return hr1Var;
                case 4:
                    z2 = ey3Var.X;
                    m45Var2 = ey3Var.Z;
                    str2 = ey3Var.Y;
                    fy9.e(objB);
                    obj = ((j66) objB).U;
                    fy9.e(obj);
                    jy3 jy3Var5 = new jy3(str2, m45Var2.a, (String) obj);
                    ey3Var.Y = null;
                    ey3Var.Z = null;
                    ey3Var.X = z2;
                    ey3Var.d0 = 5;
                    objB = yx3Var.b(jy3Var5, ey3Var);
                    if (objB != hr1Var) {
                        my3Var = (my3) objB;
                        bool2 = my3Var.a;
                        if (bool2 != null) {
                            return new g66(new Exception("no integrity status"));
                        }
                        zBooleanValue = bool2.booleanValue();
                        l = my3Var.b;
                        l2 = my3Var.c;
                        ey3Var.Y = null;
                        ey3Var.Z = null;
                        ey3Var.a0 = my3Var;
                        ey3Var.X = z2;
                        ey3Var.d0 = 6;
                        if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                            my3Var2 = my3Var;
                            return new gy3(my3Var2.a.booleanValue());
                        }
                    }
                    return hr1Var;
                case 5:
                    z2 = ey3Var.X;
                    fy9.e(objB);
                    my3Var = (my3) objB;
                    bool2 = my3Var.a;
                    if (bool2 != null) {
                        return new g66(new Exception("no integrity status"));
                    }
                    zBooleanValue = bool2.booleanValue();
                    l = my3Var.b;
                    l2 = my3Var.c;
                    ey3Var.Y = null;
                    ey3Var.Z = null;
                    ey3Var.a0 = my3Var;
                    ey3Var.X = z2;
                    ey3Var.d0 = 6;
                    if (n72Var.c(zBooleanValue, l, l2, ey3Var) != hr1Var) {
                        my3Var2 = my3Var;
                        return new gy3(my3Var2.a.booleanValue());
                    }
                    return hr1Var;
                case 6:
                    my3Var2 = ey3Var.a0;
                    fy9.e(objB);
                    return new gy3(my3Var2.a.booleanValue());
                default:
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e) {
            return new g66(e);
        }
    }
}
