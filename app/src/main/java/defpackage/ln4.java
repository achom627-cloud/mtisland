package defpackage;

import android.os.Trace;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class ln4 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(fi7 fi7Var, lu4 lu4Var, z83 z83Var, o9 o9Var, z83 z83Var2, p93 p93Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(511725103);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(fi7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(o9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(z83Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= ra3Var.h(p93Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = yj.Y;
                ra3Var.k0(objO);
            }
            c(fi7Var, lu4Var, z83Var, o9Var, z83Var2, (z83) objO, p93Var, ra3Var, 196608 | (i2 & 14) | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (57344 & i2) | ((i2 << 3) & 3670016));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ak(fi7Var, lu4Var, z83Var, o9Var, z83Var2, p93Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0112  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:107:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x009e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:99:0x0104  */
    public static final void b(Object obj, lu4 lu4Var, z83 z83Var, o9 o9Var, String str, z83 z83Var2, p93 p93Var, ra3 ra3Var, int i, int i2) {
        int i3;
        lu4 lu4Var2;
        int i4;
        z83 z83Var3;
        int i5;
        int i6;
        o9 o9Var2;
        int i7;
        int i8;
        String str2;
        int i9;
        int i10;
        z83 z83Var4;
        int i11;
        p93 p93Var2;
        boolean z;
        lu4 lu4Var3;
        z83 z83Var5;
        o9 o9Var3;
        z83 z83Var6;
        String str3;
        m16 m16VarT;
        lu4 lu4Var4;
        lo8 lo8Var;
        o9 o9Var4;
        z83 z83Var7;
        Object objO;
        Object objO2;
        int i12;
        ra3Var.c0(1501828832);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                lu4Var2 = lu4Var;
                i3 |= ra3Var.f(lu4Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z83Var3 = z83Var;
                    if (ra3Var.h(z83Var3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        o9Var2 = o9Var;
                        if (ra3Var.f(o9Var2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            str2 = str;
                            if (ra3Var.f(str2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 32;
                        if (i10 != 0) {
                            if ((196608 & i) == 0) {
                                z83Var4 = z83Var2;
                                if (ra3Var.h(z83Var4)) {
                                    i11 = 131072;
                                } else {
                                    i11 = ShadeBlockUserService.DISABLE_EXPAND;
                                }
                                i3 |= i11;
                            }
                            if ((1572864 & i) == 0) {
                                p93Var2 = p93Var;
                                if (ra3Var.h(p93Var2)) {
                                    i12 = 1048576;
                                } else {
                                    i12 = 524288;
                                }
                                i3 |= i12;
                            } else {
                                p93Var2 = p93Var;
                            }
                            if ((599187 & i3) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (ra3Var.R(i3 & 1, z)) {
                                if (i13 != 0) {
                                    lu4Var4 = iu4.b;
                                } else {
                                    lu4Var4 = lu4Var2;
                                }
                                lo8Var = wk1.a;
                                if (i4 != 0) {
                                    objO2 = ra3Var.O();
                                    if (objO2 == lo8Var) {
                                        objO2 = yj.W;
                                        ra3Var.k0(objO2);
                                    }
                                    z83Var3 = (z83) objO2;
                                }
                                if (i6 != 0) {
                                    o9Var4 = ro3.V;
                                } else {
                                    o9Var4 = o9Var2;
                                }
                                if (i8 != 0) {
                                    str2 = "AnimatedContent";
                                }
                                if (i10 != 0) {
                                    objO = ra3Var.O();
                                    if (objO == lo8Var) {
                                        objO = yj.X;
                                        ra3Var.k0(objO);
                                    }
                                    z83 z83Var8 = z83Var3;
                                    z83Var6 = (z83) objO;
                                    z83Var7 = z83Var8;
                                } else {
                                    z83Var7 = z83Var3;
                                    z83Var6 = z83Var4;
                                }
                                fi7 fi7VarN = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                                int i14 = i3 & 8176;
                                int i15 = i3 >> 3;
                                lu4 lu4Var5 = lu4Var4;
                                a(fi7VarN, lu4Var5, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i14 | (57344 & i15) | (i15 & 458752));
                                lu4Var3 = lu4Var5;
                                z83Var5 = z83Var7;
                                o9Var3 = o9Var4;
                            } else {
                                ra3Var.U();
                                lu4Var3 = lu4Var2;
                                z83Var5 = z83Var3;
                                o9Var3 = o9Var2;
                                z83Var6 = z83Var4;
                            }
                            str3 = str2;
                            m16VarT = ra3Var.t();
                            if (m16VarT != null) {
                                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                            }
                        }
                        i3 |= 196608;
                        z83Var4 = z83Var2;
                        if ((1572864 & i) == 0) {
                            p93Var2 = p93Var;
                            if (ra3Var.h(p93Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i3 |= i12;
                        } else {
                            p93Var2 = p93Var;
                        }
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i3 & 1, z)) {
                            if (i13 != 0) {
                                lu4Var4 = iu4.b;
                            } else {
                                lu4Var4 = lu4Var2;
                            }
                            lo8Var = wk1.a;
                            if (i4 != 0) {
                                objO2 = ra3Var.O();
                                if (objO2 == lo8Var) {
                                    objO2 = yj.W;
                                    ra3Var.k0(objO2);
                                }
                                z83Var3 = (z83) objO2;
                            }
                            if (i6 != 0) {
                                o9Var4 = ro3.V;
                            } else {
                                o9Var4 = o9Var2;
                            }
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO = ra3Var.O();
                                if (objO == lo8Var) {
                                    objO = yj.X;
                                    ra3Var.k0(objO);
                                }
                                z83 z83Var9 = z83Var3;
                                z83Var6 = (z83) objO;
                                z83Var7 = z83Var9;
                            } else {
                                z83Var7 = z83Var3;
                                z83Var6 = z83Var4;
                            }
                            fi7 fi7VarN2 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            int i16 = i3 & 8176;
                            int i17 = i3 >> 3;
                            lu4 lu4Var6 = lu4Var4;
                            a(fi7VarN2, lu4Var6, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i16 | (57344 & i17) | (i17 & 458752));
                            lu4Var3 = lu4Var6;
                            z83Var5 = z83Var7;
                            o9Var3 = o9Var4;
                        } else {
                            ra3Var.U();
                            lu4Var3 = lu4Var2;
                            z83Var5 = z83Var3;
                            o9Var3 = o9Var2;
                            z83Var6 = z83Var4;
                        }
                        str3 = str2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                        }
                    }
                    i3 |= 24576;
                    str2 = str;
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z83Var4 = z83Var2;
                            if (ra3Var.h(z83Var4)) {
                                i11 = 131072;
                            } else {
                                i11 = ShadeBlockUserService.DISABLE_EXPAND;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            p93Var2 = p93Var;
                            if (ra3Var.h(p93Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i3 |= i12;
                        } else {
                            p93Var2 = p93Var;
                        }
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i3 & 1, z)) {
                            if (i13 != 0) {
                                lu4Var4 = iu4.b;
                            } else {
                                lu4Var4 = lu4Var2;
                            }
                            lo8Var = wk1.a;
                            if (i4 != 0) {
                                objO2 = ra3Var.O();
                                if (objO2 == lo8Var) {
                                    objO2 = yj.W;
                                    ra3Var.k0(objO2);
                                }
                                z83Var3 = (z83) objO2;
                            }
                            if (i6 != 0) {
                                o9Var4 = ro3.V;
                            } else {
                                o9Var4 = o9Var2;
                            }
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO = ra3Var.O();
                                if (objO == lo8Var) {
                                    objO = yj.X;
                                    ra3Var.k0(objO);
                                }
                                z83 z83Var10 = z83Var3;
                                z83Var6 = (z83) objO;
                                z83Var7 = z83Var10;
                            } else {
                                z83Var7 = z83Var3;
                                z83Var6 = z83Var4;
                            }
                            fi7 fi7VarN3 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            int i18 = i3 & 8176;
                            int i19 = i3 >> 3;
                            lu4 lu4Var7 = lu4Var4;
                            a(fi7VarN3, lu4Var7, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i18 | (57344 & i19) | (i19 & 458752));
                            lu4Var3 = lu4Var7;
                            z83Var5 = z83Var7;
                            o9Var3 = o9Var4;
                        } else {
                            ra3Var.U();
                            lu4Var3 = lu4Var2;
                            z83Var5 = z83Var3;
                            o9Var3 = o9Var2;
                            z83Var6 = z83Var4;
                        }
                        str3 = str2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                        }
                    }
                    i3 |= 196608;
                    z83Var4 = z83Var2;
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var11 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var11;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN4 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i110 = i3 & 8176;
                        int i111 = i3 >> 3;
                        lu4 lu4Var8 = lu4Var4;
                        a(fi7VarN4, lu4Var8, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i110 | (57344 & i111) | (i111 & 458752));
                        lu4Var3 = lu4Var8;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 3072;
                o9Var2 = o9Var;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str2 = str;
                        if (ra3Var.f(str2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z83Var4 = z83Var2;
                            if (ra3Var.h(z83Var4)) {
                                i11 = 131072;
                            } else {
                                i11 = ShadeBlockUserService.DISABLE_EXPAND;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            p93Var2 = p93Var;
                            if (ra3Var.h(p93Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i3 |= i12;
                        } else {
                            p93Var2 = p93Var;
                        }
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i3 & 1, z)) {
                            if (i13 != 0) {
                                lu4Var4 = iu4.b;
                            } else {
                                lu4Var4 = lu4Var2;
                            }
                            lo8Var = wk1.a;
                            if (i4 != 0) {
                                objO2 = ra3Var.O();
                                if (objO2 == lo8Var) {
                                    objO2 = yj.W;
                                    ra3Var.k0(objO2);
                                }
                                z83Var3 = (z83) objO2;
                            }
                            if (i6 != 0) {
                                o9Var4 = ro3.V;
                            } else {
                                o9Var4 = o9Var2;
                            }
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO = ra3Var.O();
                                if (objO == lo8Var) {
                                    objO = yj.X;
                                    ra3Var.k0(objO);
                                }
                                z83 z83Var12 = z83Var3;
                                z83Var6 = (z83) objO;
                                z83Var7 = z83Var12;
                            } else {
                                z83Var7 = z83Var3;
                                z83Var6 = z83Var4;
                            }
                            fi7 fi7VarN5 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            int i112 = i3 & 8176;
                            int i113 = i3 >> 3;
                            lu4 lu4Var9 = lu4Var4;
                            a(fi7VarN5, lu4Var9, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i112 | (57344 & i113) | (i113 & 458752));
                            lu4Var3 = lu4Var9;
                            z83Var5 = z83Var7;
                            o9Var3 = o9Var4;
                        } else {
                            ra3Var.U();
                            lu4Var3 = lu4Var2;
                            z83Var5 = z83Var3;
                            o9Var3 = o9Var2;
                            z83Var6 = z83Var4;
                        }
                        str3 = str2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                        }
                    }
                    i3 |= 196608;
                    z83Var4 = z83Var2;
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var13 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var13;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN6 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i114 = i3 & 8176;
                        int i115 = i3 >> 3;
                        lu4 lu4Var10 = lu4Var4;
                        a(fi7VarN6, lu4Var10, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i114 | (57344 & i115) | (i115 & 458752));
                        lu4Var3 = lu4Var10;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 24576;
                str2 = str;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var14 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var14;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN7 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i116 = i3 & 8176;
                        int i117 = i3 >> 3;
                        lu4 lu4Var11 = lu4Var4;
                        a(fi7VarN7, lu4Var11, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i116 | (57344 & i117) | (i117 & 458752));
                        lu4Var3 = lu4Var11;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var15 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var15;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN8 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i118 = i3 & 8176;
                    int i119 = i3 >> 3;
                    lu4 lu4Var12 = lu4Var4;
                    a(fi7VarN8, lu4Var12, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i118 | (57344 & i119) | (i119 & 458752));
                    lu4Var3 = lu4Var12;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 384;
            z83Var3 = z83Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    o9Var2 = o9Var;
                    if (ra3Var.f(o9Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str2 = str;
                        if (ra3Var.f(str2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z83Var4 = z83Var2;
                            if (ra3Var.h(z83Var4)) {
                                i11 = 131072;
                            } else {
                                i11 = ShadeBlockUserService.DISABLE_EXPAND;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            p93Var2 = p93Var;
                            if (ra3Var.h(p93Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i3 |= i12;
                        } else {
                            p93Var2 = p93Var;
                        }
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i3 & 1, z)) {
                            if (i13 != 0) {
                                lu4Var4 = iu4.b;
                            } else {
                                lu4Var4 = lu4Var2;
                            }
                            lo8Var = wk1.a;
                            if (i4 != 0) {
                                objO2 = ra3Var.O();
                                if (objO2 == lo8Var) {
                                    objO2 = yj.W;
                                    ra3Var.k0(objO2);
                                }
                                z83Var3 = (z83) objO2;
                            }
                            if (i6 != 0) {
                                o9Var4 = ro3.V;
                            } else {
                                o9Var4 = o9Var2;
                            }
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO = ra3Var.O();
                                if (objO == lo8Var) {
                                    objO = yj.X;
                                    ra3Var.k0(objO);
                                }
                                z83 z83Var16 = z83Var3;
                                z83Var6 = (z83) objO;
                                z83Var7 = z83Var16;
                            } else {
                                z83Var7 = z83Var3;
                                z83Var6 = z83Var4;
                            }
                            fi7 fi7VarN9 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            int i1110 = i3 & 8176;
                            int i1111 = i3 >> 3;
                            lu4 lu4Var13 = lu4Var4;
                            a(fi7VarN9, lu4Var13, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1110 | (57344 & i1111) | (i1111 & 458752));
                            lu4Var3 = lu4Var13;
                            z83Var5 = z83Var7;
                            o9Var3 = o9Var4;
                        } else {
                            ra3Var.U();
                            lu4Var3 = lu4Var2;
                            z83Var5 = z83Var3;
                            o9Var3 = o9Var2;
                            z83Var6 = z83Var4;
                        }
                        str3 = str2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                        }
                    }
                    i3 |= 196608;
                    z83Var4 = z83Var2;
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var17 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var17;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN10 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i1112 = i3 & 8176;
                        int i1113 = i3 >> 3;
                        lu4 lu4Var14 = lu4Var4;
                        a(fi7VarN10, lu4Var14, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1112 | (57344 & i1113) | (i1113 & 458752));
                        lu4Var3 = lu4Var14;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 24576;
                str2 = str;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var18 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var18;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN11 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i1114 = i3 & 8176;
                        int i1115 = i3 >> 3;
                        lu4 lu4Var15 = lu4Var4;
                        a(fi7VarN11, lu4Var15, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1114 | (57344 & i1115) | (i1115 & 458752));
                        lu4Var3 = lu4Var15;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var19 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var19;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN12 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i1116 = i3 & 8176;
                    int i1117 = i3 >> 3;
                    lu4 lu4Var16 = lu4Var4;
                    a(fi7VarN12, lu4Var16, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1116 | (57344 & i1117) | (i1117 & 458752));
                    lu4Var3 = lu4Var16;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 3072;
            o9Var2 = o9Var;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (ra3Var.f(str2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var110 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var110;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN13 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i1118 = i3 & 8176;
                        int i1119 = i3 >> 3;
                        lu4 lu4Var17 = lu4Var4;
                        a(fi7VarN13, lu4Var17, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1118 | (57344 & i1119) | (i1119 & 458752));
                        lu4Var3 = lu4Var17;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var111 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var111;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN14 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i11110 = i3 & 8176;
                    int i11111 = i3 >> 3;
                    lu4 lu4Var18 = lu4Var4;
                    a(fi7VarN14, lu4Var18, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11110 | (57344 & i11111) | (i11111 & 458752));
                    lu4Var3 = lu4Var18;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 24576;
            str2 = str;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z83Var4 = z83Var2;
                    if (ra3Var.h(z83Var4)) {
                        i11 = 131072;
                    } else {
                        i11 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var112 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var112;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN15 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i11112 = i3 & 8176;
                    int i11113 = i3 >> 3;
                    lu4 lu4Var19 = lu4Var4;
                    a(fi7VarN15, lu4Var19, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11112 | (57344 & i11113) | (i11113 & 458752));
                    lu4Var3 = lu4Var19;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 196608;
            z83Var4 = z83Var2;
            if ((1572864 & i) == 0) {
                p93Var2 = p93Var;
                if (ra3Var.h(p93Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                p93Var2 = p93Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                if (i13 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                lo8Var = wk1.a;
                if (i4 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = yj.W;
                        ra3Var.k0(objO2);
                    }
                    z83Var3 = (z83) objO2;
                }
                if (i6 != 0) {
                    o9Var4 = ro3.V;
                } else {
                    o9Var4 = o9Var2;
                }
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = yj.X;
                        ra3Var.k0(objO);
                    }
                    z83 z83Var113 = z83Var3;
                    z83Var6 = (z83) objO;
                    z83Var7 = z83Var113;
                } else {
                    z83Var7 = z83Var3;
                    z83Var6 = z83Var4;
                }
                fi7 fi7VarN16 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i11114 = i3 & 8176;
                int i11115 = i3 >> 3;
                lu4 lu4Var110 = lu4Var4;
                a(fi7VarN16, lu4Var110, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11114 | (57344 & i11115) | (i11115 & 458752));
                lu4Var3 = lu4Var110;
                z83Var5 = z83Var7;
                o9Var3 = o9Var4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                z83Var5 = z83Var3;
                o9Var3 = o9Var2;
                z83Var6 = z83Var4;
            }
            str3 = str2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
            }
        }
        i3 |= 48;
        lu4Var2 = lu4Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z83Var3 = z83Var;
                if (ra3Var.h(z83Var3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    o9Var2 = o9Var;
                    if (ra3Var.f(o9Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        str2 = str;
                        if (ra3Var.f(str2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z83Var4 = z83Var2;
                            if (ra3Var.h(z83Var4)) {
                                i11 = 131072;
                            } else {
                                i11 = ShadeBlockUserService.DISABLE_EXPAND;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            p93Var2 = p93Var;
                            if (ra3Var.h(p93Var2)) {
                                i12 = 1048576;
                            } else {
                                i12 = 524288;
                            }
                            i3 |= i12;
                        } else {
                            p93Var2 = p93Var;
                        }
                        if ((599187 & i3) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ra3Var.R(i3 & 1, z)) {
                            if (i13 != 0) {
                                lu4Var4 = iu4.b;
                            } else {
                                lu4Var4 = lu4Var2;
                            }
                            lo8Var = wk1.a;
                            if (i4 != 0) {
                                objO2 = ra3Var.O();
                                if (objO2 == lo8Var) {
                                    objO2 = yj.W;
                                    ra3Var.k0(objO2);
                                }
                                z83Var3 = (z83) objO2;
                            }
                            if (i6 != 0) {
                                o9Var4 = ro3.V;
                            } else {
                                o9Var4 = o9Var2;
                            }
                            if (i8 != 0) {
                                str2 = "AnimatedContent";
                            }
                            if (i10 != 0) {
                                objO = ra3Var.O();
                                if (objO == lo8Var) {
                                    objO = yj.X;
                                    ra3Var.k0(objO);
                                }
                                z83 z83Var114 = z83Var3;
                                z83Var6 = (z83) objO;
                                z83Var7 = z83Var114;
                            } else {
                                z83Var7 = z83Var3;
                                z83Var6 = z83Var4;
                            }
                            fi7 fi7VarN17 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            int i11116 = i3 & 8176;
                            int i11117 = i3 >> 3;
                            lu4 lu4Var111 = lu4Var4;
                            a(fi7VarN17, lu4Var111, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11116 | (57344 & i11117) | (i11117 & 458752));
                            lu4Var3 = lu4Var111;
                            z83Var5 = z83Var7;
                            o9Var3 = o9Var4;
                        } else {
                            ra3Var.U();
                            lu4Var3 = lu4Var2;
                            z83Var5 = z83Var3;
                            o9Var3 = o9Var2;
                            z83Var6 = z83Var4;
                        }
                        str3 = str2;
                        m16VarT = ra3Var.t();
                        if (m16VarT != null) {
                            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                        }
                    }
                    i3 |= 196608;
                    z83Var4 = z83Var2;
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var115 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var115;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN18 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i11118 = i3 & 8176;
                        int i11119 = i3 >> 3;
                        lu4 lu4Var112 = lu4Var4;
                        a(fi7VarN18, lu4Var112, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11118 | (57344 & i11119) | (i11119 & 458752));
                        lu4Var3 = lu4Var112;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 24576;
                str2 = str;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var116 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var116;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN19 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i111110 = i3 & 8176;
                        int i111111 = i3 >> 3;
                        lu4 lu4Var113 = lu4Var4;
                        a(fi7VarN19, lu4Var113, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i111110 | (57344 & i111111) | (i111111 & 458752));
                        lu4Var3 = lu4Var113;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var117 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var117;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN110 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i111112 = i3 & 8176;
                    int i111113 = i3 >> 3;
                    lu4 lu4Var114 = lu4Var4;
                    a(fi7VarN110, lu4Var114, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i111112 | (57344 & i111113) | (i111113 & 458752));
                    lu4Var3 = lu4Var114;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 3072;
            o9Var2 = o9Var;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (ra3Var.f(str2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var118 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var118;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN111 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i111114 = i3 & 8176;
                        int i111115 = i3 >> 3;
                        lu4 lu4Var115 = lu4Var4;
                        a(fi7VarN111, lu4Var115, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i111114 | (57344 & i111115) | (i111115 & 458752));
                        lu4Var3 = lu4Var115;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var119 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var119;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN112 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i111116 = i3 & 8176;
                    int i111117 = i3 >> 3;
                    lu4 lu4Var116 = lu4Var4;
                    a(fi7VarN112, lu4Var116, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i111116 | (57344 & i111117) | (i111117 & 458752));
                    lu4Var3 = lu4Var116;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 24576;
            str2 = str;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z83Var4 = z83Var2;
                    if (ra3Var.h(z83Var4)) {
                        i11 = 131072;
                    } else {
                        i11 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var1110 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var1110;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN113 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i111118 = i3 & 8176;
                    int i111119 = i3 >> 3;
                    lu4 lu4Var117 = lu4Var4;
                    a(fi7VarN113, lu4Var117, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i111118 | (57344 & i111119) | (i111119 & 458752));
                    lu4Var3 = lu4Var117;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 196608;
            z83Var4 = z83Var2;
            if ((1572864 & i) == 0) {
                p93Var2 = p93Var;
                if (ra3Var.h(p93Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                p93Var2 = p93Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                if (i13 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                lo8Var = wk1.a;
                if (i4 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = yj.W;
                        ra3Var.k0(objO2);
                    }
                    z83Var3 = (z83) objO2;
                }
                if (i6 != 0) {
                    o9Var4 = ro3.V;
                } else {
                    o9Var4 = o9Var2;
                }
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = yj.X;
                        ra3Var.k0(objO);
                    }
                    z83 z83Var1111 = z83Var3;
                    z83Var6 = (z83) objO;
                    z83Var7 = z83Var1111;
                } else {
                    z83Var7 = z83Var3;
                    z83Var6 = z83Var4;
                }
                fi7 fi7VarN114 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i1111110 = i3 & 8176;
                int i1111111 = i3 >> 3;
                lu4 lu4Var118 = lu4Var4;
                a(fi7VarN114, lu4Var118, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1111110 | (57344 & i1111111) | (i1111111 & 458752));
                lu4Var3 = lu4Var118;
                z83Var5 = z83Var7;
                o9Var3 = o9Var4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                z83Var5 = z83Var3;
                o9Var3 = o9Var2;
                z83Var6 = z83Var4;
            }
            str3 = str2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
            }
        }
        i3 |= 384;
        z83Var3 = z83Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                o9Var2 = o9Var;
                if (ra3Var.f(o9Var2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    str2 = str;
                    if (ra3Var.f(str2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z83Var4 = z83Var2;
                        if (ra3Var.h(z83Var4)) {
                            i11 = 131072;
                        } else {
                            i11 = ShadeBlockUserService.DISABLE_EXPAND;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        p93Var2 = p93Var;
                        if (ra3Var.h(p93Var2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i3 |= i12;
                    } else {
                        p93Var2 = p93Var;
                    }
                    if ((599187 & i3) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ra3Var.R(i3 & 1, z)) {
                        if (i13 != 0) {
                            lu4Var4 = iu4.b;
                        } else {
                            lu4Var4 = lu4Var2;
                        }
                        lo8Var = wk1.a;
                        if (i4 != 0) {
                            objO2 = ra3Var.O();
                            if (objO2 == lo8Var) {
                                objO2 = yj.W;
                                ra3Var.k0(objO2);
                            }
                            z83Var3 = (z83) objO2;
                        }
                        if (i6 != 0) {
                            o9Var4 = ro3.V;
                        } else {
                            o9Var4 = o9Var2;
                        }
                        if (i8 != 0) {
                            str2 = "AnimatedContent";
                        }
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == lo8Var) {
                                objO = yj.X;
                                ra3Var.k0(objO);
                            }
                            z83 z83Var1112 = z83Var3;
                            z83Var6 = (z83) objO;
                            z83Var7 = z83Var1112;
                        } else {
                            z83Var7 = z83Var3;
                            z83Var6 = z83Var4;
                        }
                        fi7 fi7VarN115 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                        int i1111112 = i3 & 8176;
                        int i1111113 = i3 >> 3;
                        lu4 lu4Var119 = lu4Var4;
                        a(fi7VarN115, lu4Var119, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1111112 | (57344 & i1111113) | (i1111113 & 458752));
                        lu4Var3 = lu4Var119;
                        z83Var5 = z83Var7;
                        o9Var3 = o9Var4;
                    } else {
                        ra3Var.U();
                        lu4Var3 = lu4Var2;
                        z83Var5 = z83Var3;
                        o9Var3 = o9Var2;
                        z83Var6 = z83Var4;
                    }
                    str3 = str2;
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                    }
                }
                i3 |= 196608;
                z83Var4 = z83Var2;
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var1113 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var1113;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN116 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i1111114 = i3 & 8176;
                    int i1111115 = i3 >> 3;
                    lu4 lu4Var1110 = lu4Var4;
                    a(fi7VarN116, lu4Var1110, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1111114 | (57344 & i1111115) | (i1111115 & 458752));
                    lu4Var3 = lu4Var1110;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 24576;
            str2 = str;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z83Var4 = z83Var2;
                    if (ra3Var.h(z83Var4)) {
                        i11 = 131072;
                    } else {
                        i11 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var1114 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var1114;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN117 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i1111116 = i3 & 8176;
                    int i1111117 = i3 >> 3;
                    lu4 lu4Var1111 = lu4Var4;
                    a(fi7VarN117, lu4Var1111, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1111116 | (57344 & i1111117) | (i1111117 & 458752));
                    lu4Var3 = lu4Var1111;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 196608;
            z83Var4 = z83Var2;
            if ((1572864 & i) == 0) {
                p93Var2 = p93Var;
                if (ra3Var.h(p93Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                p93Var2 = p93Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                if (i13 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                lo8Var = wk1.a;
                if (i4 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = yj.W;
                        ra3Var.k0(objO2);
                    }
                    z83Var3 = (z83) objO2;
                }
                if (i6 != 0) {
                    o9Var4 = ro3.V;
                } else {
                    o9Var4 = o9Var2;
                }
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = yj.X;
                        ra3Var.k0(objO);
                    }
                    z83 z83Var1115 = z83Var3;
                    z83Var6 = (z83) objO;
                    z83Var7 = z83Var1115;
                } else {
                    z83Var7 = z83Var3;
                    z83Var6 = z83Var4;
                }
                fi7 fi7VarN118 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i1111118 = i3 & 8176;
                int i1111119 = i3 >> 3;
                lu4 lu4Var1112 = lu4Var4;
                a(fi7VarN118, lu4Var1112, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i1111118 | (57344 & i1111119) | (i1111119 & 458752));
                lu4Var3 = lu4Var1112;
                z83Var5 = z83Var7;
                o9Var3 = o9Var4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                z83Var5 = z83Var3;
                o9Var3 = o9Var2;
                z83Var6 = z83Var4;
            }
            str3 = str2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
            }
        }
        i3 |= 3072;
        o9Var2 = o9Var;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                str2 = str;
                if (ra3Var.f(str2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z83Var4 = z83Var2;
                    if (ra3Var.h(z83Var4)) {
                        i11 = 131072;
                    } else {
                        i11 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    p93Var2 = p93Var;
                    if (ra3Var.h(p93Var2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i3 |= i12;
                } else {
                    p93Var2 = p93Var;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var.R(i3 & 1, z)) {
                    if (i13 != 0) {
                        lu4Var4 = iu4.b;
                    } else {
                        lu4Var4 = lu4Var2;
                    }
                    lo8Var = wk1.a;
                    if (i4 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = yj.W;
                            ra3Var.k0(objO2);
                        }
                        z83Var3 = (z83) objO2;
                    }
                    if (i6 != 0) {
                        o9Var4 = ro3.V;
                    } else {
                        o9Var4 = o9Var2;
                    }
                    if (i8 != 0) {
                        str2 = "AnimatedContent";
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = yj.X;
                            ra3Var.k0(objO);
                        }
                        z83 z83Var1116 = z83Var3;
                        z83Var6 = (z83) objO;
                        z83Var7 = z83Var1116;
                    } else {
                        z83Var7 = z83Var3;
                        z83Var6 = z83Var4;
                    }
                    fi7 fi7VarN119 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                    int i11111110 = i3 & 8176;
                    int i11111111 = i3 >> 3;
                    lu4 lu4Var1113 = lu4Var4;
                    a(fi7VarN119, lu4Var1113, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11111110 | (57344 & i11111111) | (i11111111 & 458752));
                    lu4Var3 = lu4Var1113;
                    z83Var5 = z83Var7;
                    o9Var3 = o9Var4;
                } else {
                    ra3Var.U();
                    lu4Var3 = lu4Var2;
                    z83Var5 = z83Var3;
                    o9Var3 = o9Var2;
                    z83Var6 = z83Var4;
                }
                str3 = str2;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
                }
            }
            i3 |= 196608;
            z83Var4 = z83Var2;
            if ((1572864 & i) == 0) {
                p93Var2 = p93Var;
                if (ra3Var.h(p93Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                p93Var2 = p93Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                if (i13 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                lo8Var = wk1.a;
                if (i4 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = yj.W;
                        ra3Var.k0(objO2);
                    }
                    z83Var3 = (z83) objO2;
                }
                if (i6 != 0) {
                    o9Var4 = ro3.V;
                } else {
                    o9Var4 = o9Var2;
                }
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = yj.X;
                        ra3Var.k0(objO);
                    }
                    z83 z83Var1117 = z83Var3;
                    z83Var6 = (z83) objO;
                    z83Var7 = z83Var1117;
                } else {
                    z83Var7 = z83Var3;
                    z83Var6 = z83Var4;
                }
                fi7 fi7VarN1110 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i11111112 = i3 & 8176;
                int i11111113 = i3 >> 3;
                lu4 lu4Var1114 = lu4Var4;
                a(fi7VarN1110, lu4Var1114, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11111112 | (57344 & i11111113) | (i11111113 & 458752));
                lu4Var3 = lu4Var1114;
                z83Var5 = z83Var7;
                o9Var3 = o9Var4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                z83Var5 = z83Var3;
                o9Var3 = o9Var2;
                z83Var6 = z83Var4;
            }
            str3 = str2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
            }
        }
        i3 |= 24576;
        str2 = str;
        i10 = i2 & 32;
        if (i10 != 0) {
            if ((196608 & i) == 0) {
                z83Var4 = z83Var2;
                if (ra3Var.h(z83Var4)) {
                    i11 = 131072;
                } else {
                    i11 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i3 |= i11;
            }
            if ((1572864 & i) == 0) {
                p93Var2 = p93Var;
                if (ra3Var.h(p93Var2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i3 |= i12;
            } else {
                p93Var2 = p93Var;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var.R(i3 & 1, z)) {
                if (i13 != 0) {
                    lu4Var4 = iu4.b;
                } else {
                    lu4Var4 = lu4Var2;
                }
                lo8Var = wk1.a;
                if (i4 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = yj.W;
                        ra3Var.k0(objO2);
                    }
                    z83Var3 = (z83) objO2;
                }
                if (i6 != 0) {
                    o9Var4 = ro3.V;
                } else {
                    o9Var4 = o9Var2;
                }
                if (i8 != 0) {
                    str2 = "AnimatedContent";
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = yj.X;
                        ra3Var.k0(objO);
                    }
                    z83 z83Var1118 = z83Var3;
                    z83Var6 = (z83) objO;
                    z83Var7 = z83Var1118;
                } else {
                    z83Var7 = z83Var3;
                    z83Var6 = z83Var4;
                }
                fi7 fi7VarN1111 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
                int i11111114 = i3 & 8176;
                int i11111115 = i3 >> 3;
                lu4 lu4Var1115 = lu4Var4;
                a(fi7VarN1111, lu4Var1115, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11111114 | (57344 & i11111115) | (i11111115 & 458752));
                lu4Var3 = lu4Var1115;
                z83Var5 = z83Var7;
                o9Var3 = o9Var4;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var2;
                z83Var5 = z83Var3;
                o9Var3 = o9Var2;
                z83Var6 = z83Var4;
            }
            str3 = str2;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
            }
        }
        i3 |= 196608;
        z83Var4 = z83Var2;
        if ((1572864 & i) == 0) {
            p93Var2 = p93Var;
            if (ra3Var.h(p93Var2)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i3 |= i12;
        } else {
            p93Var2 = p93Var;
        }
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var.R(i3 & 1, z)) {
            if (i13 != 0) {
                lu4Var4 = iu4.b;
            } else {
                lu4Var4 = lu4Var2;
            }
            lo8Var = wk1.a;
            if (i4 != 0) {
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = yj.W;
                    ra3Var.k0(objO2);
                }
                z83Var3 = (z83) objO2;
            }
            if (i6 != 0) {
                o9Var4 = ro3.V;
            } else {
                o9Var4 = o9Var2;
            }
            if (i8 != 0) {
                str2 = "AnimatedContent";
            }
            if (i10 != 0) {
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = yj.X;
                    ra3Var.k0(objO);
                }
                z83 z83Var1119 = z83Var3;
                z83Var6 = (z83) objO;
                z83Var7 = z83Var1119;
            } else {
                z83Var7 = z83Var3;
                z83Var6 = z83Var4;
            }
            fi7 fi7VarN1112 = lu9.n(obj, str2, ra3Var, (i3 & 14) | ((i3 >> 9) & 112), 0);
            int i11111116 = i3 & 8176;
            int i11111117 = i3 >> 3;
            lu4 lu4Var1116 = lu4Var4;
            a(fi7VarN1112, lu4Var1116, z83Var7, o9Var4, z83Var6, p93Var2, ra3Var, i11111116 | (57344 & i11111117) | (i11111117 & 458752));
            lu4Var3 = lu4Var1116;
            z83Var5 = z83Var7;
            o9Var3 = o9Var4;
        } else {
            ra3Var.U();
            lu4Var3 = lu4Var2;
            z83Var5 = z83Var3;
            o9Var3 = o9Var2;
            z83Var6 = z83Var4;
        }
        str3 = str2;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new zj(obj, lu4Var3, z83Var5, o9Var3, str3, z83Var6, p93Var, i, i2);
        }
    }

    public static final void c(fi7 fi7Var, lu4 lu4Var, z83 z83Var, o9 o9Var, z83 z83Var2, z83 z83Var3, p93 p93Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ji5 ji5Var;
        ai7 ai7Var;
        Object obj;
        hy4 hy4Var;
        ai7 ai7Var2;
        tw6 tw6Var;
        tw6 tw6Var2;
        ai7 ai7VarK;
        ra3 ra3Var3;
        boolean z;
        int i2;
        int i3;
        ra3Var.c0(1935038908);
        int i4 = (i & 6) == 0 ? (ra3Var.f(fi7Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var.f(o9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= ra3Var.h(z83Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var.h(z83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        p93 p93Var2 = p93Var;
        if ((1572864 & i) == 0) {
            i4 |= ra3Var.h(p93Var2) ? 1048576 : 524288;
        }
        if (ra3Var.R(i4 & 1, (599187 & i4) != 599186)) {
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new sk(fi7Var, o9Var);
                ra3Var.k0(objO);
            }
            sk skVar = (sk) objO;
            boolean z3 = i5 == 4;
            Object objO2 = ra3Var.O();
            Object obj2 = objO2;
            if (z3 || objO2 == lo8Var) {
                Object[] objArr = {fi7Var.a.u()};
                tw6 tw6Var3 = new tw6();
                tw6Var3.addAll(bt.I(objArr));
                ra3Var.k0(tw6Var3);
                obj2 = tw6Var3;
            }
            tw6 tw6Var4 = (tw6) obj2;
            ji5 ji5Var2 = fi7Var.e;
            ji5 ji5Var3 = fi7Var.d;
            int i6 = i4;
            p00 p00Var = fi7Var.a;
            boolean zF = ra3Var.f(ji5Var2.getValue()) | (i5 == 4);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                long[] jArr = rb6.a;
                objO3 = new hy4();
                ra3Var.k0(objO3);
            }
            hy4 hy4Var2 = (hy4) objO3;
            if (!tw6Var4.contains(p00Var.u())) {
                tw6Var4.clear();
                tw6Var4.add(p00Var.u());
            }
            if (oz3.d(p00Var.u(), ji5Var3.getValue()) && ji5Var2.getValue() == null) {
                if (tw6Var4.size() != 1 || !oz3.d(tw6Var4.get(0), p00Var.u())) {
                    tw6Var4.clear();
                    tw6Var4.add(p00Var.u());
                }
                if (hy4Var2.e != 1 || hy4Var2.c(p00Var.u())) {
                    hy4Var2.a();
                }
                skVar.b = o9Var;
            }
            Object value = ji5Var2.getValue();
            if (value == null || value.equals(p00Var.u())) {
                ji5Var = ji5Var3;
            } else {
                ListIterator listIterator = tw6Var4.listIterator();
                int i7 = 0;
                while (true) {
                    hk3 hk3Var = (hk3) listIterator;
                    if (!hk3Var.hasNext()) {
                        ji5Var = ji5Var3;
                        i3 = -1;
                        break;
                    }
                    ji5Var = ji5Var3;
                    if (oz3.d(z83Var2.n(hk3Var.next()), z83Var2.n(value))) {
                        i3 = i7;
                        break;
                    } else {
                        i7++;
                        ji5Var3 = ji5Var;
                    }
                }
                if (i3 == -1) {
                    tw6Var4.add(value);
                } else if (!oz3.d(tw6Var4.get(i3), value)) {
                    tw6Var4.set(i3, value);
                }
            }
            if (!oz3.d(p00Var.u(), ji5Var.getValue())) {
                ListIterator listIterator2 = tw6Var4.listIterator();
                int i8 = 0;
                while (true) {
                    hk3 hk3Var2 = (hk3) listIterator2;
                    if (!hk3Var2.hasNext()) {
                        i2 = -1;
                        break;
                    } else {
                        if (oz3.d(z83Var2.n(hk3Var2.next()), z83Var2.n(ji5Var.getValue()))) {
                            i2 = i8;
                            break;
                        }
                        i8++;
                    }
                }
                if (i2 == -1) {
                    tw6Var4.add(ji5Var.getValue());
                } else if (!oz3.d(tw6Var4.get(i2), ji5Var.getValue()) || i2 != tw6Var4.size() - 1) {
                    oz3.d(ji5Var.getValue(), tw6Var4.get(i2));
                    tw6Var4.remove(i2);
                    tw6Var4.add(ji5Var.getValue());
                }
            }
            Object value2 = ji5Var2.getValue();
            boolean zF2 = ra3Var.f(value2);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == lo8Var) {
                objO4 = value2 != null ? new kk5(skVar, ji5Var.getValue(), value2) : null;
                ra3Var.k0(objO4);
            }
            kk5 kk5Var = (kk5) objO4;
            boolean zF3 = ra3Var.f(kk5Var) | ((i6 & 458752) == 131072);
            Object objO5 = ra3Var.O();
            if (!zF3 && objO5 != lo8Var) {
                obj = objO5;
                ai7Var = null;
            } else if (kk5Var != null && z83Var3.n(kk5Var) != null) {
                e83.s();
                return;
            } else {
                ai7Var = null;
                ra3Var.k0(null);
                obj = null;
            }
            if (obj != null) {
                e83.s();
                return;
            }
            if (hy4Var2.b(ji5Var.getValue()) && hy4Var2.b(p00Var.u()) && (value2 == null || hy4Var2.b(value2))) {
                ra3Var.a0(-297322234);
                ra3Var.p(false);
                hy4Var = hy4Var2;
                ai7Var2 = ai7Var;
                tw6Var = tw6Var4;
            } else {
                ra3Var.a0(-302069574);
                hy4Var2.a();
                int size = tw6Var4.size();
                int i9 = 0;
                while (i9 < size) {
                    int i10 = size;
                    Object obj3 = tw6Var4.get(i9);
                    hy4 hy4Var3 = hy4Var2;
                    hy4Var3.m(obj3, i29.c(427839334, new hk(obj3, fi7Var, kk5Var, z83Var, skVar, tw6Var4, p93Var2), ra3Var));
                    i9++;
                    tw6Var4 = tw6Var4;
                    hy4Var2 = hy4Var3;
                    size = i10;
                    ai7Var = ai7Var;
                    p93Var2 = p93Var;
                }
                hy4Var = hy4Var2;
                ai7Var2 = ai7Var;
                tw6Var = tw6Var4;
                ra3Var.p(false);
            }
            boolean zF4 = ra3Var.f(fi7Var.f()) | ra3Var.f(skVar) | ra3Var.f(ji5Var2.getValue());
            Object objO6 = ra3Var.O();
            if (zF4 || objO6 == lo8Var) {
                objO6 = (bp1) z83Var.n(skVar);
                ra3Var.k0(objO6);
            }
            bp1 bp1Var = (bp1) objO6;
            fi7 fi7Var2 = skVar.a;
            boolean zF5 = ra3Var.f(skVar);
            Object objO7 = ra3Var.O();
            if (zF5 || objO7 == lo8Var) {
                objO7 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO7);
            }
            oy4 oy4Var = (oy4) objO7;
            oy4 oy4VarN = a5a.n(bp1Var.d, ra3Var);
            if (oz3.d(fi7Var2.a.u(), fi7Var2.d.getValue())) {
                oy4Var.setValue(Boolean.FALSE);
            } else if (oy4VarN.getValue() != null) {
                oy4Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
            lu4 lu4VarF = iu4.b;
            if (zBooleanValue) {
                ra3Var.a0(1353077497);
                tw6Var2 = tw6Var;
                ra3 ra3Var4 = ra3Var;
                ai7VarK = lu9.k(skVar.a, hv9.h, null, ra3Var4, 0, 2);
                boolean zF6 = ra3Var4.f(ai7VarK);
                Object objO8 = ra3Var4.O();
                if (zF6 || objO8 == lo8Var) {
                    qt6 qt6Var = (qt6) oy4VarN.getValue();
                    if (qt6Var == null || qt6Var.a) {
                        lu4VarF = ln8.f(lu4VarF);
                    }
                    lu4 lu4Var2 = lu4VarF;
                    ra3Var4.k0(lu4Var2);
                    objO8 = lu4Var2;
                }
                lu4VarF = (lu4) objO8;
                ra3Var4.p(false);
                ra3Var3 = ra3Var4;
            } else {
                ra3 ra3Var5 = ra3Var;
                tw6Var2 = tw6Var;
                ra3Var5.a0(1353343539);
                ra3Var5.p(false);
                ai7VarK = ai7Var2;
                ra3Var3 = ra3Var5;
            }
            lu4 lu4VarC = lu4Var.c(lu4VarF.c(new ok(ai7VarK, oy4VarN, skVar)));
            Object objO9 = ra3Var3.O();
            if (objO9 == lo8Var) {
                objO9 = new kk(skVar);
                ra3Var3.k0(objO9);
            }
            kk kkVar = (kk) objO9;
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarC);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(u64.M0);
            } else {
                ra3Var3.n0();
            }
            t58.e(m7a.a0, ra3Var3, kkVar);
            t58.e(m7a.Z, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var = m7a.b0;
            if (ra3Var3.S) {
                ra3Var3.b(xj1Var, numValueOf);
            }
            t58.d(ra3Var3);
            t58.e(m7a.Y, ra3Var3, lu4VarD);
            ra3Var3.a0(758586195);
            int size2 = tw6Var2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Object obj4 = tw6Var2.get(i11);
                ra3Var3.Y(1420119555, z83Var2.n(obj4));
                n93 n93Var = (n93) hy4Var.g(obj4);
                if (n93Var == null) {
                    ra3Var3.a0(1074069702);
                    z = false;
                } else {
                    z = false;
                    ra3Var3.a0(1420120731);
                    n93Var.k(ra3Var3, 0);
                }
                ra3Var3.p(z);
                ra3Var3.p(z);
            }
            ra3Var3.p(false);
            ra3Var3.p(true);
            ra3Var2 = ra3Var3;
        } else {
            z83Var = z83Var;
            ra3 ra3Var6 = ra3Var;
            ra3Var6.U();
            ra3Var2 = ra3Var6;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new bk(fi7Var, lu4Var, z83Var, o9Var, z83Var2, z83Var3, p93Var, i);
        }
    }

    public static qt6 d(int i) {
        return new qt6((i & 1) != 0, ik.W);
    }

    public static final void e(String str) {
        String strSubstring = str.length() <= 127 ? str : null;
        if (strSubstring == null) {
            strSubstring = str.substring(0, 127);
        }
        Trace.beginSection(strSubstring);
    }

    public static final kt3 f() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Cast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.h(3.0f, 6.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.g(-5.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(2.14f, 14.09f);
        bj5VarK.e(-0.6f, -0.1f, -1.14f, 0.39f, -1.14f, 1.0f);
        bj5VarK.e(0.0f, 0.49f, 0.36f, 0.9f, 0.85f, 0.98f);
        bj5VarK.e(2.08f, 0.36f, 3.72f, 2.0f, 4.08f, 4.08f);
        bj5VarK.e(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f);
        bj5VarK.e(0.61f, 0.0f, 1.09f, -0.54f, 1.0f, -1.14f);
        bj5VarK.e(-0.48f, -2.96f, -2.82f, -5.29f, -5.77f, -5.77f);
        bj5VarK.c();
        bj5VarK.j(1.0f, 18.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(3.0f);
        bj5VarK.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarK.c();
        bj5VarK.j(2.1f, 10.05f);
        bj5VarK.e(-0.59f, -0.05f, -1.1f, 0.41f, -1.1f, 1.0f);
        bj5VarK.e(0.0f, 0.51f, 0.38f, 0.94f, 0.88f, 0.99f);
        bj5VarK.e(4.27f, 0.41f, 7.67f, 3.81f, 8.08f, 8.08f);
        bj5VarK.e(0.05f, 0.5f, 0.48f, 0.87f, 0.99f, 0.87f);
        bj5VarK.e(0.6f, 0.0f, 1.06f, -0.52f, 1.0f, -1.11f);
        bj5VarK.e(-0.53f, -5.19f, -4.66f, -9.31f, -9.85f, -9.83f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 g() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Looks6", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(11.0f, 17.0f, 2.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5VarV.o(-2.0f);
        bj5VarV.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.C(bj5VarV, -2.0f, 11.0f, 9.0f, 4.0f);
        bj5VarV.h(15.0f, 7.0f);
        bj5VarV.g(-4.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
        bj5VarV.o(6.0f);
        bj5VarV.e(0.0f, 1.11f, 0.9f, 2.0f, 2.0f, 2.0f);
        uq1.t(bj5VarV, 11.0f, 13.0f, 2.0f, 2.0f);
        uq1.y(bj5VarV, -2.0f, -2.0f, 19.0f, 3.0f);
        bj5VarV.h(5.0f, 3.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV.o(14.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(14.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.h(21.0f, 5.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarV, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5VarV, 5.0f, 5.0f, 14.0f, 14.0f);
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static int h(double d) {
        if (Double.isNaN(d)) {
            ev2.o("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static int i(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        ev2.o("Cannot round NaN value.");
        return 0;
    }

    public static long j(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        ev2.o("Cannot round NaN value.");
        return 0L;
    }
}
