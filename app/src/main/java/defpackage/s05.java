package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s05 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;

    public /* synthetic */ s05(Context context, int i) {
        this.U = i;
        this.V = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) throws Throwable {
        Bundle bundle;
        Bundle[] bundleArr;
        Throwable th;
        int i = this.U;
        Context context = this.V;
        switch (i) {
            case 0:
                Bundle bundle2 = (Bundle) obj;
                q05 q05VarA = l29.a(context);
                if (bundle2 != null) {
                    bundle2.setClassLoader(q05VarA.a.getClassLoader());
                }
                b05 b05Var = q05VarA.b;
                LinkedHashMap linkedHashMap = b05Var.m;
                Throwable th2 = null;
                if (bundle2 == null) {
                    th = null;
                } else {
                    if (bundle2.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundle2.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            b0a.b("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    b05Var.d = bundle;
                    if (bundle2.containsKey("android-support-nav:controller:backStack")) {
                        ArrayList arrayListD = Build.VERSION.SDK_INT >= 34 ? f2.d(bundle2, "android-support-nav:controller:backStack", a7a.b(m26.a(Bundle.class))) : bundle2.getParcelableArrayList("android-support-nav:controller:backStack");
                        if (arrayListD == null) {
                            b0a.b("android-support-nav:controller:backStack");
                            throw null;
                        }
                        bundleArr = (Bundle[]) arrayListD.toArray(new Bundle[0]);
                    } else {
                        bundleArr = null;
                    }
                    b05Var.e = bundleArr;
                    linkedHashMap.clear();
                    if (bundle2.containsKey("android-support-nav:controller:backStackDestIds") && bundle2.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundle2.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            b0a.b("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            b0a.b("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            int i4 = i3 + 1;
                            Throwable th3 = th2;
                            b05Var.l.put(Integer.valueOf(intArray[i2]), !oz3.d(stringArrayList.get(i3), "") ? (String) stringArrayList.get(i3) : th3);
                            i2++;
                            th2 = th3;
                            i3 = i4;
                        }
                    }
                    th = th2;
                    if (bundle2.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundle2.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            b0a.b("android-support-nav:controller:backStackStates");
                            throw th;
                        }
                        int size = stringArrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            String str = stringArrayList2.get(i5);
                            i5++;
                            String str2 = str;
                            if (bundle2.containsKey("android-support-nav:controller:backStackStates:" + str2)) {
                                String strK = hi0.k("android-support-nav:controller:backStackStates:", str2);
                                ArrayList arrayListD2 = Build.VERSION.SDK_INT >= 34 ? f2.d(bundle2, strK, a7a.b(m26.a(Bundle.class))) : bundle2.getParcelableArrayList(strK);
                                if (arrayListD2 == null) {
                                    b0a.b(strK);
                                    throw th;
                                }
                                rs rsVar = new rs(arrayListD2.size());
                                int size2 = arrayListD2.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Object obj2 = arrayListD2.get(i6);
                                    i6++;
                                    rsVar.addLast(new xz4((Bundle) obj2));
                                }
                                linkedHashMap.put(str2, rsVar);
                            }
                        }
                    }
                }
                if (bundle2 != null) {
                    boolean z = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z || !bundle2.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z) : th;
                    q05VarA.e = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
                }
                return q05VarA;
            default:
                String str3 = (String) obj;
                str3.getClass();
                i07 i07Var = xq7.a;
                context.getClass();
                try {
                    String strD = io.b().d();
                    strD.getClass();
                    if (!strD.equals(str3)) {
                        io.l(lf4.a(str3));
                    }
                    break;
                } catch (Exception unused) {
                }
                return mm7.a;
        }
    }
}
