package defpackage;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ki8 extends ce8 {
    public static final Logger r = Logger.getLogger(ki8.class.getName());
    public static final Set s = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
    public static final boolean t;
    public static final boolean u;
    public static final boolean v;
    public static String w;
    public final bm8 b;
    public final Random c = new Random();
    public final AtomicReference d = new AtomicReference();
    public final String e;
    public final String f;
    public final int g;
    public final hl8 h;
    public final long i;
    public final we8 j;
    public final hn8 k;
    public final lv8 l;
    public boolean m;
    public boolean n;
    public Executor o;
    public boolean p;
    public fn8 q;

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        t = Boolean.parseBoolean(property);
        u = Boolean.parseBoolean(property2);
        v = Boolean.parseBoolean(property3);
        try {
            try {
                try {
                    if (Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, ki8.class.getClassLoader()).asSubclass(ji8.class).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e);
                }
            } catch (Exception e2) {
                r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e2);
            }
        } catch (ClassCastException e3) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e3);
        } catch (ClassNotFoundException e4) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e4);
        }
    }

    public ki8(String str, g84 g84Var, tn8 tn8Var, lv8 lv8Var, boolean z) {
        long nanos;
        c89.n(g84Var, "args");
        c89.n(str, "name");
        URI uriCreate = URI.create("//".concat(str));
        c89.h(str, "Invalid DNS name: %s", uriCreate.getHost() != null);
        String authority = uriCreate.getAuthority();
        if (authority == null) {
            b66.d(d89.j("nameUri (%s) doesn't have an authority", uriCreate));
            throw null;
        }
        this.e = authority;
        this.f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.g = g84Var.b;
        } else {
            this.g = uriCreate.getPort();
        }
        this.b = (bm8) g84Var.c;
        Executor executor = (Executor) g84Var.h;
        if (executor != null) {
            this.h = new ji1(executor);
        } else {
            this.h = new th7(14, tn8Var);
        }
        if (z) {
            nanos = 30000000000L;
        } else {
            String property = System.getProperty("networkaddress.cache.ttl");
            nanos = 30;
            if (property != null) {
                try {
                    nanos = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    r.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            if (nanos > 0) {
                nanos = TimeUnit.SECONDS.toNanos(nanos);
            }
        }
        this.i = nanos;
        this.l = lv8Var;
        this.j = (we8) g84Var.d;
        this.k = (hn8) g84Var.e;
    }

    @Override // defpackage.ce8
    public final String a() {
        return this.e;
    }

    @Override // defpackage.ce8
    public final void b(yd8 yd8Var) {
        c89.k("already started", this.q == null);
        this.o = (Executor) this.h.zza();
        this.q = (fn8) yd8Var;
        g();
    }

    @Override // defpackage.ce8
    public final void c() {
        if (this.n) {
            return;
        }
        this.n = true;
        Executor executor = this.o;
        if (executor != null) {
            this.h.b(executor);
            this.o = null;
        }
    }

    @Override // defpackage.ce8
    public final void d() {
        c89.k("not started", this.q != null);
        g();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01ea A[Catch: RuntimeException -> 0x01ce, TryCatch #1 {RuntimeException -> 0x01ce, blocks: (B:93:0x01c0, B:99:0x01d2, B:101:0x01da, B:103:0x01e0, B:104:0x01e4, B:106:0x01ea, B:108:0x01f6, B:114:0x0204, B:115:0x0213), top: B:136:0x01c0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x0274  */
    /* JADX WARN: Code duplicated, block: B:156:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[LOOP:6: B:104:0x01e4->B:164:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af A[Catch: RuntimeException -> 0x0177, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0177, blocks: (B:68:0x0153, B:69:0x015b, B:71:0x0161, B:74:0x017c, B:76:0x0184, B:78:0x018a, B:79:0x018e, B:81:0x0194, B:85:0x01a7, B:87:0x01af), top: B:134:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cb A[PHI: r16
      0x01cb: PHI (r16v10 java.util.Map) = (r16v9 java.util.Map), (r5v5 java.util.Map) binds: [B:162:0x01cb, B:94:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x01d0  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ae8 e() {
        wd8 wd8Var;
        Double dI;
        List listG;
        Map mapH;
        Iterator it;
        int iIntValue;
        boolean z;
        String str = this.f;
        zd8 zd8Var = new zd8();
        wd8 wd8Var2 = 0;
        Map map = null;
        try {
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
            ArrayList arrayList = new ArrayList(listUnmodifiableList.size());
            Iterator it2 = listUnmodifiableList.iterator();
            while (it2.hasNext()) {
                arrayList.add(new rb8(Collections.singletonList(new InetSocketAddress((InetAddress) it2.next(), this.g)), fa8.b));
            }
            zd8Var.a = new se8(null, Collections.unmodifiableList(arrayList));
        } catch (Exception e) {
            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "doResolve", "Address resolution failure", (Throwable) e);
            zd8Var.a = se8.a(pe8.n.e("Unable to resolve host ".concat(String.valueOf(str))).d(e));
        }
        if (v) {
            List<String> list = Collections.EMPTY_LIST;
            if (t) {
                if ("localhost".equalsIgnoreCase(str)) {
                    if (u) {
                        if (this.d.get() != null) {
                            e83.s();
                            return null;
                        }
                    }
                } else if (!str.contains(":")) {
                    boolean z2 = true;
                    int i = 0;
                    while (i < str.length()) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt != '.') {
                            z2 = (z2 ? 1 : 0) & (cCharAt >= '0' && cCharAt <= '9');
                        }
                        i++;
                        z2 = z2;
                    }
                    if (!z2) {
                        if (this.d.get() != null) {
                            e83.s();
                            return null;
                        }
                    }
                }
            }
            if (list.isEmpty()) {
                r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", new Object[]{str});
            } else {
                Random random = this.c;
                if (w == null) {
                    try {
                        w = InetAddress.getLocalHost().getHostName();
                    } catch (UnknownHostException e2) {
                        e83.r(e2);
                        return null;
                    }
                }
                String str2 = w;
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str3 : list) {
                        if (str3.startsWith("grpc_config=")) {
                            Object objA = vj8.a(str3.substring(12));
                            if (!(objA instanceof List)) {
                                throw new ClassCastException("wrong type ".concat(String.valueOf(objA)));
                            }
                            List list2 = (List) objA;
                            s69.n(list2);
                            arrayList2.addAll(list2);
                        } else {
                            r.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str3});
                        }
                    }
                    int size = arrayList2.size();
                    Map map2 = null;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            map = map;
                            break;
                        }
                        Object obj = arrayList2.get(i2);
                        i2++;
                        Map map3 = (Map) obj;
                        try {
                            for (Map.Entry entry : map3.entrySet()) {
                                i89.c(entry, "Bad key: %s", s.contains(entry.getKey()));
                            }
                            List listG2 = s69.g("clientLanguage", map3);
                            if (listG2 == null || listG2.isEmpty()) {
                                dI = s69.i("percentage", map3);
                                if (dI != null) {
                                    iIntValue = dI.intValue();
                                    if (iIntValue >= 0 || iIntValue > 100) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    try {
                                        i89.c(dI, "Bad percentage: %s", z);
                                        if (random.nextInt(100) >= iIntValue) {
                                            map2 = map;
                                        }
                                    } catch (RuntimeException e3) {
                                        e = e3;
                                        wd8Var = new wd8(pe8.g.e("failed to pick service config choice").d(e));
                                    }
                                } else {
                                    map = map;
                                }
                                listG = s69.g("clientHostname", map3);
                                if (listG != null && !listG.isEmpty()) {
                                    it = listG.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            map2 = map;
                                        } else if (((String) it.next()).equals(str2)) {
                                        }
                                    }
                                }
                                mapH = s69.h("serviceConfig", map3);
                                if (mapH != null) {
                                    throw new ii1(String.format("key '%s' missing in '%s'", map3, "serviceConfig"));
                                }
                                map2 = mapH;
                            } else {
                                Iterator it3 = listG2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        map2 = map;
                                        map = map2;
                                    } else if ("java".equalsIgnoreCase((String) it3.next())) {
                                        dI = s69.i("percentage", map3);
                                        if (dI != null) {
                                            iIntValue = dI.intValue();
                                            if (iIntValue >= 0) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            i89.c(dI, "Bad percentage: %s", z);
                                            if (random.nextInt(100) >= iIntValue) {
                                                map2 = map;
                                            }
                                        } else {
                                            map = map;
                                        }
                                        listG = s69.g("clientHostname", map3);
                                        if (listG != null) {
                                            it = listG.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    map2 = map;
                                                } else if (((String) it.next()).equals(str2)) {
                                                }
                                            }
                                        }
                                        mapH = s69.h("serviceConfig", map3);
                                        if (mapH != null) {
                                            throw new ii1(String.format("key '%s' missing in '%s'", map3, "serviceConfig"));
                                        }
                                        map2 = mapH;
                                    }
                                }
                            }
                            if (map2 != null) {
                                break;
                            }
                            map = map;
                        } catch (RuntimeException e4) {
                            e = e4;
                            map = map;
                        }
                    }
                    wd8Var = map2 == null ? map : new wd8(map2);
                } catch (IOException | RuntimeException e5) {
                    map = null;
                    wd8Var = new wd8(pe8.g.e("failed to parse TXT records").d(e5));
                }
                if (wd8Var != 0) {
                    pe8 pe8Var = wd8Var.a;
                    wd8Var2 = pe8Var != null ? new wd8(pe8Var) : this.k.a((Map) wd8Var.b);
                } else {
                    wd8Var2 = map;
                }
            }
            zd8Var.c = wd8Var2;
        }
        return zd8Var.a();
    }

    public final rb8 f() throws IOException {
        URL url;
        xb8 xb8Var;
        InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved(this.f, this.g);
        bm8 bm8Var = this.b;
        bm8Var.getClass();
        if (inetSocketAddressCreateUnresolved == null) {
            xb8Var = null;
        } else {
            Logger logger = bm8.b;
            try {
                URI uri = new URI("https", null, inetSocketAddressCreateUnresolved.getHostString(), inetSocketAddressCreateUnresolved.getPort(), null, null, null);
                bm8Var.a.getClass();
                ProxySelector proxySelector = ProxySelector.getDefault();
                if (proxySelector == null) {
                    logger.logp(Level.FINE, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "proxy selector is null, so continuing without proxy lookup");
                } else {
                    try {
                        List<Proxy> listSelect = proxySelector.select(uri);
                        if (listSelect == null || listSelect.isEmpty()) {
                            String name = proxySelector.getClass().getName();
                            int length = name.length();
                            String str = listSelect == null ? "null" : "an empty list";
                            StringBuilder sb = new StringBuilder(str.length() + length + 24 + 64);
                            hi0.w(sb, "ProxySelector ", name, " returned ", str);
                            sb.append(", which violates the java.net.ProxySelector#select(URI) contract");
                            throw new IOException(sb.toString());
                        }
                        if (listSelect.size() > 1) {
                            logger.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "More than 1 proxy detected, gRPC will select the first one");
                        }
                        Proxy proxy = listSelect.get(0);
                        if (proxy.type() != Proxy.Type.DIRECT) {
                            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                            String hostString = inetSocketAddress.getHostString();
                            InetAddress address = inetSocketAddress.getAddress();
                            int port = inetSocketAddress.getPort();
                            try {
                                url = new URL("https", hostString, port, "");
                            } catch (MalformedURLException unused) {
                                bm8.b.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl$1", "requestPasswordAuthentication", "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", hostString});
                                url = null;
                            }
                            PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostString, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                            if (inetSocketAddress.isUnresolved()) {
                                inetSocketAddress = new InetSocketAddress(InetAddress.getByName(inetSocketAddress.getHostName()), inetSocketAddress.getPort());
                            }
                            int i = xb8.Z;
                            wb8 wb8Var = new wb8(0);
                            wb8Var.b = inetSocketAddressCreateUnresolved;
                            wb8Var.a = inetSocketAddress;
                            if (passwordAuthenticationRequestPasswordAuthentication == null) {
                                xb8Var = new xb8(wb8Var.a, wb8Var.b, wb8Var.c, wb8Var.d, wb8Var.e);
                            } else {
                                wb8Var.d = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                                wb8Var.e = passwordAuthenticationRequestPasswordAuthentication.getPassword() == null ? null : new String(passwordAuthenticationRequestPasswordAuthentication.getPassword());
                                xb8Var = new xb8(wb8Var.a, wb8Var.b, wb8Var.c, wb8Var.d, wb8Var.e);
                            }
                        }
                    } catch (IllegalArgumentException e) {
                        throw new IOException("Failed when selecting a proxy", e);
                    }
                }
            } catch (URISyntaxException e2) {
                bm8.b.logp(Level.WARNING, "io.grpc.internal.ProxyDetectorImpl", "detectProxy", "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e2);
            }
            xb8Var = null;
        }
        if (xb8Var != null) {
            return new rb8(Collections.singletonList(xb8Var), fa8.b);
        }
        return null;
    }

    public final void g() {
        if (this.p || this.n) {
            return;
        }
        if (this.m) {
            long j = this.i;
            if (j != 0) {
                if (j <= 0) {
                    return;
                }
                lv8 lv8Var = this.l;
                if ((lv8Var.a ? System.nanoTime() - lv8Var.b : 0L) <= j) {
                    return;
                }
            }
        }
        this.p = true;
        this.o.execute(new ca3(this, this.q));
    }
}
