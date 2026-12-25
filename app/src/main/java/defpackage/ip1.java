package defpackage;

import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.util.Log;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ip1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ ip1(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        boolean zA;
        String strConcat;
        int length;
        int i;
        String str;
        int i2 = this.U;
        boolean z = false;
        int i3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.V;
        switch (i2) {
            case 0:
                gp1 gp1Var = (gp1) obj;
                gp1Var.getClass();
                zz2 zz2Var = new zz2((bc2) obj2);
                while (zz2Var.hasNext()) {
                    cj3 cj3Var = (cj3) zz2Var.next();
                    try {
                        gp1 gp1Var2 = gp1.e;
                        gp1 gp1VarA = g59.a(cj3Var.a);
                        zA = new gp1(gp1VarA.c, gp1VarA.d, cj3Var.b).a(gp1Var);
                    } catch (hz unused) {
                        zA = false;
                    }
                    if (zA) {
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case 1:
                ie0 ie0Var = (ie0) obj2;
                Throwable th = (Throwable) obj;
                if (th == null) {
                    ie0Var.a(null);
                } else if (th instanceof CancellationException) {
                    ie0Var.b();
                } else {
                    ie0Var.c(th);
                }
                return mm7Var;
            case 2:
                nz1 nz1Var = (nz1) obj2;
                g77 g77Var = nz1Var.c0;
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    nz1Var.a0.c(new b03(th2));
                }
                if (g77Var.e()) {
                    ((k17) g77Var.getValue()).close();
                }
                return mm7Var;
            case 3:
                y92 y92Var = (y92) obj;
                y92Var.getClass();
                ((i35) obj2).n(y92Var);
                return mm7Var;
            case 4:
                ((v04) obj2).y0();
                return mm7Var;
            case 5:
                ((se2) obj2).f0 = true;
                return mm7Var;
            case 6:
                i86 i86Var = (i86) obj2;
                jh2 jh2Var = (jh2) obj;
                if (!jh2Var.U.h0) {
                    return ni7.V;
                }
                jh2 jh2Var2 = jh2Var.j0;
                ni7 ni7Var = ni7.U;
                if (jh2Var2 != null) {
                    ip1 ip1Var = new ip1(6, i86Var);
                    if (ip1Var.n(jh2Var2) == ni7Var) {
                        i18.i(jh2Var2, ip1Var);
                    }
                }
                jh2Var.j0 = null;
                jh2Var.i0 = null;
                return ni7Var;
            case 7:
                ((rg4) obj2).c();
                return mm7Var;
            case 8:
                rb3 rb3Var = (rb3) obj;
                return Boolean.valueOf(rb3Var instanceof wi2 ? ((Boolean) ((q60) obj2).n(rb3Var)).booleanValue() : true);
            case 9:
                sl2 sl2Var = (sl2) obj2;
                j21 j21Var = (j21) obj;
                j21Var.getClass();
                xq7.I(sl2Var, new ou0((Object) sl2Var, (Object) j21Var, (rp1) (objArr == true ? 1 : 0), 29));
                return mm7Var;
            case 10:
                jo2 jo2Var = (jo2) obj2;
                xq7.I(jo2Var, new fa(jo2Var, ((Float) obj).floatValue(), objArr2 == true ? 1 : 0, 4));
                return mm7Var;
            case 11:
                fo2 fo2Var = (fo2) obj;
                String str2 = ((fo2) obj2) == fo2Var ? " > " : "   ";
                if (!(fo2Var instanceof zh1)) {
                    if (fo2Var instanceof um6) {
                        um6 um6Var = (um6) fo2Var;
                        length = um6Var.a.V.length();
                        i = um6Var.b;
                        str = "SetComposingTextCommand(text.length=";
                    } else if (fo2Var instanceof tm6) {
                        strConcat = ((tm6) fo2Var).toString();
                    } else if (fo2Var instanceof yb2) {
                        strConcat = ((yb2) fo2Var).toString();
                    } else if (fo2Var instanceof zb2) {
                        strConcat = ((zb2) fo2Var).toString();
                    } else if (fo2Var instanceof vm6) {
                        strConcat = ((vm6) fo2Var).toString();
                    } else if (fo2Var instanceof c03) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (fo2Var instanceof wb2) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strD = m26.a(fo2Var.getClass()).d();
                        if (strD == null) {
                            strD = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strD);
                    }
                    return str2.concat(strConcat);
                }
                zh1 zh1Var = (zh1) fo2Var;
                length = zh1Var.a.V.length();
                i = zh1Var.b;
                str = "CommitTextCommand(text.length=";
                strConcat = kq5.k(length, i, str, ", newCursorPosition=", ")");
                return str2.concat(strConcat);
            case 12:
                ty4 ty4Var = (ty4) obj2;
                Object[] objArr3 = ty4Var.U;
                int i4 = ty4Var.W;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((un4) objArr3[i5]).d();
                }
                return mm7Var;
            case 13:
                xj7 xj7Var = (xj7) obj;
                return ((o53) obj2).a(new xj7(null, xj7Var.b, xj7Var.c, xj7Var.d, xj7Var.e)).getValue();
            case 14:
                wd3 wd3Var = (wd3) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                RuntimeShader runtimeShader = wd3Var.i0;
                if (runtimeShader != null && Float.intBitsToFloat((int) (v66Var.l0 >> 32)) > 0.0f && Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) > 0.0f) {
                    try {
                        float fB = v66Var.n0.b() * 3.0f;
                        if (fB < 1.0f) {
                            fB = 1.0f;
                        }
                        runtimeShader.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (4294967295L & v66Var.l0)));
                        runtimeShader.setFloatUniform("time", ((Number) wd3Var.j0.e()).floatValue());
                        runtimeShader.setFloatUniform("sparkleSize", fB);
                        runtimeShader.setFloatUniform("density", xu9.b(v66Var.n0.b(), 0.01f, 0.99f));
                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader, "composable");
                        renderEffectCreateRuntimeShaderEffect.getClass();
                        v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect));
                    } catch (Exception e) {
                        Log.e("GlitterModifier", "Failed to apply AGSL Shader", e);
                    }
                    break;
                }
                return mm7Var;
            case 15:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i6 = GlobalActionBarService.C0;
                bo6 bo6Var = ((GlobalActionBarService) obj2).e0;
                if (bo6Var != null) {
                    bo6Var.a(zBooleanValue);
                    return mm7Var;
                }
                oz3.i("shadeBlockController");
                throw null;
            case 16:
                o90 o90Var = (o90) obj2;
                if (pe3.b.compareAndSet(false, true)) {
                    o90Var.c(mm7Var);
                }
                return mm7Var;
            case 17:
                lj2 lj2Var = (lj2) obj;
                am0 am0VarQ = lj2Var.J().q();
                n93 n93Var = ((vg3) obj2).X;
                if (n93Var != null) {
                    n93Var.k(am0VarQ, (tg3) lj2Var.J().W);
                }
                return mm7Var;
            case 18:
                zg3 zg3Var = (zg3) obj2;
                dr7 dr7Var = (dr7) obj;
                zg3Var.g(dr7Var);
                z83 z83Var = zg3Var.i;
                if (z83Var != null) {
                    z83Var.n(dr7Var);
                }
                return mm7Var;
            case 19:
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                ((uk3) obj2).c = c64Var;
                return mm7Var;
            case 20:
                zk3 zk3Var = (zk3) obj2;
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                zk3Var.j0.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var2.l0 >> 32)), Float.intBitsToFloat((int) (v66Var2.l0 & 4294967295L)));
                zk3Var.j0.setFloatUniform("time", ((Number) zk3Var.k0.e()).floatValue());
                zk3Var.j0.setFloatUniform("intensity", zk3Var.i0);
                RenderEffect renderEffectCreateRuntimeShaderEffect2 = RenderEffect.createRuntimeShaderEffect(zk3Var.j0, "composable");
                renderEffectCreateRuntimeShaderEffect2.getClass();
                v66Var2.k(new tg(renderEffectCreateRuntimeShaderEffect2));
                return mm7Var;
            case 21:
                ea5 ea5Var = (ea5) obj2;
                Throwable th3 = (Throwable) obj;
                if (ln3.X.decrementAndGet(ea5Var) <= 0) {
                    if (th3 == null) {
                        ea5Var.close();
                    } else {
                        CancellationException cancellationExceptionB = th3 instanceof CancellationException ? (CancellationException) th3 : null;
                        if (cancellationExceptionB == null) {
                            cancellationExceptionB = dv9.b("Client scope is canceled", th3);
                        }
                        l69.c(ea5Var, cancellationExceptionB);
                    }
                }
                return mm7Var;
            case 22:
                pn3 pn3Var = (pn3) obj2;
                cn3 cn3Var = (cn3) obj;
                cn3Var.getClass();
                wl1 wl1Var = (wl1) cn3Var.b0.a(qn3.a, new tj2(17));
                Object obj3 = cn3Var.d0.b.get(pn3Var.getKey());
                obj3.getClass();
                Object objO = pn3Var.o((z83) obj3);
                pn3Var.h(objO, cn3Var);
                wl1Var.e(pn3Var.getKey(), objO);
                return mm7Var;
            case 23:
                cn3 cn3Var2 = (cn3) obj2;
                if (((Throwable) obj) != null) {
                    cn3Var2.c0.t(v58.e);
                }
                return mm7Var;
            case 24:
                y37 y37Var = (y37) obj2;
                Throwable th4 = (Throwable) obj;
                eg4 eg4Var = po3.a;
                if (th4 != null) {
                    if (dba.a(eg4Var)) {
                        eg4Var.c("Cancelling request because engine Job failed with error", th4);
                    }
                    y37Var.m(dv9.b("Engine failed", th4));
                } else {
                    eg4Var.f("Cancelling request because engine Job completed");
                    y37Var.y0();
                }
                return mm7Var;
            case 25:
                ((mf2) obj2).a();
                return mm7Var;
            case 26:
                ((dz6) obj2).m(null);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                Integer num = (Integer) obj;
                num.getClass();
                tz6 tz6Var = ((dr3) obj2).e;
                tz6Var.getClass();
                tz6Var.l(null, num);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                uu3 uu3Var = (uu3) obj2;
                oc0 oc0Var = (oc0) obj;
                float fB2 = oc0Var.b() * ((ch2) uu3Var.u0.e()).U;
                zf zfVarA = bg.a();
                mo6 mo6VarA = uu3Var.t0;
                if (mo6VarA == null) {
                    mo6VarA = vp6.a(((hn4) d39.b(uu3Var, jn4.a)).c, 5);
                }
                d89.a(zfVarA, mo6VarA.a(oc0Var.U.d(), oc0Var.U.getLayoutDirection(), oc0Var));
                zf zfVarA2 = bg.a();
                zf.b(zfVarA2, new x16(0.0f, Float.intBitsToFloat((int) (oc0Var.U.d() & 4294967295L)) - fB2, Float.intBitsToFloat((int) (oc0Var.U.d() >> 32)), Float.intBitsToFloat((int) (4294967295L & oc0Var.U.d()))));
                zf zfVarA3 = bg.a();
                zfVarA3.j(zfVarA2, zfVarA, 1);
                return oc0Var.a(new s61(27, zfVarA3, uu3Var));
            default:
                gw3 gw3Var = (gw3) obj2;
                s85 s85Var = (s85) obj;
                v16 v16Var = s85Var.b;
                if (v16Var != null) {
                    v16Var.closeConnection();
                    s85Var.b = null;
                }
                ty4 ty4Var2 = gw3Var.d;
                Object[] objArr4 = ty4Var2.U;
                int i7 = ty4Var2.W;
                while (true) {
                    if (i3 >= i7) {
                        i3 = -1;
                    } else if (!oz3.d((yw7) objArr4[i3], s85Var)) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    ty4Var2.n(i3);
                }
                if (ty4Var2.W == 0) {
                    gw3Var.b.c();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ ip1(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
    }
}
