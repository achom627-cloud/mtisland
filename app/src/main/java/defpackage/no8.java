package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import com.pryshedko.mtisland.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class no8 {
    public static final ij1 a = new ij1(-1789289185, false, new lj1(9));
    public static final ij1 b = new ij1(-1609850896, false, new sj1(22));
    public static final ij1 c = new ij1(-271049447, false, new sj1(23));

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void a(k21 k21Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        m16 m16VarT;
        boolean z5;
        qx0 qx0Var;
        Object obj;
        oy4 oy4VarC;
        tc1 tc1Var;
        boolean zF;
        Object objO;
        boolean zH;
        Object objO2;
        int i3;
        boolean zH2;
        Object objO3;
        int i4;
        boolean zH3;
        Object objO4;
        k21Var.getClass();
        ra3Var.c0(3357861);
        int i5 = i | (ra3Var.h(k21Var) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i5 |= ra3Var.g(z2) ? 32 : 16;
            }
            if ((i5 & 19) != 18) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i5 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                qx0Var = (qx0) ra3Var.j(xq7.b);
                obj = (Context) ra3Var.j(id.b);
                ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
                int i7 = i5;
                boolean zD = j89.d(ra3Var);
                oy4VarC = a5a.c(qx0Var.E, ra3Var);
                tc1Var = (tc1) oy4VarC.getValue();
                if (tc1Var == null) {
                    tc1Var = new tc1(td1.V, 0L, "", null, kr2.U, false);
                }
                Object value = oy4VarC.getValue();
                zF = ra3Var.f(oy4VarC) | ((i7 & 112) == 32) | ra3Var.h(qx0Var);
                objO = ra3Var.O();
                Object obj2 = wk1.a;
                if (zF || objO == obj2) {
                    Object erVar = new er(oy4VarC, z5, qx0Var, null, 2);
                    ra3Var.k0(erVar);
                    objO = erVar;
                }
                f79.c((n93) objO, ra3Var, value);
                float f = ed0Var.r;
                float f2 = ed0Var.s;
                zH = ra3Var.h(tc1Var) | ra3Var.h(obj) | ra3Var.h(qx0Var);
                objO2 = ra3Var.O();
                i3 = 12;
                if (zH || objO2 == obj2) {
                    objO2 = new e5(i3, tc1Var, obj, qx0Var);
                    ra3Var.k0(objO2);
                }
                x83 x83Var = (x83) objO2;
                zH2 = ra3Var.h(qx0Var);
                objO3 = ra3Var.O();
                i4 = 5;
                if (zH2 || objO3 == obj2) {
                    objO3 = new zq(qx0Var, i4);
                    ra3Var.k0(objO3);
                }
                z83 z83Var = (z83) objO3;
                zH3 = ra3Var.h(qx0Var);
                objO4 = ra3Var.O();
                if (zH3 || objO4 == obj2) {
                    objO4 = new oz(qx0Var, i4);
                    ra3Var.k0(objO4);
                }
                g77 g77Var = k21.h1;
                po8.b(zD, f, f2, f, k21Var, tc1Var, x83Var, z83Var, (x83) objO4, ra3Var, (57344 & (i7 << 12)) | 294912);
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new kd0(k21Var, z4, i, i2, 1);
            }
        }
        i5 |= 48;
        z2 = z;
        if ((i5 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i5 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            qx0Var = (qx0) ra3Var.j(xq7.b);
            obj = (Context) ra3Var.j(id.b);
            ed0 ed0Var2 = (ed0) ra3Var.j(xq7.c);
            int i8 = i5;
            boolean zD2 = j89.d(ra3Var);
            oy4VarC = a5a.c(qx0Var.E, ra3Var);
            tc1Var = (tc1) oy4VarC.getValue();
            if (tc1Var == null) {
                tc1Var = new tc1(td1.V, 0L, "", null, kr2.U, false);
            }
            Object value2 = oy4VarC.getValue();
            zF = ra3Var.f(oy4VarC) | ((i8 & 112) == 32) | ra3Var.h(qx0Var);
            objO = ra3Var.O();
            Object obj3 = wk1.a;
            if (zF) {
                Object erVar2 = new er(oy4VarC, z5, qx0Var, null, 2);
                ra3Var.k0(erVar2);
                objO = erVar2;
            } else {
                Object erVar3 = new er(oy4VarC, z5, qx0Var, null, 2);
                ra3Var.k0(erVar3);
                objO = erVar3;
            }
            f79.c((n93) objO, ra3Var, value2);
            float f3 = ed0Var2.r;
            float f4 = ed0Var2.s;
            zH = ra3Var.h(tc1Var) | ra3Var.h(obj) | ra3Var.h(qx0Var);
            objO2 = ra3Var.O();
            i3 = 12;
            if (zH) {
                objO2 = new e5(i3, tc1Var, obj, qx0Var);
                ra3Var.k0(objO2);
            } else {
                objO2 = new e5(i3, tc1Var, obj, qx0Var);
                ra3Var.k0(objO2);
            }
            x83 x83Var2 = (x83) objO2;
            zH2 = ra3Var.h(qx0Var);
            objO3 = ra3Var.O();
            i4 = 5;
            if (zH2) {
                objO3 = new zq(qx0Var, i4);
                ra3Var.k0(objO3);
            } else {
                objO3 = new zq(qx0Var, i4);
                ra3Var.k0(objO3);
            }
            z83 z83Var2 = (z83) objO3;
            zH3 = ra3Var.h(qx0Var);
            objO4 = ra3Var.O();
            if (zH3) {
                objO4 = new oz(qx0Var, i4);
                ra3Var.k0(objO4);
            } else {
                objO4 = new oz(qx0Var, i4);
                ra3Var.k0(objO4);
            }
            g77 g77Var2 = k21.h1;
            po8.b(zD2, f3, f4, f3, k21Var, tc1Var, x83Var2, z83Var2, (x83) objO4, ra3Var, (57344 & (i8 << 12)) | 294912);
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new kd0(k21Var, z4, i, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012f  */
    /* JADX WARN: Code duplicated, block: B:109:0x013c  */
    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:113:0x014d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0171  */
    /* JADX WARN: Code duplicated, block: B:128:0x017e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0188  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0192 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x0194  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01da  */
    /* JADX WARN: Code duplicated, block: B:154:0x0203  */
    /* JADX WARN: Code duplicated, block: B:160:0x0210  */
    /* JADX WARN: Code duplicated, block: B:163:0x0227 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0230  */
    /* JADX WARN: Code duplicated, block: B:169:0x025e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0272  */
    /* JADX WARN: Code duplicated, block: B:183:0x0297  */
    /* JADX WARN: Code duplicated, block: B:184:0x029d  */
    /* JADX WARN: Code duplicated, block: B:187:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:188:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:192:0x032d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0339  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [o93] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r9v0, types: [ra3] */
    /* JADX WARN: Type inference failed for: r9v1, types: [ra3] */
    /* JADX WARN: Type inference failed for: r9v3, types: [ra3] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final void b(final k21 k21Var, final boolean z, int i, z83 z83Var, boolean z2, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        z83 z83Var2;
        int i7;
        int i8;
        boolean z3;
        int i9;
        boolean z4;
        final z83 z83Var3;
        final boolean z5;
        final int i10;
        ?? r9;
        m16 m16VarT;
        Object obj;
        pg1 pg1Var;
        Context context;
        int i11;
        boolean z6;
        Object objO;
        er3 er3Var;
        boolean z7;
        Object objO2;
        boolean z8;
        int i12;
        boolean z9;
        Object objO3;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objO4;
        boolean zE;
        Object objO5;
        int iG;
        List listF;
        int iG2;
        boolean zE2;
        Object objO6;
        List listG;
        int iIntValue;
        String strC;
        String strC2;
        String strC3;
        boolean z13;
        boolean zF;
        Object objO7;
        ?? r10;
        fr0 fr0Var;
        int iOrdinal;
        ?? r0;
        int i13;
        int i14;
        ?? r15;
        Object objO8;
        ?? r11 = ra3Var;
        k21Var.getClass();
        boolean z14 = k21Var.w0;
        long j = k21Var.K0;
        long j2 = k21Var.J0;
        r11.c0(1739975850);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? r11.f(k21Var) : r11.h(k21Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= r11.g(z) ? 32 : 16;
        }
        int i15 = i3 & 4;
        if (i15 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= r11.d(i5) ? 256 : 128;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    z83Var2 = z83Var;
                    if (r11.h(z83Var2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 16;
                if (i8 != 0) {
                    if ((i2 & 24576) == 0) {
                        z3 = z2;
                        if (r11.g(z3)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 9363) != 9362) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (r11.R(i4 & 1, z4)) {
                        if (i15 != 0) {
                            i5 = 2;
                        }
                        obj = wk1.a;
                        if (i6 != 0) {
                            objO8 = r11.O();
                            if (objO8 == obj) {
                                objO8 = new ib4(11);
                                r11.k0(objO8);
                            }
                            z83Var2 = (z83) objO8;
                        }
                        if (i8 != 0) {
                            z3 = true;
                        }
                        pg1Var = (pg1) r11.j(xq7.a);
                        context = (Context) r11.j(id.b);
                        i11 = i4 & 14;
                        int i16 = i4;
                        if (i11 != 4 || ((i16 & 8) != 0 && r11.f(k21Var))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO = r11.O();
                        er3Var = er3.Z;
                        if (z6 || objO == obj) {
                            if (z14) {
                                objO = k21Var.F0;
                            } else {
                                objO = er3Var;
                            }
                            r11.k0(objO);
                        }
                        er3 er3Var2 = (er3) objO;
                        if (i11 != 4 || ((i16 & 8) != 0 && r11.f(k21Var))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO2 = r11.O();
                        if (z7 || objO2 == obj) {
                            if (z14) {
                                objO2 = k21Var.G0;
                            } else {
                                objO2 = er3Var;
                            }
                            r11.k0(objO2);
                        }
                        er3 er3Var3 = (er3) objO2;
                        if (i11 != 4 || ((i16 & 8) != 0 && r11.f(k21Var))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean zF2 = z8 | r11.f(pg1Var);
                        i12 = i16 & 112;
                        if (i12 == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z15 = zF2 | z9;
                        objO3 = r11.O();
                        if (!z15 || objO3 == obj) {
                        }
                        long j3 = ((ef1) objO3).a;
                        if (i11 != 4 || ((i16 & 8) != 0 && r11.f(k21Var))) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zF3 = z10 | r11.f(pg1Var);
                        if (i12 == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z11 | zF3;
                        objO4 = r11.O();
                        if (z12 || objO4 == obj) {
                            objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                        }
                        long j4 = ((ef1) objO4).a;
                        zE = r11.e(j2);
                        objO5 = r11.O();
                        iG = R.drawable.ic_landscape;
                        if (zE || objO5 == obj) {
                            listF = ym1.f(k21Var);
                            if (listF != null) {
                                iG2 = n39.g(j2, listF);
                            } else {
                                iG2 = R.drawable.ic_landscape;
                            }
                            objO5 = Integer.valueOf(iG2);
                            r11.k0(objO5);
                        }
                        int iIntValue2 = ((Number) objO5).intValue();
                        zE2 = r11.e(j);
                        objO6 = r11.O();
                        if (zE2 || objO6 == obj) {
                            listG = ym1.g(k21Var);
                            if (listG != null) {
                                iG = n39.g(j, listG);
                            }
                            objO6 = Integer.valueOf(iG);
                            r11.k0(objO6);
                        }
                        iIntValue = ((Number) objO6).intValue();
                        strC = p6a.c(R.string.capsule_demo_player_app, r11);
                        strC2 = p6a.c(R.string.capsule_demo_person, r11);
                        strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                        if (i11 != 4 || ((i16 & 8) != 0 && r11.f(k21Var))) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                        objO7 = r11.O();
                        if (!zF || objO7 == obj) {
                            r10 = 0;
                            fr0 fr0Var2 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                            r11.k0(fr0Var2);
                            objO7 = fr0Var2;
                        } else {
                            r10 = 0;
                        }
                        fr0Var = (fr0) objO7;
                        List list = cs4.a;
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5 && iOrdinal != 14 && iOrdinal != 15) {
                            switch (iOrdinal) {
                                case 9:
                                case 10:
                                case 11:
                                    r0 = 1;
                                    break;
                                default:
                                    r0 = r10;
                                    break;
                            }
                        } else {
                            r0 = 1;
                        }
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, r11, r10);
                        int iHashCode = Long.hashCode(r11.T);
                        qk5 qk5VarL = r11.l();
                        lu4 lu4VarD = x29.d(r11, iu4.b);
                        qk1.h.getClass();
                        r11.e0();
                        if (r11.S) {
                            r11.k(u64.M0);
                        } else {
                            r11.n0();
                        }
                        t58.e(m7a.a0, r11, hh1VarA);
                        t58.e(m7a.Z, r11, qk5VarL);
                        t58.e(m7a.b0, r11, Integer.valueOf(iHashCode));
                        t58.d(r11);
                        t58.e(m7a.Y, r11, lu4VarD);
                        gr3 gr3Var = k21Var.H0;
                        gr3 gr3Var2 = k21Var.I0;
                        boolean z16 = z3;
                        i13 = 4;
                        pq3 pq3Var = k21Var.U0;
                        int i17 = i5;
                        pq3 pq3Var2 = k21Var.V0;
                        if (r0 != 0) {
                            r11.a0(1268277284);
                            ij1 ij1VarC = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                            r11.p(r10);
                            r15 = ij1VarC;
                            i14 = iIntValue;
                        } else {
                            r11.a0(661992317);
                            r11.p(r10);
                            i14 = iIntValue;
                            r15 = r7;
                        }
                        z83 z83Var4 = z83Var2;
                        oj9.a(z, i17, z83Var4, iIntValue2, i14, j3, j4, er3Var2, er3Var3, gr3Var, gr3Var2, pq3Var, pq3Var2, r15, null, r0 != 0 ? fr0Var : null, null, z16, r11, (i16 >> 3) & 1022, (fr0.h << 15) | ((i16 << 9) & 29360128), 81920);
                        ?? r12 = r11;
                        r12.p(true);
                        i10 = i17;
                        z83Var3 = z83Var4;
                        z5 = z16;
                        r9 = r12;
                    } else {
                        r11.U();
                        z83Var3 = z83Var2;
                        z5 = z3;
                        i10 = i5;
                        r9 = r11;
                    }
                    m16VarT = r9.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: bt4
                            @Override // defpackage.n93
                            public final Object k(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                                return mm7.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                z3 = z2;
                if ((i4 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (r11.R(i4 & 1, z4)) {
                    if (i15 != 0) {
                        i5 = 2;
                    }
                    obj = wk1.a;
                    if (i6 != 0) {
                        objO8 = r11.O();
                        if (objO8 == obj) {
                            objO8 = new ib4(11);
                            r11.k0(objO8);
                        }
                        z83Var2 = (z83) objO8;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    pg1Var = (pg1) r11.j(xq7.a);
                    context = (Context) r11.j(id.b);
                    i11 = i4 & 14;
                    int i18 = i4;
                    if (i11 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objO = r11.O();
                    er3Var = er3.Z;
                    if (z6) {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    } else {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    }
                    er3 er3Var4 = (er3) objO;
                    if (i11 != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = r11.O();
                    if (z7) {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    } else {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    }
                    er3 er3Var5 = (er3) objO2;
                    if (i11 != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zF4 = z8 | r11.f(pg1Var);
                    i12 = i18 & 112;
                    if (i12 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z17 = zF4 | z9;
                    objO3 = r11.O();
                    objO3 = !z17 ? j33.b(ym1.i(k21Var, context, pg1Var, z), r11) : j33.b(ym1.i(k21Var, context, pg1Var, z), r11);
                    long j5 = ((ef1) objO3).a;
                    if (i11 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean zF5 = z10 | r11.f(pg1Var);
                    if (i12 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | zF5;
                    objO4 = r11.O();
                    if (z12) {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    } else {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    }
                    long j6 = ((ef1) objO4).a;
                    zE = r11.e(j2);
                    objO5 = r11.O();
                    iG = R.drawable.ic_landscape;
                    if (zE) {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    } else {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    }
                    int iIntValue3 = ((Number) objO5).intValue();
                    zE2 = r11.e(j);
                    objO6 = r11.O();
                    if (zE2) {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    } else {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    }
                    iIntValue = ((Number) objO6).intValue();
                    strC = p6a.c(R.string.capsule_demo_player_app, r11);
                    strC2 = p6a.c(R.string.capsule_demo_person, r11);
                    strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                    if (i11 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                    objO7 = r11.O();
                    if (zF) {
                        r10 = 0;
                        fr0 fr0Var3 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var3);
                        objO7 = fr0Var3;
                    } else {
                        r10 = 0;
                        fr0 fr0Var4 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var4);
                        objO7 = fr0Var4;
                    }
                    fr0Var = (fr0) objO7;
                    List list2 = cs4.a;
                    iOrdinal = k21Var.c.ordinal();
                    if (iOrdinal == 2) {
                        r0 = 1;
                    } else {
                        r0 = 1;
                    }
                    hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, r11, r10);
                    int iHashCode2 = Long.hashCode(r11.T);
                    qk5 qk5VarL2 = r11.l();
                    lu4 lu4VarD2 = x29.d(r11, iu4.b);
                    qk1.h.getClass();
                    r11.e0();
                    if (r11.S) {
                        r11.k(u64.M0);
                    } else {
                        r11.n0();
                    }
                    t58.e(m7a.a0, r11, hh1VarA2);
                    t58.e(m7a.Z, r11, qk5VarL2);
                    t58.e(m7a.b0, r11, Integer.valueOf(iHashCode2));
                    t58.d(r11);
                    t58.e(m7a.Y, r11, lu4VarD2);
                    gr3 gr3Var3 = k21Var.H0;
                    gr3 gr3Var4 = k21Var.I0;
                    boolean z18 = z3;
                    i13 = 4;
                    pq3 pq3Var3 = k21Var.U0;
                    int i19 = i5;
                    pq3 pq3Var4 = k21Var.V0;
                    if (r0 != 0) {
                        r11.a0(1268277284);
                        ij1 ij1VarC2 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                        r11.p(r10);
                        r15 = ij1VarC2;
                        i14 = iIntValue;
                    } else {
                        r11.a0(661992317);
                        r11.p(r10);
                        i14 = iIntValue;
                        r15 = r7;
                    }
                    z83 z83Var5 = z83Var2;
                    oj9.a(z, i19, z83Var5, iIntValue3, i14, j5, j6, er3Var4, er3Var5, gr3Var3, gr3Var4, pq3Var3, pq3Var4, r15, null, r0 != 0 ? fr0Var : null, null, z18, r11, (i18 >> 3) & 1022, (fr0.h << 15) | ((i18 << 9) & 29360128), 81920);
                    ?? r13 = r11;
                    r13.p(true);
                    i10 = i19;
                    z83Var3 = z83Var5;
                    z5 = z18;
                    r9 = r13;
                } else {
                    r11.U();
                    z83Var3 = z83Var2;
                    z5 = z3;
                    i10 = i5;
                    r9 = r11;
                }
                m16VarT = r9.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: bt4
                        @Override // defpackage.n93
                        public final Object k(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            z83Var2 = z83Var;
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    z3 = z2;
                    if (r11.g(z3)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (r11.R(i4 & 1, z4)) {
                    if (i15 != 0) {
                        i5 = 2;
                    }
                    obj = wk1.a;
                    if (i6 != 0) {
                        objO8 = r11.O();
                        if (objO8 == obj) {
                            objO8 = new ib4(11);
                            r11.k0(objO8);
                        }
                        z83Var2 = (z83) objO8;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    pg1Var = (pg1) r11.j(xq7.a);
                    context = (Context) r11.j(id.b);
                    i11 = i4 & 14;
                    int i110 = i4;
                    if (i11 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objO = r11.O();
                    er3Var = er3.Z;
                    if (z6) {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    } else {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    }
                    er3 er3Var6 = (er3) objO;
                    if (i11 != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = r11.O();
                    if (z7) {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    } else {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    }
                    er3 er3Var7 = (er3) objO2;
                    if (i11 != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zF6 = z8 | r11.f(pg1Var);
                    i12 = i110 & 112;
                    if (i12 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z19 = zF6 | z9;
                    objO3 = r11.O();
                    if (!z19) {
                    }
                    long j7 = ((ef1) objO3).a;
                    if (i11 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean zF7 = z10 | r11.f(pg1Var);
                    if (i12 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | zF7;
                    objO4 = r11.O();
                    if (z12) {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    } else {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    }
                    long j8 = ((ef1) objO4).a;
                    zE = r11.e(j2);
                    objO5 = r11.O();
                    iG = R.drawable.ic_landscape;
                    if (zE) {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    } else {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    }
                    int iIntValue4 = ((Number) objO5).intValue();
                    zE2 = r11.e(j);
                    objO6 = r11.O();
                    if (zE2) {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    } else {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    }
                    iIntValue = ((Number) objO6).intValue();
                    strC = p6a.c(R.string.capsule_demo_player_app, r11);
                    strC2 = p6a.c(R.string.capsule_demo_person, r11);
                    strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                    if (i11 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                    objO7 = r11.O();
                    if (zF) {
                        r10 = 0;
                        fr0 fr0Var5 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var5);
                        objO7 = fr0Var5;
                    } else {
                        r10 = 0;
                        fr0 fr0Var6 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var6);
                        objO7 = fr0Var6;
                    }
                    fr0Var = (fr0) objO7;
                    List list3 = cs4.a;
                    iOrdinal = k21Var.c.ordinal();
                    if (iOrdinal == 2) {
                        r0 = 1;
                    } else {
                        r0 = 1;
                    }
                    hh1 hh1VarA3 = gh1.a(i18.c, ro3.h0, r11, r10);
                    int iHashCode3 = Long.hashCode(r11.T);
                    qk5 qk5VarL3 = r11.l();
                    lu4 lu4VarD3 = x29.d(r11, iu4.b);
                    qk1.h.getClass();
                    r11.e0();
                    if (r11.S) {
                        r11.k(u64.M0);
                    } else {
                        r11.n0();
                    }
                    t58.e(m7a.a0, r11, hh1VarA3);
                    t58.e(m7a.Z, r11, qk5VarL3);
                    t58.e(m7a.b0, r11, Integer.valueOf(iHashCode3));
                    t58.d(r11);
                    t58.e(m7a.Y, r11, lu4VarD3);
                    gr3 gr3Var5 = k21Var.H0;
                    gr3 gr3Var6 = k21Var.I0;
                    boolean z110 = z3;
                    i13 = 4;
                    pq3 pq3Var5 = k21Var.U0;
                    int i111 = i5;
                    pq3 pq3Var6 = k21Var.V0;
                    if (r0 != 0) {
                        r11.a0(1268277284);
                        ij1 ij1VarC3 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                        r11.p(r10);
                        r15 = ij1VarC3;
                        i14 = iIntValue;
                    } else {
                        r11.a0(661992317);
                        r11.p(r10);
                        i14 = iIntValue;
                        r15 = r7;
                    }
                    z83 z83Var6 = z83Var2;
                    oj9.a(z, i111, z83Var6, iIntValue4, i14, j7, j8, er3Var6, er3Var7, gr3Var5, gr3Var6, pq3Var5, pq3Var6, r15, null, r0 != 0 ? fr0Var : null, null, z110, r11, (i110 >> 3) & 1022, (fr0.h << 15) | ((i110 << 9) & 29360128), 81920);
                    ?? r14 = r11;
                    r14.p(true);
                    i10 = i111;
                    z83Var3 = z83Var6;
                    z5 = z110;
                    r9 = r14;
                } else {
                    r11.U();
                    z83Var3 = z83Var2;
                    z5 = z3;
                    i10 = i5;
                    r9 = r11;
                }
                m16VarT = r9.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: bt4
                        @Override // defpackage.n93
                        public final Object k(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            z3 = z2;
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (r11.R(i4 & 1, z4)) {
                if (i15 != 0) {
                    i5 = 2;
                }
                obj = wk1.a;
                if (i6 != 0) {
                    objO8 = r11.O();
                    if (objO8 == obj) {
                        objO8 = new ib4(11);
                        r11.k0(objO8);
                    }
                    z83Var2 = (z83) objO8;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                pg1Var = (pg1) r11.j(xq7.a);
                context = (Context) r11.j(id.b);
                i11 = i4 & 14;
                int i112 = i4;
                if (i11 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objO = r11.O();
                er3Var = er3.Z;
                if (z6) {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                } else {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                }
                er3 er3Var8 = (er3) objO;
                if (i11 != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                objO2 = r11.O();
                if (z7) {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                } else {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                }
                er3 er3Var9 = (er3) objO2;
                if (i11 != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zF8 = z8 | r11.f(pg1Var);
                i12 = i112 & 112;
                if (i12 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z111 = zF8 | z9;
                objO3 = r11.O();
                if (!z111) {
                }
                long j9 = ((ef1) objO3).a;
                if (i11 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean zF9 = z10 | r11.f(pg1Var);
                if (i12 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | zF9;
                objO4 = r11.O();
                if (z12) {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                } else {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                }
                long j10 = ((ef1) objO4).a;
                zE = r11.e(j2);
                objO5 = r11.O();
                iG = R.drawable.ic_landscape;
                if (zE) {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                } else {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                }
                int iIntValue5 = ((Number) objO5).intValue();
                zE2 = r11.e(j);
                objO6 = r11.O();
                if (zE2) {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                } else {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                }
                iIntValue = ((Number) objO6).intValue();
                strC = p6a.c(R.string.capsule_demo_player_app, r11);
                strC2 = p6a.c(R.string.capsule_demo_person, r11);
                strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                if (i11 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                objO7 = r11.O();
                if (zF) {
                    r10 = 0;
                    fr0 fr0Var7 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var7);
                    objO7 = fr0Var7;
                } else {
                    r10 = 0;
                    fr0 fr0Var8 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var8);
                    objO7 = fr0Var8;
                }
                fr0Var = (fr0) objO7;
                List list4 = cs4.a;
                iOrdinal = k21Var.c.ordinal();
                if (iOrdinal == 2) {
                    r0 = 1;
                } else {
                    r0 = 1;
                }
                hh1 hh1VarA4 = gh1.a(i18.c, ro3.h0, r11, r10);
                int iHashCode4 = Long.hashCode(r11.T);
                qk5 qk5VarL4 = r11.l();
                lu4 lu4VarD4 = x29.d(r11, iu4.b);
                qk1.h.getClass();
                r11.e0();
                if (r11.S) {
                    r11.k(u64.M0);
                } else {
                    r11.n0();
                }
                t58.e(m7a.a0, r11, hh1VarA4);
                t58.e(m7a.Z, r11, qk5VarL4);
                t58.e(m7a.b0, r11, Integer.valueOf(iHashCode4));
                t58.d(r11);
                t58.e(m7a.Y, r11, lu4VarD4);
                gr3 gr3Var7 = k21Var.H0;
                gr3 gr3Var8 = k21Var.I0;
                boolean z112 = z3;
                i13 = 4;
                pq3 pq3Var7 = k21Var.U0;
                int i113 = i5;
                pq3 pq3Var8 = k21Var.V0;
                if (r0 != 0) {
                    r11.a0(1268277284);
                    ij1 ij1VarC4 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                    r11.p(r10);
                    r15 = ij1VarC4;
                    i14 = iIntValue;
                } else {
                    r11.a0(661992317);
                    r11.p(r10);
                    i14 = iIntValue;
                    r15 = r7;
                }
                z83 z83Var7 = z83Var2;
                oj9.a(z, i113, z83Var7, iIntValue5, i14, j9, j10, er3Var8, er3Var9, gr3Var7, gr3Var8, pq3Var7, pq3Var8, r15, null, r0 != 0 ? fr0Var : null, null, z112, r11, (i112 >> 3) & 1022, (fr0.h << 15) | ((i112 << 9) & 29360128), 81920);
                ?? r16 = r11;
                r16.p(true);
                i10 = i113;
                z83Var3 = z83Var7;
                z5 = z112;
                r9 = r16;
            } else {
                r11.U();
                z83Var3 = z83Var2;
                z5 = z3;
                i10 = i5;
                r9 = r11;
            }
            m16VarT = r9.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: bt4
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 384;
        i5 = i;
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                z83Var2 = z83Var;
                if (r11.h(z83Var2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i3 & 16;
            if (i8 != 0) {
                if ((i2 & 24576) == 0) {
                    z3 = z2;
                    if (r11.g(z3)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((i4 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (r11.R(i4 & 1, z4)) {
                    if (i15 != 0) {
                        i5 = 2;
                    }
                    obj = wk1.a;
                    if (i6 != 0) {
                        objO8 = r11.O();
                        if (objO8 == obj) {
                            objO8 = new ib4(11);
                            r11.k0(objO8);
                        }
                        z83Var2 = (z83) objO8;
                    }
                    if (i8 != 0) {
                        z3 = true;
                    }
                    pg1Var = (pg1) r11.j(xq7.a);
                    context = (Context) r11.j(id.b);
                    i11 = i4 & 14;
                    int i114 = i4;
                    if (i11 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objO = r11.O();
                    er3Var = er3.Z;
                    if (z6) {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    } else {
                        if (z14) {
                            objO = k21Var.F0;
                        } else {
                            objO = er3Var;
                        }
                        r11.k0(objO);
                    }
                    er3 er3Var10 = (er3) objO;
                    if (i11 != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    objO2 = r11.O();
                    if (z7) {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    } else {
                        if (z14) {
                            objO2 = k21Var.G0;
                        } else {
                            objO2 = er3Var;
                        }
                        r11.k0(objO2);
                    }
                    er3 er3Var11 = (er3) objO2;
                    if (i11 != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zF10 = z8 | r11.f(pg1Var);
                    i12 = i114 & 112;
                    if (i12 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z113 = zF10 | z9;
                    objO3 = r11.O();
                    if (!z113) {
                    }
                    long j11 = ((ef1) objO3).a;
                    if (i11 != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    boolean zF11 = z10 | r11.f(pg1Var);
                    if (i12 == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z11 | zF11;
                    objO4 = r11.O();
                    if (z12) {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    } else {
                        objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                    }
                    long j12 = ((ef1) objO4).a;
                    zE = r11.e(j2);
                    objO5 = r11.O();
                    iG = R.drawable.ic_landscape;
                    if (zE) {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    } else {
                        listF = ym1.f(k21Var);
                        if (listF != null) {
                            iG2 = n39.g(j2, listF);
                        } else {
                            iG2 = R.drawable.ic_landscape;
                        }
                        objO5 = Integer.valueOf(iG2);
                        r11.k0(objO5);
                    }
                    int iIntValue6 = ((Number) objO5).intValue();
                    zE2 = r11.e(j);
                    objO6 = r11.O();
                    if (zE2) {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    } else {
                        listG = ym1.g(k21Var);
                        if (listG != null) {
                            iG = n39.g(j, listG);
                        }
                        objO6 = Integer.valueOf(iG);
                        r11.k0(objO6);
                    }
                    iIntValue = ((Number) objO6).intValue();
                    strC = p6a.c(R.string.capsule_demo_player_app, r11);
                    strC2 = p6a.c(R.string.capsule_demo_person, r11);
                    strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                    if (i11 != 4) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                    objO7 = r11.O();
                    if (zF) {
                        r10 = 0;
                        fr0 fr0Var9 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var9);
                        objO7 = fr0Var9;
                    } else {
                        r10 = 0;
                        fr0 fr0Var10 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                        r11.k0(fr0Var10);
                        objO7 = fr0Var10;
                    }
                    fr0Var = (fr0) objO7;
                    List list5 = cs4.a;
                    iOrdinal = k21Var.c.ordinal();
                    if (iOrdinal == 2) {
                        r0 = 1;
                    } else {
                        r0 = 1;
                    }
                    hh1 hh1VarA5 = gh1.a(i18.c, ro3.h0, r11, r10);
                    int iHashCode5 = Long.hashCode(r11.T);
                    qk5 qk5VarL5 = r11.l();
                    lu4 lu4VarD5 = x29.d(r11, iu4.b);
                    qk1.h.getClass();
                    r11.e0();
                    if (r11.S) {
                        r11.k(u64.M0);
                    } else {
                        r11.n0();
                    }
                    t58.e(m7a.a0, r11, hh1VarA5);
                    t58.e(m7a.Z, r11, qk5VarL5);
                    t58.e(m7a.b0, r11, Integer.valueOf(iHashCode5));
                    t58.d(r11);
                    t58.e(m7a.Y, r11, lu4VarD5);
                    gr3 gr3Var9 = k21Var.H0;
                    gr3 gr3Var10 = k21Var.I0;
                    boolean z114 = z3;
                    i13 = 4;
                    pq3 pq3Var9 = k21Var.U0;
                    int i115 = i5;
                    pq3 pq3Var10 = k21Var.V0;
                    if (r0 != 0) {
                        r11.a0(1268277284);
                        ij1 ij1VarC5 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                        r11.p(r10);
                        r15 = ij1VarC5;
                        i14 = iIntValue;
                    } else {
                        r11.a0(661992317);
                        r11.p(r10);
                        i14 = iIntValue;
                        r15 = r7;
                    }
                    z83 z83Var8 = z83Var2;
                    oj9.a(z, i115, z83Var8, iIntValue6, i14, j11, j12, er3Var10, er3Var11, gr3Var9, gr3Var10, pq3Var9, pq3Var10, r15, null, r0 != 0 ? fr0Var : null, null, z114, r11, (i114 >> 3) & 1022, (fr0.h << 15) | ((i114 << 9) & 29360128), 81920);
                    ?? r17 = r11;
                    r17.p(true);
                    i10 = i115;
                    z83Var3 = z83Var8;
                    z5 = z114;
                    r9 = r17;
                } else {
                    r11.U();
                    z83Var3 = z83Var2;
                    z5 = z3;
                    i10 = i5;
                    r9 = r11;
                }
                m16VarT = r9.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: bt4
                        @Override // defpackage.n93
                        public final Object k(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            z3 = z2;
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (r11.R(i4 & 1, z4)) {
                if (i15 != 0) {
                    i5 = 2;
                }
                obj = wk1.a;
                if (i6 != 0) {
                    objO8 = r11.O();
                    if (objO8 == obj) {
                        objO8 = new ib4(11);
                        r11.k0(objO8);
                    }
                    z83Var2 = (z83) objO8;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                pg1Var = (pg1) r11.j(xq7.a);
                context = (Context) r11.j(id.b);
                i11 = i4 & 14;
                int i116 = i4;
                if (i11 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objO = r11.O();
                er3Var = er3.Z;
                if (z6) {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                } else {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                }
                er3 er3Var12 = (er3) objO;
                if (i11 != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                objO2 = r11.O();
                if (z7) {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                } else {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                }
                er3 er3Var13 = (er3) objO2;
                if (i11 != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zF12 = z8 | r11.f(pg1Var);
                i12 = i116 & 112;
                if (i12 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z115 = zF12 | z9;
                objO3 = r11.O();
                if (!z115) {
                }
                long j13 = ((ef1) objO3).a;
                if (i11 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean zF13 = z10 | r11.f(pg1Var);
                if (i12 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | zF13;
                objO4 = r11.O();
                if (z12) {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                } else {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                }
                long j14 = ((ef1) objO4).a;
                zE = r11.e(j2);
                objO5 = r11.O();
                iG = R.drawable.ic_landscape;
                if (zE) {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                } else {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                }
                int iIntValue7 = ((Number) objO5).intValue();
                zE2 = r11.e(j);
                objO6 = r11.O();
                if (zE2) {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                } else {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                }
                iIntValue = ((Number) objO6).intValue();
                strC = p6a.c(R.string.capsule_demo_player_app, r11);
                strC2 = p6a.c(R.string.capsule_demo_person, r11);
                strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                if (i11 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                objO7 = r11.O();
                if (zF) {
                    r10 = 0;
                    fr0 fr0Var11 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var11);
                    objO7 = fr0Var11;
                } else {
                    r10 = 0;
                    fr0 fr0Var12 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var12);
                    objO7 = fr0Var12;
                }
                fr0Var = (fr0) objO7;
                List list6 = cs4.a;
                iOrdinal = k21Var.c.ordinal();
                if (iOrdinal == 2) {
                    r0 = 1;
                } else {
                    r0 = 1;
                }
                hh1 hh1VarA6 = gh1.a(i18.c, ro3.h0, r11, r10);
                int iHashCode6 = Long.hashCode(r11.T);
                qk5 qk5VarL6 = r11.l();
                lu4 lu4VarD6 = x29.d(r11, iu4.b);
                qk1.h.getClass();
                r11.e0();
                if (r11.S) {
                    r11.k(u64.M0);
                } else {
                    r11.n0();
                }
                t58.e(m7a.a0, r11, hh1VarA6);
                t58.e(m7a.Z, r11, qk5VarL6);
                t58.e(m7a.b0, r11, Integer.valueOf(iHashCode6));
                t58.d(r11);
                t58.e(m7a.Y, r11, lu4VarD6);
                gr3 gr3Var11 = k21Var.H0;
                gr3 gr3Var12 = k21Var.I0;
                boolean z116 = z3;
                i13 = 4;
                pq3 pq3Var11 = k21Var.U0;
                int i117 = i5;
                pq3 pq3Var12 = k21Var.V0;
                if (r0 != 0) {
                    r11.a0(1268277284);
                    ij1 ij1VarC6 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                    r11.p(r10);
                    r15 = ij1VarC6;
                    i14 = iIntValue;
                } else {
                    r11.a0(661992317);
                    r11.p(r10);
                    i14 = iIntValue;
                    r15 = r7;
                }
                z83 z83Var9 = z83Var2;
                oj9.a(z, i117, z83Var9, iIntValue7, i14, j13, j14, er3Var12, er3Var13, gr3Var11, gr3Var12, pq3Var11, pq3Var12, r15, null, r0 != 0 ? fr0Var : null, null, z116, r11, (i116 >> 3) & 1022, (fr0.h << 15) | ((i116 << 9) & 29360128), 81920);
                ?? r18 = r11;
                r18.p(true);
                i10 = i117;
                z83Var3 = z83Var9;
                z5 = z116;
                r9 = r18;
            } else {
                r11.U();
                z83Var3 = z83Var2;
                z5 = z3;
                i10 = i5;
                r9 = r11;
            }
            m16VarT = r9.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: bt4
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 3072;
        z83Var2 = z83Var;
        i8 = i3 & 16;
        if (i8 != 0) {
            if ((i2 & 24576) == 0) {
                z3 = z2;
                if (r11.g(z3)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (r11.R(i4 & 1, z4)) {
                if (i15 != 0) {
                    i5 = 2;
                }
                obj = wk1.a;
                if (i6 != 0) {
                    objO8 = r11.O();
                    if (objO8 == obj) {
                        objO8 = new ib4(11);
                        r11.k0(objO8);
                    }
                    z83Var2 = (z83) objO8;
                }
                if (i8 != 0) {
                    z3 = true;
                }
                pg1Var = (pg1) r11.j(xq7.a);
                context = (Context) r11.j(id.b);
                i11 = i4 & 14;
                int i118 = i4;
                if (i11 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objO = r11.O();
                er3Var = er3.Z;
                if (z6) {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                } else {
                    if (z14) {
                        objO = k21Var.F0;
                    } else {
                        objO = er3Var;
                    }
                    r11.k0(objO);
                }
                er3 er3Var14 = (er3) objO;
                if (i11 != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                objO2 = r11.O();
                if (z7) {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                } else {
                    if (z14) {
                        objO2 = k21Var.G0;
                    } else {
                        objO2 = er3Var;
                    }
                    r11.k0(objO2);
                }
                er3 er3Var15 = (er3) objO2;
                if (i11 != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zF14 = z8 | r11.f(pg1Var);
                i12 = i118 & 112;
                if (i12 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z117 = zF14 | z9;
                objO3 = r11.O();
                if (!z117) {
                }
                long j15 = ((ef1) objO3).a;
                if (i11 != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                boolean zF15 = z10 | r11.f(pg1Var);
                if (i12 == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | zF15;
                objO4 = r11.O();
                if (z12) {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                } else {
                    objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
                }
                long j16 = ((ef1) objO4).a;
                zE = r11.e(j2);
                objO5 = r11.O();
                iG = R.drawable.ic_landscape;
                if (zE) {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                } else {
                    listF = ym1.f(k21Var);
                    if (listF != null) {
                        iG2 = n39.g(j2, listF);
                    } else {
                        iG2 = R.drawable.ic_landscape;
                    }
                    objO5 = Integer.valueOf(iG2);
                    r11.k0(objO5);
                }
                int iIntValue8 = ((Number) objO5).intValue();
                zE2 = r11.e(j);
                objO6 = r11.O();
                if (zE2) {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                } else {
                    listG = ym1.g(k21Var);
                    if (listG != null) {
                        iG = n39.g(j, listG);
                    }
                    objO6 = Integer.valueOf(iG);
                    r11.k0(objO6);
                }
                iIntValue = ((Number) objO6).intValue();
                strC = p6a.c(R.string.capsule_demo_player_app, r11);
                strC2 = p6a.c(R.string.capsule_demo_person, r11);
                strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
                if (i11 != 4) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
                objO7 = r11.O();
                if (zF) {
                    r10 = 0;
                    fr0 fr0Var13 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var13);
                    objO7 = fr0Var13;
                } else {
                    r10 = 0;
                    fr0 fr0Var14 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                    r11.k0(fr0Var14);
                    objO7 = fr0Var14;
                }
                fr0Var = (fr0) objO7;
                List list7 = cs4.a;
                iOrdinal = k21Var.c.ordinal();
                if (iOrdinal == 2) {
                    r0 = 1;
                } else {
                    r0 = 1;
                }
                hh1 hh1VarA7 = gh1.a(i18.c, ro3.h0, r11, r10);
                int iHashCode7 = Long.hashCode(r11.T);
                qk5 qk5VarL7 = r11.l();
                lu4 lu4VarD7 = x29.d(r11, iu4.b);
                qk1.h.getClass();
                r11.e0();
                if (r11.S) {
                    r11.k(u64.M0);
                } else {
                    r11.n0();
                }
                t58.e(m7a.a0, r11, hh1VarA7);
                t58.e(m7a.Z, r11, qk5VarL7);
                t58.e(m7a.b0, r11, Integer.valueOf(iHashCode7));
                t58.d(r11);
                t58.e(m7a.Y, r11, lu4VarD7);
                gr3 gr3Var13 = k21Var.H0;
                gr3 gr3Var14 = k21Var.I0;
                boolean z118 = z3;
                i13 = 4;
                pq3 pq3Var13 = k21Var.U0;
                int i119 = i5;
                pq3 pq3Var14 = k21Var.V0;
                if (r0 != 0) {
                    r11.a0(1268277284);
                    ij1 ij1VarC7 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                    r11.p(r10);
                    r15 = ij1VarC7;
                    i14 = iIntValue;
                } else {
                    r11.a0(661992317);
                    r11.p(r10);
                    i14 = iIntValue;
                    r15 = r7;
                }
                z83 z83Var10 = z83Var2;
                oj9.a(z, i119, z83Var10, iIntValue8, i14, j15, j16, er3Var14, er3Var15, gr3Var13, gr3Var14, pq3Var13, pq3Var14, r15, null, r0 != 0 ? fr0Var : null, null, z118, r11, (i118 >> 3) & 1022, (fr0.h << 15) | ((i118 << 9) & 29360128), 81920);
                ?? r19 = r11;
                r19.p(true);
                i10 = i119;
                z83Var3 = z83Var10;
                z5 = z118;
                r9 = r19;
            } else {
                r11.U();
                z83Var3 = z83Var2;
                z5 = z3;
                i10 = i5;
                r9 = r11;
            }
            m16VarT = r9.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: bt4
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 24576;
        z3 = z2;
        if ((i4 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (r11.R(i4 & 1, z4)) {
            if (i15 != 0) {
                i5 = 2;
            }
            obj = wk1.a;
            if (i6 != 0) {
                objO8 = r11.O();
                if (objO8 == obj) {
                    objO8 = new ib4(11);
                    r11.k0(objO8);
                }
                z83Var2 = (z83) objO8;
            }
            if (i8 != 0) {
                z3 = true;
            }
            pg1Var = (pg1) r11.j(xq7.a);
            context = (Context) r11.j(id.b);
            i11 = i4 & 14;
            int i1110 = i4;
            if (i11 != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            objO = r11.O();
            er3Var = er3.Z;
            if (z6) {
                if (z14) {
                    objO = k21Var.F0;
                } else {
                    objO = er3Var;
                }
                r11.k0(objO);
            } else {
                if (z14) {
                    objO = k21Var.F0;
                } else {
                    objO = er3Var;
                }
                r11.k0(objO);
            }
            er3 er3Var16 = (er3) objO;
            if (i11 != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            objO2 = r11.O();
            if (z7) {
                if (z14) {
                    objO2 = k21Var.G0;
                } else {
                    objO2 = er3Var;
                }
                r11.k0(objO2);
            } else {
                if (z14) {
                    objO2 = k21Var.G0;
                } else {
                    objO2 = er3Var;
                }
                r11.k0(objO2);
            }
            er3 er3Var17 = (er3) objO2;
            if (i11 != 4) {
                z8 = true;
            } else {
                z8 = true;
            }
            boolean zF16 = z8 | r11.f(pg1Var);
            i12 = i1110 & 112;
            if (i12 == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z119 = zF16 | z9;
            objO3 = r11.O();
            if (!z119) {
            }
            long j17 = ((ef1) objO3).a;
            if (i11 != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            boolean zF17 = z10 | r11.f(pg1Var);
            if (i12 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | zF17;
            objO4 = r11.O();
            if (z12) {
                objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
            } else {
                objO4 = j33.b(ym1.j(k21Var, context, pg1Var, z), r11);
            }
            long j18 = ((ef1) objO4).a;
            zE = r11.e(j2);
            objO5 = r11.O();
            iG = R.drawable.ic_landscape;
            if (zE) {
                listF = ym1.f(k21Var);
                if (listF != null) {
                    iG2 = n39.g(j2, listF);
                } else {
                    iG2 = R.drawable.ic_landscape;
                }
                objO5 = Integer.valueOf(iG2);
                r11.k0(objO5);
            } else {
                listF = ym1.f(k21Var);
                if (listF != null) {
                    iG2 = n39.g(j2, listF);
                } else {
                    iG2 = R.drawable.ic_landscape;
                }
                objO5 = Integer.valueOf(iG2);
                r11.k0(objO5);
            }
            int iIntValue9 = ((Number) objO5).intValue();
            zE2 = r11.e(j);
            objO6 = r11.O();
            if (zE2) {
                listG = ym1.g(k21Var);
                if (listG != null) {
                    iG = n39.g(j, listG);
                }
                objO6 = Integer.valueOf(iG);
                r11.k0(objO6);
            } else {
                listG = ym1.g(k21Var);
                if (listG != null) {
                    iG = n39.g(j, listG);
                }
                objO6 = Integer.valueOf(iG);
                r11.k0(objO6);
            }
            iIntValue = ((Number) objO6).intValue();
            strC = p6a.c(R.string.capsule_demo_player_app, r11);
            strC2 = p6a.c(R.string.capsule_demo_person, r11);
            strC3 = p6a.c(R.string.capsule_demo_chip_text, r11);
            if (i11 != 4) {
                z13 = true;
            } else {
                z13 = true;
            }
            zF = z13 | r11.f(strC) | r11.f(strC2) | r11.f(strC3);
            objO7 = r11.O();
            if (zF) {
                r10 = 0;
                fr0 fr0Var15 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                r11.k0(fr0Var15);
                objO7 = fr0Var15;
            } else {
                r10 = 0;
                fr0 fr0Var16 = new fr0(k21Var, false, strC, strC2, taa.e(true, null, strC3, 0), "", false);
                r11.k0(fr0Var16);
                objO7 = fr0Var16;
            }
            fr0Var = (fr0) objO7;
            List list8 = cs4.a;
            iOrdinal = k21Var.c.ordinal();
            if (iOrdinal == 2) {
                r0 = 1;
            } else {
                r0 = 1;
            }
            hh1 hh1VarA8 = gh1.a(i18.c, ro3.h0, r11, r10);
            int iHashCode8 = Long.hashCode(r11.T);
            qk5 qk5VarL8 = r11.l();
            lu4 lu4VarD8 = x29.d(r11, iu4.b);
            qk1.h.getClass();
            r11.e0();
            if (r11.S) {
                r11.k(u64.M0);
            } else {
                r11.n0();
            }
            t58.e(m7a.a0, r11, hh1VarA8);
            t58.e(m7a.Z, r11, qk5VarL8);
            t58.e(m7a.b0, r11, Integer.valueOf(iHashCode8));
            t58.d(r11);
            t58.e(m7a.Y, r11, lu4VarD8);
            gr3 gr3Var15 = k21Var.H0;
            gr3 gr3Var16 = k21Var.I0;
            boolean z1110 = z3;
            i13 = 4;
            pq3 pq3Var15 = k21Var.U0;
            int i1111 = i5;
            pq3 pq3Var16 = k21Var.V0;
            if (r0 != 0) {
                r11.a0(1268277284);
                ij1 ij1VarC8 = i29.c(-1342786147, new a6(fr0Var, z, i13), r11);
                r11.p(r10);
                r15 = ij1VarC8;
                i14 = iIntValue;
            } else {
                r11.a0(661992317);
                r11.p(r10);
                i14 = iIntValue;
                r15 = r7;
            }
            z83 z83Var11 = z83Var2;
            oj9.a(z, i1111, z83Var11, iIntValue9, i14, j17, j18, er3Var16, er3Var17, gr3Var15, gr3Var16, pq3Var15, pq3Var16, r15, null, r0 != 0 ? fr0Var : null, null, z1110, r11, (i1110 >> 3) & 1022, (fr0.h << 15) | ((i1110 << 9) & 29360128), 81920);
            ?? r110 = r11;
            r110.p(true);
            i10 = i1111;
            z83Var3 = z83Var11;
            z5 = z1110;
            r9 = r110;
        } else {
            r11.U();
            z83Var3 = z83Var2;
            z5 = z3;
            i10 = i5;
            r9 = r11;
        }
        m16VarT = r9.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: bt4
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    no8.b(k21Var, z, i10, z83Var3, z5, (ra3) obj2, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(u10 u10Var, ra3 ra3Var, int i) {
        u10Var.getClass();
        ra3Var.c0(1146037266);
        int i2 = 4;
        int i3 = (ra3Var.h(u10Var) ? 4 : 2) | i;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(u10Var.o, ra3Var);
            k21 k21Var = ((y31) a5a.c(u10Var.p, ra3Var).getValue()).a;
            boolean z = ((n31) oy4VarC.getValue()).b;
            int i4 = ((n31) oy4VarC.getValue()).i == null ? ((n31) oy4VarC.getValue()).g : 2;
            boolean z2 = (i3 & 14) == 4 || ra3Var.h(u10Var);
            Object objO = ra3Var.O();
            if (z2 || objO == wk1.a) {
                objO = new ks4(u10Var, 5);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            g77 g77Var = k21.h1;
            b(k21Var, z, i4, z83Var, false, ra3Var, 8, 16);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new js4(u10Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x032e  */
    /* JADX WARN: Code duplicated, block: B:133:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:154:0x040b  */
    /* JADX WARN: Code duplicated, block: B:155:0x040e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0414  */
    public static final lt3 d(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException, IOException {
        long jB;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        cf cfVarB;
        int i8;
        Shader shader;
        x80 ex6Var;
        Shader shader2;
        x80 ex6Var2;
        int i9;
        int i10;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        ii iiVar = new ii();
        iiVar.d = xmlResourceParser2;
        iiVar.a = 0;
        bk5 bk5Var = new bk5();
        bk5Var.a = new float[64];
        iiVar.e = bk5Var;
        XmlPullParser xmlPullParser = (XmlPullParser) iiVar.d;
        TypedArray typedArrayD = z48.d(resources, theme, attributeSetAsAttributeSet, nz3.a);
        iiVar.d(typedArrayD.getChangingConfigurations());
        boolean z = !z48.c(xmlResourceParser2, "autoMirrored") ? false : typedArrayD.getBoolean(5, false);
        iiVar.d(typedArrayD.getChangingConfigurations());
        float fB = iiVar.b(typedArrayD, "viewportWidth", 7, 0.0f);
        float fB2 = iiVar.b(typedArrayD, "viewportHeight", 8, 0.0f);
        if (fB <= 0.0f) {
            throw new XmlPullParserException(uq1.k(typedArrayD.getPositionDescription(), "<VectorGraphic> tag requires viewportWidth > 0"));
        }
        if (fB2 <= 0.0f) {
            throw new XmlPullParserException(uq1.k(typedArrayD.getPositionDescription(), "<VectorGraphic> tag requires viewportHeight > 0"));
        }
        int i11 = 3;
        float dimension = typedArrayD.getDimension(3, 0.0f);
        iiVar.d(typedArrayD.getChangingConfigurations());
        float dimension2 = typedArrayD.getDimension(2, 0.0f);
        iiVar.d(typedArrayD.getChangingConfigurations());
        if (typedArrayD.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayD.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jB = ef1.j;
            } else {
                ColorStateList colorStateListA = z48.a(typedArrayD, xmlResourceParser2, theme);
                iiVar.d(typedArrayD.getChangingConfigurations());
                jB = colorStateListA != null ? hw4.b(colorStateListA.getDefaultColor()) : ef1.j;
            }
        } else {
            jB = ef1.j;
        }
        int i12 = typedArrayD.getInt(6, -1);
        iiVar.d(typedArrayD.getChangingConfigurations());
        if (i12 == -1) {
            i2 = 5;
        } else if (i12 == 3) {
            i2 = 3;
        } else if (i12 == 5) {
            i2 = 5;
        } else if (i12 != 9) {
            switch (i12) {
                case 14:
                    i2 = 13;
                    break;
                case 15:
                    i2 = 14;
                    break;
                case 16:
                    i2 = 12;
                    break;
                default:
                    i2 = 5;
                    break;
            }
        } else {
            i2 = 9;
        }
        float f = dimension / resources.getDisplayMetrics().density;
        float f2 = dimension2 / resources.getDisplayMetrics().density;
        typedArrayD.recycle();
        int i13 = 1;
        int i14 = 2;
        jt3 jt3Var = new jt3(null, f, f2, fB, fB2, jB, i2, z, 1);
        int i15 = 0;
        while (xmlResourceParser2.getEventType() != i13 && (xmlResourceParser2.getDepth() >= i13 || xmlResourceParser2.getEventType() != i11)) {
            bk5 bk5Var2 = (bk5) iiVar.e;
            int eventType = xmlPullParser.getEventType();
            ArrayList arrayList = jt3Var.i;
            int i16 = i13;
            if (eventType != i14) {
                if (eventType == i11 && "group".equals(xmlPullParser.getName())) {
                    int i17 = i15 + 1;
                    for (int i18 = 0; i18 < i17; i18++) {
                        if (jt3Var.k) {
                            vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        it3 it3Var = (it3) arrayList.remove(arrayList.size() - 1);
                        ((it3) arrayList.get(arrayList.size() - 1)).j.add(new zr7(it3Var.a, it3Var.b, it3Var.c, it3Var.d, it3Var.e, it3Var.f, it3Var.g, it3Var.h, it3Var.i, it3Var.j));
                    }
                    int[] iArr = iiVar.b;
                    if (iArr == null || (i10 = iiVar.c) == 0) {
                        i13 = i16;
                        i15 = 0;
                    } else {
                        int i19 = i10 - 1;
                        iiVar.c = i19;
                        i15 = iArr[i19];
                    }
                    i3 = 3;
                } else {
                    i3 = i11;
                    i13 = i16;
                }
                xmlResourceParser.next();
                xmlResourceParser2 = xmlResourceParser;
                i11 = i3;
                i14 = 2;
            } else {
                String name = xmlPullParser.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    List listB = kr2.U;
                    if (iHashCode == -1649314686) {
                        i3 = 3;
                        if (name.equals("clip-path")) {
                            TypedArray typedArrayD2 = z48.d(resources, theme, attributeSetAsAttributeSet, nz3.d);
                            iiVar.d(typedArrayD2.getChangingConfigurations());
                            String string = typedArrayD2.getString(0);
                            iiVar.d(typedArrayD2.getChangingConfigurations());
                            String str = string == null ? "" : string;
                            i13 = 1;
                            String string2 = typedArrayD2.getString(1);
                            iiVar.d(typedArrayD2.getChangingConfigurations());
                            if (string2 == null) {
                                int i20 = as7.a;
                            } else {
                                listB = bk5.b(bk5Var2, string2);
                            }
                            List list = listB;
                            typedArrayD2.recycle();
                            if (jt3Var.k) {
                                vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new it3(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                            i15++;
                        } else {
                            i13 = 1;
                        }
                    } else if (iHashCode != 3433509) {
                        if (iHashCode == 98629247 && name.equals("group")) {
                            TypedArray typedArrayD3 = z48.d(resources, theme, attributeSetAsAttributeSet, nz3.b);
                            iiVar.d(typedArrayD3.getChangingConfigurations());
                            float fB3 = iiVar.b(typedArrayD3, "rotation", 5, 0.0f);
                            float f3 = typedArrayD3.getFloat(i16, 0.0f);
                            iiVar.d(typedArrayD3.getChangingConfigurations());
                            float f4 = typedArrayD3.getFloat(2, 0.0f);
                            iiVar.d(typedArrayD3.getChangingConfigurations());
                            float fB4 = iiVar.b(typedArrayD3, "scaleX", 3, 1.0f);
                            float fB5 = iiVar.b(typedArrayD3, "scaleY", 4, 1.0f);
                            float fB6 = iiVar.b(typedArrayD3, "translateX", 6, 0.0f);
                            float fB7 = iiVar.b(typedArrayD3, "translateY", 7, 0.0f);
                            String string3 = typedArrayD3.getString(0);
                            iiVar.d(typedArrayD3.getChangingConfigurations());
                            String str2 = string3 == null ? "" : string3;
                            typedArrayD3.recycle();
                            int i21 = as7.a;
                            if (jt3Var.k) {
                                vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            arrayList.add(new it3(str2, fB3, f3, f4, fB4, fB5, fB6, fB7, listB, 512));
                            int[] iArrCopyOf = iiVar.b;
                            if (iArrCopyOf == null) {
                                iArrCopyOf = new int[4];
                                iiVar.b = iArrCopyOf;
                            } else if (iiVar.c >= iArrCopyOf.length) {
                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                                iiVar.b = iArrCopyOf;
                            }
                            int i22 = iiVar.c;
                            iiVar.c = i22 + 1;
                            iArrCopyOf[i22] = i15;
                            i13 = 1;
                            i15 = 0;
                            i3 = 3;
                        }
                    } else if (name.equals("path")) {
                        TypedArray typedArrayD4 = z48.d(resources, theme, attributeSetAsAttributeSet, nz3.c);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                            ev2.o("No path data available");
                            return null;
                        }
                        String string4 = typedArrayD4.getString(0);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        String str3 = string4 == null ? "" : string4;
                        String string5 = typedArrayD4.getString(2);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        if (string5 == null) {
                            int i23 = as7.a;
                        } else {
                            listB = bk5.b(bk5Var2, string5);
                        }
                        List list2 = listB;
                        cf cfVarB2 = z48.b(typedArrayD4, xmlPullParser, theme, "fillColor", 1);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        float fB8 = iiVar.b(typedArrayD4, "fillAlpha", 12, 1.0f);
                        if (z48.c(xmlPullParser, "strokeLineCap")) {
                            i4 = -1;
                            i5 = typedArrayD4.getInt(8, -1);
                        } else {
                            i4 = -1;
                            i5 = -1;
                        }
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        if (i5 == 0) {
                            i6 = 0;
                        } else if (i5 == 1) {
                            i6 = 1;
                        } else if (i5 != 2) {
                            i6 = 0;
                        } else {
                            i6 = 2;
                        }
                        int i24 = !z48.c(xmlPullParser, "strokeLineJoin") ? i4 : typedArrayD4.getInt(9, i4);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        if (i24 != 0) {
                            if (i24 == 1) {
                                i7 = 1;
                            } else if (i24 == 2) {
                                i7 = 2;
                            }
                            float fB9 = iiVar.b(typedArrayD4, "strokeMiterLimit", 10, 4.0f);
                            cfVarB = z48.b(typedArrayD4, xmlPullParser, theme, "strokeColor", 3);
                            iiVar.d(typedArrayD4.getChangingConfigurations());
                            float fB10 = iiVar.b(typedArrayD4, "strokeAlpha", 11, 1.0f);
                            float fB11 = iiVar.b(typedArrayD4, "strokeWidth", 4, 1.0f);
                            float fB12 = iiVar.b(typedArrayD4, "trimPathEnd", 6, 1.0f);
                            float fB13 = iiVar.b(typedArrayD4, "trimPathOffset", 7, 0.0f);
                            float fB14 = iiVar.b(typedArrayD4, "trimPathStart", 5, 0.0f);
                            if (z48.c(xmlPullParser, "fillType")) {
                                i8 = typedArrayD4.getInt(13, 0);
                            } else {
                                i8 = 0;
                            }
                            iiVar.d(typedArrayD4.getChangingConfigurations());
                            typedArrayD4.recycle();
                            shader = (Shader) cfVarB2.W;
                            if (shader == null && cfVarB2.V == 0) {
                                ex6Var = null;
                            } else if (shader != null) {
                                ex6Var = new y80(shader);
                            } else {
                                ex6Var = new ex6(hw4.b(cfVarB2.V));
                            }
                            shader2 = (Shader) cfVarB.W;
                            if (shader2 == null && cfVarB.V == 0) {
                                ex6Var2 = null;
                            } else if (shader2 != null) {
                                ex6Var2 = new y80(shader2);
                            } else {
                                ex6Var2 = new ex6(hw4.b(cfVarB.V));
                            }
                            if (i8 == 0) {
                                i9 = 0;
                            } else {
                                i9 = 1;
                            }
                            if (jt3Var.k) {
                                vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            }
                            ((it3) arrayList.get(arrayList.size() - 1)).j.add(new ds7(str3, list2, i9, ex6Var, fB8, ex6Var2, fB10, fB11, i6, i7, fB9, fB14, fB12, fB13));
                            i13 = 1;
                            i3 = 3;
                        }
                        i7 = 0;
                        float fB15 = iiVar.b(typedArrayD4, "strokeMiterLimit", 10, 4.0f);
                        cfVarB = z48.b(typedArrayD4, xmlPullParser, theme, "strokeColor", 3);
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        float fB16 = iiVar.b(typedArrayD4, "strokeAlpha", 11, 1.0f);
                        float fB17 = iiVar.b(typedArrayD4, "strokeWidth", 4, 1.0f);
                        float fB18 = iiVar.b(typedArrayD4, "trimPathEnd", 6, 1.0f);
                        float fB19 = iiVar.b(typedArrayD4, "trimPathOffset", 7, 0.0f);
                        float fB110 = iiVar.b(typedArrayD4, "trimPathStart", 5, 0.0f);
                        if (z48.c(xmlPullParser, "fillType")) {
                            i8 = 0;
                        } else {
                            i8 = typedArrayD4.getInt(13, 0);
                        }
                        iiVar.d(typedArrayD4.getChangingConfigurations());
                        typedArrayD4.recycle();
                        shader = (Shader) cfVarB2.W;
                        if (shader == null) {
                            ex6Var = null;
                        } else if (shader != null) {
                            ex6Var = new y80(shader);
                        } else {
                            ex6Var = new ex6(hw4.b(cfVarB2.V));
                        }
                        shader2 = (Shader) cfVarB.W;
                        if (shader2 == null) {
                            ex6Var2 = null;
                        } else if (shader2 != null) {
                            ex6Var2 = new y80(shader2);
                        } else {
                            ex6Var2 = new ex6(hw4.b(cfVarB.V));
                        }
                        if (i8 == 0) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        if (jt3Var.k) {
                            vv3.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                        }
                        ((it3) arrayList.get(arrayList.size() - 1)).j.add(new ds7(str3, list2, i9, ex6Var, fB8, ex6Var2, fB16, fB17, i6, i7, fB15, fB110, fB18, fB19));
                        i13 = 1;
                        i3 = 3;
                    } else {
                        i13 = 1;
                        i3 = 3;
                    }
                }
                xmlResourceParser.next();
                xmlResourceParser2 = xmlResourceParser;
                i11 = i3;
                i14 = 2;
            }
            i13 = i16;
            i3 = 3;
            xmlResourceParser.next();
            xmlResourceParser2 = xmlResourceParser;
            i11 = i3;
            i14 = 2;
        }
        return new lt3(jt3Var.b(), i | iiVar.a);
    }

    public static final kt3 e(int i, ra3 ra3Var, int i2) {
        Context context = (Context) ra3Var.j(id.b);
        Resources resources = (Resources) ra3Var.j(id.c);
        Resources.Theme theme = context.getTheme();
        boolean zF = ((((i2 & 112) ^ 48) > 32 && ra3Var.d(i)) || (i2 & 48) == 32) | ra3Var.f(resources) | ra3Var.f(theme) | ra3Var.f(resources.getConfiguration());
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            TypedValue typedValue = new TypedValue();
            resources.getValue(i, typedValue, true);
            XmlResourceParser xml = resources.getXml(i);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            objO = d(theme, resources, xml, typedValue.changingConfigurations).a;
            ra3Var.k0(objO);
        }
        return (kt3) objO;
    }
}
