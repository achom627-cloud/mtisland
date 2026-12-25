package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gg4 {
    public static volatile int a;
    public static final oz4 b = new oz4(1);
    public static final oz4 c = new oz4(0);
    public static volatile oz4 d;
    public static final String[] e;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        e = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = gg4.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        oz4 oz4Var = null;
        if (property != null && !property.isEmpty()) {
            try {
                String str = "Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property";
                int i = j46.a;
                if (uq1.D(2) >= uq1.D(j46.b)) {
                    j46.b().println("SLF4J(I): ".concat(str));
                }
                oz4Var = (oz4) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                j46.a("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                j46.a("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e3);
            }
        }
        if (oz4Var != null) {
            arrayList.add(oz4Var);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(oz4.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: fg4
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(oz4.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((oz4) it.next());
            } catch (ServiceConfigurationError e4) {
                j46.b().println("SLF4J(E): ".concat("A service provider failed to instantiate:\n" + e4.getMessage()));
            }
        }
        return arrayList;
    }

    public static eg4 b(String str) {
        oz4 oz4Var;
        sp3 sp3Var;
        if (a == 0) {
            synchronized (gg4.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = a;
        if (i == 1) {
            oz4Var = b;
        } else {
            if (i == 2) {
                ev2.r("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
                return null;
            }
            if (i == 3) {
                oz4Var = d;
            } else {
                if (i != 4) {
                    ev2.r("Unreachable code");
                    return null;
                }
                oz4Var = c;
            }
        }
        switch (oz4Var.a) {
            case 0:
                sp3Var = (fa6) oz4Var.b;
                break;
            default:
                sp3Var = (t37) oz4Var.b;
                break;
        }
        return sp3Var.a(str);
    }

    public static final void c() {
        try {
            ArrayList arrayListA = a();
            g(arrayListA);
            if (arrayListA.isEmpty()) {
                a = 4;
                j46.c("No SLF4J providers were found.");
                j46.c("Defaulting to no-operation (NOP) logger implementation");
                j46.c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = gg4.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    j46.a("Error getting resources from path", e2);
                }
                f(linkedHashSet);
            } else {
                d = (oz4) arrayListA.get(0);
                d.getClass();
                d.getClass();
                a = 3;
                e(arrayListA);
            }
            d();
            if (a == 3) {
                try {
                    switch (d.a) {
                        case 0:
                            boolean z = false;
                            for (String str : e) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            j46.c("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(e).toString());
                            j46.c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    j46.a("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            a = 2;
            j46.a("Failed to instantiate SLF4J LoggerFactory", e3);
            throw new IllegalStateException("Unexpected initialization failure", e3);
        }
    }

    public static void d() {
        oz4 oz4Var = b;
        synchronized (oz4Var) {
            try {
                ((t37) oz4Var.b).U = true;
                t37 t37Var = (t37) oz4Var.b;
                t37Var.getClass();
                ArrayList arrayList = new ArrayList(((ConcurrentHashMap) t37Var.V).values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    s37 s37Var = (s37) obj;
                    s37Var.V = b(s37Var.U);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) ((t37) b.b).W;
        int size2 = linkedBlockingQueue.size();
        ArrayList arrayList2 = new ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueue.drainTo(arrayList2, 128) != 0) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                u37 u37Var = (u37) obj2;
                if (u37Var != null) {
                    s37 s37Var2 = u37Var.b;
                    String str = s37Var2.U;
                    if (s37Var2.V == null) {
                        ev2.r("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(s37Var2.V instanceof nz4)) {
                        if (!s37Var2.l()) {
                            j46.c(str);
                        } else if (s37Var2.h(u37Var.a) && s37Var2.l()) {
                            try {
                                s37Var2.X.invoke(s37Var2.V, u37Var);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i4 = i2 + 1;
                if (i2 == 0) {
                    if (u37Var.b.l()) {
                        j46.c("A number (" + size2 + ") of logging calls during the initialization phase have been intercepted and are");
                        j46.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        j46.c("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(u37Var.b.V instanceof nz4)) {
                        j46.c("The following set of substitute loggers may have been accessed");
                        j46.c("during the initialization phase. Logging calls during this");
                        j46.c("phase were not honored. However, subsequent logging calls to these");
                        j46.c("loggers will work as normally expected.");
                        j46.c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i2 = i4;
            }
            arrayList2.clear();
        }
        t37 t37Var2 = (t37) b.b;
        ((ConcurrentHashMap) t37Var2.V).clear();
        ((LinkedBlockingQueue) t37Var2.W).clear();
    }

    public static void e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            ev2.r("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            String str = "Actual provider is of type [" + arrayList.get(0) + "]";
            int i = j46.a;
            if (uq1.D(2) >= uq1.D(j46.b)) {
                j46.b().println("SLF4J(I): ".concat(str));
                return;
            }
            return;
        }
        String str2 = "Connected with provider of type [" + ((oz4) arrayList.get(0)).getClass().getName() + "]";
        int i2 = j46.a;
        if (uq1.D(1) >= uq1.D(j46.b)) {
            j46.b().println("SLF4J(D): ".concat(str2));
        }
    }

    public static void f(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        j46.c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            j46.c("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        j46.c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void g(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            j46.c("Class path contains multiple SLF4J providers.");
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j46.c("Found provider [" + ((oz4) obj) + "]");
            }
            j46.c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
