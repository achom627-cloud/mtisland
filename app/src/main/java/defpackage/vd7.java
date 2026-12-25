package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vd7 {
    public static final List a;

    static {
        td7 td7Var = td7.Y;
        sd7 sd7Var = new sd7("AndroidX, Jetpack Compose, Material Components, CameraX, Media3, Room", "Copyright The Android Open Source Project", td7Var);
        sd7 sd7Var2 = new sd7("Kotlin, kotlinx.coroutines, kotlinx.serialization, Ktor, Compose Multiplatform", "Copyright JetBrains s.r.o. and contributors", td7Var);
        sd7 sd7Var3 = new sd7("Dagger, Hilt", "Copyright The Dagger Authors", td7Var);
        sd7 sd7Var4 = new sd7("Guava", "Copyright The Guava Authors", td7Var);
        sd7 sd7Var5 = new sd7("OkHttp, Okio", "Copyright Square, Inc.", td7Var);
        sd7 sd7Var6 = new sd7("Coil", "Copyright Coil Contributors", td7Var);
        sd7 sd7Var7 = new sd7("Lottie", "Copyright Airbnb, Inc.", td7Var);
        sd7 sd7Var8 = new sd7("ZXing", "Copyright ZXing authors", td7Var);
        sd7 sd7Var9 = new sd7("Accompanist", "Copyright Google LLC", td7Var);
        sd7 sd7Var10 = new sd7("Compose QR Code", "Copyright Lightspark Group, Inc.", td7Var);
        sd7 sd7Var11 = new sd7("Wavy Slider", "Copyright Mahdi Mahozad", td7Var);
        sd7 sd7Var12 = new sd7("kaml", "Copyright Charles Korn", td7Var);
        sd7 sd7Var13 = new sd7("SnakeYAML Engine KMP", "Copyright The SnakeYAML Engine KMP Authors", td7Var);
        sd7 sd7Var14 = new sd7("UrlEncoder", "Copyright Erik C. Thauvin", td7Var);
        sd7 sd7Var15 = new sd7("Firebase components, Data Transport, AutoValue", "Copyright Google LLC", td7Var);
        sd7 sd7Var16 = new sd7("JSpecify, JetBrains Annotations, Error Prone Annotations, JSR 305, javax.inject, Jakarta Inject", "Copyright their respective authors", td7Var);
        td7 td7Var2 = td7.Z;
        wd7 wd7Var = new wd7(R.string.third_party_section_libraries, qz8.l(sd7Var, sd7Var2, sd7Var3, sd7Var4, sd7Var5, sd7Var6, sd7Var7, sd7Var8, sd7Var9, sd7Var10, sd7Var11, sd7Var12, sd7Var13, sd7Var14, sd7Var15, sd7Var16, new sd7("Shizuku API", "Copyright RikkaApps", td7Var2), new sd7("SLF4J", "Copyright QOS.ch Sarl", td7Var2), new sd7("Protocol Buffers", "Copyright 2008 Google Inc.", td7.a0), new sd7("Google Play services, ML Kit, Play Billing Library, Play Integrity", "Copyright Google LLC", td7.b0)));
        td7 td7Var3 = td7.X;
        a = qz8.l(wd7Var, new wd7(R.string.third_party_section_fonts, qz8.l(new sd7("Google Sans Flex", "Copyright 2015 Google LLC", td7Var3), new sd7("DM Sans", "Copyright 2014 The DM Sans Project Authors", td7Var3), new sd7("Geist", "Copyright 2024 The Geist Project Authors", td7Var3), new sd7("Golos Text", "Copyright 2019 The Golos Text Project Authors", td7Var3), new sd7("Inter", "Copyright 2016 The Inter Project Authors", td7Var3), new sd7("Nunito", "Copyright 2014 The Nunito Project Authors", td7Var3), new sd7("Open Sans", "Copyright 2020 The Open Sans Project Authors", td7Var3), new sd7("Rubik", "Copyright 2015 The Rubik Project Authors", td7Var3))));
    }

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-187293585);
        int i2 = i | (ra3Var2.h(x83Var) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            lu4 lu4VarE = ln8.e(nt6.f(nt6.c(ze9.i(iu4.b, et1.b), 1.0f), st6.E, Float.NaN), t86.a(100));
            i07 i07Var = jn4.a;
            lu4 lu4VarB = u58.b(r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.a, ej9.a), false, null, null, x83Var, 15);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            nc7.b(p6a.c(R.string.dialog_guide_close_button, ra3Var2), null, ((hn4) ra3Var2.j(i07Var)).a.b, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var, 0, 0, 131066);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 14, x83Var);
        }
    }

    public static final void b(td7 td7Var, x83 x83Var, ra3 ra3Var, int i) {
        x83 x83Var2;
        ra3 ra3Var2;
        ra3Var.c0(357707085);
        int i2 = (ra3Var.d(td7Var.ordinal()) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ra3Var.j(id.b);
            boolean zH = ra3Var.h(context) | ((i2 & 14) == 4);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new hf(td7Var, context, null, 26);
                ra3Var.k0(objO);
            }
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            gb9.a(x83Var2, 0.0f, false, i29.c(1107681314, new n55(12, td7Var, x83Var, a5a.l("", td7Var, (n93) objO, ra3Var, ((i2 << 3) & 112) | 6)), ra3Var), ra3Var2, ((i2 >> 3) & 14) | 3072, 6);
        } else {
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, td7Var, x83Var2, 7);
        }
    }

    public static final void c(final sd7 sd7Var, final boolean z, final boolean z2, final x83 x83Var, ra3 ra3Var, final int i) {
        ra3 ra3Var2;
        ra3Var.c0(839208631);
        int i2 = i | (ra3Var.f(sd7Var) ? 4 : 2) | (ra3Var.g(z) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            float f = st6.d;
            float f2 = st6.e;
            float f3 = z ? f : f2;
            float f4 = z ? f : f2;
            float f5 = z2 ? f : f2;
            if (!z2) {
                f = f2;
            }
            s86 s86VarC = t86.c(f3, f4, f, f5);
            float f6 = z ? 0.0f : 2.0f;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarJ = ze9.j(u58.b(r48.d(ln8.e(nt6.c(ze9.m(iu4Var, 0.0f, f6, 0.0f, 0.0f, 13), 1.0f), s86VarC), p58.f(ra3Var).H, ej9.a), false, null, null, x83Var, 15), 14.0f, 11.2f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            nc7.b(sd7Var.a, null, p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 0, 0, 131066);
            nc7.b(sd7Var.b, null, p58.f(ra3Var).s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).l, ra3Var, 0, 0, 131066);
            nc7.b(sd7Var.c.U, ze9.m(iu4Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), p58.f(ra3Var).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).n, ra3Var, 48, 0, 131064);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, z2, x83Var, i) { // from class: ud7
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ x83 X;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    vd7.c(this.U, this.V, this.W, this.X, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(x83 x83Var, ra3 ra3Var, int i) {
        x83 x83Var2;
        ra3 ra3Var2;
        x83Var.getClass();
        ra3Var.c0(486345828);
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            Context context = (Context) ra3Var.j(id.b);
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new cm6(15);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) iw9.c(objArr, (x83) objO, ra3Var, 48);
            td7 td7Var = (td7) oy4Var.getValue();
            if (td7Var == null) {
                ra3Var.a0(1804071623);
            } else {
                ra3Var.a0(1804071624);
                boolean zF = ra3Var.f(oy4Var);
                Object objO2 = ra3Var.O();
                if (zF || objO2 == lo8Var) {
                    objO2 = new tn6(oy4Var, 5);
                    ra3Var.k0(objO2);
                }
                b(td7Var, (x83) objO2, ra3Var, 0);
            }
            ra3Var.p(false);
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            gb9.a(x83Var2, 0.0f, false, i29.c(-402862929, new n55(x83Var, context, oy4Var), ra3Var), ra3Var2, 3078, 6);
        } else {
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 13, x83Var2);
        }
    }
}
