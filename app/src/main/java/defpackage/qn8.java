package defpackage;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qn8 {
    private qn8() {
    }

    public static Set a(String str, Map map) {
        me8 me8Var;
        List listF = s69.f(str, map);
        if (listF == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(me8.class);
        for (Object obj : listF) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int iIntValue = d.intValue();
                i89.c(obj, "Status code %s is not integral", ((double) iIntValue) == d.doubleValue());
                me8Var = pe8.a(iIntValue).a;
                i89.c(obj, "Status code %s is not valid", me8Var.U == d.intValue());
            } else {
                if (!(obj instanceof String)) {
                    String strValueOf = String.valueOf(obj);
                    String strValueOf2 = String.valueOf(obj.getClass());
                    throw new ii1(hi0.m(new StringBuilder(strValueOf.length() + 65 + strValueOf2.length()), "Can not convert status code ", strValueOf, " to Status.Code, because its type is ", strValueOf2));
                }
                try {
                    me8 me8Var2 = me8.W;
                    me8Var = (me8) Enum.valueOf(me8.class, (String) obj);
                } catch (IllegalArgumentException e) {
                    String strValueOf3 = String.valueOf(obj);
                    throw new ii1(kq5.r(new StringBuilder(strValueOf3.length() + 25), "Status code ", strValueOf3, " is not valid"), e);
                }
            }
            enumSetNoneOf.add(me8Var);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}
