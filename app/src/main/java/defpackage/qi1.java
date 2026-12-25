package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qi1 implements ib5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ qi1(ui1 ui1Var, int i) {
        this.a = i;
        this.b = ui1Var;
    }

    @Override // defpackage.ib5
    public final void a(ui1 ui1Var) {
        int i = this.a;
        ui1 ui1Var2 = this.b;
        switch (i) {
            case 0:
                ui1Var.getClass();
                Bundle bundleJ = ((e26) ui1Var2.X.W).j("android:support:activity-result");
                if (bundleJ != null) {
                    ti1 ti1Var = ui1Var2.c0;
                    LinkedHashMap linkedHashMap = ti1Var.b;
                    LinkedHashMap linkedHashMap2 = ti1Var.a;
                    Bundle bundle = ti1Var.g;
                    ArrayList<Integer> integerArrayList = bundleJ.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            ti1Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleJ.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            String str = stringArrayList.get(i2);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    qj7.e(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i2);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i2);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            ti1Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                g73 g73Var = (g73) ((vn) ui1Var2).p0.V;
                g73Var.Y.b(g73Var, g73Var, null);
                break;
        }
    }
}
