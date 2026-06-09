package kotlinx.coroutines.channels;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.emoji2.text.EmojiProcessor;
import androidx.startup.StartupException;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.ChannelResult;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ConflatedBufferedChannel extends BufferedChannel {
    public final BufferOverflow onBufferOverflow;

    public ConflatedBufferedChannel(int i, BufferOverflow bufferOverflow, Function1 function1) {
        super(i, function1);
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            if (!(i >= 1)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + Reflection.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead").toString());
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean isConflatedDropOldest() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object send(Object obj, Continuation continuation) throws Throwable {
        StartupException startupExceptionCallUndeliveredElementCatchingException;
        Object objM582trySendImplMj0NB7M = m582trySendImplMj0NB7M(obj, true);
        boolean z = objM582trySendImplMj0NB7M instanceof ChannelResult.Closed;
        if (!z) {
            return Unit.INSTANCE;
        }
        if (z) {
        }
        Function1 function1 = this.onUndeliveredElement;
        if (function1 == null || (startupExceptionCallUndeliveredElementCatchingException = Utf8.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
            throw getSendException();
        }
        UnsignedKt.addSuppressed(startupExceptionCallUndeliveredElementCatchingException, getSendException());
        throw startupExceptionCallUndeliveredElementCatchingException;
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo581trySendJP2dKIU(Object obj) {
        return m582trySendImplMj0NB7M(obj, false);
    }

    /* JADX INFO: renamed from: trySendImpl-Mj0NB7M, reason: not valid java name */
    public final Object m582trySendImplMj0NB7M(Object obj, boolean z) {
        ChannelSegment channelSegment;
        Function1 function1;
        StartupException startupExceptionCallUndeliveredElementCatchingException;
        BufferOverflow bufferOverflow = BufferOverflow.DROP_LATEST;
        Unit unit = Unit.INSTANCE;
        if (this.onBufferOverflow == bufferOverflow) {
            Object objMo581trySendJP2dKIU = super.mo581trySendJP2dKIU(obj);
            if ((!(objMo581trySendJP2dKIU instanceof ChannelResult.Failed)) || (objMo581trySendJP2dKIU instanceof ChannelResult.Closed)) {
                return objMo581trySendJP2dKIU;
            }
            if (!z || (function1 = this.onUndeliveredElement) == null || (startupExceptionCallUndeliveredElementCatchingException = Utf8.callUndeliveredElementCatchingException(function1, obj, null)) == null) {
                return unit;
            }
            throw startupExceptionCallUndeliveredElementCatchingException;
        }
        EmojiProcessor.EmojiProcessCallback emojiProcessCallback = BufferedChannelKt.BUFFERED;
        ChannelSegment channelSegment2 = (ChannelSegment) BufferedChannel.sendSegment$FU.get(this);
        while (true) {
            long andIncrement = BufferedChannel.sendersAndCloseStatus$FU.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zIsClosed = isClosed(andIncrement, false);
            int i = BufferedChannelKt.SEGMENT_SIZE;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (channelSegment2.id != j3) {
                ChannelSegment channelSegmentAccess$findSegmentSend = BufferedChannel.access$findSegmentSend(this, j3, channelSegment2);
                if (channelSegmentAccess$findSegmentSend != null) {
                    channelSegment = channelSegmentAccess$findSegmentSend;
                } else if (zIsClosed) {
                    return new ChannelResult.Closed(getSendException());
                }
            } else {
                channelSegment = channelSegment2;
            }
            int iAccess$updateCellSend = BufferedChannel.access$updateCellSend(this, channelSegment, i2, obj, j, emojiProcessCallback, zIsClosed);
            if (iAccess$updateCellSend == 0) {
                channelSegment.cleanPrev();
                return unit;
            }
            if (iAccess$updateCellSend == 1) {
                return unit;
            }
            if (iAccess$updateCellSend == 2) {
                if (zIsClosed) {
                    channelSegment.onSlotCleaned();
                    return new ChannelResult.Closed(getSendException());
                }
                Waiter waiter = emojiProcessCallback instanceof Waiter ? (Waiter) emojiProcessCallback : null;
                if (waiter != null) {
                    waiter.invokeOnCancellation(channelSegment, i2 + i);
                }
                dropFirstElementUntilTheSpecifiedCellIsInTheBuffer((channelSegment.id * j2) + ((long) i2));
                return unit;
            }
            if (iAccess$updateCellSend == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iAccess$updateCellSend == 4) {
                if (j < getReceiversCounter$kotlinx_coroutines_core()) {
                    channelSegment.cleanPrev();
                }
                return new ChannelResult.Closed(getSendException());
            }
            if (iAccess$updateCellSend == 5) {
                channelSegment.cleanPrev();
            }
            channelSegment2 = channelSegment;
        }
    }
}
