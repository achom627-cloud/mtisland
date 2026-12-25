package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d48 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ky6 V;

    public /* synthetic */ d48(ky6 ky6Var, int i) {
        this.U = i;
        this.V = ky6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        URI uri;
        i58 i58Var;
        String str;
        ze8 ze8VarC;
        String str2;
        int i = 0;
        switch (this.U) {
            case 0:
                ky6 ky6Var = this.V;
                bf8 bf8Var = new bf8(new Intent("grpc.io.action.BIND").setComponent(new ComponentName("com.google.android.tts", "com.google.android.libraries.speech.transcription.recognition.grpc.GoogleAsrService")), null);
                Context context = ky6Var.W;
                ef8 ef8Var = new ef8(bf8Var, context, new ff8());
                int i2 = xw8.a0;
                cy8 cy8Var = new cy8("com.google.android.tts");
                jt4 jt4Var = ky6Var.X;
                v49 v49Var = new v49(new qe(context, false), context.getPackageManager(), cy8Var, jt4Var);
                rf8 rf8Var = ef8Var.b;
                rf8Var.e = v49Var;
                rf8Var.f = Build.VERSION.SDK_INT >= 34 ? new df8(4609) : new df8(4097);
                rf8Var.g = gf8.a;
                vk8 vk8Var = ef8Var.a;
                vk8Var.getClass();
                vk8Var.b = new ji1(jt4Var);
                rf8 rf8Var2 = ef8Var.b;
                vk8 vk8Var2 = ef8Var.a;
                th7 th7Var = vk8Var2.c;
                rf8Var2.getClass();
                c89.n(th7Var, "offloadExecutorPool");
                rf8Var2.b = th7Var;
                ud8 ud8Var = ox9.a;
                Context context2 = rf8Var2.a;
                if (vk8Var2.h == null) {
                    vk8Var2.h = new IdentityHashMap();
                }
                IdentityHashMap identityHashMap = vk8Var2.h;
                c89.n(context2, "value");
                identityHashMap.put(ud8Var, context2);
                rf8 rf8Var3 = vk8Var2.n;
                rf8Var3.getClass();
                sf8 sf8Var = new sf8(rf8Var3);
                boolean z = sb8.a;
                String str3 = vk8Var2.g;
                he8 he8Var = vk8Var2.e;
                if (!z) {
                    String string = "";
                    StringBuilder sb = new StringBuilder();
                    try {
                        uri = new URI(str3);
                    } catch (URISyntaxException e) {
                        sb.append(e.getMessage());
                        uri = null;
                    }
                    de8 de8VarA = uri != null ? he8Var.a(uri.getScheme()) : null;
                    if (de8VarA == null && !vk8.u.matcher(str3).matches()) {
                        synchronized (he8Var) {
                            str = he8Var.a;
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1);
                            sb2.append('/');
                            sb2.append(str3);
                            URI uri2 = new URI(str, "", sb2.toString(), null);
                            de8VarA = he8Var.a(uri2.getScheme());
                            uri = uri2;
                        } catch (URISyntaxException e2) {
                            throw new IllegalArgumentException(e2);
                        }
                    }
                    if (de8VarA == null) {
                        if (sb.length() > 0) {
                            String string2 = sb.toString();
                            StringBuilder sb3 = new StringBuilder(string2.length() + 3);
                            sb3.append(" (");
                            sb3.append(string2);
                            sb3.append(')');
                            string = sb3.toString();
                        }
                        throw new IllegalArgumentException(kq5.o("Could not find a NameResolverProvider for ", str3, string));
                    }
                    i58Var = new i58(new zn8(uri), de8VarA);
                    break;
                } else {
                    String string3 = "";
                    StringBuilder sb4 = new StringBuilder();
                    try {
                        try {
                            ze8VarC = ze8.a(str3);
                        } catch (IllegalArgumentException e3) {
                            throw new URISyntaxException(str3, e3.getMessage());
                        }
                    } catch (URISyntaxException e4) {
                        sb4.append(e4.getMessage());
                        ze8VarC = null;
                    }
                    de8 de8VarA2 = ze8VarC != null ? he8Var.a(ze8VarC.a) : null;
                    if (de8VarA2 == null && !vk8.u.matcher(str3).matches()) {
                        synchronized (he8Var) {
                            str2 = he8Var.a;
                        }
                        BitSet bitSet = ze8.h;
                        ye8 ye8Var = new ye8(0);
                        Locale locale = Locale.ROOT;
                        ye8Var.a(str2.toLowerCase(locale));
                        ye8Var.f = ze8.b("".toLowerCase(locale), ze8.l);
                        ye8Var.b = ze8.b("/".concat(String.valueOf(str3)), ze8.o);
                        ze8VarC = ye8Var.c();
                        de8VarA2 = he8Var.a(ze8VarC.a);
                    }
                    if (de8VarA2 == null) {
                        if (sb4.length() > 0) {
                            String string4 = sb4.toString();
                            StringBuilder sb5 = new StringBuilder(string4.length() + 3);
                            sb5.append(" (");
                            sb5.append(string4);
                            sb5.append(')');
                            string3 = sb5.toString();
                        }
                        throw new IllegalArgumentException(kq5.o("Could not find a NameResolverProvider for ", str3, string3));
                    }
                    i58Var = new i58(new yn8(ze8VarC), de8VarA2);
                    break;
                }
                Set setSingleton = Collections.singleton(bf8.class);
                if (setSingleton != null && !setSingleton.containsAll(((de8) i58Var.V).e())) {
                    throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", ((de8) i58Var.V).c(), (ao8) i58Var.U));
                }
                ao8 ao8Var = (ao8) i58Var.U;
                de8 de8Var = (de8) i58Var.V;
                mi8 mi8Var = new mi8();
                th7 th7Var2 = new th7(14, dj8.l);
                yi8 yi8Var = dj8.n;
                ao8Var.toString();
                ArrayList arrayList = vk8Var2.d;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        e83.s();
                        return null;
                    }
                    arrayList2.add(null);
                }
                synchronized (cb8.a()) {
                }
                Method method = vk8.v;
                if (method != null) {
                    try {
                        Boolean bool = Boolean.TRUE;
                        if (method.invoke(null, bool, bool, Boolean.FALSE, bool) != null) {
                            throw new ClassCastException();
                        }
                    } catch (IllegalAccessException e5) {
                        vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e5);
                    } catch (InvocationTargetException e6) {
                        vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e6);
                    }
                }
                try {
                    if (yg8.class.getDeclaredMethod("getClientInterceptor", null).invoke(null, null) != null) {
                        throw new ClassCastException();
                    }
                } catch (ClassNotFoundException e7) {
                    vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e7);
                } catch (IllegalAccessException e8) {
                    vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e8);
                } catch (NoSuchMethodException e9) {
                    vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e9);
                } catch (InvocationTargetException e10) {
                    vk8.o.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e10);
                }
                return new xk8(new rk8(vk8Var2, sf8Var, ao8Var, de8Var, mi8Var, th7Var2, yi8Var, arrayList2, xn8.a));
            case 1:
                long longVersionCode = -1;
                try {
                    PackageInfo packageInfo = this.V.W.getPackageManager().getPackageInfo("com.google.android.tts", 0);
                    if (packageInfo != null) {
                        longVersionCode = packageInfo.getLongVersionCode();
                    }
                    break;
                } catch (Exception e11) {
                    Log.e("SpeechRecognizer", "Failed to check SBG version code", e11);
                }
                return new Long(longVersionCode);
            default:
                this.V.d0 = new nf6(1, 2, null);
                return mm7.a;
        }
    }
}
