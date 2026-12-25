package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bo3 {
    public static final Set a = bt.K(new Character[]{'/', '?', '#', '@'});

    static {
        List list = wc4.b;
        d4a.b(qz8.l("HTTP/1.0", "HTTP/1.1"), new zl(8), new z4(10));
    }

    public static final void a(h91 h91Var, char c) {
        throw new cc1("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) h91Var), 4);
    }

    public static final int b(h91 h91Var, fy4 fy4Var) {
        int i = fy4Var.W;
        for (int i2 = fy4Var.V; i2 < i; i2++) {
            char cCharAt = h91Var.charAt(i2);
            if (cCharAt == ':' && i2 != fy4Var.V) {
                fy4Var.V = i2 + 1;
                return i2;
            }
            if (oz3.e(cCharAt, 32) <= 0 || r27.x("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i3 = fy4Var.V;
                if (cCharAt == ':') {
                    throw new cc1("Empty header names are not allowed as per RFC7230.", 4);
                }
                if (i2 == i3) {
                    throw new cc1("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.", 4);
                }
                a(h91Var, cCharAt);
                throw null;
            }
        }
        throw new cc1("No colon in HTTP header in " + h91Var.subSequence(fy4Var.V, fy4Var.W).toString() + " in builder: \n" + ((Object) h91Var), 4);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0092 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:12:0x002a, B:23:0x005f, B:25:0x006b, B:27:0x006f, B:31:0x007c, B:34:0x0088, B:37:0x0094, B:39:0x0099, B:55:0x00c1, B:19:0x0048, B:42:0x00a0, B:51:0x00b4, B:52:0x00b7, B:53:0x00b8, B:54:0x00bb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:60:0x00dc), top: B:64:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x0094 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:23:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.ob0 r12, defpackage.h91 r13, defpackage.fy4 r14, defpackage.sp1 r15) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo3.c(ob0, h91, fy4, sp1):java.lang.Object");
    }

    public static final void d(f91 f91Var) {
        if (r27.z(f91Var, ":")) {
            throw new cc1("Host header with ':' should contains port: " + ((Object) f91Var), 4);
        }
        for (int i = 0; i < f91Var.length(); i++) {
            Character chValueOf = Character.valueOf(f91Var.charAt(i));
            Set set = a;
            if (set.contains(chValueOf)) {
                throw new cc1("Host cannot contain any of the following symbols: " + set, 4);
            }
        }
    }
}
