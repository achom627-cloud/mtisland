package defpackage;

import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ds extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds(Object obj, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.b0 = obj;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.b0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ds dsVar = new ds((es) obj4, (rp1) obj3, 0);
                dsVar.a0 = (Map) obj;
                dsVar.Z = zBooleanValue;
                return dsVar.x(mm7Var);
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ds dsVar2 = new ds((xj4) obj4, (rp1) obj3, 1);
                dsVar2.Z = zBooleanValue2;
                dsVar2.a0 = (Set) obj2;
                return dsVar2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object g66Var;
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                Map map = (Map) this.a0;
                boolean z = this.Z;
                fy9.e(obj);
                if (!z) {
                    return lr2.U;
                }
                es esVar = (es) obj2;
                if (Build.VERSION.SDK_INT < 33) {
                    return map;
                }
                PackageManager packageManager = esVar.a.getPackageManager();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        String[] strArr = packageManager.getPackageInfo((String) entry.getKey(), 4096).requestedPermissions;
                        boolean z2 = false;
                        if (strArr != null && bt.g(strArr, "android.permission.POST_NOTIFICATIONS")) {
                            z2 = true;
                        }
                        g66Var = Boolean.valueOf(z2);
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (g66Var instanceof g66) {
                        g66Var = obj3;
                    }
                    if (((Boolean) g66Var).booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return linkedHashMap;
            default:
                boolean z3 = this.Z;
                Set set = (Set) this.a0;
                fy9.e(obj);
                return new oq(z3, set, new p(1, (xj4) obj2, xj4.class, "hideHint", "hideHint(Lcom/pryshedko/mtisland/ui/composables/app/composables/quidemessage/AppHint;)V", 0, 0, 5));
        }
    }
}
