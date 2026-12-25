package defpackage;

import com.pryshedko.mtisland.notes.voice.VoiceNoteService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jv7 extends e67 implements n93 {
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ long b0;
    public final /* synthetic */ VoiceNoteService c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv7(long j, VoiceNoteService voiceNoteService, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = j;
        this.c0 = voiceNoteService;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((jv7) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        jv7 jv7Var = new jv7(this.b0, this.c0, rp1Var);
        jv7Var.a0 = obj;
        return jv7Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:19:0x004a, B:21:0x004e, B:25:0x0056), top: B:44:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0045 -> B:6:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.a0
            gr1 r0 = (defpackage.gr1) r0
            hr1 r1 = defpackage.hr1.U
            int r2 = r12.Z
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L1c
            if (r2 != r5) goto L16
            int r2 = r12.Y
            defpackage.fy9.e(r13)
        L14:
            r13 = r2
            goto L48
        L16:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r12)
            return r3
        L1c:
            defpackage.fy9.e(r13)
            r13 = r4
        L20:
            boolean r2 = defpackage.l69.f(r0)
            if (r2 == 0) goto Lc1
            int r2 = r13 + 1
            long r6 = r12.b0
            long r8 = (long) r2
            r10 = 80
            long r8 = r8 * r10
            long r8 = r8 + r6
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r8 = r8 - r6
            r6 = 0
            int r13 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r13 >= 0) goto L3b
            r8 = r6
        L3b:
            r12.a0 = r0
            r12.Y = r2
            r12.Z = r5
            java.lang.Object r13 = defpackage.u99.b(r8, r12)
            if (r13 != r1) goto L14
            return r1
        L48:
            com.pryshedko.mtisland.notes.voice.VoiceNoteService r2 = r12.c0
            android.media.MediaRecorder r2 = r2.Z     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L55
            int r2 = r2.getMaxAmplitude()     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r2 = move-exception
            goto L5c
        L55:
            r2 = r4
        L56:
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L53
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L53
            goto L61
        L5c:
            g66 r6 = new g66
            r6.<init>(r2)
        L61:
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r4)
            boolean r7 = r6 instanceof defpackage.g66
            if (r7 == 0) goto L6b
            r6 = r2
        L6b:
            java.lang.Number r6 = (java.lang.Number) r6
            int r2 = r6.intValue()
            float r2 = (float) r2
            r6 = 1191181824(0x46fffe00, float:32767.0)
            float r2 = r2 / r6
            double r6 = (double) r2
            double r6 = java.lang.Math.sqrt(r6)
            float r2 = (float) r6
            r6 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            float r2 = defpackage.xu9.b(r2, r6, r7)
            com.pryshedko.mtisland.notes.voice.VoiceNoteService r6 = r12.c0
            java.util.ArrayList r7 = r6.c0
            monitor-enter(r7)
            java.util.ArrayList r6 = r6.c0     // Catch: java.lang.Throwable -> Lbe
            java.lang.Float r8 = new java.lang.Float     // Catch: java.lang.Throwable -> Lbe
            r8.<init>(r2)     // Catch: java.lang.Throwable -> Lbe
            r6.add(r8)     // Catch: java.lang.Throwable -> Lbe
            monitor-exit(r7)
            tz6 r6 = com.pryshedko.mtisland.notes.voice.VoiceNoteService.d0
            java.lang.Object r7 = r6.getValue()
            lv7 r7 = (defpackage.lv7) r7
            if (r7 != 0) goto L9e
            goto Lc1
        L9e:
            java.util.List r8 = r7.b
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r2)
            java.util.ArrayList r2 = defpackage.df1.V(r8, r9)
            r8 = 48
            java.util.List r2 = defpackage.df1.i0(r8, r2)
            long r7 = r7.a
            lv7 r9 = new lv7
            r9.<init>(r7, r2, r13)
            r6.getClass()
            r6.l(r3, r9)
            goto L20
        Lbe:
            r12 = move-exception
            monitor-exit(r7)
            throw r12
        Lc1:
            mm7 r12 = defpackage.mm7.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.x(java.lang.Object):java.lang.Object");
    }
}
