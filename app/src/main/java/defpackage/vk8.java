package defpackage;

import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vk8 extends fd8 {
    public static final Logger o = Logger.getLogger(vk8.class.getName());
    public static final long p = 1800000;
    public static final long q = 1000;
    public static final th7 r = new th7(14, dj8.l);
    public static final qb8 s = qb8.c;
    public static final bb8 t = bb8.b;
    public static final Pattern u = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    public static final Method v;
    public final uk8 a = uk8.a;
    public hl8 b;
    public final th7 c;
    public final ArrayList d;
    public final he8 e;
    public final ArrayList f;
    public final String g;
    public IdentityHashMap h;
    public final qb8 i;
    public final bb8 j;
    public long k;
    public final bc8 l;
    public final ArrayList m;
    public final rf8 n;

    static {
        Method declaredMethod = null;
        try {
            Class cls = Boolean.TYPE;
            declaredMethod = xg8.class.getDeclaredMethod("getClientInterceptor", cls, cls, cls, cls);
        } catch (ClassNotFoundException e) {
            o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e);
        } catch (NoSuchMethodException e2) {
            o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e2);
        }
        v = declaredMethod;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:1: B:39:0x010d->B:75:?, LOOP_END, SYNTHETIC] */
    public vk8(bf8 bf8Var, String str, rf8 rf8Var) {
        he8 he8Var;
        cb8 cb8VarA;
        Iterator it;
        th7 th7Var = r;
        this.b = th7Var;
        this.c = th7Var;
        this.d = new ArrayList();
        Logger logger = he8.d;
        synchronized (he8.class) {
            try {
                if (he8.e == null) {
                    de8.class.getClassLoader();
                    List<de8> listD = o69.d(de8.class, Collections.singletonList(li8.class.getDeclaredConstructor(null).newInstance(null)).iterator(), new nv8() { // from class: ge8
                        @Override // defpackage.nv8
                        public final Object zza() {
                            Logger logger2 = he8.d;
                            ArrayList arrayList = new ArrayList();
                            try {
                                boolean z = li8.a;
                                arrayList.add(li8.class);
                            } catch (ClassNotFoundException e) {
                                he8.d.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e);
                            }
                            try {
                                arrayList.add(fg8.class);
                            } catch (ClassNotFoundException e2) {
                                he8.d.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find IntentNameResolverProvider", (Throwable) e2);
                            }
                            return Collections.unmodifiableList(arrayList);
                        }
                    }, new fe8());
                    if (listD.isEmpty()) {
                        he8.d.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    he8.e = new he8();
                    for (de8 de8Var : listD) {
                        he8.d.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(de8Var)));
                        he8 he8Var2 = he8.e;
                        synchronized (he8Var2) {
                            de8Var.getClass();
                            he8Var2.b.add(de8Var);
                        }
                    }
                    he8.e.b();
                }
                he8Var = he8.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = he8Var;
        this.f = new ArrayList();
        this.i = s;
        this.j = t;
        this.k = p;
        this.l = bc8.d;
        this.m = new ArrayList();
        try {
            String string = bf8Var.toString();
            StringBuilder sb = new StringBuilder(string.length() + 1);
            sb.append('/');
            sb.append(string);
            this.g = new URI("directaddress", "", sb.toString(), null).toString();
            this.n = rf8Var;
            he8 he8Var3 = new he8();
            tk8 tk8Var = new tk8(bf8Var, str);
            synchronized (he8Var3) {
                synchronized (he8Var3) {
                    he8Var3.b.add(tk8Var);
                }
                this.e = he8Var3;
                cb8VarA = cb8.a();
                synchronized (cb8VarA) {
                    List list = cb8VarA.a;
                }
                it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        e83.s();
                        throw null;
                    }
                }
            }
            he8Var3.b();
            this.e = he8Var3;
            cb8VarA = cb8.a();
            synchronized (cb8VarA) {
                List list2 = cb8VarA.a;
                it = list2.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        e83.s();
                        throw null;
                    }
                }
            }
        } catch (URISyntaxException e) {
            e83.r(e);
            throw null;
        }
    }
}
