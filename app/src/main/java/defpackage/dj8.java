package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dj8 {
    public static final Logger a = Logger.getLogger(dj8.class.getName());
    public static final Set b = Collections.unmodifiableSet(EnumSet.of(me8.W, me8.Z, me8.b0, me8.c0, me8.f0, me8.g0, me8.h0, me8.l0));
    public static final hd8 c;
    public static final hd8 d;
    public static final md8 e;
    public static final hd8 f;
    public static final md8 g;
    public static final hd8 h;
    public static final bm8 i;
    public static final ha8 j;
    public static final vi8 k;
    public static final wi8 l;
    public static final xi8 m;
    public static final yi8 n;

    static {
        Charset.forName("US-ASCII");
        c = new hd8("grpc-timeout", new cj8());
        gd8 gd8Var = od8.d;
        d = new hd8("grpc-encoding", gd8Var);
        bj8 bj8Var = new bj8();
        String str = "grpc-accept-encoding";
        char cCharAt = "grpc-accept-encoding".charAt(0);
        BitSet bitSet = jd8.d;
        e = new md8(str, cCharAt == ':', bj8Var);
        f = new hd8("content-encoding", gd8Var);
        g = new md8("accept-encoding", "accept-encoding".charAt(0) == ':', new bj8());
        h = new hd8("content-length", gd8Var);
        jd8.b("content-type", gd8Var);
        jd8.b("te", gd8Var);
        jd8.b("user-agent", gd8Var);
        eu8.c.getClass();
        i = new bm8();
        j = new ha8("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", null, 0);
        k = new vi8();
        l = new wi8();
        m = new xi8();
        n = new yi8();
    }

    private dj8() {
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [f29] */
    public static f29 a(final String str) {
        String.format(Locale.ROOT, str, 0);
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        final AtomicLong atomicLong = new AtomicLong(0L);
        return new ThreadFactory() { // from class: f29
            @Override // java.util.concurrent.ThreadFactory
            public final /* synthetic */ Thread newThread(Runnable runnable) {
                Thread threadNewThread = threadFactoryDefaultThreadFactory.newThread(runnable);
                if (threadNewThread == null) {
                    return null;
                }
                AtomicLong atomicLong2 = atomicLong;
                Objects.requireNonNull(atomicLong2);
                threadNewThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong2.getAndIncrement())));
                threadNewThread.setDaemon(true);
                return threadNewThread;
            }
        };
    }

    public static rh8 b(pc8 pc8Var, boolean z) {
        nj8 nj8Var;
        tc8 tc8Var = pc8Var.a;
        pe8 pe8Var = pc8Var.b;
        if (tc8Var == null) {
            nj8Var = null;
        } else {
            rj8 rj8Var = (rj8) tc8Var.e();
            nj8Var = rj8Var.v;
            if (nj8Var == null) {
                we8 we8Var = rj8Var.l;
                we8Var.b(new jj8(rj8Var, 1));
                we8Var.a();
                nj8Var = null;
            }
        }
        if (nj8Var != null) {
            return nj8Var;
        }
        if (!pe8Var.f()) {
            if (pc8Var.c) {
                return new pi8(e(pe8Var), oh8.W);
            }
            if (!z) {
                return new pi8(e(pe8Var), oh8.U);
            }
        }
        return null;
    }

    public static wa8[] c(ia8 ia8Var, od8 od8Var, int i2, boolean z, boolean z2) {
        List list = ia8Var.d;
        int size = list.size();
        wa8[] wa8VarArr = new wa8[size + 1];
        new va8();
        for (int i3 = 0; i3 < list.size(); i3++) {
            wa8VarArr[i3] = ((ua8) list.get(i3)).a();
        }
        wa8VarArr[size] = k;
        return wa8VarArr;
    }

    public static void d(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException e2) {
            a.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static pe8 e(pe8 pe8Var) {
        if (!b.contains(pe8Var.a)) {
            return pe8Var;
        }
        pe8 pe8Var2 = pe8.m;
        String string = pe8Var.a.toString();
        String str = pe8Var.b;
        StringBuilder sb = new StringBuilder(string.length() + 47 + String.valueOf(str).length());
        sb.append("Inappropriate status code from control plane: ");
        sb.append(string);
        sb.append(' ');
        sb.append(str);
        return pe8Var2.e(sb.toString()).d(pe8Var.c);
    }
}
