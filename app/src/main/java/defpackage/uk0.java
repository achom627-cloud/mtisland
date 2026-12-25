package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uk0 implements zy3 {
    public final Context a;
    public final av1 b;
    public final Object c;
    public Map d;

    public uk0(Context context, av1 av1Var, Set set) throws nv3 {
        context.getClass();
        this.a = context;
        av1Var.getClass();
        this.b = av1Var;
        this.c = new Object();
        this.d = lr2.U;
        try {
            a(df1.m0(set));
        } catch (yk0 e) {
            throw new nv3(e);
        }
    }

    @Override // defpackage.zy3
    public final void a(List list) throws yk0 {
        List<String> listM0;
        py2 ic1Var;
        synchronized (this.c) {
            Set setKeySet = this.d.keySet();
            setKeySet.getClass();
            Set setM0 = setKeySet instanceof Collection ? setKeySet : df1.m0(setKeySet);
            if (setM0.isEmpty()) {
                listM0 = df1.m0(list);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!setM0.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                listM0 = arrayList;
            }
        }
        if (!listM0.isEmpty() && cba.f("CXCP", 3)) {
            Log.d("CXCP", "Creating new surface combinations for: " + listM0);
        }
        av1 av1Var = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!listM0.isEmpty()) {
            try {
                for (String str : listM0) {
                    oh0 oh0VarA = av1Var.a();
                    ii0.a(str);
                    vi0 vi0VarB = oh0.b(oh0VarA, str);
                    CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                    key.getClass();
                    tj0 tj0Var = new tj0(vi0VarB, new n17((StreamConfigurationMap) ((if0) vi0VarB).c(key), new ne5(vi0VarB)));
                    Context context = this.a;
                    zr2 zr2Var = new zr2(str, tj0Var.a());
                    if (Build.VERSION.SDK_INT >= 35) {
                        cj0 cj0Var = (cj0) av1Var.a.c;
                        xi9.c(cj0Var);
                        ic1Var = new ic1(21, vi0VarB, cj0Var, tj0Var);
                    } else {
                        ic1Var = py2.j;
                    }
                    linkedHashMap.put(str, new u47(context, vi0VarB, zr2Var, ic1Var));
                }
            } catch (Exception e) {
                throw new yk0("Failed to build surface combinations", e);
            }
        }
        synchronized (this.c) {
            try {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (this.d.containsKey(str2)) {
                        Object obj2 = this.d.get(str2);
                        obj2.getClass();
                        linkedHashMap2.put(str2, obj2);
                    }
                }
                linkedHashMap2.putAll(linkedHashMap);
                this.d = linkedHashMap2;
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Committed new surface combination map. Total cameras: " + linkedHashMap2.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
