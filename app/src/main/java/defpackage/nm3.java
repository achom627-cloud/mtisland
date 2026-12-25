package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nm3 implements Closeable {
    public static final Logger X;
    public final s90 U;
    public final mm3 V;
    public final vl3 W;

    static {
        Logger logger = Logger.getLogger(em3.class.getName());
        logger.getClass();
        X = logger;
    }

    public nm3(k06 k06Var) {
        k06Var.getClass();
        this.U = k06Var;
        mm3 mm3Var = new mm3(k06Var);
        this.V = mm3Var;
        this.W = new vl3(mm3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f5 A[Catch: all -> 0x02fb, TRY_LEAVE, TryCatch #5 {, blocks: (B:197:0x02ef, B:199:0x02f5), top: B:239:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0303  */
    /* JADX WARN: Code duplicated, block: B:239:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0103  */
    /* JADX WARN: Code duplicated, block: B:70:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:98:0x015f  */
    public final boolean g(boolean z, jr jrVar) throws Exception {
        km3 km3Var;
        rm3 rm3VarM;
        ic0 ic0VarU;
        km3 km3Var2;
        try {
            this.U.n(9L);
            int iM = l18.m(this.U);
            if (iM > 16384) {
                e83.i(kq5.n("FRAME_SIZE_ERROR: ", iM));
                return false;
            }
            int i = this.U.readByte() & 255;
            byte b = this.U.readByte();
            int i2 = b & 255;
            int i3 = this.U.readInt();
            int i4 = Integer.MAX_VALUE & i3;
            int i5 = 1;
            if (i != 8) {
                Logger logger = X;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(em3.b(true, i4, iM, i, i2));
                }
            }
            if (z && i != 4) {
                e83.h(em3.a(i), "Expected a SETTINGS frame but was ");
                return false;
            }
            pt2 pt2Var = null;
            switch (i) {
                case 0:
                    h(jrVar, iM, i2, i4);
                    return true;
                case 1:
                    r(jrVar, iM, i2, i4);
                    return true;
                case 2:
                    if (iM != 5) {
                        e83.i(j33.m(iM, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i4 == 0) {
                        e83.i("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    s90 s90Var = this.U;
                    s90Var.readInt();
                    s90Var.readByte();
                    return true;
                case 3:
                    if (iM != 4) {
                        e83.i(j33.m(iM, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i4 == 0) {
                        e83.i("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i6 = this.U.readInt();
                    pt2.V.getClass();
                    for (pt2 pt2Var2 : pt2.values()) {
                        if (pt2Var2.U == i6) {
                            pt2Var = pt2Var2;
                            if (pt2Var != null) {
                                e83.i(kq5.n("TYPE_RST_STREAM unexpected error code: ", i6));
                                return false;
                            }
                            km3Var = (km3) jrVar.W;
                            if (i4 == 0 && (i3 & 1) == 0) {
                                s87.c(km3Var.c0, km3Var.W + '[' + i4 + "] onReset", 0L, new hm3(km3Var, i4, pt2Var, i5), 6);
                                return true;
                            }
                            rm3VarM = km3Var.m(i4);
                            if (rm3VarM != null) {
                                synchronized (rm3VarM) {
                                    if (rm3VarM.h() == null) {
                                        rm3VarM.f0 = pt2Var;
                                        rm3VarM.notifyAll();
                                    }
                                    break;
                                }
                                return true;
                            }
                            return true;
                        }
                    }
                    if (pt2Var != null) {
                        e83.i(kq5.n("TYPE_RST_STREAM unexpected error code: ", i6));
                        return false;
                    }
                    km3Var = (km3) jrVar.W;
                    if (i4 == 0) {
                    }
                    rm3VarM = km3Var.m(i4);
                    if (rm3VarM != null) {
                        synchronized (rm3VarM) {
                            if (rm3VarM.h() == null) {
                                rm3VarM.f0 = pt2Var;
                                rm3VarM.notifyAll();
                                break;
                            }
                            return true;
                        }
                    }
                    return true;
                case 4:
                    s90 s90Var2 = this.U;
                    if (i4 != 0) {
                        e83.i("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (iM != 0) {
                            e83.i("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iM % 6 != 0) {
                        e83.i(kq5.n("TYPE_SETTINGS length % 6 != 0: ", iM));
                        return false;
                    }
                    ym6 ym6Var = new ym6();
                    mx3 mx3VarH = xu9.h(xu9.i(0, iM), 6);
                    int i7 = mx3VarH.U;
                    int i8 = mx3VarH.V;
                    int i9 = mx3VarH.W;
                    if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                        while (true) {
                            short s = s90Var2.readShort();
                            byte[] bArr = l18.a;
                            int i10 = s & 65535;
                            int i11 = s90Var2.readInt();
                            if (i10 != 2) {
                                if (i10 != 4) {
                                    if (i10 == 5 && (i11 < 16384 || i11 > 16777215)) {
                                        e83.i(kq5.n("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i11));
                                        return false;
                                    }
                                } else if (i11 < 0) {
                                    e83.i("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (i11 != 0 && i11 != 1) {
                                e83.i("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            ym6Var.b(i10, i11);
                            if (i7 != i8) {
                                i7 += i9;
                            }
                        }
                    }
                    km3 km3Var3 = (km3) jrVar.W;
                    s87.c(km3Var3.b0, kq5.q(new StringBuilder(), km3Var3.W, " applyAndAckSettings"), 0L, new zy2(9, jrVar, ym6Var), 6);
                    return true;
                case 5:
                    v(jrVar, iM, i2, i4);
                    return true;
                case 6:
                    if (iM != 8) {
                        e83.i(kq5.n("TYPE_PING length != 8: ", iM));
                        return false;
                    }
                    if (i4 != 0) {
                        e83.i("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i12 = this.U.readInt();
                    int i13 = this.U.readInt();
                    i = (b & 1) != 0 ? 1 : 0;
                    km3 km3Var4 = (km3) jrVar.W;
                    if (i == 0) {
                        s87.c(km3Var4.b0, kq5.q(new StringBuilder(), ((km3) jrVar.W).W, " ping"), 0L, new kg6((km3) jrVar.W, i12, i13), 6);
                        return true;
                    }
                    synchronized (km3Var4) {
                        try {
                            if (i12 == 1) {
                                km3Var4.f0++;
                            } else if (i12 == 2) {
                                km3Var4.h0++;
                            } else if (i12 == 3) {
                                km3Var4.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iM < 8) {
                        e83.i(kq5.n("TYPE_GOAWAY length < 8: ", iM));
                        return false;
                    }
                    if (i4 != 0) {
                        e83.i("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i14 = this.U.readInt();
                    int i15 = this.U.readInt();
                    int i16 = iM - 8;
                    pt2.V.getClass();
                    for (pt2 pt2Var3 : pt2.values()) {
                        if (pt2Var3.U == i15) {
                            pt2Var = pt2Var3;
                            if (pt2Var != null) {
                                e83.i(kq5.n("TYPE_GOAWAY unexpected error code: ", i15));
                                return false;
                            }
                            ic0VarU = ic0.X;
                            if (i16 > 0) {
                                ic0VarU = this.U.u(i16);
                            }
                            ic0VarU.getClass();
                            ic0VarU.d();
                            km3Var2 = (km3) jrVar.W;
                            synchronized (km3Var2) {
                                Object[] array = km3Var2.V.values().toArray(new rm3[0]);
                                km3Var2.Z = true;
                            }
                            for (rm3 rm3Var : (rm3[]) array) {
                                if (rm3Var.U <= i14 && rm3Var.i()) {
                                    pt2 pt2Var4 = pt2.a0;
                                    synchronized (rm3Var) {
                                        if (rm3Var.h() == null) {
                                            rm3Var.f0 = pt2Var4;
                                            rm3Var.notifyAll();
                                        }
                                        break;
                                    }
                                    ((km3) jrVar.W).m(rm3Var.U);
                                }
                            }
                            return true;
                        }
                    }
                    if (pt2Var != null) {
                        e83.i(kq5.n("TYPE_GOAWAY unexpected error code: ", i15));
                        return false;
                    }
                    ic0VarU = ic0.X;
                    if (i16 > 0) {
                        ic0VarU = this.U.u(i16);
                    }
                    ic0VarU.getClass();
                    ic0VarU.d();
                    km3Var2 = (km3) jrVar.W;
                    synchronized (km3Var2) {
                        Object[] array2 = km3Var2.V.values().toArray(new rm3[0]);
                        km3Var2.Z = true;
                        while (i < r13) {
                            if (rm3Var.U <= i14) {
                            }
                        }
                        return true;
                    }
                case 8:
                    try {
                        if (iM != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iM);
                        }
                        long j = ((long) this.U.readInt()) & 2147483647L;
                        if (j == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        Logger logger2 = X;
                        if (logger2.isLoggable(Level.FINE)) {
                            logger2.fine(em3.c(i4, iM, j, true));
                        }
                        km3 km3Var5 = (km3) jrVar.W;
                        if (i4 == 0) {
                            synchronized (km3Var5) {
                                km3Var5.o0 += j;
                                km3Var5.notifyAll();
                            }
                            return true;
                        }
                        rm3 rm3VarH = km3Var5.h(i4);
                        if (rm3VarH != null) {
                            synchronized (rm3VarH) {
                                rm3VarH.Y += j;
                                if (j > 0) {
                                    rm3VarH.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        X.fine(em3.b(true, i4, iM, 8, i2));
                        throw e;
                    }
                default:
                    this.U.skip(iM);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    public final void h(jr jrVar, int i, int i2, final int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            e83.i("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        final boolean z3 = true;
        if ((i2 & 1) == 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            e83.i("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.U.readByte();
            byte[] bArr = l18.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        final int iC = g4a.c(i, i2, i4);
        s90 s90Var = this.U;
        s90Var.getClass();
        final km3 km3Var = (km3) jrVar.W;
        if (i3 != 0 && (i3 & 1) == 0) {
            final c90 c90Var = new c90();
            long j = iC;
            s90Var.n(j);
            s90Var.K(j, c90Var);
            s87.c(km3Var.c0, km3Var.W + '[' + i3 + "] onData", 0L, new x83(i3, c90Var, iC, z3) { // from class: gm3
                public final /* synthetic */ int V;
                public final /* synthetic */ c90 W;
                public final /* synthetic */ int X;

                @Override // defpackage.x83
                public final Object c() {
                    km3 km3Var2 = this.U;
                    int i5 = this.V;
                    c90 c90Var2 = this.W;
                    int i6 = this.X;
                    try {
                        km3Var2.e0.getClass();
                        c90Var2.skip(i6);
                        km3Var2.q0.z(i5, pt2.b0);
                        synchronized (km3Var2) {
                            km3Var2.s0.remove(Integer.valueOf(i5));
                        }
                    } catch (IOException unused) {
                    }
                    return mm7.a;
                }
            }, 6);
        } else {
            rm3 rm3VarH = km3Var.h(i3);
            if (rm3VarH == null) {
                ((km3) jrVar.W).z(i3, pt2.X);
                long j2 = iC;
                ((km3) jrVar.W).v(j2);
                s90Var.skip(j2);
            } else {
                TimeZone timeZone = n18.a;
                pm3 pm3Var = rm3VarH.b0;
                long j3 = iC;
                pm3Var.getClass();
                long j4 = j3;
                while (true) {
                    rm3 rm3Var = pm3Var.Z;
                    if (j4 <= 0) {
                        TimeZone timeZone2 = n18.a;
                        rm3Var.V.v(j3);
                        pm3Var.Z.V.j0.getClass();
                        break;
                    }
                    synchronized (rm3Var) {
                        z = pm3Var.V;
                        z2 = pm3Var.X.V + j4 > pm3Var.U;
                    }
                    if (z2) {
                        s90Var.skip(j4);
                        pm3Var.Z.g(pt2.Z);
                        break;
                    }
                    if (z) {
                        s90Var.skip(j4);
                        break;
                    }
                    long jK = s90Var.K(j4, pm3Var.W);
                    if (jK == -1) {
                        throw new EOFException();
                    }
                    j4 -= jK;
                    rm3 rm3Var2 = pm3Var.Z;
                    synchronized (rm3Var2) {
                        try {
                            if (pm3Var.Y) {
                                pm3Var.W.g();
                            } else {
                                c90 c90Var2 = pm3Var.X;
                                boolean z4 = c90Var2.V == 0;
                                c90Var2.Z(pm3Var.W);
                                if (z4) {
                                    rm3Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    rm3VarH.k(gj3.V, true);
                }
            }
        }
        this.U.skip(i4);
    }

    public final List m(int i, int i2, int i3, int i4) throws IOException {
        mm3 mm3Var = this.V;
        mm3Var.X = i;
        mm3Var.Y = i2;
        mm3Var.V = i3;
        mm3Var.W = i4;
        vl3 vl3Var = this.W;
        k06 k06Var = vl3Var.d;
        while (!k06Var.J()) {
            byte b = k06Var.readByte();
            byte[] bArr = l18.a;
            int i5 = b & 255;
            if (i5 == 128) {
                e83.i("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iF = vl3Var.f(i5, 127);
                int i6 = iF - 1;
                if (i6 >= 0) {
                    bj3[] bj3VarArr = xl3.a;
                    if (i6 <= bj3VarArr.length - 1) {
                        vl3Var.a(bj3VarArr[i6]);
                    }
                }
                int length = vl3Var.f + 1 + (i6 - xl3.a.length);
                if (length >= 0) {
                    bj3[] bj3VarArr2 = vl3Var.e;
                    if (length < bj3VarArr2.length) {
                        bj3 bj3Var = bj3VarArr2[length];
                        bj3Var.getClass();
                        vl3Var.a(bj3Var);
                    }
                }
                e83.i(kq5.n("Header index too large ", iF));
                return null;
            }
            if (i5 == 64) {
                bj3[] bj3VarArr3 = xl3.a;
                ic0 ic0VarE = vl3Var.e();
                xl3.a(ic0VarE);
                vl3Var.d(new bj3(ic0VarE, vl3Var.e()));
            } else if ((b & 64) == 64) {
                vl3Var.d(new bj3(vl3Var.c(vl3Var.f(i5, 63) - 1), vl3Var.e()));
            } else if ((b & 32) == 32) {
                int iF2 = vl3Var.f(i5, 31);
                vl3Var.a = iF2;
                if (iF2 < 0 || iF2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + vl3Var.a);
                }
                int i7 = vl3Var.h;
                if (iF2 < i7) {
                    if (iF2 == 0) {
                        bj3[] bj3VarArr4 = vl3Var.e;
                        bt.s(0, bj3VarArr4.length, null, bj3VarArr4);
                        vl3Var.f = vl3Var.e.length - 1;
                        vl3Var.g = 0;
                        vl3Var.h = 0;
                    } else {
                        vl3Var.b(i7 - iF2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                bj3[] bj3VarArr5 = xl3.a;
                ic0 ic0VarE2 = vl3Var.e();
                xl3.a(ic0VarE2);
                vl3Var.a(new bj3(ic0VarE2, vl3Var.e()));
            } else {
                vl3Var.a(new bj3(vl3Var.c(vl3Var.f(i5, 15) - 1), vl3Var.e()));
            }
        }
        ArrayList arrayList = vl3Var.b;
        List listM0 = df1.m0(arrayList);
        arrayList.clear();
        vl3Var.c = 0L;
        return listM0;
    }

    public final void r(jr jrVar, int i, int i2, int i3) throws Throwable {
        int i4;
        int i5;
        km3 km3Var;
        if (i3 == 0) {
            e83.i("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if ((i2 & 1) == 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            byte b = this.U.readByte();
            byte[] bArr = l18.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            s90 s90Var = this.U;
            s90Var.readInt();
            s90Var.readByte();
            byte[] bArr2 = l18.a;
            i5 = i - 5;
        } else {
            i5 = i;
        }
        List listM = m(g4a.c(i5, i2, i4), i4, i2, i3);
        km3 km3Var2 = (km3) jrVar.W;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            s87.c(km3Var2.c0, km3Var2.W + '[' + i3 + "] onHeaders", 0L, new hm3(km3Var2, i3, listM, z2), 6);
            return;
        }
        synchronized (km3Var2) {
            try {
                rm3 rm3VarH = km3Var2.h(i3);
                if (rm3VarH != null) {
                    rm3VarH.k(n18.g(listM), z2);
                    return;
                }
                if (km3Var2.Z) {
                    return;
                }
                if (i3 <= km3Var2.X) {
                    return;
                }
                if (i3 % 2 == km3Var2.Y % 2) {
                    return;
                }
                km3Var = km3Var2;
                try {
                    rm3 rm3Var = new rm3(i3, km3Var, false, z2, n18.g(listM));
                    km3Var.X = i3;
                    km3Var.V.put(Integer.valueOf(i3), rm3Var);
                    s87.c(km3Var.a0.d(), km3Var.W + '[' + i3 + "] onStream", 0L, new zy2(8, km3Var, rm3Var), 6);
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                km3Var = km3Var2;
            }
            Throwable th3 = th;
            throw th3;
        }
    }

    public final void v(jr jrVar, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            e83.i("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        int i5 = 0;
        if ((i2 & 8) != 0) {
            byte b = this.U.readByte();
            byte[] bArr = l18.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i6 = this.U.readInt() & Integer.MAX_VALUE;
        List listM = m(g4a.c(i - 4, i2, i4), i4, i2, i3);
        km3 km3Var = (km3) jrVar.W;
        synchronized (km3Var) {
            if (km3Var.s0.contains(Integer.valueOf(i6))) {
                km3Var.z(i6, pt2.X);
                return;
            }
            km3Var.s0.add(Integer.valueOf(i6));
            s87.c(km3Var.c0, km3Var.W + '[' + i6 + "] onRequest", 0L, new hm3(km3Var, i6, listM, i5), 6);
        }
    }
}
