package defpackage;

import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextParams;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ky6 implements Closeable {
    public final e26 U;
    public final c68 V;
    public final Context W;
    public final jt4 X;
    public final boolean Y;
    public final g77 Z;
    public final g77 a0;
    public final i58 b0;
    public final p48 c0;
    public z83 d0;

    /* JADX WARN: Multi-variable type inference failed */
    public ky6(e26 e26Var, c68 c68Var) throws Throwable {
        this.U = e26Var;
        this.V = c68Var;
        Context contextB = ht4.c().b();
        contextB.getClass();
        this.W = contextB;
        this.X = new jt4();
        int i = 1;
        this.Z = new g77(new d48(this, i));
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        g77 g77Var = new g77(new d48(this, 0));
        this.a0 = g77Var;
        Object value = g77Var.getValue();
        value.getClass();
        ia8 ia8Var = ia8.h;
        ia8Var.getClass();
        i58 i58Var = new i58();
        i58Var.U = (ed8) value;
        c89.n(ia8Var, "callOptions");
        i58Var.V = ia8Var;
        this.b0 = i58Var;
        e26 e26Var2 = new e26(29, (boolean) (0 == true ? 1 : 0));
        e26Var2.V = nw8.q(((Locale) e26Var.V).toLanguageTag());
        js8 js8Var = new js8(1);
        jw8 jw8VarListIterator = ((jx8) e26Var.W).listIterator(0);
        jw8VarListIterator.getClass();
        while (jw8VarListIterator.hasNext()) {
            Object next = jw8VarListIterator.next();
            next.getClass();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue == 0) {
                js8Var.c(o48.W);
            } else if (iIntValue != 1) {
                js8Var.c(o48.V);
            } else {
                js8Var.c(o48.X);
            }
        }
        js8Var.c = true;
        jx8 jx8VarR = nw8.r(js8Var.b, js8Var.a);
        jx8VarR.getClass();
        e26Var2.W = jx8VarR;
        p48 p48Var = new p48(e26Var2);
        this.c0 = p48Var;
        this.d0 = new nf6(i, i, null);
        this.Y = ((Number) this.Z.getValue()).longValue() >= 210665810;
        c68 c68Var2 = this.V;
        kf1 kf1Var = new kf1(21, (boolean) (objArr2 == true ? 1 : 0));
        th7 th7Var = new th7(17, (boolean) (objArr == true ? 1 : 0));
        th7Var.V = p48Var;
        kf1Var.X = new l48(th7Var);
        c68Var2.a(new cf(kf1Var, 1), l4a.d6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(ky6 ky6Var, int i, sp1 sp1Var) {
        gn9 gn9Var;
        if (sp1Var instanceof gn9) {
            gn9Var = (gn9) sp1Var;
            int i2 = gn9Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gn9Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                gn9Var = new gn9(ky6Var, sp1Var);
            }
        } else {
            gn9Var = new gn9(ky6Var, sp1Var);
        }
        Object objV = gn9Var.X;
        int i3 = gn9Var.Z;
        boolean z = false;
        try {
            if (i3 == 0) {
                fy9.e(objV);
                gn9Var.a0 = i;
                gn9Var.Z = 1;
                objV = ky6Var.v(i, gn9Var);
                Object obj = hr1.U;
                if (objV == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = gn9Var.a0;
                fy9.e(objV);
            }
            if (((Number) objV).intValue() == 3) {
                z = true;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            StringBuilder sb = new StringBuilder(kq5.D(i).length() + 55);
            sb.append("Failed to check availability for ");
            sb.append(kq5.D(i));
            sb.append("; requesting download.");
            Log.w("SpeechRecognizer", sb.toString(), e2);
        }
        return Boolean.valueOf(z);
    }

    public static final e23 r(ky6 ky6Var, int i) {
        dg8 dg8VarN = vg8.n();
        qx9 qx9VarY = ky6Var.y();
        dg8VarN.a();
        ((vg8) dg8VarN.V).r(qx9VarY);
        dg8VarN.a();
        ((vg8) dg8VarN.V).p(i);
        dg8VarN.a();
        ((vg8) dg8VarN.V).q();
        e26 e26Var = ky6Var.U;
        int i2 = 1;
        if (((jx8) e26Var.W).contains(1)) {
            sq8 sq8VarN = xt8.n();
            sq8VarN.a();
            ((xt8) sq8VarN.V).o(0);
            xt8 xt8Var = (xt8) sq8VarN.d();
            dg8VarN.a();
            ((vg8) dg8VarN.V).t(xt8Var);
        } else {
            e78 e78VarN = r78.n();
            String languageTag = ((Locale) e26Var.V).toLanguageTag();
            e78VarN.a();
            ((r78) e78VarN.V).o(languageTag);
            e78VarN.a();
            ((r78) e78VarN.V).p(i);
            e78VarN.a();
            ((r78) e78VarN.V).q();
            r78 r78Var = (r78) e78VarN.d();
            dg8VarN.a();
            ((vg8) dg8VarN.V).s(r78Var);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        i58 i58Var = ky6Var.b0;
        vg8 vg8Var = (vg8) dg8VarN.d();
        od8 od8Var = new od8();
        ed8 ed8Var = (ed8) i58Var.U;
        ed8Var.getClass();
        ng5 ng5VarA = jaa.b;
        rp1 rp1Var = null;
        if (ng5VarA == null) {
            synchronized (jaa.class) {
                try {
                    ng5VarA = jaa.b;
                    if (ng5VarA == null) {
                        pd8 pd8Var = new pd8();
                        pd8Var.a = null;
                        pd8Var.b = null;
                        pd8Var.c = qd8.W;
                        pd8Var.d = ng5.d("com.google.android.libraries.speech.transcription.recognition.grpc.GoogleAsrService", "DownloadModel");
                        pd8Var.e = true;
                        vg8 vg8VarO = vg8.o();
                        u68 u68Var = io8.a;
                        pd8Var.a = new ho8(vg8VarO);
                        pd8Var.b = new ho8(zl8.q());
                        ng5VarA = pd8Var.a();
                        jaa.b = ng5VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ng5 ng5Var = ng5VarA;
        ia8 ia8Var = (ia8) i58Var.V;
        ia8Var.getClass();
        if (((qd8) ng5Var.W) == qd8.W) {
            vj vjVar = new vj(ia8Var, ed8Var, ng5Var, od8Var, new co8(i2, vg8Var), (rp1) null, 10);
            int i3 = 9;
            return new e23(new tw0(i3, new zx5(new tw0(i3, vjVar), (rp1) null, atomicBoolean)), new db(3, 8, rp1Var), i2);
        }
        new StringBuilder(ng5Var.toString().length() + 48);
        ng5Var.toString();
        ev2.o("Expected a server streaming RPC method, but got ".concat(ng5Var.toString()));
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Object value = this.a0.getValue();
        value.getClass();
        ((ed8) value).g();
        kf1 kf1Var = new kf1(21, false);
        zw7 zw7Var = new zw7(17);
        zw7Var.V = this.c0;
        kf1Var.Z = new gba(zw7Var);
        this.V.a(new cf(kf1Var, 0), l4a.e6);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(sp1 sp1Var) {
        fy8 fy8Var;
        int i;
        if (sp1Var instanceof fy8) {
            fy8Var = (fy8) sp1Var;
            int i2 = fy8Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fy8Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                fy8Var = new fy8(this, sp1Var);
            }
        } else {
            fy8Var = new fy8(this, sp1Var);
        }
        Object objV = fy8Var.Y;
        int i3 = fy8Var.a0;
        int i4 = 0;
        Object obj = hr1.U;
        if (i3 == 0) {
            fy9.e(objV);
            if (!this.Y) {
                return new Integer(0);
            }
            fy8Var.a0 = 1;
            objV = v(5, fy8Var);
            if (objV != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            fy9.e(objV);
        } else {
            if (i3 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = fy8Var.X;
            fy9.e(objV);
        }
        int iIntValue = ((Number) objV).intValue();
        if (i != 0 && iIntValue != 0) {
            if (i != 1 || iIntValue == 1) {
                i4 = 1;
            } else {
                i4 = (i == 2 || iIntValue == 2) ? 2 : 3;
            }
        }
        return new Integer(i4);
        int iIntValue2 = ((Number) objV).intValue();
        fy8Var.X = iIntValue2;
        fy8Var.a0 = 2;
        Object objV2 = v(4, fy8Var);
        if (objV2 != obj) {
            objV = objV2;
            i = iIntValue2;
            int iIntValue3 = ((Number) objV).intValue();
            if (i != 0) {
                if (i != 1) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
            }
            return new Integer(i4);
        }
        return obj;
    }

    public final t13 h(o83 o83Var) {
        rp1 rp1Var = null;
        if (!this.Y) {
            return new tw0(7, new ny6(new xa3(null)));
        }
        boolean z = false;
        boolean z2 = ((su) o83Var.U).U != null;
        od8 od8Var = new od8();
        if (Build.VERSION.SDK_INT >= 35) {
            AttributionSource attributionSource = this.W.createContext(new ContextParams.Builder().setShouldRegisterAttributionSource(true).build()).getAttributionSource();
            attributionSource.getClass();
            od8Var.a(((f59) n68.b.getValue()).a, attributionSource);
        }
        if (z2) {
            kd8 kd8Var = n68.a.a;
            ParcelFileDescriptor parcelFileDescriptor = ((su) o83Var.U).U;
            if (parcelFileDescriptor == null) {
                ev2.r("Required value was null.");
                return null;
            }
            od8Var.a(kd8Var, parcelFileDescriptor);
        }
        he0 he0VarD = pz9.d(new zx5(this, o83Var, rp1Var, 25));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        gh5 gh5Var = new gh5(23, z);
        kf1 kf1Var = new kf1(16, z);
        kf1Var.V = this.c0;
        kf1Var.Z = z2 ? m48.W : m48.V;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicReference atomicReference = new AtomicReference(null);
        i58 i58Var = this.b0;
        ed8 ed8Var = (ed8) i58Var.U;
        ed8Var.getClass();
        ng5 ng5Var = jaa.c;
        if (ng5Var == null) {
            synchronized (jaa.class) {
                try {
                    ng5Var = jaa.c;
                    if (ng5Var == null) {
                        pd8 pd8Var = new pd8();
                        pd8Var.a = null;
                        pd8Var.b = null;
                        pd8Var.c = qd8.X;
                        pd8Var.d = ng5.d("com.google.android.libraries.speech.transcription.recognition.grpc.GoogleAsrService", "RecognitionSession");
                        pd8Var.e = true;
                        qp8 qp8VarO = qp8.o();
                        u68 u68Var = io8.a;
                        pd8Var.a = new ho8(qp8VarO);
                        pd8Var.b = new ho8(nr8.v());
                        ng5 ng5VarA = pd8Var.a();
                        jaa.c = ng5VarA;
                        ng5Var = ng5VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ng5 ng5Var2 = ng5Var;
        ia8 ia8Var = (ia8) i58Var.V;
        ia8Var.getClass();
        if (((qd8) ng5Var2.W) == qd8.X) {
            int i = 9;
            return new e23(new e23(new tw0(i, new zt9(new tw0(i, new vj(ia8Var, ed8Var, ng5Var2, od8Var, new co8(0, he0VarD), (rp1) null, 10)), null, this, atomicBoolean, gh5Var, jElapsedRealtime, atomicInteger, atomicInteger2, atomicInteger3, atomicReference)), new wv9(gh5Var, kf1Var, atomicReference, this, jElapsedRealtime, atomicInteger3, atomicInteger, atomicInteger2, null), 0), new r8(this, (rp1) null, i), 1);
        }
        new StringBuilder(ng5Var2.toString().length() + 42);
        ng5Var2.toString();
        ev2.r("Expected a bidi streaming method, but got ".concat(ng5Var2.toString()));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(int i, sp1 sp1Var) {
        bw8 bw8Var;
        if (sp1Var instanceof bw8) {
            bw8Var = (bw8) sp1Var;
            int i2 = bw8Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bw8Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                bw8Var = new bw8(this, sp1Var);
            }
        } else {
            bw8Var = new bw8(this, sp1Var);
        }
        Object objB = bw8Var.X;
        int i3 = bw8Var.Z;
        int i4 = 0;
        if (i3 == 0) {
            fy9.e(objB);
            ib8 ib8VarN = fc8.n();
            qx9 qx9VarY = y();
            ib8VarN.a();
            ((fc8) ib8VarN.V).p(qx9VarY);
            ib8VarN.a();
            ((fc8) ib8VarN.V).q(i);
            if (((jx8) this.U.W).contains(new Integer(1))) {
                x09 x09VarN = t39.n();
                x09VarN.a();
                ((t39) x09VarN.V).o(0);
                t39 t39Var = (t39) x09VarN.d();
                ib8VarN.a();
                ((fc8) ib8VarN.V).r(t39Var);
            }
            fc8 fc8Var = (fc8) ib8VarN.d();
            bw8Var.a0 = this;
            bw8Var.Z = 1;
            objB = this.b0.b(fc8Var, new od8(), bw8Var);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = bw8Var.a0;
            fy9.e(objB);
        }
        nf8 nf8Var = (nf8) objB;
        this.getClass();
        nf8Var.getClass();
        h78<re8> h78VarN = nf8Var.n();
        h78VarN.getClass();
        ArrayList arrayList = new ArrayList(ye1.r(h78VarN, 10));
        for (re8 re8Var : h78VarN) {
            re8Var.getClass();
            arrayList.add(this.z(re8Var));
        }
        h78<re8> h78VarO = nf8Var.o();
        h78VarO.getClass();
        ArrayList arrayList2 = new ArrayList(ye1.r(h78VarO, 10));
        for (re8 re8Var2 : h78VarO) {
            re8Var2.getClass();
            arrayList2.add(this.z(re8Var2));
        }
        h78<re8> h78VarP = nf8Var.p();
        h78VarP.getClass();
        ArrayList arrayList3 = new ArrayList(ye1.r(h78VarP, 10));
        for (re8 re8Var3 : h78VarP) {
            re8Var3.getClass();
            arrayList3.add(this.z(re8Var3));
        }
        e26 e26Var = this.U;
        String languageTag = ((Locale) e26Var.V).toLanguageTag();
        languageTag.getClass();
        boolean zContains = ((jx8) e26Var.W).contains(1);
        if (z09.s(arrayList3, languageTag, zContains)) {
            i4 = 2;
        } else if (z09.s(arrayList2, languageTag, zContains)) {
            i4 = 1;
        } else if (z09.s(arrayList, languageTag, zContains)) {
            i4 = 3;
        }
        return new Integer(i4);
    }

    public final qx9 y() {
        xt9 xt9VarN = qx9.n();
        xt9VarN.getClass();
        String packageName = this.W.getPackageName();
        packageName.getClass();
        xt9VarN.a();
        ((qx9) xt9VarN.V).o(packageName);
        xt9VarN.a();
        ((qx9) xt9VarN.V).p();
        return (qx9) xt9VarN.d();
    }

    public final String z(re8 re8Var) {
        if (((jx8) this.U.W).contains(1)) {
            return String.valueOf(re8Var.o().n());
        }
        String strN = re8Var.n().n();
        strN.getClass();
        return strN;
    }
}
