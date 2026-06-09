package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractSharedFlow {
    public SubscriptionCountStateFlow _subscriptionCount;
    public int nCollectors;
    public int nextIndex;
    public AbstractSharedFlowSlot[] slots;

    public final AbstractSharedFlowSlot allocateSlot() {
        AbstractSharedFlowSlot abstractSharedFlowSlotCreateSlot;
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            AbstractSharedFlowSlot[] abstractSharedFlowSlotArrCreateSlotArray = this.slots;
            if (abstractSharedFlowSlotArrCreateSlotArray == null) {
                abstractSharedFlowSlotArrCreateSlotArray = createSlotArray();
                this.slots = abstractSharedFlowSlotArrCreateSlotArray;
            } else if (this.nCollectors >= abstractSharedFlowSlotArrCreateSlotArray.length) {
                Object[] objArrCopyOf = Arrays.copyOf(abstractSharedFlowSlotArrCreateSlotArray, abstractSharedFlowSlotArrCreateSlotArray.length * 2);
                this.slots = (AbstractSharedFlowSlot[]) objArrCopyOf;
                abstractSharedFlowSlotArrCreateSlotArray = (AbstractSharedFlowSlot[]) objArrCopyOf;
            }
            int i = this.nextIndex;
            do {
                abstractSharedFlowSlotCreateSlot = abstractSharedFlowSlotArrCreateSlotArray[i];
                if (abstractSharedFlowSlotCreateSlot == null) {
                    abstractSharedFlowSlotCreateSlot = createSlot();
                    abstractSharedFlowSlotArrCreateSlotArray[i] = abstractSharedFlowSlotCreateSlot;
                }
                i++;
                if (i >= abstractSharedFlowSlotArrCreateSlotArray.length) {
                    i = 0;
                }
            } while (!abstractSharedFlowSlotCreateSlot.allocateLocked(this));
            this.nextIndex = i;
            this.nCollectors++;
            subscriptionCountStateFlow = this._subscriptionCount;
        }
        if (subscriptionCountStateFlow != null) {
            synchronized (subscriptionCountStateFlow) {
                subscriptionCountStateFlow.tryEmit(Integer.valueOf(((Number) subscriptionCountStateFlow.buffer[((int) ((subscriptionCountStateFlow.replayIndex + ((long) ((int) ((subscriptionCountStateFlow.getHead() + ((long) subscriptionCountStateFlow.bufferSize)) - subscriptionCountStateFlow.replayIndex)))) - 1)) & (r1.length - 1)]).intValue() + 1));
            }
        }
        return abstractSharedFlowSlotCreateSlot;
    }

    public abstract AbstractSharedFlowSlot createSlot();

    public abstract AbstractSharedFlowSlot[] createSlotArray();

    public final void freeSlot(AbstractSharedFlowSlot abstractSharedFlowSlot) {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        int i;
        Continuation[] continuationArrFreeLocked;
        synchronized (this) {
            int i2 = this.nCollectors - 1;
            this.nCollectors = i2;
            subscriptionCountStateFlow = this._subscriptionCount;
            if (i2 == 0) {
                this.nextIndex = 0;
            }
            continuationArrFreeLocked = abstractSharedFlowSlot.freeLocked(this);
        }
        for (Continuation continuation : continuationArrFreeLocked) {
            if (continuation != null) {
                continuation.resumeWith(Unit.INSTANCE);
            }
        }
        if (subscriptionCountStateFlow != null) {
            synchronized (subscriptionCountStateFlow) {
                Object[] objArr = subscriptionCountStateFlow.buffer;
                subscriptionCountStateFlow.tryEmit(Integer.valueOf(((Number) objArr[((int) ((subscriptionCountStateFlow.replayIndex + ((long) ((int) ((subscriptionCountStateFlow.getHead() + ((long) subscriptionCountStateFlow.bufferSize)) - subscriptionCountStateFlow.replayIndex)))) - 1)) & (objArr.length - 1)]).intValue() - 1));
            }
        }
    }
}
