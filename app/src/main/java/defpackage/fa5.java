package defpackage;

import android.app.RemoteAction;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Trace;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fa5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ fa5(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Code duplicated, block: B:218:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c A[Catch: all -> 0x0160, LOOP:4: B:59:0x0119->B:70:0x014c, LOOP_END, TryCatch #0 {all -> 0x0160, blocks: (B:56:0x0105, B:59:0x0119, B:61:0x0127, B:63:0x0131, B:65:0x0137, B:66:0x0140, B:70:0x014c, B:71:0x0152), top: B:202:0x0105 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    @Override // defpackage.x83
    public final Object c() throws IOException {
        Object value;
        int I;
        ch5 ch5Var;
        ch5 ch5Var2;
        x83 x83Var;
        char c;
        boolean z;
        long j;
        long j2 = -9187201950435737472L;
        char c2 = 7;
        boolean z2 = true;
        boolean z3 = false;
        switch (this.U) {
            case 0:
                wa2 wa2Var = (wa2) ((be5) this.V);
                switch (wa2Var.a) {
                    case 0:
                        return (ob0) wa2Var.d;
                    default:
                        InputStream inputStream = (InputStream) wa2Var.d;
                        da2 da2Var = af2.a;
                        o92 o92Var = o92.W;
                        qa0 qa0Var = ra0.a;
                        inputStream.getClass();
                        o92Var.getClass();
                        qa0Var.getClass();
                        int i = c34.a;
                        return new xz5(new nw3(inputStream), o92Var);
                }
            case 1:
                return new pd0((z95) ((e4) this.V).c());
            case 2:
                return new cb5((eb5) this.V);
            case 3:
                zb5 zb5Var = (zb5) this.V;
                tz6 tz6Var = zb5Var.h;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, yb5.a((yb5) value, zb5Var.g, false, false, 14)));
                zb5Var.e();
                return mm7.a;
            case 4:
                yi5 yi5Var = (yi5) this.V;
                return yi5Var.U.d(yi5Var.V);
            case 5:
                wq5 wq5Var = (wq5) this.V;
                tl6 tl6VarC = b2a.c("kotlinx.serialization.Polymorphic", vq5.b, new rl6[0], new h84(23, wq5Var));
                pb1 pb1Var = wq5Var.a;
                pb1Var.getClass();
                return new kp1(tl6VarC, pb1Var);
            case 6:
                return Boolean.valueOf(nr5.m((nr5) this.V));
            case 7:
                File file = (File) ((v1) this.V).c();
                String name = file.getName();
                name.getClass();
                if (!r27.U('.', name, "").equals("preferences_pb")) {
                    ev2.p("File extension for file: ", file, " does not match required extension for Preferences file: preferences_pb");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 8:
                z16 z16Var = (z16) this.V;
                z16Var.i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    z16Var.a();
                    return mm7.a;
                } finally {
                    Trace.endSection();
                }
            case 9:
                l56 l56Var = (l56) this.V;
                ClassLoader classLoader = l56Var.W;
                tz2 tz2Var = l56Var.X;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = list.get(i2);
                    i2++;
                    URL url = (URL) obj;
                    url.getClass();
                    if (oz3.d(url.getProtocol(), "file")) {
                        String str = aj5.V;
                        String string = new File(url.toURI()).toString();
                        string.getClass();
                        ch5Var2 = new ch5(tz2Var, sv4.l(string, false));
                    } else {
                        ch5Var2 = null;
                    }
                    if (ch5Var2 != null) {
                        arrayList.add(ch5Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = list2.get(i3);
                    i3++;
                    URL url2 = (URL) obj2;
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (y27.t(string2, "jar:file:", false) && (I = r27.I(6, string2, "!")) != -1) {
                        String str2 = aj5.V;
                        String string3 = new File(URI.create(string2.substring(4, I))).toString();
                        string3.getClass();
                        ch5Var = new ch5(u59.j(sv4.l(string3, false), tz2Var, new sn5(20)), l56.Z);
                    } else {
                        ch5Var = null;
                    }
                    if (ch5Var != null) {
                        arrayList2.add(ch5Var);
                    }
                }
                return df1.U(arrayList, arrayList2);
            case 10:
                ga6 ga6Var = (ga6) this.V;
                db6 db6Var = ga6Var.U;
                Object obj3 = ga6Var.X;
                if (obj3 != null) {
                    return db6Var.d(ga6Var, obj3);
                }
                ev2.o("Value should be initialized");
                return null;
            case 11:
                e26 e26Var = ((na6) this.V).W;
                if (e26Var == null) {
                    return null;
                }
                Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                e26Var.r(bundleA);
                if (bundleA.isEmpty()) {
                    return null;
                }
                return bundleA;
            case 12:
                return oj9.e((ju7) this.V);
            case 13:
                ab6 ab6Var = (ab6) this.V;
                ab6Var.i().a(new w16(0, ab6Var));
                return mm7.a;
            case 14:
                cf6 cf6Var = (cf6) this.V;
                je jeVar = (je) d39.b(cf6Var, kf5.a);
                cf6Var.u0 = jeVar;
                cf6Var.v0 = jeVar != null ? new ie(jeVar.a, jeVar.b, jeVar.c) : null;
                return mm7.a;
            case 15:
                jg6 jg6Var = (jg6) this.V;
                fi7 fi7Var = jg6Var.f;
                jg6Var.g = fi7Var != null ? ((Number) fi7Var.m.getValue()).longValue() : 0L;
                return mm7.a;
            case 16:
                return this.V;
            case 17:
                tl6 tl6Var = (tl6) this.V;
                return Integer.valueOf(qf9.b(tl6Var, tl6Var.j));
            case 18:
                return ((q34) ((ArrayList) this.V).get(0)).c();
            case 19:
                yq6 yq6Var = new yq6(new ComponentName(((bo6) this.V).a.getPackageName(), ShadeBlockUserService.class.getName()));
                yq6Var.d = false;
                yq6Var.c = "shade_block";
                yq6Var.b = 209;
                return yq6Var;
            case 20:
                ho6 ho6Var = (ho6) this.V;
                ji5 ji5Var = ho6Var.W;
                if (((ht6) ji5Var.getValue()).a == 9205357640488583168L || ht6.f(((ht6) ji5Var.getValue()).a)) {
                    return null;
                }
                return ho6Var.U.b(((ht6) ji5Var.getValue()).a);
            case 21:
                return Boolean.valueOf(((cu4) this.V).b.g.getValue() != du4.U);
            case 22:
                bv6 bv6Var = (bv6) this.V;
                if (!bv6Var.d() && (x83Var = bv6Var.V) != null) {
                    x83Var.c();
                }
                return mm7.a;
            case 23:
                long j3 = 128;
                xw6 xw6Var = (xw6) this.V;
                while (true) {
                    synchronized (xw6Var.g) {
                        try {
                            if (xw6Var.c) {
                                c = c2;
                            } else {
                                xw6Var.c = z2;
                                try {
                                    ty4 ty4Var = xw6Var.f;
                                    Object[] objArr = ty4Var.U;
                                    int i4 = ty4Var.W;
                                    for (?? r4 = z3; r4 < i4; r4++) {
                                        try {
                                            ww6 ww6Var = (ww6) objArr[r4];
                                            iy4 iy4Var = ww6Var.g;
                                            z83 z83Var = ww6Var.a;
                                            Object[] objArr2 = iy4Var.b;
                                            long[] jArr = iy4Var.a;
                                            int length = jArr.length - 2;
                                            char c3 = c2;
                                            if (length >= 0) {
                                                ?? r14 = z3;
                                                while (true) {
                                                    long j4 = jArr[r14];
                                                    int i5 = length;
                                                    if ((((~j4) << c3) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i6 = 8 - ((~(r14 - i5)) >>> 31);
                                                        int i7 = 0;
                                                        while (i7 < i6) {
                                                            if ((j4 & 255) < j3) {
                                                                z83Var.n(objArr2[(r14 << 3) + i7]);
                                                            }
                                                            j4 >>= 8;
                                                            i7++;
                                                            j3 = 128;
                                                        }
                                                        if (i6 == 8) {
                                                            length = i5;
                                                            if (r14 != length) {
                                                                j3 = 128;
                                                                r14++;
                                                            }
                                                        }
                                                    } else {
                                                        length = i5;
                                                        if (r14 != length) {
                                                            j3 = 128;
                                                            r14++;
                                                        }
                                                    }
                                                }
                                            }
                                            iy4Var.b();
                                            c2 = c3;
                                            z3 = false;
                                            j3 = 128;
                                        } catch (Throwable th) {
                                            th = th;
                                            z = false;
                                            xw6Var.c = z;
                                            throw th;
                                        }
                                    }
                                    c = c2;
                                    xw6Var.c = z3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = z3;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (!xw6Var.c()) {
                        return mm7.a;
                    }
                    c2 = c;
                    z2 = true;
                    z3 = false;
                    j3 = 128;
                }
                break;
            case 24:
                return ((r07) this.V).a.getSharedPreferences("shizuku_state", 0);
            case 25:
                i74 i74VarA = ((m37) this.V).a();
                u64 u64Var = i74VarA.U;
                if (i74VarA.h0 != ((ty4) ((wx4) u64Var.o()).V).W) {
                    hy4 hy4Var = i74VarA.Z;
                    Object[] objArr3 = hy4Var.c;
                    long[] jArr2 = hy4Var.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j5 = jArr2[i8];
                            if ((((~j5) << 7) & j5 & j2) != j2) {
                                int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                int i10 = 0;
                                while (i10 < i9) {
                                    if ((j5 & 255) < 128) {
                                        ((a74) objArr3[(i8 << 3) + i10]).d = true;
                                    }
                                    j5 >>= 8;
                                    i10++;
                                    j2 = j2;
                                }
                                j = j2;
                                if (i9 == 8) {
                                }
                            } else {
                                j = j2;
                            }
                            if (i8 != length2) {
                                i8++;
                                j2 = j;
                            }
                        }
                    }
                    if (u64Var.b0 != null) {
                        if (!u64Var.A0.e) {
                            u64.U(u64Var, false, 7);
                        }
                    } else if (!u64Var.q()) {
                        u64.W(u64Var, false, 7);
                    }
                }
                return mm7.a;
            case 26:
                f97 f97Var = (f97) this.V;
                f97Var.u0 = null;
                o1a.c(f97Var);
                k8a.b(f97Var);
                df9.h(f97Var);
                return Boolean.TRUE;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                g9a.c(((RemoteAction) this.V).getActionIntent());
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                fa7 fa7Var = (fa7) this.V;
                return fa7Var.h0 ? h9a.b(fa7Var) : p97.b;
            default:
                return new ch2(q58.e(24.0f, 16.0f, ((va7) this.V).a()));
        }
    }
}
