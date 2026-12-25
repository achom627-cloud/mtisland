package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zl2 implements yl2 {
    public final DynamicRangeProfiles a;

    public zl2(DynamicRangeProfiles dynamicRangeProfiles) {
        this.a = dynamicRangeProfiles;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return qr2.U;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            ul2 ul2Var = (ul2) wl2.a.get(Long.valueOf(jLongValue));
            if (ul2Var == null && cba.f("CXCP", 5)) {
                Log.w("CXCP", "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
            }
            if (ul2Var != null) {
                linkedHashSet.add(ul2Var);
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    @Override // defpackage.yl2
    public final Set a(ul2 ul2Var) {
        ul2Var.getClass();
        LinkedHashMap linkedHashMap = wl2.a;
        Long lA = wl2.a(ul2Var, this.a);
        if (lA == null) {
            e83.v(ul2Var, "DynamicRange is not supported: ");
            return null;
        }
        Set<Long> profileCaptureRequestConstraints = this.a.getProfileCaptureRequestConstraints(lA.longValue());
        profileCaptureRequestConstraints.getClass();
        return d(profileCaptureRequestConstraints);
    }

    @Override // defpackage.yl2
    public final DynamicRangeProfiles b() {
        return this.a;
    }

    @Override // defpackage.yl2
    public final Set c() {
        Set<Long> supportedProfiles = this.a.getSupportedProfiles();
        supportedProfiles.getClass();
        return d(supportedProfiles);
    }
}
