package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m31 {
    public static final List a = qz8.l(ow5.V, ow5.W, ow5.Y, ow5.X);

    public static final void a(z6 z6Var, ra3 ra3Var, int i) {
        z6Var.getClass();
        ra3Var.c0(-707348179);
        int i2 = (ra3Var.h(z6Var) ? 4 : 2) | i;
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(z6Var.p, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC2 = a5a.c(z6Var.o, ra3Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = Boolean.valueOf(aa9.d(context));
                ra3Var.k0(objO);
            }
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            int i3 = i2 & 14;
            boolean zH = (i3 == 4 || ra3Var.h(z6Var)) | ra3Var.h(context) | ra3Var.f(oy4VarC);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj) {
                Object s7Var = new s7(context, zBooleanValue, z6Var, oy4VarC, 4);
                ra3Var.k0(s7Var);
                objO2 = s7Var;
            }
            xq7.c((x83) objO2, ra3Var, 0);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(1138757063, new e8(12, z6Var, oy4VarC2, oy4VarC), ra3Var);
            boolean zF = ra3Var.f(oy4VarC);
            if (i3 != 4 && !ra3Var.h(z6Var)) {
                z = false;
            }
            boolean z2 = zF | z;
            Object objO3 = ra3Var.O();
            if (z2 || objO3 == obj) {
                objO3 = new k31(z6Var, oy4VarC, 0);
                ra3Var.k0(objO3);
            }
            gf5.c(xz2Var, do8.a, ij1VarC, (z83) objO3, false, null, null, null, ra3Var, 3462, 480);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y6(z6Var, i, 3);
        }
    }

    public static final void b(ow5 ow5Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        p67 p67Var;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(941628791);
        int i2 = (ra3Var3.d(ow5Var.ordinal()) ? 4 : 2) | i | (ra3Var3.h(z83Var) ? 32 : 16);
        if (ra3Var3.R(i2 & 1, (i2 & 19) != 18)) {
            g77 g77Var = k21.h1;
            long j = v90.a().Q;
            ow5.U.getClass();
            ow5 ow5VarG = g68.g(j);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarP);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(u64.M0);
            } else {
                ra3Var3.n0();
            }
            t58.e(m7a.a0, ra3Var3, hh1VarA);
            t58.e(m7a.Z, ra3Var3, qk5VarL);
            t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
            t58.d(ra3Var3);
            t58.e(m7a.Y, ra3Var3, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = ow5Var != ow5VarG;
            int i3 = i2 & 112;
            boolean zD = (i3 == 32) | ra3Var3.d(ow5VarG.ordinal());
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                objO = new up0(5, z83Var, ow5VarG);
                ra3Var3.k0(objO);
            }
            wf7.a(lu4VarM, R.string.card_progress_style, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var3, 0, 24);
            Object objO2 = ra3Var3.O();
            List list = a;
            Object obj = objO2;
            if (objO2 == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iOrdinal = ((ow5) it.next()).ordinal();
                    r67 r67Var = r67.U;
                    if (iOrdinal == 0) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_slider_normal_dot), Integer.valueOf(R.string.slider_style_line), null, r67Var, null, null, null, 500);
                    } else if (iOrdinal == 1) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_slider_type_wavy), Integer.valueOf(R.string.capsule_effect_wavy), null, r67Var, null, null, null, 500);
                    } else if (iOrdinal == 2) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_slider_type_glow), Integer.valueOf(R.string.effect_glow), null, r67Var, null, null, null, 500);
                    } else {
                        if (iOrdinal != 3) {
                            ev2.m();
                            return;
                        }
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_progress_style_segments), Integer.valueOf(R.string.progress_style_segments), null, r67Var, null, null, null, 500);
                    }
                    arrayList.add(p67Var);
                }
                ra3Var3.k0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int iIndexOf = list.indexOf(ow5Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            ra4 ra4VarC = s7a.c(0, ra3Var3, true);
            boolean z2 = i3 == 32;
            Object objO3 = ra3Var3.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = new u4(10, z83Var);
                ra3Var3.k0(objO3);
            }
            gt9.b(lu4VarE, list2, iIndexOf, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3 ra3Var4 = ra3Var;
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, ow5Var, z83Var, 8);
        }
    }
}
