package defpackage;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.notes.voice.VoiceNoteService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p49 {
    public static final ij1 a = new ij1(509718709, false, new uj1(25));
    public static kt3 b;
    public static kt3 c;

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        float f;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(1760128826);
        if (ra3Var2.R(i & 1, (i & 19) != 18)) {
            Context context = (Context) ra3Var2.j(id.b);
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            oy4 oy4VarC = a5a.c(VoiceNoteService.e0, ra3Var2);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            boolean z = ((Boolean) oy4Var.getValue()).booleanValue() || ((lv7) oy4VarC.getValue()) != null;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            b4 b4Var = new b4(2);
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = new i35(7);
                ra3Var2.k0(objO3);
            }
            cl4 cl4VarQ = pz9.q(b4Var, (z83) objO3, ra3Var2, 48);
            fg1 fg1Var = ((hn4) ra3Var2.j(jn4.a)).a;
            if (z) {
                f = 1.12f;
            } else {
                f = ((Boolean) oy4Var2.getValue()).booleanValue() ? 0.92f : 1.0f;
            }
            qz6 qz6VarB = wj.b(f, x79.m(((Boolean) oy4Var2.getValue()).booleanValue() || z), "notesAddScale", ra3Var, 3072, 20);
            qz6 qz6VarB2 = at6.b(z ? fg1Var.w : fg1Var.c, null, "notesAddBackground", ra3Var, 384, 10);
            qz6 qz6VarB3 = at6.b(z ? fg1Var.x : fg1Var.d, null, "notesAddContent", ra3Var, 384, 10);
            String strC = p6a.c(R.string.notes_text_note, ra3Var);
            z09 z09Var = en4.a;
            fn4 fn4VarG = n58.g(z09.l(), ra3Var);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = pk4.a(0.0f);
                ra3Var.k0(objO4);
            }
            lj ljVar = (lj) objO4;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = ra3Var.g(z) | ra3Var.h(ljVar);
            Object objO5 = ra3Var.O();
            if (zG || objO5 == lo8Var) {
                objO5 = new wu2(z, ljVar, null);
                ra3Var.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var, boolValueOf);
            lu4 lu4VarI = nt6.i(iu4.b, 72.0f);
            boolean zF = ra3Var.f(qz6VarB);
            Object objO6 = ra3Var.O();
            if (zF || objO6 == lo8Var) {
                objO6 = new yq(qz6VarB, 10);
                ra3Var.k0(objO6);
            }
            lu4 lu4VarB = j89.b(lu4VarI, (z83) objO6);
            boolean zH = ra3Var.h(ljVar) | ra3Var.f(fn4VarG) | ra3Var.f(qz6VarB2);
            Object objO7 = ra3Var.O();
            if (zH || objO7 == lo8Var) {
                objO7 = new u45(0, ljVar, fn4VarG, qz6VarB2);
                ra3Var.k0(objO7);
            }
            lu4 lu4VarB2 = d79.b(lu4VarB, (z83) objO7);
            boolean zH2 = ra3Var.h(dt7Var) | ra3Var.f(oy4VarN) | ra3Var.h(context) | ra3Var.h(cl4VarQ);
            Object objO8 = ra3Var.O();
            if (zH2 || objO8 == lo8Var) {
                s03 s03Var = new s03(dt7Var, context, cl4VarQ, oy4Var2, oy4VarN, oy4Var);
                ra3Var.k0(s03Var);
                objO8 = s03Var;
            }
            lu4 lu4VarA = h67.a(lu4VarB2, mm7.a, (PointerInputEventHandler) objO8);
            boolean zF2 = ra3Var.f(strC);
            Object objO9 = ra3Var.O();
            if (zF2 || objO9 == lo8Var) {
                objO9 = new m5(strC, 23);
                ra3Var.k0(objO9);
            }
            lu4 lu4VarB3 = pk6.b(lu4VarA, false, (z83) objO9);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB3);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ln4.b(Boolean.valueOf(z), null, null, null, "notesAddIcon", null, i29.c(2137630801, new xf(7, qz6VarB3), ra3Var), ra3Var, 1597440, 46);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 10, x83Var);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.0f, 20.0f);
        bj5Var.f(5.0f);
        bj5Var.n(7.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(0.0f);
        bj5Var.d(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
        bj5Var.o(13.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(10.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.d(16.0f, 20.45f, 15.55f, 20.0f, 15.0f, 20.0f);
        bj5Var.c();
        bj5Var.j(20.0f, 16.0f);
        bj5Var.n(4.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.f(9.0f);
        bj5Var.d(7.9f, 2.0f, 7.0f, 2.9f, 7.0f, 4.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(9.0f);
        bj5Var.d(19.1f, 18.0f, 20.0f, 17.1f, 20.0f, 16.0f);
        bj5Var.c();
        bj5Var.j(18.0f, 16.0f);
        bj5Var.f(9.0f);
        bj5Var.n(4.0f);
        bj5Var.g(9.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.WifiCalling", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(20.0f, 15.51f);
        bj5VarI.e(-1.24f, 0.0f, -2.45f, -0.2f, -3.57f, -0.57f);
        bj5VarI.e(-0.1f, -0.04f, -0.21f, -0.05f, -0.31f, -0.05f);
        bj5VarI.e(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
        bj5VarI.i(-2.2f, 2.2f);
        bj5VarI.e(-2.83f, -1.45f, -5.15f, -3.76f, -6.59f, -6.59f);
        bj5VarI.i(2.2f, -2.2f);
        bj5VarI.d(9.1f, 8.31f, 9.18f, 7.92f, 9.07f, 7.57f);
        bj5VarI.d(8.7f, 6.45f, 8.5f, 5.25f, 8.5f, 4.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(4.0f);
        bj5VarI.d(3.45f, 3.0f, 3.0f, 3.45f, 3.0f, 4.0f);
        bj5VarI.e(0.0f, 9.39f, 7.61f, 17.0f, 17.0f, 17.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.49f);
        bj5VarI.d(21.0f, 15.96f, 20.55f, 15.51f, 20.0f, 15.51f);
        hi0.t(bj5VarI, 5.03f, 5.0f, 1.5f);
        bj5VarI.d(6.6f, 5.89f, 6.75f, 6.76f, 6.99f, 7.59f);
        bj5VarI.i(-1.2f, 1.2f);
        bj5VarI.d(5.38f, 7.59f, 5.12f, 6.32f, 5.03f, 5.0f);
        bj5VarI.c();
        bj5VarI.j(19.0f, 18.97f);
        bj5VarI.e(-1.32f, -0.09f, -2.59f, -0.35f, -3.8f, -0.75f);
        bj5VarI.i(1.19f, -1.19f);
        bj5VarI.e(0.85f, 0.24f, 1.72f, 0.39f, 2.6f, 0.45f);
        bj5VarI.n(18.97f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(22.0f, 4.95f));
        arrayList.add(new ij5(21.79f, 4.78f, 19.67f, 3.0f, 16.5f, 3.0f));
        arrayList.add(new qj5(-3.18f, 0.0f, -5.29f, 1.78f, -5.5f, 1.95f));
        arrayList.add(new kj5(16.5f, 12.0f));
        arrayList.add(new kj5(22.0f, 4.95f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
