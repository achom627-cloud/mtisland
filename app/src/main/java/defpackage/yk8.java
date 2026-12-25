package defpackage;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yk8 {
    public static final ha8 g = new ha8("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", null, 0);
    public final Long a;
    public final Boolean b;
    public final Integer c;
    public final Integer d;
    public final en8 e;
    public final ej8 f;

    public yk8(Map map, boolean z) {
        long j;
        boolean z2;
        en8 en8Var;
        ej8 ej8Var;
        this.a = s69.l("timeout", map);
        this.b = s69.m("waitForReady", map);
        Integer numJ = s69.j("maxResponseMessageBytes", map);
        this.c = numJ;
        if (numJ != null) {
            c89.h(numJ, "maxInboundMessageSize %s exceeds bounds", numJ.intValue() >= 0);
        }
        Integer numJ2 = s69.j("maxRequestMessageBytes", map);
        this.d = numJ2;
        if (numJ2 != null) {
            c89.h(numJ2, "maxOutboundMessageSize %s exceeds bounds", numJ2.intValue() >= 0);
        }
        Map mapH = z ? s69.h("retryPolicy", map) : null;
        if (mapH == null) {
            j = 0;
            en8Var = null;
            z2 = true;
        } else {
            Integer numJ3 = s69.j("maxAttempts", mapH);
            c89.n(numJ3, "maxAttempts cannot be empty");
            int iIntValue = numJ3.intValue();
            c89.f(iIntValue, "maxAttempts must be greater than 1: %s", iIntValue >= 2);
            int iMin = Math.min(iIntValue, 5);
            Long l = s69.l("initialBackoff", mapH);
            c89.n(l, "initialBackoff cannot be empty");
            long jLongValue = l.longValue();
            c89.g(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long l2 = s69.l("maxBackoff", mapH);
            c89.n(l2, "maxBackoff cannot be empty");
            long jLongValue2 = l2.longValue();
            j = 0;
            z2 = true;
            c89.g(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dI = s69.i("backoffMultiplier", mapH);
            c89.n(dI, "backoffMultiplier cannot be empty");
            double dDoubleValue = dI.doubleValue();
            c89.h(dI, "backoffMultiplier must be greater than 0: %s", dDoubleValue > 0.0d);
            Long l3 = s69.l("perAttemptRecvTimeout", mapH);
            c89.h(l3, "perAttemptRecvTimeout cannot be negative: %s", l3 == null || l3.longValue() >= 0);
            Set setA = qn8.a("retryableStatusCodes", mapH);
            i89.c("retryableStatusCodes", "%s is required in retry policy", setA != null);
            i89.c("retryableStatusCodes", "%s must not contain OK", !setA.contains(me8.W));
            c89.e("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", (l3 == null && setA.isEmpty()) ? false : true);
            en8Var = new en8(iMin, jLongValue, jLongValue2, dDoubleValue, l3, setA);
        }
        this.e = en8Var;
        Map mapH2 = z ? s69.h("hedgingPolicy", map) : null;
        if (mapH2 == null) {
            ej8Var = null;
        } else {
            Integer numJ4 = s69.j("maxAttempts", mapH2);
            c89.n(numJ4, "maxAttempts cannot be empty");
            int iIntValue2 = numJ4.intValue();
            c89.f(iIntValue2, "maxAttempts must be greater than 1: %s", iIntValue2 >= 2 ? z2 : false);
            int iMin2 = Math.min(iIntValue2, 5);
            Long l4 = s69.l("hedgingDelay", mapH2);
            c89.n(l4, "hedgingDelay cannot be empty");
            long jLongValue3 = l4.longValue();
            c89.g(jLongValue3 >= j ? z2 : false, "hedgingDelay must not be negative: %s", jLongValue3);
            Set setA2 = qn8.a("nonFatalStatusCodes", mapH2);
            if (setA2 == null) {
                setA2 = Collections.unmodifiableSet(EnumSet.noneOf(me8.class));
            } else {
                i89.c("nonFatalStatusCodes", "%s must not contain OK", !setA2.contains(me8.W));
            }
            ej8Var = new ej8(iMin2, jLongValue3, setA2);
        }
        this.f = ej8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yk8)) {
            return false;
        }
        yk8 yk8Var = (yk8) obj;
        return Objects.equals(this.a, yk8Var.a) && Objects.equals(this.b, yk8Var.b) && Objects.equals(this.c, yk8Var.c) && Objects.equals(this.d, yk8Var.d) && Objects.equals(this.e, yk8Var.e) && Objects.equals(this.f, yk8Var.f);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.a, "timeoutNanos");
        j30VarC.i(this.b, "waitForReady");
        j30VarC.i(this.c, "maxInboundMessageSize");
        j30VarC.i(this.d, "maxOutboundMessageSize");
        j30VarC.i(this.e, "retryPolicy");
        j30VarC.i(this.f, "hedgingPolicy");
        return j30VarC.toString();
    }
}
