package defpackage;

import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class i36 implements lq4, ts3, a06, zr, je0, aa3 {
    public static i36 X;
    public final /* synthetic */ int U;
    public Object V;
    public static final Object W = new Object();
    public static final cb3 Y = new cb3(1);

    public i36(int i) {
        this.U = i;
        switch (i) {
            case 3:
                this.V = new j2(this);
                break;
            case 9:
                this.V = new AtomicInteger(0);
                break;
            case 11:
                this.V = lr2.U;
                break;
            case 14:
                cz5 cz5Var = xc2.a;
                this.V = (CloseCameraDeviceOnCameraGraphCloseQuirk) xc2.a().b(CloseCameraDeviceOnCameraGraphCloseQuirk.class);
                break;
            case 16:
                this.V = new ez4();
                break;
            case 19:
                this.V = new ConcurrentHashMap(16);
                break;
            case 20:
                cz5 cz5Var2 = xc2.a;
                this.V = (SmallDisplaySizeQuirk) xc2.a().b(SmallDisplaySizeQuirk.class);
                break;
            default:
                vq4 vq4Var = Y;
                xw5 xw5Var = xw5.c;
                try {
                    vq4Var = (vq4) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                }
                vq4[] vq4VarArr = {cb3.b, vq4Var};
                fl4 fl4Var = new fl4();
                fl4Var.a = vq4VarArr;
                Charset charset = yy3.a;
                this.V = fl4Var;
                break;
        }
    }

    public static void G(i36 i36Var, float f, float f2, int i) {
        ic1 ic1Var = (ic1) i36Var.V;
        if ((i & 4) != 0) {
            f = Float.intBitsToFloat((int) (ic1Var.y() >> 32));
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = Float.intBitsToFloat((int) (ic1Var.y() & 4294967295L));
        }
        i36Var.F(0.0f, 0.0f, f3, f2, 1);
    }

    public static i36 N() {
        i36 i36Var;
        synchronized (W) {
            try {
                if (X == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    X = new i36(handlerThread.getLooper());
                }
                i36Var = X;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i36Var;
    }

    public static w5a T(Callable callable) {
        p87 p87Var = new p87();
        u09.U.execute(new ju8(23, callable, p87Var));
        return p87Var.a;
    }

    @Override // defpackage.zr
    public Object B(xe6 xe6Var, Float f, Float f2, z83 z83Var, wv6 wv6Var) {
        Object objA = w4a.a(xe6Var, f.floatValue(), v2a.a(0.0f, f2.floatValue(), 28), (q82) this.V, z83Var, wv6Var);
        return objA == hr1.U ? objA : (ul) objA;
    }

    @Override // defpackage.lq4
    public boolean C(wp4 wp4Var) {
        j3 j3Var = (j3) this.V;
        if (wp4Var == j3Var.W) {
            return false;
        }
        ((j37) wp4Var).A.getClass();
        lq4 lq4Var = j3Var.Y;
        if (lq4Var != null) {
            return lq4Var.C(wp4Var);
        }
        return false;
    }

    public void E(zf zfVar, int i) {
        ((ic1) this.V).q().d(zfVar, i);
    }

    public void F(float f, float f2, float f3, float f4, int i) {
        ((ic1) this.V).q().f(f, f2, f3, f4, i);
    }

    public i2 H(int i) {
        return null;
    }

    public void I(byte b) {
        ((Parcel) this.V).writeByte(b);
    }

    public void J(float f) {
        ((Parcel) this.V).writeFloat(f);
    }

    public void K(long j) {
        long jB = kd7.b(j);
        byte b = 0;
        if (!ld7.a(jB, 0L)) {
            if (ld7.a(jB, 4294967296L)) {
                b = 1;
            } else if (ld7.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        I(b);
        if (ld7.a(kd7.b(j), 0L)) {
            return;
        }
        J(kd7.c(j));
    }

    public i2 L(int i) {
        return null;
    }

    public qz6 M() {
        iq2 iq2VarA = iq2.a();
        if (iq2VarA.c() == 1) {
            return new ut3(true);
        }
        ji5 ji5VarK = a5a.k(Boolean.FALSE);
        iq2VarA.h(new m92(ji5VarK, this));
        return ji5VarK;
    }

    public void O(float f, float f2, float f3, float f4) {
        ic1 ic1Var = (ic1) this.V;
        am0 am0VarQ = ic1Var.q();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ic1Var.y() >> 32)) - (f3 + f);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ic1Var.y() & 4294967295L)) - (f4 + f2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            uv3.a("Width and height must be greater than or equal to zero");
        }
        ic1Var.H(jFloatToRawIntBits);
        am0VarQ.g(f, f2);
    }

    public boolean P(int i) {
        if (i < 0) {
            return false;
        }
        cf cfVar = (cf) this.V;
        if (i >= cfVar.V) {
            return false;
        }
        cz3 cz3VarI = cfVar.i(i);
        z83 z83Var = ((da4) cz3VarI.c).c;
        return z83Var != null && z83Var.n(Integer.valueOf(i - cz3VarI.a)) == lo8.c0;
    }

    public boolean Q(int i, int i2, Bundle bundle) {
        return false;
    }

    public void R(float f, long j) {
        am0 am0VarQ = ((ic1) this.V).q();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        am0VarQ.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        am0VarQ.b(f);
        am0VarQ.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void S(float f, float f2, long j) {
        am0 am0VarQ = ((ic1) this.V).q();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        am0VarQ.g(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        am0VarQ.a(f, f2);
        am0VarQ.g(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void U(float f, float f2) {
        ((ic1) this.V).q().g(f, f2);
    }

    public void V(int i, Object obj, xb6 xb6Var) {
        re1 re1Var = (re1) this.V;
        re1Var.B(i, 3);
        xb6Var.h((o0) obj, re1Var.a);
        re1Var.B(i, 4);
    }

    @Override // defpackage.ts3
    public ByteBuffer d() {
        return ((Image.Plane) this.V).getBuffer();
    }

    @Override // defpackage.aa3
    public void e(Object obj) {
        switch (this.U) {
            case 24:
                ie0 ie0Var = (ie0) this.V;
                try {
                    ie0Var.a(obj);
                } catch (Throwable th) {
                    ie0Var.c(th);
                    return;
                }
                break;
            case 25:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.lq4
    public void g(wp4 wp4Var, boolean z) {
        if (wp4Var instanceof j37) {
            ((j37) wp4Var).z.k().c(false);
        }
        lq4 lq4Var = ((j3) this.V).Y;
        if (lq4Var != null) {
            lq4Var.g(wp4Var, z);
        }
    }

    @Override // defpackage.ts3
    public int q() {
        return ((Image.Plane) this.V).getRowStride();
    }

    @Override // defpackage.ts3
    public int r() {
        return ((Image.Plane) this.V).getPixelStride();
    }

    @Override // defpackage.a06
    public zl1 s() {
        return (zl1) this.V;
    }

    @Override // defpackage.aa3
    public void u(Throwable th) throws Exception {
        Object obj;
        switch (this.U) {
            case 24:
                ((ie0) this.V).c(th);
                return;
            case 25:
                ((xr3) this.V).close();
                return;
            default:
                kk0 kk0Var = (kk0) this.V;
                b0 b0Var = new b0(18, kk0Var);
                if (saa.c()) {
                    b0Var.run();
                } else {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    bj9.f("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new yc6(6, b0Var, countDownLatch)));
                    try {
                        if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                            throw new IllegalStateException("Timeout to wait main thread execution");
                        }
                    } catch (InterruptedException e) {
                        throw new ii1(e);
                    }
                }
                ml0 ml0Var = (ml0) kk0Var.d;
                if (ml0Var != null) {
                    ml0Var.getClass();
                    pj0 pj0Var = ml0Var.n;
                    pj0Var.getClass();
                    df1.Y(pj0Var.n, new x(20, kk0Var));
                    ml0 ml0Var2 = (ml0) kk0Var.d;
                    ml0Var2.getClass();
                    synchronized (ml0Var2.b) {
                        try {
                            ml0Var2.e.removeCallbacksAndMessages("retry_token");
                            int iD = uq1.D(ml0Var2.p);
                            int i = 5;
                            if (iD == 0) {
                                ml0Var2.p = 5;
                                obj = st3.W;
                            } else {
                                if (iD == 1) {
                                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                                }
                                if (iD == 2 || iD == 3) {
                                    ml0Var2.p = 5;
                                    ml0.a(ml0Var2.r);
                                    ml0Var2.q = l9a.c(new tq1(i, ml0Var2));
                                }
                                obj = ml0Var2.q;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    obj = st3.W;
                }
                obj.getClass();
                synchronized (kk0Var.a) {
                    kk0Var.b = null;
                    kk0Var.c = obj;
                    ((HashMap) kk0Var.g).clear();
                    ((HashSet) kk0Var.h).clear();
                }
                kk0Var.e(null, null);
                return;
        }
    }

    @Override // defpackage.je0
    public Object w(ie0 ie0Var) {
        switch (this.U) {
            case 23:
                ba3 ba3Var = (ba3) this.V;
                bj9.f("The result can only set once!", ba3Var.V == null);
                ba3Var.V = ie0Var;
                return "FutureChain[" + ba3Var + "]";
            default:
                vd4 vd4Var = (vd4) this.V;
                bj9.f("The result can only set once!", vd4Var.Z == null);
                vd4Var.Z = ie0Var;
                return "ListFuture[" + this + "]";
        }
    }

    public /* synthetic */ i36(int i, boolean z) {
        this.U = i;
    }

    public i36(Looper looper) {
        this.U = 1;
        z38 z38Var = new z38(looper);
        Looper.getMainLooper();
        this.V = z38Var;
    }

    public i36(Set set) {
        this.U = 0;
        this.V = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            h36 h36Var = (h36) it.next();
            HashMap map = (HashMap) this.V;
            h36Var.getClass();
            map.put(cu1.class, h36Var.a);
        }
    }

    public i36(re1 re1Var) {
        this.U = 15;
        yy3.a(re1Var, "output");
        this.V = re1Var;
        re1Var.a = this;
    }

    public i36(zl1 zl1Var) {
        this.U = 13;
        zl1Var.getClass();
        this.V = zl1Var;
    }

    public i36(boolean z) {
        this.U = 8;
        this.V = new AtomicBoolean(z);
    }

    public /* synthetic */ i36(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    public void D(int i, i2 i2Var, String str, Bundle bundle) {
    }
}
