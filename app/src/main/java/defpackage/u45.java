package defpackage;

import android.R;
import android.app.Activity;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.BatteryManager;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u45 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ u45(h17 h17Var, eb2 eb2Var, f17 f17Var, bp7 bp7Var) {
        this.U = 12;
        this.V = h17Var;
        this.W = eb2Var;
        this.X = bp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v203, types: [z83] */
    /* JADX WARN: Type inference failed for: r1v12, types: [et2, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        hb4 hb4Var;
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        sc7 sc7Var;
        sc7 sc7Var2;
        tc7 tc7Var;
        tc7 tc7Var2;
        sc7 sc7Var3;
        sc7 sc7Var4;
        tc7 tc7Var3;
        tc7 tc7Var4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        e26 e26Var;
        int i = this.U;
        int i2 = 3;
        final int i3 = 2;
        int i4 = 17;
        ?? r6 = 0;
        ac7 ac7Var = null;
        r6 = 0;
        int iIntValue = 0;
        mm7 mm7Var = mm7.a;
        final int i5 = 1;
        Object obj2 = this.W;
        Object obj3 = this.X;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                mo6 mo6Var = (mo6) obj2;
                qz6 qz6Var = (qz6) obj3;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fFloatValue = ((Number) ((lj) obj4).e()).floatValue();
                long jD0 = lj2Var.d0();
                ic1 ic1VarJ = lj2Var.J();
                long jY = ic1VarJ.y();
                ic1VarJ.q().m();
                try {
                    ((i36) ic1VarJ.V).R(fFloatValue, jD0);
                    d89.c(lj2Var, mo6Var.a(lj2Var.d(), lj2Var.getLayoutDirection(), lj2Var), ((ef1) qz6Var.getValue()).a, 60);
                    return mm7Var;
                } finally {
                    uq1.r(ic1VarJ, jY);
                }
            case 1:
                qc3 qc3Var = (qc3) obj4;
                kl0 kl0Var = (kl0) obj2;
                Context context = (Context) obj3;
                a55 a55Var = (a55) df1.I(((Integer) obj).intValue(), a55.b0);
                if (a55Var != null) {
                    xq7.I(qc3Var, new jn2(qc3Var, a55Var, (rp1) r6, 21));
                    if (a55Var == a55.VOICE && !kl0Var.a) {
                        ((z83) kl0Var.b).n(context);
                    }
                }
                return mm7Var;
            case 2:
                z83 z83Var = (z83) obj2;
                ac7 ac7Var2 = (ac7) obj;
                ac7Var2.getClass();
                ((oy4) obj3).setValue(ac7Var2);
                nm nmVar = ac7Var2.a;
                if (!oz3.d(nmVar.V, (String) obj4)) {
                    z83Var.n(nmVar.V);
                }
                return mm7Var;
            case 3:
                ?? r1 = (et2) obj4;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94Var.h(((y) r1).b(), null, new j5(16, r1), new ij1(2039820996, true, new vx0(r1, r1, (Set) obj2, (vw6) obj3, 3)));
                return mm7Var;
            case 4:
                ia6 ia6Var = (ia6) obj4;
                na6 na6Var = (na6) obj3;
                hy4 hy4Var = ia6Var.V;
                if (hy4Var.b(obj2)) {
                    b66.m("Key ", obj2, " was used multiple times ");
                    return null;
                }
                ia6Var.U.remove(obj2);
                hy4Var.m(obj2, na6Var);
                return new ek(i2, ia6Var, obj2, na6Var);
            case 5:
                vj6 vj6Var = (vj6) obj4;
                String str = (String) obj2;
                oy4 oy4Var = (oy4) obj3;
                uj6 uj6Var = (uj6) obj;
                uj6Var.getClass();
                if (vj6Var != null) {
                    vj6Var.b.k(str, uj6Var);
                } else {
                    oy4Var.setValue(uj6Var);
                }
                return mm7Var;
            case 6:
                x8a x8aVar = (x8a) obj4;
                b66 b66Var = (b66) obj2;
                f26 f26Var = (f26) obj3;
                lq5 lq5Var = (lq5) obj;
                long j = lq5Var.c;
                rb7 rb7Var = (rb7) x8aVar.X;
                if (rb7Var.k() && rb7Var.n().a.V.length() != 0 && (hb4Var = rb7Var.d) != null && hb4Var.d() != null) {
                    x8aVar.t(rb7Var.n(), j, false, b66Var);
                    iIntValue = 1;
                }
                if (iIntValue != 0) {
                    lq5Var.a();
                    f26Var.U = true;
                }
                return mm7Var;
            case 7:
                xj1 xj1Var = (xj1) obj3;
                Throwable th = (Throwable) obj;
                ((ip1) obj4).n(th);
                o90 o90Var = (o90) ((gh5) obj2).X;
                o90Var.j(th, false);
                while (true) {
                    Object objB = c91.b(o90Var.q());
                    if (objB == null) {
                        return mm7Var;
                    }
                    xj1Var.k(objB, th);
                }
                break;
            case 8:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                ay6.m(w64Var, (fy6) obj4, (x83) obj2, (jw7) obj3);
                w64Var.a();
                return mm7Var;
            case 9:
                dt7 dt7Var = (dt7) obj4;
                gi5 gi5Var = (gi5) obj2;
                oy4 oy4Var2 = (oy4) obj3;
                float fI = ln4.i(((Float) obj).floatValue() * 10.0f) / 10.0f;
                if (Math.abs(fI) <= 0.05f) {
                    fI = 0.0f;
                }
                int i6 = ln4.i(10.0f * fI);
                if (i6 != gi5Var.a()) {
                    gi5Var.i(i6);
                    dt7Var.d();
                }
                oy4Var2.setValue(Float.valueOf(fI));
                return mm7Var;
            case 10:
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, "elements", new ij1(-1903997895, true, new v21(15, (l07) obj4, (a17) obj2, (c17) obj3)), 2);
                return mm7Var;
            case 11:
                c17 c17Var = (c17) obj4;
                xq7.I(c17Var, new on(c17Var, (l07) obj2, (m07) obj3, ((Boolean) obj).booleanValue(), (rp1) null));
                return mm7Var;
            case 12:
                h17 h17Var = (h17) obj4;
                bp7 bp7Var = (bp7) obj3;
                Throwable th2 = (Throwable) obj;
                if (!(th2 instanceof gs3) || ((gs3) th2).U != 3) {
                    throw null;
                }
                t7a.e(h17Var.b.e, null, null, new vj(h17Var, bp7Var, (f17) null, (rp1) null), 3);
                return mm7Var;
            case 13:
                Resources resources = (Resources) obj4;
                wc7 wc7Var = (wc7) obj2;
                hd7 hd7Var = (hd7) obj3;
                er0 er0Var = (er0) obj;
                return new ch5(Float.valueOf(f9a.k(resources, wc7Var, hd7Var, er0Var, true)), Float.valueOf(f9a.k(resources, wc7Var, hd7Var, er0Var, false)));
            case 14:
                z83 z83Var2 = (z83) obj2;
                jc7 jc7Var = (jc7) ((j26) obj3).U;
                ac7 ac7VarR = ((ds1) obj4).r((List) obj);
                if (jc7Var != null) {
                    jc7Var.a(null, ac7VarR);
                }
                z83Var2.n(ac7VarR);
                return mm7Var;
            case 15:
                xa7 xa7Var = (xa7) obj2;
                f26 f26Var2 = (f26) obj3;
                fb7 fb7Var = (fb7) obj;
                switch (((w34) obj4).ordinal()) {
                    case 0:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (!ad7.c(fb7Var.f)) {
                                boolean zF = fb7Var.f();
                                long j2 = fb7Var.f;
                                if (!zF) {
                                    int iE = ad7.e(j2);
                                    fb7Var.q(iE, iE);
                                } else {
                                    int iF = ad7.f(j2);
                                    fb7Var.q(iF, iF);
                                }
                            } else {
                                fb7Var.i();
                            }
                        }
                        break;
                    case 1:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (!ad7.c(fb7Var.f)) {
                                boolean zF2 = fb7Var.f();
                                long j3 = fb7Var.f;
                                if (!zF2) {
                                    int iF2 = ad7.f(j3);
                                    fb7Var.q(iF2, iF2);
                                } else {
                                    int iE2 = ad7.e(j3);
                                    fb7Var.q(iE2, iE2);
                                }
                            } else {
                                fb7Var.m();
                            }
                        }
                        break;
                    case 2:
                        zc7 zc7Var = fb7Var.e;
                        zc7Var.a = null;
                        nm nmVar2 = fb7Var.g;
                        String str2 = nmVar2.V;
                        String str3 = nmVar2.V;
                        if (str2.length() > 0) {
                            if (!fb7Var.f()) {
                                zc7Var.a = null;
                                if (str3.length() > 0 && (numE = fb7Var.e()) != null) {
                                    int iIntValue2 = numE.intValue();
                                    fb7Var.q(iIntValue2, iIntValue2);
                                }
                            } else {
                                zc7Var.a = null;
                                if (str3.length() > 0 && (numD = fb7Var.d()) != null) {
                                    int iIntValue3 = numD.intValue();
                                    fb7Var.q(iIntValue3, iIntValue3);
                                }
                            }
                        }
                        break;
                    case 3:
                        zc7 zc7Var2 = fb7Var.e;
                        zc7Var2.a = null;
                        nm nmVar3 = fb7Var.g;
                        String str4 = nmVar3.V;
                        String str5 = nmVar3.V;
                        if (str4.length() > 0) {
                            if (!fb7Var.f()) {
                                zc7Var2.a = null;
                                if (str5.length() > 0 && (numD2 = fb7Var.d()) != null) {
                                    int iIntValue4 = numD2.intValue();
                                    fb7Var.q(iIntValue4, iIntValue4);
                                }
                            } else {
                                zc7Var2.a = null;
                                if (str5.length() > 0 && (numE2 = fb7Var.e()) != null) {
                                    int iIntValue5 = numE2.intValue();
                                    fb7Var.q(iIntValue5, iIntValue5);
                                }
                            }
                        }
                        break;
                    case 4:
                        fb7Var.j();
                        break;
                    case 5:
                        fb7Var.l();
                        break;
                    case 6:
                        fb7Var.o();
                        break;
                    case 7:
                        fb7Var.n();
                        break;
                    case 8:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (!fb7Var.f()) {
                                fb7Var.n();
                            } else {
                                fb7Var.o();
                            }
                        }
                        break;
                    case 9:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (!fb7Var.f()) {
                                fb7Var.o();
                            } else {
                                fb7Var.n();
                            }
                        }
                        break;
                    case 10:
                        if (fb7Var.g.V.length() > 0 && (sc7Var = fb7Var.c) != null) {
                            int iG = fb7Var.g(sc7Var, -1);
                            fb7Var.q(iG, iG);
                        }
                        break;
                    case 11:
                        if (fb7Var.g.V.length() > 0 && (sc7Var2 = fb7Var.c) != null) {
                            int iG2 = fb7Var.g(sc7Var2, 1);
                            fb7Var.q(iG2, iG2);
                        }
                        break;
                    case 12:
                    case 48:
                        break;
                    case 13:
                        if (fb7Var.g.V.length() > 0 && (tc7Var = fb7Var.i) != null) {
                            int iH = fb7Var.h(tc7Var, -1);
                            fb7Var.q(iH, iH);
                        }
                        break;
                    case 14:
                        if (fb7Var.g.V.length() > 0 && (tc7Var2 = fb7Var.i) != null) {
                            int iH2 = fb7Var.h(tc7Var2, 1);
                            fb7Var.q(iH2, iH2);
                        }
                        break;
                    case 15:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            fb7Var.q(0, 0);
                        }
                        break;
                    case 16:
                        fb7Var.e.a = null;
                        nm nmVar4 = fb7Var.g;
                        if (nmVar4.V.length() > 0) {
                            int length = nmVar4.V.length();
                            fb7Var.q(length, length);
                        }
                        break;
                    case 17:
                        xa7Var.b.d(false);
                        break;
                    case 18:
                        xa7Var.b.p();
                        break;
                    case 19:
                        xa7Var.b.f();
                        break;
                    case 20:
                        List listA = fb7Var.a(new ri6(25));
                        if (listA != null) {
                            xa7Var.a(listA);
                        }
                        break;
                    case 21:
                        List listA2 = fb7Var.a(new ri6(26));
                        if (listA2 != null) {
                            xa7Var.a(listA2);
                        }
                        break;
                    case 22:
                        List listA3 = fb7Var.a(new ri6(27));
                        if (listA3 != null) {
                            xa7Var.a(listA3);
                        }
                        break;
                    case 23:
                        List listA4 = fb7Var.a(new ri6(28));
                        if (listA4 != null) {
                            xa7Var.a(listA4);
                        }
                        break;
                    case 24:
                        List listA5 = fb7Var.a(new ri6(29));
                        if (listA5 != null) {
                            xa7Var.a(listA5);
                        }
                        break;
                    case 25:
                        List listA6 = fb7Var.a(new wa7(0));
                        if (listA6 != null) {
                            xa7Var.a(listA6);
                        }
                        break;
                    case 26:
                        fb7Var.e.a = null;
                        nm nmVar5 = fb7Var.g;
                        if (nmVar5.V.length() > 0) {
                            fb7Var.q(0, nmVar5.V.length());
                        }
                        break;
                    case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                        fb7Var.i();
                        fb7Var.p();
                        break;
                    case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                        fb7Var.m();
                        fb7Var.p();
                        break;
                    case 29:
                        if (fb7Var.g.V.length() > 0 && (sc7Var3 = fb7Var.c) != null) {
                            int iG3 = fb7Var.g(sc7Var3, -1);
                            fb7Var.q(iG3, iG3);
                        }
                        fb7Var.p();
                        break;
                    case 30:
                        if (fb7Var.g.V.length() > 0 && (sc7Var4 = fb7Var.c) != null) {
                            int iG4 = fb7Var.g(sc7Var4, 1);
                            fb7Var.q(iG4, iG4);
                        }
                        fb7Var.p();
                        break;
                    case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                        if (fb7Var.g.V.length() > 0 && (tc7Var3 = fb7Var.i) != null) {
                            int iH3 = fb7Var.h(tc7Var3, -1);
                            fb7Var.q(iH3, iH3);
                        }
                        fb7Var.p();
                        break;
                    case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                        if (fb7Var.g.V.length() > 0 && (tc7Var4 = fb7Var.i) != null) {
                            int iH4 = fb7Var.h(tc7Var4, 1);
                            fb7Var.q(iH4, iH4);
                        }
                        fb7Var.p();
                        break;
                    case 33:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            fb7Var.q(0, 0);
                        }
                        fb7Var.p();
                        break;
                    case 34:
                        fb7Var.e.a = null;
                        nm nmVar6 = fb7Var.g;
                        if (nmVar6.V.length() > 0) {
                            int length2 = nmVar6.V.length();
                            fb7Var.q(length2, length2);
                        }
                        fb7Var.p();
                        break;
                    case 35:
                        zc7 zc7Var3 = fb7Var.e;
                        zc7Var3.a = null;
                        nm nmVar7 = fb7Var.g;
                        String str6 = nmVar7.V;
                        String str7 = nmVar7.V;
                        if (str6.length() > 0) {
                            if (fb7Var.f()) {
                                zc7Var3.a = null;
                                if (str7.length() > 0 && (numE3 = fb7Var.e()) != null) {
                                    int iIntValue6 = numE3.intValue();
                                    fb7Var.q(iIntValue6, iIntValue6);
                                }
                            } else {
                                zc7Var3.a = null;
                                if (str7.length() > 0 && (numD3 = fb7Var.d()) != null) {
                                    int iIntValue7 = numD3.intValue();
                                    fb7Var.q(iIntValue7, iIntValue7);
                                }
                            }
                        }
                        fb7Var.p();
                        break;
                    case 36:
                        zc7 zc7Var4 = fb7Var.e;
                        zc7Var4.a = null;
                        nm nmVar8 = fb7Var.g;
                        String str8 = nmVar8.V;
                        String str9 = nmVar8.V;
                        if (str8.length() > 0) {
                            if (fb7Var.f()) {
                                zc7Var4.a = null;
                                if (str9.length() > 0 && (numD4 = fb7Var.d()) != null) {
                                    int iIntValue8 = numD4.intValue();
                                    fb7Var.q(iIntValue8, iIntValue8);
                                }
                            } else {
                                zc7Var4.a = null;
                                if (str9.length() > 0 && (numE4 = fb7Var.e()) != null) {
                                    int iIntValue9 = numE4.intValue();
                                    fb7Var.q(iIntValue9, iIntValue9);
                                }
                            }
                        }
                        fb7Var.p();
                        break;
                    case 37:
                        fb7Var.j();
                        fb7Var.p();
                        break;
                    case 38:
                        fb7Var.l();
                        fb7Var.p();
                        break;
                    case 39:
                        fb7Var.o();
                        fb7Var.p();
                        break;
                    case 40:
                        fb7Var.n();
                        fb7Var.p();
                        break;
                    case 41:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (fb7Var.f()) {
                                fb7Var.o();
                            } else {
                                fb7Var.n();
                            }
                        }
                        fb7Var.p();
                        break;
                    case 42:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            if (fb7Var.f()) {
                                fb7Var.n();
                            } else {
                                fb7Var.o();
                            }
                        }
                        fb7Var.p();
                        break;
                    case 43:
                        fb7Var.e.a = null;
                        if (fb7Var.g.V.length() > 0) {
                            long j4 = fb7Var.f;
                            int i7 = ad7.c;
                            int i8 = (int) (j4 & 4294967295L);
                            fb7Var.q(i8, i8);
                        }
                        break;
                    case 44:
                        if (!xa7Var.e) {
                            xa7Var.a(qz8.k(new zh1("\n", 1)));
                        } else {
                            f26Var2.U = xa7Var.a.x.V.r.b(xa7Var.l);
                        }
                        break;
                    case 45:
                        if (!xa7Var.e) {
                            xa7Var.a(qz8.k(new zh1("\t", 1)));
                        } else {
                            f26Var2.U = false;
                        }
                        break;
                    case 46:
                        fm7 fm7Var = xa7Var.h;
                        if (fm7Var != null) {
                            fm7Var.a(ac7.a(fb7Var.h, fb7Var.g, fb7Var.f, 4));
                        }
                        fm7 fm7Var2 = xa7Var.h;
                        if (fm7Var2 != null) {
                            e26 e26Var2 = fm7Var2.a;
                            if (e26Var2 != null && (e26Var = (e26) e26Var2.V) != null) {
                                fm7Var2.a = e26Var;
                                fm7Var2.c -= ((ac7) e26Var2.W).a.V.length();
                                fm7Var2.b = new e26(i4, fm7Var2.b, (ac7) e26Var2.W);
                                r6 = (ac7) e26Var.W;
                            }
                            if (r6 != 0) {
                                xa7Var.k.n(r6);
                            }
                        }
                        break;
                    case 47:
                        fm7 fm7Var3 = xa7Var.h;
                        if (fm7Var3 != null) {
                            e26 e26Var3 = fm7Var3.b;
                            if (e26Var3 != null) {
                                fm7Var3.b = (e26) e26Var3.V;
                                ac7 ac7Var3 = (ac7) e26Var3.W;
                                fm7Var3.a = new e26(i4, fm7Var3.a, ac7Var3);
                                fm7Var3.c = ac7Var3.a.V.length() + fm7Var3.c;
                                ac7Var = (ac7) e26Var3.W;
                            }
                            if (ac7Var != null) {
                                xa7Var.k.n(ac7Var);
                            }
                        }
                        break;
                    default:
                        ev2.m();
                        return null;
                }
                return mm7Var;
            case 16:
                final rb7 rb7Var2 = (rb7) obj4;
                gr1 gr1Var = (gr1) obj2;
                Context context2 = (Context) obj3;
                n97 n97Var = (n97) obj;
                yx4 yx4Var = n97Var.a;
                yx4 yx4Var2 = n97Var.a;
                ba7 ba7Var = ba7.b;
                yx4Var.a(ba7Var);
                x97[] x97VarArr = x97.V;
                boolean z = (ad7.c(rb7Var2.n().b) || !rb7Var2.j() || rb7Var2.g == null) ? false : true;
                int i9 = 24;
                ga5 ga5Var = new ga5(i9, gr1Var, new mb7(rb7Var2, r6, i5));
                Resources resources2 = context2.getResources();
                pp5 pp5Var = new pp5(ga5Var, null, 1);
                if (z) {
                    yx4Var2.a(new w97(mt9.a, resources2.getString(R.string.cut), R.attr.actionModeCutDrawable, pp5Var));
                }
                x97[] x97VarArr2 = x97.V;
                boolean z2 = (ad7.c(rb7Var2.n().b) || rb7Var2.g == null) ? false : true;
                ga5 ga5Var2 = new ga5(i9, gr1Var, new mb7(rb7Var2, r6, i3));
                Resources resources3 = context2.getResources();
                pp5 pp5Var2 = new pp5(ga5Var2, null, 1);
                if (z2) {
                    yx4Var2.a(new w97(mt9.b, resources3.getString(R.string.copy), R.attr.actionModeCopyDrawable, pp5Var2));
                }
                x97[] x97VarArr3 = x97.V;
                boolean z3 = rb7Var2.j() && ((Boolean) rb7Var2.w.getValue()).booleanValue() && rb7Var2.g != null;
                ga5 ga5Var3 = new ga5(i9, gr1Var, new mb7(rb7Var2, r6, i2));
                Resources resources4 = context2.getResources();
                pp5 pp5Var3 = new pp5(ga5Var3, null, 1);
                if (z3) {
                    yx4Var2.a(new w97(mt9.c, resources4.getString(R.string.paste), R.attr.actionModePasteDrawable, pp5Var3));
                }
                x97[] x97VarArr4 = x97.V;
                boolean z4 = ad7.d(rb7Var2.n().b) != rb7Var2.n().a.V.length();
                final int i10 = 0;
                x83 x83Var = new x83() { // from class: vb7
                    @Override // defpackage.x83
                    public final Object c() {
                        int i11 = i10;
                        mm7 mm7Var2 = mm7.a;
                        rb7 rb7Var3 = rb7Var2;
                        switch (i11) {
                            case 0:
                                return Boolean.valueOf(!rb7Var3.A);
                            case 1:
                                ac7 ac7VarE = rb7.e(rb7Var3.n().a, faa.a(0, rb7Var3.n().a.V.length()));
                                rb7Var3.c.n(ac7VarE);
                                long j5 = ac7VarE.b;
                                rb7Var3.v = new ad7(j5);
                                rb7Var3.t = ac7.a(rb7Var3.t, null, j5, 5);
                                rb7Var3.h(true);
                                return mm7Var2;
                            default:
                                x83 x83Var2 = rb7Var3.f;
                                if (x83Var2 != null) {
                                    x83Var2.c();
                                }
                                return mm7Var2;
                        }
                    }
                };
                x83 x83Var2 = new x83() { // from class: vb7
                    @Override // defpackage.x83
                    public final Object c() {
                        int i11 = i5;
                        mm7 mm7Var2 = mm7.a;
                        rb7 rb7Var3 = rb7Var2;
                        switch (i11) {
                            case 0:
                                return Boolean.valueOf(!rb7Var3.A);
                            case 1:
                                ac7 ac7VarE = rb7.e(rb7Var3.n().a, faa.a(0, rb7Var3.n().a.V.length()));
                                rb7Var3.c.n(ac7VarE);
                                long j5 = ac7VarE.b;
                                rb7Var3.v = new ad7(j5);
                                rb7Var3.t = ac7.a(rb7Var3.t, null, j5, 5);
                                rb7Var3.h(true);
                                return mm7Var2;
                            default:
                                x83 x83Var3 = rb7Var3.f;
                                if (x83Var3 != null) {
                                    x83Var3.c();
                                }
                                return mm7Var2;
                        }
                    }
                };
                Resources resources5 = context2.getResources();
                pp5 pp5Var4 = new pp5(x83Var2, x83Var, 1);
                if (z4) {
                    yx4Var2.a(new w97(mt9.d, resources5.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, pp5Var4));
                }
                x97[] x97VarArr5 = x97.V;
                boolean z5 = rb7Var2.j() && ad7.c(rb7Var2.n().b);
                x83 x83Var3 = new x83() { // from class: vb7
                    @Override // defpackage.x83
                    public final Object c() {
                        int i11 = i3;
                        mm7 mm7Var2 = mm7.a;
                        rb7 rb7Var3 = rb7Var2;
                        switch (i11) {
                            case 0:
                                return Boolean.valueOf(!rb7Var3.A);
                            case 1:
                                ac7 ac7VarE = rb7.e(rb7Var3.n().a, faa.a(0, rb7Var3.n().a.V.length()));
                                rb7Var3.c.n(ac7VarE);
                                long j5 = ac7VarE.b;
                                rb7Var3.v = new ad7(j5);
                                rb7Var3.t = ac7.a(rb7Var3.t, null, j5, 5);
                                rb7Var3.h(true);
                                return mm7Var2;
                            default:
                                x83 x83Var4 = rb7Var3.f;
                                if (x83Var4 != null) {
                                    x83Var4.c();
                                }
                                return mm7Var2;
                        }
                    }
                };
                Resources resources6 = context2.getResources();
                pp5 pp5Var5 = new pp5(x83Var3, null, 1);
                if (z5) {
                    yx4Var2.a(new w97(mt9.e, resources6.getString(R.string.autofill), 0, pp5Var5));
                }
                yx4Var2.a(ba7Var);
                return mm7Var;
            case 17:
                Context context3 = (Context) obj4;
                ((kf2) obj).getClass();
                sq7 sq7Var = new sq7(i5, (gi5) obj3, (AudioManager) obj2);
                context3.registerReceiver(sq7Var, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                return new my(i4, context3, sq7Var);
            case 18:
                Context context4 = (Context) obj4;
                ((kf2) obj).getClass();
                IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                sq7 sq7Var2 = new sq7(iIntValue, (oy4) obj3, (BatteryManager) obj2);
                context4.registerReceiver(sq7Var2, intentFilter);
                return new my(14, context4, sq7Var2);
            default:
                oy4 oy4Var3 = (oy4) obj4;
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj2;
                Activity activity = (Activity) obj3;
                z3 z3Var = (z3) obj;
                int i11 = WidgetPickerActivity.A0;
                z3Var.getClass();
                Intent intent = z3Var.V;
                if (intent != null) {
                    Integer num = (Integer) oy4Var3.getValue();
                    iIntValue = intent.getIntExtra("appWidgetId", num != null ? num.intValue() : 0);
                } else {
                    Integer num2 = (Integer) oy4Var3.getValue();
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                }
                int i12 = iIntValue;
                if (z3Var.U != -1 || i12 == 0) {
                    if (i12 != 0) {
                        widgetPickerActivity.x().g.deleteAppWidgetId(i12);
                    }
                    oy4Var3.setValue(null);
                } else {
                    AppWidgetProviderInfo appWidgetInfo = widgetPickerActivity.x().f.getAppWidgetInfo(i12);
                    if ((appWidgetInfo != null ? appWidgetInfo.configure : null) == null) {
                        rx7 rx7VarX = widgetPickerActivity.x();
                        xq7.I(rx7VarX, new e10(rx7VarX, i12, (rp1) r6, 13));
                        oy4Var3.setValue(null);
                    } else if (activity != null) {
                        widgetPickerActivity.x().g.startAppWidgetConfigureActivityForResult(activity, i12, 0, widgetPickerActivity.y0, null);
                    }
                }
                return mm7Var;
        }
    }

    public /* synthetic */ u45(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }
}
