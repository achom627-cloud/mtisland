package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y59 {
    public static final Object a = new Object();

    public static final lk5 a(int i) {
        return new lk5(i);
    }

    public static final void b(final a75 a75Var, final b75 b75Var, final float f, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i) {
        ra3 ra3Var2;
        oy4 oy4Var;
        Context context;
        ra3 ra3Var3 = ra3Var;
        a75Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var3.c0(1264662517);
        int i2 = i | (ra3Var3.h(a75Var) ? 4 : 2) | (ra3Var3.f(b75Var) ? 32 : 16) | (ra3Var3.c(f) ? 256 : 128) | (ra3Var3.c(16.0f) ? 2048 : 1024) | (ra3Var3.h(z83Var) ? 16384 : 8192) | (ra3Var3.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var3.R(i2 & 1, (74899 & i2) != 74898)) {
            Context context2 = (Context) ra3Var3.j(id.b);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k("");
                ra3Var3.k0(objO);
            }
            oy4 oy4Var2 = (oy4) objO;
            Object objO2 = ra3Var3.O();
            if (objO2 == lo8Var) {
                objO2 = new r43();
                ra3Var3.k0(objO2);
            }
            r43 r43Var = (r43) objO2;
            bx6 bx6Var = (bx6) ra3Var3.j(ol1.q);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(ze9.j(iu4Var, f, 16.0f), 40.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var3, 48);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarE);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z = ra3Var3.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var3, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var4 = m7a.Y;
            lu4 lu4VarF = j33.f(r48.d(nt6.e(j33.e(ra3Var3, lu4VarD, xj1Var4, 1.0f, true), 40.0f), b75Var.f, t86.a(100)));
            b30 b30Var = ro3.Y;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarF);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var, ra3Var3, sn4VarD);
            t58.e(xj1Var2, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var3, ra3Var3);
            t58.e(xj1Var4, ra3Var3, lu4VarD2);
            long j = ef1.i;
            long j2 = b75Var.e;
            ma7 ma7VarN = cn2.n(j2, j2, j, j, j, j, j, ra3Var, 2147469260);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var3 = (oy4) objO4;
            lu4 lu4VarD3 = x79.d(a89.d(ze9.k(t70.a.a(nt6.c(iu4Var, 1.0f), b30Var), 16.0f, 0.0f, 2), r43Var));
            boolean z2 = (i2 & 57344) == 16384;
            Object objO5 = ra3Var.O();
            if (z2 || objO5 == lo8Var) {
                objO5 = new q54(oy4Var3, z83Var, 3);
                ra3Var.k0(objO5);
            }
            lu4 lu4VarJ = x79.j(lu4VarD3, (z83) objO5);
            String str = (String) oy4Var2.getValue();
            hd7 hd7VarA = hd7.a(ze9.n(((hn4) ra3Var.j(jn4.a)).b.k, b75Var.i), b75Var.e, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            ex6 ex6Var = new ex6(b75Var.e);
            int i3 = i2 & 14;
            int i4 = i2 & 458752;
            boolean zH = (i3 == 4 || ra3Var.h(a75Var)) | ra3Var.h(context2) | (i4 == 131072);
            Object objO6 = ra3Var.O();
            if (zH || objO6 == lo8Var) {
                ra3Var2 = ra3Var;
                oy4Var = oy4Var2;
                context = context2;
                objO6 = new n7(a75Var, context, oy4Var, x83Var, 20);
                ra3Var2.k0(objO6);
            } else {
                ra3Var2 = ra3Var;
                oy4Var = oy4Var2;
                context = context2;
            }
            h44 h44Var = new h44(62, (z83) objO6);
            Object objO7 = ra3Var2.O();
            if (objO7 == r11) {
                objO7 = new sh(oy4Var, 18);
                ra3Var2.k0(objO7);
            }
            Context context3 = context;
            oy4 oy4Var4 = oy4Var;
            ra3 ra3Var4 = ra3Var2;
            e20.b(str, (z83) objO7, lu4VarJ, false, hd7VarA, null, h44Var, true, 0, 0, null, null, nx4Var, ex6Var, i29.c(934716014, new e01((Object) oy4Var4, (Object) nx4Var, (Object) ma7VarN, (Object) b75Var, 9), ra3Var2), ra3Var4, 100663344, 199680, 7768);
            ra3Var3 = ra3Var4;
            ra3Var3.p(true);
            h5a.b(ra3Var3, nt6.n(iu4Var, 16.0f));
            o11 o11VarA = b75Var.a(0);
            lu4 lu4VarI = nt6.i(iu4Var, 40.0f);
            s86 s86Var = t86.a;
            lu4 lu4VarD4 = r48.d(ln8.e(lu4VarI, s86Var), o11VarA.a, s86Var);
            w50 w50Var = o11VarA.c;
            lu4 lu4VarC = lu4VarD4.c(w50Var != null ? new v50(w50Var.a, w50Var.b, s86Var) : iu4Var);
            boolean zH2 = ra3Var3.h(context3) | (i3 == 4 || ra3Var3.h(a75Var)) | (i4 == 131072);
            Object objO8 = ra3Var3.O();
            if (zH2 || objO8 == lo8Var) {
                xd xdVar = new xd((Object) a75Var, (Object) context3, (Object) oy4Var4, x83Var, 10);
                ra3Var3.k0(xdVar);
                objO8 = xdVar;
            }
            lu4 lu4VarB = u58.b(lu4VarC, false, null, null, (x83) objO8, 15);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode3 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL3 = ra3Var3.l();
            lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarB);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var, ra3Var3, sn4VarD2);
            t58.e(xj1Var2, ra3Var3, qk5VarL3);
            hi0.r(iHashCode3, ra3Var3, xj1Var3, ra3Var3);
            t58.e(xj1Var4, ra3Var3, lu4VarD5);
            uq3.a(no8.e(R.drawable.ic_send_filled, ra3Var3, 6), null, null, o11VarA.b, ra3Var3, 48, 4);
            ra3Var3.p(true);
            boolean zF = ra3Var3.f(bx6Var);
            Object objO9 = ra3Var3.O();
            if (zF || objO9 == lo8Var) {
                objO9 = new wc3(r43Var, bx6Var, null, 7);
                ra3Var3.k0(objO9);
            }
            f79.c((n93) objO9, ra3Var3, mm7.a);
            ra3Var3.p(true);
        } else {
            ra3Var3.U();
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(b75Var, f, z83Var, x83Var, i) { // from class: n75
                public final /* synthetic */ b75 V;
                public final /* synthetic */ float W;
                public final /* synthetic */ z83 X;
                public final /* synthetic */ x83 Y;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(9);
                    y59.b(this.U, this.V, this.W, this.X, this.Y, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public abstract void c(IOException iOException);
}
