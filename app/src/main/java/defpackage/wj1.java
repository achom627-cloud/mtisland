package defpackage;

import android.content.res.Configuration;
import android.graphics.RuntimeShader;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wj1 implements o93 {
    public final /* synthetic */ int U;

    public /* synthetic */ wj1(int i) {
        this.U = i;
    }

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
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        int i2 = 5;
        int i3 = 18;
        iu4 iu4Var = iu4.b;
        float fH = 0.0f;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var, 0, 0, 262142);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var2), null, 0L, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ra3Var2, 0, 24960, 241662);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    f7a.b(R.string.support_screen_message, ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_dismis, ra3Var4), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var4, 0, 0, 262142);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.palette_control_delete, ra3Var5), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var5, 0, 0, 262142);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 5:
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.dialog_confirm, ra3Var6), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var6, 0, 0, 262142);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 6:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ra3Var7.U();
                }
                return mm7Var;
            case 7:
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var8 = (ra3) obj2;
                ((Integer) obj3).getClass();
                lu4Var.getClass();
                ra3Var8.a0(1724504971);
                j26 j26Var = new j26();
                Object objO = ra3Var8.O();
                if (objO == lo8Var) {
                    objO = a5a.k(Boolean.FALSE);
                    ra3Var8.k0(objO);
                }
                j26Var.U = (oy4) objO;
                j26 j26Var2 = new j26();
                Object objO2 = ra3Var8.O();
                if (objO2 == lo8Var) {
                    objO2 = a5a.k(Boolean.FALSE);
                    ra3Var8.k0(objO2);
                }
                j26Var2.U = (oy4) objO2;
                if (((Boolean) ((oy4) j26Var.U).getValue()).booleanValue()) {
                    ra3Var8.a0(-1671032259);
                    WeakHashMap weakHashMap = cz7.w;
                    Boolean bool = (Boolean) g68.f(ra3Var8).c.d.getValue();
                    f79.c(new r10(bool.booleanValue(), j26Var2, (l43) ra3Var8.j(ol1.i), null, 1), ra3Var8, bool);
                    ra3Var8.p(false);
                } else {
                    ra3Var8.a0(-1670669001);
                    ra3Var8.p(false);
                }
                lu4 lu4VarC = lu4Var.c(new w33(new s61(9, j26Var, j26Var2)));
                ra3Var8.p(false);
                return lu4VarC;
            case 8:
                lu4 lu4Var2 = (lu4) obj;
                ra3 ra3Var9 = (ra3) obj2;
                ((Integer) obj3).getClass();
                lu4Var2.getClass();
                ra3Var9.a0(-1496822960);
                dt7 dt7Var = (dt7) ra3Var9.j(xq7.f);
                Object objO3 = ra3Var9.O();
                Object obj4 = objO3;
                if (objO3 == lo8Var) {
                    ji5 ji5VarK = a5a.k(Boolean.FALSE);
                    ra3Var9.k0(ji5VarK);
                    obj4 = ji5VarK;
                }
                oy4 oy4Var = (oy4) obj4;
                qz6 qz6VarB = wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 0.98f : 1.0f, x79.m(((Boolean) oy4Var.getValue()).booleanValue()), "pressScale", ra3Var9, 3072, 20);
                boolean zF = ra3Var9.f(qz6VarB);
                Object objO4 = ra3Var9.O();
                Object obj5 = objO4;
                if (zF || objO4 == lo8Var) {
                    yq yqVar = new yq(qz6VarB, i2);
                    ra3Var9.k0(yqVar);
                    obj5 = yqVar;
                }
                lu4 lu4VarB = j89.b(lu4Var2, (z83) obj5);
                boolean zG = ra3Var9.g(true) | ra3Var9.h(dt7Var);
                Object objO5 = ra3Var9.O();
                Object obj6 = objO5;
                if (zG || objO5 == lo8Var) {
                    wt1 wt1Var = new wt1(dt7Var, oy4Var, false ? 1 : 0);
                    ra3Var9.k0(wt1Var);
                    obj6 = wt1Var;
                }
                lu4 lu4VarA = h67.a(lu4VarB, mm7Var, (PointerInputEventHandler) obj6);
                ra3Var9.p(false);
                return lu4VarA;
            case 9:
                lu4 lu4Var3 = (lu4) obj;
                ra3 ra3Var10 = (ra3) obj2;
                ((Integer) obj3).getClass();
                lu4Var3.getClass();
                ra3Var10.a0(-151431853);
                if (((Configuration) ra3Var10.j(id.a)).orientation == 1) {
                    ra3Var10.a0(502883814);
                    fH = x79.h(ra3Var10);
                    ra3Var10.p(false);
                } else {
                    ra3Var10.a0(502885173);
                    ra3Var10.p(false);
                }
                lu4 lu4VarM = ze9.m(lu4Var3, 0.0f, 0.0f, 0.0f, 20.0f + fH, 7);
                ra3Var10.p(false);
                return lu4VarM;
            case 10:
                q74 q74Var = (q74) obj;
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ra3Var11.f(q74Var) ? 4 : 2;
                }
                if (ra3Var11.R(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    lu4 lu4VarD = hi0.d(ro3.i0, q74.b(q74Var, nt6.p(iu4Var, 3)));
                    String strC = p6a.c(R.string.dialog_delete_card_description, ra3Var11);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarD, ((hn4) ra3Var11.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 1, false, 0, 0, hd7.a(((hn4) ra3Var11.j(i07Var)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, vc4.c, 14680063), ra3Var11, 0, 384, 125944);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 11:
                q74 q74Var2 = (q74) obj;
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                q74Var2.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ra3Var12.f(q74Var2) ? 4 : 2;
                }
                if (ra3Var12.R(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    iz8.a.h(q74.a(q74Var2, iu4Var), ra3Var12, 48);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 12:
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var13.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    lu4 lu4VarD2 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, 0.0f, 13)), 2));
                    String strC2 = p6a.c(R.string.profile_settings_expanded_title, ra3Var13);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC2, lu4VarD2, ((hn4) ra3Var13.j(i07Var2)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var13.j(i07Var2)).b.m, ra3Var13, 0, 0, 131064);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case 13:
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var14.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    lu4 lu4VarD3 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, et1.b, 5)), 2));
                    String strC3 = p6a.c(R.string.profile_settings_collapsed_title, ra3Var14);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC3, lu4VarD3, ((hn4) ra3Var14.j(i07Var3)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var14.j(i07Var3)).b.m, ra3Var14, 0, 0, 131064);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            case 14:
                ra3 ra3Var15 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var15.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    lu4 lu4VarD4 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, et1.b, 5)), 2));
                    String strC4 = p6a.c(R.string.profile_settings_mini_title, ra3Var15);
                    i07 i07Var4 = jn4.a;
                    nc7.b(strC4, lu4VarD4, ((hn4) ra3Var15.j(i07Var4)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var15.j(i07Var4)).b.m, ra3Var15, 0, 0, 131064);
                } else {
                    ra3Var15.U();
                }
                return mm7Var;
            case 15:
                Throwable th = (Throwable) obj3;
                ((ap3) obj).getClass();
                ((no3) obj2).getClass();
                th.getClass();
                pu puVar = to3.a;
                Throwable thJ = xu9.j(th);
                return Boolean.valueOf(((thJ instanceof uo3) || (thJ instanceof hm1) || (thJ instanceof SocketTimeoutException) || (th instanceof CancellationException)) ? false : true);
            case 16:
                k92 k92Var = (k92) obj3;
                ((ap3) obj).getClass();
                ((mo3) obj2).getClass();
                k92Var.getClass();
                int i4 = k92Var.c().U;
                return Boolean.valueOf(500 <= i4 && i4 < 600);
            case 17:
                ra3 ra3Var16 = (ra3) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var16.R(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    nc7.b(p6a.c(R.string.multiple_cards_swipe_apply, ra3Var16), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var16, 0, 0, 262142);
                } else {
                    ra3Var16.U();
                }
                return mm7Var;
            case 18:
                zf zfVar = (zf) obj;
                ht6 ht6Var = (ht6) obj2;
                zfVar.getClass();
                ((d64) obj3).getClass();
                zfVar.i(Float.intBitsToFloat((int) (ht6Var.a >> 32)) / 2.0f, 0.0f);
                long j = ht6Var.a;
                int i5 = (int) (j >> 32);
                zfVar.h(Float.intBitsToFloat(i5), 0.0f);
                int i6 = (int) (j & 4294967295L);
                zfVar.h(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                zfVar.h(Float.intBitsToFloat(i5) / 2.0f, Float.intBitsToFloat(i6));
                zfVar.e();
                return mm7Var;
            case 19:
                ra3 ra3Var17 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ((lu4) obj).getClass();
                ra3Var17.a0(567496983);
                Object objO6 = ra3Var17.O();
                if (objO6 == lo8Var) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        vl2.g();
                        objO6 = vl2.b((String) ok7.k.getValue());
                    } else {
                        objO6 = null;
                    }
                    ra3Var17.k0(objO6);
                }
                RuntimeShader runtimeShaderA = vl2.a(objO6);
                boolean zH = ra3Var17.h(runtimeShaderA) | ra3Var17.c(1.25f) | ra3Var17.c(0.02f) | ra3Var17.c(0.0f);
                Object objO7 = ra3Var17.O();
                Object obj7 = objO7;
                if (zH || objO7 == lo8Var) {
                    fb1 fb1Var = new fb1(runtimeShaderA, true ? 1 : 0);
                    ra3Var17.k0(fb1Var);
                    obj7 = fb1Var;
                }
                lu4 lu4VarB2 = j89.b(iu4Var, (z83) obj7);
                boolean zC = ra3Var17.c(1.25f);
                Object objO8 = ra3Var17.O();
                Object obj8 = objO8;
                if (zC || objO8 == lo8Var) {
                    p75 p75Var = new p75(i3);
                    ra3Var17.k0(p75Var);
                    obj8 = p75Var;
                }
                lu4 lu4VarC2 = d79.c(lu4VarB2, (z83) obj8);
                ra3Var17.p(false);
                return lu4VarC2;
            case 20:
                ra3 ra3Var18 = (ra3) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var18.R(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    wg9.b(R.drawable.preview_compact, 2.9347825f, ra3Var18, 48);
                } else {
                    ra3Var18.U();
                }
                return mm7Var;
            case 21:
                ra3 ra3Var19 = (ra3) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var19.R(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    lu4 lu4VarD5 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, et1.b, 5)), 2));
                    String strC5 = p6a.c(R.string.capsule_player_mode_compact_title, ra3Var19);
                    i07 i07Var5 = jn4.a;
                    nc7.b(strC5, lu4VarD5, ((hn4) ra3Var19.j(i07Var5)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var19.j(i07Var5)).b.m, ra3Var19, 0, 0, 131064);
                } else {
                    ra3Var19.U();
                }
                return mm7Var;
            case 22:
                ra3 ra3Var20 = (ra3) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var20.R(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    wg9.b(R.drawable.preview_full, 1.8f, ra3Var20, 48);
                } else {
                    ra3Var20.U();
                }
                return mm7Var;
            case 23:
                ra3 ra3Var21 = (ra3) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var21.R(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    lu4 lu4VarD6 = hi0.d(ro3.i0, nt6.p(nt6.r(ze9.m(iu4.b, 0.0f, 8.0f, 0.0f, et1.b, 5)), 2));
                    String strC6 = p6a.c(R.string.capsule_player_mode_full_title, ra3Var21);
                    i07 i07Var6 = jn4.a;
                    nc7.b(strC6, lu4VarD6, ((hn4) ra3Var21.j(i07Var6)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var21.j(i07Var6)).b.m, ra3Var21, 0, 0, 131064);
                } else {
                    ra3Var21.U();
                }
                return mm7Var;
            case 24:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                in1 in1Var = (in1) obj3;
                vn4Var.getClass();
                nn4Var.getClass();
                int i7 = in1.i(in1Var.a);
                long j2 = in1Var.a;
                tl5 tl5VarE = nn4Var.e(jn1.a(i7, in1.g(j2), in1.j(j2), in1.h(j2)));
                return vn4Var.p0(tl5VarE.V, tl5VarE.U, lr2.U, new d0(tl5VarE, 17));
            case 25:
                int iIntValue18 = ((Integer) obj).intValue();
                ra3 ra3Var22 = (ra3) obj2;
                ((Integer) obj3).intValue();
                ra3Var22.a0(-999974527);
                String strValueOf = String.valueOf(iIntValue18);
                ra3Var22.p(false);
                return strValueOf;
            default:
                ra3 ra3Var23 = (ra3) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var23.R(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    String language = ((Configuration) ra3Var23.j(id.a)).getLocales().get(0).getLanguage();
                    boolean zF2 = ra3Var23.f(language);
                    Object objO9 = ra3Var23.O();
                    if (zF2 || objO9 == lo8Var) {
                        objO9 = oz3.d(language, "it") ? qz8.l(new ch5("Android Authority", "https://www.androidauthority.com/material-capsule-fixes-android-16-3611662/"), new ch5("TuttoAndroid", "https://www.tuttoandroid.net/news/2026/08/24/dynamic-island-android-material-capsule-1168895/?utm_source=chatgpt.com")) : qz8.l(new ch5("Android Authority", "https://www.androidauthority.com/material-capsule-fixes-android-16-3611662/"), new ch5("Android Police", "https://www.androidpolice.com/i-turned-my-phones-camera-hole-into-an-asset-with-this-app/"));
                        ra3Var23.k0(objO9);
                    }
                    List list = (List) objO9;
                    lu4 lu4VarM2 = ze9.m(new bl3(ro3.i0), 16.0f, 8.0f, 16.0f, 0.0f, 8);
                    i07 i07Var7 = jn4.a;
                    hy9.a(list, lu4VarM2, ((hn4) ra3Var23.j(i07Var7)).a.A, ((hn4) ra3Var23.j(i07Var7)).a.f, ra3Var23, 0);
                } else {
                    ra3Var23.U();
                }
                return mm7Var;
        }
    }
}
