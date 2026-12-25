package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class do4 {
    public static kt3 a;
    public static kt3 b;
    public static volatile boolean c;
    public static volatile long d;

    /* JADX WARN: Code duplicated, block: B:123:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:135:0x020f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0224  */
    /* JADX WARN: Code duplicated, block: B:139:0x0228  */
    /* JADX WARN: Code duplicated, block: B:142:0x0238  */
    /* JADX WARN: Code duplicated, block: B:144:0x0246  */
    /* JADX WARN: Code duplicated, block: B:145:0x0252  */
    /* JADX WARN: Code duplicated, block: B:152:0x0287  */
    /* JADX WARN: Code duplicated, block: B:155:0x028d  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:160:0x02b1 A[LOOP:0: B:159:0x02af->B:160:0x02b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:166:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:175:0x030f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0315  */
    /* JADX WARN: Code duplicated, block: B:181:0x0338  */
    /* JADX WARN: Code duplicated, block: B:190:0x036f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0375  */
    /* JADX WARN: Code duplicated, block: B:194:0x0387  */
    /* JADX WARN: Code duplicated, block: B:195:0x0391  */
    /* JADX WARN: Code duplicated, block: B:198:0x039f  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:202:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:209:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:210:0x0400  */
    /* JADX WARN: Code duplicated, block: B:212:0x040c  */
    /* JADX WARN: Code duplicated, block: B:215:0x044a  */
    /* JADX WARN: Code duplicated, block: B:219:0x047b  */
    /* JADX WARN: Code duplicated, block: B:222:0x048e  */
    /* JADX WARN: Code duplicated, block: B:228:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:237:0x04df  */
    /* JADX WARN: Code duplicated, block: B:239:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:240:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:243:0x04f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:247:0x050a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0526  */
    /* JADX WARN: Code duplicated, block: B:252:0x0536 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x0538  */
    /* JADX WARN: Code duplicated, block: B:256:0x0548  */
    /* JADX WARN: Code duplicated, block: B:259:0x0558  */
    /* JADX WARN: Code duplicated, block: B:260:0x055a  */
    /* JADX WARN: Code duplicated, block: B:263:0x0568 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x056d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0592  */
    /* JADX WARN: Code duplicated, block: B:275:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:279:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:288:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:290:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:292:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:294:0x060a  */
    /* JADX WARN: Code duplicated, block: B:296:0x0621  */
    /* JADX WARN: Code duplicated, block: B:298:0x062e  */
    /* JADX WARN: Code duplicated, block: B:300:0x063a  */
    /* JADX WARN: Code duplicated, block: B:302:0x0651  */
    /* JADX WARN: Code duplicated, block: B:304:0x065e  */
    /* JADX WARN: Code duplicated, block: B:307:0x0663  */
    /* JADX WARN: Code duplicated, block: B:317:0x0677  */
    /* JADX WARN: Code duplicated, block: B:319:0x0690  */
    /* JADX WARN: Code duplicated, block: B:321:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:324:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:329:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:333:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:339:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:342:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:344:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:346:0x071d  */
    /* JADX WARN: Code duplicated, block: B:348:0x0733  */
    /* JADX WARN: Code duplicated, block: B:350:0x073f  */
    /* JADX WARN: Code duplicated, block: B:352:0x0755  */
    /* JADX WARN: Code duplicated, block: B:354:0x0764  */
    /* JADX WARN: Code duplicated, block: B:355:0x077d  */
    /* JADX WARN: Code duplicated, block: B:358:0x07b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:361:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:364:0x07e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:365:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:368:0x080a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:369:0x080c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0856  */
    /* JADX WARN: Code duplicated, block: B:373:0x0861  */
    /* JADX WARN: Code duplicated, block: B:376:0x087f  */
    /* JADX WARN: Code duplicated, block: B:377:0x0885  */
    /* JADX WARN: Code duplicated, block: B:380:0x089c  */
    public static final void a(fi7 fi7Var, z83 z83Var, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, n93 n93Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ij1 ij1Var2;
        int i2;
        boolean z;
        Object obj;
        fi7 fi7Var2;
        boolean zF;
        Object obj2;
        boolean zF2;
        Object obj3;
        oy4 oy4Var;
        ji5 ji5Var;
        Object objU;
        Object value;
        js2 js2Var;
        js2 js2Var2;
        ys2 ys2Var2;
        ji5 ji5Var2;
        p00 p00Var;
        boolean zF3;
        Object obj4;
        oy4 oy4Var2;
        by2 by2Var;
        by2 by2Var2;
        lb6 lb6Var;
        lb6 lb6Var2;
        tt6 tt6Var;
        Object objO;
        Object obj5;
        boolean z2;
        tt6 tt6Var2;
        o81 o81Var;
        Object objO2;
        Object obj6;
        o81 o81Var2;
        zw2 zw2Var2;
        oy4 oy4VarN;
        Object objK;
        boolean zF4;
        Object obj7;
        n93 n93Var2;
        Object objO3;
        Object obj8;
        oy4 oy4Var3;
        boolean zH;
        Object obj9;
        boolean z3;
        Object obj10;
        ol olVar;
        fq6 fq6Var;
        Object objO4;
        Object obj11;
        x83 x83Var;
        boolean z4;
        boolean z5;
        boolean zH2;
        Object obj12;
        ei7 ei7Var;
        boolean zD;
        ei7 ei7Var2;
        tt6 tt6Var3;
        o81 o81Var3;
        ei7 ei7Var3;
        boolean z6;
        boolean z7;
        oj7 oj7Var;
        oj7 oj7Var2;
        boolean z8;
        ai7 ai7Var;
        ra3 ra3Var3;
        ai7 ai7Var2;
        ai7 ai7Var3;
        o81 o81Var4;
        boolean z9;
        d76 d76Var;
        iu4 iu4Var;
        zw2 zw2Var3;
        lu4 ks7Var;
        iu4 iu4Var2;
        boolean z10;
        boolean z11;
        fq6 fq6Var2;
        oj7 oj7Var3;
        iu4 iu4Var3;
        ai7 ai7Var4;
        ai7 ai7Var5;
        ai7 ai7VarK;
        boolean zH3;
        Object objO5;
        zw2 zw2Var4;
        fq6 fq6Var3;
        ys2 ys2Var3;
        boolean zH4;
        Object obj13;
        boolean zG;
        Object obj14;
        Object objO6;
        ol olVar2;
        Object obj15;
        Integer numValueOf;
        xj1 xj1Var;
        Object objO7;
        Object obj16;
        Object objO8;
        Object obj17;
        Object objO9;
        Object obj18;
        Object objO10;
        Object obj19;
        Object objO11;
        Object obj20;
        Object objO12;
        boolean zF5;
        Object obj21;
        ra3 ra3Var4;
        ij1 ij1Var3;
        Object value2;
        js2 js2VarI;
        p00 p00Var2;
        ji5 ji5Var3;
        Object value3;
        boolean z12;
        tw6 tw6Var;
        int size;
        int i3;
        lu4 lu4Var2 = lu4Var;
        ij1 ij1Var4 = ij1Var;
        ra3 ra3Var5 = ra3Var;
        ra3Var5.c0(-1310802509);
        int i4 = (i & 6) == 0 ? (ra3Var5.f(fi7Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= ra3Var5.h(z83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= ra3Var5.f(lu4Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= ra3Var5.f(ys2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= ra3Var5.f(zw2Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var5.h(n93Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i5 = i4 | 1572864;
        if ((12582912 & i) == 0) {
            i5 |= ra3Var5.h(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= ra3Var5.h(ij1Var4) ? 67108864 : 33554432;
        }
        int i6 = i5;
        if (ra3Var5.R(i6 & 1, (38347923 & i6) != 38347922)) {
            ji5 ji5Var4 = fi7Var.e;
            ji5 ji5Var5 = fi7Var.d;
            p00 p00Var3 = fi7Var.a;
            Object value4 = ji5Var4.getValue();
            Object objO13 = ra3Var5.O();
            lo8 lo8Var = wk1.a;
            Object obj22 = objO13;
            if (objO13 == lo8Var) {
                ji5 ji5VarK = a5a.k(Boolean.FALSE);
                ra3Var5.k0(ji5VarK);
                obj22 = ji5VarK;
            }
            oy4 oy4Var4 = (oy4) obj22;
            Object objO14 = ra3Var5.O();
            Object obj23 = objO14;
            if (objO14 == lo8Var) {
                gl glVar = new gl(0, oy4Var4);
                ra3Var5.k0(glVar);
                obj23 = glVar;
            }
            int i7 = i6 & 14;
            int i8 = i7 | 48;
            ts2.a(fi7Var, (x83) obj23, ra3Var5, i8);
            if (value4 != null && ((Boolean) z83Var.n(value4)).booleanValue()) {
                oy4Var4.setValue(Boolean.TRUE);
            }
            if (((Boolean) z83Var.n(ji5Var5.getValue())).booleanValue() || ((Boolean) z83Var.n(p00Var3.u())).booleanValue() || ((value4 != null && ((Boolean) z83Var.n(value4)).booleanValue()) || ((((Boolean) oy4Var4.getValue()).booleanValue() && !oz3.d(p00Var3.u(), ji5Var5.getValue())) || fi7Var.h() || fi7Var.d()))) {
                ra3Var5.a0(-273709037);
                int i9 = i8 & 14;
                int i10 = 6;
                boolean z13 = ((i9 ^ 6) > 4 && ra3Var5.f(fi7Var)) || (i8 & 6) == 4;
                Object objO15 = ra3Var5.O();
                if (z13 || objO15 == lo8Var) {
                    objO15 = p00Var3.u();
                    ra3Var5.k0(objO15);
                }
                if (fi7Var.h()) {
                    objO15 = p00Var3.u();
                }
                ra3Var5.a0(2016262395);
                js2 js2VarI2 = i(fi7Var, z83Var, objO15, ra3Var5);
                ra3Var5.p(false);
                Object value5 = ji5Var5.getValue();
                ra3Var5.a0(2016262395);
                js2 js2VarI3 = i(fi7Var, z83Var, value5, ra3Var5);
                ra3Var5.p(false);
                int i11 = i9 | 3072;
                int i12 = (i11 & 14) ^ 6;
                if (i12 <= 4 || !ra3Var5.f(fi7Var)) {
                    i2 = i11;
                    if ((i2 & 6) != 4) {
                        z = false;
                    }
                    Object objO16 = ra3Var5.O();
                    if (!z || objO16 == lo8Var) {
                        fi7 fi7Var3 = new fi7(new sy4(js2VarI2), fi7Var, uq1.k(fi7Var.c, " > EnterExitTransition"));
                        ra3Var5.k0(fi7Var3);
                        obj = fi7Var3;
                    } else {
                        obj = objO16;
                    }
                    fi7Var2 = (fi7) obj;
                    zF = ((i12 <= 4 && ra3Var5.f(fi7Var)) || (i2 & 6) == 4) | ra3Var5.f(fi7Var2);
                    Object objO17 = ra3Var5.O();
                    obj2 = objO17;
                    if (zF || objO17 == lo8Var) {
                        qp5 qp5Var = new qp5(28, fi7Var, fi7Var2);
                        ra3Var5.k0(qp5Var);
                        obj2 = qp5Var;
                    }
                    f79.a(fi7Var2, (z83) obj2, ra3Var5);
                    if (fi7Var.h()) {
                        fi7Var2.l(js2VarI2, js2VarI3);
                    } else {
                        fi7Var2.r(js2VarI3);
                        fi7Var2.l.setValue(Boolean.FALSE);
                    }
                    if (fi7Var.h()) {
                        ra3Var5.a0(782538635);
                        ra3Var5.p(false);
                    } else {
                        ra3Var5.a0(782386797);
                        value2 = fi7Var.e.getValue();
                        if (value2 == null) {
                            ra3Var5.a0(782437481);
                            ra3Var5.p(false);
                            js2VarI = null;
                        } else {
                            ra3Var5.a0(782437482);
                            ra3Var5.a0(2016262395);
                            js2VarI = i(fi7Var, z83Var, value2, ra3Var5);
                            ra3Var5.p(false);
                            ra3Var5.p(false);
                        }
                        p00Var2 = fi7Var2.a;
                        ji5Var3 = fi7Var2.d;
                        ji5 ji5Var6 = fi7Var2.e;
                        value3 = ji5Var6.getValue();
                        if (value3 == null && js2VarI == null && oz3.d(ji5Var3.getValue(), p00Var2.u())) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        ji5Var6.setValue(js2VarI);
                        if (z12) {
                            fi7Var2.f.setValue(new ci7(value3, ji5Var3.getValue()));
                            p00Var2.C(value3);
                            if (!fi7Var2.g()) {
                                fi7Var2.p(true);
                            }
                            tw6Var = fi7Var2.j;
                            size = tw6Var.size();
                            for (i3 = 0; i3 < size; i3++) {
                                ((di7) tw6Var.get(i3)).b0.k(-2.0f);
                            }
                        }
                        ra3Var5.p(false);
                    }
                    zF2 = ra3Var5.f(fi7Var2);
                    Object objO18 = ra3Var5.O();
                    obj3 = objO18;
                    if (zF2 || objO18 == lo8Var) {
                        ji5 ji5VarK2 = a5a.k(ys2Var);
                        ra3Var5.k0(ji5VarK2);
                        obj3 = ji5VarK2;
                    }
                    oy4Var = (oy4) obj3;
                    p00 p00Var4 = fi7Var2.a;
                    ji5Var = fi7Var2.d;
                    objU = p00Var4.u();
                    value = ji5Var.getValue();
                    js2Var = js2.W;
                    js2Var2 = js2.V;
                    if (objU == value || fi7Var2.a.u() != js2Var2) {
                        if (ji5Var.getValue() != js2Var) {
                            oy4Var.setValue(((ys2) oy4Var.getValue()).a(ys2Var));
                        }
                    } else if (fi7Var2.h()) {
                        oy4Var.setValue(ys2Var);
                    } else {
                        oy4Var.setValue(ys2.b);
                    }
                    ys2Var2 = (ys2) oy4Var.getValue();
                    ji5Var2 = fi7Var2.d;
                    p00Var = fi7Var2.a;
                    zF3 = ra3Var5.f(fi7Var2);
                    Object objO19 = ra3Var5.O();
                    obj4 = objO19;
                    if (zF3 || objO19 == lo8Var) {
                        ji5 ji5VarK3 = a5a.k(zw2Var);
                        ra3Var5.k0(ji5VarK3);
                        obj4 = ji5VarK3;
                    }
                    oy4Var2 = (oy4) obj4;
                    if (p00Var.u() != ji5Var2.getValue() && p00Var.u() == js2Var2) {
                        ra3Var5.a0(-505142498);
                        ra3Var5.p(false);
                        if (fi7Var2.h()) {
                            oy4Var2.setValue(zw2Var);
                        } else {
                            oy4Var2.setValue(zw2.b);
                        }
                    } else if (ji5Var2.getValue() != js2Var2) {
                        ra3Var5.a0(-504838512);
                        by2Var = ((zw2) oy4Var2.getValue()).a.a;
                        if (by2Var != null) {
                            by2Var2 = new by2(1.0f, by2Var.b);
                        } else {
                            by2Var2 = null;
                        }
                        lb6Var = ((zw2) oy4Var2.getValue()).a.d;
                        if (lb6Var != null) {
                            lb6Var2 = new lb6(1.0f, lb6Var.b, lb6Var.c);
                        } else {
                            lb6Var2 = null;
                        }
                        tt6Var = ((zw2) oy4Var2.getValue()).a.b;
                        if (tt6Var == null) {
                            ra3Var5.a0(-504119809);
                            z2 = false;
                            ra3Var5.p(false);
                            tt6Var2 = null;
                        } else {
                            ra3Var5.a0(-708998590);
                            objO = ra3Var5.O();
                            obj5 = objO;
                            if (objO == lo8Var) {
                                yj yjVar = yj.h0;
                                ra3Var5.k0(yjVar);
                                obj5 = yjVar;
                            }
                            tt6 tt6Var4 = new tt6(tt6Var.b, (z83) obj5);
                            z2 = false;
                            ra3Var5.p(false);
                            tt6Var2 = tt6Var4;
                        }
                        o81Var = ((zw2) oy4Var2.getValue()).a.c;
                        if (o81Var == null) {
                            ra3Var5.a0(-504024174);
                            ra3Var5.p(z2);
                            o81Var2 = null;
                        } else {
                            ra3Var5.a0(-708995505);
                            objO2 = ra3Var5.O();
                            obj6 = objO2;
                            if (objO2 == lo8Var) {
                                yj yjVar2 = yj.i0;
                                ra3Var5.k0(yjVar2);
                                obj6 = yjVar2;
                            }
                            o81 o81Var5 = new o81(o81Var.a, (z83) obj6, o81Var.c, o81Var.d);
                            ra3Var5.p(false);
                            o81Var2 = o81Var5;
                        }
                        ei7 ei7Var4 = ((zw2) oy4Var2.getValue()).a;
                        oy4Var2.setValue(new zw2(new ei7(by2Var2, tt6Var2, o81Var2, lb6Var2, (LinkedHashMap) null, 96)).a(zw2Var));
                        ra3Var5.p(false);
                    } else {
                        ra3Var5.a0(-503833306);
                        ra3Var5.p(false);
                    }
                    zw2Var2 = (zw2) oy4Var2.getValue();
                    oy4VarN = a5a.n(n93Var, ra3Var5);
                    objK = n93Var.k(p00Var.u(), ji5Var2.getValue());
                    zF4 = ra3Var5.f(fi7Var2) | ra3Var5.f(oy4VarN);
                    Object objO20 = ra3Var5.O();
                    obj7 = objO20;
                    if (zF4 || objO20 == lo8Var) {
                        q qVar = new q(fi7Var2, oy4VarN, null, i10);
                        ra3Var5.k0(qVar);
                        obj7 = qVar;
                    }
                    n93Var2 = (n93) obj7;
                    objO3 = ra3Var5.O();
                    obj8 = objO3;
                    if (objO3 == lo8Var) {
                        ji5 ji5VarK4 = a5a.k(objK);
                        ra3Var5.k0(ji5VarK4);
                        obj8 = ji5VarK4;
                    }
                    oy4Var3 = (oy4) obj8;
                    zH = ra3Var5.h(n93Var2);
                    Object objO21 = ra3Var5.O();
                    if (!zH || objO21 == lo8Var) {
                        rw6 rw6Var = new rw6(n93Var2, oy4Var3, null, 0);
                        ra3Var5.k0(rw6Var);
                        obj9 = rw6Var;
                    } else {
                        obj9 = objO21;
                    }
                    f79.c((n93) obj9, ra3Var5, mm7.a);
                    if (p00Var.u() != js2Var && ji5Var2.getValue() == js2Var && ((Boolean) oy4Var3.getValue()).booleanValue()) {
                        ra3Var5.a0(-270520625);
                        ra3Var5.p(false);
                        ij1Var3 = ij1Var;
                        z8 = false;
                        ra3Var4 = ra3Var5;
                    } else {
                        ra3Var5.a0(-272022668);
                        if (i7 == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        Object objO22 = ra3Var5.O();
                        obj10 = objO22;
                        if (z3 || objO22 == lo8Var) {
                            ol olVar3 = new ol(fi7Var2);
                            ra3Var5.k0(olVar3);
                            obj10 = olVar3;
                        }
                        olVar = (ol) obj10;
                        olVar.c.getClass();
                        fq6Var = olVar.c;
                        objO4 = ra3Var5.O();
                        obj11 = objO4;
                        if (objO4 == lo8Var) {
                            ps2 ps2Var = ps2.W;
                            ra3Var5.k0(ps2Var);
                            obj11 = ps2Var;
                        }
                        x83Var = (x83) obj11;
                        ra3Var5.a0(-1491182875);
                        ra3Var5.p(false);
                        ra3Var5.a0(-1491180092);
                        ra3Var5.p(false);
                        if (fq6Var == null) {
                            ra3Var5.a0(-968938819);
                            zF5 = ra3Var5.f(fi7Var2);
                            Object objO23 = ra3Var5.O();
                            obj21 = objO23;
                            if (zF5 || objO23 == lo8Var) {
                                fq6 fq6Var4 = new fq6();
                                ra3Var5.k0(fq6Var4);
                                obj21 = fq6Var4;
                            }
                            fq6Var = (fq6) obj21;
                            z4 = false;
                        } else {
                            z4 = false;
                            ra3Var5.a0(-31257052);
                        }
                        ra3Var5.p(z4);
                        if (fi7Var2.e.getValue() != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        fq6Var.c(z5);
                        zH2 = ra3Var5.h(fq6Var);
                        Object objO24 = ra3Var5.O();
                        if (!zH2 || objO24 == lo8Var) {
                            qs2 qs2Var = new qs2(fq6Var, 1);
                            ra3Var5.k0(qs2Var);
                            obj12 = qs2Var;
                        } else {
                            obj12 = objO24;
                        }
                        ts2.a(fi7Var2, (x83) obj12, ra3Var5, 0);
                        ei7 ei7Var5 = ys2Var2.a;
                        ei7 ei7Var6 = zw2Var2.a;
                        ei7Var = zw2Var2.a;
                        zD = ef1.d(fq6Var.e, ef1.i);
                        ei7Var2 = ys2Var2.a;
                        tt6Var3 = ei7Var2.b;
                        o81Var3 = ei7Var2.c;
                        if (tt6Var3 == null || ei7Var.b != null) {
                            ei7Var3 = ei7Var;
                        } else {
                            ei7Var3 = ei7Var;
                            if (lx3.b(fq6Var.i, 0L)) {
                                z6 = false;
                            }
                            ei7 ei7Var7 = ei7Var3;
                            if (o81Var3 == null || ei7Var7.c != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            oj7Var = hv9.g;
                            if (z6) {
                                ra3Var.a0(1018653691);
                                objO12 = ra3Var.O();
                                if (objO12 == lo8Var) {
                                    objO12 = "Built-in slide";
                                    ra3Var.k0("Built-in slide");
                                }
                                z8 = false;
                                ra3 ra3Var6 = ra3Var;
                                ai7 ai7VarK2 = lu9.k(fi7Var2, oj7Var, (String) objO12, ra3Var6, 384, 0);
                                oj7Var2 = oj7Var;
                                ra3Var6.p(false);
                                ai7Var = ai7VarK2;
                                ra3Var3 = ra3Var6;
                            } else {
                                oj7Var2 = oj7Var;
                                z8 = false;
                                ra3 ra3Var7 = ra3Var;
                                ra3Var7.a0(1018759494);
                                ra3Var7.p(false);
                                ai7Var = null;
                                ra3Var3 = ra3Var7;
                            }
                            if (z7) {
                                ra3Var3.a0(1018851285);
                                objO11 = ra3Var3.O();
                                obj20 = objO11;
                                if (objO11 == lo8Var) {
                                    ra3Var3.k0("Built-in shrink/expand");
                                    obj20 = "Built-in shrink/expand";
                                }
                                ai7 ai7VarK3 = lu9.k(fi7Var2, hv9.h, (String) obj20, ra3Var3, 384, 0);
                                ra3Var3.p(z8);
                                ai7Var2 = ai7VarK3;
                            } else {
                                ra3Var3.a0(1018962109);
                                ra3Var3.p(z8);
                                ai7Var2 = null;
                            }
                            if (z7) {
                                ra3Var3.a0(1019035735);
                                objO10 = ra3Var3.O();
                                obj19 = objO10;
                                if (objO10 == lo8Var) {
                                    ra3Var3.k0("Built-in InterruptionHandlingOffset");
                                    obj19 = "Built-in InterruptionHandlingOffset";
                                }
                                ai7 ai7VarK4 = lu9.k(fi7Var2, oj7Var2, (String) obj19, ra3Var3, 384, 0);
                                ra3Var3.p(z8);
                                ai7Var3 = ai7VarK4;
                            } else {
                                ra3Var3.a0(1019206141);
                                ra3Var3.p(z8);
                                ai7Var3 = null;
                            }
                            z9 = ((o81Var3 != null || o81Var3.d) && ((o81Var4 = ei7Var7.c) == null || o81Var4.d) && z7) ? z8 ? 1 : 0 : true;
                            d76Var = kg1.e;
                            iu4Var = iu4.b;
                            if (zD) {
                                zw2Var3 = zw2Var2;
                                ra3Var3.a0(1020031362);
                                ra3Var3.p(z8);
                                ks7Var = iu4Var;
                            } else {
                                ra3Var3.a0(1019733235);
                                oj7 oj7Var4 = new oj7(yj.d0, new tk(1, d76Var));
                                objO9 = ra3Var3.O();
                                obj18 = objO9;
                                if (objO9 == lo8Var) {
                                    ra3Var3.k0("Built-in veil");
                                    obj18 = "Built-in veil";
                                }
                                ks7Var = new ks7(fi7Var2, lu9.k(fi7Var2, oj7Var4, (String) obj18, ra3Var3, 384, 0), ys2Var2, zw2Var2, fq6Var);
                                zw2Var3 = zw2Var2;
                                ra3Var3.p(z8);
                            }
                            ei7 ei7Var8 = zw2Var3.a;
                            if (ei7Var2.a == null || ei7Var8.a != null) {
                                iu4Var2 = iu4Var;
                            } else {
                                iu4Var2 = iu4Var;
                                z10 = fq6Var.f == 1.0f ? z8 ? 1 : 0 : true;
                                if (ei7Var2.d != null && ei7Var8.d == null && fq6Var.g == 1.0f) {
                                    z11 = z8 ? 1 : 0;
                                } else {
                                    z11 = true;
                                }
                                fq6Var2 = fq6Var;
                                oj7Var3 = hv9.a;
                                if (z10) {
                                    ra3Var3.a0(-1511865571);
                                    objO8 = ra3Var3.O();
                                    obj17 = objO8;
                                    if (objO8 == lo8Var) {
                                        ra3Var3.k0("Built-in alpha");
                                        obj17 = "Built-in alpha";
                                    }
                                    iu4Var3 = iu4Var2;
                                    ai7 ai7VarK5 = lu9.k(fi7Var2, oj7Var3, (String) obj17, ra3Var3, 384, 0);
                                    ra3Var3.p(z8);
                                    ai7Var4 = ai7VarK5;
                                } else {
                                    iu4Var3 = iu4Var2;
                                    ra3Var3.a0(-1511696126);
                                    ra3Var3.p(z8);
                                    ai7Var4 = null;
                                }
                                if (z11 != 0) {
                                    ra3Var3.a0(-1511628483);
                                    objO7 = ra3Var3.O();
                                    obj16 = objO7;
                                    if (objO7 == lo8Var) {
                                        ra3Var3.k0("Built-in scale");
                                        obj16 = "Built-in scale";
                                    }
                                    ai7 ai7VarK6 = lu9.k(fi7Var2, oj7Var3, (String) obj16, ra3Var3, 384, 0);
                                    ra3Var3.p(z8);
                                    ai7Var5 = ai7VarK6;
                                } else {
                                    ra3Var3.a0(-1511459038);
                                    ra3Var3.p(z8);
                                    ai7Var5 = null;
                                }
                                if (z11) {
                                    ra3Var3.a0(-1511381382);
                                    ai7VarK = lu9.k(fi7Var2, ts2.a, "TransformOriginInterruptionHandling", ra3Var3, 384, 0);
                                    ra3Var3.p(z8);
                                } else {
                                    ra3Var3.a0(-1511209054);
                                    ra3Var3.p(z8);
                                    ai7VarK = null;
                                }
                                zH3 = ra3Var3.h(ai7Var4) | ra3Var3.f(ys2Var2) | ra3Var3.f(zw2Var3) | ra3Var3.h(fq6Var2) | ra3Var3.h(ai7Var5) | ra3Var3.f(fi7Var2) | ra3Var3.h(ai7VarK);
                                objO5 = ra3Var3.O();
                                if (!zH3 || objO5 == lo8Var) {
                                    zw2Var4 = zw2Var3;
                                    objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                                    fq6Var3 = fq6Var2;
                                    ys2Var3 = ys2Var2;
                                    ra3Var3.k0(objO5);
                                } else {
                                    ys2Var3 = ys2Var2;
                                    zw2Var4 = zw2Var3;
                                    fq6Var3 = fq6Var2;
                                }
                                ls2 ls2Var = (ls2) objO5;
                                zH4 = ra3Var3.h(fq6Var3);
                                Object objO25 = ra3Var3.O();
                                obj13 = objO25;
                                if (zH4 || objO25 == lo8Var) {
                                    qs2 qs2Var2 = new qs2(fq6Var3, z8 ? 1 : 0);
                                    ra3Var3.k0(qs2Var2);
                                    obj13 = qs2Var2;
                                }
                                lu4 lu4VarC = new ou4((x83) obj13).c(iu4Var3);
                                zG = ra3Var3.g(z9) | ra3Var3.f(x83Var);
                                Object objO26 = ra3Var3.O();
                                obj14 = objO26;
                                if (zG || objO26 == lo8Var) {
                                    rs2 rs2Var = new rs2(x83Var, z9);
                                    ra3Var3.k0(rs2Var);
                                    obj14 = rs2Var;
                                }
                                lu4 lu4VarC2 = lu4VarC.c(j89.b(iu4Var3, (z83) obj14)).c(new ks2(fi7Var2, ai7Var2, ai7Var3, ai7Var, ys2Var3, zw2Var4, fq6Var3, x83Var, ls2Var)).c(ks7Var);
                                ra3Var3.a0(-1255657861);
                                ra3Var3.p(z8);
                                lu4Var2 = lu4Var;
                                lu4 lu4VarC3 = lu4Var2.c(lu4VarC2.c(iu4Var3));
                                objO6 = ra3Var3.O();
                                if (objO6 == lo8Var) {
                                    olVar2 = olVar;
                                    uk ukVar = new uk(olVar2);
                                    ra3Var3.k0(ukVar);
                                    obj15 = ukVar;
                                } else {
                                    olVar2 = olVar;
                                    obj15 = objO6;
                                }
                                uk ukVar2 = (uk) obj15;
                                int iHashCode = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL = ra3Var3.l();
                                lu4 lu4VarD = x29.d(ra3Var3, lu4VarC3);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, ukVar2);
                                t58.e(m7a.Z, ra3Var3, qk5VarL);
                                numValueOf = Integer.valueOf(iHashCode);
                                xj1Var = m7a.b0;
                                if (ra3Var3.S) {
                                    ra3Var3.b(xj1Var, numValueOf);
                                }
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD);
                                ij1 ij1Var5 = ij1Var;
                                ij1Var5.h(olVar2, ra3Var3, Integer.valueOf((i6 >> 21) & 112));
                                ra3Var3.p(true);
                                ra3Var3.p(z8);
                                ij1Var3 = ij1Var5;
                                ra3Var4 = ra3Var3;
                            }
                            if (ei7Var2.d != null) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            fq6Var2 = fq6Var;
                            oj7Var3 = hv9.a;
                            if (z10) {
                                ra3Var3.a0(-1511865571);
                                objO8 = ra3Var3.O();
                                obj17 = objO8;
                                if (objO8 == lo8Var) {
                                    ra3Var3.k0("Built-in alpha");
                                    obj17 = "Built-in alpha";
                                }
                                iu4Var3 = iu4Var2;
                                ai7 ai7VarK7 = lu9.k(fi7Var2, oj7Var3, (String) obj17, ra3Var3, 384, 0);
                                ra3Var3.p(z8);
                                ai7Var4 = ai7VarK7;
                            } else {
                                iu4Var3 = iu4Var2;
                                ra3Var3.a0(-1511696126);
                                ra3Var3.p(z8);
                                ai7Var4 = null;
                            }
                            if (z11 != 0) {
                                ra3Var3.a0(-1511628483);
                                objO7 = ra3Var3.O();
                                obj16 = objO7;
                                if (objO7 == lo8Var) {
                                    ra3Var3.k0("Built-in scale");
                                    obj16 = "Built-in scale";
                                }
                                ai7 ai7VarK8 = lu9.k(fi7Var2, oj7Var3, (String) obj16, ra3Var3, 384, 0);
                                ra3Var3.p(z8);
                                ai7Var5 = ai7VarK8;
                            } else {
                                ra3Var3.a0(-1511459038);
                                ra3Var3.p(z8);
                                ai7Var5 = null;
                            }
                            if (z11) {
                                ra3Var3.a0(-1511381382);
                                ai7VarK = lu9.k(fi7Var2, ts2.a, "TransformOriginInterruptionHandling", ra3Var3, 384, 0);
                                ra3Var3.p(z8);
                            } else {
                                ra3Var3.a0(-1511209054);
                                ra3Var3.p(z8);
                                ai7VarK = null;
                            }
                            zH3 = ra3Var3.h(ai7Var4) | ra3Var3.f(ys2Var2) | ra3Var3.f(zw2Var3) | ra3Var3.h(fq6Var2) | ra3Var3.h(ai7Var5) | ra3Var3.f(fi7Var2) | ra3Var3.h(ai7VarK);
                            objO5 = ra3Var3.O();
                            if (zH3) {
                                zw2Var4 = zw2Var3;
                                objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                                fq6Var3 = fq6Var2;
                                ys2Var3 = ys2Var2;
                                ra3Var3.k0(objO5);
                            } else {
                                zw2Var4 = zw2Var3;
                                objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                                fq6Var3 = fq6Var2;
                                ys2Var3 = ys2Var2;
                                ra3Var3.k0(objO5);
                            }
                            ls2 ls2Var2 = (ls2) objO5;
                            zH4 = ra3Var3.h(fq6Var3);
                            Object objO27 = ra3Var3.O();
                            obj13 = objO27;
                            if (zH4) {
                                qs2 qs2Var3 = new qs2(fq6Var3, z8 ? 1 : 0);
                                ra3Var3.k0(qs2Var3);
                                obj13 = qs2Var3;
                            } else {
                                qs2 qs2Var4 = new qs2(fq6Var3, z8 ? 1 : 0);
                                ra3Var3.k0(qs2Var4);
                                obj13 = qs2Var4;
                            }
                            lu4 lu4VarC4 = new ou4((x83) obj13).c(iu4Var3);
                            zG = ra3Var3.g(z9) | ra3Var3.f(x83Var);
                            Object objO28 = ra3Var3.O();
                            obj14 = objO28;
                            if (zG) {
                                rs2 rs2Var2 = new rs2(x83Var, z9);
                                ra3Var3.k0(rs2Var2);
                                obj14 = rs2Var2;
                            } else {
                                rs2 rs2Var3 = new rs2(x83Var, z9);
                                ra3Var3.k0(rs2Var3);
                                obj14 = rs2Var3;
                            }
                            lu4 lu4VarC5 = lu4VarC4.c(j89.b(iu4Var3, (z83) obj14)).c(new ks2(fi7Var2, ai7Var2, ai7Var3, ai7Var, ys2Var3, zw2Var4, fq6Var3, x83Var, ls2Var2)).c(ks7Var);
                            ra3Var3.a0(-1255657861);
                            ra3Var3.p(z8);
                            lu4Var2 = lu4Var;
                            lu4 lu4VarC6 = lu4Var2.c(lu4VarC5.c(iu4Var3));
                            objO6 = ra3Var3.O();
                            if (objO6 == lo8Var) {
                                olVar2 = olVar;
                                uk ukVar3 = new uk(olVar2);
                                ra3Var3.k0(ukVar3);
                                obj15 = ukVar3;
                            } else {
                                olVar2 = olVar;
                                obj15 = objO6;
                            }
                            uk ukVar4 = (uk) obj15;
                            int iHashCode2 = Long.hashCode(ra3Var3.T);
                            qk5 qk5VarL2 = ra3Var3.l();
                            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarC6);
                            qk1.h.getClass();
                            ra3Var3.e0();
                            if (ra3Var3.S) {
                                ra3Var3.k(u64.M0);
                            } else {
                                ra3Var3.n0();
                            }
                            t58.e(m7a.a0, ra3Var3, ukVar4);
                            t58.e(m7a.Z, ra3Var3, qk5VarL2);
                            numValueOf = Integer.valueOf(iHashCode2);
                            xj1Var = m7a.b0;
                            if (ra3Var3.S) {
                                ra3Var3.b(xj1Var, numValueOf);
                            }
                            t58.d(ra3Var3);
                            t58.e(m7a.Y, ra3Var3, lu4VarD2);
                            ij1 ij1Var6 = ij1Var;
                            ij1Var6.h(olVar2, ra3Var3, Integer.valueOf((i6 >> 21) & 112));
                            ra3Var3.p(true);
                            ra3Var3.p(z8);
                            ij1Var3 = ij1Var6;
                            ra3Var4 = ra3Var3;
                        }
                        z6 = true;
                        ei7 ei7Var9 = ei7Var3;
                        if (o81Var3 == null) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        oj7Var = hv9.g;
                        if (z6) {
                            ra3Var.a0(1018653691);
                            objO12 = ra3Var.O();
                            if (objO12 == lo8Var) {
                                objO12 = "Built-in slide";
                                ra3Var.k0("Built-in slide");
                            }
                            z8 = false;
                            ra3 ra3Var8 = ra3Var;
                            ai7 ai7VarK9 = lu9.k(fi7Var2, oj7Var, (String) objO12, ra3Var8, 384, 0);
                            oj7Var2 = oj7Var;
                            ra3Var8.p(false);
                            ai7Var = ai7VarK9;
                            ra3Var3 = ra3Var8;
                        } else {
                            oj7Var2 = oj7Var;
                            z8 = false;
                            ra3 ra3Var9 = ra3Var;
                            ra3Var9.a0(1018759494);
                            ra3Var9.p(false);
                            ai7Var = null;
                            ra3Var3 = ra3Var9;
                        }
                        if (z7) {
                            ra3Var3.a0(1018851285);
                            objO11 = ra3Var3.O();
                            obj20 = objO11;
                            if (objO11 == lo8Var) {
                                ra3Var3.k0("Built-in shrink/expand");
                                obj20 = "Built-in shrink/expand";
                            }
                            ai7 ai7VarK10 = lu9.k(fi7Var2, hv9.h, (String) obj20, ra3Var3, 384, 0);
                            ra3Var3.p(z8);
                            ai7Var2 = ai7VarK10;
                        } else {
                            ra3Var3.a0(1018962109);
                            ra3Var3.p(z8);
                            ai7Var2 = null;
                        }
                        if (z7) {
                            ra3Var3.a0(1019035735);
                            objO10 = ra3Var3.O();
                            obj19 = objO10;
                            if (objO10 == lo8Var) {
                                ra3Var3.k0("Built-in InterruptionHandlingOffset");
                                obj19 = "Built-in InterruptionHandlingOffset";
                            }
                            ai7 ai7VarK11 = lu9.k(fi7Var2, oj7Var2, (String) obj19, ra3Var3, 384, 0);
                            ra3Var3.p(z8);
                            ai7Var3 = ai7VarK11;
                        } else {
                            ra3Var3.a0(1019206141);
                            ra3Var3.p(z8);
                            ai7Var3 = null;
                        }
                        if (o81Var3 != null) {
                        }
                        d76Var = kg1.e;
                        iu4Var = iu4.b;
                        if (zD) {
                            ra3Var3.a0(1019733235);
                            oj7 oj7Var5 = new oj7(yj.d0, new tk(1, d76Var));
                            objO9 = ra3Var3.O();
                            obj18 = objO9;
                            if (objO9 == lo8Var) {
                                ra3Var3.k0("Built-in veil");
                                obj18 = "Built-in veil";
                            }
                            ks7Var = new ks7(fi7Var2, lu9.k(fi7Var2, oj7Var5, (String) obj18, ra3Var3, 384, 0), ys2Var2, zw2Var2, fq6Var);
                            zw2Var3 = zw2Var2;
                            ra3Var3.p(z8);
                        } else {
                            zw2Var3 = zw2Var2;
                            ra3Var3.a0(1020031362);
                            ra3Var3.p(z8);
                            ks7Var = iu4Var;
                        }
                        ei7 ei7Var10 = zw2Var3.a;
                        if (ei7Var2.a == null) {
                            iu4Var2 = iu4Var;
                        } else {
                            iu4Var2 = iu4Var;
                        }
                        if (ei7Var2.d != null) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        fq6Var2 = fq6Var;
                        oj7Var3 = hv9.a;
                        if (z10) {
                            ra3Var3.a0(-1511865571);
                            objO8 = ra3Var3.O();
                            obj17 = objO8;
                            if (objO8 == lo8Var) {
                                ra3Var3.k0("Built-in alpha");
                                obj17 = "Built-in alpha";
                            }
                            iu4Var3 = iu4Var2;
                            ai7 ai7VarK12 = lu9.k(fi7Var2, oj7Var3, (String) obj17, ra3Var3, 384, 0);
                            ra3Var3.p(z8);
                            ai7Var4 = ai7VarK12;
                        } else {
                            iu4Var3 = iu4Var2;
                            ra3Var3.a0(-1511696126);
                            ra3Var3.p(z8);
                            ai7Var4 = null;
                        }
                        if (z11 != 0) {
                            ra3Var3.a0(-1511628483);
                            objO7 = ra3Var3.O();
                            obj16 = objO7;
                            if (objO7 == lo8Var) {
                                ra3Var3.k0("Built-in scale");
                                obj16 = "Built-in scale";
                            }
                            ai7 ai7VarK13 = lu9.k(fi7Var2, oj7Var3, (String) obj16, ra3Var3, 384, 0);
                            ra3Var3.p(z8);
                            ai7Var5 = ai7VarK13;
                        } else {
                            ra3Var3.a0(-1511459038);
                            ra3Var3.p(z8);
                            ai7Var5 = null;
                        }
                        if (z11) {
                            ra3Var3.a0(-1511381382);
                            ai7VarK = lu9.k(fi7Var2, ts2.a, "TransformOriginInterruptionHandling", ra3Var3, 384, 0);
                            ra3Var3.p(z8);
                        } else {
                            ra3Var3.a0(-1511209054);
                            ra3Var3.p(z8);
                            ai7VarK = null;
                        }
                        zH3 = ra3Var3.h(ai7Var4) | ra3Var3.f(ys2Var2) | ra3Var3.f(zw2Var3) | ra3Var3.h(fq6Var2) | ra3Var3.h(ai7Var5) | ra3Var3.f(fi7Var2) | ra3Var3.h(ai7VarK);
                        objO5 = ra3Var3.O();
                        if (zH3) {
                            zw2Var4 = zw2Var3;
                            objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                            fq6Var3 = fq6Var2;
                            ys2Var3 = ys2Var2;
                            ra3Var3.k0(objO5);
                        } else {
                            zw2Var4 = zw2Var3;
                            objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                            fq6Var3 = fq6Var2;
                            ys2Var3 = ys2Var2;
                            ra3Var3.k0(objO5);
                        }
                        ls2 ls2Var3 = (ls2) objO5;
                        zH4 = ra3Var3.h(fq6Var3);
                        Object objO29 = ra3Var3.O();
                        obj13 = objO29;
                        if (zH4) {
                            qs2 qs2Var5 = new qs2(fq6Var3, z8 ? 1 : 0);
                            ra3Var3.k0(qs2Var5);
                            obj13 = qs2Var5;
                        } else {
                            qs2 qs2Var6 = new qs2(fq6Var3, z8 ? 1 : 0);
                            ra3Var3.k0(qs2Var6);
                            obj13 = qs2Var6;
                        }
                        lu4 lu4VarC7 = new ou4((x83) obj13).c(iu4Var3);
                        zG = ra3Var3.g(z9) | ra3Var3.f(x83Var);
                        Object objO210 = ra3Var3.O();
                        obj14 = objO210;
                        if (zG) {
                            rs2 rs2Var4 = new rs2(x83Var, z9);
                            ra3Var3.k0(rs2Var4);
                            obj14 = rs2Var4;
                        } else {
                            rs2 rs2Var5 = new rs2(x83Var, z9);
                            ra3Var3.k0(rs2Var5);
                            obj14 = rs2Var5;
                        }
                        lu4 lu4VarC8 = lu4VarC7.c(j89.b(iu4Var3, (z83) obj14)).c(new ks2(fi7Var2, ai7Var2, ai7Var3, ai7Var, ys2Var3, zw2Var4, fq6Var3, x83Var, ls2Var3)).c(ks7Var);
                        ra3Var3.a0(-1255657861);
                        ra3Var3.p(z8);
                        lu4Var2 = lu4Var;
                        lu4 lu4VarC9 = lu4Var2.c(lu4VarC8.c(iu4Var3));
                        objO6 = ra3Var3.O();
                        if (objO6 == lo8Var) {
                            olVar2 = olVar;
                            uk ukVar5 = new uk(olVar2);
                            ra3Var3.k0(ukVar5);
                            obj15 = ukVar5;
                        } else {
                            olVar2 = olVar;
                            obj15 = objO6;
                        }
                        uk ukVar6 = (uk) obj15;
                        int iHashCode3 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL3 = ra3Var3.l();
                        lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarC9);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(u64.M0);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(m7a.a0, ra3Var3, ukVar6);
                        t58.e(m7a.Z, ra3Var3, qk5VarL3);
                        numValueOf = Integer.valueOf(iHashCode3);
                        xj1Var = m7a.b0;
                        if (ra3Var3.S) {
                            ra3Var3.b(xj1Var, numValueOf);
                        }
                        t58.d(ra3Var3);
                        t58.e(m7a.Y, ra3Var3, lu4VarD3);
                        ij1 ij1Var7 = ij1Var;
                        ij1Var7.h(olVar2, ra3Var3, Integer.valueOf((i6 >> 21) & 112));
                        ra3Var3.p(true);
                        ra3Var3.p(z8);
                        ij1Var3 = ij1Var7;
                        ra3Var4 = ra3Var3;
                    }
                    ra3Var4.p(z8);
                    ij1Var2 = ij1Var3;
                    ra3Var2 = ra3Var4;
                } else {
                    i2 = i11;
                }
                z = true;
                Object objO110 = ra3Var5.O();
                if (z) {
                    fi7 fi7Var4 = new fi7(new sy4(js2VarI2), fi7Var, uq1.k(fi7Var.c, " > EnterExitTransition"));
                    ra3Var5.k0(fi7Var4);
                    obj = fi7Var4;
                } else {
                    fi7 fi7Var5 = new fi7(new sy4(js2VarI2), fi7Var, uq1.k(fi7Var.c, " > EnterExitTransition"));
                    ra3Var5.k0(fi7Var5);
                    obj = fi7Var5;
                }
                fi7Var2 = (fi7) obj;
                zF = ((i12 <= 4 && ra3Var5.f(fi7Var)) || (i2 & 6) == 4) | ra3Var5.f(fi7Var2);
                Object objO111 = ra3Var5.O();
                obj2 = objO111;
                if (zF) {
                    qp5 qp5Var2 = new qp5(28, fi7Var, fi7Var2);
                    ra3Var5.k0(qp5Var2);
                    obj2 = qp5Var2;
                } else {
                    qp5 qp5Var3 = new qp5(28, fi7Var, fi7Var2);
                    ra3Var5.k0(qp5Var3);
                    obj2 = qp5Var3;
                }
                f79.a(fi7Var2, (z83) obj2, ra3Var5);
                if (fi7Var.h()) {
                    fi7Var2.l(js2VarI2, js2VarI3);
                } else {
                    fi7Var2.r(js2VarI3);
                    fi7Var2.l.setValue(Boolean.FALSE);
                }
                if (fi7Var.h()) {
                    ra3Var5.a0(782386797);
                    value2 = fi7Var.e.getValue();
                    if (value2 == null) {
                        ra3Var5.a0(782437481);
                        ra3Var5.p(false);
                        js2VarI = null;
                    } else {
                        ra3Var5.a0(782437482);
                        ra3Var5.a0(2016262395);
                        js2VarI = i(fi7Var, z83Var, value2, ra3Var5);
                        ra3Var5.p(false);
                        ra3Var5.p(false);
                    }
                    p00Var2 = fi7Var2.a;
                    ji5Var3 = fi7Var2.d;
                    ji5 ji5Var7 = fi7Var2.e;
                    value3 = ji5Var7.getValue();
                    if (value3 == null) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    ji5Var7.setValue(js2VarI);
                    if (z12) {
                        fi7Var2.f.setValue(new ci7(value3, ji5Var3.getValue()));
                        p00Var2.C(value3);
                        if (!fi7Var2.g()) {
                            fi7Var2.p(true);
                        }
                        tw6Var = fi7Var2.j;
                        size = tw6Var.size();
                        while (i3 < size) {
                            ((di7) tw6Var.get(i3)).b0.k(-2.0f);
                        }
                    }
                    ra3Var5.p(false);
                } else {
                    ra3Var5.a0(782538635);
                    ra3Var5.p(false);
                }
                zF2 = ra3Var5.f(fi7Var2);
                Object objO112 = ra3Var5.O();
                obj3 = objO112;
                if (zF2) {
                    ji5 ji5VarK5 = a5a.k(ys2Var);
                    ra3Var5.k0(ji5VarK5);
                    obj3 = ji5VarK5;
                } else {
                    ji5 ji5VarK6 = a5a.k(ys2Var);
                    ra3Var5.k0(ji5VarK6);
                    obj3 = ji5VarK6;
                }
                oy4Var = (oy4) obj3;
                p00 p00Var5 = fi7Var2.a;
                ji5Var = fi7Var2.d;
                objU = p00Var5.u();
                value = ji5Var.getValue();
                js2Var = js2.W;
                js2Var2 = js2.V;
                if (objU == value) {
                    if (ji5Var.getValue() != js2Var) {
                        oy4Var.setValue(((ys2) oy4Var.getValue()).a(ys2Var));
                    }
                } else if (ji5Var.getValue() != js2Var) {
                    oy4Var.setValue(((ys2) oy4Var.getValue()).a(ys2Var));
                }
                ys2Var2 = (ys2) oy4Var.getValue();
                ji5Var2 = fi7Var2.d;
                p00Var = fi7Var2.a;
                zF3 = ra3Var5.f(fi7Var2);
                Object objO113 = ra3Var5.O();
                obj4 = objO113;
                if (zF3) {
                    ji5 ji5VarK7 = a5a.k(zw2Var);
                    ra3Var5.k0(ji5VarK7);
                    obj4 = ji5VarK7;
                } else {
                    ji5 ji5VarK8 = a5a.k(zw2Var);
                    ra3Var5.k0(ji5VarK8);
                    obj4 = ji5VarK8;
                }
                oy4Var2 = (oy4) obj4;
                if (p00Var.u() != ji5Var2.getValue()) {
                    if (ji5Var2.getValue() != js2Var2) {
                        ra3Var5.a0(-504838512);
                        by2Var = ((zw2) oy4Var2.getValue()).a.a;
                        if (by2Var != null) {
                            by2Var2 = new by2(1.0f, by2Var.b);
                        } else {
                            by2Var2 = null;
                        }
                        lb6Var = ((zw2) oy4Var2.getValue()).a.d;
                        if (lb6Var != null) {
                            lb6Var2 = new lb6(1.0f, lb6Var.b, lb6Var.c);
                        } else {
                            lb6Var2 = null;
                        }
                        tt6Var = ((zw2) oy4Var2.getValue()).a.b;
                        if (tt6Var == null) {
                            ra3Var5.a0(-504119809);
                            z2 = false;
                            ra3Var5.p(false);
                            tt6Var2 = null;
                        } else {
                            ra3Var5.a0(-708998590);
                            objO = ra3Var5.O();
                            obj5 = objO;
                            if (objO == lo8Var) {
                                yj yjVar3 = yj.h0;
                                ra3Var5.k0(yjVar3);
                                obj5 = yjVar3;
                            }
                            tt6 tt6Var5 = new tt6(tt6Var.b, (z83) obj5);
                            z2 = false;
                            ra3Var5.p(false);
                            tt6Var2 = tt6Var5;
                        }
                        o81Var = ((zw2) oy4Var2.getValue()).a.c;
                        if (o81Var == null) {
                            ra3Var5.a0(-504024174);
                            ra3Var5.p(z2);
                            o81Var2 = null;
                        } else {
                            ra3Var5.a0(-708995505);
                            objO2 = ra3Var5.O();
                            obj6 = objO2;
                            if (objO2 == lo8Var) {
                                yj yjVar4 = yj.i0;
                                ra3Var5.k0(yjVar4);
                                obj6 = yjVar4;
                            }
                            o81 o81Var6 = new o81(o81Var.a, (z83) obj6, o81Var.c, o81Var.d);
                            ra3Var5.p(false);
                            o81Var2 = o81Var6;
                        }
                        ei7 ei7Var11 = ((zw2) oy4Var2.getValue()).a;
                        oy4Var2.setValue(new zw2(new ei7(by2Var2, tt6Var2, o81Var2, lb6Var2, (LinkedHashMap) null, 96)).a(zw2Var));
                        ra3Var5.p(false);
                    } else {
                        ra3Var5.a0(-503833306);
                        ra3Var5.p(false);
                    }
                } else if (ji5Var2.getValue() != js2Var2) {
                    ra3Var5.a0(-504838512);
                    by2Var = ((zw2) oy4Var2.getValue()).a.a;
                    if (by2Var != null) {
                        by2Var2 = new by2(1.0f, by2Var.b);
                    } else {
                        by2Var2 = null;
                    }
                    lb6Var = ((zw2) oy4Var2.getValue()).a.d;
                    if (lb6Var != null) {
                        lb6Var2 = new lb6(1.0f, lb6Var.b, lb6Var.c);
                    } else {
                        lb6Var2 = null;
                    }
                    tt6Var = ((zw2) oy4Var2.getValue()).a.b;
                    if (tt6Var == null) {
                        ra3Var5.a0(-504119809);
                        z2 = false;
                        ra3Var5.p(false);
                        tt6Var2 = null;
                    } else {
                        ra3Var5.a0(-708998590);
                        objO = ra3Var5.O();
                        obj5 = objO;
                        if (objO == lo8Var) {
                            yj yjVar5 = yj.h0;
                            ra3Var5.k0(yjVar5);
                            obj5 = yjVar5;
                        }
                        tt6 tt6Var6 = new tt6(tt6Var.b, (z83) obj5);
                        z2 = false;
                        ra3Var5.p(false);
                        tt6Var2 = tt6Var6;
                    }
                    o81Var = ((zw2) oy4Var2.getValue()).a.c;
                    if (o81Var == null) {
                        ra3Var5.a0(-504024174);
                        ra3Var5.p(z2);
                        o81Var2 = null;
                    } else {
                        ra3Var5.a0(-708995505);
                        objO2 = ra3Var5.O();
                        obj6 = objO2;
                        if (objO2 == lo8Var) {
                            yj yjVar6 = yj.i0;
                            ra3Var5.k0(yjVar6);
                            obj6 = yjVar6;
                        }
                        o81 o81Var7 = new o81(o81Var.a, (z83) obj6, o81Var.c, o81Var.d);
                        ra3Var5.p(false);
                        o81Var2 = o81Var7;
                    }
                    ei7 ei7Var12 = ((zw2) oy4Var2.getValue()).a;
                    oy4Var2.setValue(new zw2(new ei7(by2Var2, tt6Var2, o81Var2, lb6Var2, (LinkedHashMap) null, 96)).a(zw2Var));
                    ra3Var5.p(false);
                } else {
                    ra3Var5.a0(-503833306);
                    ra3Var5.p(false);
                }
                zw2Var2 = (zw2) oy4Var2.getValue();
                oy4VarN = a5a.n(n93Var, ra3Var5);
                objK = n93Var.k(p00Var.u(), ji5Var2.getValue());
                zF4 = ra3Var5.f(fi7Var2) | ra3Var5.f(oy4VarN);
                Object objO211 = ra3Var5.O();
                obj7 = objO211;
                if (zF4) {
                    q qVar2 = new q(fi7Var2, oy4VarN, null, i10);
                    ra3Var5.k0(qVar2);
                    obj7 = qVar2;
                } else {
                    q qVar3 = new q(fi7Var2, oy4VarN, null, i10);
                    ra3Var5.k0(qVar3);
                    obj7 = qVar3;
                }
                n93Var2 = (n93) obj7;
                objO3 = ra3Var5.O();
                obj8 = objO3;
                if (objO3 == lo8Var) {
                    ji5 ji5VarK9 = a5a.k(objK);
                    ra3Var5.k0(ji5VarK9);
                    obj8 = ji5VarK9;
                }
                oy4Var3 = (oy4) obj8;
                zH = ra3Var5.h(n93Var2);
                Object objO212 = ra3Var5.O();
                if (zH) {
                    rw6 rw6Var2 = new rw6(n93Var2, oy4Var3, null, 0);
                    ra3Var5.k0(rw6Var2);
                    obj9 = rw6Var2;
                } else {
                    rw6 rw6Var3 = new rw6(n93Var2, oy4Var3, null, 0);
                    ra3Var5.k0(rw6Var3);
                    obj9 = rw6Var3;
                }
                f79.c((n93) obj9, ra3Var5, mm7.a);
                if (p00Var.u() != js2Var) {
                    ra3Var5.a0(-272022668);
                    if (i7 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Object objO213 = ra3Var5.O();
                    obj10 = objO213;
                    if (z3) {
                        ol olVar4 = new ol(fi7Var2);
                        ra3Var5.k0(olVar4);
                        obj10 = olVar4;
                    } else {
                        ol olVar5 = new ol(fi7Var2);
                        ra3Var5.k0(olVar5);
                        obj10 = olVar5;
                    }
                    olVar = (ol) obj10;
                    olVar.c.getClass();
                    fq6Var = olVar.c;
                    objO4 = ra3Var5.O();
                    obj11 = objO4;
                    if (objO4 == lo8Var) {
                        ps2 ps2Var2 = ps2.W;
                        ra3Var5.k0(ps2Var2);
                        obj11 = ps2Var2;
                    }
                    x83Var = (x83) obj11;
                    ra3Var5.a0(-1491182875);
                    ra3Var5.p(false);
                    ra3Var5.a0(-1491180092);
                    ra3Var5.p(false);
                    if (fq6Var == null) {
                        ra3Var5.a0(-968938819);
                        zF5 = ra3Var5.f(fi7Var2);
                        Object objO214 = ra3Var5.O();
                        obj21 = objO214;
                        if (zF5) {
                            fq6 fq6Var5 = new fq6();
                            ra3Var5.k0(fq6Var5);
                            obj21 = fq6Var5;
                        } else {
                            fq6 fq6Var6 = new fq6();
                            ra3Var5.k0(fq6Var6);
                            obj21 = fq6Var6;
                        }
                        fq6Var = (fq6) obj21;
                        z4 = false;
                    } else {
                        z4 = false;
                        ra3Var5.a0(-31257052);
                    }
                    ra3Var5.p(z4);
                    if (fi7Var2.e.getValue() != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    fq6Var.c(z5);
                    zH2 = ra3Var5.h(fq6Var);
                    Object objO215 = ra3Var5.O();
                    if (zH2) {
                        qs2 qs2Var7 = new qs2(fq6Var, 1);
                        ra3Var5.k0(qs2Var7);
                        obj12 = qs2Var7;
                    } else {
                        qs2 qs2Var8 = new qs2(fq6Var, 1);
                        ra3Var5.k0(qs2Var8);
                        obj12 = qs2Var8;
                    }
                    ts2.a(fi7Var2, (x83) obj12, ra3Var5, 0);
                    ei7 ei7Var13 = ys2Var2.a;
                    ei7 ei7Var14 = zw2Var2.a;
                    ei7Var = zw2Var2.a;
                    zD = ef1.d(fq6Var.e, ef1.i);
                    ei7Var2 = ys2Var2.a;
                    tt6Var3 = ei7Var2.b;
                    o81Var3 = ei7Var2.c;
                    if (tt6Var3 == null) {
                        ei7Var3 = ei7Var;
                        z6 = true;
                    } else {
                        ei7Var3 = ei7Var;
                        z6 = true;
                    }
                    ei7 ei7Var15 = ei7Var3;
                    if (o81Var3 == null) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    oj7Var = hv9.g;
                    if (z6) {
                        ra3Var.a0(1018653691);
                        objO12 = ra3Var.O();
                        if (objO12 == lo8Var) {
                            objO12 = "Built-in slide";
                            ra3Var.k0("Built-in slide");
                        }
                        z8 = false;
                        ra3 ra3Var10 = ra3Var;
                        ai7 ai7VarK14 = lu9.k(fi7Var2, oj7Var, (String) objO12, ra3Var10, 384, 0);
                        oj7Var2 = oj7Var;
                        ra3Var10.p(false);
                        ai7Var = ai7VarK14;
                        ra3Var3 = ra3Var10;
                    } else {
                        oj7Var2 = oj7Var;
                        z8 = false;
                        ra3 ra3Var11 = ra3Var;
                        ra3Var11.a0(1018759494);
                        ra3Var11.p(false);
                        ai7Var = null;
                        ra3Var3 = ra3Var11;
                    }
                    if (z7) {
                        ra3Var3.a0(1018851285);
                        objO11 = ra3Var3.O();
                        obj20 = objO11;
                        if (objO11 == lo8Var) {
                            ra3Var3.k0("Built-in shrink/expand");
                            obj20 = "Built-in shrink/expand";
                        }
                        ai7 ai7VarK15 = lu9.k(fi7Var2, hv9.h, (String) obj20, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var2 = ai7VarK15;
                    } else {
                        ra3Var3.a0(1018962109);
                        ra3Var3.p(z8);
                        ai7Var2 = null;
                    }
                    if (z7) {
                        ra3Var3.a0(1019035735);
                        objO10 = ra3Var3.O();
                        obj19 = objO10;
                        if (objO10 == lo8Var) {
                            ra3Var3.k0("Built-in InterruptionHandlingOffset");
                            obj19 = "Built-in InterruptionHandlingOffset";
                        }
                        ai7 ai7VarK16 = lu9.k(fi7Var2, oj7Var2, (String) obj19, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var3 = ai7VarK16;
                    } else {
                        ra3Var3.a0(1019206141);
                        ra3Var3.p(z8);
                        ai7Var3 = null;
                    }
                    if (o81Var3 != null) {
                    }
                    d76Var = kg1.e;
                    iu4Var = iu4.b;
                    if (zD) {
                        ra3Var3.a0(1019733235);
                        oj7 oj7Var6 = new oj7(yj.d0, new tk(1, d76Var));
                        objO9 = ra3Var3.O();
                        obj18 = objO9;
                        if (objO9 == lo8Var) {
                            ra3Var3.k0("Built-in veil");
                            obj18 = "Built-in veil";
                        }
                        ks7Var = new ks7(fi7Var2, lu9.k(fi7Var2, oj7Var6, (String) obj18, ra3Var3, 384, 0), ys2Var2, zw2Var2, fq6Var);
                        zw2Var3 = zw2Var2;
                        ra3Var3.p(z8);
                    } else {
                        zw2Var3 = zw2Var2;
                        ra3Var3.a0(1020031362);
                        ra3Var3.p(z8);
                        ks7Var = iu4Var;
                    }
                    ei7 ei7Var16 = zw2Var3.a;
                    if (ei7Var2.a == null) {
                        iu4Var2 = iu4Var;
                    } else {
                        iu4Var2 = iu4Var;
                    }
                    if (ei7Var2.d != null) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    fq6Var2 = fq6Var;
                    oj7Var3 = hv9.a;
                    if (z10) {
                        ra3Var3.a0(-1511865571);
                        objO8 = ra3Var3.O();
                        obj17 = objO8;
                        if (objO8 == lo8Var) {
                            ra3Var3.k0("Built-in alpha");
                            obj17 = "Built-in alpha";
                        }
                        iu4Var3 = iu4Var2;
                        ai7 ai7VarK17 = lu9.k(fi7Var2, oj7Var3, (String) obj17, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var4 = ai7VarK17;
                    } else {
                        iu4Var3 = iu4Var2;
                        ra3Var3.a0(-1511696126);
                        ra3Var3.p(z8);
                        ai7Var4 = null;
                    }
                    if (z11 != 0) {
                        ra3Var3.a0(-1511628483);
                        objO7 = ra3Var3.O();
                        obj16 = objO7;
                        if (objO7 == lo8Var) {
                            ra3Var3.k0("Built-in scale");
                            obj16 = "Built-in scale";
                        }
                        ai7 ai7VarK18 = lu9.k(fi7Var2, oj7Var3, (String) obj16, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var5 = ai7VarK18;
                    } else {
                        ra3Var3.a0(-1511459038);
                        ra3Var3.p(z8);
                        ai7Var5 = null;
                    }
                    if (z11) {
                        ra3Var3.a0(-1511381382);
                        ai7VarK = lu9.k(fi7Var2, ts2.a, "TransformOriginInterruptionHandling", ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                    } else {
                        ra3Var3.a0(-1511209054);
                        ra3Var3.p(z8);
                        ai7VarK = null;
                    }
                    zH3 = ra3Var3.h(ai7Var4) | ra3Var3.f(ys2Var2) | ra3Var3.f(zw2Var3) | ra3Var3.h(fq6Var2) | ra3Var3.h(ai7Var5) | ra3Var3.f(fi7Var2) | ra3Var3.h(ai7VarK);
                    objO5 = ra3Var3.O();
                    if (zH3) {
                        zw2Var4 = zw2Var3;
                        objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                        fq6Var3 = fq6Var2;
                        ys2Var3 = ys2Var2;
                        ra3Var3.k0(objO5);
                    } else {
                        zw2Var4 = zw2Var3;
                        objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                        fq6Var3 = fq6Var2;
                        ys2Var3 = ys2Var2;
                        ra3Var3.k0(objO5);
                    }
                    ls2 ls2Var4 = (ls2) objO5;
                    zH4 = ra3Var3.h(fq6Var3);
                    Object objO216 = ra3Var3.O();
                    obj13 = objO216;
                    if (zH4) {
                        qs2 qs2Var9 = new qs2(fq6Var3, z8 ? 1 : 0);
                        ra3Var3.k0(qs2Var9);
                        obj13 = qs2Var9;
                    } else {
                        qs2 qs2Var10 = new qs2(fq6Var3, z8 ? 1 : 0);
                        ra3Var3.k0(qs2Var10);
                        obj13 = qs2Var10;
                    }
                    lu4 lu4VarC10 = new ou4((x83) obj13).c(iu4Var3);
                    zG = ra3Var3.g(z9) | ra3Var3.f(x83Var);
                    Object objO217 = ra3Var3.O();
                    obj14 = objO217;
                    if (zG) {
                        rs2 rs2Var6 = new rs2(x83Var, z9);
                        ra3Var3.k0(rs2Var6);
                        obj14 = rs2Var6;
                    } else {
                        rs2 rs2Var7 = new rs2(x83Var, z9);
                        ra3Var3.k0(rs2Var7);
                        obj14 = rs2Var7;
                    }
                    lu4 lu4VarC11 = lu4VarC10.c(j89.b(iu4Var3, (z83) obj14)).c(new ks2(fi7Var2, ai7Var2, ai7Var3, ai7Var, ys2Var3, zw2Var4, fq6Var3, x83Var, ls2Var4)).c(ks7Var);
                    ra3Var3.a0(-1255657861);
                    ra3Var3.p(z8);
                    lu4Var2 = lu4Var;
                    lu4 lu4VarC12 = lu4Var2.c(lu4VarC11.c(iu4Var3));
                    objO6 = ra3Var3.O();
                    if (objO6 == lo8Var) {
                        olVar2 = olVar;
                        uk ukVar7 = new uk(olVar2);
                        ra3Var3.k0(ukVar7);
                        obj15 = ukVar7;
                    } else {
                        olVar2 = olVar;
                        obj15 = objO6;
                    }
                    uk ukVar8 = (uk) obj15;
                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL4 = ra3Var3.l();
                    lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarC12);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(u64.M0);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, ukVar8);
                    t58.e(m7a.Z, ra3Var3, qk5VarL4);
                    numValueOf = Integer.valueOf(iHashCode4);
                    xj1Var = m7a.b0;
                    if (ra3Var3.S) {
                        ra3Var3.b(xj1Var, numValueOf);
                    }
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD4);
                    ij1 ij1Var8 = ij1Var;
                    ij1Var8.h(olVar2, ra3Var3, Integer.valueOf((i6 >> 21) & 112));
                    ra3Var3.p(true);
                    ra3Var3.p(z8);
                    ij1Var3 = ij1Var8;
                    ra3Var4 = ra3Var3;
                } else {
                    ra3Var5.a0(-272022668);
                    if (i7 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Object objO218 = ra3Var5.O();
                    obj10 = objO218;
                    if (z3) {
                        ol olVar6 = new ol(fi7Var2);
                        ra3Var5.k0(olVar6);
                        obj10 = olVar6;
                    } else {
                        ol olVar7 = new ol(fi7Var2);
                        ra3Var5.k0(olVar7);
                        obj10 = olVar7;
                    }
                    olVar = (ol) obj10;
                    olVar.c.getClass();
                    fq6Var = olVar.c;
                    objO4 = ra3Var5.O();
                    obj11 = objO4;
                    if (objO4 == lo8Var) {
                        ps2 ps2Var3 = ps2.W;
                        ra3Var5.k0(ps2Var3);
                        obj11 = ps2Var3;
                    }
                    x83Var = (x83) obj11;
                    ra3Var5.a0(-1491182875);
                    ra3Var5.p(false);
                    ra3Var5.a0(-1491180092);
                    ra3Var5.p(false);
                    if (fq6Var == null) {
                        ra3Var5.a0(-968938819);
                        zF5 = ra3Var5.f(fi7Var2);
                        Object objO219 = ra3Var5.O();
                        obj21 = objO219;
                        if (zF5) {
                            fq6 fq6Var7 = new fq6();
                            ra3Var5.k0(fq6Var7);
                            obj21 = fq6Var7;
                        } else {
                            fq6 fq6Var8 = new fq6();
                            ra3Var5.k0(fq6Var8);
                            obj21 = fq6Var8;
                        }
                        fq6Var = (fq6) obj21;
                        z4 = false;
                    } else {
                        z4 = false;
                        ra3Var5.a0(-31257052);
                    }
                    ra3Var5.p(z4);
                    if (fi7Var2.e.getValue() != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    fq6Var.c(z5);
                    zH2 = ra3Var5.h(fq6Var);
                    Object objO2110 = ra3Var5.O();
                    if (zH2) {
                        qs2 qs2Var11 = new qs2(fq6Var, 1);
                        ra3Var5.k0(qs2Var11);
                        obj12 = qs2Var11;
                    } else {
                        qs2 qs2Var12 = new qs2(fq6Var, 1);
                        ra3Var5.k0(qs2Var12);
                        obj12 = qs2Var12;
                    }
                    ts2.a(fi7Var2, (x83) obj12, ra3Var5, 0);
                    ei7 ei7Var17 = ys2Var2.a;
                    ei7 ei7Var18 = zw2Var2.a;
                    ei7Var = zw2Var2.a;
                    zD = ef1.d(fq6Var.e, ef1.i);
                    ei7Var2 = ys2Var2.a;
                    tt6Var3 = ei7Var2.b;
                    o81Var3 = ei7Var2.c;
                    if (tt6Var3 == null) {
                        ei7Var3 = ei7Var;
                        z6 = true;
                    } else {
                        ei7Var3 = ei7Var;
                        z6 = true;
                    }
                    ei7 ei7Var19 = ei7Var3;
                    if (o81Var3 == null) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    oj7Var = hv9.g;
                    if (z6) {
                        ra3Var.a0(1018653691);
                        objO12 = ra3Var.O();
                        if (objO12 == lo8Var) {
                            objO12 = "Built-in slide";
                            ra3Var.k0("Built-in slide");
                        }
                        z8 = false;
                        ra3 ra3Var12 = ra3Var;
                        ai7 ai7VarK19 = lu9.k(fi7Var2, oj7Var, (String) objO12, ra3Var12, 384, 0);
                        oj7Var2 = oj7Var;
                        ra3Var12.p(false);
                        ai7Var = ai7VarK19;
                        ra3Var3 = ra3Var12;
                    } else {
                        oj7Var2 = oj7Var;
                        z8 = false;
                        ra3 ra3Var13 = ra3Var;
                        ra3Var13.a0(1018759494);
                        ra3Var13.p(false);
                        ai7Var = null;
                        ra3Var3 = ra3Var13;
                    }
                    if (z7) {
                        ra3Var3.a0(1018851285);
                        objO11 = ra3Var3.O();
                        obj20 = objO11;
                        if (objO11 == lo8Var) {
                            ra3Var3.k0("Built-in shrink/expand");
                            obj20 = "Built-in shrink/expand";
                        }
                        ai7 ai7VarK110 = lu9.k(fi7Var2, hv9.h, (String) obj20, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var2 = ai7VarK110;
                    } else {
                        ra3Var3.a0(1018962109);
                        ra3Var3.p(z8);
                        ai7Var2 = null;
                    }
                    if (z7) {
                        ra3Var3.a0(1019035735);
                        objO10 = ra3Var3.O();
                        obj19 = objO10;
                        if (objO10 == lo8Var) {
                            ra3Var3.k0("Built-in InterruptionHandlingOffset");
                            obj19 = "Built-in InterruptionHandlingOffset";
                        }
                        ai7 ai7VarK111 = lu9.k(fi7Var2, oj7Var2, (String) obj19, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var3 = ai7VarK111;
                    } else {
                        ra3Var3.a0(1019206141);
                        ra3Var3.p(z8);
                        ai7Var3 = null;
                    }
                    if (o81Var3 != null) {
                    }
                    d76Var = kg1.e;
                    iu4Var = iu4.b;
                    if (zD) {
                        ra3Var3.a0(1019733235);
                        oj7 oj7Var7 = new oj7(yj.d0, new tk(1, d76Var));
                        objO9 = ra3Var3.O();
                        obj18 = objO9;
                        if (objO9 == lo8Var) {
                            ra3Var3.k0("Built-in veil");
                            obj18 = "Built-in veil";
                        }
                        ks7Var = new ks7(fi7Var2, lu9.k(fi7Var2, oj7Var7, (String) obj18, ra3Var3, 384, 0), ys2Var2, zw2Var2, fq6Var);
                        zw2Var3 = zw2Var2;
                        ra3Var3.p(z8);
                    } else {
                        zw2Var3 = zw2Var2;
                        ra3Var3.a0(1020031362);
                        ra3Var3.p(z8);
                        ks7Var = iu4Var;
                    }
                    ei7 ei7Var110 = zw2Var3.a;
                    if (ei7Var2.a == null) {
                        iu4Var2 = iu4Var;
                    } else {
                        iu4Var2 = iu4Var;
                    }
                    if (ei7Var2.d != null) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    fq6Var2 = fq6Var;
                    oj7Var3 = hv9.a;
                    if (z10) {
                        ra3Var3.a0(-1511865571);
                        objO8 = ra3Var3.O();
                        obj17 = objO8;
                        if (objO8 == lo8Var) {
                            ra3Var3.k0("Built-in alpha");
                            obj17 = "Built-in alpha";
                        }
                        iu4Var3 = iu4Var2;
                        ai7 ai7VarK112 = lu9.k(fi7Var2, oj7Var3, (String) obj17, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var4 = ai7VarK112;
                    } else {
                        iu4Var3 = iu4Var2;
                        ra3Var3.a0(-1511696126);
                        ra3Var3.p(z8);
                        ai7Var4 = null;
                    }
                    if (z11 != 0) {
                        ra3Var3.a0(-1511628483);
                        objO7 = ra3Var3.O();
                        obj16 = objO7;
                        if (objO7 == lo8Var) {
                            ra3Var3.k0("Built-in scale");
                            obj16 = "Built-in scale";
                        }
                        ai7 ai7VarK113 = lu9.k(fi7Var2, oj7Var3, (String) obj16, ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                        ai7Var5 = ai7VarK113;
                    } else {
                        ra3Var3.a0(-1511459038);
                        ra3Var3.p(z8);
                        ai7Var5 = null;
                    }
                    if (z11) {
                        ra3Var3.a0(-1511381382);
                        ai7VarK = lu9.k(fi7Var2, ts2.a, "TransformOriginInterruptionHandling", ra3Var3, 384, 0);
                        ra3Var3.p(z8);
                    } else {
                        ra3Var3.a0(-1511209054);
                        ra3Var3.p(z8);
                        ai7VarK = null;
                    }
                    zH3 = ra3Var3.h(ai7Var4) | ra3Var3.f(ys2Var2) | ra3Var3.f(zw2Var3) | ra3Var3.h(fq6Var2) | ra3Var3.h(ai7Var5) | ra3Var3.f(fi7Var2) | ra3Var3.h(ai7VarK);
                    objO5 = ra3Var3.O();
                    if (zH3) {
                        zw2Var4 = zw2Var3;
                        objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                        fq6Var3 = fq6Var2;
                        ys2Var3 = ys2Var2;
                        ra3Var3.k0(objO5);
                    } else {
                        zw2Var4 = zw2Var3;
                        objO5 = new ls2(ai7Var4, fq6Var2, ai7Var5, fi7Var2, ys2Var2, zw2Var4, ai7VarK);
                        fq6Var3 = fq6Var2;
                        ys2Var3 = ys2Var2;
                        ra3Var3.k0(objO5);
                    }
                    ls2 ls2Var5 = (ls2) objO5;
                    zH4 = ra3Var3.h(fq6Var3);
                    Object objO2111 = ra3Var3.O();
                    obj13 = objO2111;
                    if (zH4) {
                        qs2 qs2Var13 = new qs2(fq6Var3, z8 ? 1 : 0);
                        ra3Var3.k0(qs2Var13);
                        obj13 = qs2Var13;
                    } else {
                        qs2 qs2Var14 = new qs2(fq6Var3, z8 ? 1 : 0);
                        ra3Var3.k0(qs2Var14);
                        obj13 = qs2Var14;
                    }
                    lu4 lu4VarC13 = new ou4((x83) obj13).c(iu4Var3);
                    zG = ra3Var3.g(z9) | ra3Var3.f(x83Var);
                    Object objO2112 = ra3Var3.O();
                    obj14 = objO2112;
                    if (zG) {
                        rs2 rs2Var8 = new rs2(x83Var, z9);
                        ra3Var3.k0(rs2Var8);
                        obj14 = rs2Var8;
                    } else {
                        rs2 rs2Var9 = new rs2(x83Var, z9);
                        ra3Var3.k0(rs2Var9);
                        obj14 = rs2Var9;
                    }
                    lu4 lu4VarC14 = lu4VarC13.c(j89.b(iu4Var3, (z83) obj14)).c(new ks2(fi7Var2, ai7Var2, ai7Var3, ai7Var, ys2Var3, zw2Var4, fq6Var3, x83Var, ls2Var5)).c(ks7Var);
                    ra3Var3.a0(-1255657861);
                    ra3Var3.p(z8);
                    lu4Var2 = lu4Var;
                    lu4 lu4VarC15 = lu4Var2.c(lu4VarC14.c(iu4Var3));
                    objO6 = ra3Var3.O();
                    if (objO6 == lo8Var) {
                        olVar2 = olVar;
                        uk ukVar9 = new uk(olVar2);
                        ra3Var3.k0(ukVar9);
                        obj15 = ukVar9;
                    } else {
                        olVar2 = olVar;
                        obj15 = objO6;
                    }
                    uk ukVar10 = (uk) obj15;
                    int iHashCode5 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL5 = ra3Var3.l();
                    lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarC15);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(u64.M0);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, ukVar10);
                    t58.e(m7a.Z, ra3Var3, qk5VarL5);
                    numValueOf = Integer.valueOf(iHashCode5);
                    xj1Var = m7a.b0;
                    if (ra3Var3.S) {
                        ra3Var3.b(xj1Var, numValueOf);
                    }
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD5);
                    ij1 ij1Var9 = ij1Var;
                    ij1Var9.h(olVar2, ra3Var3, Integer.valueOf((i6 >> 21) & 112));
                    ra3Var3.p(true);
                    ra3Var3.p(z8);
                    ij1Var3 = ij1Var9;
                    ra3Var4 = ra3Var3;
                }
                ra3Var4.p(z8);
                ij1Var2 = ij1Var3;
                ra3Var2 = ra3Var4;
            } else {
                ra3Var5.a0(-270514673);
                ra3Var5.p(false);
                ij1Var2 = ij1Var4;
                ra3Var2 = ra3Var5;
            }
        } else {
            ra3Var5.U();
            ij1Var2 = ij1Var4;
            ra3Var2 = ra3Var5;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new bk(fi7Var, z83Var, lu4Var2, ys2Var, zw2Var, n93Var, ij1Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0052  */
    /* JADX WARN: Code duplicated, block: B:35:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void b(ih1 ih1Var, boolean z, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, String str, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ys2 ys2Var2;
        int i4;
        zw2 zw2Var2;
        int i5;
        int i6;
        ij1 ij1Var2;
        boolean z2;
        lu4 lu4Var2;
        String str2;
        zw2 zw2Var3;
        m16 m16VarT;
        lu4 lu4Var3;
        ys2 ys2VarA;
        zw2 zw2VarA;
        Object objO;
        int i7;
        ra3Var.c0(1799879339);
        if ((i & 48) == 0) {
            i3 = (ra3Var.g(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                ys2Var2 = ys2Var;
                i3 |= ra3Var.f(ys2Var2) ? 2048 : 1024;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    zw2Var2 = zw2Var;
                    if (ra3Var.f(zw2Var2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i3 | 196608;
                if ((1572864 & i) == 0) {
                    ij1Var2 = ij1Var;
                    if (ra3Var.h(ij1Var2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i6 |= i7;
                } else {
                    ij1Var2 = ij1Var;
                }
                if ((599185 & i6) != 599184) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ra3Var.R(i6 & 1, z2)) {
                    if (i8 != 0) {
                        lu4Var3 = iu4.b;
                    } else {
                        lu4Var3 = lu4Var;
                    }
                    if (i9 != 0) {
                        ys2VarA = ts2.e(null, 3).a(ts2.d());
                    } else {
                        ys2VarA = ys2Var2;
                    }
                    if (i4 != 0) {
                        zw2VarA = ts2.g(null, 3).a(ts2.l());
                    } else {
                        zw2VarA = zw2Var2;
                    }
                    fi7 fi7VarN = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, ((i6 >> 3) & 14) | ((i6 >> 12) & 112), 0);
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = yj.b0;
                        ra3Var.k0(objO);
                    }
                    f(fi7VarN, (z83) objO, lu4Var3, ys2VarA, zw2VarA, ij1Var2, ra3Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
                    zw2Var3 = zw2VarA;
                    str2 = "AnimatedVisibility";
                    ys2Var2 = ys2VarA;
                    lu4Var2 = lu4Var3;
                } else {
                    ra3Var.U();
                    lu4Var2 = lu4Var;
                    str2 = str;
                    zw2Var3 = zw2Var2;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new jl(ih1Var, z, lu4Var2, ys2Var2, zw2Var3, str2, ij1Var, i, i2);
                }
            }
            i3 |= 24576;
            zw2Var2 = zw2Var;
            i6 = i3 | 196608;
            if ((1572864 & i) == 0) {
                ij1Var2 = ij1Var;
                if (ra3Var.h(ij1Var2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i6 |= i7;
            } else {
                ij1Var2 = ij1Var;
            }
            if ((599185 & i6) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i6 & 1, z2)) {
                if (i8 != 0) {
                    lu4Var3 = iu4.b;
                } else {
                    lu4Var3 = lu4Var;
                }
                if (i9 != 0) {
                    ys2VarA = ts2.e(null, 3).a(ts2.d());
                } else {
                    ys2VarA = ys2Var2;
                }
                if (i4 != 0) {
                    zw2VarA = ts2.g(null, 3).a(ts2.l());
                } else {
                    zw2VarA = zw2Var2;
                }
                fi7 fi7VarN2 = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, ((i6 >> 3) & 14) | ((i6 >> 12) & 112), 0);
                objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = yj.b0;
                    ra3Var.k0(objO);
                }
                f(fi7VarN2, (z83) objO, lu4Var3, ys2VarA, zw2VarA, ij1Var2, ra3Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
                zw2Var3 = zw2VarA;
                str2 = "AnimatedVisibility";
                ys2Var2 = ys2VarA;
                lu4Var2 = lu4Var3;
            } else {
                ra3Var.U();
                lu4Var2 = lu4Var;
                str2 = str;
                zw2Var3 = zw2Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new jl(ih1Var, z, lu4Var2, ys2Var2, zw2Var3, str2, ij1Var, i, i2);
            }
        }
        i3 |= 3072;
        ys2Var2 = ys2Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                zw2Var2 = zw2Var;
                if (ra3Var.f(zw2Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3 | 196608;
            if ((1572864 & i) == 0) {
                ij1Var2 = ij1Var;
                if (ra3Var.h(ij1Var2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i6 |= i7;
            } else {
                ij1Var2 = ij1Var;
            }
            if ((599185 & i6) != 599184) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i6 & 1, z2)) {
                if (i8 != 0) {
                    lu4Var3 = iu4.b;
                } else {
                    lu4Var3 = lu4Var;
                }
                if (i9 != 0) {
                    ys2VarA = ts2.e(null, 3).a(ts2.d());
                } else {
                    ys2VarA = ys2Var2;
                }
                if (i4 != 0) {
                    zw2VarA = ts2.g(null, 3).a(ts2.l());
                } else {
                    zw2VarA = zw2Var2;
                }
                fi7 fi7VarN3 = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, ((i6 >> 3) & 14) | ((i6 >> 12) & 112), 0);
                objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = yj.b0;
                    ra3Var.k0(objO);
                }
                f(fi7VarN3, (z83) objO, lu4Var3, ys2VarA, zw2VarA, ij1Var2, ra3Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
                zw2Var3 = zw2VarA;
                str2 = "AnimatedVisibility";
                ys2Var2 = ys2VarA;
                lu4Var2 = lu4Var3;
            } else {
                ra3Var.U();
                lu4Var2 = lu4Var;
                str2 = str;
                zw2Var3 = zw2Var2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new jl(ih1Var, z, lu4Var2, ys2Var2, zw2Var3, str2, ij1Var, i, i2);
            }
        }
        i3 |= 24576;
        zw2Var2 = zw2Var;
        i6 = i3 | 196608;
        if ((1572864 & i) == 0) {
            ij1Var2 = ij1Var;
            if (ra3Var.h(ij1Var2)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i6 |= i7;
        } else {
            ij1Var2 = ij1Var;
        }
        if ((599185 & i6) != 599184) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i6 & 1, z2)) {
            if (i8 != 0) {
                lu4Var3 = iu4.b;
            } else {
                lu4Var3 = lu4Var;
            }
            if (i9 != 0) {
                ys2VarA = ts2.e(null, 3).a(ts2.d());
            } else {
                ys2VarA = ys2Var2;
            }
            if (i4 != 0) {
                zw2VarA = ts2.g(null, 3).a(ts2.l());
            } else {
                zw2VarA = zw2Var2;
            }
            fi7 fi7VarN4 = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, ((i6 >> 3) & 14) | ((i6 >> 12) & 112), 0);
            objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = yj.b0;
                ra3Var.k0(objO);
            }
            f(fi7VarN4, (z83) objO, lu4Var3, ys2VarA, zw2VarA, ij1Var2, ra3Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
            zw2Var3 = zw2VarA;
            str2 = "AnimatedVisibility";
            ys2Var2 = ys2VarA;
            lu4Var2 = lu4Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            str2 = str;
            zw2Var3 = zw2Var2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jl(ih1Var, z, lu4Var2, ys2Var2, zw2Var3, str2, ij1Var, i, i2);
        }
    }

    public static final void c(sy4 sy4Var, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, String str, ij1 ij1Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        String str2;
        ra3Var.c0(657024243);
        int i2 = i | (ra3Var.f(sy4Var) ? 4 : 2) | 24624;
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            fi7 fi7VarM = lu9.m(sy4Var, "AnimatedVisibility", ra3Var, (i2 & 14) | 48);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = yj.c0;
                ra3Var.k0(objO);
            }
            iu4 iu4Var = iu4.b;
            f(fi7VarM, (z83) objO, iu4Var, ys2Var, zw2Var, ij1Var, ra3Var, 1600944);
            lu4Var2 = iu4Var;
            str2 = "AnimatedVisibility";
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            str2 = str;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new kl(sy4Var, lu4Var2, ys2Var, zw2Var, str2, ij1Var, i);
        }
    }

    public static final void d(boolean z, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, String str, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        lu4 lu4Var2;
        String str2;
        ra3Var.c0(-1448730565);
        if ((i & 6) == 0) {
            i3 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ra3Var.f(ys2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.f(zw2Var) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        if ((196608 & i) == 0) {
            i5 |= ra3Var.h(ij1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i5 & 1, (74899 & i5) != 74898)) {
            if (i4 != 0) {
                lu4Var = iu4.b;
            }
            lu4Var2 = lu4Var;
            fi7 fi7VarN = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, (i5 & 14) | ((i5 >> 9) & 112), 0);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = yj.Z;
                ra3Var.k0(objO);
            }
            int i6 = i5 << 3;
            f(fi7VarN, (z83) objO, lu4Var2, ys2Var, zw2Var, ij1Var, ra3Var, (i6 & 896) | 48 | (i6 & 7168) | (57344 & i6) | (i6 & 3670016));
            str2 = "AnimatedVisibility";
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            str2 = str;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new il(z, lu4Var2, ys2Var, zw2Var, str2, ij1Var, i, i2, 0);
        }
    }

    public static final void e(boolean z, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, String str, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ij1 ij1Var2;
        lu4 lu4Var2;
        ys2 ys2VarA;
        zw2 zw2VarA;
        String str2;
        ra3Var.c0(234057107);
        if ((i & 48) == 0) {
            i3 = (ra3Var.g(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= ra3Var.f(ys2Var) ? 2048 : 1024;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= ra3Var.f(zw2Var) ? 16384 : 8192;
        }
        int i7 = i3 | 196608;
        if ((1572864 & i) == 0) {
            ij1Var2 = ij1Var;
            i7 |= ra3Var.h(ij1Var2) ? 1048576 : 524288;
        } else {
            ij1Var2 = ij1Var;
        }
        if (ra3Var.R(i7 & 1, (599185 & i7) != 599184)) {
            if (i4 != 0) {
                lu4Var = iu4.b;
            }
            ys2VarA = i5 != 0 ? ts2.e(null, 3).a(ts2.b(null, 15)) : ys2Var;
            zw2VarA = i6 != 0 ? ts2.g(null, 3).a(ts2.j(null, 15)) : zw2Var;
            fi7 fi7VarN = lu9.n(Boolean.valueOf(z), "AnimatedVisibility", ra3Var, ((i7 >> 3) & 14) | ((i7 >> 12) & 112), 0);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = yj.a0;
                ra3Var.k0(objO);
            }
            lu4Var2 = lu4Var;
            f(fi7VarN, (z83) objO, lu4Var2, ys2VarA, zw2VarA, ij1Var2, ra3Var, (i7 & 3670016) | (i7 & 896) | 48 | (i7 & 7168) | (57344 & i7));
            str2 = "AnimatedVisibility";
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            ys2VarA = ys2Var;
            zw2VarA = zw2Var;
            str2 = str;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new il(z, lu4Var2, ys2VarA, zw2VarA, str2, ij1Var, i, i2, 1);
        }
    }

    public static final void f(fi7 fi7Var, z83 z83Var, lu4 lu4Var, ys2 ys2Var, zw2 zw2Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ys2 ys2Var2;
        zw2 zw2Var2;
        ij1 ij1Var2;
        ra3Var.c0(-497872534);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(fi7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ys2Var2 = ys2Var;
            i2 |= ra3Var.f(ys2Var2) ? 2048 : 1024;
        } else {
            ys2Var2 = ys2Var;
        }
        if ((i & 24576) == 0) {
            zw2Var2 = zw2Var;
            i2 |= ra3Var.f(zw2Var2) ? 16384 : 8192;
        } else {
            zw2Var2 = zw2Var;
        }
        int i3 = i2 | 196608;
        if ((1572864 & i) == 0) {
            ij1Var2 = ij1Var;
            i3 |= ra3Var.h(ij1Var2) ? 1048576 : 524288;
        } else {
            ij1Var2 = ij1Var;
        }
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new ml(z83Var, fi7Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarD = ia9.d(lu4Var, (o93) objO);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = ik.X;
                ra3Var.k0(objO2);
            }
            int i6 = 196608 | i5 | i4 | (i3 & 7168) | (57344 & i3);
            int i7 = i3 << 6;
            a(fi7Var, z83Var, lu4VarD, ys2Var2, zw2Var2, (n93) objO2, ij1Var2, ra3Var, i6 | (29360128 & i7) | (i7 & 234881024));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ak(fi7Var, z83Var, lu4Var, ys2Var, zw2Var, ij1Var, i);
        }
    }

    public static final kt3 g() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Cast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(2.0f);
        bj5VarK.h(3.0f, 5.0f);
        bj5VarK.g(18.0f);
        bj5VarK.o(14.0f);
        bj5VarK.g(-7.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(7.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(1.0f, 18.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(3.0f);
        bj5VarK.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        kq5.u(bj5VarK, 1.0f, 14.0f, 2.0f);
        bj5VarK.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        kq5.u(bj5VarK, 1.0f, 10.0f, 2.0f);
        bj5VarK.e(4.97f, 0.0f, 9.0f, 4.03f, 9.0f, 9.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.0f, -6.08f, -4.93f, -11.0f, -11.0f, -11.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 h() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.LooksOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(13.0f, 17.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.h(12.0f, 9.0f);
        bj5VarK.g(-1.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(8.0f);
        bj5VarK.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final js2 i(fi7 fi7Var, z83 z83Var, Object obj, ra3 ra3Var) {
        ra3Var.Y(-422486566, fi7Var);
        boolean zH = fi7Var.h();
        p00 p00Var = fi7Var.a;
        js2 js2Var = js2.W;
        js2 js2Var2 = js2.V;
        js2 js2Var3 = js2.U;
        if (zH) {
            ra3Var.a0(-212166497);
            ra3Var.p(false);
            if (((Boolean) z83Var.n(obj)).booleanValue()) {
                js2Var = js2Var2;
            } else if (!((Boolean) z83Var.n(p00Var.u())).booleanValue()) {
                js2Var = js2Var3;
            }
        } else {
            ra3Var.a0(-211886815);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object value = fi7Var.e.getValue();
            if (((Boolean) z83Var.n(p00Var.u())).booleanValue() || (value != null && ((Boolean) z83Var.n(value)).booleanValue())) {
                oy4Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) z83Var.n(obj)).booleanValue()) {
                js2Var = js2Var2;
            } else if ((value != null && ((Boolean) z83Var.n(value)).booleanValue()) || !((Boolean) oy4Var.getValue()).booleanValue()) {
                js2Var = js2Var3;
            }
            ra3Var.p(false);
        }
        ra3Var.p(false);
        return js2Var;
    }

    public static Bundle j(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(do4.class.getClassLoader());
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }
}
